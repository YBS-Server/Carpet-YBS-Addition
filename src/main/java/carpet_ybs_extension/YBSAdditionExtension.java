/*
 * This file is part of the Carpet YBS Extension project, licensed under the
 * GNU Lesser General Public License v3.0
 *
 * Copyright (C) 2025  Fallen_Breath and contributors
 *
 * Carpet YBS Extension is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * Carpet YBS Extension is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with Carpet YBS Extension.  If not, see <https://www.gnu.org/licenses/>.
 */

package carpet_ybs_extension;

import carpet.CarpetExtension;
import carpet.CarpetServer;
import carpet.api.settings.SettingsManager;
import carpet.utils.Translations;
import com.mojang.brigadier.CommandDispatcher;
import net.fabricmc.api.ModInitializer;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import java.util.HashMap;
import java.util.Map;

public class YBSAdditionExtension implements CarpetExtension, ModInitializer {
    public static void noop() { }
    private static SettingsManager mySettingManager;
    
    static {
        // 使用正确的标识符"ybs"，确保语言键被正确构建
        mySettingManager = new SettingsManager("1.0.0", "ybs", "Carpet YBS Addition");
    }
    
    @Override
    public void onInitialize() {
        // 初始化模组时注册扩展
        CarpetServer.manageExtension(this);
    }

    @Override
    public void onGameStarted() {
        // 只使用我们自己的设置管理器来解析所有设置类，绕过Carpet的语言键检查
        mySettingManager.parseSettingsClass(YBSSimpleSettings.class);
        mySettingManager.parseSettingsClass(YBSOwnSettings.class);
    }

    @Override
    public void onServerLoaded(MinecraftServer server) {
        // /carpet设置的重载由carpet处理
        // 自己的设置的重载作为扩展处理
    }

    @Override
    public void onTick(MinecraftServer server) {
        // 不需要添加这个
    }

    @Override
    public void registerCommands(CommandDispatcher<CommandSourceStack> dispatcher, final CommandBuildContext commandBuildContext) {
        YBSAdditionCommand.register(dispatcher);
    }

    @Override
    public SettingsManager extensionSettingsManager() {
        // 这将确保我们的设置在世界加载时正确加载
        return mySettingManager;
    }

    @Override
    public void onPlayerLoggedIn(ServerPlayer player) {
        // 可以在这里添加玩家登录逻辑
    }

    @Override
    public void onPlayerLoggedOut(ServerPlayer player) {
        // 可以在这里添加玩家登出逻辑
    }

    @Override
    public Map<String, String> canHasTranslations(String lang) {
        Map<String, String> translations = new HashMap<>();
        
        // 尝试加载指定语言的翻译文件，如果不存在则使用英语作为后备
        translations.putAll(loadTranslationFile("assets/carpet-ybs-extension/lang/" + lang + ".json"));
        translations.putAll(loadTranslationFile("assets/ybs/lang/" + lang + ".json"));
        
        // 如果没有找到指定语言的翻译，加载英语作为后备
        if (translations.isEmpty() || !lang.equals("en_us")) {
            translations.putAll(loadTranslationFile("assets/carpet-ybs-extension/lang/en_us.json"));
            translations.putAll(loadTranslationFile("assets/ybs/lang/en_us.json"));
        }
        
        return translations;
    }
    
    /**
     * 从指定路径加载翻译文件
     */
    private Map<String, String> loadTranslationFile(String path) {
        try {
            return Translations.getTranslationFromResourcePath(path);
        } catch (Exception e) {
            // 如果加载失败，返回空映射
            return new HashMap<>();
        }
    }
}