package com.shumi365.digital.file.manage;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.constant.ConfigConstant;
import com.shumi365.digital.core.common.enums.OssTypeEnum;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.file.manage.impl.LocalFileManage;
import com.shumi365.digital.file.manage.impl.TencentFileManage;
import com.shumi365.digital.system.domain.vo.SysConfigVo;
import com.shumi365.digital.system.service.ISysConfigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * 工厂模式
 * @author qun
 */
@Component
public class FileManageFactory {

    @Autowired
    private ISysConfigService sysConfigService;

    @Autowired
    private LocalFileManage localFileManage;

    @Autowired
    private TencentFileManage tencentFileManage;

    private static volatile Map<String, FileManage> fileManages;

    /**
     * 单例初始化所有类型文件对应实现类
     * @return
     */
    private Map<String, FileManage> getFileManages() {

        if (fileManages == null) {
            synchronized (this) {
                if (fileManages == null) {
                    fileManages = new HashMap<>(16);
                    fileManages.put(OssTypeEnum.OSS_LOCAL.getValue(), localFileManage);
                    fileManages.put(OssTypeEnum.OSS_TENCENT.getValue(), tencentFileManage);
                }
            }
        }

        return fileManages;
    }

    /**
     * 管理文件时使用
     * @return
     */
    public FileManage getFileManage() {

        return getFileManage(null);
    }

    /**
     * 使用配置的服务上传时location传入null 管理文件时需传入存储位置location
     * @param location
     * @return
     */
    public FileManage getFileManage(String location) {

        SysConfigVo setting = sysConfigService.selectByConfigKey(ConfigConstant.OSS_USED);
        if (setting == null || StrUtil.isBlank(setting.getConfigValue())) {
            throw new MyException("您还未配置OSS存储服务");
        }
        String type = setting.getConfigValue();
        Map<String, FileManage> manages = getFileManages();
        for (Map.Entry<String, FileManage> entry : manages.entrySet()) {
            String key = entry.getKey();
            FileManage manage = entry.getValue();
            if ((type.equals(key) && location == null) || key.equals(location)) {
                return manage;
            }
        }
        throw new MyException("暂不支持该存储配置，请检查配置");
    }
}
