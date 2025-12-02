package com.example;

import com.example.api.DifyAPIClient;
import com.example.command.TestCommand;
import com.example.config.ModConfig;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ExampleMod implements ModInitializer {
    public static final String MOD_ID = "modid";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    public static DifyAPIClient apiClient;

    @Override
    public void onInitialize() {
        LOGGER.info("=== Dify API测试Mod初始化 ===");

        // 加载配置
        ModConfig.load();

        // 初始化API客户端
        apiClient = new DifyAPIClient(ModConfig.API_KEY, ModConfig.BASE_URL);

        // 设置API客户端到命令类
        TestCommand.setApiClient(apiClient);

        // 注册命令
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            TestCommand.register(dispatcher, (net.minecraft.commands.CommandBuildContext) registryAccess);
        });

        LOGGER.info("=== Dify API测试Mod初始化完成 ===");
        LOGGER.info("使用命令: /ask <你的问题> 来测试API");
    }
}