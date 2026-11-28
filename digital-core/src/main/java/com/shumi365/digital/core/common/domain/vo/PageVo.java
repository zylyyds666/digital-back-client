package com.shumi365.digital.core.common.domain.vo;

import cn.hutool.core.collection.ListUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * @author qun
 */
@Schema(description = "分页数据")
@Data
public class PageVo<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "总记录数")
    private int total;

    @Schema(description = "列表数据")
    private List<T> rows;

    public PageVo() {
        this.rows = ListUtil.empty();
        this.total = 0;
    }

    public PageVo(List<T> list) {
        this.rows = list;
        if (null != list) {
            this.total = list.size();
        } else {
            this.total = 0;
        }
    }

    public PageVo(Page<T> page) {
        this.rows = page.getRecords();
        this.total = (int)page.getTotal();
    }

    public PageVo(List<T> list, long count) {
        this.rows = list;
        this.total = (int)count;
    }

    public PageVo(List<T> list, int count) {
        this.rows = list;
        this.total = count;
    }
}
