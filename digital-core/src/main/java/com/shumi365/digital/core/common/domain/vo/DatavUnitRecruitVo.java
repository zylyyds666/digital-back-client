package com.shumi365.digital.core.common.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

@Schema(description = "数据大屏单位排行榜VO")
@Data
@Accessors(chain = true)
public class DatavUnitRecruitVo {

    @Schema(description = "单位名称")
    private String unitName;

    @Schema(description = "单位类别")
    private String unitType;

    @Schema(description = "单位所属区域")
    private String unitArea;

    @Schema(description = "职位发布数")
    private long jobNumber;

    @Schema(description = "招聘人数")
    private long recruitingNumber;

    @Schema(description = "简历投递数")
    private long deliverNumber;

    @Schema(description = "供需比：投递人数/招聘人数")
    private BigDecimal ratioValue;


    @Schema(description = "单位类别")
    private String unitIndustry;

    @Schema(description = "单位等级")
    private String unitGrade;

    @Schema(description = "单位所在地省")
    private String unitAddressPro;

    @Schema(description = "单位所在地市")
    private String unitAddressCity;

    @Schema(description = "单位所在地区县")
    private String unitAddressCounty;



    @Schema(description = "单位类别名称")
    private String unitIndustryName;

    @Schema(description = "单位等级名称")
    private String unitGradeName;

    @Schema(description = "单位所在地省名称")
    private String unitAddressProName;

    @Schema(description = "单位所在地市名称")
    private String unitAddressCityName;

    @Schema(description = "单位所在地区县名称")
    private String unitAddressCountyName;
}
