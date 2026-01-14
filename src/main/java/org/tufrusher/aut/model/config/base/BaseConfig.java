package org.tufrusher.aut.model.config.base;

import lombok.Data;

/**
 * 全局配置数据模型
 * @author 璃樘鼎臻
 * @since 2025/12/23 02:17
 **/
@Data
public class BaseConfig {
    private LargeLanguageModelConfig llm=new LargeLanguageModelConfig();
    private AutoUnitTestConfig aut=new AutoUnitTestConfig();
    private TestConfig test=new TestConfig();
}
