package org.tufrusher.aut.singleton;

import org.tufrusher.aut.processor.AutoUnitTestConfigProcessor;

/**
 * @author 璃樘鼎臻
 * @since 2025/12/23 17:15
 **/
public class AutoUnitTestConfigProcessorSingleton {
    private static final AutoUnitTestConfigProcessor INSTANCE = new AutoUnitTestConfigProcessor();
    private AutoUnitTestConfigProcessorSingleton() {
    }
    public static AutoUnitTestConfigProcessor getInstance(){
        return INSTANCE;
    }
}
