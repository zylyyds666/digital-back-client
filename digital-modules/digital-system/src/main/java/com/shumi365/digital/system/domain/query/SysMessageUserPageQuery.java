package com.shumi365.digital.system.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import com.shumi365.digital.core.common.enums.DisableStatusEnum;
import com.shumi365.digital.core.common.enums.MessageRangeTypeEnum;
import com.shumi365.digital.core.common.enums.UserTypeEnum;
import com.shumi365.digital.core.common.enums.YesOrNoStatusEnum;
import com.shumi365.digital.system.domain.entity.SysMessage;

/**
 * 用户消息分页查询
 */
@Schema(description = "用户消息分页查询")
@Data
public class SysMessageUserPageQuery extends AbstractPageQuery<SysMessage> {

    @Schema(description = "标题")
    private String title;

    @Schema(description = "消息类型（1系统通知 2业务通知）")
    private String type;

    @Schema(description = "内容")
    private String content;

    @Schema(description = "消息id")
    private Long messageId;

    @Schema(description = "是否已读：0否1是")
    private Integer readFlag;

    @Schema(description = "用户id")
    @Hidden
    private Long userId;

    @Schema(description = "用户类型")
    @Hidden
    private Integer userType;

    @Override
    public LambdaQueryWrapper<SysMessage> addLambdaQueryCondition() {
        LambdaQueryWrapper<SysMessage> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(SysMessage::getStatus, DisableStatusEnum.NORMAL.getValue());
        queryWrapper.like(StrUtil.isNotBlank(title), SysMessage::getTitle, StrUtil.trim(title));
        queryWrapper.eq(StrUtil.isNotBlank(type), SysMessage::getType, type);
        queryWrapper.like(StrUtil.isNotBlank(content), SysMessage::getContent, StrUtil.trim(content));

        queryWrapper.notInSql(SysMessage::getId, String.format("select message_id from sys_message_user where del_flag=0 and status=1 and user_id='%s'", userId));

        if (ObjUtil.isNull(readFlag)) {
            queryWrapper.and(wrapper ->
                    wrapper.in(ObjUtil.equal(UserTypeEnum.SYSTEM.getValue(), userType), SysMessage::getRangeType, MessageRangeTypeEnum.ALL.getValue(), MessageRangeTypeEnum.SYSTEM.getValue())
                            .in(ObjUtil.equal(UserTypeEnum.UNIT.getValue(), userType), SysMessage::getRangeType, MessageRangeTypeEnum.ALL.getValue(), MessageRangeTypeEnum.UNIT.getValue())
                            .in(ObjUtil.equal(UserTypeEnum.AGENT.getValue(), userType), SysMessage::getRangeType, MessageRangeTypeEnum.ALL.getValue(), MessageRangeTypeEnum.UNIVERSITY.getValue())
                    .or()
                    .inSql(SysMessage::getId, String.format("select message_id from sys_message_user where del_flag=0 and status=0 and user_id='%s'", userId))
                );
        } else if (ObjUtil.equal(YesOrNoStatusEnum.YES.getValue(), readFlag)) { // 已读消息
            queryWrapper.and(wrapper ->
                    wrapper.in(ObjUtil.equal(UserTypeEnum.SYSTEM.getValue(), userType), SysMessage::getRangeType, MessageRangeTypeEnum.ALL.getValue(), MessageRangeTypeEnum.SYSTEM.getValue())
                            .in(ObjUtil.equal(UserTypeEnum.UNIT.getValue(), userType), SysMessage::getRangeType, MessageRangeTypeEnum.ALL.getValue(), MessageRangeTypeEnum.UNIT.getValue())
                            .in(ObjUtil.equal(UserTypeEnum.AGENT.getValue(), userType), SysMessage::getRangeType, MessageRangeTypeEnum.ALL.getValue(), MessageRangeTypeEnum.UNIVERSITY.getValue())
                            .or()
                            .inSql(SysMessage::getId, String.format("select message_id from sys_message_user where del_flag=0 and status=0 and user_id='%s'", userId))
            );
            queryWrapper.notInSql(SysMessage::getId, String.format("select message_id from sys_message_user where del_flag=0 and status=0 and read_flag=0 and user_id='%s'", userId));
        } else { // 未读消息
            queryWrapper.and(wrapper ->
                    wrapper.in(ObjUtil.equal(UserTypeEnum.SYSTEM.getValue(), userType), SysMessage::getRangeType, MessageRangeTypeEnum.ALL.getValue())
                            .in(ObjUtil.equal(UserTypeEnum.UNIT.getValue(), userType), SysMessage::getRangeType, MessageRangeTypeEnum.ALL.getValue(), MessageRangeTypeEnum.UNIT.getValue())
                            .in(ObjUtil.equal(UserTypeEnum.AGENT.getValue(), userType), SysMessage::getRangeType, MessageRangeTypeEnum.ALL.getValue(), MessageRangeTypeEnum.UNIVERSITY.getValue())
                            .or()
                            .inSql(SysMessage::getId, String.format("select message_id from sys_message_user where del_flag=0 and status=0 and user_id='%s'", userId))
            );
            queryWrapper.notInSql(SysMessage::getId, String.format("select message_id from sys_message_user where del_flag=0 and status=0 and read_flag=1 and user_id='%s'", userId));
        }

        queryWrapper.orderByDesc(SysMessage::getCreateTime);

        return queryWrapper;
    }
}
