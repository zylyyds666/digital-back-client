package com.shumi365.digital.system.domain.dto;

import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.common.enums.MessageRangeTypeEnum;
import com.shumi365.digital.core.common.exception.MyException;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

@Schema(description = "添加消息参数")
@Data
public class SysMessageAddDTO {

    @Schema(description = "消息类型（1系统通知 2业务通知）")
    @Hidden
    private String type;

    @Schema(description = "消息标题")
    @NotBlank(message = "消息标题不能为空")
    @Size(max = 50 ,message = "消息标题长度不能超过50字")
    private String title;

    @Schema(description = "消息内容")
    @NotBlank(message = "消息内容不能为空")
    private String content;

    @Schema(description = "发送范围：-1指定用户 0全部用户 1系统用户 2个人用户 3单位用户 4院校用户")
    @NotNull(message = "发送范围不能翁为空")
    private Integer rangeType;

    @Schema(description = "发送指定用户id")
    private Long[] userIds;

    /**
     * 检测参数
     * @param
     */
    public void validate() {
        if (StrUtil.isBlank(title)) {
            throw new MyException("消息标题不能为空");
        }
        if (title.length() > 50) {
            throw new MyException("消息标题长度不能超过50字");
        }
        if (ObjUtil.isNull(rangeType)) {
            throw new MyException("发送范围不能为空");
        }
        MessageRangeTypeEnum.validate(rangeType);

        if (ObjUtil.equal(MessageRangeTypeEnum.APPOINT.getValue(), rangeType)) {
            if (ArrayUtil.isEmpty(userIds)) {
                throw new MyException("指定用户发送时用户id不能为空");
            }
        } else {
            userIds = null;
        }
    }
}
