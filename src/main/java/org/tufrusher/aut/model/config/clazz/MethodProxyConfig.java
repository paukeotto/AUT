package org.tufrusher.aut.model.config.clazz;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * 一个字段对象的方法如果要求代理类模拟，有这些配置
 *
 * @author 璃樘鼎臻
 * @since 2026/1/16 02:41
 **/
@Data
public class MethodProxyConfig {
    private String name;
    private List<MethodReflectConfig> methodReflectConfigs=new ArrayList<>();
}
