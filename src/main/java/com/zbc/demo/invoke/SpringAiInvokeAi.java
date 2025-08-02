package com.zbc.demo.invoke;

import jakarta.annotation.Resource;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.boot.CommandLineRunner;

/**
 * SpringAI 调用 LLM(大语言模型) 示例
 */
//@Component
public class SpringAiInvokeAi implements CommandLineRunner {

    @Resource
    private ChatModel dashscopeChatModel;

    /**
     * 项目启动时执行
     */
    @Override
    public void run(String... args) throws Exception {
        String output = dashscopeChatModel.call(new Prompt("你好，你是谁？"))
                .getResult()
                .getOutput()
                .getText();
        System.out.println(output);

    }
}
