package com.shumi365.digital.system.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.shumi365.digital.core.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

@Schema(description = "导入导出管理")
@Data
@Accessors(chain = true)
@TableName("sys_import_export_record")
public class SysImportExportRecord extends BaseEntity {
    private static final long serialVersionUID = 1L;


    @Schema(description = "上传或导出状态（0进行中，  1成功，2失败）")
    private String status;

    @Schema(description = "地址")
    private String url;

    @Schema(description = "导入导出类型 0导入 1导出")
    private String type;

    @Schema(description = "文件名称")
    private String name;


    @Schema(description = "失败原因")
    private String message;

}
