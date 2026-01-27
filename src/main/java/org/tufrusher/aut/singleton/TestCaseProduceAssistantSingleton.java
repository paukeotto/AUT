package org.tufrusher.aut.singleton;

import org.tufrusher.aut.agent.TestCaseProduceAssistant;

/**
 * @author 璃樘鼎臻
 * @since 2026/1/27 19:50
 **/
public class TestCaseProduceAssistantSingleton {
    private static final TestCaseProduceAssistant INSTANCE=new TestCaseProduceAssistant();
    private TestCaseProduceAssistantSingleton(){
    }
    public static TestCaseProduceAssistant getInstance(){
        return INSTANCE;
    }
}
