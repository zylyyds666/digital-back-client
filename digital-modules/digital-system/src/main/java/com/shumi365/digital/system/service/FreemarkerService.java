package com.shumi365.digital.system.service;

import java.util.Map;

/**
 * Freemarker接口
 */
public interface FreemarkerService {

    /**
     * 生成word文件
     *
     * @param dataMap 数据
     * @param templateName 模板名称
     * @return byte[]
     */
    byte[] createDoc(Map<?, ?> dataMap, String templateName);

    /**
     * 生成pdf文件
     *
     * @param dataMap 数据
     * @param templateName 模板名称
     * @return byte[]
     */
    byte[] createPdf(Map<?, ?> dataMap, String templateName);
}
