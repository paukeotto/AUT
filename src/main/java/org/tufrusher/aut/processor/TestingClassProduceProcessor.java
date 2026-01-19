package org.tufrusher.aut.processor;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.serializer.SerializerFeature;
import org.tufrusher.aut.exception.AutException;
import org.tufrusher.aut.model.config.clazz.FieldConfig;
import org.tufrusher.aut.model.config.clazz.MethodProxyConfig;
import org.tufrusher.aut.model.config.clazz.MethodReflectConfig;
import org.tufrusher.aut.model.config.clazz.ReflectParamConfig;
import org.tufrusher.aut.singleton.TestingClassStorageSingleton;
import org.tufrusher.aut.singleton.XmlClassStorageSingleton;
import org.tufrusher.aut.storage.TestingClassStorage;
import org.tufrusher.aut.storage.XmlClassStorage;
import org.tufrusher.aut.tool.StubObjectProducer;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * 负责根据当前类配置产生被测对象
 *
 * @author 璃樘鼎臻
 * @since 2026/1/17 16:52
 **/
public class TestingClassProduceProcessor {
    private final XmlClassStorage xmlClassStorage= XmlClassStorageSingleton.getInstance();
    private final TestingClassStorage testingClassStorage= TestingClassStorageSingleton.getInstance();

    /**
     * 根据当前配置，产生并存储被测对象
     */
    public void updateTestingClass() throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException, NoSuchFieldException {
        String className=xmlClassStorage.getXmlClassConfig().getName();
        Class<?> clazz=Class.forName(className);
        Object object=clazz
                .getDeclaredConstructor()
                .newInstance();
        List<FieldConfig> fieldConfigs=xmlClassStorage.getXmlClassConfig().getFieldConfigs();
        for (FieldConfig fieldConfig : fieldConfigs) {
            String fieldName=fieldConfig.getName();
            String fieldType=fieldConfig.getType();
            String mode=fieldConfig.getMode();
            Field field=clazz.getDeclaredField(fieldName);
            field.setAccessible(true);
            if("json".equals(mode)){
                Object fieldObject= JSON.parseObject(fieldConfig.getRealObjectJson(),Class.forName(fieldType));
                field.set(object,fieldObject);
            } else if ("stub".equals(mode)) {
                List<MethodProxyConfig> methodProxyConfigs=fieldConfig.getMethodProxyConfigs();
                HashMap<String,HashMap<String,String>>reflect=new HashMap<>();
                for (MethodProxyConfig methodProxyConfig : methodProxyConfigs) {
                    List<MethodReflectConfig> methodReflectConfigs=methodProxyConfig.getMethodReflectConfigs();
                    String methodName=methodProxyConfig.getName();
                    HashMap<String,String>reflectMap=new HashMap<>();
                    for (MethodReflectConfig methodReflectConfig : methodReflectConfigs) {
                        List<Object>params=new ArrayList<>();
                        List<ReflectParamConfig> reflectParamConfigs=methodReflectConfig.getReflectParamConfigs();
                        String resultValue=methodReflectConfig.getResultValue();
                        String resultType=methodReflectConfig.getResultType();
                        for(ReflectParamConfig reflectParamConfig:reflectParamConfigs){
                            String paramValue=reflectParamConfig.getValue();
                            String paramType=reflectParamConfig.getType();
                            Object paramObject=JSON.parseObject(paramValue,Class.forName(paramType));
                            params.add(paramObject);
                        }
                        Object result=JSON.parseObject(resultValue,Class.forName(resultType));
                        reflectMap.put(JSON.toJSONString(params, SerializerFeature.WriteClassName),JSON.toJSONString(result,SerializerFeature.WriteClassName));
                    }
                    reflect.put(methodName,reflectMap);
                }
                Object stub=StubObjectProducer.createStubObject(Class.forName(fieldType),reflect);
                field.set(object,stub);
            }else{
                throw new AutException("错误的字段注入模式");
            }
        }
        testingClassStorage.setObject(object);
    }
}
