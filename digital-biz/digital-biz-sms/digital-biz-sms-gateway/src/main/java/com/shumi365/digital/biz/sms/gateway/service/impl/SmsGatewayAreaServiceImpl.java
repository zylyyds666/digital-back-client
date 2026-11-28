package com.shumi365.digital.biz.sms.gateway.service.impl;

import cn.hutool.core.collection.ListUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.biz.sms.gateway.domain.dto.SmsGatewayAreaAddDTO;
import com.shumi365.digital.biz.sms.gateway.domain.entity.SmsGateway;
import com.shumi365.digital.biz.sms.gateway.domain.entity.SmsGatewayArea;
import com.shumi365.digital.biz.sms.gateway.mapper.SmsGatewayAreaMapper;
import com.shumi365.digital.biz.sms.gateway.mapper.SmsGatewayMapper;
import com.shumi365.digital.biz.sms.gateway.service.ISmsGatewayAreaService;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.domain.vo.AreaTreeVo;
import com.shumi365.digital.core.domain.vo.DigitalAreaVo;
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
 * 通道地区接口实现
 *
 * @author qun
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SmsGatewayAreaServiceImpl extends BaseServiceImpl<SmsGatewayAreaMapper, SmsGatewayArea> implements ISmsGatewayAreaService {

    private final SmsGatewayMapper smsGatewayMapper;

    private final ISysAreaService sysAreaService;

    @Override
    public List<SmsGatewayArea> selectListByGateway(String Gateway) {
        if (StringUtils.isBlank(Gateway)) {
            return ListUtil.empty();
        }

        return list(new LambdaQueryWrapper<SmsGatewayArea>().eq(SmsGatewayArea::getGateway, Gateway.trim()).orderByAsc(SmsGatewayArea::getAreaType).orderByAsc(SmsGatewayArea::getRegionCode));
    }

    @Override
    public DigitalAreaVo selectVoByGateway(String gateway) {
        List<SmsGatewayArea> list = selectListByGateway(gateway);

        DigitalAreaVo GatewayAreaVo = new DigitalAreaVo();
        GatewayAreaVo.setGateway(gateway);

        List<AreaTreeVo> enableAreaList = new ArrayList<>();
        List<AreaTreeVo> disableAreaList = new ArrayList<>();

        // 使用Map缓存已创建的节点，避免重复
        Map<String, AreaTreeVo> enableNodeCache = new HashMap<>();
        Map<String, AreaTreeVo> disableNodeCache = new HashMap<>();

        if (null != list && !list.isEmpty()) {
            for (SmsGatewayArea smsGatewayArea : list) {
                if (StringUtils.isBlank(smsGatewayArea.getRegionCode())) {
                    continue;
                }

                // 获取区域信息，增加空指针防护
                SysArea sysArea = sysAreaService.selectByAreaCode(smsGatewayArea.getRegionCode());
                if (sysArea == null) {
                    continue;
                }

                // 根据类型选择对应的列表和缓存
                List<AreaTreeVo> targetList = (0 == smsGatewayArea.getAreaType()) ? enableAreaList : disableAreaList;
                Map<String, AreaTreeVo> targetCache = (0 == smsGatewayArea.getAreaType()) ? enableNodeCache : disableNodeCache;

                buildAreaTreeNode(sysArea, targetList, targetCache);
            }
        }

        GatewayAreaVo.setEnableAreaList(enableAreaList);
        GatewayAreaVo.setDisableAreaList(disableAreaList);

        return GatewayAreaVo;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void setupGatewayArea(SmsGatewayAreaAddDTO smsGatewayAreaAddDTO) {
        if (null == smsGatewayAreaAddDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        smsGatewayAreaAddDTO.validate();

        String Gateway = smsGatewayAreaAddDTO.getGateway();
        String enableArea = smsGatewayAreaAddDTO.getEnableArea();
        String disableArea = smsGatewayAreaAddDTO.getDisableArea();

        SmsGateway smsGateway = smsGatewayMapper.selectById(Gateway);
        if (null == smsGateway) {
            throw new MyException("通道不存在");
        }
        Long supplierId = smsGateway.getSupplierId();

        //首先删除
        this.remove(new LambdaQueryWrapper<SmsGatewayArea>().eq(SmsGatewayArea::getGateway, Gateway.trim()));

        List<SmsGatewayArea> saveList = new ArrayList<>();
        SmsGatewayArea smsGatewayArea = null;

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

            smsGatewayArea = new SmsGatewayArea();
            smsGatewayArea.setGateway(Gateway);
            smsGatewayArea.setAreaType(0);
            smsGatewayArea.setSupplierId(supplierId);
            smsGatewayArea.setRegionCode(regionCode);

            saveList.add(smsGatewayArea);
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

            smsGatewayArea = new SmsGatewayArea();
            smsGatewayArea.setGateway(Gateway);
            smsGatewayArea.setAreaType(1);
            smsGatewayArea.setSupplierId(supplierId);
            smsGatewayArea.setRegionCode(regionCode);

            saveList.add(smsGatewayArea);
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
