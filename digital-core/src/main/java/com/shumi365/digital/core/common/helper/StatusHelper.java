package com.shumi365.digital.core.common.helper;

import cn.hutool.core.date.DateUtil;
import com.shumi365.digital.core.common.enums.StatusEnum;

import java.util.Date;

/**
 * 状态帮助类
 */
public class StatusHelper {

    /**
     * 根据开始日期和结束日期获取状态
     * @param startDate
     * @param endDate
     * @return
     */
    public static Integer getStatus(Date startDate, Date endDate) {
        if (null == startDate || null == endDate) {
            return StatusEnum.RUN.getValue();
        }

        Date nowDate = new Date();

        if (DateUtil.compare(nowDate, startDate, "yyyy-MM-dd") < 0) {
            return StatusEnum.NOTSTART.getValue();
        }

        if (DateUtil.compare(nowDate, endDate, "yyyy-MM-dd") > 0) {
            return StatusEnum.END.getValue();
        }

        return StatusEnum.RUN.getValue();
    }


}
