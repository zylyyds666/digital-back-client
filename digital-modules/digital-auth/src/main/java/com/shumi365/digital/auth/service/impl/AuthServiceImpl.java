package com.shumi365.digital.auth.service.impl;

import cn.hutool.captcha.CaptchaUtil;
import cn.hutool.captcha.CircleCaptcha;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.toolkit.IdWorker;
import com.shumi365.digital.auth.domain.dto.*;
import com.shumi365.digital.auth.domain.vo.*;
import com.shumi365.digital.auth.mapper.AuthMapper;
import com.shumi365.digital.auth.service.IAuthService;
import com.shumi365.digital.auth.utils.LoginUtil;
import com.shumi365.digital.auth.wxMiniApp.domain.vo.WxMaPhoneNumberInfo;
import com.shumi365.digital.auth.wxMiniApp.service.IWxMiniAppService;
import com.shumi365.digital.core.common.constant.CommonConstant;
import com.shumi365.digital.core.common.domain.vo.WxMiniAppSetting;
import com.shumi365.digital.core.common.enums.*;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.redis.RedisTemplateHelper;
import com.shumi365.digital.core.common.utils.JacksonUtil;
import com.shumi365.digital.core.common.utils.SmCryptoUtil;
import com.shumi365.digital.core.common.utils.SnowFlakeUtil;
import com.shumi365.digital.core.common.utils.ValidateUtil;
import com.shumi365.digital.core.config.properties.WxMiniAppProperties;
import com.shumi365.digital.msg.async.AsyncMessageUtil;
import com.shumi365.digital.msg.manage.SmsManageFactory;
import com.shumi365.digital.system.domain.dto.SysUserPasswordAddDTO;
import com.shumi365.digital.system.domain.entity.SysUser;
import com.shumi365.digital.system.service.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * 登录鉴权管理接口实现
 *
 * @author qun
 */
@Slf4j
@Service
public class AuthServiceImpl implements IAuthService {

    @Autowired(required = false)
    private AuthMapper baseMapper;

    @Autowired
    private ISysUserService sysUserService;

    @Autowired
    private ISysUserPasswordService sysUserPasswordService;

    @Autowired
    private ISysRoleService sysRoleService;

    @Autowired
    private ISysMenuService sysMenuService;

    @Autowired
    private RedisTemplateHelper redisTemplate;

    @Autowired
    private IWxMiniAppService wxMiniAppService;

    @Autowired(required = false)
    private WxMiniAppProperties wxMiniAppProperties;

    @Autowired
    private SmsManageFactory smsManageFactory;


    @Value("${loginEnvironment}")
    private boolean loginEnvironment;

    @Override
    public AuthPictureCodeVo captchaImage() {
        CircleCaptcha circleCaptcha = CaptchaUtil.createCircleCaptcha(100, 38, 4, 5);

        // 获取验证码的值
        String validCode = circleCaptcha.getCode();
        // 获取验证码的base64
        String captchaCodeBase64 = circleCaptcha.getImageBase64Data();
        // 生成请求号
        String captchaCodeKey = IdWorker.getIdStr();

        // 将请求号作为key，验证码的值作为value放到redis，用于校验，5分钟有效
        redisTemplate.set(CommonConstant.CAPTCHA_CODE_KEY + captchaCodeKey, validCode, 5L, TimeUnit.MINUTES);

        AuthPictureCodeVo authPictureCodeVo = new AuthPictureCodeVo();
        // 将base64返回前端
        authPictureCodeVo.setCaptchaCodeBase64(captchaCodeBase64);
        // 将唯一标识返回前端
        authPictureCodeVo.setCaptchaCodeKey(captchaCodeKey);

        System.out.println("validCode：" + validCode);

        return authPictureCodeVo;
    }

