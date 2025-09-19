package com.googlecode.mp4parser.util;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.UUID;

public class UUIDConverter {
   public static UUID convert(byte[] var0) {
      ByteBuffer var1 = ByteBuffer.wrap(var0);
      var1.order(ByteOrder.BIG_ENDIAN);
      return new UUID(var1.getLong(), var1.getLong());
   }

   public static byte[] convert(UUID var0) {
      long var2 = var0.getMostSignificantBits();
      long var4 = var0.getLeastSignificantBits();
      byte[] var6 = new byte[16];

      int var1;
      for(var1 = 0; var1 < 8; ++var1) {
         var6[var1] = (byte)((int)(var2 >>> (7 - var1) * 8));
      }

      for(var1 = 8; var1 < 16; ++var1) {
         var6[var1] = (byte)((int)(var4 >>> (7 - var1) * 8));
      }

      return var6;
   }
}
