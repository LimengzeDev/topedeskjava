package io.netty.handler.codec.stomp;

public enum StompCommand {
   private static final StompCommand[] $VALUES;
   ACK,
   BEGIN,
   CONNECT,
   CONNECTED,
   DISCONNECT,
   ERROR,
   MESSAGE,
   NACK,
   RECEIPT,
   SEND,
   STOMP,
   SUBSCRIBE,
   UNKNOWN,
   UNSUBSCRIBE;

   static {
      StompCommand var5 = new StompCommand("STOMP", 0);
      STOMP = var5;
      StompCommand var2 = new StompCommand("CONNECT", 1);
      CONNECT = var2;
      StompCommand var0 = new StompCommand("CONNECTED", 2);
      CONNECTED = var0;
      StompCommand var10 = new StompCommand("SEND", 3);
      SEND = var10;
      StompCommand var9 = new StompCommand("SUBSCRIBE", 4);
      SUBSCRIBE = var9;
      StompCommand var3 = new StompCommand("UNSUBSCRIBE", 5);
      UNSUBSCRIBE = var3;
      StompCommand var11 = new StompCommand("ACK", 6);
      ACK = var11;
      StompCommand var13 = new StompCommand("NACK", 7);
      NACK = var13;
      StompCommand var4 = new StompCommand("BEGIN", 8);
      BEGIN = var4;
      StompCommand var7 = new StompCommand("DISCONNECT", 9);
      DISCONNECT = var7;
      StompCommand var8 = new StompCommand("MESSAGE", 10);
      MESSAGE = var8;
      StompCommand var6 = new StompCommand("RECEIPT", 11);
      RECEIPT = var6;
      StompCommand var12 = new StompCommand("ERROR", 12);
      ERROR = var12;
      StompCommand var1 = new StompCommand("UNKNOWN", 13);
      UNKNOWN = var1;
      $VALUES = new StompCommand[]{var5, var2, var0, var10, var9, var3, var11, var13, var4, var7, var8, var6, var12, var1};
   }
}
