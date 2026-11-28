package com.shumi365.digital.system.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import com.shumi365.digital.system.domain.entity.SysMessage;

/**
 * 消息分页查询
 */
@Schema(description = "消息分页查询")
@Data
public class SysMessagePageQuery extends AbstractPageQuery<SysMessage> {

    @Schema(description = "标题")
    private String title;

    @Schema(description = "消息类型（1系统通知 2业务通知）")
    private String type;

    @Schema(description = "发送范围：-1部分用户 0全部用户 1系统用户 2个人用户 3单位用户 4院校用户")
    private Integer rangeType;

    @Schema(description = "内容")
    private String content;

    @Schema(description = "状态：0正常 1关闭")
    private Integer status;

    @Override
    public LambdaQueryWrapper<SysMessage> addLambdaQueryCondition() {
        LambdaQueryWrapper<SysMessage> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.like(StrUtil.isNotBlank(title), SysMessage::getTitle, StrUtil.trim(title));
        queryWrapper.eq(StrUtil.isNotBlank(type), SysMessage::getType, type);
        queryWrapper.eq(ObjUtil.isNotNull(rangeType), SysMessage::getRangeType, rangeType);
        queryWrapper.like(StrUtil.isNotBlank(content), SysMessage::getContent, StrUtil.trim(content));
        queryWrapper.eq(ObjUtil.isNotNull(status), SysMessage::getStatus, status);

        queryWrapper.orderByDesc(SysMessage::getCreateTime);

        return queryWrapper;
    }
}
