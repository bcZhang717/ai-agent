package com.zbc.demo.invoke;

import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.json.JSONUtil;
import com.zbc.constants.TestApiKey;

import java.util.HashMap;
import java.util.Map;

/**
 * HTTP 调用 LLM(大语言模型) 示例
 */
public class HttpInvokeAi {

    private static final String API_URL = "https://dashscope.aliyuncs.com/api/v1/services/aigc/text-generation/generation";

    public static void main(String[] args) {
        // 检查 API Key 是否已设置
        if (StrUtil.isBlank(TestApiKey.API_KEY)) {
            System.err.println("错误：API_KEY 未设置。请设置环境变量 API_KEY 或在代码中填入您的 API Key。");
            return;
        }

        // 构建请求的 JSON 数据
        Map<String, Object> requestBody = new HashMap<>();

        // 设置 model
        requestBody.put("model", "qwen-plus");

        // 构建 input -> messages
        Map<String, Object> input = new HashMap<>();
        Map<String, Object>[] messages = new Map[2];

        // system 消息
        Map<String, Object> systemMsg = new HashMap<>();
        systemMsg.put("role", "system");
        systemMsg.put("content", "You are a helpful assistant.");
        messages[0] = systemMsg;

        // user 消息
        Map<String, Object> userMsg = new HashMap<>();
        userMsg.put("role", "user");
        userMsg.put("content", "你是谁？");
        messages[1] = userMsg;

        input.put("messages", messages);
        requestBody.put("input", input);

        // 构建 parameters
        Map<String, Object> parameters = new HashMap<>();
        parameters.put("result_format", "message");
        requestBody.put("parameters", parameters);

        // 使用 Hutool 发送 POST 请求
        try (HttpResponse response = HttpRequest.post(API_URL)
                .header("Authorization", "Bearer " + TestApiKey.API_KEY)
                .header("Content-Type", "application/json")
                .body(JSONUtil.toJsonStr(requestBody)) // 将 Map 转换为 JSON 字符串
                .timeout(30000) // 设置超时时间，例如 30 秒
                .execute()) {

            // 检查响应状态码
            if (response.isOk()) {
                String responseBody = response.body();
                System.out.println("请求成功！响应内容：");
                System.out.println(responseBody);
            } else {
                System.err.println("请求失败！HTTP 状态码: " + response.getStatus());
                System.err.println("响应内容: " + response.body());
            }
        } catch (Exception e) {
            System.err.println("发送请求时发生异常: " + e.getMessage());
            e.printStackTrace();
        }
    }
}