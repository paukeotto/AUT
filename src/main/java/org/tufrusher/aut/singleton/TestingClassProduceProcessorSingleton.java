package org.tufrusher.aut.singleton;

import org.tufrusher.aut.processor.TestingClassProduceProcessor;

/**
 * @author 璃樘鼎臻
 * @since 2026/1/20 02:47
 **/
public class TestingClassProduceProcessorSingleton {
    private static final TestingClassProduceProcessor INSTANCE = new TestingClassProduceProcessor();
    private TestingClassProduceProcessorSingleton(){
    }
    public static TestingClassProduceProcessor getInstance(){
        return INSTANCE;
    }
}
