package com.googlecode.mp4parser.authoring.tracks;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;

public class CleanInputStream extends FilterInputStream {
   int prev = -1;
   int prevprev = -1;

   public CleanInputStream(InputStream var1) {
      super(var1);
   }

   public boolean markSupported() {
      return false;
   }

   public int read() throws IOException {
      int var2 = super.read();
      int var1 = var2;
      if (var2 == 3) {
         var1 = var2;
         if (this.prevprev == 0) {
            var1 = var2;
            if (this.prev == 0) {
               this.prevprev = -1;
               this.prev = -1;
               var1 = super.read();
            }
         }
      }

      this.prevprev = this.prev;
      this.prev = var1;
      return var1;
   }

   public int read(byte[] var1, int var2, int var3) throws IOException {
      Objects.requireNonNull(var1);
      if (var2 >= 0 && var3 >= 0 && var3 <= var1.length - var2) {
         if (var3 == 0) {
            return 0;
         } else {
            int var4 = this.read();
            if (var4 == -1) {
               return -1;
            } else {
               var1[var2] = (byte)var4;

               for(var4 = 1; var4 < var3; ++var4) {
                  int var5;
                  try {
                     var5 = this.read();
                  } catch (IOException var6) {
                     break;
                  }

                  if (var5 == -1) {
                     break;
                  }

                  var1[var2 + var4] = (byte)var5;
               }

               return var4;
            }
         }
      } else {
         throw new IndexOutOfBoundsException();
      }
   }
}
