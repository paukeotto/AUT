package org.tufrusher.aut.model.config.clazz;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * 保存xml类测试配置信息
 *
 * @author 璃樘鼎臻
 * @since 2026/1/15 16:06
 **/
@Data
public class XmlClassConfig {
    private String name;
    private List<FieldConfig> fieldConfigs=new ArrayList<>();
    private List<MethodConfig> methodConfigs=new ArrayList<>();
}
