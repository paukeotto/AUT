package org.tufrusher.aut.model.config.clazz;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * 单个字段配置
 *
 * @author 璃樘鼎臻
 * @since 2026/1/15 17:35
 **/
@Data
public class FieldConfig {
    private String name;
    private String type;
    private String mode;
    private String realObjectJson;
    private List<MethodProxyConfig> methodProxyConfigs=new ArrayList<>();
}
