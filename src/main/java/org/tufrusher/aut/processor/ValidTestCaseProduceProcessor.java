package org.tufrusher.aut.processor;

import com.alibaba.fastjson.JSON;
import org.tufrusher.aut.agent.TestCaseProduceAssistant;
import org.tufrusher.aut.model.bo.AssistantFeedBack;
import org.tufrusher.aut.model.bo.TestCase;
import org.tufrusher.aut.model.bo.TestLog;
import org.tufrusher.aut.model.config.base.TestConfig;
import org.tufrusher.aut.model.config.clazz.MethodConfig;
import org.tufrusher.aut.model.config.clazz.ParamDescriptionConfig;
import org.tufrusher.aut.singleton.AutoUnitTestStorageSingleton;
import org.tufrusher.aut.singleton.TestCaseProduceAssistantSingleton;
import org.tufrusher.aut.singleton.TestingMethodParamStorageSingleton;
import org.tufrusher.aut.storage.AutoUnitTestStorage;
import org.tufrusher.aut.storage.DialogIdStorage;
import org.tufrusher.aut.storage.TestingMethodParamStorage;
import org.tufrusher.aut.tool.TestCaseProducePromptProducer;

import java.util.ArrayList;
import java.util.List;

/**
 * 产生有效等价域中的测试用例
 *
 * @author 璃樘鼎臻
 * @since 2026/1/26 02:09
 **/
public class ValidTestCaseProduceProcessor implements TestCaseProduceProcessor{
    private final TestCaseProduceAssistant testCaseProduceAssistant= TestCaseProduceAssistantSingleton.getInstance();
    private final TestingMethodParamStorage testingMethodParamStorage= TestingMethodParamStorageSingleton.getInstance();
    private final AutoUnitTestStorage autoUnitTestStorage= AutoUnitTestStorageSingleton.getInstance();
    @Override
    public void process(List<Class<?>>classList,Class<?>resultType,List<TestCase> testCases, List<TestLog> successTestLogs, List<TestLog> failTestLogs) {
        MethodConfig methodConfig=testingMethodParamStorage.getMethodConfig();
        TestConfig testConfig=autoUnitTestStorage.getBaseConfig().getTest();
        String prompt= TestCaseProducePromptProducer.processValid(
                methodConfig.getMethodDescription(),
                methodConfig
                        .getParamDescriptionConfigs()
                        .stream()
                        .map(ParamDescriptionConfig::getDescription)
                        .toList(),
                methodConfig.getResultDescription(),
                methodConfig.getExampleConfigs(),
                testConfig.getMaxCases(),
                testConfig.getTValue()
        );
        DialogIdStorage.nextTestCaseAssistanceId();
        String result=testCaseProduceAssistant.chat(DialogIdStorage.getTestCaseAssistanceId(),prompt);
        List<AssistantFeedBack> assistantFeedBacks= JSON.parseArray(result, AssistantFeedBack.class);
        for (AssistantFeedBack assistantFeedBack : assistantFeedBacks) {
            TestCase testCase = new TestCase();
            testCase.setAnalyzeMode(assistantFeedBack.getAnalyzeMode());
            List<String> params = assistantFeedBack.getParams();
            List<Object> paramsObject = new ArrayList<>();
            for (int j = 0; j < params.size(); j++) {
                Class<?> paramType = classList.get(j);
                if(paramType.equals(String.class)){
                    paramsObject.add(params.get(j));
                }else{
                    paramsObject.add(JSON.parseObject(params.get(j), paramType));
                }
            }
            testCase.setParams(paramsObject);
            if (assistantFeedBack.getResult() != null) {
                if(resultType.equals(String.class)){
                    testCase.setResult(assistantFeedBack.getResult());
                }else{
                    testCase.setResult(JSON.parseObject(assistantFeedBack.getResult(), resultType));
                }
            }
            if (assistantFeedBack.getException() != null) {
                testCase.setException(JSON.parseObject(assistantFeedBack.getException()));
            }
            testCases.add(testCase);
        }
    }
}
