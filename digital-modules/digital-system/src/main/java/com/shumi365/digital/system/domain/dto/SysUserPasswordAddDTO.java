package com.shumi365.digital.system.domain.dto;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;
import com.shumi365.digital.core.common.exception.MyException;

@Schema(description = "用户密码记录添加参数")
@Accessors(chain = true)
@Data
public class SysUserPasswordAddDTO {

    @Schema(description = "用户Id")
    private Long userId;

    @Schema(description = "密码")
    private String password;

    /**
     * 检测参数
     * @param
     */
    public void validate() {
        if (ObjUtil.isNull(userId)) {
            throw new MyException("用户Id不能为空");
        }
        if (StrUtil.isBlank(password)) {
            throw new MyException("密码不能为空");
        }
    }
}
