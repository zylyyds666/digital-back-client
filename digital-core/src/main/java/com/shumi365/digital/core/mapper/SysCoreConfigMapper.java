package com.shumi365.digital.core.mapper;


import com.shumi365.digital.core.base.BaseMapperPlus;
import com.shumi365.digital.core.domain.entity.SysCoreConfig;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * 系统参数Mapper
 * @author qun
 */
public interface SysCoreConfigMapper extends BaseMapperPlus<SysCoreConfig> {

    @Select("select * from sys_config where config_key=#{configKey} and del_flag=0 order by create_time desc limit 1")
    SysCoreConfig selectByConfigKey(@Param("configKey") String configKey);
}
