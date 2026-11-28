package com.shumi365.digital.system.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import com.shumi365.digital.system.domain.entity.SysLogOperate;

/**
 * 登录日志分页查询
 */
@Schema(description = "登录日志分页查询")
@Data
public class SysLogOperatePageQuery extends AbstractPageQuery<SysLogOperate> {

    @Schema(description = "日志标题")
    private String title;

    @Schema(description = "日志类型")
    private String logType;

    @Schema(description = "ip")
    private String ip;

    @Schema(description = "操作地点")
    private String address;

    @Schema(description = "浏览器类型")
    private String browser;

    @Schema(description = "操作系统")
    private String os;

    @Schema(description = "操作状态（0成功 1失败）")
    private String status;

    @Schema(description = "用户账号")
    private String username;

    @Schema(description = "用户类型")
    private Integer userType;

    @Override
    public LambdaQueryWrapper addLambdaQueryCondition() {
        LambdaQueryWrapper<SysLogOperate> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.like(StrUtil.isNotBlank(title), SysLogOperate::getTitle, StrUtil.trim(title));
        queryWrapper.eq(StrUtil.isNotBlank(logType), SysLogOperate::getLogType, logType);
        queryWrapper.like(StrUtil.isNotBlank(ip), SysLogOperate::getIp, StrUtil.trim(ip));
        queryWrapper.like(StrUtil.isNotBlank(address), SysLogOperate::getAddress, StrUtil.trim(address));
        queryWrapper.eq(StrUtil.isNotBlank(status), SysLogOperate::getStatus, status);
        queryWrapper.eq(StrUtil.isNotBlank(username), SysLogOperate::getUsername, username);
        queryWrapper.eq(ObjUtil.isNotNull(userType), SysLogOperate::getUserType, userType);

        queryWrapper.orderByDesc(SysLogOperate::getCreateTime);

        return queryWrapper;
    }
}
