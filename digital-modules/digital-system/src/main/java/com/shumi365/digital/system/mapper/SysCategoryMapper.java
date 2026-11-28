package com.shumi365.digital.system.mapper;

import com.shumi365.digital.core.base.BaseMapperPlus;
import com.shumi365.digital.system.domain.entity.SysCategory;
import org.apache.ibatis.annotations.Select;

/**
 * 分类Mapper
 * @author qun
 */
public interface SysCategoryMapper extends BaseMapperPlus<SysCategory> {

    @Select("select IFNULL(max(sort_num), 0) from sys_category where del_flag=0")
    int selectMaxSortNum();
}
