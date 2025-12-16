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
 * 村民相关的设置类
 * 这些设置将被/carpet命令处理
 */
public class YBSSimpleSettings {

    public static final String MOBS = "mobs";

    public static final String MAIN = "ybs";

    @Rule(
        categories = {MOBS, MAIN}
    )
    public static int villagerBedSearchDistance = 48;
    
    @Rule(
        categories = {MOBS, MAIN}
    )
    public static boolean optimizedIronGolemSpawning = false;
    
    @Rule(
        categories = {MOBS, MAIN}
    )
    public static boolean allowForcedBedBinding = false;
    
    @Rule(
        categories = {MOBS, MAIN}
    )
    public static boolean mobPiglinNeutralizer = false;
}