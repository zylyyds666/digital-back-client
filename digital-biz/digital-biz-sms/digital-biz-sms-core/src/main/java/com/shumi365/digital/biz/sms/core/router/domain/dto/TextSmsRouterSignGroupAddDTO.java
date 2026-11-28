package com.shumi365.digital.biz.sms.core.router.domain.dto;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Schema(description = "文本短信路由签名分组新增参数")
@Data
public class TextSmsRouterSignGroupAddDTO {

    @Schema(description = "路由签名分组名称")
    @NotBlank(message = "路由签名分组名称不能为空")
    @Size(max = 50, message = "路由签名分组名称长度不能超过50字")
    private String routerSignGroupName;

    @Schema(description = "描述")
    @Size(max = 100, message = "描述长度不能超过100字")
    private String remark;

    /**
     * 检测参数
     * @param
     */
    public void validate() {
        if (StrUtil.isBlank(routerSignGroupName)) {
            throw new MyException("路由名称不能为空");
        }
        routerSignGroupName = routerSignGroupName.trim();
        if (routerSignGroupName.length() > 50) {
            throw new MyException("路由签名分组名称长度不能超过50字");
        }
        if (StrUtil.isNotBlank(remark)) {
            remark = remark.trim();
            if (remark.length() > 100) {
                throw new MyException("描述长度不能超过100字");
            }

        }
    }
}
