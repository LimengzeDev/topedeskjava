package com.arthenica.ffmpegkit;

public enum Signal {
   private static final Signal[] $VALUES = $values();
   SIGINT(2),
   SIGPIPE(13),
   SIGQUIT(3),
   SIGTERM(15),
   SIGXCPU(24);

   private final int value;

   // $FF: synthetic method
   private static Signal[] $values() {
      return new Signal[]{SIGINT, SIGQUIT, SIGPIPE, SIGTERM, SIGXCPU};
   }

   private Signal(int var3) {
      this.value = var3;
   }

   public int getValue() {
      return this.value;
   }
}
