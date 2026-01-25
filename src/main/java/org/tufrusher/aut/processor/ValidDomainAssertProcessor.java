package org.tufrusher.aut.processor;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.serializer.SerializerFeature;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.tufrusher.aut.exception.AutException;
import org.tufrusher.aut.model.bo.TestCase;
import org.tufrusher.aut.model.bo.TestLog;
import org.tufrusher.aut.singleton.TestingClassStorageSingleton;
import org.tufrusher.aut.storage.TestingClassStorage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;

/**
 * 非反馈断言有效等价域
 *
 * @author 璃樘鼎臻
 * @since 2026/1/25 16:55
 **/
public class ValidDomainAssertProcessor implements MethodInspectAssertProcessor{
    private final TestingClassStorage testingClassStorage= TestingClassStorageSingleton.getInstance();
    @Override
    public void process(Method method, List<TestCase> testCases, List<TestLog> successTestLogs, List<TestLog> failTestLogs) {
        for (TestCase testCase : testCases) {
            Exception exception=testCase.getException();
            TestLog testLog=new TestLog();
            testLog.setClassName(testingClassStorage.getObject().getClass().getName());
            testLog.setMethodName(method.getName());
            testLog.setJsonParams(JSON.toJSONString(testCase.getParams(), SerializerFeature.WriteClassName).replace('\n','\t'));
            testLog.setJsonAccurateResult(JSON.toJSONString(testCase.getResult()==null?testCase.getException():testCase.getResult(), SerializerFeature.WriteClassName).replace('\n','\t'));
            testLog.setHasInvalidValue(false);
            testLog.setHasFeedbackValue(false);
            testLog.setAnalyzeMode(testCase.getAnalyzeMode());
            try {
                Object result=method.invoke(testingClassStorage.getObject(),testCase.getParams().toArray());
                testLog.setJsonResult(JSON.toJSONString(result,SerializerFeature.WriteClassName).replace('\n','\t'));
                if(EqualsBuilder.reflectionEquals(result,testCase.getResult(),true)){
                    testLog.setAssertResult("true");
                    successTestLogs.add(testLog);
                }else{
                    testLog.setAssertResult("false");
                    failTestLogs.add(testLog);
                }
            }catch (IllegalAccessException e) {
                throw new AutException("无法访问方法:"+method.getName());
            }catch (InvocationTargetException e){
                Throwable throwable=e.getCause();
                testLog.setJsonResult(JSON.toJSONString(throwable,SerializerFeature.WriteClassName).replace('\n','\t'));
                if(EqualsBuilder.reflectionEquals(throwable,exception,true)){
                    testLog.setAssertResult("true");
                    successTestLogs.add(testLog);
                }else{
                    testLog.setAssertResult("false");
                    failTestLogs.add(testLog);
                }
            }
        }
        testCases.clear();
    }
}
