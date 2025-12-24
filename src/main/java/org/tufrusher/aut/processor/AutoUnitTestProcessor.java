package org.tufrusher.aut.processor;

import com.alibaba.fastjson.JSON;
import lombok.extern.slf4j.Slf4j;
import org.tufrusher.aut.storage.AutoUnitTestStorage;
import org.tufrusher.aut.singleton.AutoUnitTestConfigProcessorSingleton;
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

    private final AutoUnitTestConfigProcessor autoUnitTestConfigProcessor= AutoUnitTestConfigProcessorSingleton.getInstance();

    public void start(String path){
        try {
            autoUnitTestConfigProcessor.importGlobalConfig(path);
            log.info(JSON.toJSONString(autoUnitTestStorage.getBaseConfig()));
        }catch (IOException ioException){
            log.error(ioException.getMessage());
        }
    }

}
