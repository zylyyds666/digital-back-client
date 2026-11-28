package com.shumi365.digital.core.common.constant;

/**
 * 常量
 * @author qun
 */
public interface CommonConstant {




    /**
     * 用户默认头像
     */
    String USER_DEFAULT_AVATAR = "https://ooo.0o0.ooo/2019/04/28/5cc5a71a6e3b6.png";



    /**
     * 正常状态/启动
     */
    Integer STATUS_NORMAL = 0;

    /**
     * 禁用状态/关闭
     */
    Integer STATUS_DISABLE = 1;

    /**
     * 登录日志类型：登录
     */
    String LOG_TYPE_LOGIN_IN = "1";

    /**
     * 登录日志类型：操作
     */
    String LOG_TYPE_OPERATE = "2";



    /**
     * 限流前缀
     */
    String LIMIT_PRE = "LIMIT:";

    /**
     * 限流标识
     */
    String LIMIT_ALL = "LIMIT_ALL";

    /**
     * 顶部菜单类型权限
     */
    Integer PERMISSION_NAV = -1;

    /**
     * 页面类型权限
     */
    Integer PERMISSION_PAGE = 0;

    /**
     * 操作类型权限
     */
    Integer PERMISSION_OPERATION = 1;

    /**
     * 2级菜单
     */
    Integer LEVEL_TWO = 2;

    /**
     * wechat登录
     */
    Integer SOCIAL_TYPE_WECHAT = 1;

    /**
     * 短信验证码key前缀
     */
    String PRE_SMS = "PRE_SMS:";

    /**
     * 邮件验证码key前缀
     */
    String PRE_EMAIL = "PRE_EMAIL:";

    /**
     * 图片验证码 redis key
     */
    String CAPTCHA_CODE_KEY = "captcha_code:";

    /**
     * 手机验证码 redis key
     */
    String CAPTCHA_CODE_SMS_KEY = "captcha_code_sms:";

    /**
     * 手机验证码 redis key
     */
    String AUTHORIZATION_UUID_KEY = "authorization:uuid:%s";

    /**
     * 密码连续错误次数提示
     */
    int LOGIN_FAIL_TIP_TIME = 3;

    /**
     * 限制用户登陆错误次数（次）
     */
    Integer loginTimeLimit = 5;

    /**
     * 错误超过次数后多少分钟后才能继续登录（分钟）
     */
    Integer loginAfterTime = 30;
}
