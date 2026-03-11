package org.tufrusher.aut.agent;

import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.loader.ClassPathDocumentLoader;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.rag.content.retriever.EmbeddingStoreContentRetriever;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.store.embedding.EmbeddingStoreIngestor;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;
import lombok.extern.slf4j.Slf4j;
import org.tufrusher.aut.model.config.base.LargeLanguageModelConfig;
import org.tufrusher.aut.singleton.AutoUnitTestStorageSingleton;
import org.tufrusher.aut.storage.AutoUnitTestStorage;

import java.time.Duration;
import java.util.List;

/**
 * 负责根据准确的需求和要求的分析方法产生字符串测试用例
 *
 * @author 璃樘鼎臻
 * @since 2026/1/27 02:25
 **/
@Slf4j
public class TestCaseProduceAssistant extends AbstractOpenAiAssistant{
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
            你是一个测试工程师。
            你负责进行针对测试需求的黑盒分析，并且产生测试用例，并以我提供的格式返回你的回答。
            黑盒分析包括等价类划分，边界值分析，决策表测试，状态转换测试。
            当你思考结束后，你的回答要么是一个对象{...}要么是一个数组[...]。
            禁止括号外的前缀和后缀字符和其它任何提示类文本。
            """)
        String chat(@MemoryId Integer id , @UserMessage String userMessage);
    }

    @Override
    public void init() {
        List<Document> documents = ClassPathDocumentLoader.loadDocuments("document");
        InMemoryEmbeddingStore<TextSegment> embeddingStore = new InMemoryEmbeddingStore<>();
        EmbeddingStoreIngestor.ingest(documents, embeddingStore);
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
                .contentRetriever(EmbeddingStoreContentRetriever.from(embeddingStore))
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
