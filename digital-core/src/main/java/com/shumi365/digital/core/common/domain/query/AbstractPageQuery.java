package com.shumi365.digital.core.common.domain.query;

import cn.hutool.core.util.ObjUtil;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 分页参数
 * @author qun
 */
@EqualsAndHashCode(callSuper = true)
@Data
public abstract class AbstractPageQuery<T> extends AbstractQuery<T> {

    @Schema(description = "页号，默认为1")
    private Integer pageNum = 1;

    @Schema(description = "页面大小，默认为10")
    private Integer pageSize = 10;

    @Schema(description = "排序字段")
    private String sort;

    @Schema(description = "排序方式 asc/desc")
    private String order;

    public Page<T> toPage() {
        if (ObjUtil.isNull(pageNum)) {
            pageNum = 1;
        }
        if (ObjUtil.isNull(pageSize)) {
            pageSize = 10;
        }

        Page<T> page = new Page<>(pageNum, pageSize);

        // 排序
        if (StringUtils.isNotBlank(sort)) {
            if ("asc".equals(order)) {
                return page.addOrder(OrderItem.asc(sort));
            } else {
                return page.addOrder(OrderItem.desc(sort));
            }
        }

        return page;
    }
}
