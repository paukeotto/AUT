package org.tufrusher.aut.singleton;

import org.tufrusher.aut.processor.TestingMethodUpdateProcessor;

/**
 * @author 璃樘鼎臻
 * @since 2026/1/20 18:23
 **/
public class TestingMethodUpdateProcessorSingleton {
    private final static TestingMethodUpdateProcessor INSTANCE = new TestingMethodUpdateProcessor();
    private TestingMethodUpdateProcessorSingleton() {
    }
    public static TestingMethodUpdateProcessor getInstance(){
        return INSTANCE;
    }
}
