package com.shumi365.digital.biz.sms.register.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.biz.sms.register.domain.entity.SmsRegisterCustomContact;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import com.shumi365.digital.core.common.utils.SmCryptoUtil;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;
import java.util.stream.Collectors;

@Schema(description = "通讯录联系人分页查询")
@Data
public class SmsRegisterCustomContactPageQuery extends AbstractPageQuery<SmsRegisterCustomContact> {

    @Schema(description = "客户Id")
    private Long customerId;

    @Schema(description = "所属分组ID")
    private Long groupId;

    @Schema(description = "多个分组ID列表(支持多选查询, id为-1时表示包含未分组数据)")
    private List<Long> groupIds;

    @Schema(description = "分组状态：all-所有联系人(默认)，grouped-已分组，ungrouped-未分组")
    private String groupStatus;

    @Schema(description = "联系人姓名")
    private String contactName;

    @Schema(description = "手机号")
    private String phone;

    @Schema(description = "公司名称")
    private String companyName;

    @Override
    public LambdaQueryWrapper<SmsRegisterCustomContact> addLambdaQueryCondition() {
        LambdaQueryWrapper<SmsRegisterCustomContact> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ObjUtil.isNotNull(customerId), SmsRegisterCustomContact::getCustomerId, customerId);
        if (ObjUtil.isNotNull(groupId)) {
            queryWrapper.eq(SmsRegisterCustomContact::getGroupId, groupId);
        } else if (groupIds != null && !groupIds.isEmpty()) {
            // 多分组查询：-1表示未分组数据
            List<Long> validGroupIds = groupIds.stream().filter(ObjUtil::isNotNull).distinct().collect(Collectors.toList());
            queryWrapper.in(SmsRegisterCustomContact::getGroupId, validGroupIds);
        } else if ("ungrouped".equals(groupStatus)) {
            queryWrapper.eq(SmsRegisterCustomContact::getGroupId, -1L);
        } else if ("grouped".equals(groupStatus)) {
            queryWrapper.ne(SmsRegisterCustomContact::getGroupId, -1L);
        }
        // groupStatus为all或null时不做过滤，查全部
        queryWrapper.like(StrUtil.isNotBlank(contactName), SmsRegisterCustomContact::getContactName, StrUtil.trim(contactName));
        queryWrapper.like(StrUtil.isNotBlank(phone), SmsRegisterCustomContact::getPhone, SmCryptoUtil.doSm4CbcEncrypt(StrUtil.trim(phone)));
        queryWrapper.like(StrUtil.isNotBlank(companyName), SmsRegisterCustomContact::getCompanyName, StrUtil.trim(companyName));
        queryWrapper.orderByDesc(SmsRegisterCustomContact::getCreateTime);
        return queryWrapper;
    }
}
