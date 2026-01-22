package org.tufrusher.aut.model.bo;

import lombok.Data;

/**
 * 测试日志
 *
 * @author 璃樘鼎臻
 * @since 2026/1/21 15:34
 **/
@Data
public class TestLog {
    /**
     * 被测类名
     */
    private String className;
    /**
     * 被测方法
     */
    private String methodName;
    /**
     * 使用参数值
     */
    private String jsonParams;
    /**
     * 实际返回
     */
    private String jsonResult;
    /**
     * 正确返回
     */
    private String jsonAccurateResult;
    /**
     * 断言结果
     */
    private String assertResult;
    /**
     * 分析需求方法
     */
    private String analyzeMode;
    /**
     * 采用无效等价域
     */
    private Boolean hasInvalidValue;
    /**
     * 是断言失败复检的结果
     */
    private Boolean hasFeedbackValue;
}
