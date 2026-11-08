package com.playkig.kigpaper.replay;

import net.minecraft.server.level.ServerPlayer;

public class ReplayPlatformHooks {
  public static boolean isSink(ServerPlayer player) {
    return player instanceof EntitySinkPlayer;
  }
}
