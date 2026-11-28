package com.shumi365.digital.auth.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import com.shumi365.digital.auth.domain.vo.LoginUser;
import com.shumi365.digital.auth.utils.LoginUtil;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.domain.vo.Result;
import com.shumi365.digital.core.common.enums.YesOrNoStatusEnum;
import com.shumi365.digital.core.common.utils.ResultUtil;
import com.shumi365.digital.system.domain.query.SysMessageUserPageQuery;
import com.shumi365.digital.system.domain.vo.SysMessageSettingVo;
import com.shumi365.digital.system.domain.vo.SysUserMessageVo;
import com.shumi365.digital.system.service.ISysMessageService;
import com.shumi365.digital.system.service.ISysMessageSettingService;
import com.shumi365.digital.system.service.ISysMessageUserService;
import com.shumi365.digital.system.vo.MessageCountVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotNull;

@Slf4j
@RestController
@Tag(name = "消息接口")
@RequestMapping("/message")
public class MessageController {

    @Autowired
    private ISysMessageService sysMessageService;

    @Autowired
    private ISysMessageUserService sysMessageUserService;

    @Autowired
    private ISysMessageSettingService sysMessageSettingService;

    @Operation(summary = "获取未读消息数量")
    @SaCheckLogin
    @GetMapping("/count")
    public Result<MessageCountVo> countMessage() {
        LoginUser loginUser = LoginUtil.getLoginUser();

        SysMessageUserPageQuery pageQuery = new SysMessageUserPageQuery();
        pageQuery.setUserId(loginUser.getUserId());
        pageQuery.setUserType(loginUser.getUserType());
        pageQuery.setReadFlag(YesOrNoStatusEnum.NO.getValue());

        long unreadCount = sysMessageService.count(pageQuery.toLambdaQueryWrapper());

        return ResultUtil.data(new MessageCountVo().setUnreadCount(unreadCount));
    }

    @Operation(summary = "消息分页查询")
    @SaCheckLogin
    @GetMapping("/page")
    public Result<PageVo<SysUserMessageVo>> page(SysMessageUserPageQuery pageQuery) {
        LoginUser loginUser = LoginUtil.getLoginUser();
        pageQuery.setUserId(loginUser.getUserId());
        pageQuery.setUserType(loginUser.getUserType());

        return ResultUtil.data(sysMessageService.listUserMessageByPage(pageQuery));
    }

    @Operation(summary = "获取消息详情，根据消息id")
    @SaCheckLogin
    @GetMapping("/{messageId}")
    public Result<SysUserMessageVo> getMessageInfo(@PathVariable @NotNull Long messageId) {
        return ResultUtil.data(sysMessageService.selectMessageByIdAndUserId(messageId, LoginUtil.getLoginUserId()));
    }

    @Operation(summary = "消息标记已读")
    @SaCheckLogin
    @PutMapping("/{ids}")
    public Result<Void> updateMessageToRead(@PathVariable @NotNull Long[] ids) {
        sysMessageUserService.readMessageUserByIds(LoginUtil.getLoginUserId(), ids);

        return ResultUtil.success("操作成功");
    }

    @Operation(summary = "消息全部标记已读")
    @SaCheckLogin
    @PutMapping
    public Result<Void> updateMessageToReadByUserId() {
        sysMessageUserService.readMessageUserByUserId(LoginUtil.getLoginUserId());

        return ResultUtil.success("操作成功");
    }

    @Operation(summary = "消息删除")
    @SaCheckLogin
    @DeleteMapping("/{ids}")
    public Result<SysUserMessageVo> deleteMessage(@PathVariable @NotNull Long[] ids) {
        LoginUser loginUser = LoginUtil.getLoginUser();
        sysMessageUserService.recycleMessageUserByIds(loginUser.getUserId(), ids);

        return ResultUtil.success("删除成功");
    }

    @Operation(summary = "消息清空")
    @SaCheckLogin
    @DeleteMapping
    public Result<Void> deleteByUserId() {
        LoginUser loginUser = LoginUtil.getLoginUser();
        sysMessageUserService.recycleMessageUserByUserId(loginUser.getUserId());

        return ResultUtil.success("清空成功");
    }

    @Operation(summary = "消息设置查询")
    @SaCheckLogin
    @GetMapping("/setting/{messageType}")
    public Result<SysMessageSettingVo> messageSettingQuery(@PathVariable @NotNull String messageType) {

        return ResultUtil.data(sysMessageSettingService.selectMessageSettingByUserIdAndMessageType(LoginUtil.getLoginUserId(), messageType));
    }

    @Operation(summary = "开启消息")
    @SaCheckLogin
    @PutMapping("/setting/open/{messageType}")
    public Result<Void> open(@PathVariable @NotNull String messageType) {
        sysMessageSettingService.openMessageSettingByUserIdAndMessageType(LoginUtil.getLoginUserId(), messageType);

        return ResultUtil.success("开启成功");
    }

    @Operation(summary = "关闭消息")
    @SaCheckLogin
    @PutMapping("/setting/close/{messageType}")
    public Result<Void> close(@PathVariable @NotNull String messageType) {
        sysMessageSettingService.closeMessageSettingByUserIdAndMessageType(LoginUtil.getLoginUserId(), messageType);

        return ResultUtil.success("关闭成功");
    }
}
