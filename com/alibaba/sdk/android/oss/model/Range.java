package com.alibaba.sdk.android.oss.model;

public class Range {
   public static final long INFINITE = -1L;
   private long begin;
   private long end;

   public Range(long var1, long var3) {
      this.setBegin(var1);
      this.setEnd(var3);
   }

   public boolean checkIsValid() {
      long var3 = this.begin;
      if (var3 >= -1L) {
         long var1 = this.end;
         if (var1 >= -1L) {
            if (var3 >= 0L && var1 >= 0L && var3 > var1) {
               return false;
            }

            return true;
         }
      }

      return false;
   }

   public long getBegin() {
      return this.begin;
   }

   public long getEnd() {
      return this.end;
   }

   public void setBegin(long var1) {
      this.begin = var1;
   }

   public void setEnd(long var1) {
      this.end = var1;
   }

   public String toString() {
      StringBuilder var5 = new StringBuilder();
      var5.append("bytes=");
      long var1 = this.begin;
      String var4 = "";
      String var3;
      if (var1 == -1L) {
         var3 = "";
      } else {
         var3 = String.valueOf(var1);
      }

      var5.append(var3);
      var5.append("-");
      var1 = this.end;
      if (var1 == -1L) {
         var3 = var4;
      } else {
         var3 = String.valueOf(var1);
      }

      var5.append(var3);
      return var5.toString();
   }
}
