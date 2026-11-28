package com.shumi365.digital.system.domain.dto;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.common.enums.DisableStatusEnum;
import com.shumi365.digital.core.common.enums.MessageTemplateTypeEnum;
import com.shumi365.digital.core.common.exception.MyException;

import javax.validation.constraints.NotBlank;

@Schema(description = "修改消息设置参数")
@Data
public class SysMessageSettingUpdateDTO {

    @Schema(description = "用户id")
    @Hidden
    private Long userId;

    @Schema(description = "消息类型")
    @NotBlank(message = "消息类型不能为空")
    private String messageType;

    @Schema(description = "状态：0开启 1关闭")
    private Integer status;


    /**
     * 检测参数
     * @param
     */
    public void validate() {
        if (ObjUtil.isNull(userId)) {
            throw new MyException("用户id不能为空");
        }
        if (StrUtil.isBlank(messageType)) {
            throw new MyException("消息类型不能为空");
        }
        MessageTemplateTypeEnum.validate(messageType);

        if (ObjUtil.isNull(status)) {
            status = DisableStatusEnum.NORMAL.getValue();
        }
    }
}
