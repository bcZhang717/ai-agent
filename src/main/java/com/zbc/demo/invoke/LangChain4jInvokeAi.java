package com.zbc.demo.invoke;

import com.zbc.constants.TestApiKey;
import dev.langchain4j.community.model.dashscope.QwenChatModel;

/**
 * LangChain4j 调用 LLM(大语言模型) 示例
 */
public class LangChain4jInvokeAi {
    public static void main(String[] args) {
        QwenChatModel qwenChatModel = QwenChatModel.builder()
                .apiKey(TestApiKey.API_KEY)
                .modelName("qwen-plus")
                .build();
        String prompt = qwenChatModel.chat("你好，你是谁？");
        System.out.println(prompt);
    }
}
