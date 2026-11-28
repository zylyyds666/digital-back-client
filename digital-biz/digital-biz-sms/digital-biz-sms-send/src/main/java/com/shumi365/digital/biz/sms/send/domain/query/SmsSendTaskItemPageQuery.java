package com.shumi365.digital.biz.sms.send.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.biz.sms.send.domain.entity.SmsSendTaskItem;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import com.shumi365.digital.core.common.utils.SmCryptoUtil;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "短信群发任务明细分页查询")
@Data
public class SmsSendTaskItemPageQuery extends AbstractPageQuery<SmsSendTaskItem> {

    @Schema(description = "任务ID")
    private Long taskId;

    @Schema(description = "手机号")
    private String mobile;

    @Schema(description = "发送状态")
    private String sendStatus;

    @Override
    public LambdaQueryWrapper<SmsSendTaskItem> addLambdaQueryCondition() {
        LambdaQueryWrapper<SmsSendTaskItem> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ObjUtil.isNotNull(taskId), SmsSendTaskItem::getTaskId, taskId);
        queryWrapper.like(StrUtil.isNotBlank(mobile), SmsSendTaskItem::getMobile, SmCryptoUtil.doSm4CbcEncrypt(StrUtil.trim(mobile)));
        queryWrapper.eq(StrUtil.isNotBlank(sendStatus), SmsSendTaskItem::getSendStatus, sendStatus);
        queryWrapper.orderByAsc(SmsSendTaskItem::getId);
        return queryWrapper;
    }
}
