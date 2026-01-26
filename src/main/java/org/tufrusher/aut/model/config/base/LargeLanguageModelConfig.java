package org.tufrusher.aut.model.config.base;

import lombok.Data;

/**
 * 访问大语言模型的配置模型
 *
 * @author 璃樘鼎臻
 * @since 2025/12/23 15:06
 **/
@Data
public class LargeLanguageModelConfig {
    private String baseUrl="http://localhost:11434/v1";
    private String modelName = "modelName";
    private String apiKey = "apiKey";
    private Double temperature=1.0;
    private Integer maxTokens=10000;
    private Integer timeOut=60;
    private Integer maxMessages=10;
}
