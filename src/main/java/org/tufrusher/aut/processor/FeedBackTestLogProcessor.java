package org.tufrusher.aut.processor;

import com.alibaba.fastjson.JSON;
import org.tufrusher.aut.agent.TestCaseProduceAssistant;
import org.tufrusher.aut.model.bo.TestCase;
import org.tufrusher.aut.model.bo.TestLog;
import org.tufrusher.aut.singleton.TestCaseProduceAssistantSingleton;
import org.tufrusher.aut.storage.DialogIdStorage;
import org.tufrusher.aut.tool.TestCaseProducePromptProducer;

import java.util.List;

/**
 * 反馈失败测试用例，评估可靠性
 *
 * @author 璃樘鼎臻
 * @since 2026/2/4 03:03
 **/
public class FeedBackTestLogProcessor implements TestCaseProduceProcessor{
    private final TestCaseProduceAssistant testCaseProduceAssistant= TestCaseProduceAssistantSingleton.getInstance();
    @Override
    public void process(List<Class<?>> classList, Class<?> resultType, List<TestCase> testCases, List<TestLog> successTestLogs, List<TestLog> failTestLogs) {
        if(failTestLogs==null|| failTestLogs.isEmpty()){
            return;
        }
        String prompt= TestCaseProducePromptProducer.processFeedback(failTestLogs);
        String result=testCaseProduceAssistant.chat(DialogIdStorage.getTestCaseAssistanceId(),prompt);
        List<String> list= JSON.parseArray(result, String.class);
        for(int i=0;i<list.size();i++){
            failTestLogs.get(i).setAssertResult(list.get(i));
            failTestLogs.get(i).setHasFeedbackValue(true);
        }
    }
}
