package com.shumi365.digital.core.common.domain.dto;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.io.Serializable;

@Schema(description = "文本配置VO")
@Data
public class TextSettingUpdateDTO implements Serializable {

    @Schema(description = "参数键名")
    @NotBlank(message = "参数键名不能为空")
    private String configKey;

    @Schema(description = "内容")
    private String content;

    /**
     * 检测参数
     * @param
     */
    public void validate() {
        if (StrUtil.isBlank(configKey)) {
            throw new MyException("参数键名不能为空");
        }
    }
}
