package com.shumi365.digital.system.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.constant.ConfigConstant;
import com.shumi365.digital.core.common.domain.dto.*;
import com.shumi365.digital.core.common.domain.vo.*;
import com.shumi365.digital.core.common.enums.ConfigCategoryEnum;
import com.shumi365.digital.core.common.enums.ConfigTypeEnum;
import com.shumi365.digital.core.common.enums.WxMiniAppTypeEnum;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.JacksonUtil;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import com.shumi365.digital.system.domain.dto.SysConfigAddDTO;
import com.shumi365.digital.system.domain.dto.SysConfigUpdateDTO;
import com.shumi365.digital.system.domain.entity.SysConfig;
import com.shumi365.digital.system.domain.query.SysConfigPageQuery;
import com.shumi365.digital.system.domain.vo.SysConfigVo;
import com.shumi365.digital.system.mapper.SysConfigMapper;
import com.shumi365.digital.system.service.ISysConfigService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 系统参数接口实现
 *
 * @author qun
 */
@Slf4j
@Service
public class SysConfigServiceImpl extends BaseServiceImpl<SysConfigMapper, SysConfig> implements ISysConfigService {

    @Override
    public PageVo<SysConfigVo> listByPage(SysConfigPageQuery sysConfigPageQuery) {
        Page<SysConfig> page = this.page(sysConfigPageQuery.toPage(), sysConfigPageQuery.toLambdaQueryWrapper());
        List<SysConfigVo> records = BeanUtil.copyToList(page.getRecords(), SysConfigVo.class);
        return PageVoUtil.create(records, page.getTotal());
    }

    @Override
    public SysConfigVo selectByConfigId(Long configId) {
        return BeanUtil.copyProperties(baseMapper.selectById(configId), SysConfigVo.class);
    }

