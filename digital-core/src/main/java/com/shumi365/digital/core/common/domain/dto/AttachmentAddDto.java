package com.shumi365.digital.core.common.domain.dto;

import cn.hutool.core.util.ObjUtil;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotNull;

/**
 * @author qun
 */
@Schema(description = "添加资质参数")
@Accessors(chain = true)
@Data
public class AttachmentAddDto {
    private static final long serialVersionUID = 1L;

    @Schema(description = "文件id")
    @NotNull(message = "文件id不能为空")
    private Long fileId;

    /**
     * 检测参数
     *
     * @param
     */
    public void validate() {
        if (ObjUtil.isNull(fileId)) {
            throw new MyException("文件id不能为空");
        }
    }
}