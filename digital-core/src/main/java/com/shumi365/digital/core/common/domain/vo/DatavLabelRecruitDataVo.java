package com.shumi365.digital.core.common.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

@Schema(description = "数据大屏招聘数据VO")
@Data
@Accessors(chain = true)
public class DatavLabelRecruitDataVo {

    @Schema(description = "区名")
    private String label;

    @Schema(description = "职位发布数")
    private long jobNumber;

    @Schema(description = "招聘人数")
    private long recruitingNumber;

    @Schema(description = "简历投递数")
    private long deliverNumber;

    @Schema(description = "供需比：投递人数/招聘人数")
    private BigDecimal ratioValue;

    @Schema(description = "省")
    private String unitAddressPro;

    @Schema(description = "市")
    private String unitAddressCity;

    @Schema(description = "区")
    private String unitAddressCounty;

    @Schema(description = "省")
    private String unitAddressProName;

    @Schema(description = "市")
    private String unitAddressCityName;

    @Schema(description = "区")
    private String unitAddressCountyName;
}
