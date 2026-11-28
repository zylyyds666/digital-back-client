package com.shumi365.digital.system.domain.query;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import com.shumi365.digital.system.domain.entity.SysFile;
import com.shumi365.digital.system.domain.entity.SysImportExportRecord;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 导入导出分页查询
 */
@Schema(description = "导入导出分页查询")
@Data
public class SysImportExportRecordPageQuery extends AbstractPageQuery<SysImportExportRecord> {

    @Schema(description = "上传或导出状态（0进行中，  1成功，2失败）")
    private String status;

    @Schema(description = "地址")
    private String url;

    @Schema(description = "导入导出类型 0导入 1导出")
    private String type;

    @Schema(description = "文件名称")
    private String name;

    @Schema(description = "导入导出类型0客户签名白名单导出 1客户号码白名单导出")
    private String exportType;


    @Override
    public LambdaQueryWrapper<SysImportExportRecord> addLambdaQueryCondition() {
        LambdaQueryWrapper<SysImportExportRecord> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(StrUtil.isNotBlank(status),SysImportExportRecord::getStatus,status);
        queryWrapper.eq(StrUtil.isNotBlank(type),SysImportExportRecord::getType,type);
//        queryWrapper.eq(StrUtil.isNotBlank(exportType),SysImportExportRecord::getExportType,exportType);
        queryWrapper.eq(StrUtil.isNotBlank(name),SysImportExportRecord::getName,name);
        queryWrapper.orderByDesc(SysImportExportRecord::getCreateTime);
        return queryWrapper;
    }
}
