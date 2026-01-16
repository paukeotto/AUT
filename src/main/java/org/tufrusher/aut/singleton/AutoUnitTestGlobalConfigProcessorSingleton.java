package org.tufrusher.aut.singleton;

import org.tufrusher.aut.processor.AutoUnitTestGlobalConfigProcessor;

/**
 * @author 璃樘鼎臻
 * @since 2025/12/23 17:15
 **/
public class AutoUnitTestGlobalConfigProcessorSingleton {
    private static final AutoUnitTestGlobalConfigProcessor INSTANCE = new AutoUnitTestGlobalConfigProcessor();
    private AutoUnitTestGlobalConfigProcessorSingleton() {
    }
    public static AutoUnitTestGlobalConfigProcessor getInstance(){
        return INSTANCE;
    }
}
