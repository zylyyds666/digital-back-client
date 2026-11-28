package com.shumi365.digital.msg.manage;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.constant.ConfigConstant;
import com.shumi365.digital.core.common.enums.ConfigCategoryEnum;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.msg.manage.impl.ShumiSmsManage;
import com.shumi365.digital.system.domain.vo.SysConfigVo;
import com.shumi365.digital.system.service.ISysConfigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * 工厂模式
 * @author qun
 */
@Component
public class SmsManageFactory {

    @Autowired
    private ISysConfigService sysConfigService;

    @Autowired
    private ShumiSmsManage shumiSmsManage;

    public SmsManage getSmsManage() {

        SysConfigVo smsConfig = sysConfigService.selectByConfigKey(ConfigConstant.SMS_USED);
        if (smsConfig == null || StrUtil.isBlank(smsConfig.getConfigValue())) {
            throw new MyException("您还未配置短信服务");
        }

        String smsType = smsConfig.getConfigValue();
        if (smsType.equals(ConfigCategoryEnum.SMS_SHUMI.getValue())) {
            return shumiSmsManage;
        } else {
            throw new MyException("暂不支持该短信配置，请检查配置");
        }
    }
}
