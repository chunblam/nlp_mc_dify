package com.example.command;

import com.example.api.DifyAPIClient;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.network.chat.Component;

import static net.minecraft.commands.Commands.literal;
import static net.minecraft.commands.Commands.argument;

public class TestCommand {

    private static DifyAPIClient apiClient;

    public static void setApiClient(DifyAPIClient client) {
        apiClient = client;
    }

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher,
                                CommandBuildContext context) {
        dispatcher.register(literal("ask")
                .then(argument("question", StringArgumentType.greedyString())
                        .executes(TestCommand::executeAsk)
                )
        );
    }

    private static int executeAsk(CommandContext<CommandSourceStack> context) {
        String question = StringArgumentType.getString(context, "question");
        CommandSourceStack source = context.getSource();

        // 发送开始查询消息
        source.sendSystemMessage(Component.literal("§6[AI助手] §f正在查询: " + question));

        // 在后台线程执行API调用
        Thread apiThread = new Thread(() -> {
            try {
                String answer = apiClient.askQuestion(question);

                // 回到主线程显示结果
                source.getServer().execute(() -> {
                    source.sendSystemMessage(Component.literal("§a[AI回答] §f" + answer));
                });

            } catch (Exception e) {
                // 错误处理
                source.getServer().execute(() -> {
                    source.sendSystemMessage(Component.literal("§c[错误] §f" + e.getMessage()));
                });
            }
        });

        apiThread.start();
        return 1;
    }
}