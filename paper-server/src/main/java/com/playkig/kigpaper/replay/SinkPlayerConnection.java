package com.playkig.kigpaper.replay;

import io.netty.channel.ChannelFutureListener;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.Packet;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.CommonListenerCookie;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import org.bukkit.Bukkit;
import org.jspecify.annotations.Nullable;

import java.util.logging.Level;

public class SinkPlayerConnection extends ServerGamePacketListenerImpl {
  private final PacketSink sink;

  SinkPlayerConnection(MinecraftServer server, Connection connection, ServerPlayer player, CommonListenerCookie cookie,
                       PacketSink sink) {
    super(server, connection, player, cookie);
    this.sink = sink;
  }

  @Override
  public void send(Packet<?> packet, @Nullable ChannelFutureListener listener) {
    if (packet == null) {
      return;
    }
    try {
      sink.accept(packet);
    } catch (Exception ex) {
      Bukkit.getServer().getLogger().log(Level.SEVERE, "Sink packet: " + packet, ex);
    }
    // ignore listener for now
  }
}
