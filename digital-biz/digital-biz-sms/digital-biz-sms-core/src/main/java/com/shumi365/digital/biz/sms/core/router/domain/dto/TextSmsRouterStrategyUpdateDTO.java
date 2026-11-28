package com.shumi365.digital.biz.sms.core.router.domain.dto;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

@Schema(description = "文本短信路由策略修改参数")
@Data
public class TextSmsRouterStrategyUpdateDTO {

    @Schema(description = "id")
    @NotNull(message = "id不能为空")
    private Long id;

    @Schema(description = "策略名称")
    @NotBlank(message = "策略名称不能为空")
    @Size(max = 50, message = "策略名称长度不能超过50字")
    private String strategyName;

    @Schema(description = "验证码：0-否 1-是")
    @NotNull(message = "验证码不能为空")
    private Integer captchaFlag;

    @Schema(description = "地区代码，多个英文逗号分隔")
    private String areaCode;

    @Schema(description = "路由签名分组ID")
    private Long routerSignGroupId;

    @Schema(description = "描述")
    @Size(max = 100, message = "描述长度不能超过100字")
    private String remark;

    @Schema(description = "状态：0-启用 1-禁用")
    private Integer status;

    @Schema(description = "排序值")
    private Integer sortNum;

    @Schema(description = "运营商：1-移动 2-联通 3-电信")
    @NotNull(message = "运营商不能为空")
    private Integer operator;

    /**
     * 检测参数
     */
    public void validate() {
        if (ObjUtil.isNull(id)) {
            throw new MyException("id不能为空");
        }

        if (StrUtil.isBlank(strategyName)) {
            throw new MyException("策略名称不能为空");
        }
        strategyName = strategyName.trim();
        if (strategyName.length() > 50) {
            throw new MyException("策略名称长度不能超过50字");
        }
        if (ObjUtil.isNull(captchaFlag)) {
            throw new MyException("验证码不能为空");
        }
        if (StrUtil.isBlank(areaCode)) {
            areaCode = "000000";
        } else {
            areaCode = areaCode.trim();
        }

        if (StrUtil.isNotBlank(remark)) {
            remark = remark.trim();
            if (remark.length() > 100) {
                throw new MyException("描述长度不能超过100字");
            }

        }
    }
}
