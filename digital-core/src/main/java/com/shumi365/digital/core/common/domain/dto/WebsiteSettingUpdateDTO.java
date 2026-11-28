package com.shumi365.digital.core.common.domain.dto;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.io.Serializable;

@Schema(description = "修改网站配置参数")
@Data
public class WebsiteSettingUpdateDTO implements Serializable {

    @Schema(description = "网站Logo")
    @NotBlank(message = "网站Logo不能为空")
    @Size(max = 500, message = "网站Logo长度不能大于500字符")
    private String websiteLogo;

    @Schema(description = "网站名称")
    @NotBlank(message = "网站名称不能为空")
    @Size(max = 30, message = "网站名称长度不能大于30字符")
    private String websiteName;

    @Schema(description = "网址")
    @NotBlank(message = "网址不能为空")
    @Size(max = 100, message = "网址长度不能大于100字符")
    private String websiteUrl;

    @Schema(description = "网站版本")
    @NotBlank(message = "网站版本不能为空")
    @Size(max = 100, message = "网站版本长度不能大于100字符")
    private String websiteVersion;

    @Schema(description = "META关键词")
    @NotBlank(message = "META关键词不能为空")
    @Size(max = 100, message = "META关键词长度不能大于100字符")
    private String metaKeywords;

    @Schema(description = "META描述")
    @NotBlank(message = "META描述不能为空")
    @Size(max = 200, message = "META描述长度不能大于200字符")
    private String metaDesc;

    @Schema(description = "版权信息")
    @NotBlank(message = "版权信息不能为空")
    @Size(max = 200, message = "版权信息长度不能大于200字符")
    private String copyright;

    /**
     * 检测参数
     * @param
     */
    public void validate() {
        if (StrUtil.isBlank(websiteLogo)) {
            throw new MyException("网站Logo不能为空");
        }
        if (websiteLogo.length() > 500) {
            throw new MyException("网站Logo长度不能大于500字符");
        }
        if (StrUtil.isBlank(websiteName)) {
            throw new MyException("网站名称不能为空");
        }
        if (websiteName.length() > 30) {
            throw new MyException("网站名称长度不能大于30字符");
        }
        if (StrUtil.isBlank(websiteUrl)) {
            throw new MyException("网址不能为空");
        }
        if (websiteUrl.length() > 100) {
            throw new MyException("网址长度不能大于100字符");
        }
        if (StrUtil.isBlank(websiteVersion)) {
            throw new MyException("网站版本不能为空");
        }
        if (websiteVersion.length() > 100) {
            throw new MyException("网站版本长度不能大于100字符");
        }
        if (StrUtil.isBlank(metaKeywords)) {
            throw new MyException("META关键词不能为空");
        }
        if (metaKeywords.length() > 100) {
            throw new MyException("META关键词长度不能大于100字符");
        }
        if (StrUtil.isBlank(metaDesc)) {
            throw new MyException("META描述不能为空");
        }
        if (metaDesc.length() > 200) {
            throw new MyException("META描述长度不能大于200字符");
        }
        if (StrUtil.isBlank(copyright)) {
            throw new MyException("版权信息不能为空");
        }
        if (copyright.length() > 200) {
            throw new MyException("版权信息长度不能大于200字符");
        }
    }
}
