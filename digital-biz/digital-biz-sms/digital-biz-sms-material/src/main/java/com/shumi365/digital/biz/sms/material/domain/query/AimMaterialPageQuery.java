package com.shumi365.digital.biz.sms.material.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.biz.sms.material.domain.entity.AimMaterial;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "aim短信素材分页查询")
@Data
public class AimMaterialPageQuery extends AbstractPageQuery<AimMaterial> {
    @Schema(description = "客户账号")
    private String account;

    @Schema(description = "资源类型（image/video，对应接口 resourceType）")
    private String resourceType;

    @Schema(description = "图片比例（oneToOne/sixteenToNine 等，仅 image 类型必填）")
    private String imageRate;

    @Schema(description = "审核状态（-1 = 审核中 / 0 = 通过 / 1 = 失败，对应回调 auditStatus）")
    private Integer auditStatus;

    @Schema(description = "0正常1禁用")
    private Integer status;

    @Schema(description = "系统审核状态")
    private Integer checkStatus;

    @Override
    public LambdaQueryWrapper<AimMaterial> addLambdaQueryCondition() {
        LambdaQueryWrapper<AimMaterial> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(StrUtil.isNotBlank(account), AimMaterial::getAccount, StrUtil.trim(account));
        queryWrapper.eq(StrUtil.isNotBlank(resourceType), AimMaterial::getResourceType, StrUtil.trim(resourceType));
        queryWrapper.eq(StrUtil.isNotBlank(imageRate), AimMaterial::getImageRate, StrUtil.trim(imageRate));
        queryWrapper.eq(ObjUtil.isNotNull(auditStatus), AimMaterial::getAuditStatus, auditStatus);
        queryWrapper.eq(ObjUtil.isNotNull(status), AimMaterial::getStatus, status);
        queryWrapper.eq(ObjUtil.isNotNull(checkStatus), AimMaterial::getCheckStatus, checkStatus);

        return queryWrapper;
    }
}
