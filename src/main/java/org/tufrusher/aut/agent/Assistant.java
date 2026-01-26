package org.tufrusher.aut.agent;


/**
 * 大模型助手接口
 *
 * @author 璃樘鼎臻
 * @since 2026/1/26 20:43
 **/
public interface Assistant {
    /**
     * 一个助手必须可以区分不同id的对话，发送用户信息获得llm的返回
     * @param id 对话id
     * @param userMessage 用户信息
     * @return 返回信息
     */
    String chat(Integer id , String userMessage);
}
