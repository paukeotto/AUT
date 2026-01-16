package org.tufrusher.aut.processor;

import lombok.extern.slf4j.Slf4j;
import org.dom4j.DocumentException;
import org.tufrusher.aut.singleton.AutoUnitTestClassConfigProcessorSingleton;
import org.tufrusher.aut.storage.AutoUnitTestStorage;
import org.tufrusher.aut.singleton.AutoUnitTestGlobalConfigProcessorSingleton;
import org.tufrusher.aut.singleton.AutoUnitTestStorageSingleton;

import java.io.IOException;

/**
 * 处理自动测试全流程
 *
 * @author 璃樘鼎臻
 * @since 2025/12/23 02:27
 **/
@Slf4j
public class AutoUnitTestProcessor {

    private final AutoUnitTestStorage autoUnitTestStorage = AutoUnitTestStorageSingleton.getInstance();
    private final AutoUnitTestClassConfigProcessor autoUnitTestClassConfigProcessor = AutoUnitTestClassConfigProcessorSingleton.getInstance();
    private final AutoUnitTestGlobalConfigProcessor autoUnitTestGlobalConfigProcessor = AutoUnitTestGlobalConfigProcessorSingleton.getInstance();

    public void start(String path){
        try {
            //导入yml全局配置
            autoUnitTestGlobalConfigProcessor.importGlobalConfig(path);
            //初始化类测试配置读取器
            autoUnitTestClassConfigProcessor.init();
            //分别进行各类测试
            while (autoUnitTestClassConfigProcessor.nextClassConfig()){

            }

        }catch (IOException e){
            log.error(e.getMessage());
        } catch (DocumentException e) {
            log.error("Xml文件读写异常");
            log.error(e.getMessage());
        }
    }

}
