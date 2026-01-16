package org.tufrusher.aut.model.config.clazz;

import lombok.Data;

/**
 * 提供给llm的示例配置
 *
 * @author 璃樘鼎臻
 * @since 2026/1/16 13:17
 **/
@Data
public class ExampleConfig {
    private String paramValue;
    private String resultValue;
}
