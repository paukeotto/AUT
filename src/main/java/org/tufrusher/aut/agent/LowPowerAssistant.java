package org.tufrusher.aut.agent;

import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import lombok.extern.slf4j.Slf4j;
import org.tufrusher.aut.model.config.base.LargeLanguageModelConfig;
import org.tufrusher.aut.singleton.AutoUnitTestStorageSingleton;
import org.tufrusher.aut.storage.AutoUnitTestStorage;

import java.time.Duration;

/**
 * 使用低参数llm
 *
 * @author 璃樘鼎臻
 * @since 2026/2/11 03:39
 **/
@Slf4j
public class LowPowerAssistant extends AbstractOpenAiAssistant{
    private final AutoUnitTestStorage autoUnitTestStorage= AutoUnitTestStorageSingleton.getInstance();
    private DialogAssistant dialogAssistant;
    interface DialogAssistant {
        /**
         * 和大模型对话获取字符串结果
         * @param id 对话id
         * @param userMessage 用户信息
         * @return 字符串结果
         */
        @SystemMessage("""
            当你思考结束后，你的回答要么是一个对象{...}要么是一个数组[...]。
            禁止括号外的前缀和后缀字符和其它任何提示类文本。
            """)
        String chat(@MemoryId Integer id , @UserMessage String userMessage);
    }

    @Override
    public void init() {
        LargeLanguageModelConfig largeLanguageModelConfig=autoUnitTestStorage.getBaseConfig().getLlm();
        ChatLanguageModel model = OpenAiChatModel.builder()
                .baseUrl(largeLanguageModelConfig.getBaseUrl())
                .apiKey(largeLanguageModelConfig.getApiKey())
                .modelName(largeLanguageModelConfig.getModelName())
                .temperature(largeLanguageModelConfig.getTemperature())
                .maxTokens(largeLanguageModelConfig.getMaxTokens())
                .timeout(Duration.ofSeconds(largeLanguageModelConfig.getTimeOut()))
                .build();
        dialogAssistant= AiServices.builder(DialogAssistant.class)
                .chatLanguageModel(model)
                .chatMemoryProvider(memoryId -> MessageWindowChatMemory.withMaxMessages(largeLanguageModelConfig.getMaxMessages()))
                .build();
    }

    private static String proceed(String input){
        int b=input.indexOf("</think>");
        String result=b==-1?input:input.substring(b+8);
        int l=0,r=result.length()-1;
        //noinspection AlibabaUndefineMagicConstant
        while (result.charAt(l)!='['&&result.charAt(l)!='{'){
            l++;
        }
        while (result.charAt(r)!=']'&&result.charAt(r)!='}'){
            r--;
        }
        return result.substring(l,r+1);
    }

    @Override
    public String chat(Integer id, String userMessage) {
        log.info(userMessage);
        String result=dialogAssistant.chat(id, userMessage);
        log.info(result);
        return proceed(result);
    }
}
