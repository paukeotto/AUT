package org.tufrusher.aut.processor;

import org.tufrusher.aut.model.bo.TestCase;
import org.tufrusher.aut.model.bo.TestLog;

import java.lang.reflect.Method;
import java.util.List;

/**
 * 断言处理器必备的接口
 *
 * @author 璃樘鼎臻
 * @since 2026/1/24 00:41
 **/
public interface MethodInspectAssertProcessor {
    /**
     * 断言测试用例
     * @param testCases 待测用例集
     * @param successTestLogs 成功
     * @param failTestLogs 失败
     */
    void process(Method method,List<TestCase> testCases, List<TestLog> successTestLogs, List<TestLog> failTestLogs);
}
