package org.tufrusher.aut.processor;

import com.alibaba.fastjson.JSON;
import org.tufrusher.aut.agent.TestCaseProduceAssistant;
import org.tufrusher.aut.model.bo.AssistantFeedBack;
import org.tufrusher.aut.model.bo.TestCase;
import org.tufrusher.aut.model.bo.TestLog;
import org.tufrusher.aut.singleton.TestCaseProduceAssistantSingleton;
import org.tufrusher.aut.storage.DialogIdStorage;
import org.tufrusher.aut.tool.TestCaseProducePromptProducer;

import java.util.ArrayList;
import java.util.List;

/**
 * 以异常为输出的无效等价域用例产生器
 *
 * @author 璃樘鼎臻
 * @since 2026/1/31 17:51
 **/
public class InvalidTestCaseProduceExceptionProcessor implements TestCaseProduceProcessor {
    private final TestCaseProduceAssistant testCaseProduceAssistant= TestCaseProduceAssistantSingleton.getInstance();
    @Override
    public void process(List<Class<?>>classList,Class<?>resultType,List<TestCase> testCases, List<TestLog> successTestLogs, List<TestLog> failTestLogs) {
        String prompt= TestCaseProducePromptProducer.processInvalidException();
        String result=testCaseProduceAssistant.chat(DialogIdStorage.getTestCaseAssistanceId(),prompt);
        List<AssistantFeedBack> assistantFeedBacks= JSON.parseArray(result, AssistantFeedBack.class);
        for (AssistantFeedBack assistantFeedBack : assistantFeedBacks) {
            TestCase testCase = new TestCase();
            testCase.setAnalyzeMode(assistantFeedBack.getAnalyzeMode());
            List<String> params = assistantFeedBack.getParams();
            List<Object> paramsObject = new ArrayList<>();
            for (int j = 0; j < params.size(); j++) {
                Class<?> paramType = classList.get(j);
                paramsObject.add(JSON.parseObject(params.get(j), paramType));
            }
            testCase.setParams(paramsObject);
            if (assistantFeedBack.getException() != null) {
                testCase.setException(JSON.parseObject(assistantFeedBack.getException()));
            }
            testCases.add(testCase);
        }
    }
}
