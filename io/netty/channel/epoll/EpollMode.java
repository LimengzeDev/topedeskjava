package io.netty.channel.epoll;

public enum EpollMode {
   private static final EpollMode[] $VALUES;
   EDGE_TRIGGERED,
   LEVEL_TRIGGERED;

   static {
      EpollMode var1 = new EpollMode("EDGE_TRIGGERED", 0);
      EDGE_TRIGGERED = var1;
      EpollMode var0 = new EpollMode("LEVEL_TRIGGERED", 1);
      LEVEL_TRIGGERED = var0;
      $VALUES = new EpollMode[]{var1, var0};
   }
}
