package io.netty.handler.codec.http.websocketx;

public enum WebSocketVersion {
   private static final WebSocketVersion[] $VALUES;
   UNKNOWN,
   V00,
   V07,
   V08,
   V13;

   static {
      WebSocketVersion var3 = new WebSocketVersion("UNKNOWN", 0);
      UNKNOWN = var3;
      WebSocketVersion var1 = new WebSocketVersion("V00", 1);
      V00 = var1;
      WebSocketVersion var4 = new WebSocketVersion("V07", 2);
      V07 = var4;
      WebSocketVersion var2 = new WebSocketVersion("V08", 3);
      V08 = var2;
      WebSocketVersion var0 = new WebSocketVersion("V13", 4);
      V13 = var0;
      $VALUES = new WebSocketVersion[]{var3, var1, var4, var2, var0};
   }

   public String toHttpHeaderValue() {
      if (this == V00) {
         return "0";
      } else if (this == V07) {
         return "7";
      } else if (this == V08) {
         return "8";
      } else if (this == V13) {
         return "13";
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("Unknown web socket version: ");
         var1.append(this);
         throw new IllegalStateException(var1.toString());
      }
   }
}
