package io.netty.handler.codec.http.multipart;

import io.netty.buffer.ByteBuf;

final class HttpPostBodyUtil {
   public static final String DEFAULT_BINARY_CONTENT_TYPE = "application/octet-stream";
   public static final String DEFAULT_TEXT_CONTENT_TYPE = "text/plain";
   public static final int chunkSize = 8096;

   private HttpPostBodyUtil() {
   }

   static int findEndOfString(String var0) {
      int var1;
      for(var1 = var0.length(); var1 > 0 && Character.isWhitespace(var0.charAt(var1 - 1)); --var1) {
      }

      return var1;
   }

   static int findNonWhitespace(String var0, int var1) {
      while(var1 < var0.length() && Character.isWhitespace(var0.charAt(var1))) {
         ++var1;
      }

      return var1;
   }

   static class SeekAheadOptimize {
      ByteBuf buffer;
      byte[] bytes;
      int limit;
      int origPos;
      int pos;
      int readerIndex;

      SeekAheadOptimize(ByteBuf var1) {
         if (var1.hasArray()) {
            this.buffer = var1;
            this.bytes = var1.array();
            this.readerIndex = var1.readerIndex();
            int var2 = var1.arrayOffset() + this.readerIndex;
            this.pos = var2;
            this.origPos = var2;
            this.limit = var1.arrayOffset() + var1.writerIndex();
         } else {
            throw new IllegalArgumentException("buffer hasn't backing byte array");
         }
      }

      int getReadPosition(int var1) {
         return var1 - this.origPos + this.readerIndex;
      }

      void setReadPosition(int var1) {
         var1 = this.pos - var1;
         this.pos = var1;
         var1 = this.getReadPosition(var1);
         this.readerIndex = var1;
         this.buffer.readerIndex(var1);
      }
   }

   public static enum TransferEncodingMechanism {
      private static final TransferEncodingMechanism[] $VALUES;
      BINARY,
      BIT7,
      BIT8;

      private final String value;

      static {
         TransferEncodingMechanism var2 = new TransferEncodingMechanism("BIT7", 0, "7bit");
         BIT7 = var2;
         TransferEncodingMechanism var1 = new TransferEncodingMechanism("BIT8", 1, "8bit");
         BIT8 = var1;
         TransferEncodingMechanism var0 = new TransferEncodingMechanism("BINARY", 2, "binary");
         BINARY = var0;
         $VALUES = new TransferEncodingMechanism[]{var2, var1, var0};
      }

      private TransferEncodingMechanism(String var3) {
         this.value = var3;
      }

      public String toString() {
         return this.value;
      }

      public String value() {
         return this.value;
      }
   }
}
