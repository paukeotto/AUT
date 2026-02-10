package org.tufrusher.aut.processor;

import org.tufrusher.aut.model.bo.TestCase;
import org.tufrusher.aut.model.bo.TestLog;
import org.tufrusher.aut.model.config.clazz.ParamDescriptionConfig;
import org.tufrusher.aut.singleton.*;
import org.tufrusher.aut.storage.*;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/**
 * 检验当前方法是否正确
 *
 * @author 璃樘鼎臻
 * @since 2026/1/24 00:40
 **/
public class AutoUnitTestMethodInspectProcessor {
    private final List<TestCaseProduceProcessor> testCaseProduceProcessors=new ArrayList<>();
    private final List<MethodInspectAssertProcessor> methodInspectAssertProcessors=new ArrayList<>();
    private final List<TestCase> testCases=new ArrayList<>();
    private final List<TestLog> successTestLogs=new ArrayList<>();
    private final List<TestLog> failTestLogs=new ArrayList<>();
    private final AutoUnitTestStorage autoUnitTestStorage= AutoUnitTestStorageSingleton.getInstance();
    private final TestingClassStorage testingClassStorage= TestingClassStorageSingleton.getInstance();
    private final TestingMethodParamStorage  testingMethodParamStorage= TestingMethodParamStorageSingleton.getInstance();
    private final TestLogStorage testLogStorage= TestLogStorageSingleton.getInstance();
    /**
     * 一串01码，0 代表生产测试用例.1 代表断言测试用例
     */
    private String code;

    /**
     * 根据全局配置决定执行顺序和处理器
     */
    public void init(){
        Boolean feedback=autoUnitTestStorage.getBaseConfig().getTest().getEnableFailFeedback();
        Boolean invalidDomain=autoUnitTestStorage.getBaseConfig().getTest().getEnableInvalidDomain();
        Boolean invalidException=autoUnitTestStorage.getBaseConfig().getTest().getEnableInvalidException();
        Boolean lowPower=autoUnitTestStorage.getBaseConfig().getTest().getLowPower();
        if(lowPower){
            testCaseProduceProcessors.add(new LowPowerTestCaseProduceProcessor());
            methodInspectAssertProcessors.add(new ValidDomainAssertProcessor());
            code="01";
            return;
        }
        testCaseProduceProcessors.add(new ValidTestCaseProduceProcessor());
        methodInspectAssertProcessors.add(new ValidDomainAssertProcessor());
        code="01";
        if(invalidDomain){
            if(invalidException){
                testCaseProduceProcessors.add(new InvalidTestCaseProduceExceptionProcessor());
                methodInspectAssertProcessors.add(new InvalidDomainAssertExceptionProcessor());
            }else{
                testCaseProduceProcessors.add(new InvalidTestCaseProduceNullProcessor());
                methodInspectAssertProcessors.add(new InvalidDomainAssertNullProcessor());
            }
            code+="01";
        }
        if(feedback){
            testCaseProduceProcessors.add(new FeedBackTestLogProcessor());
            code+="0";
        }
    }

    /**
     * 执行方法自动测试
     */
    public void process() throws ClassNotFoundException, NoSuchMethodException {
        int iterator0=0;
        int iterator1=0;
        String methodName=testingMethodParamStorage.getMethodConfig().getMethodName();
        List<String>classTypeNameList=testingMethodParamStorage
                .getMethodConfig()
                .getParamDescriptionConfigs()
                .stream()
                .map(ParamDescriptionConfig::getType)
                .toList();
        List<Class<?>>classList=new ArrayList<>();
        for(String classTypeName:classTypeNameList){
            switch (classTypeName){
                case "int"->classList.add(int.class);
                case "long"->classList.add(long.class);
                case "short"->classList.add(short.class);
                case "byte"->classList.add(byte.class);
                case "boolean"->classList.add(boolean.class);
                case "char"->classList.add(char.class);
                case "float"->classList.add(float.class);
                case "double"->classList.add(double.class);
                default -> classList.add(Class.forName(classTypeName));
            }
        }
        Method method = testingClassStorage.getObject().getClass().getDeclaredMethod(methodName, classList.toArray(new Class[0]));
        method.setAccessible(true);
        Class<?>resultType=method.getReturnType();
        for(int i=0;i<code.length();i++){
            switch (code.charAt(i)) {
                case '0'->{
                    testCaseProduceProcessors.get(iterator0).process(classList,resultType,testCases, successTestLogs, failTestLogs);
                    iterator0++;
                }
                case '1'->{
                    methodInspectAssertProcessors.get(iterator1).process(method, testCases, successTestLogs, failTestLogs);
                    iterator1++;
                }
                default -> throw new RuntimeException("method inspect code error");
            }
        }
    }

    /**
     * 将测试日志存储至全局
     */
    public void flush(){
        testCases.clear();
        testLogStorage.getTestLogs().addAll(successTestLogs);
        successTestLogs.clear();
        testLogStorage.getTestLogs().addAll(failTestLogs);
        failTestLogs.clear();
    }

}
