package com.example;

import com.example.api.DifyAPIClient;
import com.example.command.TestCommand;
import com.example.config.ModConfig;
import com.example.villager.VillagerInteractHandler;
import com.example.villager.PlayerAskManager;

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

        LOGGER.info("=== MOD [{}] 初始化开始 ===", MOD_ID);

        // 1. 加载配置文件
        ModConfig.load();
        LOGGER.info("[Config] 配置文件加载完成");

        // 2. 初始化 Dify API 客户端
        apiClient = new DifyAPIClient(ModConfig.API_KEY, ModConfig.BASE_URL);
        LOGGER.info("[API] Dify API 客户端已初始化");

        // 3. 将 API 客户端注入到命令类
        TestCommand.setApiClient(apiClient);

        // 4. 注册命令
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            TestCommand.register(dispatcher, (net.minecraft.commands.CommandBuildContext) registryAccess);
        });
        LOGGER.info("[Command] 测试命令注册成功：/ask <问题>");

        // 5. 注册右键村民事件监听
        VillagerInteractHandler.register();
        PlayerAskManager.register();
        LOGGER.info("[Event] VillagerInteractHandler 已注册（右键村民事件生效）");

        LOGGER.info("=== MOD [{}] 初始化完成 ===", MOD_ID);
    }
}
