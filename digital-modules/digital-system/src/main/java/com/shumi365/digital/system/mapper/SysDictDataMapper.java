package com.shumi365.digital.system.mapper;

import com.shumi365.digital.core.base.BaseMapperPlus;
import com.shumi365.digital.system.domain.entity.SysDictData;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 字典数据数据处理层
 * @author qun
 */
public interface SysDictDataMapper extends BaseMapperPlus<SysDictData> {

    @Select("select IFNULL(max(sort_num), 0) from sys_dict_data where dict_type=#{dictType} and del_flag=0")
    int selectMaxSortNumByDictType(@Param("dictType") String dictType);

    @Select("select * from sys_dict_data where dict_type=#{dictType} and del_flag=0 order by create_time")
    List<SysDictData> selectListByDictType(@Param("dictType") String dictType);
}