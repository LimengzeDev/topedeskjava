package com.tpln.core.utils;

import android.content.Context;
import android.content.res.AssetManager;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.Collection;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

@Deprecated(
   message = "替换为FileUtil"
)
@Metadata(
   d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"},
   d2 = {"Lcom/tpln/core/utils/FileUtils;", "", "()V", "Companion", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class FileUtils {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);

   @Metadata(
      d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004J\u0010\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u001a\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004J\u000e\u0010\u0010\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\u0011\u001a\u00020\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u0004J\u000e\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0004J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0004J\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0004J\u0018\u0010\u001a\u001a\u00020\u001b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001c\u001a\u00020\u0004¨\u0006\u001d"},
      d2 = {"Lcom/tpln/core/utils/FileUtils$Companion;", "", "()V", "decryptZip", "", "zipPath", "password", "unDecryptFilePath", "delFile", "", "file", "Ljava/io/File;", "getAssetFileJson", "context", "Landroid/content/Context;", "fileName", "getFileContent", "getFileContentByPath", "path", "getFileName", "pathName", "getFilePathToJson", "filePath", "getRealFileName", "baseDir", "absFileName", "upZipFile", "", "folderPath", "core_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      // $FF: synthetic method
      public static String getFileContentByPath$default(Companion var0, String var1, int var2, Object var3) {
         if ((var2 & 1) != 0) {
            var1 = "";
         }

         return var0.getFileContentByPath(var1);
      }

      public final String decryptZip(String param1, String param2, String param3) {
         // $FF: Couldn't be decompiled
      }

      public final void delFile(File var1) {
         if (var1 != null && var1.exists()) {
            if (var1.isFile()) {
               var1.delete();
            } else {
               File[] var5 = var1.listFiles();
               if (var5 != null) {
                  int var2 = var5.length;
                  byte var3 = 0;
                  boolean var6;
                  if (var2 == 0) {
                     var6 = true;
                  } else {
                     var6 = false;
                  }

                  if (var6 ^ true) {
                     int var4 = var5.length;

                     for(var2 = var3; var2 < var4; ++var2) {
                        this.delFile(var5[var2]);
                     }
                  }
               }

               var1.delete();
            }
         }

      }

      public final String getAssetFileJson(Context var1, String var2) {
         Intrinsics.checkNotNullParameter(var1, "context");
         StringBuilder var3 = new StringBuilder();

         IOException var10000;
         label30: {
            boolean var10001;
            BufferedReader var9;
            try {
               AssetManager var5 = var1.getAssets();
               Intrinsics.checkNotNull(var2);
               InputStreamReader var4 = new InputStreamReader(var5.open(var2));
               var9 = new BufferedReader((Reader)var4);
            } catch (IOException var8) {
               var10000 = var8;
               var10001 = false;
               break label30;
            }

            while(true) {
               try {
                  var2 = var9.readLine();
               } catch (IOException var7) {
                  var10000 = var7;
                  var10001 = false;
                  break;
               }

               if (var2 == null) {
                  return var3.toString();
               }

               try {
                  var3.append(var2);
               } catch (IOException var6) {
                  var10000 = var6;
                  var10001 = false;
                  break;
               }
            }
         }

         IOException var10 = var10000;
         var10.printStackTrace();
         return var3.toString();
      }

      public final String getFileContent(File var1) {
         Intrinsics.checkNotNullParameter(var1, "file");
         String var14;
         if (var1.exists()) {
            Reader var10 = (Reader)(new InputStreamReader((InputStream)(new FileInputStream(var1)), Charsets.UTF_8));
            BufferedReader var11;
            if (var10 instanceof BufferedReader) {
               var11 = (BufferedReader)var10;
            } else {
               var11 = new BufferedReader(var10, 8192);
            }

            Closeable var13 = (Closeable)var11;

            String var12;
            try {
               var12 = TextStreamsKt.readText((Reader)((BufferedReader)var13));
            } catch (Throwable var9) {
               Throwable var2 = var9;

               try {
                  throw var2;
               } finally {
                  CloseableKt.closeFinally(var13, var9);
               }
            }

            CloseableKt.closeFinally(var13, (Throwable)null);
            var14 = var12.toString();
         } else {
            var14 = "";
         }

         return var14;
      }

      public final String getFileContentByPath(String var1) {
         Intrinsics.checkNotNullParameter(var1, "path");
         return this.getFileContent(new File(var1));
      }

      public final String getFileName(String var1) {
         Intrinsics.checkNotNullParameter(var1, "pathName");
         int var3 = StringsKt.lastIndexOf$default((CharSequence)var1, "/", 0, false, 6, (Object)null);
         int var2 = var1.length();
         if (var3 != -1 && var2 != -1) {
            var1 = var1.substring(var3 + 1, var2);
            Intrinsics.checkNotNullExpressionValue(var1, "this as java.lang.String…ing(startIndex, endIndex)");
         } else {
            var1 = "null";
         }

         return var1;
      }

      public final String getFilePathToJson(String var1) {
         Intrinsics.checkNotNull(var1);
         File var2 = new File(var1);
         if (var2.exists() && var2.isFile()) {
            StringBuilder var8 = new StringBuilder();

            IOException var10000;
            label34: {
               BufferedReader var9;
               boolean var10001;
               try {
                  FileInputStream var3 = new FileInputStream(var2);
                  InputStreamReader var4 = new InputStreamReader((InputStream)var3, "UTF-8");
                  var9 = new BufferedReader((Reader)var4);
               } catch (IOException var7) {
                  var10000 = var7;
                  var10001 = false;
                  break label34;
               }

               while(true) {
                  String var11;
                  try {
                     var11 = var9.readLine();
                  } catch (IOException var6) {
                     var10000 = var6;
                     var10001 = false;
                     break;
                  }

                  if (var11 == null) {
                     return var8.toString();
                  }

                  try {
                     var8.append(var11);
                  } catch (IOException var5) {
                     var10000 = var5;
                     var10001 = false;
                     break;
                  }
               }
            }

            IOException var10 = var10000;
            var10.printStackTrace();
            return var8.toString();
         } else {
            return "";
         }
      }

      public final File getRealFileName(String var1, String var2) {
         Intrinsics.checkNotNullParameter(var1, "baseDir");
         Intrinsics.checkNotNullParameter(var2, "absFileName");
         CharSequence var5 = (CharSequence)var2;
         Regex var6 = new Regex("/");
         int var3 = 0;
         Object[] var9 = ((Collection)var6.split(var5, 0)).toArray(new String[0]);
         Intrinsics.checkNotNull(var9, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
         String[] var12 = (String[])var9;
         String var10;
         if (StringsKt.endsWith$default(var1, "/", false, 2, (Object)null)) {
            var10 = var1;
         } else {
            StringBuilder var11 = new StringBuilder();
            var11.append(var1);
            var11.append('/');
            var10 = var11.toString();
         }

         File var8;
         if (var12.length > 1) {
            for(int var4 = var12.length; var3 < var4 - 1; ++var3) {
               StringBuilder var7 = new StringBuilder();
               var7.append(var10);
               var7.append(var12[var3]);
               var7.append('/');
               var10 = var7.toString();
               var8 = new File(var10);
               if (!var8.exists()) {
                  var8.mkdirs();
               }
            }

            var8 = new File(var10, var12[var12.length - 1]);
         } else {
            var8 = new File(var1, var2);
         }

         return var8;
      }

      public final int upZipFile(String param1, String param2) {
         // $FF: Couldn't be decompiled
      }
   }
}
