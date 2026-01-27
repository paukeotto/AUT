package org.tufrusher.aut.processor;

import org.tufrusher.aut.agent.TestCaseProduceAssistant;
import org.tufrusher.aut.singleton.TestCaseProduceAssistantSingleton;

/**
 * 初始化助理
 *
 * @author 璃樘鼎臻
 * @since 2026/1/27 19:53
 **/
public class AssistantInitProcessor {
    private final TestCaseProduceAssistant testCaseProduceAssistant= TestCaseProduceAssistantSingleton.getInstance();
    public void init(){
        testCaseProduceAssistant.init();
    }
}
