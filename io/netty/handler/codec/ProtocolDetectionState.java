package io.netty.handler.codec;

public enum ProtocolDetectionState {
   private static final ProtocolDetectionState[] $VALUES;
   DETECTED,
   INVALID,
   NEEDS_MORE_DATA;

   static {
      ProtocolDetectionState var0 = new ProtocolDetectionState("NEEDS_MORE_DATA", 0);
      NEEDS_MORE_DATA = var0;
      ProtocolDetectionState var2 = new ProtocolDetectionState("INVALID", 1);
      INVALID = var2;
      ProtocolDetectionState var1 = new ProtocolDetectionState("DETECTED", 2);
      DETECTED = var1;
      $VALUES = new ProtocolDetectionState[]{var0, var2, var1};
   }
}
