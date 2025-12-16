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

import carpet.utils.Messenger;
import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandSourceStack;

import static net.minecraft.commands.Commands.literal;

public class YBSAdditionCommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(literal("ybs").
                then(literal("settings").
                        executes( (c)-> listSettings(c.getSource()))));
    }

    private static int listSettings(CommandSourceStack source) {
        Messenger.m(source, "w YBS Addition 设置:");
        Messenger.m(source, "r 总控开关: " + YBSOwnSettings.ybsMasterSwitch + " (关闭状态下所有子功能均无效)");
        Messenger.m(source, "w 通过/carpet命令管理的设置:");
        Messenger.m(source, "w  - 村民识别床距离: " + YBSSimpleSettings.villagerBedSearchDistance);
        Messenger.m(source, "w  - 优化铁傀儡生成: " + YBSSimpleSettings.optimizedIronGolemSpawning);
        Messenger.m(source, "w 独立管理的设置:");
        Messenger.m(source, "w  - 村民AI优化模式: " + YBSOwnSettings.villagerOptimization);
        Messenger.m(source, "w  - 猪灵(piglin)及僵尸猪灵(zombified_piglin)特性阉割: " + YBSOwnSettings.mobPiglinNeutralizer);
        Messenger.m(source, "w  - 调试模式: " + YBSOwnSettings.debugMode);
        
        // 添加中文提示和注意事项
        Messenger.m(source, "g 当前村民AI优化模式: " + YBSOwnSettings.villagerOptimization);
        switch (YBSOwnSettings.villagerOptimization) {
            case TRADE_IRON_FARM:
                Messenger.m(source, "g 已修改的特性：村民交易+刷铁塔(睡觉)");
                Messenger.m(source, "g 仅保留：村民交易补货、夜晚睡觉(保证刷铁塔运行)");
                break;
            case ONLY_IRON_FARM:
                Messenger.m(source, "g 已修改的特性：仅刷铁塔(睡觉)");
                Messenger.m(source, "g 仅保留：夜晚睡觉(保证刷铁塔运行)");
                break;
            case FALSE:
            default:
                Messenger.m(source, "g 当前特性：村民保持原版行为");
                break;
        }
        
        // 猪灵(piglin)及僵尸猪灵(zombified_piglin)特性阉割模式提示
        if (YBSOwnSettings.mobPiglinNeutralizer) {
            Messenger.m(source, "g 猪灵及僵尸猪灵特性已阉割");
            Messenger.m(source, "g 已修改的特性：移除对玩家的敌意、禁用攻击行为、移除愤怒机制、禁用交易行为");
            Messenger.m(source, "g 仅保留：猪灵对海龟蛋(turtle_egg)的寻路功能");
        } else {
            Messenger.m(source, "g 猪灵及僵尸猪灵保持原版行为");
        };
        return 1;
    }
}