package com.shumi365.digital.file.controller;

import cn.hutool.core.util.StrUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import com.shumi365.digital.core.common.constant.ConfigConstant;
import com.shumi365.digital.core.common.domain.vo.Result;
import com.shumi365.digital.core.common.enums.OssTypeEnum;
import com.shumi365.digital.core.common.limit.RedisRaterLimiter;
import com.shumi365.digital.core.common.utils.Base64DecodeMultipartFile;
import com.shumi365.digital.core.common.utils.CommonUtil;
import com.shumi365.digital.core.common.utils.ResultUtil;
import com.shumi365.digital.file.domain.vo.FileUploadVo;
import com.shumi365.digital.file.manage.FileManageFactory;
import com.shumi365.digital.system.domain.entity.SysFile;
import com.shumi365.digital.system.domain.vo.SysConfigVo;
import com.shumi365.digital.system.service.ISysConfigService;
import com.shumi365.digital.system.service.ISysFileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import javax.servlet.http.HttpServletRequest;
import java.awt.image.BufferedImage;
import java.io.InputStream;

/**
 * @author qun
 */
@Slf4j
@RestController
@Tag(name = "文件上传接口")
@RequestMapping("/upload")
@Transactional
public class UploadController {

    @Value("${digital.maxUploadFile}")
    private Integer maxUploadFile;

    @Value("${digital.maxUploadMP4File}")
    private Integer maxUploadMP4File;

    @Autowired
    private RedisRaterLimiter redisRaterLimiter;

    @Autowired
    private FileManageFactory fileManageFactory;

    @Autowired
    private ISysFileService sysFileService;

    @Autowired
    private ISysConfigService sysConfigService;

