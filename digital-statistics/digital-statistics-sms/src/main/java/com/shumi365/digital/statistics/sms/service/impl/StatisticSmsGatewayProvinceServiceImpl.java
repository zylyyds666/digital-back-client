package com.shumi365.digital.statistics.sms.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.redis.RedisTemplateHelper;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsGatewayProvince;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsGatewayProvincePageQuery;
import com.shumi365.digital.statistics.sms.mapper.StatisticSmsGatewayProvinceMapper;
import com.shumi365.digital.statistics.sms.service.IStatisticSmsGatewayProvinceService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 短信通道省份统计接口实现
 * @author qun
 */
@Slf4j
@Service
@Transactional
public class StatisticSmsGatewayProvinceServiceImpl extends BaseServiceImpl<StatisticSmsGatewayProvinceMapper, StatisticSmsGatewayProvince> implements IStatisticSmsGatewayProvinceService {

    @Autowired
    private RedisTemplateHelper redisTemplate;

//    @Autowired
//    private ISysAreaService sysAreaService;

    @Override
    public PageVo<StatisticSmsGatewayProvince> listByPage(StatisticSmsGatewayProvincePageQuery pageQuery) {
        Page<StatisticSmsGatewayProvince> page = page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());
        convertArea(page.getRecords());
        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }


    public void convertArea(List<StatisticSmsGatewayProvince> list) {
        if (CollUtil.isNotEmpty(list)) {
            list.stream().forEach((StatisticSmsGatewayProvince StatisticSmsGatewayProvince) -> {
                convertArea(StatisticSmsGatewayProvince);
            });
        }
    }

    public void convertArea(StatisticSmsGatewayProvince StatisticSmsGatewayProvince) {
//        if (null == StatisticSmsGatewayProvince) {
//            return;
//        }
//        String valueByAreaCode = "";
//        String areaCode = StatisticSmsGatewayProvince.getProvinceCode();
//
//        String[] areaArray = areaCode.split(",");
//        for (String area : areaArray) {
//            String data = sysAreaService.selectValueByAreaCode(area);
//            if (StrUtil.isNotBlank(data)) {
//                valueByAreaCode = valueByAreaCode + "," + data;
//            }
//        }
//        if (StrUtil.isNotBlank(valueByAreaCode)) {
//            valueByAreaCode = StrUtil.removePrefix(valueByAreaCode, ",");
//            StatisticSmsGatewayProvince.setProvinceName(valueByAreaCode);
//        }

    }
}
