package com.playkig.kigpaper.replay;

import com.mojang.authlib.GameProfile;
import io.papermc.paper.util.KeepAlive;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ClientInformation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.CommonListenerCookie;
import net.minecraft.util.Mth;

import java.util.HashSet;

/**
 * Fake player that acts as a packet sink. Never actually added to the world
 */
public class EntitySinkPlayer extends ServerPlayer {
  public EntitySinkPlayer(ServerLevel level, PacketSink sink) {
    super(
            level.getServer(),
            level,
            new GameProfile(Mth.createInsecureUUID(level.getRandom()), "kig-sink"),
            ClientInformation.createDefault()
    );
    net.minecraft.network.Connection backing = new net.minecraft.network.Connection(PacketFlow.SERVERBOUND);
    CommonListenerCookie cookie = new CommonListenerCookie(gameProfile, 0, clientInformation(),
            false, null, new HashSet<>(), new KeepAlive());
    connection = new SinkPlayerConnection(level.getServer(), backing, this, cookie, sink);
  }
}
