package com.googlecode.mp4parser.util;

import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;

public class ChannelHelper {
   private static ByteBuffer empty = ByteBuffer.allocate(0).asReadOnlyBuffer();

   public static int readFully(ReadableByteChannel var0, ByteBuffer var1, int var2) throws IOException {
      int var3 = 0;

      int var5;
      while(true) {
         var5 = var0.read(var1);
         if (-1 == var5) {
            break;
         }

         int var4 = var3 + var5;
         var3 = var4;
         if (var4 == var2) {
            var3 = var4;
            break;
         }
      }

      if (var5 != -1) {
         return var3;
      } else {
         throw new EOFException("End of file. No more boxes.");
      }
   }

   public static void readFully(ReadableByteChannel var0, ByteBuffer var1) throws IOException {
      readFully(var0, var1, var1.remaining());
   }
}
