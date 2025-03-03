package com.feng;

import com.feng.pojo.ConfigPojo;
import com.feng.pojo.Datasource;
import org.dom4j.Document;
import org.dom4j.Element;
import org.dom4j.io.SAXReader;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/**
 * @version 1.0
 * @Author txf
 * @Date 2025/3/3 15:06
 * @注释 dom4j解析xml文件
 */
public class Dom4jXmlParse {
    private static final String CONFIG_XML_PATH = "test.xml";

    public static void main(String[] args) {
        ConfigPojo pojo = parseConfigXml();
        System.out.println(pojo);
    }
    public static ConfigPojo parseConfigXml() {
        ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
        try (
                InputStream inputStream = classLoader.getResourceAsStream(CONFIG_XML_PATH)
        ){
            ConfigPojo config = new ConfigPojo();
            // 1. 创建 SAXReader 对象
            SAXReader reader = new SAXReader();
            // 2. 加载 XML 文件
            Document document = reader.read(inputStream);
            // 3. 获取根元素 <configuration>
            Element root = document.getRootElement();
            // 4. 解析基础配置
            String port = root.elementText("port");
            String appName = root.elementText("appName");
            config.setPort(Integer.parseInt(port));
            config.setAppName(appName);
            // 5. 解析注册中心 <registry>
            Element registryElem = root.element("registry");
            String registryType = registryElem.attributeValue("type");
            String registryUrl = registryElem.attributeValue("url");
            config.setRegistry(registryType + ":" + registryUrl);
            // 6. 解析压缩器 <compressor>
            Element compressorElem = root.element("compressor");
            String code = compressorElem.attributeValue("code");
            String name = compressorElem.attributeValue("name");
            String clazz = compressorElem.attributeValue("class");
            config.setCompressor( "【压缩器：】" + code + ":" + name + ":" + clazz);
            //
            List<String> ser = new ArrayList<>();
            Element services = root.element("services");
            List<Element> serviceElems = services.elements("service");
            for (Element serviceElem : serviceElems) {
                ser.add(serviceElem.getTextTrim());
            }
            config.setServices(ser);
            // 7. 解析数据源 <datasources>
            Element datasourcesElem = root.element("datasources");
            List<Element> datasourceElems = datasourcesElem.elements("datasource");
            List<Datasource> datasources = new ArrayList<>();
            for (Element dsElem : datasourceElems) {
                Datasource ds = new Datasource();
                ds.setName(dsElem.attributeValue("name"));

                String driverClassName = dsElem.attributeValue("driverClassName");
                Class<?> driver = Class.forName(driverClassName);
                ds.setDriverClassName(driver);

                ds.setUrl(dsElem.attributeValue("url"));
                ds.setUsername(dsElem.attributeValue("username"));
                ds.setPassword(dsElem.attributeValue("password"));
                datasources.add(ds);
            }
            config.setDataSources(datasources);
            return config;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
