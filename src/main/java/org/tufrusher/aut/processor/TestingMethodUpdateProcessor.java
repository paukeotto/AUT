package org.tufrusher.aut.processor;

import org.tufrusher.aut.model.config.clazz.MethodConfig;
import org.tufrusher.aut.singleton.TestingMethodParamStorageSingleton;
import org.tufrusher.aut.singleton.XmlClassStorageSingleton;
import org.tufrusher.aut.storage.TestingMethodParamStorage;

import java.util.List;

/**
 * 更新现在被测的方法
 *
 * @author 璃樘鼎臻
 * @since 2026/1/20 18:05
 **/
public class TestingMethodUpdateProcessor {
    private List<MethodConfig> methodConfigs;
    private int iterator=0;
    private final TestingMethodParamStorage testingMethodParamStorage = TestingMethodParamStorageSingleton.getInstance();

    /**
     * 进入新类配置应该初始化
     */
    public void init(){
        methodConfigs=XmlClassStorageSingleton.getInstance().getXmlClassConfig().getMethodConfigs();
        iterator=0;
    }

    /**
     * 更新为下一个待测方法的配置
     * @return 如果全部测试完成返回false，否则返回true
     */
    public boolean nextMethod(){
        if(iterator==methodConfigs.size()){
            return false;
        }
        testingMethodParamStorage.setMethodConfig(methodConfigs.get(iterator));
        iterator++;
        return true;
    }

}
