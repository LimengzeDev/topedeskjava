package io.netty.buffer;

final class HeapByteBufUtil {
   private HeapByteBufUtil() {
   }

   static byte getByte(byte[] var0, int var1) {
      return var0[var1];
   }

   static int getInt(byte[] var0, int var1) {
      byte var4 = var0[var1];
      byte var2 = var0[var1 + 1];
      byte var3 = var0[var1 + 2];
      return var0[var1 + 3] & 255 | (var4 & 255) << 24 | (var2 & 255) << 16 | (var3 & 255) << 8;
   }

   static int getIntLE(byte[] var0, int var1) {
      byte var2 = var0[var1];
      byte var3 = var0[var1 + 1];
      byte var4 = var0[var1 + 2];
      return (var0[var1 + 3] & 255) << 24 | var2 & 255 | (var3 & 255) << 8 | (var4 & 255) << 16;
   }

   static long getLong(byte[] var0, int var1) {
      long var14 = (long)var0[var1];
      long var2 = (long)var0[var1 + 1];
      long var10 = (long)var0[var1 + 2];
      long var8 = (long)var0[var1 + 3];
      long var4 = (long)var0[var1 + 4];
      long var6 = (long)var0[var1 + 5];
      long var12 = (long)var0[var1 + 6];
      return (long)var0[var1 + 7] & 255L | (var14 & 255L) << 56 | (var2 & 255L) << 48 | (var10 & 255L) << 40 | (var8 & 255L) << 32 | (var4 & 255L) << 24 | (var6 & 255L) << 16 | (var12 & 255L) << 8;
   }

   static long getLongLE(byte[] var0, int var1) {
      long var2 = (long)var0[var1];
      long var8 = (long)var0[var1 + 1];
      long var12 = (long)var0[var1 + 2];
      long var10 = (long)var0[var1 + 3];
      long var4 = (long)var0[var1 + 4];
      long var6 = (long)var0[var1 + 5];
      long var14 = (long)var0[var1 + 6];
      return ((long)var0[var1 + 7] & 255L) << 56 | var2 & 255L | (var8 & 255L) << 8 | (var12 & 255L) << 16 | (var10 & 255L) << 24 | (var4 & 255L) << 32 | (var6 & 255L) << 40 | (var14 & 255L) << 48;
   }

   static short getShort(byte[] var0, int var1) {
      byte var2 = var0[var1];
      return (short)(var0[var1 + 1] & 255 | var2 << 8);
   }

   static short getShortLE(byte[] var0, int var1) {
      byte var2 = var0[var1];
      return (short)(var0[var1 + 1] << 8 | var2 & 255);
   }

   static int getUnsignedMedium(byte[] var0, int var1) {
      byte var3 = var0[var1];
      byte var2 = var0[var1 + 1];
      return var0[var1 + 2] & 255 | (var3 & 255) << 16 | (var2 & 255) << 8;
   }

   static int getUnsignedMediumLE(byte[] var0, int var1) {
      byte var3 = var0[var1];
      byte var2 = var0[var1 + 1];
      return (var0[var1 + 2] & 255) << 16 | var3 & 255 | (var2 & 255) << 8;
   }

   static void setByte(byte[] var0, int var1, int var2) {
      var0[var1] = (byte)var2;
   }

   static void setInt(byte[] var0, int var1, int var2) {
      var0[var1] = (byte)(var2 >>> 24);
      var0[var1 + 1] = (byte)(var2 >>> 16);
      var0[var1 + 2] = (byte)(var2 >>> 8);
      var0[var1 + 3] = (byte)var2;
   }

   static void setIntLE(byte[] var0, int var1, int var2) {
      var0[var1] = (byte)var2;
      var0[var1 + 1] = (byte)(var2 >>> 8);
      var0[var1 + 2] = (byte)(var2 >>> 16);
      var0[var1 + 3] = (byte)(var2 >>> 24);
   }

   static void setLong(byte[] var0, int var1, long var2) {
      var0[var1] = (byte)((int)(var2 >>> 56));
      var0[var1 + 1] = (byte)((int)(var2 >>> 48));
      var0[var1 + 2] = (byte)((int)(var2 >>> 40));
      var0[var1 + 3] = (byte)((int)(var2 >>> 32));
      var0[var1 + 4] = (byte)((int)(var2 >>> 24));
      var0[var1 + 5] = (byte)((int)(var2 >>> 16));
      var0[var1 + 6] = (byte)((int)(var2 >>> 8));
      var0[var1 + 7] = (byte)((int)var2);
   }

   static void setLongLE(byte[] var0, int var1, long var2) {
      var0[var1] = (byte)((int)var2);
      var0[var1 + 1] = (byte)((int)(var2 >>> 8));
      var0[var1 + 2] = (byte)((int)(var2 >>> 16));
      var0[var1 + 3] = (byte)((int)(var2 >>> 24));
      var0[var1 + 4] = (byte)((int)(var2 >>> 32));
      var0[var1 + 5] = (byte)((int)(var2 >>> 40));
      var0[var1 + 6] = (byte)((int)(var2 >>> 48));
      var0[var1 + 7] = (byte)((int)(var2 >>> 56));
   }

   static void setMedium(byte[] var0, int var1, int var2) {
      var0[var1] = (byte)(var2 >>> 16);
      var0[var1 + 1] = (byte)(var2 >>> 8);
      var0[var1 + 2] = (byte)var2;
   }

   static void setMediumLE(byte[] var0, int var1, int var2) {
      var0[var1] = (byte)var2;
      var0[var1 + 1] = (byte)(var2 >>> 8);
      var0[var1 + 2] = (byte)(var2 >>> 16);
   }

   static void setShort(byte[] var0, int var1, int var2) {
      var0[var1] = (byte)(var2 >>> 8);
      var0[var1 + 1] = (byte)var2;
   }

   static void setShortLE(byte[] var0, int var1, int var2) {
      var0[var1] = (byte)var2;
      var0[var1 + 1] = (byte)(var2 >>> 8);
   }
}
