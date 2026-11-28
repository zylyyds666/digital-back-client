package com.shumi365.digital.biz.sms.core.router.domain.dto;

import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.ObjUtil;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

@Schema(description = "文本短信路由签名分组签名新增参数")
@Accessors(chain = true)
@Data
public class TextSmsRouterSignGroupSignAddDTO {

    @Schema(description = "路由签名分组ID")
    @NotNull(message = "路由签名分组ID不能为空")
    private Long routerSignGroupId;

    @Schema(description = "签名")
    @NotEmpty(message = "签名不能为空")
    private String[] signs;

    /**
     * 检测参数
     */
    public void validate() {
        if (ObjUtil.isNull(routerSignGroupId)) {
            throw new MyException("路由签名分组ID不能为空");
        }
        if (ArrayUtil.isEmpty(signs)) {
            throw new MyException("签名不能为空");
        }
    }
}
