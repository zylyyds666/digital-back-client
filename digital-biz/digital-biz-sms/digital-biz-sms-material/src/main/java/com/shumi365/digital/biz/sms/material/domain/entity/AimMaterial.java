package com.shumi365.digital.biz.sms.material.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.shumi365.digital.core.base.BaseEntity;
import com.shumi365.digital.core.common.enums.CheckStatusEnum;
import com.shumi365.digital.core.common.enums.YesOrNoStatusEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Schema(description = "aim短信素材表")
@Data
@TableName("aim_material")
public class AimMaterial extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "客户账号")
    private String account;

    @Schema(description = "阅信平台返回的素材 ID（接口核心标识）")
    private String fodderId;

    @Schema(description = "中移多媒体 ID（用于接收审核回调）")
    private String multimediaId;

    @Schema(description = "资源类型（image/video，对应接口 resourceType）")
    private String resourceType;

    @Schema(description = "素材原始 URL（接口 fileUrl，长度预留冗余）")
    private String originalFileUrl;

    @Schema(description = "图片比例（oneToOne/sixteenToNine 等，仅 image 类型必填）")
    private String imageRate;

    @Schema(description = "审核状态（-1 = 审核中 / 0 = 通过 / 1 = 失败，对应回调 auditStatus）")
    private Integer auditStatus;

    @Schema(description = "审核意见（回调 auditOpinion，最多 64 字符，预留冗余）")
    private String auditOpinion;

    @Schema(description = "审核完成时间（回调接收时间）")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date auditTime;

    @Schema(description = "素材原始 URL（接口 fileUrl，长度预留冗余）")
    private String fileUrl;

    @Schema(description = "0正常1禁用")
    private Integer status = YesOrNoStatusEnum.NO.getValue();

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "系统审核状态")
    private Integer checkStatus = CheckStatusEnum.SUBMIT.getValue();

    @Schema(description = "审核人")
    private Long checkBy;

    @Schema(description = "审核时间")
    private Date checkTime;

    @Schema(description = "审核信息")
    private String checkMessage;
}
