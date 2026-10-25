package com.playkig.kigpaper.replay;

import net.minecraft.server.level.ServerLevel;
import org.bukkit.World;
import org.bukkit.craftbukkit.CraftWorld;
import org.spigotmc.AsyncCatcher;

import java.util.UUID;

public class KigSinkPlayers {
  public static UUID add(World world, PacketSink sink) {
    AsyncCatcher.catchOp("sink player add");
    ServerLevel level = ((CraftWorld) world).getHandle();
    EntitySinkPlayer player = new EntitySinkPlayer(level, sink);
    level.getSinkPlayers().add(player);
    return player.getUUID();
  }

  public static void remove(World world, UUID uuid) {
    AsyncCatcher.catchOp("sink player remove");
    ServerLevel level = ((CraftWorld) world).getHandle();
    level.getSinkPlayers().removeIf(player -> player.getUUID().equals(uuid));
  }
}
