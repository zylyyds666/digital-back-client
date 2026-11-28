package com.shumi365.digital.biz.sms.send.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.biz.sms.send.domain.entity.SmsProxyMobile;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "代发手机号分页查询")
@Data
public class SmsProxyMobilePageQuery extends AbstractPageQuery<SmsProxyMobile> {

    @Schema(description = "手机号")
    private String mobile;

    @Schema(description = "联系人")
    private String contactName;

    @Schema(description = "号码来源: MANUAL-手动添加, CONTACT_BOOK-通讯录, IMPORT-导入")
    private String source;

    @Schema(description = "唯一标识(外部系统ID等)")
    private Long uniqueKey;

    @Schema(description = "状态: VALID-有效, INVALID-无效, DUPLICATE-重复")
    private String status;

    @Override
    public LambdaQueryWrapper<SmsProxyMobile> addLambdaQueryCondition() {
        LambdaQueryWrapper<SmsProxyMobile> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.like(StrUtil.isNotBlank(mobile), SmsProxyMobile::getMobile, StrUtil.trim(mobile));
        queryWrapper.like(StrUtil.isNotBlank(contactName), SmsProxyMobile::getContactName, StrUtil.trim(contactName));
        queryWrapper.eq(StrUtil.isNotBlank(source), SmsProxyMobile::getSource, StrUtil.trim(source));
        queryWrapper.eq(ObjUtil.isNotNull(uniqueKey), SmsProxyMobile::getUniqueKey, uniqueKey);
        queryWrapper.eq(StrUtil.isNotBlank(status), SmsProxyMobile::getStatus, StrUtil.trim(status));
        queryWrapper.orderByDesc(SmsProxyMobile::getCreateTime);

        return queryWrapper;
    }
}
