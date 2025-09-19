package io.netty.util.internal;

import java.util.Arrays;

public final class AppendableCharSequence implements CharSequence, Appendable {
   private char[] chars;
   private int pos;

   public AppendableCharSequence(int var1) {
      if (var1 >= 1) {
         this.chars = new char[var1];
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("length: ");
         var2.append(var1);
         var2.append(" (length: >= 1)");
         throw new IllegalArgumentException(var2.toString());
      }
   }

   private AppendableCharSequence(char[] var1) {
      if (var1.length >= 1) {
         this.chars = var1;
         this.pos = var1.length;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("length: ");
         var2.append(var1.length);
         var2.append(" (length: >= 1)");
         throw new IllegalArgumentException(var2.toString());
      }
   }

   private static char[] expand(char[] var0, int var1, int var2) {
      int var3 = var0.length;

      int var4;
      do {
         var4 = var3 << 1;
         if (var4 < 0) {
            throw new IllegalStateException();
         }

         var3 = var4;
      } while(var1 > var4);

      char[] var5 = new char[var4];
      System.arraycopy(var0, 0, var5, 0, var2);
      return var5;
   }

   public AppendableCharSequence append(char var1) {
      int var2 = this.pos;
      char[] var3 = this.chars;
      if (var2 == var3.length) {
         char[] var4 = new char[var3.length << 1];
         this.chars = var4;
         System.arraycopy(var3, 0, var4, 0, var3.length);
      }

      var3 = this.chars;
      var2 = this.pos++;
      var3[var2] = var1;
      return this;
   }

   public AppendableCharSequence append(CharSequence var1) {
      return this.append(var1, 0, var1.length());
   }

   public AppendableCharSequence append(CharSequence var1, int var2, int var3) {
      if (var1.length() < var3) {
         throw new IndexOutOfBoundsException();
      } else {
         int var5 = var3 - var2;
         char[] var7 = this.chars;
         int var6 = var7.length;
         int var4 = this.pos;
         if (var5 > var6 - var4) {
            this.chars = expand(var7, var4 + var5, var4);
         }

         var4 = var2;
         if (var1 instanceof AppendableCharSequence) {
            System.arraycopy(((AppendableCharSequence)var1).chars, var2, this.chars, this.pos, var5);
            this.pos += var5;
            return this;
         } else {
            while(var4 < var3) {
               var7 = this.chars;
               var2 = this.pos++;
               var7[var2] = var1.charAt(var4);
               ++var4;
            }

            return this;
         }
      }
   }

   public char charAt(int var1) {
      if (var1 <= this.pos) {
         return this.chars[var1];
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public char charAtUnsafe(int var1) {
      return this.chars[var1];
   }

   public int length() {
      return this.pos;
   }

   public void reset() {
      this.pos = 0;
   }

   public AppendableCharSequence subSequence(int var1, int var2) {
      return new AppendableCharSequence(Arrays.copyOfRange(this.chars, var1, var2));
   }

   public String subStringUnsafe(int var1, int var2) {
      return new String(this.chars, var1, var2 - var1);
   }

   public String substring(int var1, int var2) {
      var2 -= var1;
      int var3 = this.pos;
      if (var1 <= var3 && var2 <= var3) {
         return new String(this.chars, var1, var2);
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public String toString() {
      return new String(this.chars, 0, this.pos);
   }
}
