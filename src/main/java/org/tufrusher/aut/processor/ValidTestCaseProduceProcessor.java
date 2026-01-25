package org.tufrusher.aut.processor;

import org.tufrusher.aut.model.bo.TestCase;
import org.tufrusher.aut.model.bo.TestLog;

import java.util.ArrayList;
import java.util.List;

/**
 * 产生有效等价域中的测试用例
 *
 * @author 璃樘鼎臻
 * @since 2026/1/26 02:09
 **/
public class ValidTestCaseProduceProcessor implements TestCaseProduceProcessor{
    @Override
    public void process(List<TestCase> testCases, List<TestLog> successTestLogs, List<TestLog> failTestLogs) {
        TestCase testCase=new TestCase();
        int a=1;
        int b=2;
        int c=3;
        List<Object> list=new ArrayList<>();
        list.add(a);
        list.add(b);
        testCase.setParams(list);
        testCase.setResult(c);
        testCase.setAnalyzeMode("testMode");
        testCases.add(testCase);
    }
}
