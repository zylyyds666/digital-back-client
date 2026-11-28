package com.shumi365.digital.system.mapper;

import com.shumi365.digital.core.base.BaseMapperPlus;
import com.shumi365.digital.system.domain.entity.SysLabel;
import org.apache.ibatis.annotations.Select;

/**
 * 标签Mapper
 * @author qun
 */
public interface SysLabelMapper extends BaseMapperPlus<SysLabel> {

    @Select("select IFNULL(max(sort_num), 0) from sys_label where del_flag=0")
    int selectMaxSortNum();
}
