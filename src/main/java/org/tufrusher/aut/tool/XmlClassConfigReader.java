package org.tufrusher.aut.tool;

import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.Element;
import org.dom4j.io.SAXReader;
import org.tufrusher.aut.model.config.clazz.*;
import java.util.List;

/**
 * 读取一份XML类配置
 *
 * @author 璃樘鼎臻
 * @since 2026/1/16 13:24
 **/
public class XmlClassConfigReader {
    /**
     * 读取一个xml类配置文件产生配置对象
     * @param path 文件路径
     * @return 类配置对象
     */
    public static XmlClassConfig readClassConfigByPath(String path) throws DocumentException {
        SAXReader reader = new SAXReader();
        Document doc = reader.read(FileFromResourceGetter.getByPath(path));
        XmlClassConfig config=new XmlClassConfig();
        Element root = doc.getRootElement();
        config.setName(root.attributeValue("name"));
        List<Element> fieldElements = root.elements("field");
        //获取字段配置
        for(Element fieldElement:fieldElements){
            FieldConfig fieldConfig=new FieldConfig();
            fieldConfig.setName(fieldElement.attributeValue("name"));
            fieldConfig.setType(fieldElement.attributeValue("type"));
            fieldConfig.setMode(fieldElement.attributeValue("mode"));
            if("json".equals(fieldConfig.getMode())){
                fieldConfig.setRealObjectJson(fieldElement.getText().trim());
            }else if("stub".equals(fieldConfig.getMode())){
                List<Element> methodElements = fieldElement.elements("method");
                //获取代理方法配置
                for(Element methodElement:methodElements){
                    MethodProxyConfig methodProxyConfig=new MethodProxyConfig();
                    methodProxyConfig.setName(methodElement.attributeValue("name"));
                    List<Element>reflectElements=methodElement.elements("reflect");
                    //获取映射配置
                    for(Element reflectElement:reflectElements){
                        MethodReflectConfig methodReflectConfig=new MethodReflectConfig();
                        methodReflectConfig.setResultValue(reflectElement.element("result").attributeValue("value"));
                        methodReflectConfig.setResultType(reflectElement.element("result").attributeValue("type"));
                        List<Element>paramElements=reflectElement.element("params").elements("param");
                        //获取输入参配置
                        for(Element paramElement:paramElements){
                            ReflectParamConfig reflectParamConfig=new ReflectParamConfig();
                            reflectParamConfig.setName(paramElement.attributeValue("name"));
                            reflectParamConfig.setType(paramElement.attributeValue("type"));
                            reflectParamConfig.setValue(paramElement.attributeValue("value"));
                            methodReflectConfig.getReflectParamConfigs().add(reflectParamConfig);
                        }
                        methodProxyConfig.getMethodReflectConfigs().add(methodReflectConfig);
                    }
                    fieldConfig.getMethodProxyConfigs().add(methodProxyConfig);
                }
            }
            config.getFieldConfigs().add(fieldConfig);
        }

        List<Element> methodElements = root.elements("method");
        for(Element methodElement:methodElements){
            MethodConfig methodConfig=new MethodConfig();
            methodConfig.setMethodDescription(methodElement.element("description").getText().trim());
            methodConfig.setMethodName(methodElement.attributeValue("name"));
            methodConfig.setResultType(methodElement.element("result").attributeValue("type"));
            methodConfig.setResultDescription(methodElement.element("result").getText().trim());
            List<Element>paramElements=methodElement.element("params").elements("param");
            //获取参数描述
            for(Element paramElement:paramElements){
                ParamDescriptionConfig paramDescriptionConfig=new ParamDescriptionConfig();
                paramDescriptionConfig.setType(paramElement.attributeValue("type"));
                paramDescriptionConfig.setName(paramElement.attributeValue("name"));
                paramDescriptionConfig.setDescription(paramElement.getText().trim());
                methodConfig.getParamDescriptionConfigs().add(paramDescriptionConfig);
            }
            List<Element> exampleElements = methodElement.elements("example");
            //获取示例
            for(Element exampleElement:exampleElements){
                ExampleConfig exampleConfig=new ExampleConfig();
                exampleConfig.setParamValue(exampleElement.element("param").attributeValue("value"));
                exampleConfig.setResultValue(exampleElement.element("result").attributeValue("value"));
                methodConfig.getExampleConfigs().add(exampleConfig);
            }
            config.getMethodConfigs().add(methodConfig);
        }
        return config;
    }
}
