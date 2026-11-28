package com.shumi365.digital.file.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author qun
 */
@Schema(description = "文件上传VO")
@Accessors(chain = true)
@Data
public class FileUploadVo {
    private static final long serialVersionUID = 1L;

    @Schema(description = "文件id")
    private Long fileId;

    @Schema(description = "文件名称")
    private String fileName;

    @Schema(description = "文件地址")
    private String fileUrl;
}