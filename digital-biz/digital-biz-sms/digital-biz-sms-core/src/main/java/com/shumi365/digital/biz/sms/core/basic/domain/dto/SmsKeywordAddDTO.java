package com.shumi365.digital.biz.sms.core.basic.domain.dto;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

@Schema(description = "添加关键字参数")
@Data
public class SmsKeywordAddDTO {

    @Schema(description = "分组Id")
    @NotNull(message = "分组Id不能为空")
    private Long groupId;

    @Schema(description = "关键字")
    @NotBlank(message = "关键字不能为空")
    @Size(max = 100, message = "关键词长度不能超过100字")
    private String keyword;

    /**
     * 检测参数
     */
    public void validate() {
        if (ObjUtil.isNull(groupId)) {
            throw new MyException("分组Id不能为空");
        }
        if (StrUtil.isBlank(keyword)) {
            throw new MyException("关键字不能为空");
        }
        keyword = keyword.trim();
        if (keyword.length() > 100) {
            throw new MyException("关键字长度不能超过100字");
        }
    }
}
