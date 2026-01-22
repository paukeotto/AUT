package org.tufrusher.aut.processor;

import com.alibaba.fastjson.JSON;
import lombok.extern.slf4j.Slf4j;
import org.dom4j.DocumentException;
import org.tufrusher.aut.exception.AutException;
import org.tufrusher.aut.model.bo.TestCase;
import org.tufrusher.aut.model.bo.TestCaseProduceParam;
import org.tufrusher.aut.singleton.*;
import org.tufrusher.aut.storage.AutoUnitTestStorage;
import org.tufrusher.aut.storage.XmlClassStorage;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

/**
 * 处理自动测试全流程
 *
 * @author 璃樘鼎臻
 * @since 2025/12/23 02:27
 **/
@Slf4j
public class AutoUnitTestProcessor {

    private final TestingClassProduceProcessor testingClassProduceProcessor= TestingClassProduceProcessorSingleton.getInstance();
    private final AutoUnitTestStorage autoUnitTestStorage = AutoUnitTestStorageSingleton.getInstance();
    private final XmlClassStorage xmlClassStorage=  XmlClassStorageSingleton.getInstance();
    private final AutoUnitTestClassConfigProcessor autoUnitTestClassConfigProcessor = AutoUnitTestClassConfigProcessorSingleton.getInstance();
    private final AutoUnitTestGlobalConfigProcessor autoUnitTestGlobalConfigProcessor = AutoUnitTestGlobalConfigProcessorSingleton.getInstance();
    private final TestingMethodUpdateProcessor testingMethodUpdateProcessor = TestingMethodUpdateProcessorSingleton.getInstance();
    private final TestingCaseProduceProcessor testingCaseProduceProcessor = TestingCaseProduceProcessorSingleton.getInstance();
    private final AutoUnitTestAssertProcessor autoUnitTestAssertProcessor = AutoUnitTestAssertProcessorSingleton.getInstance();
    private final TestLogSaveProcessor testLogSaveProcessor=TestLogSaveProcessorSingleton.getInstance();
    public void start(String path){
        try {
            //导入yml全局配置
            autoUnitTestGlobalConfigProcessor.importGlobalConfig(path);
            //初始化类测试配置读取器
            autoUnitTestClassConfigProcessor.init();
            //分别进行各类测试
            while (autoUnitTestClassConfigProcessor.nextClassConfig()){
                log.info(JSON.toJSONString(xmlClassStorage.getXmlClassConfig()));
                testingClassProduceProcessor.updateTestingClass();
                testingMethodUpdateProcessor.init();
                //分别进行各方法测试
                while (testingMethodUpdateProcessor.nextMethod()){
                    List<TestCase> testCaseList=testingCaseProduceProcessor.produceTestCase(new TestCaseProduceParam());
                    autoUnitTestAssertProcessor.assertTestCaseList(testCaseList);
                }
                testLogSaveProcessor.saveTestLog();
            }

        }catch (IOException e){
            log.error(e.getMessage());
        }catch (DocumentException e) {
            log.error("Xml文件读写异常:{}", e.getMessage());
        }catch (ClassNotFoundException | NoSuchMethodException | InvocationTargetException |
                InstantiationException | IllegalAccessException | NoSuchFieldException e){
            log.error("产生被测对象时异常:{}",e.getMessage());
        }catch (AutException e){
            log.error("自定义异常:{}",e.getMessage());
        }
    }

}
