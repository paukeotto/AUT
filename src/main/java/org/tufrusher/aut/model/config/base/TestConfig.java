package org.tufrusher.aut.model.config.base;

import lombok.Data;

/**
 * @author 璃樘鼎臻
 * @since 2025/12/24 15:57
 **/
@Data
public class TestConfig {
    /**
     * 启用失败的测试用例反馈确认
     */
    private Boolean enableFailFeedback=true;
    /**
     * 启用无效等价域测试用例生成
     */
    private Boolean enableInvalidDomain=true;
    /**
     * 无效等价域测试抛出异常
     */
    private Boolean enableInvalidException=true;
    /**
     * 等价域划分的t值组合
     */
    private Integer tValue=2;
    /**
     * 产生测试用例数
     */
    private Integer maxCases=10;
    /**
     * 使用低性能的llm
     */
    private Boolean lowPower=false;
}
