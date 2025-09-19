package net.bytebuddy.utility;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class StreamDrainer {
   public static final StreamDrainer DEFAULT = new StreamDrainer();
   public static final int DEFAULT_BUFFER_SIZE = 1024;
   private static final int END_OF_STREAM = -1;
   private static final int FROM_BEGINNING = 0;
   private final int bufferSize;

   public StreamDrainer() {
      this(1024);
   }

   public StreamDrainer(int var1) {
      this.bufferSize = var1;
   }

   public byte[] drain(InputStream var1) throws IOException {
      ArrayList var7 = new ArrayList();
      byte[] var6 = new byte[this.bufferSize];
      int var3 = 0;

      int var2;
      int var4;
      byte[] var5;
      do {
         var4 = var1.read(var6, var3, this.bufferSize - var3);
         var3 += Math.max(var4, 0);
         var5 = var6;
         var2 = var3;
         if (var3 == this.bufferSize) {
            var7.add(var6);
            var5 = new byte[this.bufferSize];
            var2 = 0;
         }

         var6 = var5;
         var3 = var2;
      } while(var4 != -1);

      byte[] var8 = new byte[var7.size() * this.bufferSize + var2];
      Iterator var9 = var7.iterator();

      for(var3 = 0; var9.hasNext(); ++var3) {
         byte[] var10 = (byte[])var9.next();
         var4 = this.bufferSize;
         System.arraycopy(var10, 0, var8, var3 * var4, var4);
      }

      System.arraycopy(var5, 0, var8, var3 * this.bufferSize, var2);
      return var8;
   }

   public boolean equals(@MaybeNull Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (this.getClass() != var1.getClass()) {
         return false;
      } else {
         return this.bufferSize == ((StreamDrainer)var1).bufferSize;
      }
   }

   public int hashCode() {
      return this.getClass().hashCode() * 31 + this.bufferSize;
   }
}
