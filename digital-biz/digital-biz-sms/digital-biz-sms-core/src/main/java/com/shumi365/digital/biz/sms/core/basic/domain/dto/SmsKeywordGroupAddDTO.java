package com.shumi365.digital.biz.sms.core.basic.domain.dto;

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

@Schema(description = "添加关键字分组参数")
@Data
public class SmsKeywordGroupAddDTO {

    @Schema(description = "分组名称")
    @NotBlank(message = "分组名称不能为空")
    @Size(max = 20, message = "分组名称长度不能超过20字")
    private String groupName;

    @Schema(description = "分组类别：0-系统 1-自定义")
    @NotNull(message = "分组类别不能为空")
    private Integer groupType;

    @Schema(description = "开始时间")
    @JsonFormat(timezone = "GMT+8", pattern = "HH:mm")
    @DateTimeFormat(pattern = "HH:mm")
    @NotNull(message = "开始时间不能为空")
    private Date startTime;

    @Schema(description = "结束时间")
    @JsonFormat(timezone = "GMT+8", pattern = "HH:mm")
    @DateTimeFormat(pattern = "HH:mm")
    @NotNull(message = "结束时间不能为空")
    private Date endTime;

    @Schema(description = "描述")
    @Size(max = 100, message = "描述长度不能超过100字")
    private String remark;

    /**
     * 检测参数
     */
    public void validate() {
        if (StrUtil.isBlank(groupName)) {
            throw new MyException("分组名称不能为空");
        }
        groupName = groupName.trim();
        if (groupName.length() > 20) {
            throw new MyException("分组名称长度不能超过20字");
        }
        if (ObjUtil.isNull(groupType)) {
            throw new MyException("分组类别不能为空");
        }
        if (ObjUtil.isNull(startTime)) {
            throw new MyException("开始时间不能为空");
        }
        if (ObjUtil.isNull(endTime)) {
            throw new MyException("结束时间不能为空");
        }
        if (StrUtil.isNotBlank(remark)) {
            remark = remark.trim();
            if (remark.length() > 100) {
                throw new MyException("描述长度不能超过100字");
            }
        }
    }
}
