package org.tufrusher.aut.singleton;

import org.tufrusher.aut.processor.AutoUnitTestClassConfigProcessor;

/**
 * @author 璃樘鼎臻
 * @since 2026/1/17 02:53
 **/
public class AutoUnitTestClassConfigProcessorSingleton {
    private static final AutoUnitTestClassConfigProcessor INSTANCE = new AutoUnitTestClassConfigProcessor();
    private AutoUnitTestClassConfigProcessorSingleton() {
    }
    public static AutoUnitTestClassConfigProcessor getInstance(){
        return INSTANCE;
    }
}
