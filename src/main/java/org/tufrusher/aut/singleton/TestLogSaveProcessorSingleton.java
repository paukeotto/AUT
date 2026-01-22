package org.tufrusher.aut.singleton;

import org.tufrusher.aut.processor.TestLogSaveProcessor;

/**
 * @author 璃樘鼎臻
 * @since 2026/1/22 15:47
 **/
public class TestLogSaveProcessorSingleton {
    private final static TestLogSaveProcessor INSTANCE = new TestLogSaveProcessor();
    private TestLogSaveProcessorSingleton(){
    }
    public static TestLogSaveProcessor getInstance(){
        return INSTANCE;
    }
}
