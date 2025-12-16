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

import net.minecraft.server.level.ServerPlayer;
//#if MC <= 12111
//$$ import net.minecraft.world.entity.npc.Villager;
//#else
import net.minecraft.world.entity.npc.villager.Villager;
//#endif

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * 管理村民和床的绑定功能
 * 用于跟踪玩家的绑定状态，实现强制绑定村民到指定床
 */
public class VillagerBedBinder {
    // 存储玩家的当前绑定目标村民
    private static final Map<UUID, UUID> PLAYER_TARGET_VILLAGER = new HashMap<>();
    
    /**
     * 设置玩家的当前绑定目标村民
     * @param player 执行绑定操作的玩家
     * @param villager 目标村民
     */
    public static void setPlayerTargetVillager(ServerPlayer player, Villager villager) {
        if (player != null && villager != null) {
            PLAYER_TARGET_VILLAGER.put(player.getUUID(), villager.getUUID());
        }
    }
    
    /**
     * 获取玩家的当前绑定目标村民
     * @param player 执行绑定操作的玩家
     * @return 目标村民的UUID，如果没有则返回null
     */
    public static UUID getPlayerTargetVillager(ServerPlayer player) {
        if (player != null) {
            return PLAYER_TARGET_VILLAGER.get(player.getUUID());
        }
        return null;
    }
    
    /**
     * 清除玩家的绑定目标村民
     * @param player 执行绑定操作的玩家
     */
    public static void clearPlayerTargetVillager(ServerPlayer player) {
        if (player != null) {
            PLAYER_TARGET_VILLAGER.remove(player.getUUID());
        }
    }
    
    /**
     * 检查是否有活跃的绑定任务
     * @param player 执行绑定操作的玩家
     * @return 如果有活跃的绑定任务则返回true
     */
    public static boolean hasActiveBindingTask(ServerPlayer player) {
        return getPlayerTargetVillager(player) != null;
    }
}