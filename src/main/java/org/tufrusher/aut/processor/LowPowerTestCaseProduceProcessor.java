package org.tufrusher.aut.processor;

import com.alibaba.fastjson.JSON;
import org.tufrusher.aut.agent.LowPowerAssistant;
import org.tufrusher.aut.agent.TestCaseProduceAssistant;
import org.tufrusher.aut.model.bo.AssistantFeedBack;
import org.tufrusher.aut.model.bo.TestCase;
import org.tufrusher.aut.model.bo.TestLog;
import org.tufrusher.aut.model.config.base.TestConfig;
import org.tufrusher.aut.model.config.clazz.MethodConfig;
import org.tufrusher.aut.model.config.clazz.ParamDescriptionConfig;
import org.tufrusher.aut.singleton.AutoUnitTestStorageSingleton;
import org.tufrusher.aut.singleton.LowPowerAssistantSingleton;
import org.tufrusher.aut.singleton.TestCaseProduceAssistantSingleton;
import org.tufrusher.aut.singleton.TestingMethodParamStorageSingleton;
import org.tufrusher.aut.storage.AutoUnitTestStorage;
import org.tufrusher.aut.storage.DialogIdStorage;
import org.tufrusher.aut.storage.TestingMethodParamStorage;
import org.tufrusher.aut.tool.TestCaseProducePromptProducer;

import java.util.ArrayList;
import java.util.List;

/**
 * 使用低参数llm
 *
 * @author 璃樘鼎臻
 * @since 2026/2/11 02:56
 **/
public class LowPowerTestCaseProduceProcessor implements TestCaseProduceProcessor{
    private final LowPowerAssistant lowPowerAssistant= LowPowerAssistantSingleton.getInstance();
    private final TestingMethodParamStorage testingMethodParamStorage= TestingMethodParamStorageSingleton.getInstance();
    private final AutoUnitTestStorage autoUnitTestStorage= AutoUnitTestStorageSingleton.getInstance();
    @Override
    public void process(List<Class<?>> classList, Class<?>resultType, List<TestCase> testCases, List<TestLog> successTestLogs, List<TestLog> failTestLogs) {
        MethodConfig methodConfig=testingMethodParamStorage.getMethodConfig();
        TestConfig testConfig=autoUnitTestStorage.getBaseConfig().getTest();
        Integer caseNum=testConfig.getMaxCases();
        String prompt= TestCaseProducePromptProducer.processLowPowerRequest(
                methodConfig.getMethodDescription(),
                methodConfig
                        .getParamDescriptionConfigs()
                        .stream()
                        .map(ParamDescriptionConfig::getDescription)
                        .toList(),
                methodConfig.getResultDescription(),
                methodConfig.getExampleConfigs()
        );
        String casePrompt= TestCaseProducePromptProducer.processLowPowerCase(methodConfig.getParamDescriptionConfigs().size());
        for(int i=0;i<caseNum;i++){
            DialogIdStorage.nextTestCaseAssistanceId();
            lowPowerAssistant.chat(DialogIdStorage.getTestCaseAssistanceId(),prompt);
            String result =lowPowerAssistant.chat(DialogIdStorage.getTestCaseAssistanceId(),casePrompt);
            try{
                AssistantFeedBack assistantFeedBack= JSON.parseObject(result, AssistantFeedBack.class);
                TestCase testCase = new TestCase();
                testCase.setAnalyzeMode(assistantFeedBack.getAnalyzeMode());
                List<String> params = assistantFeedBack.getParams();
                List<Object> paramsObject = new ArrayList<>();
                for (int j = 0; j < params.size(); j++) {
                    Class<?> paramType = classList.get(j);
                    paramsObject.add(JSON.parseObject(params.get(j), paramType));
                }
                testCase.setParams(paramsObject);
                if (assistantFeedBack.getResult() != null) {
                    testCase.setResult(JSON.parseObject(assistantFeedBack.getResult(), resultType));
                }
                if (assistantFeedBack.getException() != null) {
                    testCase.setException(JSON.parseObject(assistantFeedBack.getException()));
                }
                testCases.add(testCase);
            }catch (Exception e){
                i--;
            }
        }
    }
}
