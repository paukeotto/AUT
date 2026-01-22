package org.tufrusher.aut.singleton;

import org.tufrusher.aut.processor.AutoUnitTestAssertProcessor;

/**
 * @author 璃樘鼎臻
 * @since 2026/1/20 18:59
 **/
public class AutoUnitTestAssertProcessorSingleton {
    private final static AutoUnitTestAssertProcessor INSTANCE = new AutoUnitTestAssertProcessor();
    private AutoUnitTestAssertProcessorSingleton() {
    }
    public static AutoUnitTestAssertProcessor getInstance(){
        return INSTANCE;
    }

}
