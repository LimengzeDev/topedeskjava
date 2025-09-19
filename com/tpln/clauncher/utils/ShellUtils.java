package com.tpln.clauncher.utils;

import java.util.List;

public final class ShellUtils {
   private static final String LINE_SEP = System.getProperty("line.separator");

   private ShellUtils() {
      throw new UnsupportedOperationException("u can't instantiate me...");
   }

   public static CommandResult execCmd(String var0, boolean var1) {
      return execCmd(new String[]{var0}, var1, true);
   }

   public static CommandResult execCmd(String var0, boolean var1, boolean var2) {
      return execCmd(new String[]{var0}, var1, var2);
   }

   public static CommandResult execCmd(List<String> var0, boolean var1) {
      String[] var2;
      if (var0 == null) {
         var2 = null;
      } else {
         var2 = (String[])var0.toArray(new String[0]);
      }

      return execCmd(var2, var1, true);
   }

   public static CommandResult execCmd(List<String> var0, boolean var1, boolean var2) {
      String[] var3;
      if (var0 == null) {
         var3 = null;
      } else {
         var3 = (String[])var0.toArray(new String[0]);
      }

      return execCmd(var3, var1, var2);
   }

   public static CommandResult execCmd(String[] var0, boolean var1) {
      return execCmd(var0, var1, true);
   }

   public static CommandResult execCmd(String[] param0, boolean param1, boolean param2) {
      // $FF: Couldn't be decompiled
   }

   public static class CommandResult {
      public String errorMsg;
      public int result;
      public String successMsg;

      public CommandResult(int var1, String var2, String var3) {
         this.result = var1;
         this.successMsg = var2;
         this.errorMsg = var3;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("result: ");
         var1.append(this.result);
         var1.append("\nsuccessMsg: ");
         var1.append(this.successMsg);
         var1.append("\nerrorMsg: ");
         var1.append(this.errorMsg);
         return var1.toString();
      }
   }
}
