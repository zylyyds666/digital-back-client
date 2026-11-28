package com.shumi365.digital.biz.sms.send.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.metadata.Head;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import com.shumi365.digital.biz.sms.send.domain.dto.SmsProxyMobileImportDTO;
import com.shumi365.digital.biz.sms.send.domain.entity.SmsProxyMobile;
import com.shumi365.digital.biz.sms.send.domain.vo.SmsProxyMobileCountVO;
import com.shumi365.digital.biz.sms.send.domain.query.SmsProxyMobilePageQuery;
import com.shumi365.digital.biz.sms.send.enums.SmsProxyMobileStatusEnum;
import com.shumi365.digital.biz.sms.send.enums.SmsProxySourceEnum;
import com.shumi365.digital.biz.sms.send.mapper.SmsProxyMobileMapper;
import com.shumi365.digital.biz.sms.send.service.ISmsProxyMobileService;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.utils.ExcelUtil;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import com.shumi365.digital.core.common.utils.SnowFlakeUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.*;
import java.util.regex.Pattern;

@Slf4j
@Service
public class SmsProxyMobileServiceImpl extends ServiceImpl<SmsProxyMobileMapper, SmsProxyMobile> implements ISmsProxyMobileService {

    @Override
    public PageVo<SmsProxyMobile> listByPage(SmsProxyMobilePageQuery pageQuery) {
        Page<SmsProxyMobile> page = page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());
        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public List<SmsProxyMobile> listAll() {
        LambdaQueryWrapper<SmsProxyMobile> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(SmsProxyMobile::getCreateTime);
        return list(wrapper);
    }

