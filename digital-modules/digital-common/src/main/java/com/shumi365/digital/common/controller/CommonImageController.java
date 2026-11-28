package com.shumi365.digital.common.controller;

import cn.hutool.core.util.StrUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import com.shumi365.digital.core.common.constant.ConfigConstant;
import com.shumi365.digital.core.common.domain.vo.Result;
import com.shumi365.digital.core.common.enums.OssTypeEnum;
import com.shumi365.digital.core.common.utils.Base64DecodeMultipartFile;
import com.shumi365.digital.core.common.utils.CommonUtil;
import com.shumi365.digital.core.common.utils.ResultUtil;
import com.shumi365.digital.file.manage.FileManageFactory;
import com.shumi365.digital.system.domain.entity.SysFile;
import com.shumi365.digital.system.domain.vo.SysConfigVo;
import com.shumi365.digital.system.service.ISysConfigService;
import com.shumi365.digital.system.service.ISysFileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.io.InputStream;

@Slf4j
@RestController
@Tag(name = "通用接口")
@RequestMapping("/common/image")
public class CommonImageController {

    @Value("${digital.maxUploadFile}")
    private Integer maxUploadFile;

    @Autowired
    private ISysFileService sysFileService;

    @Autowired
    private FileManageFactory fileManageFactory;

    @Autowired
    private ISysConfigService sysConfigService;

    @PostMapping("/upload")
    @Operation(summary = "图片上传")
    public Result<Object> uploadImage(@RequestParam(required = false) MultipartFile file,
                                 @RequestParam(required = false) String base64,
                                 HttpServletRequest request) {

        if (file == null && StrUtil.isBlank(base64)) {
            return ResultUtil.error("缺少文件参数");
        }

        if (file != null && file.getSize() > maxUploadFile * 1024 * 1024) {
            return ResultUtil.error("图片大小过大，不能超过" + maxUploadFile + "MB");
        }

        SysConfigVo setting = sysConfigService.selectByConfigKey(ConfigConstant.OSS_USED);
        if (setting == null || StrUtil.isBlank(setting.getConfigValue())) {
            return ResultUtil.error(501, "您还未配置OSS存储服务");
        }

        // IP限流 在线Demo所需 5分钟限1个请求
        /*Boolean token = redisRaterLimiter.acquireByRedis("upload:" + IpUtil.getIpAddr(request), 1L, 300000L);
        if (!token) {
            throw new LimitException("上传那么多干嘛，等等再传吧");
        }*/

        if (StrUtil.isNotBlank(base64)) {
            // base64上传
            file = Base64DecodeMultipartFile.base64Convert(base64);
        }
        String result = "";
        String fKey = CommonUtil.renamePic(file.getOriginalFilename());
        SysFile sysFile = new SysFile();
        try {
            InputStream inputStream = file.getInputStream();
            // 上传至第三方云服务或服务器
            result = fileManageFactory.getFileManage().inputStreamUpload(inputStream, fKey, file);
            // 保存数据信息至数据库
            sysFile.setLocation(OssTypeEnum.valueOf(setting.getConfigValue()).getType()).setName(file.getOriginalFilename()).setSize(file.getSize())
                    .setType(file.getContentType()).setFKey(fKey).setUrl(result);
            sysFileService.save(sysFile);
        } catch (Exception e) {
            log.error(e.toString());
            return ResultUtil.error(e.toString());
        }

        return ResultUtil.data(result);
    }
}
