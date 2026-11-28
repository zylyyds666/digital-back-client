package com.shumi365.digital.system.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import com.shumi365.digital.core.common.utils.SmCryptoUtil;
import com.shumi365.digital.system.domain.entity.SysUser;

/**
 * 用户分页查询
 */
@Schema(description = "用户分页查询")
@Data
public class SysUserPageQuery extends AbstractPageQuery<SysUser> {

    @Schema(description = "用户名")
    private String username;

    @Schema(description = "昵称")
    private String nickname;

    @Schema(description = "手机")
    private String mobile;

    @Schema(description = "邮箱")
    private String email;

    @Schema(description = "用户类型 1系统用户 2求职者用户 3单位用户 4院校用户")
    private Integer userType;

    @Schema(description = "状态 默认0正常 1禁用")
    private Integer status;





    @Override
    public LambdaQueryWrapper addLambdaQueryCondition() {
        LambdaQueryWrapper<SysUser> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(StrUtil.isNotBlank(username), SysUser::getUsername, username);
        queryWrapper.eq(StrUtil.isNotBlank(nickname), SysUser::getNickname, nickname);
        queryWrapper.eq(StrUtil.isNotBlank(mobile), SysUser::getMobile, SmCryptoUtil.doSm4CbcEncrypt(StrUtil.trim(mobile)));
        queryWrapper.eq(StrUtil.isNotBlank(email), SysUser::getEmail, email);
        queryWrapper.eq(ObjUtil.isNotNull(userType), SysUser::getUserType, userType);
        queryWrapper.eq(ObjUtil.isNotNull(status), SysUser::getStatus, status);



        queryWrapper.ge(ObjUtil.isNotNull(getQueryStartDate()), SysUser::getCreateTime, getQueryStartDate());
        queryWrapper.le(ObjUtil.isNotNull(getQueryEndDate()), SysUser::getCreateTime, getQueryEndDate());

        return queryWrapper;
    }
}
