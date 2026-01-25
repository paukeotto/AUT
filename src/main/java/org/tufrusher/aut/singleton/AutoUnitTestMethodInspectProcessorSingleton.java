package org.tufrusher.aut.singleton;

import org.tufrusher.aut.processor.AutoUnitTestMethodInspectProcessor;

/**
 * @author 璃樘鼎臻
 * @since 2026/1/24 01:35
 **/
public class AutoUnitTestMethodInspectProcessorSingleton {
    private final static AutoUnitTestMethodInspectProcessor INSTANCE = new AutoUnitTestMethodInspectProcessor();
    private AutoUnitTestMethodInspectProcessorSingleton() {
    }
    public static AutoUnitTestMethodInspectProcessor getInstance(){
        return INSTANCE;
    }
}
