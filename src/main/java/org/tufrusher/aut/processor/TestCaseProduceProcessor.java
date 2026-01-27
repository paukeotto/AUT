package org.tufrusher.aut.processor;

import org.tufrusher.aut.model.bo.TestCase;
import org.tufrusher.aut.model.bo.TestLog;

import java.util.List;

/**
 * 测试用例产生处理器必备的接口
 *
 * @author 璃樘鼎臻
 * @since 2026/1/24 00:41
 **/
public interface TestCaseProduceProcessor {
    /**
     * 生产测试用例
     * @param classList 参数表类型
     * @param resultType 返回值类型
     * @param testCases 待测用例集
     * @param successTestLogs 成功
     * @param failTestLogs 失败
     */
    void process(List<Class<?>>classList,Class<?>resultType,List<TestCase> testCases, List<TestLog> successTestLogs, List<TestLog> failTestLogs);
}
