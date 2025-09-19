package com.googlecode.mp4parser.h264;

public class CharCache {
   private char[] cache;
   private int pos;

   public CharCache(int var1) {
      this.cache = new char[var1];
   }

   public void append(char var1) {
      int var2 = this.pos;
      char[] var3 = this.cache;
      if (var2 < var3.length - 1) {
         var3[var2] = var1;
         this.pos = var2 + 1;
      }

   }

   public void append(String var1) {
      char[] var5 = var1.toCharArray();
      char[] var6 = this.cache;
      int var2 = var6.length;
      int var4 = this.pos;
      int var3 = var2 - var4;
      var2 = var3;
      if (var5.length < var3) {
         var2 = var5.length;
      }

      System.arraycopy(var5, 0, var6, var4, var2);
      this.pos += var2;
   }

   public void clear() {
      this.pos = 0;
   }

   public int length() {
      return this.pos;
   }

   public String toString() {
      return new String(this.cache, 0, this.pos);
   }
}
