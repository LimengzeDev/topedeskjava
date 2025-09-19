package io.netty.handler.timeout;

public enum IdleState {
   private static final IdleState[] $VALUES;
   ALL_IDLE,
   READER_IDLE,
   WRITER_IDLE;

   static {
      IdleState var0 = new IdleState("READER_IDLE", 0);
      READER_IDLE = var0;
      IdleState var1 = new IdleState("WRITER_IDLE", 1);
      WRITER_IDLE = var1;
      IdleState var2 = new IdleState("ALL_IDLE", 2);
      ALL_IDLE = var2;
      $VALUES = new IdleState[]{var0, var1, var2};
   }
}
