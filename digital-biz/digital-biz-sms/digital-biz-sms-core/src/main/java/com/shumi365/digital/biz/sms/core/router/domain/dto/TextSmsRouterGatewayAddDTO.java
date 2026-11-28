package com.shumi365.digital.biz.sms.core.router.domain.dto;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.*;

@Schema(description = "文本短信路由通道新增参数")
@Data
public class TextSmsRouterGatewayAddDTO {

    @Schema(description = "路由策略ID")
    @NotNull(message = "路由策略ID不能为空")
    private Long routerStrategyId;



    @Schema(description = "通道编号")
    @NotBlank(message = "通道编号不能为空")
    private String gateway;

    @Schema(description = "权重：1-100")
    @NotNull(message = "权重不能为空")
    @Min(value = 1, message = "权重最小值为1")
    @Max(value = 100, message = "权重最大值为100")
    private Integer weight;

    @Schema(description = "序号")
    private Integer sortNum;

    @Schema(description = "描述")
    @Size(max = 100, message = "描述长度不能超过100字")
    private String remark;

    /**
     * 检测参数
     * @param
     */
    public void validate() {
        if (ObjUtil.isNull(routerStrategyId)) {
            throw new MyException("路由策略ID不能为空");
        }
//        if (ObjUtil.isNull(operator)) {
//            throw new MyException("运营商不能为空");
//        }
        if (StrUtil.isBlank(gateway)) {
            throw new MyException("通道编号不能为空");
        }
        if (ObjUtil.isNull(weight)) {
            throw new MyException("权重不能为空");
        }
        if (weight < 1) {
            throw new MyException("权重最小值为1");
        }
        if (weight > 100) {
            throw new MyException("权重最大值为100");
        }
        if (StrUtil.isNotBlank(remark)) {
            remark = remark.trim();
            if (remark.length() > 100) {
                throw new MyException("描述长度不能超过100字");
            }
        }
    }
}