    @Override
    public SmsProxyMobile selectByMobile(String mobile) {
        if (StrUtil.isBlank(mobile)) {
            return null;
        }
        LambdaQueryWrapper<SmsProxyMobile> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SmsProxyMobile::getMobile, mobile.trim()).last("LIMIT 1");
        return getOne(wrapper);
    }

    /**
     * 手机号正则（中国大陆）
     */
    private static final Pattern MOBILE_PATTERN = Pattern.compile("^1[3-9]\\d{9}$");

    /**
     * 校验手机号状态（两阶段：先统计出现次数，再统一判定，确保重复号码全部标记为DUPLICATE）
     *
     * @param mobile  手机号
     * @param countMap 手机号出现次数统计
     * @return 状态值
     */
    private String checkStatus(String mobile, Map<String, Integer> countMap) {
        String trimmed = mobile.trim();
        // 格式校验
        if (!MOBILE_PATTERN.matcher(trimmed).matches()) {
            return SmsProxyMobileStatusEnum.INVALID.getValue();
        }
        // 本批次重复校验：出现次数 > 1 则为重复
        if (countMap.getOrDefault(trimmed, 0) > 1) {
            return SmsProxyMobileStatusEnum.DUPLICATE.getValue();
        }
        return SmsProxyMobileStatusEnum.VALID.getValue();
    }

    /**
     * 统计有效格式的手机号出现次数
     */
    private Map<String, Integer> buildMobileCountMap(Collection<String> mobiles) {
        Map<String, Integer> countMap = new HashMap<>();
        for (String mobile : mobiles) {
            String trimmed = mobile.trim();
            if (MOBILE_PATTERN.matcher(trimmed).matches()) {
                countMap.merge(trimmed, 1, Integer::sum);
            }
        }
        return countMap;
    }

    @Override
    public Long addManual(List<String> mobiles, String source) {

        Long uniqueKey = SnowFlakeUtil.nextId();

        // 第一阶段：收集有效手机号并统计出现次数
        List<String> validMobiles = new ArrayList<>();
        for (String mobile : mobiles) {
            if (StrUtil.isBlank(mobile.trim())) continue;
            validMobiles.add(mobile.trim());
        }
        Map<String, Integer> countMap = buildMobileCountMap(validMobiles);

        // 第二阶段：统一判定状态并保存
        List<SmsProxyMobile> saveList = new ArrayList<>();
        for (String mobile : validMobiles) {
            SmsProxyMobile entity = new SmsProxyMobile();
            entity.setMobile(mobile);
            entity.setUniqueKey(uniqueKey);
            entity.setSource(source);
            entity.setStatus(checkStatus(mobile, countMap));
            saveList.add(entity);
        }
        if (!saveList.isEmpty()) {
            saveBatch(saveList);
        }
        return uniqueKey;
    }

    @Override
    public SmsProxyMobileCountVO importVariableTemplate(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new MyException("请选择要导入的文件");
        }
        Long uniqueKey = SnowFlakeUtil.nextId();
        List<SmsProxyMobile> saveList = new ArrayList<>();
        final List<String>[] headList = new List[1];
        final int[] variableColumnCount = {0};
        final StringBuilder warningBuilder = new StringBuilder();

        // 用于暂存每行的原始数据和变量信息（两阶段处理用）
        final List<String[]> rawMobiles = new ArrayList<>();
        final List<LinkedHashMap<String, String>> rawVarMaps = new ArrayList<>();

        try {
            EasyExcel.read(file.getInputStream(),
                    new AnalysisEventListener() {
                        @Override
                        public void invokeHeadMap(Map headMap, AnalysisContext context) {
                            headList[0] = new java.util.ArrayList<>(headMap.size());
                            for (int i = 0; i < headMap.size(); i++) {
                               Head head = (Head) headMap.get(i);
                                headList[0].add(head != null ? head.getHeadNameList().get(0) : "");
                            }
                            // 变量列数 = 总列数 - 1（第0列为手机号）
                            variableColumnCount[0] = Math.max(0, headList[0].size() - 1);
                        }

                        @Override
                        public void invoke(Object data, AnalysisContext context) {
                            if (headList[0] == null || headList[0].isEmpty()) return;
                            @SuppressWarnings("unchecked")
                            Map<Integer, String> rowData = (Map<Integer, String>) data;
                            String mobile = rowData.get(0);
                            if (StrUtil.isBlank(mobile)) return;
                            mobile = mobile.trim();

                            LinkedHashMap<String, String> varMap = new LinkedHashMap<>();
                            for (int i = 1; i < headList[0].size() && i < rowData.size(); i++) {
                                String val = rowData.get(i);
                                if (val != null && !val.trim().isEmpty()) {
                                    val = val.trim();
                                    // 校验变量内容是否包含非法字符（半角逗号、分号）
                                    if (val.contains(",") || val.contains(";")) {
                                        if (warningBuilder.length() == 0) {
                                            warningBuilder.append("变量内容不可出现半角逗号和分号，即，和；符号");
                                        }
                                    }
                                    varMap.put(headList[0].get(i), val);
                                }
                            }

                            rawMobiles.add(new String[]{mobile});
                            rawVarMaps.add(varMap);
                        }

                        @Override
                        public void doAfterAllAnalysed(AnalysisContext context) {
                        }
                    }).sheet().doRead();
        } catch (IOException e) {
            log.error("读取模板文件失败", e);
            throw new MyException("读取模板文件失败，请检查文件格式是否正确");
        }

        if (rawMobiles.isEmpty()) {
            throw new MyException("模板中没有有效的手机号数据");
        }

        // 第一阶段：收集所有手机号并统计出现次数
        List<String> allMobiles = new ArrayList<>();
        for (String[] rm : rawMobiles) {
            allMobiles.add(rm[0]);
        }
        Map<String, Integer> countMap = buildMobileCountMap(allMobiles);

        // 第二阶段：统一判定状态并构建实体
        for (int i = 0; i < rawMobiles.size(); i++) {
            String mobile = rawMobiles.get(i)[0];
            LinkedHashMap<String, String> varMap = rawVarMaps.get(i);

            SmsProxyMobile entity = new SmsProxyMobile();
            entity.setMobile(mobile);
            entity.setUniqueKey(uniqueKey);
            entity.setSource(SmsProxySourceEnum.VARIABLE_FILE.getValue());
            entity.setStatus(checkStatus(mobile, countMap));
            if (!varMap.isEmpty()) {
                entity.setVariableContent(cn.hutool.json.JSONUtil.toJsonStr(varMap));
            }
            saveList.add(entity);
        }

        saveBatch(saveList);

        // 构建统计VO
        SmsProxyMobileCountVO vo = new SmsProxyMobileCountVO();
        vo.setUniqueKey(uniqueKey);
        vo.setTotalCount((long) saveList.size());
        vo.setVariableColumnCount(variableColumnCount[0]);
        vo.setWarningMessage(warningBuilder.length() > 0 ? warningBuilder.toString() : null);

        long validCount = 0, invalidCount = 0, duplicateCount = 0;
        for (SmsProxyMobile item : saveList) {
            String status = item.getStatus();
            if (SmsProxyMobileStatusEnum.VALID.getValue().equals(status)) {
                validCount++;
            } else if (SmsProxyMobileStatusEnum.INVALID.getValue().equals(status)) {
                invalidCount++;
            } else if (SmsProxyMobileStatusEnum.DUPLICATE.getValue().equals(status)) {
                duplicateCount++;
            }
        }
        vo.setValidCount(validCount);
        vo.setInvalidCount(invalidCount);
        vo.setDuplicateCount(duplicateCount);

        return vo;
    }



    @Override
    public Long importExcel(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new MyException("请选择要导入的文件");
        }
        List<SmsProxyMobileImportDTO> importList;
        try {
            importList = ExcelUtil.importExcel(file.getInputStream(), SmsProxyMobileImportDTO.class);
        } catch (IOException e) {
            log.error("读取Excel文件失败", e);
            throw new MyException("读取Excel文件失败，请检查文件格式是否正确");
        }
        if (CollUtil.isEmpty(importList)) {
            throw new MyException("手机号不能为空");
        }
        Long uniqueKey = SnowFlakeUtil.nextId();

        // 第一阶段：收集有效手机号并统计出现次数
        List<String> validMobiles = new ArrayList<>();
        for (SmsProxyMobileImportDTO importDTO : importList) {
            if (StrUtil.isBlank(importDTO.getMobile())) continue;
            validMobiles.add(importDTO.getMobile().trim());
        }
        Map<String, Integer> countMap = buildMobileCountMap(validMobiles);

        // 第二阶段：统一判定状态并保存
        int idx = 0;
        for (SmsProxyMobileImportDTO importDTO : importList) {
            if (StrUtil.isBlank(importDTO.getMobile())) continue;
            String mobile = importDTO.getMobile().trim();
            SmsProxyMobile entity = new SmsProxyMobile();
            entity.setMobile(mobile);
            entity.setUniqueKey(uniqueKey);
            entity.setContactName(StrUtil.blankToDefault(importDTO.getContactName(), ""));
            entity.setSource(SmsProxySourceEnum.VARIABLE_FILE.getValue());
            entity.setStatus(checkStatus(mobile, countMap));
            save(entity);
            idx++;
        }
        return uniqueKey;
    }


    @Override
    public SmsProxyMobileCountVO countByUniqueKey(Long uniqueKey) {
        LambdaQueryWrapper<SmsProxyMobile> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SmsProxyMobile::getUniqueKey, uniqueKey).select(SmsProxyMobile::getStatus);

        List<SmsProxyMobile> list = list(wrapper);
        SmsProxyMobileCountVO vo = new SmsProxyMobileCountVO();
        vo.setValidCount(0L);
        vo.setInvalidCount(0L);
        vo.setDuplicateCount(0L);
        for (SmsProxyMobile item : list) {
            String status = item.getStatus();
            if (SmsProxyMobileStatusEnum.VALID.getValue().equals(status)) {
                vo.setValidCount(vo.getValidCount() + 1);
            } else if (SmsProxyMobileStatusEnum.INVALID.getValue().equals(status)) {
                vo.setInvalidCount(vo.getInvalidCount() + 1);
            } else if (SmsProxyMobileStatusEnum.DUPLICATE.getValue().equals(status)) {
                vo.setDuplicateCount(vo.getDuplicateCount() + 1);
            }
        }
        return vo;
    }
}
