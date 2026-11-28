package com.shumi365.digital.biz.sms.account.domain.dto;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.enums.CustomProtocolTypeEnum;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.NumberUtil;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.util.List;

/**
 * 添加接口账号参数
 */
@Schema(description = "添加客户账号")
@Data
public class SmsAccountAddDTO {

    @Schema(description = "客户Id")
    private Long customerId;

    @Schema(description = "账号名称")
    @NotBlank(message = "账号名称不能为空")
    @Size(max = 30, message = "账号名称长度不能超过30字")
    private String accountName;

    @Schema(description = "产品代码")
    @Hidden
    private String productCode;

    @Schema(description = "业务类型：字典business_type")
    @NotBlank(message = "业务类型不能为空")
    private String businessType;

    @Schema(description = "协议类型：CMPP2.0/HTTP")
    @NotBlank(message = "协议类型不能为空")
    private String protocolType;

    @Schema(description = "绑定IP")
    private List<String> checkIps;

    @Schema(description = "CMPP协议：服务代码")
    private String srcId;

    @Schema(description = "CMPP协议：连接数")
    private int socketCount;

    @Schema(description = "CMPP协议：最大速率")
    private int speed;


    /**
     * 检测参数
     */
    public void validate() {
        if (ObjUtil.isNull(customerId)) {
            throw new MyException("客户Id不能为空");
        }

        // 账号
        if (StrUtil.isBlank(accountName)) {
            throw new MyException("账号名称不能为空");
        }
        accountName = accountName.trim();
        if (accountName.length() > 30) {
            throw new MyException("账号名称长度不能超过30字");
        }

        if (StrUtil.isBlank(productCode)) {
            throw new MyException("产品代码不能为空");
        }
        productCode = productCode.trim();

        if (StrUtil.isBlank(businessType)) {
            throw new MyException("业务类型不能为空");
        }

        // 协议
        if (StrUtil.isBlank(protocolType)) {
            throw new MyException("协议类型不能为空");
        }
        protocolType = protocolType.trim();
        if (CustomProtocolTypeEnum.cmpp20.getValue().equals(protocolType)) {
            if (StrUtil.isBlank(srcId)) {
                srcId = "";
            } else {
                srcId = srcId.trim();
                if (srcId.length() > 20) {
                    throw new MyException("服务代码长度不能超过20位");
                }
                if (!NumberUtil.isNumeric(srcId)) {
                    throw new MyException("服务代码只能数字");
                }
            }

            if (socketCount <= 0) {
                socketCount = 1;
            }

            if (speed <= 0) {
                speed = 100;
            }
        } else if (!CustomProtocolTypeEnum.http.getValue().equals(protocolType)) {
            throw new MyException("协议类型不支持：" + protocolType);
        }

    }
}
