package org.tufrusher.aut.processor;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.serializer.SerializerFeature;
import org.tufrusher.aut.exception.AutException;
import org.tufrusher.aut.model.bo.TestCase;
import org.tufrusher.aut.model.bo.TestLog;
import org.tufrusher.aut.singleton.TestingClassStorageSingleton;
import org.tufrusher.aut.storage.TestingClassStorage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;

/**
 * 断言无效等价域
 *
 * @author 璃樘鼎臻
 * @since 2026/2/3 17:20
 **/
public class InvalidDomainAssertExceptionProcessor implements MethodInspectAssertProcessor{
    private final TestingClassStorage testingClassStorage= TestingClassStorageSingleton.getInstance();
    @Override
    public void process(Method method, List<TestCase> testCases, List<TestLog> successTestLogs, List<TestLog> failTestLogs) {
        for (TestCase testCase : testCases) {
            TestLog testLog=new TestLog();
            testLog.setClassName(testingClassStorage.getObject().getClass().getName());
            testLog.setMethodName(method.getName());
            testLog.setJsonParams(JSON.toJSONString(testCase.getParams(), SerializerFeature.WriteClassName).replace('\n','\t'));
            testLog.setJsonAccurateResult(JSON.toJSONString(testCase.getException(), SerializerFeature.WriteClassName).replace('\n','\t'));
            testLog.setHasInvalidValue(true);
            testLog.setHasFeedbackValue(false);
            testLog.setAnalyzeMode(testCase.getAnalyzeMode());
            try {
                Object result=method.invoke(testingClassStorage.getObject(),testCase.getParams().toArray());
                testLog.setJsonResult(JSON.toJSONString(result,SerializerFeature.WriteClassName).replace('\n','\t'));
                testLog.setAssertResult("false");
                failTestLogs.add(testLog);
            }catch (IllegalAccessException e) {
                throw new AutException("无法访问方法:"+method.getName());
            }catch (InvocationTargetException e){
                Throwable throwable=e.getCause();
                testLog.setJsonResult(JSON.toJSONString(throwable,SerializerFeature.WriteClassName).replace('\n','\t'));
                if(throwable instanceof RuntimeException){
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
