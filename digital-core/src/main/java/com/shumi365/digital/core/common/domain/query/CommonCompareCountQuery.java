package com.shumi365.digital.core.common.domain.query;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.shumi365.digital.core.common.domain.vo.DateRangeVo;
import com.shumi365.digital.core.common.enums.DateRangeTypeEnum;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

@Schema(description = "通用计数比较Query")
@Data
@Accessors(chain = true)
public class CommonCompareCountQuery implements Serializable {

    @Schema(description = "范围：custom自定义/day7 7天/day15 15天/month1 1月/month3 3月/month6 6月/month12 1年")
    private String dateRange;

    @Schema(description = "开始日期，当dateRange为自定义时有用")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date startDate;

    @Schema(description = "结束日期，当dateRange为自定义时有用")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date endDate;

    @Schema(description = "开始日期比较")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Hidden
    private Date startDateCompare;

    @Schema(description = "结束日期比较")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Hidden
    private Date endDateCompare;

    /**
     * 校验参数
     */
    public void validate() {
        if (StrUtil.isBlank(dateRange)) {
            dateRange = DateRangeTypeEnum.custom.getValue();
            if (ObjUtil.isNull(startDate)) {
                startDate = new Date();
            }
            if (ObjUtil.isNull(endDate)) {
                endDate = new Date();
            }
        }
        DateRangeTypeEnum.validate(dateRange);

        DateRangeVo dateRangeVo = DateRangeTypeEnum.getDateRangeByValue(dateRange);
        if (null != dateRangeVo) {
            startDate = dateRangeVo.getStartDate();
            endDate = dateRangeVo.getEndDate();
            startDateCompare = dateRangeVo.getStartDateCompare();
            endDateCompare = dateRangeVo.getEndDateCompare();
        } else {
            long days = DateUtil.betweenDay(startDate, endDate, true);

            endDateCompare = DateUtil.offsetDay(startDate, -1);
            startDateCompare = DateUtil.offsetDay(endDateCompare, (int) -days);
        }
    }
}
