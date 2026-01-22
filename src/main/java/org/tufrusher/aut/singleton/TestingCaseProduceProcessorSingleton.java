package org.tufrusher.aut.singleton;

import org.tufrusher.aut.processor.TestingCaseProduceProcessor;

/**
 * @author 璃樘鼎臻
 * @since 2026/1/20 18:53
 **/
public class TestingCaseProduceProcessorSingleton {
    private final static TestingCaseProduceProcessor INSTANCE = new TestingCaseProduceProcessor();
    private TestingCaseProduceProcessorSingleton() {
    }
    public static TestingCaseProduceProcessor getInstance(){
        return INSTANCE;
    }
}
