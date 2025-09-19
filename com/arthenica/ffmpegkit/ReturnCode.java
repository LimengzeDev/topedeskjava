package com.arthenica.ffmpegkit;

public class ReturnCode {
   public static int CANCEL;
   public static int SUCCESS;
   private final int value;

   public ReturnCode(int var1) {
      this.value = var1;
   }

   public static boolean isCancel(ReturnCode var0) {
      boolean var1;
      if (var0 != null && var0.getValue() == CANCEL) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isSuccess(ReturnCode var0) {
      boolean var1;
      if (var0 != null && var0.getValue() == SUCCESS) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public int getValue() {
      return this.value;
   }

   public boolean isValueCancel() {
      boolean var1;
      if (this.value == CANCEL) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isValueError() {
      int var1 = this.value;
      boolean var2;
      if (var1 != SUCCESS && var1 != CANCEL) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean isValueSuccess() {
      boolean var1;
      if (this.value == SUCCESS) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public String toString() {
      return String.valueOf(this.value);
   }
}
