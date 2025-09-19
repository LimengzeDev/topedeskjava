package org.jsoup.internal;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import org.jsoup.helper.Validate;

public final class ConstrainableInputStream extends BufferedInputStream {
   private static final int DefaultSize = 32768;
   private final boolean capped;
   private boolean interrupted;
   private final int maxSize;
   private int remaining;
   private long startTime;
   private long timeout = 0L;

   private ConstrainableInputStream(InputStream var1, int var2, int var3) {
      super(var1, var2);
      boolean var5 = true;
      boolean var4;
      if (var3 >= 0) {
         var4 = true;
      } else {
         var4 = false;
      }

      Validate.isTrue(var4);
      this.maxSize = var3;
      this.remaining = var3;
      if (var3 != 0) {
         var4 = var5;
      } else {
         var4 = false;
      }

      this.capped = var4;
      this.startTime = System.nanoTime();
   }

   private boolean expired() {
      long var2 = this.timeout;
      boolean var1 = false;
      if (var2 == 0L) {
         return false;
      } else {
         if (System.nanoTime() - this.startTime > this.timeout) {
            var1 = true;
         }

         return var1;
      }
   }

   public static ConstrainableInputStream wrap(InputStream var0, int var1, int var2) {
      ConstrainableInputStream var3;
      if (var0 instanceof ConstrainableInputStream) {
         var3 = (ConstrainableInputStream)var0;
      } else {
         var3 = new ConstrainableInputStream(var0, var1, var2);
      }

      return var3;
   }

   public int read(byte[] var1, int var2, int var3) throws IOException {
      if (this.interrupted || this.capped && this.remaining <= 0) {
         return -1;
      } else if (Thread.interrupted()) {
         this.interrupted = true;
         return -1;
      } else if (!this.expired()) {
         int var4 = var3;
         if (this.capped) {
            int var5 = this.remaining;
            var4 = var3;
            if (var3 > var5) {
               var4 = var5;
            }
         }

         try {
            var2 = super.read(var1, var2, var4);
            this.remaining -= var2;
            return var2;
         } catch (SocketTimeoutException var6) {
            return 0;
         }
      } else {
         throw new SocketTimeoutException("Read timeout");
      }
   }

   public ByteBuffer readToByteBuffer(int var1) throws IOException {
      boolean var2 = true;
      boolean var5;
      if (var1 >= 0) {
         var5 = true;
      } else {
         var5 = false;
      }

      Validate.isTrue(var5, "maxSize must be 0 (unlimited) or larger");
      if (var1 <= 0) {
         var2 = false;
      }

      int var4 = 32768;
      int var3 = var4;
      if (var2) {
         var3 = var4;
         if (var1 < 32768) {
            var3 = var1;
         }
      }

      byte[] var6 = new byte[var3];
      ByteArrayOutputStream var7 = new ByteArrayOutputStream(var3);
      var3 = var1;

      while(true) {
         var4 = this.read(var6);
         if (var4 == -1) {
            break;
         }

         var1 = var3;
         if (var2) {
            if (var4 >= var3) {
               var7.write(var6, 0, var3);
               break;
            }

            var1 = var3 - var4;
         }

         var7.write(var6, 0, var4);
         var3 = var1;
      }

      return ByteBuffer.wrap(var7.toByteArray());
   }

   public void reset() throws IOException {
      super.reset();
      this.remaining = this.maxSize - this.markpos;
   }

   public ConstrainableInputStream timeout(long var1, long var3) {
      this.startTime = var1;
      this.timeout = var3 * 1000000L;
      return this;
   }
}
