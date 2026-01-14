package org.tufrusher.aut.tool;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.serializer.SerializerFeature;
import net.bytebuddy.ByteBuddy;
import net.bytebuddy.implementation.InvocationHandlerAdapter;
import net.bytebuddy.matcher.ElementMatchers;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;

/**
 * 用于生产桩对象的工具
 *
 * @author 璃樘鼎臻
 * @since 2026/1/14 14:16
 **/
public class StubObjectProducer {
    /**
     * 根据指定映射动态代理产生
     * @param clazz 将代理产生的类信息
     * @param stubReflect 由方法名->(参数表json->返回值json)的映射,json应带有@type字段
     * @return 桩对象
     * @param <T> 类泛型
     */
    public static <T> T createStubObject(Class<T> clazz, HashMap<String,HashMap<String,String>> stubReflect) throws InstantiationException, IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        InvocationHandler handler=(proxy, method, args) ->{
            HashMap<String,String> paramReflect=stubReflect.get(method.getName());
            if(paramReflect==null||paramReflect.isEmpty()){
                return null;
            }
            return JSON.parse(paramReflect.get(JSON.toJSONString(args, SerializerFeature.WriteClassName)));
        };
        return (T) new ByteBuddy()
                .subclass(clazz.isInterface() ? Object.class : clazz)
                .implement(clazz.isInterface() ? new Class[]{clazz} : new Class[0])
                .method(ElementMatchers.any())
                .intercept(InvocationHandlerAdapter.of(handler))
                .make()
                .load(clazz.getClassLoader())
                .getLoaded()
                .getDeclaredConstructor()
                .newInstance();
    }
}
