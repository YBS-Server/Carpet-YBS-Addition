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

import carpet.api.settings.Rule;

/**
 * 这个类包含的设置独立于carpet.conf管理
 */
public class YBSOwnSettings {
    @Rule(
        categories = {"ybs", "core"}
    )
    public static boolean ybsMasterSwitch = false;
    
    public enum VillagerOptimizationMode {
        /** 关闭村民优化 */
        FALSE,
        /** 仅保留刷铁塔功能(睡觉) */
        ONLY_IRON_FARM,
        /** 村民交易+刷铁塔(睡觉) */
        TRADE_IRON_FARM
    }
    
    @Rule(
        categories = {"villagers", "ybs"}
    )
    public static VillagerOptimizationMode villagerOptimization = VillagerOptimizationMode.FALSE;
    
    @Rule(
        categories = {"mobs", "ybs"}
    )
    public static boolean mobPiglinNeutralizer = false;
    
    @Rule(
        categories = {"debug", "ybs"}
    )
    public static boolean debugMode = false;
}