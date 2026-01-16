package org.tufrusher.aut.model.config.clazz;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * 保存代理类方法的代理映射
 *
 * @author 璃樘鼎臻
 * @since 2026/1/16 03:08
 **/
@Data
public class MethodReflectConfig {
    private List<ReflectParamConfig> reflectParamConfigs=new ArrayList<>();
    private String resultValue;
    private String resultType;
}
