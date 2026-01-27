package org.tufrusher.aut.singleton;

import org.tufrusher.aut.processor.AssistantInitProcessor;

/**
 * @author 璃樘鼎臻
 * @since 2026/1/27 19:55
 **/
public class AssistantInitProcessorSingleton {
    private final static AssistantInitProcessor INSTANCE = new AssistantInitProcessor();
    private AssistantInitProcessorSingleton(){
    }
    public static AssistantInitProcessor getInstance() {
        return INSTANCE;
    }
}
