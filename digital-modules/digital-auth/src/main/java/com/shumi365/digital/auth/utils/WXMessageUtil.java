package com.shumi365.digital.auth.utils;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

import java.util.HashMap;
import java.util.Map;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

/**
 * @Description: // 类说明，在创建类时要填写
 * @ClassName: WXMessageUtil    // 类名，会自动填充
 * @Author: zhangyunlong         // 创建者
 * @Date: 2023/11/16 16:20   // 时间
 */
public class WXMessageUtil {


//    public static Map<String, String> parse(String xml) throws Exception {
//        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
//        DocumentBuilder builder = factory.newDocumentBuilder();
//        Document document = builder.parse(new ByteArrayInputStream(xml.getBytes("UTF-8")));
//
//        Map<String, String> map = new HashMap<>();
//        NodeList nodes = document.getElementsByTagName("xml");
//        for (int i = 0; i < nodes.getLength(); i++) {
//            Node node = nodes.item(i);
//            Element element = (Element) node;
//            map.put(element.getAttribute("name"), element.getTextContent());
//        }
//
//        return map;
//    }



    public static Map<String, String> parse(String xml) throws ParserConfigurationException, IOException, SAXException {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        InputStream is = getStringStream(xml);
        Document document = builder.parse(is);
        NodeList allNodes = document.getFirstChild().getChildNodes();
        Node node;
        Map<String, String> map = new HashMap<>(0);
        int i = 0;
        while (i < allNodes.getLength()) {
            node = allNodes.item(i);
            if (node instanceof Element) {
                map.put(node.getNodeName(), node.getTextContent());
            }
            i++;
        }
        return map;
    }

    private static InputStream getStringStream(String sInputString) {
        ByteArrayInputStream tInputStringStream = null;
        if (sInputString != null && !"".equals(sInputString.trim())) {
            tInputStringStream = new ByteArrayInputStream(sInputString.getBytes());
        }
        return tInputStringStream;
    }


}
