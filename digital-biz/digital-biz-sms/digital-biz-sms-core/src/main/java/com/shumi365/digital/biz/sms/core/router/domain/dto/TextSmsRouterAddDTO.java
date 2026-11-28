package com.shumi365.digital.biz.sms.core.router.domain.dto;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Schema(description = "文本短信路由新增参数")
@Data
public class TextSmsRouterAddDTO {

    @Schema(description = "路由名称")
    @NotBlank(message = "路由名称不能为空")
    @Size(max = 50, message = "路由名称长度不能超过50字")
    private String routerName;

    @Schema(description = "描述")
    @Size(max = 100, message = "描述长度不能超过100字")
    private String remark;

    @Schema(description = "业务类型：字典business_ype")
    private String businessType;

    /**
     * 检测参数
     */
    public void validate() {
        if (StrUtil.isBlank(routerName)) {
            throw new MyException("路由名称不能为空");
        }
        if (StrUtil.isBlank(businessType)) {
            throw new MyException("业务类型不能为空");
        }
        routerName = routerName.trim();
        if (routerName.length() > 50) {
            throw new MyException("路由名称长度不能超过50字");
        }
        if (StrUtil.isNotBlank(remark)) {
            remark = remark.trim();
            if (remark.length() > 100) {
                throw new MyException("描述长度不能超过100字");
            }
        }
    }
}
