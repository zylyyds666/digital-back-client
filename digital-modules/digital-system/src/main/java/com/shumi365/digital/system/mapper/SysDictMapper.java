package com.shumi365.digital.system.mapper;

import com.shumi365.digital.core.base.BaseMapperPlus;
import com.shumi365.digital.system.domain.entity.SysDict;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * 字典数据处理层
 * @author qun
 */
public interface SysDictMapper extends BaseMapperPlus<SysDict> {

    @Select("select IFNULL(max(sort_num), 0) from sys_dict where del_flag=0")
    int selectMaxSortNum();

    @Select("select * from sys_dict where dict_type=#{dictType} and del_flag=0 order by create_time limit 1")
    SysDict selectByDictType(@Param("dictType") String dictType);

}