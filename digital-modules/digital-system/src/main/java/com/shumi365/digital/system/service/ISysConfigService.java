package com.shumi365.digital.system.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.dto.*;
import com.shumi365.digital.core.common.domain.vo.*;
import com.shumi365.digital.system.domain.dto.SysConfigAddDTO;
import com.shumi365.digital.system.domain.dto.SysConfigUpdateDTO;
import com.shumi365.digital.system.domain.entity.SysConfig;
import com.shumi365.digital.system.domain.query.SysConfigPageQuery;
import com.shumi365.digital.system.domain.vo.SysConfigVo;

import java.util.Map;

/**
 * 系统参数接口
 *
 * @author qun
 */
public interface ISysConfigService extends BaseService<SysConfig> {

    /**
     * 分页查询
     *
     * @param sysConfigPageQuery
     * @return
     */
    PageVo<SysConfigVo> listByPage(SysConfigPageQuery sysConfigPageQuery);

    /**
     * 根据configId获取
     *
     * @param configId
     * @return
     */
    SysConfigVo selectByConfigId(Long configId);

    /**
     * 根据configKey获取
     *
     * @param configKey
     * @return
     */
    SysConfigVo selectByConfigKey(String configKey);

    /**
     * 添加
     *
     * @param sysConfigAddDTO
     */
    void addSysConfig(SysConfigAddDTO sysConfigAddDTO);

    /**
     * 修改
     *
     * @param sysConfigUpdateDTO
     */
    void updateSysConfig(SysConfigUpdateDTO sysConfigUpdateDTO);

    /**
     * 根据id删除
     *
     * @param ids
     */
    void deleteSysConfigByIds(Long[] ids);

    /**
     * 获取网站配置信息
     *
     * @return
     */
    WebsiteSetting selectWebsiteSetting();

    /**
     * 修改网站配置信息
     *
     * @param websiteSettingUpdateDTO
     * @return
     */
    void updateWebsiteSetting(WebsiteSettingUpdateDTO websiteSettingUpdateDTO);

    /**
     * 根据参数键名获取文本配置信息
     *
     * @param configKey
     * @return
     */
    TextSetting selectTextSettingByConfigKey(String configKey);

    /**
     * 根据参数键名修改文本配置信息
     *
     * @param textSettingUpdateDTO
     * @return
     */
    void updateTextSettingByConfigKey(TextSettingUpdateDTO textSettingUpdateDTO);

    /**
     * 根据微信小程序类型获取微信小程序配置信息
     *
     * @param wxMiniAppType
     * @return
     */
    WxMiniAppSetting selectWxAppSettingByWxMiniAppType(String wxMiniAppType);

    /**
     * 根据微信小程序类型获取微信公众号配置信息
     *
     * @param wxMiniAppType
     * @return
     */
    WxOfficialAccountsSetting selectWxOfficialAccountsSettingByWxMiniAppType(String wxMiniAppType);


    /**
     * 修改微信小程序配置信息
     *
     * @param wxMiniAppSettingUpdateDTO
     * @return
     */
    void updateWxAppSettingByWxMiniAppType(WxMiniAppSettingUpdateDTO wxMiniAppSettingUpdateDTO);

    /**
     * 修改微信公众号配置信息
     *
     * @param wxOfficialAccountsUpdateDTO
     * @return
     */
    void updateWxOfficialAccountsSettingByWxMiniAppType(WxOfficialAccountsUpdateDTO wxOfficialAccountsUpdateDTO);


    /**
     * 获取腾讯云OSS配置信息
     *
     * @return
     */
    OssTencentSetting selectOssTencentSetting();

    /**
     * 修改腾讯云OSS配置信息
     *
     * @param ossTencentSettingUpdateDTO
     * @return
     */
    void updateOssTencentSetting(OssTencentSettingUpdateDTO ossTencentSettingUpdateDTO);

    /**
     * 获取数米短信配置信息
     *
     * @return
     */
    SmsShumiSetting selectSmsShumiSetting();

    /**
     * 修改数米短信配置信息
     *
     * @param smsShumiSettingUpdateDTO
     * @return
     */
    void updateSmsShumiSetting(SmsShumiSettingUpdateDTO smsShumiSettingUpdateDTO);

    /**
     * 根据configKey判断是否唯一
     *
     * @param id
     * @param configKey
     * @return
     */
    void checkConfigKeyUnique(Long id, String configKey);



}
