package org.tufrusher.aut.singleton;

import org.tufrusher.aut.processor.AutoUnitTestProcessor;

/**
 * @author 璃樘鼎臻
 * @since 2025/12/23 15:37
 **/

public class AutoUnitTestProcessorSingleton {
    private AutoUnitTestProcessorSingleton(){
    }
    private static final AutoUnitTestProcessor INSTANCE=new AutoUnitTestProcessor();
    public static AutoUnitTestProcessor getInstance(){
        return INSTANCE;
    }
}
