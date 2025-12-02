package com.example;

import com.example.villager.VillagerInteractHandler;
import net.fabricmc.api.ModInitializer;

public class NpcMod implements ModInitializer {

    public static final String MOD_ID = "npcmod";

    @Override
    public void onInitialize() {
        // 注册监听事件
        VillagerInteractHandler.register();
        System.out.println("[NPC-MOD] Loaded.");

    }
}
