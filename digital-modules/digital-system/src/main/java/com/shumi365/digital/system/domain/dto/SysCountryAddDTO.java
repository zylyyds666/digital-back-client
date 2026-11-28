package com.shumi365.digital.system.domain.dto;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

/**
 * 添加国家（或地区）参数
 */
@Schema(description = "添加国家（或地区）参数")
@Data
public class SysCountryAddDTO {

    @Schema(description = "国家(或地区)英文名")
    @NotBlank(message = "国家(或地区)英文名不能为空")
    @Size(max = 50, message = "国家(或地区)中文名长度不能超过50字")
    private String country;

    @Schema(description = "国家(或地区)中文名")
    @NotBlank(message = "国家(或地区)中文名不能为空")
    @Size(max = 20, message = "国家(或地区)中文名长度不能超过20字")
    private String countryChn;

    @Schema(description = "国际域名缩写(代号)")
    @NotBlank(message = "国际域名缩写(代号)不能为空")
    @Size(max = 10, message = "国家(或地区)中文名长度不能超过10字")
    private String countryAbbr;

    @Schema(description = "国家(或地区)码(电话代码)")
    @NotBlank(message = "国家(或地区)码(电话代码)不能为空")
    @Size(max = 10, message = "国家(或地区)码(电话代码)长度不能超过10字")
    private String countryCode;


    /**
     * 检测参数
     * @param
     */
    public void validate() {
        if (StrUtil.isBlank(country)) {
            throw new MyException("国家(或地区)英文名不能为空");
        }
        if (countryChn.length() > 50) {
            throw new MyException("国家(或地区)英文名长度不能超过50字");
        }
        if (StrUtil.isBlank(countryChn)) {
            throw new MyException("国家(或地区)中文名不能为空");
        }
        if (countryChn.length() > 20) {
            throw new MyException("国家(或地区)中文名长度不能超过20字");
        }
        if (StrUtil.isBlank(countryAbbr)) {
            throw new MyException("国际域名缩写(代号)不能为空");
        }
        if (countryAbbr.length() > 10) {
            throw new MyException("国际域名缩写(代号)长度不能超过10字");
        }
        if (StrUtil.isBlank(countryCode)) {
            throw new MyException("国家(或地区)码(电话代码)不能为空");
        }
        if (countryCode.length() > 10) {
            throw new MyException("国家(或地区)码(电话代码)长度不能超过10字");
        }

    }
}
