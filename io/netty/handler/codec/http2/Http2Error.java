package io.netty.handler.codec.http2;

public enum Http2Error {
   private static final Http2Error[] $VALUES;
   CANCEL,
   COMPRESSION_ERROR,
   CONNECT_ERROR,
   ENHANCE_YOUR_CALM,
   FLOW_CONTROL_ERROR,
   FRAME_SIZE_ERROR,
   HTTP_1_1_REQUIRED,
   INADEQUATE_SECURITY,
   INTERNAL_ERROR;

   private static final Http2Error[] INT_TO_ENUM_MAP;
   NO_ERROR,
   PROTOCOL_ERROR,
   REFUSED_STREAM,
   SETTINGS_TIMEOUT,
   STREAM_CLOSED;

   private final long code;

   static {
      int var0 = 0;
      Http2Error var10 = new Http2Error("NO_ERROR", 0, 0L);
      NO_ERROR = var10;
      Http2Error var4 = new Http2Error("PROTOCOL_ERROR", 1, 1L);
      PROTOCOL_ERROR = var4;
      Http2Error var6 = new Http2Error("INTERNAL_ERROR", 2, 2L);
      INTERNAL_ERROR = var6;
      Http2Error var8 = new Http2Error("FLOW_CONTROL_ERROR", 3, 3L);
      FLOW_CONTROL_ERROR = var8;
      Http2Error var7 = new Http2Error("SETTINGS_TIMEOUT", 4, 4L);
      SETTINGS_TIMEOUT = var7;
      Http2Error var14 = new Http2Error("STREAM_CLOSED", 5, 5L);
      STREAM_CLOSED = var14;
      Http2Error var3 = new Http2Error("FRAME_SIZE_ERROR", 6, 6L);
      FRAME_SIZE_ERROR = var3;
      Http2Error var15 = new Http2Error("REFUSED_STREAM", 7, 7L);
      REFUSED_STREAM = var15;
      Http2Error var5 = new Http2Error("CANCEL", 8, 8L);
      CANCEL = var5;
      Http2Error var2 = new Http2Error("COMPRESSION_ERROR", 9, 9L);
      COMPRESSION_ERROR = var2;
      Http2Error var9 = new Http2Error("CONNECT_ERROR", 10, 10L);
      CONNECT_ERROR = var9;
      Http2Error var12 = new Http2Error("ENHANCE_YOUR_CALM", 11, 11L);
      ENHANCE_YOUR_CALM = var12;
      Http2Error var11 = new Http2Error("INADEQUATE_SECURITY", 12, 12L);
      INADEQUATE_SECURITY = var11;
      Http2Error var13 = new Http2Error("HTTP_1_1_REQUIRED", 13, 13L);
      HTTP_1_1_REQUIRED = var13;
      $VALUES = new Http2Error[]{var10, var4, var6, var8, var7, var14, var3, var15, var5, var2, var9, var12, var11, var13};
      Http2Error[] var17 = values();
      Http2Error[] var16 = new Http2Error[var17.length];

      for(int var1 = var17.length; var0 < var1; ++var0) {
         var3 = var17[var0];
         var16[(int)var3.code()] = var3;
      }

      INT_TO_ENUM_MAP = var16;
   }

   private Http2Error(long var3) {
      this.code = var3;
   }

   public static Http2Error valueOf(long var0) {
      Http2Error[] var2 = INT_TO_ENUM_MAP;
      Http2Error var3;
      if (var0 < (long)var2.length && var0 >= 0L) {
         var3 = var2[(int)var0];
      } else {
         var3 = null;
      }

      return var3;
   }

   public long code() {
      return this.code;
   }
}
