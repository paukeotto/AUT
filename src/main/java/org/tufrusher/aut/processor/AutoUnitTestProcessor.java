package org.tufrusher.aut.processor;

import lombok.extern.slf4j.Slf4j;
import org.dom4j.DocumentException;
import org.tufrusher.aut.exception.AutException;
import org.tufrusher.aut.singleton.*;
import org.tufrusher.aut.storage.SystemStorage;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/**
 * 处理自动测试全流程
 *
 * @author 璃樘鼎臻
 * @since 2025/12/23 02:27
 **/
@Slf4j
public class AutoUnitTestProcessor {

    private final TestingClassProduceProcessor testingClassProduceProcessor= TestingClassProduceProcessorSingleton.getInstance();
    private final AutoUnitTestClassConfigProcessor autoUnitTestClassConfigProcessor = AutoUnitTestClassConfigProcessorSingleton.getInstance();
    private final AutoUnitTestGlobalConfigProcessor autoUnitTestGlobalConfigProcessor = AutoUnitTestGlobalConfigProcessorSingleton.getInstance();
    private final TestingMethodUpdateProcessor testingMethodUpdateProcessor = TestingMethodUpdateProcessorSingleton.getInstance();
    private final AutoUnitTestMethodInspectProcessor autoUnitTestMethodInspectProcessor = AutoUnitTestMethodInspectProcessorSingleton.getInstance();
    private final TestLogSaveProcessor testLogSaveProcessor=TestLogSaveProcessorSingleton.getInstance();
    private final AssistantInitProcessor assistantInitProcessor= AssistantInitProcessorSingleton.getInstance();
    public void start(String path){
        try {
            //导入yml全局配置
            autoUnitTestGlobalConfigProcessor.importGlobalConfig(path);
            //初始化类测试配置读取器
            autoUnitTestClassConfigProcessor.init();
            autoUnitTestMethodInspectProcessor.init();
            //初始化助理
            assistantInitProcessor.init();
            //分别进行各类测试
            while (autoUnitTestClassConfigProcessor.nextClassConfig()){
                //log.info(JSON.toJSONString(xmlClassStorage.getXmlClassConfig()));
                testingClassProduceProcessor.updateTestingClass();
                testingMethodUpdateProcessor.init();
                //分别进行各方法测试
                while (testingMethodUpdateProcessor.nextMethod()){
                    autoUnitTestMethodInspectProcessor.process();
                    autoUnitTestMethodInspectProcessor.flush();
                    SystemStorage.dialogId++;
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
