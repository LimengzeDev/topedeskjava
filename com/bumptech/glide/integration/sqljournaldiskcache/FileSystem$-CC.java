package com.bumptech.glide.integration.sqljournaldiskcache;

import java.io.File;
import java.io.IOException;

// $FF: synthetic class
public final class FileSystem$-CC {
   public static boolean $default$createNewFile(FileSystem var0, File var1) throws IOException {
      return var1.createNewFile();
   }

   public static boolean $default$delete(FileSystem var0, File var1) {
      return var1.delete();
   }

   public static boolean $default$deleteAll(FileSystem var0, File var1) {
      boolean var5;
      if (var1.isDirectory()) {
         File[] var6 = var1.listFiles();
         int var3 = var6.length;
         int var2 = 0;
         boolean var4 = true;

         while(true) {
            var5 = var4;
            if (var2 >= var3) {
               break;
            }

            if (var0.deleteAll(var6[var2]) && var4) {
               var4 = true;
            } else {
               var4 = false;
            }

            ++var2;
         }
      } else {
         var5 = var1.delete();
      }

      return var5;
   }

   public static boolean $default$exists(FileSystem var0, File var1) {
      return var1.exists();
   }

   public static long $default$getDirectorySize(FileSystem var0, File var1) {
      long var6;
      if (var1.isDirectory()) {
         File[] var8 = var1.listFiles();
         int var3 = var8.length;
         int var2 = 0;
         long var4 = 0L;

         while(true) {
            var6 = var4;
            if (var2 >= var3) {
               break;
            }

            var4 += var0.getDirectorySize(var8[var2]);
            ++var2;
         }
      } else {
         var6 = var1.length();
      }

      return var6;
   }

   public static long $default$length(FileSystem var0, File var1) {
      return var1.length();
   }

   public static boolean $default$rename(FileSystem var0, File var1, File var2) {
      return var1.renameTo(var2);
   }

   public static boolean $default$setLastModified(FileSystem var0, File var1, long var2) {
      return var1.setLastModified(var2);
   }
}
