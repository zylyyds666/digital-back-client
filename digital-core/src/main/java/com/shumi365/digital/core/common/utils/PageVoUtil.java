package com.shumi365.digital.core.common.utils;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.core.common.domain.vo.PageVo;

import java.util.List;

/**
 * @author qun
 */
public class PageVoUtil<T> {

    public static <T> PageVo<T> create(List<T> list) {
        return new PageVo<T>(list);
    }

    public static <T> PageVo<T> create(Page<T> page) {
        return new PageVo<T>(page);
    }

    public static <T> PageVo<T> create(List<T> list, long count) {
        return new PageVo<T>(list, count);
    }

    public static <T> PageVo<T> create(List<T> list, int count) {
        return new PageVo<T>(list, count);
    }
}
