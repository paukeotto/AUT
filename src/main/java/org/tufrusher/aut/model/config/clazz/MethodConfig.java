package org.tufrusher.aut.model.config.clazz;

import lombok.Data;
import java.util.ArrayList;
import java.util.List;

/**
 * 单个待测方法配置
 *
 * @author 璃樘鼎臻
 * @since 2026/1/15 17:37
 **/
@Data
public class MethodConfig {
    private String methodName;
    private String methodDescription;
    private List<ParamDescriptionConfig> paramDescriptionConfigs=new ArrayList<>();
    private String resultType;
    private String resultDescription;
    private List<ExampleConfig> exampleConfigs=new ArrayList<>();
}
