package org.tufrusher.aut.agent;

import dev.langchain4j.model.chat.ChatLanguageModel;

/**
 * 使用openai 的标准的大模型的智能体
 *
 * @author 璃樘鼎臻
 * @since 2026/1/27 02:16
 **/
public abstract class AbstractOpenAiAssistant implements Assistant {
    /**
     * 初始化智能体
     */
    public abstract void init();
}
