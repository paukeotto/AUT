package org.tufrusher.aut.processor;

import org.tufrusher.aut.model.bo.TestCase;
import org.tufrusher.aut.singleton.TestingClassStorageSingleton;
import org.tufrusher.aut.singleton.TestingMethodParamStorageSingleton;
import org.tufrusher.aut.storage.TestingClassStorage;
import org.tufrusher.aut.storage.TestingMethodParamStorage;

import java.util.List;

/**
 * 负责断言测试用例
 *
 * @author 璃樘鼎臻
 * @since 2026/1/20 17:26
 **/
public class AutoUnitTestAssertProcessor {
    private final TestingMethodParamStorage testingMethodParamStorage= TestingMethodParamStorageSingleton.getInstance();
    private final TestingClassStorage testingClassStorage= TestingClassStorageSingleton.getInstance();
    public void assertTestCaseList(List<TestCase> testCaseList){

    }
}
