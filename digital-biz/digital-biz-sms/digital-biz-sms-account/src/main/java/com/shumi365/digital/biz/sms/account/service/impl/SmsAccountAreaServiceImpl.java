package com.shumi365.digital.biz.sms.account.service.impl;

import cn.hutool.core.collection.ListUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.biz.sms.account.domain.dto.SmsAccountAreaAddDTO;
import com.shumi365.digital.biz.sms.account.domain.entity.SmsAccount;
import com.shumi365.digital.biz.sms.account.domain.entity.SmsAccountArea;
import com.shumi365.digital.biz.sms.account.domain.vo.SmsAccountAreaVo;
import com.shumi365.digital.biz.sms.account.mapper.SmsAccountAreaMapper;
import com.shumi365.digital.biz.sms.account.mapper.SmsAccountMapper;
import com.shumi365.digital.biz.sms.account.service.ISmsAccountAreaService;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.domain.vo.AreaTreeVo;
import com.shumi365.digital.system.domain.entity.SysArea;
import com.shumi365.digital.system.service.ISysAreaService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 账号地区接口实现
 *
 * @author qun
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SmsAccountAreaServiceImpl extends BaseServiceImpl<SmsAccountAreaMapper, SmsAccountArea> implements ISmsAccountAreaService {

    private final SmsAccountMapper smsAccountMapper;

    private final ISysAreaService sysAreaService;

    @Override
    public List<SmsAccountArea> selectListByAccount(String account) {
        if (StringUtils.isBlank(account)) {
            return ListUtil.empty();
        }

        return list(new LambdaQueryWrapper<SmsAccountArea>().eq(SmsAccountArea::getAccount, account.trim()).orderByAsc(SmsAccountArea::getAreaType).orderByAsc(SmsAccountArea::getRegionCode));
    }

    @Override
    public SmsAccountAreaVo selectVoByAccount(String account) {
        List<SmsAccountArea> list = selectListByAccount(account);

        SmsAccountAreaVo accountAreaVo = new SmsAccountAreaVo();
        accountAreaVo.setAccount(account);

        // 分别维护启用和禁用的区域树
        List<AreaTreeVo> enableAreaList = new ArrayList<>();
        List<AreaTreeVo> disableAreaList = new ArrayList<>();

        // 使用Map缓存已创建的节点，避免重复
        Map<String, AreaTreeVo> enableNodeCache = new HashMap<>();
        Map<String, AreaTreeVo> disableNodeCache = new HashMap<>();

        if (null != list && !list.isEmpty()) {
            for (SmsAccountArea accountArea : list) {
                if (StringUtils.isBlank(accountArea.getRegionCode())) {
                    continue;
                }

                // 获取区域信息，增加空指针防护
                SysArea sysArea = sysAreaService.selectByAreaCode(accountArea.getRegionCode());
                if (sysArea == null) {
                    continue;
                }

                // 根据类型选择对应的列表和缓存
                List<AreaTreeVo> targetList = (0 == accountArea.getAreaType()) ? enableAreaList : disableAreaList;
                Map<String, AreaTreeVo> targetCache = (0 == accountArea.getAreaType()) ? enableNodeCache : disableNodeCache;

                buildAreaTreeNode(sysArea, targetList, targetCache);
            }
        }

        accountAreaVo.setEnableAreaList(enableAreaList);
        accountAreaVo.setDisableAreaList(disableAreaList);

        return accountAreaVo;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void setupAccountArea(SmsAccountAreaAddDTO smsAccountAreaAddDTO) {
        if (null == smsAccountAreaAddDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        smsAccountAreaAddDTO.validate();

        String account = smsAccountAreaAddDTO.getAccount();
        String enableArea = smsAccountAreaAddDTO.getEnableArea();
        String disableArea = smsAccountAreaAddDTO.getDisableArea();

        SmsAccount smsAccount = smsAccountMapper.selectById(account);
        if (null == smsAccount) {
            throw new MyException("账号不存在");
        }
        Long customerId = smsAccount.getCustomerId();

        //首先删除
        this.remove(new LambdaQueryWrapper<SmsAccountArea>().eq(SmsAccountArea::getAccount, account.trim()));

        List<SmsAccountArea> saveList = new ArrayList<>();
        SmsAccountArea smsAccountArea = null;

        // 可用地区
        String[] enableAreaArray = enableArea.split(",");
        Map<String, String> enableAreaMap = new HashMap<>();
        for (String regionCode : enableAreaArray) {
            if (StringUtils.isBlank(regionCode)) {
                continue;
            }
            regionCode = regionCode.trim();
            if (enableAreaMap.containsKey(regionCode)) {
                continue;
            }
            enableAreaMap.put(regionCode, "");

            smsAccountArea = new SmsAccountArea();
            smsAccountArea.setCustomerId(customerId);
            smsAccountArea.setAccount(account);
            smsAccountArea.setAreaType(0);
            smsAccountArea.setRegionCode(regionCode);

            saveList.add(smsAccountArea);
        }

        // 屏蔽地区
        String[] disableAreaArray = disableArea.split(",");
        Map<String, String> disableAreaMap = new HashMap<>();
        for (String regionCode : disableAreaArray) {
            if (StringUtils.isBlank(regionCode)) {
                continue;
            }
            regionCode = regionCode.trim();
            if (disableAreaMap.containsKey(regionCode)) {
                continue;
            }
            disableAreaMap.put(regionCode, "");

            smsAccountArea = new SmsAccountArea();
            smsAccountArea.setCustomerId(customerId);
            smsAccountArea.setAccount(account);
            smsAccountArea.setAreaType(1);
            smsAccountArea.setRegionCode(regionCode);

            saveList.add(smsAccountArea);
        }

        this.saveBatch(saveList);
    }

    /**
     * 构建区域树节点（支持多级）
     */
    private void buildAreaTreeNode(SysArea sysArea, List<AreaTreeVo> rootList, Map<String, AreaTreeVo> nodeCache) {
        String currentCode = sysArea.getAreaCode();

        // 如果当前节点已存在，直接返回
        if (nodeCache.containsKey(currentCode)) {
            return;
        }

        // 创建当前节点
        AreaTreeVo currentNode = new AreaTreeVo();
        currentNode.setAreaCode(currentCode);
        currentNode.setAreaName(sysArea.getAreaName());
        currentNode.setChildren(new ArrayList<>());

        nodeCache.put(currentCode, currentNode);

        // 如果是根节点（父编码为0），直接添加到根列表
        if ("0".equals(sysArea.getParentCode())) {
            rootList.add(currentNode);
            return;
        }

        // 获取父节点
        SysArea parentArea = sysAreaService.selectByAreaCode(sysArea.getParentCode());
        if (parentArea == null) {
            // 如果父节点不存在，当前节点作为根节点
            rootList.add(currentNode);
            return;
        }

        // 递归构建父节点
        if (!nodeCache.containsKey(parentArea.getAreaCode())) {
            buildAreaTreeNode(parentArea, rootList, nodeCache);
        }

        // 将当前节点添加到父节点的children中
        AreaTreeVo parentNode = nodeCache.get(parentArea.getAreaCode());
        parentNode.getChildren().add(currentNode);
    }
}
