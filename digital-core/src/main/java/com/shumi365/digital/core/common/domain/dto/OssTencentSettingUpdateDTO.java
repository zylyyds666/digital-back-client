package com.shumi365.digital.core.common.domain.dto;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.io.Serializable;

@Schema(description = "修改腾讯云COS存储配置参数")
@Data
public class OssTencentSettingUpdateDTO implements Serializable {

    @Schema(description = "accessKey")
    @NotBlank(message = "accessKey不能为空")
    @Size(max = 100, message = "accessKey长度不能大于100字符")
    private String accessKey;

    @Schema(description = "secretKey")
    @NotBlank(message = "secretKey不能为空")
    @Size(max = 100, message = "secretKey长度不能大于100字符")
    private String secretKey;

    @Schema(description = "http")
    @NotBlank(message = "http不能为空")
    @Size(max = 20, message = "http长度不能大于20字符")
    private String http;

    @Schema(description = "endpoint域名")
    @NotBlank(message = "endpoint域名不能为空")
    @Size(max = 200, message = "endpoint域名长度不能大于200字符")
    private String endpoint;

    @Schema(description = "bucket空间")
    @NotBlank(message = "bucket空间不能为空")
    @Size(max = 100, message = "bucket空间长度不能大于100字符")
    private String bucket;

    @Schema(description = "bucket存储区域")
    @NotBlank(message = "bucket存储区域不能为空")
    @Size(max = 200, message = "bucket存储区域长度不能大于200字符")
    private String bucketRegion;

    /**
     * 检测参数
     * @param
     */
    public void validate() {
        if (StrUtil.isBlank(accessKey)) {
            throw new MyException("accessKey不能为空");
        }
        if (accessKey.length() > 100) {
            throw new MyException("accessKey长度不能大于100字符");
        }
        if (StrUtil.isBlank(secretKey)) {
            throw new MyException("secretKey不能为空");
        }
        if (secretKey.length() > 100) {
            throw new MyException("secretKey长度不能大于100字符");
        }
        if (StrUtil.isBlank(http)) {
            throw new MyException("http不能为空");
        }
        if (http.length() > 20) {
            throw new MyException("http长度不能大于20字符");
        }
        if (StrUtil.isBlank(endpoint)) {
            throw new MyException("endpoint域名不能为空");
        }
        if (endpoint.length() > 200) {
            throw new MyException("endpoint域名长度不能大于200字符");
        }
        if (StrUtil.isBlank(bucket)) {
            throw new MyException("bucket空间不能为空");
        }
        if (bucket.length() > 100) {
            throw new MyException("bucket空间长度不能大于100字符");
        }
        if (StrUtil.isBlank(bucketRegion)) {
            throw new MyException("bucket存储区域不能为空");
        }
        if (bucketRegion.length() > 200) {
            throw new MyException("bucket存储区域长度不能大于200字符");
        }
    }
}
