package com.example.config;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ModConfig {
    private static final Logger LOGGER = LoggerFactory.getLogger("modid");
    private static final String CONFIG_FILE_NAME = "dify-api-config.json";

    public static String API_KEY = "app-Fvcn0rvxZIyD8zG5nswlRfyU";
    public static String BASE_URL = "https://api.dify.ai/v1";

    public static void load() {
        try {
            Path configDir = FabricLoader.getInstance().getConfigDir();
            File configFile = new File(configDir.toFile(), CONFIG_FILE_NAME);
            System.out.println(configFile);
            // 如果配置文件不存在，创建默认配置
            if (!configFile.exists()) {
                createDefaultConfig(configFile);
                LOGGER.warn("请在 config/dify-api-config.json 中配置你的Dify API密钥");
                return;
            }

            //如果文件存在，更新文件的内容
            // TODO

            // 读取并解析配置文件
            String content = Files.readString(configFile.toPath());
            LOGGER.info("配置文件内容: {}", content);

            JsonObject json = JsonParser.parseString(content).getAsJsonObject();

            // 读取API密钥
            if (json.has("api_key")) {
                API_KEY = json.get("api_key").getAsString();
                if (!API_KEY.equals("你的API密钥") && !API_KEY.isEmpty()) {
                    LOGGER.info("从配置文件成功加载Dify API密钥");
                } else {
                    LOGGER.error("请在配置文件中填写真实的Dify API密钥");
                    API_KEY = "";
                }
            } else {
                LOGGER.error("配置文件中缺少 api_key 字段");
            }

            // 读取Base URL（可选）
            if (json.has("base_url")) {
                BASE_URL = json.get("base_url").getAsString();
                LOGGER.info("使用Base URL: {}", BASE_URL);
            }

            LOGGER.info("配置加载完成 - API密钥: {}", API_KEY.isEmpty() ? "未设置" : "已设置");

        } catch (Exception e) {
            LOGGER.error("加载配置失败: {}", e.getMessage());
        }
    }

    private static void createDefaultConfig(File configFile) throws IOException {
        try (FileWriter writer = new FileWriter(configFile)) {
            JsonObject config = new JsonObject();
            config.addProperty("api_key", API_KEY);
            config.addProperty("base_url", "https://api.dify.ai/v1");
            config.addProperty("instruction", "请在此填写你的Dify API密钥");

            writer.write(config.toString());
        }
        LOGGER.info("已创建默认配置文件: {}", configFile.getAbsolutePath());
    }
}