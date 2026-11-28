package com.shumi365.digital.auth.listener;

import cn.dev33.satoken.listener.SaTokenListenerForSimple;
import cn.dev33.satoken.stp.SaLoginModel;
import cn.hutool.core.convert.Convert;
import cn.hutool.extra.servlet.ServletUtil;
import lombok.extern.slf4j.Slf4j;
import com.shumi365.digital.auth.domain.dto.AuthUpdateLoginUserDTO;
import com.shumi365.digital.auth.service.IAuthService;
import com.shumi365.digital.core.common.utils.IpRegionUtil;
import com.shumi365.digital.core.common.utils.ServletUtils;
import com.shumi365.digital.system.service.ISysLogLoginService;
import com.shumi365.digital.system.service.ISysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpServletRequest;
import java.util.Date;

/**
 * 自定义登录监听器
 **/
@Slf4j
@Component
public class AuthListener extends SaTokenListenerForSimple {

    @Autowired
    private IAuthService authService;

    @Autowired
    private ISysLogLoginService sysLogLoginService;

    @Autowired
    private ISysUserService sysUserService;

    /** 每次登录时触发 */
    @Override
    public void doLogin(String loginType, Object loginId, String tokenValue, SaLoginModel loginModel)  {
        try {
            HttpServletRequest request = ServletUtils.getRequest();
            String ip = ServletUtil.getClientIP(request);
//            UserAgent userAgent = UserAgentUtil.parse(request.getHeader("user-agent"));

            AuthUpdateLoginUserDTO authUpdateLoginUserDTO = new AuthUpdateLoginUserDTO();
            authUpdateLoginUserDTO.setUserId(Convert.toLong(loginId));
            authUpdateLoginUserDTO.setLoginIp(ip);
            authUpdateLoginUserDTO.setLoginAddress(IpRegionUtil.getBriefLocationByIp(ip));
            authUpdateLoginUserDTO.setLoginDevice(loginModel.getDevice());
            authUpdateLoginUserDTO.setLoginTime(new Date());

            // 更新用户的登录时间和登录ip等信息
            authService.updateLoginUser(authUpdateLoginUserDTO);
        } catch (Exception e) {
            log.error("登录监听器异常", e);
        }
    }

    /** 每次注销时触发 */
    @Override
    public void doLogout(String loginType, Object loginId, String tokenValue) {
        try {
            log.info("退出登录, loginType:{}, loginId:{}", loginType, loginId);
        } catch (Exception e) {
            log.error("注销监听器异常", e);
        }
    }
}
