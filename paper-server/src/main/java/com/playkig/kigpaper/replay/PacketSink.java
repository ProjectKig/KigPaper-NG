package com.playkig.kigpaper.replay;

public interface PacketSink {
  /**
   * Called when a packet is received by this sink. Must be thread safe!
   * @param packet the (likely nms) packet received
   */
  void accept(Object packet);
}
