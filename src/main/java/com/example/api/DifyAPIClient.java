package com.example.api;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class DifyAPIClient {
    private static final Logger LOGGER = LoggerFactory.getLogger("modid");

    private final HttpClient httpClient;
    private final String apiKey;
    private final String baseUrl;

    public DifyAPIClient(String apiKey, String baseUrl) {
        this.apiKey = apiKey;
        this.baseUrl = baseUrl;
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(30))
                .build();
    }

    public String askQuestion(String question) {
        if (apiKey == null || apiKey.isEmpty()) {
            return "错误：未配置Dify API密钥。请检查配置文件";
        }

        try {
            // 严格按照Dify官方curl格式
            JsonObject requestBody = new JsonObject();
            requestBody.add("inputs", new JsonObject());  // 空对象，除非有自定义变量
            requestBody.addProperty("query", question);    // 主要问题字段
            requestBody.addProperty("response_mode", "blocking"); // 使用blocking模式
            requestBody.addProperty("user", "minecraft_player");
            //requestBody.add("files", new JsonArray());     // 空数组，没有文件

            // 如果有对话历史，可以设置conversation_id，这里留空
            // requestBody.addProperty("conversation_id", "");

            LOGGER.info("Dify API请求体: {}", requestBody.toString());

            // 创建HTTP请求 - 完全按照curl格式
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(baseUrl + "/chat-messages"))
                    .header("Content-Type", "application/json")
                    .header("Authorization", "Bearer " + apiKey)
                    .POST(HttpRequest.BodyPublishers.ofString(requestBody.toString()))
                    .timeout(Duration.ofSeconds(60))
                    .build();

            LOGGER.info("调用Dify API，问题: {}", question);

            // 发送请求
            HttpResponse<String> response = httpClient.send(
                    request, HttpResponse.BodyHandlers.ofString());

            LOGGER.info("API响应状态码: {}", response.statusCode());
            LOGGER.info("API响应内容: {}", response.body());

            if (response.statusCode() == 200) {
                // 解析响应
                String responseBody = response.body();
                JsonObject jsonResponse = JsonParser.parseString(responseBody).getAsJsonObject();

                // 根据Dify文档，响应中直接包含answer字段
                if (jsonResponse.has("answer")) {
                    String answer = jsonResponse.get("answer").getAsString();
                    answer = answer.replace("\\n", "\n");
                    LOGGER.info("API调用成功，获取答案长度: {}", answer.length());
                    return answer;
                } else {
                    // 如果answer字段不存在，返回整个响应用于调试
                    return "解析响应失败，响应格式: " + jsonResponse.toString();
                }
            } else {
                LOGGER.error("API调用失败，状态码: {}, 响应: {}", response.statusCode(), response.body());
                return "API调用失败，状态码: " + response.statusCode() + "，响应: " + response.body();
            }

        } catch (Exception e) {
            LOGGER.error("调用Dify API时发生错误: {}", e.getMessage());
            return "调用API时发生错误: " + e.getMessage();
        }
    }
}