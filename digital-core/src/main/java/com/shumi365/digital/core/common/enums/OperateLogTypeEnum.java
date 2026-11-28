package com.shumi365.digital.core.common.enums;

import lombok.Getter;

/**
 * 操作日志类型枚举
 * @author qun
 */
@Getter
public enum OperateLogTypeEnum {

    /**
     * 其它
     */
    OTHER,

    /**
     * 新增
     */
    INSERT,

    /**
     * 修改
     */
    UPDATE,

    /**
     * 重置
     */
    RESET,

    /**
     * 删除
     */
    DELETE,

    /**
     * 授权
     */
    GRANT,

    /**
     * 导出
     */
    EXPORT,

    /**
     * 导入
     */
    IMPORT,

    /**
     * 强退
     */
    FORCE,

    /**
     * 清空数据
     */
    CLEAN,
}
