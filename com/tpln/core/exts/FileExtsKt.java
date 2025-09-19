package com.tpln.core.exts;

import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0012\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005\u001a\u0010\u0010\u0006\u001a\u00020\u00012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u001a\u0012\u0010\b\u001a\u0004\u0018\u00010\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u001a\u0012\u0010\n\u001a\u0004\u0018\u00010\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u001a\u0010\u0010\f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\r\u001a\u00020\u000e¨\u0006\u000f"},
   d2 = {"deleteFile", "", "path", "", "rootFile", "Ljava/io/File;", "deleteFiles", "root", "exChange", "str", "fileGetMD5", "file", "getHexString", "bytes", "", "core_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class FileExtsKt {
   public static final void deleteFile(String var0, File var1) {
      Intrinsics.checkNotNullParameter(var0, "path");
      Intrinsics.checkNotNullParameter(var1, "rootFile");
      File var2 = new File(var0);
      var1.renameTo(var2);
      var2.delete();
   }

   public static final void deleteFiles(String var0) {
      if (var0 != null) {
         File var6 = new File(var0);
         if (!var6.exists()) {
            return;
         }

         String var5 = var6.getParent();
         if (var5 != null) {
            Intrinsics.checkNotNullExpressionValue(var5, "parent");
            StringBuilder var4 = new StringBuilder();
            var4.append(var5);
            var4.append('/');
            var4.append(System.currentTimeMillis());
            String var8 = var4.toString();
            if (var6.isFile()) {
               deleteFile(var8, var6);
            } else if (var6.isDirectory()) {
               File[] var9 = var6.listFiles();
               if (var9 != null) {
                  int var1 = var9.length;
                  byte var2 = 0;
                  boolean var7;
                  if (var1 == 0) {
                     var7 = true;
                  } else {
                     var7 = false;
                  }

                  if (!var7) {
                     int var3 = var9.length;

                     for(var1 = var2; var1 < var3; ++var1) {
                        deleteFiles(var9[var1].getPath());
                     }

                     deleteFile(var8, var6);
                     return;
                  }
               }

               deleteFile(var8, var6);
            }
         }
      }

   }

   public static final String exChange(String var0) {
      StringBuffer var3 = new StringBuffer();
      if (var0 != null) {
         for(int var2 = 0; var2 < var0.length(); ++var2) {
            char var1 = var0.charAt(var2);
            if (Character.isUpperCase(var1)) {
               var3.append(Character.toLowerCase(var1));
            } else if (Character.isLowerCase(var1)) {
               var3.append(Character.toUpperCase(var1));
            } else {
               var3.append(var1);
            }
         }
      }

      return var3.toString();
   }

   public static final String fileGetMD5(File param0) {
      // $FF: Couldn't be decompiled
   }

   public static final String getHexString(byte[] var0) {
      Intrinsics.checkNotNullParameter(var0, "bytes");
      int var2 = var0.length;
      String var3 = "";

      for(int var1 = 0; var1 < var2; ++var1) {
         StringBuilder var5 = new StringBuilder();
         var5.append(var3);
         String var4 = Integer.toHexString(var0[var1] & 255);
         var3 = var4;
         if (var4.length() < 2) {
            StringBuilder var6 = new StringBuilder();
            var6.append('0');
            var6.append(var4);
            var3 = var6.toString();
         }

         var5.append(var3);
         var3 = var5.toString();
      }

      return var3;
   }
}
