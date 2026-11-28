package com.shumi365.digital.auth.domain.dto;

import cn.hutool.core.util.StrUtil;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;
import com.shumi365.digital.core.common.enums.WxMiniAppTypeEnum;
import com.shumi365.digital.core.common.exception.MyException;

/**
 * 获取不限制的小程序码参数
 */
@Schema(description = "获取不限制的小程序码参数")
@Accessors(chain = true)
@Data
public class GetUnlimitedQRCodeDTO {

    @Schema(description = "微信小程序类型：person求职者用户 unit单位用户 university院校用户")
    private String wxMiniAppType;

    @Schema(description = "默认是主页，页面 page，例如 pages/index/index，根路径前不要填加 /，不能携带参数（参数请放在scene字段里），如果不填写这个字段，默认跳主页面。scancode_time为系统保留参数，不允许配置")
    private String page;

    @Schema(description = "默认是true，检查page 是否存在，为 true 时 page 必须是已经发布的小程序存在的页面（否则报错）；为 false 时允许小程序未发布或者 page 不存在， 但page 有数量上限（60000个）请勿滥用。")
    private boolean checkPath = true;

    @Schema(description = "要打开的小程序版本。正式版为 \"release\"，体验版为 \"trial\"，开发版为 \"develop\"。默认是正式版。")
    private String envVersion;

    @Schema(description = "最大32个可见字符，只支持数字，大小写英文以及部分特殊字符：!#$&'()*+,/:;=?@-._~，其它字符请自行编码为合法字符（因不支持%，中文无法使用 urlencode 处理，请使用其他编码方式）")
    private String scene;

    /**
     * 检测参数
     * @param
     */
    public void validate() {
        if (StrUtil.isBlank(wxMiniAppType)) {
            throw new MyException("微信小程序类型不能为空");
        }
        WxMiniAppTypeEnum.validate(wxMiniAppType);
    }
}
