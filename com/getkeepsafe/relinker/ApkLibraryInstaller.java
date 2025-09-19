package com.getkeepsafe.relinker;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build.VERSION;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public class ApkLibraryInstaller implements ReLinker.LibraryInstaller {
   private static final int COPY_BUFFER_SIZE = 4096;
   private static final int MAX_TRIES = 5;

   private void closeSilently(Closeable var1) {
      if (var1 != null) {
         try {
            var1.close();
         } catch (IOException var2) {
         }
      }

   }

   private long copy(InputStream var1, OutputStream var2) throws IOException {
      byte[] var6 = new byte[4096];
      long var4 = 0L;

      while(true) {
         int var3 = var1.read(var6);
         if (var3 == -1) {
            var2.flush();
            return var4;
         }

         var2.write(var6, 0, var3);
         var4 += (long)var3;
      }
   }

   private ZipFileInZipEntry findAPKWithLibrary(Context var1, String[] var2, String var3, ReLinkerInstance var4) {
      String[] var11 = this.sourceDirectories(var1);
      int var8 = var11.length;
      int var5 = 0;

      while(true) {
         StringBuilder var10 = null;
         if (var5 >= var8) {
            return null;
         }

         String var12 = var11[var5];
         int var6 = 0;

         ZipFile var16;
         while(true) {
            var16 = var10;
            if (var6 >= 5) {
               break;
            }

            try {
               File var17 = new File(var12);
               var16 = new ZipFile(var17, 1);
               break;
            } catch (IOException var15) {
               ++var6;
            }
         }

         if (var16 != null) {
            var6 = 0;

            while(true) {
               if (var6 >= 5) {
                  try {
                     var16.close();
                  } catch (IOException var14) {
                  }
                  break;
               }

               int var9 = var2.length;

               for(int var7 = 0; var7 < var9; ++var7) {
                  String var13 = var2[var7];
                  var10 = new StringBuilder();
                  var10.append("lib");
                  var10.append(File.separatorChar);
                  var10.append(var13);
                  var10.append(File.separatorChar);
                  var10.append(var3);
                  String var18 = var10.toString();
                  var4.log("Looking for %s in APK %s...", var18, var12);
                  ZipEntry var19 = var16.getEntry(var18);
                  if (var19 != null) {
                     return new ZipFileInZipEntry(var16, var19);
                  }
               }

               ++var6;
            }
         }

         ++var5;
      }
   }

   private String[] getSupportedABIs(Context var1, String var2) {
      StringBuilder var5 = new StringBuilder();
      var5.append("lib");
      var5.append(File.separatorChar);
      var5.append("([^\\");
      var5.append(File.separatorChar);
      var5.append("]*)");
      var5.append(File.separatorChar);
      var5.append(var2);
      Pattern var12 = Pattern.compile(var5.toString());
      HashSet var11 = new HashSet();
      String[] var10 = this.sourceDirectories(var1);
      int var4 = var10.length;

      for(int var3 = 0; var3 < var4; ++var3) {
         String var7 = var10[var3];

         ZipFile var6;
         try {
            File var8 = new File(var7);
            var6 = new ZipFile(var8, 1);
         } catch (IOException var9) {
            continue;
         }

         Enumeration var13 = var6.entries();

         while(var13.hasMoreElements()) {
            Matcher var14 = var12.matcher(((ZipEntry)var13.nextElement()).getName());
            if (var14.matches()) {
               var11.add(var14.group(1));
            }
         }
      }

      return (String[])var11.toArray(new String[var11.size()]);
   }

   private String[] sourceDirectories(Context var1) {
      ApplicationInfo var2 = var1.getApplicationInfo();
      if (VERSION.SDK_INT >= 21 && var2.splitSourceDirs != null && var2.splitSourceDirs.length != 0) {
         String[] var3 = new String[var2.splitSourceDirs.length + 1];
         var3[0] = var2.sourceDir;
         System.arraycopy(var2.splitSourceDirs, 0, var3, 1, var2.splitSourceDirs.length);
         return var3;
      } else {
         return new String[]{var2.sourceDir};
      }
   }

   public void installLibrary(Context param1, String[] param2, String param3, File param4, ReLinkerInstance param5) {
      // $FF: Couldn't be decompiled
   }

   private static class ZipFileInZipEntry {
      public ZipEntry zipEntry;
      public ZipFile zipFile;

      public ZipFileInZipEntry(ZipFile var1, ZipEntry var2) {
         this.zipFile = var1;
         this.zipEntry = var2;
      }
   }
}