    @PostMapping("/file")
    @Operation(summary = "文件上传")
    public Result<Object> upload(@RequestParam(required = false) MultipartFile file,
                                 @RequestParam(required = false) String base64,
                                 HttpServletRequest request) {

        if (file == null && StrUtil.isBlank(base64)) {
            return ResultUtil.error("缺少文件参数");
        }
        if (file != null) {
            String originalFileName = file.getOriginalFilename();
            int dotIndex = originalFileName.lastIndexOf(".");
            if (dotIndex > -1 && dotIndex < originalFileName.length() - 1) {
                String fileExtension = originalFileName.substring(dotIndex + 1);
                if (StrUtil.equals(fileExtension, "avi") || StrUtil.equals(fileExtension, "mp4") || StrUtil.equals(fileExtension, "mov")) {
                    if (file != null && file.getSize() > maxUploadMP4File * 1024 * 1024) {
                        return ResultUtil.error("文件大小过大，不能超过" + maxUploadMP4File + "MB");
                    }
                } else {
                    if (file != null && file.getSize() > maxUploadFile * 1024 * 1024) {
                        return ResultUtil.error("文件大小过大，不能超过" + maxUploadFile + "MB");
                    }
                }
                System.out.println("文件后缀为：" + fileExtension);
            } else {
                System.out.println("无法确定文件后缀");
            }
        }


//        if (file != null && file.getSize() > maxUploadFile * 1024 * 1024) {
//            return ResultUtil.error("文件大小过大，不能超过" + maxUploadFile + "MB");
//        }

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

    @PostMapping("/image")
    @Operation(summary = "图片上传，每个文件最大1M")
    public Result<FileUploadVo> uploadImaghe(@RequestParam(required = false) MultipartFile file,
                                             @RequestParam(required = false) String base64,
                                             HttpServletRequest request) {

        if (file == null && StrUtil.isBlank(base64)) {
            return ResultUtil.error("缺少文件参数");
        }
        if (StrUtil.isNotBlank(base64)) {
            // base64上传
            file = Base64DecodeMultipartFile.base64Convert(base64);
        }

        if (file != null) {
            if (file.getSize() > 1 * 1024 * 1024) {
                return ResultUtil.error("图片大小过大，不能超过" + maxUploadFile + "MB");
            }
            try {
                BufferedImage bi = ImageIO.read(file.getInputStream());
                if (null == bi) {
                    return ResultUtil.error("请选择图片文件上传");
                }
            } catch (Exception e) {
                log.error("上传图片读取图片异常", e);
                return ResultUtil.error("上传图片异常");
            }
        } else {
            return ResultUtil.error("缺少文件参数");
        }

        SysConfigVo setting = sysConfigService.selectByConfigKey(ConfigConstant.OSS_USED);
        if (setting == null || StrUtil.isBlank(setting.getConfigValue())) {
            return ResultUtil.error(501, "您还未配置OSS存储服务");
        }

        try {
            FileUploadVo fileUploadVo = new FileUploadVo();

            String fileName = file.getOriginalFilename();
            String fKey = CommonUtil.renamePic(fileName);
            SysFile sysFile = new SysFile();

            InputStream inputStream = file.getInputStream();
            // 上传至第三方云服务或服务器
            String result = fileManageFactory.getFileManage().inputStreamUpload(inputStream, fKey, file);
            // 保存数据信息至数据库
            sysFile.setLocation(OssTypeEnum.valueOf(setting.getConfigValue()).getType()).setName(fileName).setSize(file.getSize())
                    .setType(file.getContentType()).setFKey(fKey).setUrl(result);
            sysFileService.save(sysFile);

            fileUploadVo.setFileId(sysFile.getId());
            fileUploadVo.setFileUrl(result);
            fileUploadVo.setFileName(fileName);

            return ResultUtil.data(fileUploadVo);
        } catch (Exception e) {
            log.error(e.toString());
            return ResultUtil.error(e.toString());
        }
    }

    @PostMapping("/qualification")
    @Operation(summary = "资质文件上传，只能上传图片格式，每个文件最大5M")
    public Result<FileUploadVo> uploadQualification(@RequestParam(required = false) MultipartFile file,
                                                    @RequestParam(required = false) String base64,
                                                    HttpServletRequest request) {

        if (file == null && StrUtil.isBlank(base64)) {
            return ResultUtil.error("缺少文件参数");
        }
        if (StrUtil.isNotBlank(base64)) {
            // base64上传
            file = Base64DecodeMultipartFile.base64Convert(base64);
        }

        if (file != null) {
            if (file.getSize() > maxUploadFile * 1024 * 1024) {
                return ResultUtil.error("文件大小过大，不能超过" + maxUploadFile + "MB");
            }
            try {
                BufferedImage bi = ImageIO.read(file.getInputStream());
                if (null == bi) {
                    return ResultUtil.error("请选择图片文件上传");
                }
            } catch (Exception e) {
                log.error("上传文件读取图片异常", e);
                return ResultUtil.error("上传文件异常");
            }
        } else {
            return ResultUtil.error("缺少文件参数");
        }

        // IP限流 在线Demo所需 5分钟限1个请求
        /*Boolean token = redisRaterLimiter.acquireByRedis("upload:" + IpUtil.getIpAddr(request), 1L, 300000L);
        if (!token) {
            throw new LimitException("上传那么多干嘛，等等再传吧");
        }*/

        SysConfigVo setting = sysConfigService.selectByConfigKey(ConfigConstant.OSS_USED);
        if (setting == null || StrUtil.isBlank(setting.getConfigValue())) {
            return ResultUtil.error(501, "您还未配置OSS存储服务");
        }

        try {
            FileUploadVo fileUploadVo = new FileUploadVo();

            String fileName = file.getOriginalFilename();
            String fKey = CommonUtil.renamePic(fileName);
            SysFile sysFile = new SysFile();

            InputStream inputStream = file.getInputStream();
            // 上传至第三方云服务或服务器
            String result = fileManageFactory.getFileManage().inputStreamUpload(inputStream, fKey, file);
            // 保存数据信息至数据库
            sysFile.setLocation(OssTypeEnum.valueOf(setting.getConfigValue()).getType()).setName(fileName).setSize(file.getSize())
                    .setType(file.getContentType()).setFKey(fKey).setUrl(result);
            sysFileService.save(sysFile);

            fileUploadVo.setFileId(sysFile.getId());
            fileUploadVo.setFileUrl(result);
            fileUploadVo.setFileName(fileName);

            return ResultUtil.data(fileUploadVo);
        } catch (Exception e) {
            log.error(e.toString());
            return ResultUtil.error(e.toString());
        }
    }
}
