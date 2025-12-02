package com.example.villager;

import net.fabricmc.fabric.api.event.player.UseEntityCallback;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.npc.Villager;

public class VillagerInteractHandler {

    public static void register() {

        UseEntityCallback.EVENT.register((player, world, hand, entity, hitResult) -> {

            if (!(entity instanceof Villager)) {
                return InteractionResult.PASS;
            }

            if (world.isClientSide()) {
                return InteractionResult.SUCCESS;
            }

            if (!(player instanceof ServerPlayer serverPlayer)) {
                return InteractionResult.SUCCESS;
            }

            // 阻止交易界面
            // 并进入提问模式
            serverPlayer.sendSystemMessage(Component.literal(
                    "§6[村民] §f你想问什么？请在聊天框输入你的问题。"
            ));

            // 记录玩家进入提问状态
            PlayerAskManager.setPlayerAsking(serverPlayer);

            return InteractionResult.SUCCESS;
        });
    }
}
