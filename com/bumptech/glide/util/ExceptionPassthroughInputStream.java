package com.bumptech.glide.util;

import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

public final class ExceptionPassthroughInputStream extends InputStream {
   private static final Queue<ExceptionPassthroughInputStream> POOL = Util.createQueue(0);
   private IOException exception;
   private InputStream wrapped;

   ExceptionPassthroughInputStream() {
   }

   static void clearQueue() {
      Queue var0 = POOL;
      synchronized(var0){}

      while(true) {
         Throwable var10000;
         boolean var10001;
         label136: {
            try {
               Queue var1 = POOL;
               if (!var1.isEmpty()) {
                  var1.remove();
                  continue;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label136;
            }

            label129:
            try {
               return;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               break label129;
            }
         }

         while(true) {
            Throwable var14 = var10000;

            try {
               throw var14;
            } catch (Throwable var11) {
               var10000 = var11;
               var10001 = false;
               continue;
            }
         }
      }
   }

   public static ExceptionPassthroughInputStream obtain(InputStream param0) {
      // $FF: Couldn't be decompiled
   }

   public int available() throws IOException {
      return this.wrapped.available();
   }

   public void close() throws IOException {
      this.wrapped.close();
   }

   public IOException getException() {
      return this.exception;
   }

   public void mark(int var1) {
      this.wrapped.mark(var1);
   }

   public boolean markSupported() {
      return this.wrapped.markSupported();
   }

   public int read() throws IOException {
      try {
         int var1 = this.wrapped.read();
         return var1;
      } catch (IOException var3) {
         this.exception = var3;
         throw var3;
      }
   }

   public int read(byte[] var1) throws IOException {
      try {
         int var2 = this.wrapped.read(var1);
         return var2;
      } catch (IOException var3) {
         this.exception = var3;
         throw var3;
      }
   }

   public int read(byte[] var1, int var2, int var3) throws IOException {
      try {
         var2 = this.wrapped.read(var1, var2, var3);
         return var2;
      } catch (IOException var4) {
         this.exception = var4;
         throw var4;
      }
   }

   public void release() {
      // $FF: Couldn't be decompiled
   }

   public void reset() throws IOException {
      synchronized(this){}

      try {
         this.wrapped.reset();
      } finally {
         ;
      }

   }

   void setInputStream(InputStream var1) {
      this.wrapped = var1;
   }

   public long skip(long var1) throws IOException {
      try {
         var1 = this.wrapped.skip(var1);
         return var1;
      } catch (IOException var4) {
         this.exception = var4;
         throw var4;
      }
   }
}
