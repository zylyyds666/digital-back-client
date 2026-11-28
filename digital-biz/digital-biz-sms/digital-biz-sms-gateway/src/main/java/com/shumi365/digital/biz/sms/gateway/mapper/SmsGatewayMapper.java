package com.shumi365.digital.biz.sms.gateway.mapper;

import com.shumi365.digital.core.base.BaseMapperPlus;
import com.shumi365.digital.biz.sms.gateway.domain.entity.SmsGateway;
import org.apache.ibatis.annotations.Select;

/**
 * 通道数据处理层
 * @author qun
 */
public interface SmsGatewayMapper extends BaseMapperPlus<SmsGateway> {

    @Select("select IFNULL(max(gateway), 2000) from sms_gateway")
    String selectMaxGateway();
}