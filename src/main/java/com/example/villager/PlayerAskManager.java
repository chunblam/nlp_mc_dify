package com.example.villager;

import com.example.ExampleMod;
import com.example.api.DifyAPIClient;

import net.fabricmc.fabric.api.message.v1.ServerMessageEvents;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

import java.util.HashSet;
import java.util.Set;

public class PlayerAskManager {

    private static final Set<String> waitingPlayers = new HashSet<>();

    public static void register() {

        ServerMessageEvents.CHAT_MESSAGE.register((message, sender, parameters) -> {

            ServerPlayer player = sender;

            // 如果玩家不在提问模式，则忽略
            if (!waitingPlayers.contains(player.getStringUUID())) {
                return;
            }

            // 获取玩家输入的文本（1.21+）
            String question = message.signedContent();

            // 移除问答状态
            waitingPlayers.remove(player.getStringUUID());

            DifyAPIClient api = ExampleMod.apiClient;

            // 异步调用大模型
            new Thread(() -> {
                try {

                    String answer = api.askQuestion(question);

                    // 回到主线程
                    player.level().getServer().execute(() -> {
                        player.sendSystemMessage(
                                Component.literal("§a[村民回答] §f" + answer)
                        );
                    });

                } catch (Exception e) {

                    player.level().getServer().execute(() -> {
                        player.sendSystemMessage(
                                Component.literal("§c[村民错误] §f调用大模型失败: " + e.getMessage())
                        );
                    });

                }
            }).start();
        });
    }

    public static void setPlayerAsking(ServerPlayer player) {
        waitingPlayers.add(player.getStringUUID());
    }
}
