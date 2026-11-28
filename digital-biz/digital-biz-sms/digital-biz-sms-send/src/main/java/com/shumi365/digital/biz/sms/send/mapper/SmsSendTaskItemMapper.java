package com.shumi365.digital.biz.sms.send.mapper;

import com.shumi365.digital.biz.sms.send.domain.entity.SmsSendTaskItem;
import com.shumi365.digital.core.base.BaseMapperPlus;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface SmsSendTaskItemMapper extends BaseMapperPlus<SmsSendTaskItem> {

    /**
     * 批量更新发送状态
     */
    int batchUpdateStatus(@Param("ids") List<Long> ids, @Param("status") String status, @Param("errorMsg") String errorMsg);

    /**
     * 统计任务各状态数量
     */
    int countByTaskIdAndStatus(@Param("taskId") Long taskId, @Param("status") String status);
}
