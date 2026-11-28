package com.shumi365.digital.system.mapper;

import com.shumi365.digital.core.base.BaseMapperPlus;
import com.shumi365.digital.system.domain.entity.SysConfig;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * 系统参数Mapper
 * @author qun
 */
public interface SysConfigMapper extends BaseMapperPlus<SysConfig> {

    @Select("select * from sys_config where config_key=#{configKey} and del_flag=0 order by create_time desc limit 1")
    SysConfig selectByConfigKey(@Param("configKey") String configKey);
}
