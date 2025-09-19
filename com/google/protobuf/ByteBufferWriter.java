package com.google.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.lang.ref.SoftReference;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

final class ByteBufferWriter {
   private static final ThreadLocal<SoftReference<byte[]>> BUFFER = new ThreadLocal();
   private static final float BUFFER_REALLOCATION_THRESHOLD = 0.5F;
   private static final long CHANNEL_FIELD_OFFSET;
   private static final Class<?> FILE_OUTPUT_STREAM_CLASS;
   private static final int MAX_CACHED_BUFFER_SIZE = 16384;
   private static final int MIN_CACHED_BUFFER_SIZE = 1024;

   static {
      Class var0 = safeGetClass("java.io.FileOutputStream");
      FILE_OUTPUT_STREAM_CLASS = var0;
      CHANNEL_FIELD_OFFSET = getChannelFieldOffset(var0);
   }

   private ByteBufferWriter() {
   }

   static void clearCachedBuffer() {
      BUFFER.set((Object)null);
   }

   private static byte[] getBuffer() {
      SoftReference var0 = (SoftReference)BUFFER.get();
      byte[] var1;
      if (var0 == null) {
         var1 = null;
      } else {
         var1 = (byte[])var0.get();
      }

      return var1;
   }

   private static long getChannelFieldOffset(Class<?> var0) {
      if (var0 != null) {
         try {
            if (UnsafeUtil.hasUnsafeArrayOperations()) {
               long var1 = UnsafeUtil.objectFieldOffset(var0.getDeclaredField("channel"));
               return var1;
            }
         } finally {
            return -1L;
         }
      }

      return -1L;
   }

   private static byte[] getOrCreateBuffer(int var0) {
      var0 = Math.max(var0, 1024);
      byte[] var2 = getBuffer();
      byte[] var1;
      if (var2 != null) {
         var1 = var2;
         if (!needToReallocate(var0, var2.length)) {
            return var1;
         }
      }

      var2 = new byte[var0];
      var1 = var2;
      if (var0 <= 16384) {
         setBuffer(var2);
         var1 = var2;
      }

      return var1;
   }

   private static boolean needToReallocate(int var0, int var1) {
      boolean var2;
      if (var1 < var0 && (float)var1 < (float)var0 * 0.5F) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private static Class<?> safeGetClass(String var0) {
      try {
         Class var2 = Class.forName(var0);
         return var2;
      } catch (ClassNotFoundException var1) {
         return null;
      }
   }

   private static void setBuffer(byte[] var0) {
      BUFFER.set(new SoftReference(var0));
   }

   static void write(ByteBuffer var0, OutputStream var1) throws IOException {
      int var3 = var0.position();

      label157: {
         Throwable var10000;
         label161: {
            boolean var10001;
            try {
               if (var0.hasArray()) {
                  var1.write(var0.array(), var0.arrayOffset() + var0.position(), var0.remaining());
                  break label157;
               }
            } catch (Throwable var16) {
               var10000 = var16;
               var10001 = false;
               break label161;
            }

            byte[] var4;
            try {
               if (writeToChannel(var0, var1)) {
                  break label157;
               }

               var4 = getOrCreateBuffer(var0.remaining());
            } catch (Throwable var15) {
               var10000 = var15;
               var10001 = false;
               break label161;
            }

            while(true) {
               try {
                  if (!var0.hasRemaining()) {
                     break label157;
                  }

                  int var2 = Math.min(var0.remaining(), var4.length);
                  var0.get(var4, 0, var2);
                  var1.write(var4, 0, var2);
               } catch (Throwable var14) {
                  var10000 = var14;
                  var10001 = false;
                  break;
               }
            }
         }

         Throwable var17 = var10000;
         var0.position(var3);
         throw var17;
      }

      var0.position(var3);
   }

   private static boolean writeToChannel(ByteBuffer var0, OutputStream var1) throws IOException {
      long var2 = CHANNEL_FIELD_OFFSET;
      if (var2 >= 0L && FILE_OUTPUT_STREAM_CLASS.isInstance(var1)) {
         Object var4 = null;

         WritableByteChannel var6;
         try {
            var6 = (WritableByteChannel)UnsafeUtil.getObject((Object)var1, var2);
         } catch (ClassCastException var5) {
            var6 = (WritableByteChannel)var4;
         }

         if (var6 != null) {
            var6.write(var0);
            return true;
         }
      }

      return false;
   }
}