    @Override
    public SysConfigVo selectByConfigKey(String configKey) {
        return BeanUtil.copyProperties(baseMapper.selectByConfigKey(configKey), SysConfigVo.class);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void addSysConfig(SysConfigAddDTO sysConfigAddDTO) {
        if (null == sysConfigAddDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        sysConfigAddDTO.validate();
        // 检测参数健是否唯一
        checkConfigKeyUnique(null, sysConfigAddDTO.getConfigKey());

        SysConfig sysConfig = BeanUtil.toBean(sysConfigAddDTO, SysConfig.class);
        this.save(sysConfig);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void updateSysConfig(SysConfigUpdateDTO sysConfigUpdateDTO) {
        if (null == sysConfigUpdateDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        sysConfigUpdateDTO.validate();
        Long id = sysConfigUpdateDTO.getId();
        SysConfig sysConfig = this.getById(id);
        if (null == sysConfig) {
            throw new MyException("数据不存在,id:{}", id);
        }

        if (ConfigConstant.CONFIG_TYPE_INNER.equals(sysConfig.getConfigType())) {
            // 系统内置参数不允许修改的字段
            if (!sysConfigUpdateDTO.getConfigKey().equals(sysConfig.getConfigKey())) {
                throw new MyException("系统内置参数不允许修改参数键名");
            }
            if (!sysConfigUpdateDTO.getConfigType().equals(sysConfig.getConfigType())) {
                throw new MyException("系统内置参数不允许修改参数类型");
            }
        } else {
            // 检测参数健名是否唯一
            checkConfigKeyUnique(id, sysConfigUpdateDTO.getConfigKey());
        }

        BeanUtil.copyProperties(sysConfigUpdateDTO, sysConfig, "id");

        this.updateById(sysConfig);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void deleteSysConfigByIds(Long[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }
        for (Long id : ids) {
            SysConfig sysConfig = this.getById(id);
            if (null != sysConfig) {
                if (ConfigConstant.CONFIG_TYPE_INNER.equals(sysConfig.getConfigType())) {
                    throw new MyException("系统内置参数不允许删除,configKey:{}", sysConfig.getConfigKey());
                }
                baseMapper.deleteById(id);
            }
        }
    }

    @Override
    public WebsiteSetting selectWebsiteSetting() {
        WebsiteSetting websiteSetting = new WebsiteSetting();

        SysConfigVo sysConfigVo = selectByConfigKey(ConfigCategoryEnum.SYS_WEBSITE.getValue());
        if (null != sysConfigVo) {
            try {
                String configValue = sysConfigVo.getConfigValue();
                websiteSetting = JacksonUtil.from(configValue, WebsiteSetting.class);
            } catch (Exception e) {
                log.error("获取网站配置异常", e.getLocalizedMessage());
            }
        }

        return websiteSetting;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void updateWebsiteSetting(WebsiteSettingUpdateDTO websiteSettingUpdateDTO) {
        if (null == websiteSettingUpdateDTO) {
            throw new MyException("参数不能为空");
        }
        websiteSettingUpdateDTO.validate();

        SysConfig sysConfig = baseMapper.selectByConfigKey(ConfigCategoryEnum.SYS_WEBSITE.getValue());
        if (null == sysConfig) {
            sysConfig = new SysConfig();
            sysConfig.setConfigType(ConfigTypeEnum.INNER.getValue());
            sysConfig.setConfigName(ConfigCategoryEnum.SYS_WEBSITE.getDescription());
        }

        sysConfig.setConfigKey(ConfigCategoryEnum.SYS_WEBSITE.getValue());
        sysConfig.setConfigValue(JacksonUtil.to(websiteSettingUpdateDTO));

        saveOrUpdate(sysConfig);
    }

    @Override
    public TextSetting selectTextSettingByConfigKey(String configKey) {
        if (StrUtil.isBlank(configKey)) {
            throw new MyException("参数键名为空");
        }
        ConfigCategoryEnum configCategoryEnum = ConfigCategoryEnum.valueOf(configKey);
        if (null == configCategoryEnum) {
            throw new MyException("参数键名不存在");
        }

        String categoryName = configCategoryEnum.getDescription();

        TextSetting textSetting = new TextSetting();

        SysConfigVo sysConfigVo = selectByConfigKey(configKey);
        if (null != sysConfigVo) {
            try {
                String configValue = sysConfigVo.getConfigValue();
                textSetting.setContent(configValue);
            } catch (Exception e) {
                log.error("获取" + categoryName + "配置异常", e.getLocalizedMessage());
            }
        }

        return textSetting;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void updateTextSettingByConfigKey(TextSettingUpdateDTO textSettingUpdateDTO) {
        if (null == textSettingUpdateDTO) {
            throw new MyException("参数不能为空");
        }
        textSettingUpdateDTO.validate();

        String configKey = textSettingUpdateDTO.getConfigKey();
        ConfigCategoryEnum configCategoryEnum = ConfigCategoryEnum.valueOf(configKey);
        if (null == configCategoryEnum) {
            throw new MyException("参数键名不存在");
        }

        SysConfig sysConfig = baseMapper.selectByConfigKey(configKey);
        if (null == sysConfig) {
            sysConfig = new SysConfig();
            sysConfig.setConfigType(ConfigTypeEnum.INNER.getValue());
            sysConfig.setConfigName(configCategoryEnum.getDescription());
        }

        sysConfig.setConfigKey(configKey);
        sysConfig.setConfigValue(textSettingUpdateDTO.getContent());

        saveOrUpdate(sysConfig);
    }

    @Override
    public WxMiniAppSetting selectWxAppSettingByWxMiniAppType(String wxMiniAppType) {
        if (StrUtil.isBlank(wxMiniAppType)) {
            throw new MyException("参数不能为空");
        }
        WxMiniAppTypeEnum wxMiniAppTypeEnum = WxMiniAppTypeEnum.valueOf(wxMiniAppType);
        if (null == wxMiniAppTypeEnum) {
            throw new MyException("不支持的微信小程序类型");
        }

        String categoryName = wxMiniAppTypeEnum.getDescription();

        String configKey = wxMiniAppTypeEnum.getConfigKey();

        WxMiniAppSetting wxMiniAppSetting = new WxMiniAppSetting();
        SysConfigVo sysConfigVo = selectByConfigKey(configKey);
        if (null != sysConfigVo) {
            try {
                String configValue = sysConfigVo.getConfigValue();
                wxMiniAppSetting = JacksonUtil.from(configValue, WxMiniAppSetting.class);
            } catch (Exception e) {
                log.error("获取" + categoryName + "配置异常", e.getLocalizedMessage());
            }
        }

        return wxMiniAppSetting;

    }

    @Override
    public WxOfficialAccountsSetting selectWxOfficialAccountsSettingByWxMiniAppType(String wxMiniAppType) {

        if (StrUtil.isBlank(wxMiniAppType)) {
            throw new MyException("参数不能为空");
        }
        WxMiniAppTypeEnum wxMiniAppTypeEnum = WxMiniAppTypeEnum.valueOf(wxMiniAppType);
        if (null == wxMiniAppTypeEnum) {
            throw new MyException("不支持的微信小程序类型");
        }

        String categoryName = wxMiniAppTypeEnum.getDescription();

        String configKey = wxMiniAppTypeEnum.getConfigKey();

        WxOfficialAccountsSetting wxOfficialAccountsSetting = new WxOfficialAccountsSetting();
        SysConfigVo sysConfigVo = selectByConfigKey(configKey);
        if (null != sysConfigVo) {
            try {
                String configValue = sysConfigVo.getConfigValue();
                wxOfficialAccountsSetting = JacksonUtil.from(configValue, WxOfficialAccountsSetting.class);
            } catch (Exception e) {
                log.error("获取" + categoryName + "配置异常", e.getLocalizedMessage());
            }
        }

        return wxOfficialAccountsSetting;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void updateWxAppSettingByWxMiniAppType(WxMiniAppSettingUpdateDTO wxMiniAppSettingUpdateDTO) {
        if (null == wxMiniAppSettingUpdateDTO) {
            throw new MyException("参数不能为空");
        }
        wxMiniAppSettingUpdateDTO.validate();

        String wxMiniAppType = wxMiniAppSettingUpdateDTO.getWxMiniAppType();
        WxMiniAppTypeEnum wxMiniAppTypeEnum = WxMiniAppTypeEnum.valueOf(wxMiniAppType);
        if (null == wxMiniAppTypeEnum) {
            throw new MyException("不支持的微信小程序类型");
        }

        String configKey = wxMiniAppTypeEnum.getConfigKey();
        ConfigCategoryEnum configCategoryEnum = ConfigCategoryEnum.valueOf(configKey);
        if (null == configCategoryEnum) {
            throw new MyException("参数键名不存在");
        }

        SysConfig sysConfig = baseMapper.selectByConfigKey(configKey);
        if (null == sysConfig) {
            sysConfig = new SysConfig();
            sysConfig.setConfigType(ConfigTypeEnum.INNER.getValue());
            sysConfig.setConfigName(wxMiniAppTypeEnum.getDescription());
        }

        WxMiniAppSetting wxMiniAppSetting = BeanUtil.copyProperties(wxMiniAppSettingUpdateDTO, WxMiniAppSetting.class);
        sysConfig.setConfigKey(configKey);
        sysConfig.setConfigValue(JacksonUtil.to(wxMiniAppSetting));

        saveOrUpdate(sysConfig);
    }

    @Override
    public void updateWxOfficialAccountsSettingByWxMiniAppType(WxOfficialAccountsUpdateDTO wxOfficialAccountsUpdateDTO) {
        if (null == wxOfficialAccountsUpdateDTO) {
            throw new MyException("参数不能为空");
        }
        wxOfficialAccountsUpdateDTO.validate();

        String wxMiniAppType = wxOfficialAccountsUpdateDTO.getWxMiniAppType();
        WxMiniAppTypeEnum wxMiniAppTypeEnum = WxMiniAppTypeEnum.valueOf(wxMiniAppType);
        if (null == wxMiniAppTypeEnum) {
            throw new MyException("不支持的微信公众号类型");
        }

        String configKey = wxMiniAppTypeEnum.getConfigKey();
        ConfigCategoryEnum configCategoryEnum = ConfigCategoryEnum.valueOf(configKey);
        if (null == configCategoryEnum) {
            throw new MyException("参数键名不存在");
        }

        SysConfig sysConfig = baseMapper.selectByConfigKey(configKey);
        if (null == sysConfig) {
            sysConfig = new SysConfig();
            sysConfig.setConfigType(ConfigTypeEnum.INNER.getValue());
            sysConfig.setConfigName(wxMiniAppTypeEnum.getDescription());
        }

        WxOfficialAccountsSetting wxOfficialAccountsSetting = BeanUtil.copyProperties(wxOfficialAccountsUpdateDTO, WxOfficialAccountsSetting.class);
        sysConfig.setConfigKey(configKey);
        sysConfig.setConfigValue(JacksonUtil.to(wxOfficialAccountsSetting));

        saveOrUpdate(sysConfig);
    }

    @Override
    public OssTencentSetting selectOssTencentSetting() {
        OssTencentSetting ossSetting = new OssTencentSetting();

        SysConfigVo sysConfigVo = selectByConfigKey(ConfigCategoryEnum.OSS_TENCENT.getValue());
        if (null != sysConfigVo) {
            try {
                String configValue = sysConfigVo.getConfigValue();
                ossSetting = JacksonUtil.from(configValue, OssTencentSetting.class);
            } catch (Exception e) {
                log.error("获取腾讯云COS存储配置异常", e.getLocalizedMessage());
            }
        }

        return ossSetting;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void updateOssTencentSetting(OssTencentSettingUpdateDTO ossTencentSettingUpdateDTO) {
        if (null == ossTencentSettingUpdateDTO) {
            throw new MyException("参数不能为空");
        }
        ossTencentSettingUpdateDTO.validate();

        SysConfig sysConfig = baseMapper.selectByConfigKey(ConfigCategoryEnum.OSS_TENCENT.getValue());
        if (null == sysConfig) {
            sysConfig = new SysConfig();
            sysConfig.setConfigType(ConfigTypeEnum.INNER.getValue());
            sysConfig.setConfigName(ConfigCategoryEnum.OSS_TENCENT.getDescription());
        }

        sysConfig.setConfigKey(ConfigCategoryEnum.OSS_TENCENT.getValue());
        sysConfig.setConfigValue(JacksonUtil.to(ossTencentSettingUpdateDTO));

        saveOrUpdate(sysConfig);
    }

    @Override
    public SmsShumiSetting selectSmsShumiSetting() {
        SmsShumiSetting smsSetting = new SmsShumiSetting();

        SysConfigVo sysConfigVo = selectByConfigKey(ConfigCategoryEnum.SMS_SHUMI.getValue());
        if (null != sysConfigVo) {
            try {
                String configValue = sysConfigVo.getConfigValue();
                smsSetting = JacksonUtil.from(configValue, SmsShumiSetting.class);
            } catch (Exception e) {
                log.error("获取数米短信配置异常", e.getLocalizedMessage());
            }
        }

        return smsSetting;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void updateSmsShumiSetting(SmsShumiSettingUpdateDTO smsShumiSettingUpdateDTO) {
        if (null == smsShumiSettingUpdateDTO) {
            throw new MyException("参数不能为空");
        }
        smsShumiSettingUpdateDTO.validate();

        SysConfig sysConfig = baseMapper.selectByConfigKey(ConfigCategoryEnum.SMS_SHUMI.getValue());
        if (null == sysConfig) {
            sysConfig = new SysConfig();
            sysConfig.setConfigType(ConfigTypeEnum.INNER.getValue());
            sysConfig.setConfigName(ConfigCategoryEnum.SMS_SHUMI.getDescription());
        }

        sysConfig.setConfigKey(ConfigCategoryEnum.SMS_SHUMI.getValue());
        sysConfig.setConfigValue(JacksonUtil.to(smsShumiSettingUpdateDTO));

        saveOrUpdate(sysConfig);
    }

    @Override
    public void checkConfigKeyUnique(Long id, String configKey) {
        boolean exists = baseMapper.exists(new LambdaQueryWrapper<SysConfig>().eq(SysConfig::getConfigKey, configKey).ne(null != id, SysConfig::getId, id));
        if (exists) {
            throw new MyException("参数键名已存在:{}", configKey);
        }
    }


}