    @Override
    public AuthPhoneCodeVo captchaSms(AuthPhoneCaptchaDTO authPhoneCaptchaDTO) {
        if (null == authPhoneCaptchaDTO) {
            throw new MyException("参数不能为空");
        }
        authPhoneCaptchaDTO.validate();

        // 校验图片验证码
        validPictureCaptchaCodeParam(authPhoneCaptchaDTO.getCaptchaCodeKey(), authPhoneCaptchaDTO.getCaptchaCode());

        String mobile = authPhoneCaptchaDTO.getMobile();

        // 生成手机验证码的值，随机6为数字
        String phoneValidCode = RandomUtil.randomNumbers(6);
        // 生成手机验证码的唯一标识
        String phoneValidCodeKey = IdWorker.getIdStr();

        Map<String, String> paramsMap = new HashMap<>();
        paramsMap.put("code", phoneValidCode);
        String smsContent = AsyncMessageUtil.createMessageContent(MessageTemplateSmsEnum.sys_captcha.getDescription(), paramsMap);
        smsManageFactory.getSmsManage().sendSms(MessageTemplateTypeEnum.sys_captcha.getDescription(), mobile, smsContent);

        redisTemplate.set(CommonConstant.CAPTCHA_CODE_SMS_KEY + mobile + StrUtil.UNDERLINE + phoneValidCodeKey, phoneValidCode, 5L, TimeUnit.MINUTES);

        return new AuthPhoneCodeVo().setCaptchaCodeKey(phoneValidCodeKey);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void registerByPhone(AuthRegisterByPhoneDTO authRegisterByPhoneDTO) {
        if (null == authRegisterByPhoneDTO) {
            throw new MyException("参数不能为空");
        }
        authRegisterByPhoneDTO.validate();
        authRegisterByPhoneDTO.validateUserTypeForBusiness();

        String mobile = authRegisterByPhoneDTO.getMobile();
        Integer userType = authRegisterByPhoneDTO.getUserType();
        if (loginEnvironment){
            // 校验短信验证码
            validPhoneCaptchaCodeParam(mobile, authRegisterByPhoneDTO.getCaptchaCodeKey(), authRegisterByPhoneDTO.getCaptchaCode());
        }

        // 检测是否唯一
        sysUserService.checkMobileUnique(null, userType, mobile);

        // 注册用户
        registerUser(BeanUtil.copyProperties(authRegisterByPhoneDTO, AuthRegisterUserDTO.class));
    }

    @Transactional(rollbackFor = Exception.class)
    public SysUser registerUser(AuthRegisterUserDTO authRegisterUserDTO) {
        if (null == authRegisterUserDTO) {
            throw new MyException("参数不能为空");
        }
        authRegisterUserDTO.validate();

        String mobile = authRegisterUserDTO.getMobile();
        Integer userType = authRegisterUserDTO.getUserType();

        SysUser sysUser = new SysUser();

        String username = "";
        try {
            boolean usernameFlag = false;
            while (!usernameFlag) {
                username = ValidateUtil.randomUsername();
                if (!sysUserService.existsByUsername(null, userType, username)) {
                    usernameFlag = true;
                }
            }
        } catch (Exception e) {

        }
        sysUser.setUsername(username);
        if (StrUtil.isBlank(authRegisterUserDTO.getPassword())) {
            // 当密码为空时，自动生成
            sysUser.setPassword(SmCryptoUtil.passwordEncryption(ValidateUtil.randomPassword()));
        } else {
            String passwordDecrypt = SmCryptoUtil.doSm2Decrypt(authRegisterUserDTO.getPassword());
            if (StrUtil.isBlank(passwordDecrypt)) {
                throw new MyException("密码解密失败");
            }
            // 校验密码是否符合规则
            ValidateUtil.checkPassword(passwordDecrypt);

            sysUser.setPassword(SmCryptoUtil.passwordEncryption(passwordDecrypt));
        }
        sysUser.setMobile(mobile);
        sysUser.setUserType(authRegisterUserDTO.getUserType());

        if (ObjUtil.equal(UserTypeEnum.UNIT.getValue(), userType)) {

        } else if (ObjUtil.equal(UserTypeEnum.AGENT.getValue(), userType)) {

        }

        sysUserService.save(sysUser);

        return sysUser;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public AuthLoginVo loginByUsername(AuthAccountPasswordLoginDTO authAccountPasswordLoginDTO) {
        if (null == authAccountPasswordLoginDTO) {
            throw new MyException("参数不能为空");
        }

        authAccountPasswordLoginDTO.validate();
        if (loginEnvironment){
            if (ValidateUtil.isMobile(authAccountPasswordLoginDTO.getUsername())) {
                //短信验证码
                validPhoneCaptchaCodeParam(authAccountPasswordLoginDTO.getUsername(), authAccountPasswordLoginDTO.getCaptchaCodeKey(), authAccountPasswordLoginDTO.getCaptchaCode());
            } else {
                LoginUser byUsername = findByUsername(authAccountPasswordLoginDTO.getUsername(), authAccountPasswordLoginDTO.getUserType());

                //短信验证码
                validPhoneCaptchaCodeParam(byUsername.getMobile(), authAccountPasswordLoginDTO.getCaptchaCodeKey(), authAccountPasswordLoginDTO.getCaptchaCode());
            }
        }



        // 校验图片验证码
//        validPictureCaptchaCodeParam(authAccountPasswordLoginDTO.getCaptchaCodeKey(), authAccountPasswordLoginDTO.getCaptchaCode());

        // 账号
        String username = authAccountPasswordLoginDTO.getUsername();
        // 密码
        String password = authAccountPasswordLoginDTO.getPassword();
        // 用户类型
        Integer userType = authAccountPasswordLoginDTO.getUserType();
        // 设备类型
        String deviceType = authAccountPasswordLoginDTO.getDeviceType();

        // 校验密码失败次数
        String loginFailKey = RedisCacheKeyEnum.login_fail_flag.getValue() + username;
        String loginTimeKey = RedisCacheKeyEnum.login_time_limit + username;

        String valueFailFlag = redisTemplate.get(loginFailKey);
        if (StrUtil.isNotBlank(valueFailFlag)) {
            Long timeRest = redisTemplate.getExpire(loginFailKey, TimeUnit.MINUTES);
            // 超过限制次数
            throw new MyException("登录错误次数超过限制，请" + timeRest + "分钟后再试");
        }

        // SM2解密并获得前端传来的密码哈希值
        String passwordDecrypt = SmCryptoUtil.doSm2Decrypt(password);
        if (StrUtil.isBlank(passwordDecrypt)) {
            // 记录密码错误次数
            String valueTime = redisTemplate.get(loginTimeKey);
            if (StrUtil.isBlank(valueTime)) {
                valueTime = "0";
            }
            // 获取已登录错误次数
            Integer loginFailTime = Integer.parseInt(valueTime) + 1;
            redisTemplate.set(loginTimeKey, loginFailTime.toString(), CommonConstant.loginAfterTime, TimeUnit.MINUTES);
            if (loginFailTime >= CommonConstant.loginTimeLimit) {
                redisTemplate.set(loginFailKey, "FAIL", CommonConstant.loginAfterTime, TimeUnit.MINUTES);
            }
            int restLoginTime = CommonConstant.loginTimeLimit - loginFailTime;
            if (restLoginTime > 0 && restLoginTime <= CommonConstant.LOGIN_FAIL_TIP_TIME) {
                throw new MyException("账号或密码错误，还有" + restLoginTime + "次尝试机会");
            } else if (restLoginTime <= 0) {
                throw new MyException("登录错误次数超过限制，请" + CommonConstant.loginAfterTime + "分钟后再试");
            }

            throw new MyException("密码解密失败");
        }
        // 密码做哈希值
        String passwordHash = SmCryptoUtil.passwordEncryption(passwordDecrypt);

        LoginUser loginUser = null;
        if (ValidateUtil.isMobile(username)) {
            loginUser = findByMobile(username, userType);
        } else {
            loginUser = findByUsername(username, userType);
        }
//        if (!loginEnvironment){
//            passwordHash = loginUser.getPassword();
//        }
        if (null == loginUser || !StrUtil.equals(loginUser.getPassword(), passwordHash)) {
            // 记录密码错误次数
            String valueTime = redisTemplate.get(loginTimeKey);
            if (StrUtil.isBlank(valueTime)) {
                valueTime = "0";
            }
            // 获取已登录错误次数
            Integer loginFailTime = Integer.parseInt(valueTime) + 1;
            redisTemplate.set(loginTimeKey, loginFailTime.toString(), CommonConstant.loginAfterTime, TimeUnit.MINUTES);
            if (loginFailTime >= CommonConstant.loginTimeLimit) {
                redisTemplate.set(loginFailKey, "FAIL", CommonConstant.loginAfterTime, TimeUnit.MINUTES);
            }
            int restLoginTime = CommonConstant.loginTimeLimit - loginFailTime;
            if (restLoginTime > 0 && restLoginTime <= CommonConstant.LOGIN_FAIL_TIP_TIME) {
                throw new MyException("账号或密码错误，还有" + restLoginTime + "次尝试机会");
            } else if (restLoginTime <= 0) {
                throw new MyException("登录错误次数超过限制，请" + CommonConstant.loginAfterTime + "分钟后再试");
            }

            throw new MyException(AuthExceptionEnum.PWD_ERROR.getValue());
        }


        // 执行登录
        String tokenValue = LoginUtil.login(loginUser, deviceType);

        return new AuthLoginVo().setToken(tokenValue);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public AuthLoginVo loginByMobile(AuthMobileCaptchaLoginDTO authMobileCaptchaLoginDTO) {
        if (null == authMobileCaptchaLoginDTO) {
            throw new MyException("参数不能为空");
        }
        authMobileCaptchaLoginDTO.validate();
        if (loginEnvironment){
            // 校验短信验证码
            validPhoneCaptchaCodeParam(authMobileCaptchaLoginDTO.getMobile(), authMobileCaptchaLoginDTO.getCaptchaCodeKey(), authMobileCaptchaLoginDTO.getCaptchaCode());
        }


        // 手机号
        String mobile = authMobileCaptchaLoginDTO.getMobile();
        // 用户类型
        Integer userType = authMobileCaptchaLoginDTO.getUserType();
        // 设备类型
        String deviceType = authMobileCaptchaLoginDTO.getDeviceType();

        LoginUser loginUser = findByMobile(mobile, userType);

        // 执行登录
        String tokenValue = LoginUtil.login(loginUser, deviceType);

        return new AuthLoginVo().setToken(tokenValue);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public AuthLoginVo loginAndRegisterByMobile(AuthMobileCaptchaLoginDTO authMobileCaptchaLoginDTO) {
        if (null == authMobileCaptchaLoginDTO) {
            throw new MyException("参数不能为空");
        }
        authMobileCaptchaLoginDTO.validate();

        // 校验短信验证码
        validPhoneCaptchaCodeParam(authMobileCaptchaLoginDTO.getMobile(), authMobileCaptchaLoginDTO.getCaptchaCodeKey(), authMobileCaptchaLoginDTO.getCaptchaCode());

        // 手机号
        String mobile = authMobileCaptchaLoginDTO.getMobile();
        // 用户类型
        Integer userType = authMobileCaptchaLoginDTO.getUserType();
        // 设备类型
        String deviceType = authMobileCaptchaLoginDTO.getDeviceType();

        LoginUser loginUser = findByMobile(mobile, userType);
        if (null == loginUser) {
            // 不存在账号，自动注册
            AuthRegisterUserDTO authRegisterUserDTO = new AuthRegisterUserDTO();
            authRegisterUserDTO.setMobile(mobile);
            authRegisterUserDTO.setUserType(userType);

            SysUser sysUser = registerUser(authRegisterUserDTO);

            loginUser = BeanUtil.copyProperties(sysUser, LoginUser.class);
            loginUser.setUserId(sysUser.getId());
        }

        // 执行登录
        String tokenValue = LoginUtil.login(loginUser, deviceType);

        return new AuthLoginVo().setToken(tokenValue);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public AuthLoginVo xcxLogin(AuthMiniMobileLoginDTO authMiniMobileLoginDTO) {
        if (null == authMiniMobileLoginDTO) {
            throw new MyException("参数code不能为空");
        }
        authMiniMobileLoginDTO.validate();

        String code = authMiniMobileLoginDTO.getCode();
        // 手机号
        String mobile = "";
        // 用户类型
        Integer userType = authMiniMobileLoginDTO.getUserType();
        // 设备类型
        String deviceType = authMiniMobileLoginDTO.getDeviceType();
        try {
            WxMaPhoneNumberInfo wxMaPhoneNumberInfo = wxMiniAppService.getPhoneNumber(authMiniMobileLoginDTO.getWxMiniAppType(), authMiniMobileLoginDTO.getCode());
            if (null == wxMaPhoneNumberInfo) {
                throw new MyException("手机号验证失败");
            }

            mobile = wxMaPhoneNumberInfo.getPurePhoneNumber();
            /*System.out.println("accessToken:" + maService.getAccessToken());

            WxMaPhoneNumberInfo wxMaPhoneNumberInfo = wxMaUserService.getPhoneNoInfo(code);
            if (null == wxMaPhoneNumberInfo) {
                throw new MyException("手机号验证失败");
            }
            mobile = wxMaPhoneNumberInfo.getPurePhoneNumber();*/
        } catch (Exception e) {
            throw new MyException(e.getMessage());
        }

        if (StrUtil.isBlank(mobile)) {
            throw new MyException("获取手机号失败");
        }

        LoginUser loginUser = findByMobile(mobile, userType);
        if (null == loginUser) {
            // 不存在账号，自动注册
            AuthRegisterUserDTO authRegisterUserDTO = new AuthRegisterUserDTO();
            authRegisterUserDTO.setMobile(mobile);
            authRegisterUserDTO.setUserType(userType);

            SysUser sysUser = registerUser(authRegisterUserDTO);

            loginUser = BeanUtil.copyProperties(sysUser, LoginUser.class);
            loginUser.setUserId(sysUser.getId());
        }

        // 执行登录
        String tokenValue = LoginUtil.login(loginUser, deviceType);

        return new AuthLoginVo().setToken(tokenValue);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void xcxAuthorizationLogin(Long userId, String uuid) {
        if (ObjUtil.isNull(userId)) {
            throw new MyException("用户id不能为空");
        }
        if (StrUtil.isBlank(uuid)) {
            throw new MyException("参数uuid不能为空");
        }

        String redisKey = String.format(CommonConstant.AUTHORIZATION_UUID_KEY, uuid);
        String value = redisTemplate.get(redisKey);
        if (StrUtil.isBlank(value)) {
            throw new MyException("二维码已失效，请重新扫码");
        }
        AuthLoginQRCodeResultVo resultVo = JacksonUtil.from(value, AuthLoginQRCodeResultVo.class);
        if (ObjUtil.equals(1, resultVo.getStatus())) {
            throw new MyException("二维码已失效，请重新扫码");
        }

        LoginUser loginUser = findByUserId(userId);
        if (null == loginUser) {
            throw new MyException(AuthExceptionEnum.ACCOUNT_ERROR.getValue());
        }

        // 执行登录
        String tokenValue = LoginUtil.login(loginUser, AuthDeviceTypeEnum.PC.getValue());

        resultVo.setStatus(YesOrNoStatusEnum.YES.getValue());
        resultVo.setToken(tokenValue);
        redisTemplate.set(redisKey, JacksonUtil.to(resultVo), 10L, TimeUnit.MINUTES);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public AuthLoginQRCodeVo getMiniAppLoginQRCode(Integer userType) {
        if (ObjUtil.isNull(userType)) {
            throw new MyException("用户类型不能为空");
        }
        UserTypeEnum.validate(userType);

        String wxMiniAppType = "";
        if (ObjUtil.equal(UserTypeEnum.UNIT.getValue(), userType)) {
            wxMiniAppType = WxMiniAppTypeEnum.unit.getValue();
        } else if (ObjUtil.equal(UserTypeEnum.AGENT.getValue(), userType)) {
            wxMiniAppType = WxMiniAppTypeEnum.university.getValue();
        } else {
            throw new MyException("不支持的微信小程序类型");
        }

        String uuid = SnowFlakeUtil.nextIdStr();

        WxMiniAppSetting wxMiniAppSetting = wxMiniAppProperties.getWxMiniAppSettingByType(wxMiniAppType);

        GetUnlimitedQRCodeDTO getUnlimitedQRCodeDTO = new GetUnlimitedQRCodeDTO();
        getUnlimitedQRCodeDTO.setWxMiniAppType(wxMiniAppType);
        getUnlimitedQRCodeDTO.setScene(uuid);
        getUnlimitedQRCodeDTO.setPage(wxMiniAppSetting.getPage());
        getUnlimitedQRCodeDTO.setCheckPath(wxMiniAppSetting.isCheckPath());
        getUnlimitedQRCodeDTO.setEnvVersion(wxMiniAppSetting.getEnvVersion());

        String base64 = wxMiniAppService.getUnlimitedQRCode(getUnlimitedQRCodeDTO);

        AuthLoginQRCodeResultVo resultVo = new AuthLoginQRCodeResultVo();
        resultVo.setUuid(uuid);
        String redisKey = String.format(CommonConstant.AUTHORIZATION_UUID_KEY, uuid);
        redisTemplate.set(redisKey, JacksonUtil.to(resultVo), 10L, TimeUnit.MINUTES);

        AuthLoginQRCodeVo authLoginQRCodeVo = new AuthLoginQRCodeVo();
        authLoginQRCodeVo.setUuid(uuid);
        authLoginQRCodeVo.setBase64(base64);

        return authLoginQRCodeVo;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public AuthLoginQRCodeResultVo getMiniAppLoginQRCodeResult(String uuid) {
        if (StrUtil.isBlank(uuid)) {
            throw new MyException("uuid不能为空");
        }

        String redisKey = String.format(CommonConstant.AUTHORIZATION_UUID_KEY, uuid);
        String value = redisTemplate.get(redisKey);
        if (StrUtil.isBlank(value)) {
            throw new MyException("二维码已失效");
        }

        return JacksonUtil.from(value, AuthLoginQRCodeResultVo.class);
    }

    @Override
    public void updateScanQRCodesState(String uuid) {
        AuthLoginQRCodeResultVo resultVo = new AuthLoginQRCodeResultVo();
        resultVo.setUuid(uuid);
        resultVo.setStatus(2);
        String redisKey = String.format(CommonConstant.AUTHORIZATION_UUID_KEY, uuid);
        redisTemplate.set(redisKey, JacksonUtil.to(resultVo), 10L, TimeUnit.MINUTES);
    }

    @Override
    public LoginUser findByUserId(Long userId) {
        LoginUser loginUser = baseMapper.findByUserId(userId);
        convertDict(loginUser);

        return loginUser;
    }

    @Override
    public LoginUser findByUsername(String username, Integer userType) {
        LoginUser loginUser = baseMapper.findByUsername(username, userType);
        convertDict(loginUser);

        return loginUser;
    }

    @Override
    public LoginUser findByMobile(String mobile, Integer userType) {
        LoginUser loginUser = baseMapper.findByMobile(SmCryptoUtil.doSm4CbcEncrypt(mobile), userType);
        convertDict(loginUser);

        return loginUser;
    }

    @Override
    public LoginUser findByEmail(String email, Integer userType) {
        LoginUser loginUser = baseMapper.findByEmail(email, userType);
        convertDict(loginUser);

        return loginUser;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void resetPasswordByMobile(AuthFindPasswordByPhoneDTO authFindPasswordByPhoneDTO) {
        if (null == authFindPasswordByPhoneDTO) {
            throw new MyException("参数不能为空");
        }
        authFindPasswordByPhoneDTO.validate();

        // 校验短信验证码
        validPhoneCaptchaCodeParam(authFindPasswordByPhoneDTO.getMobile(), authFindPasswordByPhoneDTO.getCaptchaCodeKey(), authFindPasswordByPhoneDTO.getCaptchaCode());

        LoginUser loginUser = findByMobile(authFindPasswordByPhoneDTO.getMobile(), authFindPasswordByPhoneDTO.getUserType());
        if (null == loginUser) {
            throw new MyException(AuthExceptionEnum.ACCOUNT_ERROR.getValue());
        }

        String passwordDecrypt = SmCryptoUtil.doSm2Decrypt(authFindPasswordByPhoneDTO.getNewPassword());
        if (StrUtil.isBlank(passwordDecrypt)) {
            throw new MyException("密码解密失败");
        }
        String rePasswordDecrypt = SmCryptoUtil.doSm2Decrypt(authFindPasswordByPhoneDTO.getReNewPassword());
        if (StrUtil.isBlank(passwordDecrypt)) {
            throw new MyException("重复密码解密失败");
        }
        if (!StrUtil.equals(passwordDecrypt, rePasswordDecrypt)) {
            throw new MyException("二次密码不一致");
        }
        // 校验密码是否符合规则
        ValidateUtil.checkPassword(passwordDecrypt);

        String passwordHash = SmCryptoUtil.passwordEncryption(passwordDecrypt);
        baseMapper.updateUserPassword(loginUser.getUserId(), passwordHash);

        // 添加密码记录
        sysUserPasswordService.addSysUserPassword(new SysUserPasswordAddDTO().setUserId(loginUser.getUserId()).setPassword(passwordHash));
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void updatePasswordByUserId(AuthUpdatePasswordDTO authUpdatePasswordDTO) {
        if (null == authUpdatePasswordDTO) {
            throw new MyException("参数不能为空");
        }
        authUpdatePasswordDTO.validate();
        Long userId = authUpdatePasswordDTO.getUserId();

        LoginUser loginUser = findByUserId(userId);
        if (null == loginUser) {
            throw new MyException(AuthExceptionEnum.ACCOUNT_ERROR.getValue());
        }

        // SM2解密
        String oldPasswordDecrypt = SmCryptoUtil.doSm2Decrypt(authUpdatePasswordDTO.getPassword());
        if (StrUtil.isBlank(oldPasswordDecrypt)) {
            throw new MyException("旧密码解密失败");
        }
        String newPasswordDecrypt = SmCryptoUtil.doSm2Decrypt(authUpdatePasswordDTO.getNewPassword());
        if (StrUtil.isBlank(newPasswordDecrypt)) {
            throw new MyException("新密码解密失败");
        }
        String reNewPasswordDecrypt = SmCryptoUtil.doSm2Decrypt(authUpdatePasswordDTO.getReNewPassword());
        if (StrUtil.isBlank(newPasswordDecrypt)) {
            throw new MyException("新密码解密失败");
        }
        if (!StrUtil.equals(newPasswordDecrypt, reNewPasswordDecrypt)) {
            throw new MyException("二次新密码不一致");
        }

        // 校验密码是否符合规则
        ValidateUtil.checkPassword(newPasswordDecrypt);

        // 密码加密hash值
        String oldPasswordHash = SmCryptoUtil.passwordEncryption(oldPasswordDecrypt);

        if (!StrUtil.equals(loginUser.getPassword(), oldPasswordHash)) {
            throw new MyException(AuthExceptionEnum.PWD_ERROR.getValue());
        }
        // 密码加密hash值
        String newPasswordHash = SmCryptoUtil.passwordEncryption(newPasswordDecrypt);

        // 校验密码是否存在密码记录中
        boolean exists = sysUserPasswordService.existsTecently(userId, newPasswordHash);
        if (exists) {
            throw new MyException(AuthExceptionEnum.PWD_REPEAT.getValue());
        }

        baseMapper.updateUserPassword(userId, newPasswordHash);

        // 添加密码记录
        sysUserPasswordService.addSysUserPassword(new SysUserPasswordAddDTO().setUserId(loginUser.getUserId()).setPassword(newPasswordHash));
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void updatePhoneByUserId(AuthUpdatePhoneDTO authUpdatePhoneDTO) {
        if (null == authUpdatePhoneDTO) {
            throw new MyException("参数不能为空");
        }
        authUpdatePhoneDTO.validate();
        Long userId = authUpdatePhoneDTO.getUserId();
        String mobile = authUpdatePhoneDTO.getMobile();

        // 校验短信验证码
        validPhoneCaptchaCodeParam(mobile, authUpdatePhoneDTO.getCaptchaCodeKey(), authUpdatePhoneDTO.getCaptchaCode());

        LoginUser loginUser = findByUserId(userId);
        if (null == loginUser) {
            throw new MyException(AuthExceptionEnum.ACCOUNT_ERROR.getValue());
        }
        if (StrUtil.equals(authUpdatePhoneDTO.getMobile(), loginUser.getMobile())) {
            throw new MyException("新手机号不能和旧手机号相同");
        }
        // 校验手机号是否已存在
        sysUserService.checkMobileUnique(null, loginUser.getUserType(), authUpdatePhoneDTO.getMobile());

        baseMapper.updateUserMobile(loginUser.getUserId(), SmCryptoUtil.doSm4CbcEncrypt(mobile));
    }

    @Override
    public void updateLoginUser(AuthUpdateLoginUserDTO authUpdateLoginUserDTO) {
        if (null == authUpdateLoginUserDTO) {
            return;
        }
        baseMapper.updateLoginUser(authUpdateLoginUserDTO);
    }

    @Override
    public void saveLogLogin(AuthLogLoginDTO authLogLoginDTO) {
        if (null == authLogLoginDTO) {
            return;
        }

        baseMapper.insertLogLogin(authLogLoginDTO);
    }

    @Override
    public LoginUser getLoginUser() {
        LoginUser loginUser = LoginUtil.getLoginUser();
        loginUser.setPassword(null);

        return loginUser;
    }

    /**
     * 校验图片验证码参数
     *
     * @param captchaCodeKey
     * @param captchaCode
     */
    private void validPictureCaptchaCodeParam(String captchaCodeKey, String captchaCode) {
        if (StrUtil.isBlank(captchaCode)) {
            throw new MyException("图片验证码不能为空");
        }
        if (StrUtil.isBlank(captchaCodeKey)) {
            throw new MyException("唯一标识不能为空");
        }

        String redisKey = CommonConstant.CAPTCHA_CODE_KEY + captchaCodeKey;
        String redisCode = redisTemplate.get(redisKey);
        if (StrUtil.isBlank(redisCode)) {
            throw new MyException("图形验证码已过期");
        }

        if (!StrUtil.equalsIgnoreCase(redisCode, captchaCode)) {
            throw new MyException("图形验证码错误");
        }

        // 移除该验证码
        redisTemplate.delete(redisKey);
    }


    /**
     * 校验短信验证码参数
     *
     * @param mobile
     * @param captchaCodeKey
     * @param captchaCode
     */
    private void validPhoneCaptchaCodeParam(String mobile, String captchaCodeKey, String captchaCode) {
        if (StrUtil.isBlank(mobile)) {
            throw new MyException("手机号不能为空");
        }
        if (StrUtil.isBlank(captchaCode)) {
            throw new MyException("图片验证码不能为空");
        }
        if (StrUtil.isBlank(captchaCodeKey)) {
            throw new MyException("唯一标识不能为空");
        }

        String redisKey = CommonConstant.CAPTCHA_CODE_SMS_KEY + mobile + StrUtil.UNDERLINE + captchaCodeKey;
        String redisCode = redisTemplate.get(redisKey);
        if (StrUtil.isBlank(redisCode)) {
            throw new MyException("短信验证码已过期");
        }

        if (!StrUtil.equalsIgnoreCase(redisCode, captchaCode)) {
            throw new MyException("短信验证码错误");
        }

        // 移除该验证码
        redisTemplate.delete(redisKey);
    }

    private void convertDict(List<LoginUser> list) {
        if (CollUtil.isNotEmpty(list)) {
            list.stream().forEach((LoginUser loginUser) -> {
                convertDict(loginUser);
            });
        }
    }

    private void convertDict(LoginUser loginUser) {
        if (null == loginUser) {
            return;
        }

        loginUser.setMobile(SmCryptoUtil.doSm4CbcDecrypt(loginUser.getMobile()));

        if (ObjUtil.equal(UserTypeEnum.SYSTEM.getValue(), loginUser.getUserType())) {
            // 查询角色
            List<String> roleCodes = sysRoleService.selectRoleCodesByUserId(loginUser.getUserId());
            if (CollUtil.isNotEmpty(roleCodes)) {
                loginUser.setRoles(ArrayUtil.removeBlank(ArrayUtil.toArray(roleCodes, String.class)));
            }

            // 查询权限
            List<String> menuPermissions = sysMenuService.selectMenuPermissionsByUserId(loginUser.getUserId());
            if (CollUtil.isNotEmpty(menuPermissions)) {
                loginUser.setPermissions(ArrayUtil.removeBlank(ArrayUtil.toArray(menuPermissions, String.class)));
            }
        }
    }
}
