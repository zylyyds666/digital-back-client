package com.shumi365.digital.biz.sms.register.domain.dto;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.util.Date;
import java.util.List;

@Schema(description = "文本短信账号签名新增参数")
@Data
public class SmsRegisterCustomSignAddDTO {

    @Schema(description = "客户账号")
    @NotBlank(message = "客户账号不能为空")
    private String account;

//    @Schema(description = "客户Id")
//    @NotNull(message = "客户Id")
//    private Long customerId;


    @Schema(description = "签名名称")
    @NotBlank(message = "签名名称不能为空")
    @Size(max = 20, message = "签名名称长度不能超过20字")
    private String signName;

    @Schema(description = "适用场景：0-通用 1-验证码 2-通知短信 3-推广短信")
    @NotBlank(message = "适用场景不能为空")
    private String scene;

    @Schema(description = "签名用途：useBySelf-自用、useByOther-他用")
    @NotBlank(message = "签名用途不能为空")
    private String thirdParty;

    @Schema(description = "资质ID")
    @NotNull(message = "资质ID不能为空")
    private Long qualificationId;

    @Schema(description = "签名来源：1-企事业单位 2-已上线APP 3-已注册商标名")
    @NotBlank(message = "签名来源不能为空")
    private String signSource;

    @Schema(description = "委托授权书：签名用途为他用时需要")
    private String authorizationLetter;

    @Schema(description = "ICP备案截图地址：签名来源为已上线APP填写")
    private String icpScreenshotUrl;

    @Schema(description = "ICP备案/许可证号：签名来源为已上线APP填写")
    private String icpLicenseNo;

    @Schema(description = "主办单位名称：签名来源为已上线APP填写")
    private String organizerName;

    @Schema(description = "APP服务名称：签名来源为已上线APP填写")
    private String appServiceName;

    @Schema(description = "APP应用商店连接：签名来源为已上线APP填写")
    private String domain;

    @Schema(description = "审核通过日期：签名来源为已上线APP填写")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date appCheckDate;

    @Schema(description = "商标详情截图地址：签名来源为已注册商标名")
    private String trademarkScreenshotUrl;


    @Schema(description = "商标注册号：签名来源为已注册商标名")
    private String trademarkRegNo;

    @Schema(description = "商标名称：签名来源为已注册商标名")
    private String trademarkName;

    @Schema(description = "申请人名称：签名来源为已注册商标名")
    private String applicantName;

    @Schema(description = "专用权起始日期：签名来源为已注册商标名")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date exclusiveRightStart;

    @Schema(description = "专用权结束日期：签名来源为已注册商标名")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date exclusiveRightEnd;

    @Schema(description = "场景说明")
    @Size(max = 100, message = "场景说明长度不能超过100字")
    private String remark;

    @Schema(description = "更多资料")
    @NotNull(message = "更多资料不能为空")
    @Size(max = 6, message = "更多资料最多上传6个")
    List<Long> fileId;

    /**
     * 检测参数
     */
    public void validate() {
        if (StrUtil.equals("2", signSource)) {
            if (StrUtil.isBlank(icpScreenshotUrl)) {
                throw new MyException("ICP备案截图不能为空");
            }
            if (StrUtil.isBlank(icpLicenseNo)) {
                throw new MyException("ICP备案/许可证号不能为空");
            }
            if (StrUtil.isBlank(organizerName)) {
                throw new MyException("主办单位名称不能为空");
            }
            if (StrUtil.isBlank(organizerName)) {
                throw new MyException("主办单位名称不能为空");
            }
            if (StrUtil.isBlank(appServiceName)) {
                throw new MyException("APP服务名称不能为空");
            }
            if (StrUtil.isBlank(domain)) {
                throw new MyException("APP应用商店连接不能为空");
            }
            if (ObjUtil.isNull(appCheckDate)) {
                throw new MyException("APP应用商店连接不能为空");
            }
        } else if (StrUtil.equals("3", signSource)) {
            if (StrUtil.isBlank(trademarkScreenshotUrl)) {
                throw new MyException("商标详情截图不能为空");
            }
            if (StrUtil.isBlank(trademarkRegNo)) {
                throw new MyException("商标注册号不能为空");
            }
            if (StrUtil.isBlank(trademarkName)) {
                throw new MyException("商标名称不能为空");
            }
            if (StrUtil.isBlank(applicantName)) {
                throw new MyException("申请人名称不能为空");
            }
            if (ObjUtil.isNull(exclusiveRightStart)) {
                throw new MyException("专用权起始日期不能为空");
            }
            if (ObjUtil.isNull(exclusiveRightEnd)) {
                throw new MyException("专用权结束日期不能为空");
            }
        }
        if (StrUtil.equals("useByOther", thirdParty)) {
            if (StrUtil.isBlank(authorizationLetter)) {
                throw new MyException("委托授权书不能为空");
            }

        }
    }
}
