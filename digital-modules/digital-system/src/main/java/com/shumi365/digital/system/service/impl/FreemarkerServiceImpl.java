package com.shumi365.digital.system.service.impl;

import com.lowagie.text.pdf.BaseFont;
import freemarker.template.Configuration;
import freemarker.template.Template;
import lombok.extern.slf4j.Slf4j;
import com.shumi365.digital.core.common.enums.TemplateTypeEnum;
import com.shumi365.digital.core.common.utils.Base64ImgReplacedElementFactory;
import com.shumi365.digital.system.service.FreemarkerService;
import org.springframework.stereotype.Service;
import org.xhtmlrenderer.layout.SharedContext;
import org.xhtmlrenderer.pdf.ITextRenderer;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

/**
 * Freemarker接口实现
 */
@Slf4j
@Service
public class FreemarkerServiceImpl implements FreemarkerService {
    private Configuration configuration = null;
    private Map<String, Template> allTemplates = null;

    public FreemarkerServiceImpl() {
        configuration  = new Configuration(Configuration.VERSION_2_3_32);
        configuration.setDefaultEncoding("utf-8");
        configuration.setClassForTemplateLoading(
                this.getClass(), "/templates");
        configuration.setClassicCompatible(true);
        allTemplates = new HashMap<>();
        try {
            allTemplates.put(TemplateTypeEnum.RESUME_WORD.getValue(), configuration.getTemplate(TemplateTypeEnum.RESUME_WORD.getTemplate()));
            allTemplates.put(TemplateTypeEnum.RESUME_PDF.getValue(), configuration.getTemplate(TemplateTypeEnum.RESUME_PDF.getTemplate()));
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    @Override
    public byte[] createDoc(Map<?, ?> dataMap, String templateName) {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try {
            Template t = allTemplates.get(templateName);
//			Writer docout = new BufferedWriter(new OutputStreamWriter(output));
            // 这个地方不能使用FileWriter因为需要指定编码类型否则生成的Word文档会因为有无法识别的编码而无法打开
            Writer writer = new OutputStreamWriter(output, "UTF-8");
            t.process(dataMap, writer);
            writer.close();

            return output.toByteArray();
        } catch (Exception ex) {
            ex.printStackTrace();
            throw new RuntimeException(ex);
        }
    }

    @Override
    public byte[] createPdf(Map<?, ?> dataMap, String templatName) {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try {
            Template t = allTemplates.get(templatName);
            StringWriter sw = new StringWriter();
            t.process(dataMap, sw);
            sw.flush();

            ITextRenderer renderer = new ITextRenderer();
            SharedContext sharedContext = renderer.getSharedContext();
            // 解决base64图片支持问题
            sharedContext.setReplacedElementFactory(new Base64ImgReplacedElementFactory());
            sharedContext.getTextRenderer().setSmoothingThreshold(0);
            renderer.getFontResolver().addFont("/templates/fonts/simsun.ttc", BaseFont.IDENTITY_H, BaseFont.NOT_EMBEDDED);
            renderer.setDocumentFromString(sw.toString());
            renderer.layout();
            renderer.createPDF(output, false);
            renderer.finishPDF();

            return output.toByteArray();
        } catch (Exception ex) {
            ex.printStackTrace();
            throw new RuntimeException(ex);
        }
    }
}
