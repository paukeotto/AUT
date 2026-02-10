package org.tufrusher.aut.singleton;

import org.tufrusher.aut.agent.LowPowerAssistant;

/**
 * @author 璃樘鼎臻
 * @since 2026/2/11 03:42
 **/
public class LowPowerAssistantSingleton {
    private static final LowPowerAssistant INSTANCE=new LowPowerAssistant();
    private LowPowerAssistantSingleton(){
    }
    public static LowPowerAssistant getInstance(){
        return INSTANCE;
    }
}
