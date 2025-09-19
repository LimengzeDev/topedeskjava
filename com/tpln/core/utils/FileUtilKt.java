package com.tpln.core.utils;

import android.app.Application;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.os.Environment;
import android.text.TextUtils;
import com.tpln.core.utils.download.DownLoadUtils;
import com.tpln.core.utils.download.OnDownLoadListener;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000\u0082\u0001\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0012\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0006\u001a\u0010\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\t\u001a&\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0001\u001a&\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u0001\u001a\u001a\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001\u001a\u001a\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u00012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001\u001a\u0016\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\r\u001a\u0010\u0010\u001d\u001a\u00020\u00112\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001\u001a\u001e\u0010\u001f\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\u00012\u0006\u0010!\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020\u0001\u001a\u0016\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$2\u0006\u0010!\u001a\u00020\u0001\u001a\u0012\u0010&\u001a\u00020\u00032\b\u0010'\u001a\u0004\u0018\u00010\rH\u0007\u001a\u0010\u0010(\u001a\u00020\u00032\b\u0010)\u001a\u0004\u0018\u00010\u0001\u001a\u0010\u0010*\u001a\u00020\u00032\b\u0010'\u001a\u0004\u0018\u00010\r\u001a\u000e\u0010+\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u0001\u001a\u001e\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u00012\u0006\u0010.\u001a\u00020\u00112\u0006\u0010/\u001a\u00020\u0001\u001a \u00100\u001a\u00020\u00032\b\u0010)\u001a\u0004\u0018\u00010\u00012\u000e\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000102\u001a\u0086\u0001\u00103\u001a\u00020\u00032\b\u00104\u001a\u0004\u0018\u00010\u00012\b\u00105\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u00106\u001a\u00020\u00112\b\u00107\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u00012$\b\u0002\u00109\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010;\u0012\u0004\u0012\u00020\u0003\u0018\u00010:2$\b\u0002\u0010<\u001a\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0003\u0018\u00010:\u001a\u001a\u0010=\u001a\u00020\u00032\b\u0010>\u001a\u0004\u0018\u00010\r2\b\u0010?\u001a\u0004\u0018\u00010\r\u001a\u0010\u0010@\u001a\u0004\u0018\u00010A2\u0006\u0010B\u001a\u00020\u0001\u001a\u0018\u0010C\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010B\u001a\u0004\u0018\u00010\u0001\u001a\u000e\u0010D\u001a\u00020\u00012\u0006\u0010'\u001a\u00020\r\u001a\u0010\u0010E\u001a\u00020\u00012\b\b\u0002\u0010\u001e\u001a\u00020\u0001\u001a\u000e\u0010F\u001a\u00020\u00012\u0006\u0010G\u001a\u00020\u0001\u001a\u0010\u0010H\u001a\u00020\u00012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001\u001a\u0010\u0010I\u001a\u00020J2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001\u001a\u0006\u0010K\u001a\u00020\u0001\u001a\u0010\u0010L\u001a\u00020\u00012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001\u001a\u0016\u0010M\u001a\u00020\r2\u0006\u0010N\u001a\u00020\u00012\u0006\u0010O\u001a\u00020\u0001\u001a\u000e\u0010P\u001a\u00020\u00112\u0006\u0010'\u001a\u00020\r\u001a\u000e\u0010Q\u001a\u00020\u00112\u0006\u0010'\u001a\u00020\r\u001a\u0010\u0010R\u001a\u00020\u00112\b\u0010S\u001a\u0004\u0018\u00010\u0001\u001a\u000e\u0010T\u001a\u00020\u00112\u0006\u0010'\u001a\u00020\r\u001a*\u0010U\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010V2\u000e\u0010W\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010V2\b\b\u0002\u0010X\u001a\u00020\u0011H\u0007\u001a'\u0010Y\u001a\u00020\u00112\u0010\u0010Z\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010[2\b\u0010\\\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010]\u001a\u0010\u0010^\u001a\u00020\u00112\u0006\u0010'\u001a\u00020\rH\u0002\u001a\u001c\u0010_\u001a\u0004\u0018\u00010\r2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00012\b\u0010`\u001a\u0004\u0018\u00010\u0001\u001a(\u0010a\u001a\u0004\u0018\u00010\r2\u0006\u0010b\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010B\u001a\u00020\u00012\u0006\u0010c\u001a\u00020\u0001\u001a\u0010\u0010d\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001\u001a\u0018\u0010e\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0001\u001a*\u0010f\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010g\u001a\u00020\u00012\u0006\u0010h\u001a\u00020\u00012\n\b\u0002\u0010i\u001a\u0004\u0018\u00010\u0001\u001a(\u0010j\u001a\u00020\u00032\u0006\u0010k\u001a\u00020l2\u0006\u0010g\u001a\u00020\u00012\u0006\u0010m\u001a\u00020\u00012\u0006\u0010n\u001a\u00020oH\u0002\u001a\u0016\u0010p\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010h\u001a\u00020\u0001\u001a \u0010q\u001a\u00020\u00032\u0006\u0010r\u001a\u00020\r2\u0006\u0010s\u001a\u00020\u00012\u0006\u0010n\u001a\u00020oH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006t"},
   d2 = {"GSEP", "", "cleanFolder", "", "folderPath", "keepCount", "", "closeInputStream", "inputStream", "Ljava/io/Closeable;", "compressFileToZip", "filePath", "sourceFile", "Ljava/io/File;", "sourceFileSuffix", "zipSuffix", "copyAssetFile", "", "context", "Landroid/content/Context;", "originAssetFileName", "destFileDirectory", "destFileName", "copyFile", "fromFile", "toPath", "copyFileUsingFileStreams", "source", "dest", "createDir", "path", "decryptZip", "zipPath", "password", "unDecryptFilePath", "decryptZipStream", "", "inputByteArray", "delFile", "file", "delete0KBFiles", "root", "deleteFileByFile", "deleteFileByPath", "deleteFileByRegEx", "dirPath", "isPrefix", "mRegEx", "deleteFilesByName", "fileNames", "Ljava/util/ArrayList;", "downloadToUnZip", "downloadUrl", "savePath", "isShowDownLoadTips", "unZipPath", "decryptKey", "downloading", "Lkotlin/Function3;", "", "unZip", "fileCopy", "s", "t", "getAssetFileDescriptor", "Landroid/content/res/AssetFileDescriptor;", "fileName", "getAssetFileJson", "getFileContent", "getFileContentByPath", "getFileName", "pathName", "getFilePathToJson", "getFileSize", "", "getGalleryPath", "getLastPathSegmentByDot", "getRealFileName", "baseDir", "absFileName", "isDirNameCommon", "isDirNameWithCommon", "isFileExists", "strFile", "isFileNameWithCommon", "listFileSortByModifyTime", "", "list", "isDesc", "mergeFiles", "fPaths", "", "resultPath", "([Ljava/lang/String;Ljava/lang/String;)Z", "readDelete", "rename", "newFileName", "saveStringToFile", "content", "fileSuffix", "traverseFolder", "upZipFile", "zipAssetsFolder", "folderName", "zipFilePath", "rootFolderName", "zipFiles", "assetManager", "Landroid/content/res/AssetManager;", "parentFolder", "zipOutputStream", "Ljava/util/zip/ZipOutputStream;", "zipFolder", "zipFolderContents", "folder", "relativePath", "core_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class FileUtilKt {
   public static final String GSEP = "/";

   public static final void cleanFolder(String var0, int var1) {
      Intrinsics.checkNotNullParameter(var0, "folderPath");

      Exception var10000;
      label75: {
         File var3;
         boolean var10001;
         try {
            var3 = new File(var0);
            if (!var3.isDirectory()) {
               L.d("指定的路径不是一个文件夹。");
               return;
            }
         } catch (Exception var9) {
            var10000 = var9;
            var10001 = false;
            break label75;
         }

         File[] var12;
         try {
            var12 = var3.listFiles();
         } catch (Exception var8) {
            var10000 = var8;
            var10001 = false;
            break label75;
         }

         if (var12 == null) {
            return;
         }

         try {
            if (var12.length <= var1) {
               return;
            }
         } catch (Exception var7) {
            var10000 = var7;
            var10001 = false;
            break label75;
         }

         try {
            if (var12.length > 1) {
               Comparator var10 = new Comparator() {
                  public final int compare(T var1, T var2) {
                     return ComparisonsKt.compareValues((Comparable)((File)var2).lastModified(), (Comparable)((File)var1).lastModified());
                  }
               };
               ArraysKt.sortWith(var12, (Comparator)var10);
            }
         } catch (Exception var6) {
            var10000 = var6;
            var10001 = false;
            break label75;
         }

         int var2;
         try {
            var2 = var12.length - 1;
         } catch (Exception var5) {
            var10000 = var5;
            var10001 = false;
            break label75;
         }

         if (var1 > var2) {
            return;
         }

         while(true) {
            try {
               var12[var2].delete();
            } catch (Exception var4) {
               var10000 = var4;
               var10001 = false;
               break;
            }

            if (var2 == var1) {
               return;
            }

            --var2;
         }
      }

      Exception var11 = var10000;
      StringBuilder var13 = new StringBuilder();
      var13.append("清理文件夹时发生异常: ");
      var13.append(var11.getMessage());
      L.d(var13.toString());
   }

   public static final void closeInputStream(Closeable var0) {
      if (var0 != null) {
         try {
            var0.close();
         } catch (Exception var1) {
            var1.printStackTrace();
         }
      }

   }

   public static final String compressFileToZip(String var0, File var1, String var2, String var3) {
      Intrinsics.checkNotNullParameter(var0, "filePath");
      Intrinsics.checkNotNullParameter(var1, "sourceFile");
      Intrinsics.checkNotNullParameter(var2, "sourceFileSuffix");
      Intrinsics.checkNotNullParameter(var3, "zipSuffix");
      StringBuilder var5 = new StringBuilder();
      var5.append(var0);
      var5.append('/');
      var0 = var1.getName();
      Intrinsics.checkNotNullExpressionValue(var0, "sourceFile.name");
      var5.append(StringsKt.substringBeforeLast$default(var0, var2, (String)null, 2, (Object)null));
      var5.append(var3);
      File var134 = new File(var5.toString());
      File var127 = var134.getParentFile();
      if (var127 != null) {
         var127.mkdirs();
      }

      Exception var10000;
      label852: {
         Closeable var129;
         ZipOutputStream var135;
         boolean var10001;
         try {
            FileOutputStream var128 = new FileOutputStream(var134);
            var135 = new ZipOutputStream((OutputStream)var128);
            var129 = (Closeable)var135;
         } catch (Exception var126) {
            var10000 = var126;
            var10001 = false;
            break label852;
         }

         label853: {
            Throwable var140;
            label854: {
               Closeable var130;
               FileInputStream var138;
               try {
                  var135 = (ZipOutputStream)var129;
                  ZipEntry var137 = new ZipEntry(var1.getName());
                  var135.putNextEntry(var137);
                  var138 = new FileInputStream(var1);
                  var130 = (Closeable)var138;
               } catch (Throwable var125) {
                  var140 = var125;
                  var10001 = false;
                  break label854;
               }

               label855: {
                  label837: {
                     byte[] var6;
                     try {
                        var138 = (FileInputStream)var130;
                        var6 = new byte[1024];
                     } catch (Throwable var124) {
                        var140 = var124;
                        var10001 = false;
                        break label837;
                     }

                     while(true) {
                        int var4;
                        try {
                           var4 = var138.read(var6);
                        } catch (Throwable var122) {
                           var140 = var122;
                           var10001 = false;
                           break;
                        }

                        if (var4 == -1) {
                           try {
                              Unit var139 = Unit.INSTANCE;
                              break label855;
                           } catch (Throwable var121) {
                              var140 = var121;
                              var10001 = false;
                              break;
                           }
                        }

                        try {
                           var135.write(var6, 0, var4);
                        } catch (Throwable var123) {
                           var140 = var123;
                           var10001 = false;
                           break;
                        }
                     }
                  }

                  Throwable var136 = var140;

                  try {
                     throw var136;
                  } finally {
                     try {
                        CloseableKt.closeFinally(var130, var136);
                     } catch (Throwable var117) {
                        var140 = var117;
                        var10001 = false;
                        break label854;
                     }
                  }
               }

               label824:
               try {
                  CloseableKt.closeFinally(var130, (Throwable)null);
                  var135.closeEntry();
                  Unit var133 = Unit.INSTANCE;
                  break label853;
               } catch (Throwable var120) {
                  var140 = var120;
                  var10001 = false;
                  break label824;
               }
            }

            Throwable var132 = var140;

            try {
               throw var132;
            } finally {
               try {
                  CloseableKt.closeFinally(var129, var132);
               } catch (Exception var115) {
                  var10000 = var115;
                  var10001 = false;
                  break label852;
               }
            }
         }

         try {
            CloseableKt.closeFinally(var129, (Throwable)null);
            var0 = var134.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(var0, "zipFile.absolutePath");
            return var0;
         } catch (Exception var119) {
            var10000 = var119;
            var10001 = false;
         }
      }

      Exception var131 = var10000;
      var131.printStackTrace();
      return "";
   }

   public static final boolean copyAssetFile(Context param0, String param1, String param2, String param3) {
      // $FF: Couldn't be decompiled
   }

   public static final void copyFile(File var0, String var1) {
      if (var0 != null && var1 != null) {
         File var3 = new File(var1);
         if (!var3.exists()) {
            File var2 = var3.getParentFile();
            if (var2 != null) {
               var2.mkdirs();
            }

            var3.createNewFile();
         }

         copyFileUsingFileStreams(var0, var3);
      }

   }

   public static final void copyFile(String var0, String var1) {
      if (var0 != null && var1 != null) {
         copyFile(new File(var0), var1);
      }

   }

   public static final void copyFileUsingFileStreams(File param0, File param1) throws IOException {
      // $FF: Couldn't be decompiled
   }

   public static final boolean createDir(String var0) {
      boolean var1 = false;
      if (var0 == null) {
         return false;
      } else {
         File var2 = new File(var0);
         if (!var2.exists()) {
            var1 = var2.mkdirs();
         }

         return var1;
      }
   }

   public static final String decryptZip(String param0, String param1, String param2) {
      // $FF: Couldn't be decompiled
   }

   public static final byte[] decryptZipStream(byte[] param0, String param1) {
      // $FF: Couldn't be decompiled
   }

   @Deprecated(
      message = "为了兼容之前的方法暂时保留",
      replaceWith = @ReplaceWith(
   expression = "deleteFileByFile(file)",
   imports = {}
)
   )
   public static final void delFile(File var0) {
      deleteFileByFile(var0);
   }

   public static final void delete0KBFiles(String var0) {
      if (var0 != null) {
         File[] var4 = (new File(var0)).listFiles();
         if (var4 != null) {
            int var1 = 0;

            for(int var2 = var4.length; var1 < var2; ++var1) {
               File var3 = var4[var1];
               if (var3.length() == 0L) {
                  var3.delete();
               }
            }

         }
      }
   }

   public static final void deleteFileByFile(File var0) {
      if (var0 != null && var0.exists()) {
         if (var0.isFile()) {
            readDelete(var0);
         } else {
            File[] var4 = var0.listFiles();
            if (var4 != null) {
               int var1 = var4.length;
               byte var2 = 0;
               boolean var5;
               if (var1 == 0) {
                  var5 = true;
               } else {
                  var5 = false;
               }

               if (var5 ^ true) {
                  int var3 = var4.length;

                  for(var1 = var2; var1 < var3; ++var1) {
                     deleteFileByFile(var4[var1]);
                  }
               }
            }

            readDelete(var0);
         }
      }

   }

   public static final void deleteFileByPath(String var0) {
      Intrinsics.checkNotNullParameter(var0, "path");
      deleteFileByFile(new File(var0));
   }

   public static final void deleteFileByRegEx(String var0, boolean var1, String var2) {
      Intrinsics.checkNotNullParameter(var0, "dirPath");
      Intrinsics.checkNotNullParameter(var2, "mRegEx");
      if (!TextUtils.isEmpty((CharSequence)var0)) {
         File var7 = new File(var0);
         if (var7.exists() && var7.isDirectory() && !TextUtils.isEmpty((CharSequence)var2)) {
            File[] var8 = var7.listFiles((FilenameFilter)(new DeleteFileFilter(var1, var2)));
            if (var8 != null) {
               int var3 = var8.length;
               byte var4 = 0;
               boolean var9;
               if (var3 == 0) {
                  var9 = true;
               } else {
                  var9 = false;
               }

               if (var9 ^ true) {
                  int var5 = var8.length;

                  for(var3 = var4; var3 < var5; ++var3) {
                     var7 = var8[var3];
                     if (var7.isFile() && var7.exists()) {
                        var1 = var7.delete();
                        StringBuilder var6 = new StringBuilder();
                        var6.append("删除符合条件的文件");
                        if (var1) {
                           var0 = "成功~";
                        } else {
                           var0 = "失败！";
                        }

                        var6.append(var0);
                        L.e(var6.toString());
                     }
                  }
               }
            }
         }
      }

   }

   public static final void deleteFilesByName(String var0, ArrayList<String> var1) {
      Intrinsics.checkNotNullParameter(var1, "fileNames");
      if (var0 != null) {
         File var6 = new File(var0);
         File[] var5 = var6.listFiles();
         if (var5 != null) {
            int var4 = var5.length;
            boolean var3 = false;

            for(int var2 = 0; var2 < var4; ++var2) {
               File var9 = var5[var2];
               if (var1.contains(var9.getName())) {
                  var9.delete();
               }
            }

            boolean var11 = var3;

            Exception var10000;
            label54: {
               boolean var10001;
               label41: {
                  try {
                     if (var5.length != 0) {
                        break label41;
                     }
                  } catch (Exception var8) {
                     var10000 = var8;
                     var10001 = false;
                     break label54;
                  }

                  var11 = true;
               }

               if (!var11) {
                  return;
               }

               try {
                  var6.delete();
                  return;
               } catch (Exception var7) {
                  var10000 = var7;
                  var10001 = false;
               }
            }

            Exception var10 = var10000;
            var10.printStackTrace();
         }
      }
   }

   public static final void downloadToUnZip(String var0, String var1, boolean var2, String var3, String var4, Function3<? super Integer, ? super String, ? super Throwable, Unit> var5, Function3<? super String, ? super Boolean, ? super String, Unit> var6) {
      boolean var7 = TextUtils.isEmpty((CharSequence)var0);
      Boolean var8 = false;
      if (var7) {
         if (var6 != null) {
            var6.invoke(var3, var8, "downloadUrl");
         }

      } else if (TextUtils.isEmpty((CharSequence)var1)) {
         if (var6 != null) {
            var6.invoke(var3, var8, "savePath");
         }

      } else {
         DownLoadUtils var9 = new DownLoadUtils();
         var9.downLoadFile(var0, var1, var2);
         var9.setOnDownLoadListener((OnDownLoadListener)(new OnDownLoadListener(var5, var3, var6, var4, var1) {
            final String $decryptKey;
            final Function3<Integer, String, Throwable, Unit> $downloading;
            final String $savePath;
            final Function3<String, Boolean, String, Unit> $unZip;
            final String $unZipPath;

            {
               this.$downloading = var1;
               this.$unZipPath = var2;
               this.$unZip = var3;
               this.$decryptKey = var4;
               this.$savePath = var5;
            }

            public void completed() {
               Function3 var2 = this.$downloading;
               if (var2 != null) {
                  var2.invoke(100, "completed", (Object)null);
               }

               if (TextUtils.isEmpty((CharSequence)this.$unZipPath)) {
                  var2 = this.$unZip;
                  if (var2 != null) {
                     var2.invoke(this.$unZipPath, false, "unZipPath");
                  }
               } else {
                  boolean var1 = TextUtils.isEmpty((CharSequence)this.$decryptKey);
                  String var6 = "";
                  String var3;
                  String var4;
                  if (var1) {
                     var4 = this.$savePath;
                     var3 = this.$unZipPath;
                     if (var3 != null) {
                        var6 = var3;
                     }

                     if (FileUtilKt.upZipFile(var4, var6) == 0) {
                        var2 = this.$unZip;
                        if (var2 != null) {
                           var2.invoke(this.$unZipPath, true, "upZipFile");
                        }
                     } else {
                        var2 = this.$unZip;
                        if (var2 != null) {
                           var2.invoke(this.$unZipPath, false, "upZipFile");
                        }
                     }
                  } else {
                     var4 = this.$savePath;
                     var3 = var4;
                     if (var4 == null) {
                        var3 = "";
                     }

                     String var5 = this.$decryptKey;
                     var4 = var5;
                     if (var5 == null) {
                        var4 = "";
                     }

                     var5 = this.$unZipPath;
                     if (var5 != null) {
                        var6 = var5;
                     }

                     var6 = FileUtilKt.decryptZip(var3, var4, var6);
                     Function3 var7;
                     if (TextUtils.isEmpty((CharSequence)var6)) {
                        var7 = this.$unZip;
                        if (var7 != null) {
                           var7.invoke(var6, false, "decryptZip");
                        }
                     } else {
                        var7 = this.$unZip;
                        if (var7 != null) {
                           var7.invoke(var6, true, "decryptZip");
                        }
                     }
                  }
               }

            }

            public void error(Throwable var1) {
               Function3 var2 = this.$downloading;
               if (var2 != null) {
                  var2.invoke(-1, "error", var1);
               }

               Function3 var3 = this.$unZip;
               if (var3 != null) {
                  var3.invoke(this.$unZipPath, false, "error");
               }

            }

            public void onPause() {
               Function3 var1 = this.$downloading;
               if (var1 != null) {
                  var1.invoke(-2, "onPause", (Object)null);
               }

               var1 = this.$unZip;
               if (var1 != null) {
                  var1.invoke(this.$unZipPath, false, "onPause");
               }

            }

            public void progress(int var1) {
               Function3 var2 = this.$downloading;
               if (var2 != null) {
                  var2.invoke(var1, "progress", (Object)null);
               }

            }
         }));
      }
   }

   // $FF: synthetic method
   public static void downloadToUnZip$default(String var0, String var1, boolean var2, String var3, String var4, Function3 var5, Function3 var6, int var7, Object var8) {
      if ((var7 & 4) != 0) {
         var2 = false;
      }

      if ((var7 & 16) != 0) {
         var4 = null;
      }

      if ((var7 & 32) != 0) {
         var5 = null;
      }

      if ((var7 & 64) != 0) {
         var6 = null;
      }

      downloadToUnZip(var0, var1, var2, var3, var4, var5, var6);
   }

   public static final void fileCopy(File param0, File param1) {
      // $FF: Couldn't be decompiled
   }

   public static final AssetFileDescriptor getAssetFileDescriptor(String var0) {
      Intrinsics.checkNotNullParameter(var0, "fileName");
      Object var2 = null;

      IOException var10000;
      label36: {
         boolean var10001;
         Application var3;
         try {
            var3 = AppManagerKt.getApplication();
         } catch (IOException var6) {
            var10000 = var6;
            var10001 = false;
            break label36;
         }

         AssetFileDescriptor var1 = (AssetFileDescriptor)var2;
         if (var3 == null) {
            return var1;
         }

         AssetManager var8;
         try {
            var8 = var3.getAssets();
         } catch (IOException var5) {
            var10000 = var5;
            var10001 = false;
            break label36;
         }

         var1 = (AssetFileDescriptor)var2;
         if (var8 == null) {
            return var1;
         }

         try {
            var1 = var8.openFd(var0);
            return var1;
         } catch (IOException var4) {
            var10000 = var4;
            var10001 = false;
         }
      }

      IOException var7 = var10000;
      var7.printStackTrace();
      return null;
   }

   public static final String getAssetFileJson(Context var0, String var1) {
      Intrinsics.checkNotNullParameter(var0, "context");
      StringBuilder var2 = new StringBuilder();

      label31: {
         IOException var10000;
         label30: {
            BufferedReader var8;
            boolean var10001;
            try {
               AssetManager var3 = var0.getAssets();
               Intrinsics.checkNotNull(var1);
               InputStreamReader var4 = new InputStreamReader(var3.open(var1));
               var8 = new BufferedReader((Reader)var4);
            } catch (IOException var7) {
               var10000 = var7;
               var10001 = false;
               break label30;
            }

            while(true) {
               try {
                  var1 = var8.readLine();
               } catch (IOException var6) {
                  var10000 = var6;
                  var10001 = false;
                  break;
               }

               if (var1 == null) {
                  break label31;
               }

               try {
                  var2.append(var1);
               } catch (IOException var5) {
                  var10000 = var5;
                  var10001 = false;
                  break;
               }
            }
         }

         IOException var9 = var10000;
         var9.printStackTrace();
      }

      String var10 = var2.toString();
      Intrinsics.checkNotNullExpressionValue(var10, "stringBuilder.toString()");
      return var10;
   }

   public static final String getFileContent(File var0) {
      Intrinsics.checkNotNullParameter(var0, "file");
      String var12;
      if (var0.exists()) {
         Reader var9 = (Reader)(new InputStreamReader((InputStream)(new FileInputStream(var0)), Charsets.UTF_8));
         BufferedReader var10;
         if (var9 instanceof BufferedReader) {
            var10 = (BufferedReader)var9;
         } else {
            var10 = new BufferedReader(var9, 8192);
         }

         Closeable var11 = (Closeable)var10;

         String var1;
         try {
            var1 = TextStreamsKt.readText((Reader)((BufferedReader)var11));
         } catch (Throwable var8) {
            Throwable var2 = var8;

            try {
               throw var2;
            } finally {
               CloseableKt.closeFinally(var11, var8);
            }
         }

         CloseableKt.closeFinally(var11, (Throwable)null);
         var12 = var1.toString();
      } else {
         var12 = "";
      }

      return var12;
   }

   public static final String getFileContentByPath(String var0) {
      Intrinsics.checkNotNullParameter(var0, "path");
      return getFileContent(new File(var0));
   }

   // $FF: synthetic method
   public static String getFileContentByPath$default(String var0, int var1, Object var2) {
      if ((var1 & 1) != 0) {
         var0 = "";
      }

      return getFileContentByPath(var0);
   }

   public static final String getFileName(String var0) {
      Intrinsics.checkNotNullParameter(var0, "pathName");
      int var1 = StringsKt.lastIndexOf$default((CharSequence)var0, "/", 0, false, 6, (Object)null);
      int var2 = var0.length();
      if (var1 != -1 && var2 != -1) {
         var0 = var0.substring(var1 + 1, var2);
         Intrinsics.checkNotNullExpressionValue(var0, "this as java.lang.String…ing(startIndex, endIndex)");
      } else {
         var0 = "null";
      }

      return var0;
   }

   public static final String getFilePathToJson(String var0) {
      Intrinsics.checkNotNull(var0);
      File var2 = new File(var0);
      if (var2.exists() && var2.isFile()) {
         StringBuilder var7 = new StringBuilder();

         label35: {
            IOException var10000;
            label34: {
               BufferedReader var10;
               boolean var10001;
               try {
                  FileInputStream var1 = new FileInputStream(var2);
                  InputStreamReader var3 = new InputStreamReader((InputStream)var1, "UTF-8");
                  var10 = new BufferedReader((Reader)var3);
               } catch (IOException var6) {
                  var10000 = var6;
                  var10001 = false;
                  break label34;
               }

               while(true) {
                  String var8;
                  try {
                     var8 = var10.readLine();
                  } catch (IOException var5) {
                     var10000 = var5;
                     var10001 = false;
                     break;
                  }

                  if (var8 == null) {
                     break label35;
                  }

                  try {
                     var7.append(var8);
                  } catch (IOException var4) {
                     var10000 = var4;
                     var10001 = false;
                     break;
                  }
               }
            }

            IOException var9 = var10000;
            var9.printStackTrace();
         }

         var0 = var7.toString();
         Intrinsics.checkNotNullExpressionValue(var0, "stringBuilder.toString()");
         return var0;
      } else {
         return "";
      }
   }

   public static final long getFileSize(String var0) {
      long var3 = 0L;
      long var1 = var3;
      if (var0 != null) {
         File var5 = new File(var0);
         var1 = var3;
         if (var5.exists()) {
            var1 = var3;
            if (var5.length() != 0L) {
               var1 = var3;
               if (var5.listFiles() != null) {
                  var1 = var5.length();
               }
            }
         }
      }

      return var1;
   }

   public static final String getGalleryPath() {
      StringBuilder var0 = new StringBuilder();
      var0.append(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath());
      var0.append("/Camera");
      return var0.toString();
   }

   public static final String getLastPathSegmentByDot(String var0) {
      if (var0 != null) {
         CharSequence var2 = (CharSequence)var0;
         boolean var1;
         if (var2.length() > 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            int var3 = StringsKt.lastIndexOf$default(var2, '.', 0, false, 6, (Object)null);
            if (var3 > -1 && var3 < var0.length() - 1) {
               var0 = var0.substring(var3 + 1);
               Intrinsics.checkNotNullExpressionValue(var0, "this as java.lang.String).substring(startIndex)");
               return var0;
            }
         }
      }

      String var4 = var0;
      if (var0 == null) {
         var4 = "";
      }

      return var4;
   }

   public static final File getRealFileName(String var0, String var1) {
      Intrinsics.checkNotNullParameter(var0, "baseDir");
      Intrinsics.checkNotNullParameter(var1, "absFileName");
      CharSequence var5 = (CharSequence)var1;
      Regex var4 = new Regex("/");
      int var2 = 0;
      Object[] var8 = ((Collection)var4.split(var5, 0)).toArray(new String[0]);
      Intrinsics.checkNotNull(var8, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
      String[] var11 = (String[])var8;
      String var9;
      if (StringsKt.endsWith$default(var0, "/", false, 2, (Object)null)) {
         var9 = var0;
      } else {
         StringBuilder var10 = new StringBuilder();
         var10.append(var0);
         var10.append('/');
         var9 = var10.toString();
      }

      File var7;
      if (var11.length > 1) {
         for(int var3 = var11.length; var2 < var3 - 1; ++var2) {
            StringBuilder var6 = new StringBuilder();
            var6.append(var9);
            var6.append(var11[var2]);
            var6.append('/');
            var9 = var6.toString();
            var7 = new File(var9);
            if (!var7.exists()) {
               var7.mkdirs();
            }
         }

         var7 = new File(var9, var11[var11.length - 1]);
      } else {
         var7 = new File(var0, var1);
      }

      return var7;
   }

   public static final boolean isDirNameCommon(File var0) {
      Intrinsics.checkNotNullParameter(var0, "file");
      boolean var1;
      if (var0.isDirectory() && TextUtils.equals((CharSequence)var0.getName(), (CharSequence)"common")) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static final boolean isDirNameWithCommon(File var0) {
      Intrinsics.checkNotNullParameter(var0, "file");
      boolean var3 = var0.isDirectory();
      boolean var2 = false;
      boolean var1 = var2;
      if (var3) {
         String var4 = var0.getName();
         Intrinsics.checkNotNullExpressionValue(var4, "file.name");
         var1 = var2;
         if (StringsKt.contains$default((CharSequence)var4, (CharSequence)"common", false, 2, (Object)null)) {
            var1 = true;
         }
      }

      return var1;
   }

   public static final boolean isFileExists(String var0) {
      boolean var2 = false;
      boolean var1 = var2;
      if (var0 != null) {
         File var3 = new File(var0);
         var1 = var2;
         if (var3.exists()) {
            var1 = var2;
            if (var3.length() != 0L) {
               var1 = true;
            }
         }
      }

      return var1;
   }

   public static final boolean isFileNameWithCommon(File var0) {
      Intrinsics.checkNotNullParameter(var0, "file");
      boolean var3 = var0.isFile();
      boolean var2 = false;
      boolean var1 = var2;
      if (var3) {
         String var4 = var0.getName();
         Intrinsics.checkNotNullExpressionValue(var4, "file.name");
         var1 = var2;
         if (StringsKt.contains$default((CharSequence)var4, (CharSequence)"common", false, 2, (Object)null)) {
            var1 = true;
         }
      }

      return var1;
   }

   public static final List<File> listFileSortByModifyTime(List<? extends File> var0) {
      return listFileSortByModifyTime$default(var0, false, 2, (Object)null);
   }

   public static final List<File> listFileSortByModifyTime(List<? extends File> var0, boolean var1) {
      if (var1) {
         if (var0 != null) {
            CollectionsKt.sortedWith((Iterable)var0, (Comparator)(new Comparator() {
               public final int compare(T var1, T var2) {
                  return ComparisonsKt.compareValues((Comparable)((File)var2).lastModified(), (Comparable)((File)var1).lastModified());
               }
            }));
         }
      } else if (var0 != null) {
         CollectionsKt.sortedWith((Iterable)var0, (Comparator)(new Comparator() {
            public final int compare(T var1, T var2) {
               return ComparisonsKt.compareValues((Comparable)((File)var1).lastModified(), (Comparable)((File)var2).lastModified());
            }
         }));
      }

      return var0;
   }

   // $FF: synthetic method
   public static List listFileSortByModifyTime$default(List var0, boolean var1, int var2, Object var3) {
      if ((var2 & 2) != 0) {
         var1 = false;
      }

      return listFileSortByModifyTime(var0, var1);
   }

   public static final boolean mergeFiles(String[] var0, String var1) {
      if (var0 != null) {
         boolean var2;
         if (var0.length == 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (!var2 && !TextUtils.isEmpty((CharSequence)var1)) {
            Exception var10000;
            label130: {
               boolean var10001;
               try {
                  Intrinsics.checkNotNull(var1);
                  File var4 = new File(var1);
                  if (var4.exists()) {
                     deleteFileByPath(var1);
                  }
               } catch (Exception var13) {
                  var10000 = var13;
                  var10001 = false;
                  break label130;
               }

               File var5;
               label133: {
                  try {
                     if (var0.length == 1) {
                        var5 = new File;
                        break label133;
                     }
                  } catch (Exception var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label130;
                  }

                  int var3;
                  File[] var24;
                  try {
                     var24 = new File[var0.length];
                     var3 = var0.length;
                  } catch (Exception var12) {
                     var10000 = var12;
                     var10001 = false;
                     break label130;
                  }

                  int var23;
                  for(var23 = 0; var23 < var3; ++var23) {
                     try {
                        if (TextUtils.isEmpty((CharSequence)var0[var23])) {
                           return false;
                        }
                     } catch (Exception var11) {
                        var10000 = var11;
                        var10001 = false;
                        break label130;
                     }

                     String var6 = var0[var23];
                     if (var6 != null) {
                        try {
                           var5 = new File(var6);
                           if (!var5.exists() || !var5.isFile()) {
                              return false;
                           }
                        } catch (Exception var14) {
                           var10000 = var14;
                           var10001 = false;
                           break label130;
                        }
                     }
                  }

                  FileChannel var21;
                  try {
                     var5 = new File(var1);
                     FileOutputStream var19 = new FileOutputStream(var5, true);
                     var21 = var19.getChannel();
                     var3 = var0.length;
                  } catch (Exception var10) {
                     var10000 = var10;
                     var10001 = false;
                     break label130;
                  }

                  for(var23 = 0; var23 < var3; ++var23) {
                     try {
                        FileInputStream var16 = new FileInputStream(var24[var23]);
                        FileChannel var17 = var16.getChannel();
                        var21.transferFrom((ReadableByteChannel)var17, var21.size(), var17.size());
                        var17.close();
                     } catch (Exception var9) {
                        var10000 = var9;
                        var10001 = false;
                        break label130;
                     }
                  }

                  try {
                     var21.close();
                     return true;
                  } catch (Exception var7) {
                     var10000 = var7;
                     var10001 = false;
                     break label130;
                  }
               }

               String var25 = var0[0];
               String var18 = var25;
               if (var25 == null) {
                  var18 = "";
               }

               try {
                  var5.<init>(var18);
                  File var22 = new File(var1);
                  return var5.renameTo(var22);
               } catch (Exception var8) {
                  var10000 = var8;
                  var10001 = false;
               }
            }

            Exception var20 = var10000;
            var20.printStackTrace();
         }
      }

      return false;
   }

   private static final boolean readDelete(File var0) {
      String var3 = var0.getParent();
      String var2 = var3;
      if (var3 == null) {
         var2 = "";
      }

      boolean var1;
      if (!TextUtils.isEmpty((CharSequence)var2)) {
         StringBuilder var5 = new StringBuilder();
         var5.append(var2);
         var5.append('/');
         var5.append(DateUtil.INSTANCE.systemCurrentTime());
         File var4 = new File(var5.toString());
         var0.renameTo(var4);
         var1 = var4.delete();
      } else {
         var1 = true;
      }

      return var1;
   }

   public static final File rename(String var0, String var1) {
      Object var2 = null;
      if (var0 == null) {
         return null;
      } else if (TextUtils.isEmpty((CharSequence)var1)) {
         return new File(var0);
      } else {
         File var3 = new File(var0);
         File var4 = var3.getParentFile();
         var0 = (String)var2;
         if (var4 != null) {
            var0 = var4.getPath();
         }

         Intrinsics.checkNotNull(var1);
         File var5 = new File(var0, var1);
         var3.renameTo(var5);
         return var5;
      }
   }

   public static final File saveStringToFile(String var0, String var1, String var2, String var3) {
      Intrinsics.checkNotNullParameter(var0, "content");
      Intrinsics.checkNotNullParameter(var1, "filePath");
      Intrinsics.checkNotNullParameter(var2, "fileName");
      Intrinsics.checkNotNullParameter(var3, "fileSuffix");
      StringBuilder var4 = new StringBuilder();
      var4.append(var1);
      var4.append('/');
      var4.append(var2);
      var4.append(var3);
      File var23 = new File(var4.toString());
      File var25 = var23.getParentFile();
      if (var25 != null) {
         var25.mkdirs();
      }

      IOException var10000;
      label115: {
         boolean var10001;
         Closeable var27;
         try {
            FileOutputStream var26 = new FileOutputStream(var23);
            var27 = (Closeable)var26;
         } catch (IOException var19) {
            var10000 = var19;
            var10001 = false;
            break label115;
         }

         try {
            FileOutputStream var28 = (FileOutputStream)var27;
            byte[] var21 = var0.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(var21, "this as java.lang.String).getBytes(charset)");
            var28.write(var21);
            Unit var22 = Unit.INSTANCE;
         } catch (Throwable var18) {
            Throwable var20 = var18;

            try {
               throw var20;
            } finally {
               try {
                  CloseableKt.closeFinally(var27, var20);
               } catch (IOException var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label115;
               }
            }
         }

         try {
            CloseableKt.closeFinally(var27, (Throwable)null);
            return var23;
         } catch (IOException var17) {
            var10000 = var17;
            var10001 = false;
         }
      }

      IOException var24 = var10000;
      var24.printStackTrace();
      return null;
   }

   public static final int traverseFolder(String var0) {
      int var2 = 0;
      int var1 = var2;
      if (var0 != null) {
         File var5 = new File(var0);
         var1 = var2;
         if (var5.exists()) {
            LinkedList var7 = new LinkedList();
            File[] var8 = var5.listFiles();
            int var3;
            int var4;
            if (var8 != null) {
               Intrinsics.checkNotNullExpressionValue(var8, "listFiles()");
               var4 = var8.length;
               var3 = 0;
               var2 = 0;

               while(true) {
                  var1 = var2;
                  if (var3 >= var4) {
                     break;
                  }

                  File var6 = var8[var3];
                  if (var6.isDirectory()) {
                     var7.add(var6);
                  } else {
                     ++var2;
                  }

                  ++var3;
               }
            } else {
               var1 = 0;
            }

            while(true) {
               File[] var10;
               do {
                  if (var7.isEmpty()) {
                     return var1;
                  }

                  Object var9 = var7.removeFirst();
                  Intrinsics.checkNotNullExpressionValue(var9, "list.removeFirst()");
                  var10 = ((File)var9).listFiles();
               } while(var10 == null);

               Intrinsics.checkNotNullExpressionValue(var10, "listFiles()");
               var4 = var10.length;
               var2 = 0;
               var3 = var1;

               while(true) {
                  var1 = var3;
                  if (var2 >= var4) {
                     break;
                  }

                  var5 = var10[var2];
                  if (var5.isDirectory()) {
                     var7.add(var5);
                  } else {
                     ++var3;
                  }

                  ++var2;
               }
            }
         }
      }

      return var1;
   }

   public static final int upZipFile(String param0, String param1) {
      // $FF: Couldn't be decompiled
   }

   public static final void zipAssetsFolder(Context var0, String var1, String var2, String var3) {
      Intrinsics.checkNotNullParameter(var0, "context");
      Intrinsics.checkNotNullParameter(var1, "folderName");
      Intrinsics.checkNotNullParameter(var2, "zipFilePath");
      AssetManager var4 = var0.getAssets();
      ZipOutputStream var9 = new ZipOutputStream((OutputStream)(new BufferedOutputStream((OutputStream)(new FileOutputStream(var2)))));
      String var8 = var3;
      if (var3 == null) {
         var8 = var1;
      }

      try {
         StringBuilder var10 = new StringBuilder();
         var10.append(var8);
         var10.append('/');
         ZipEntry var5 = new ZipEntry(var10.toString());
         var9.putNextEntry(var5);
         var9.closeEntry();
         Intrinsics.checkNotNullExpressionValue(var4, "assetManager");
         zipFiles(var4, var1, var1, var9);
      } finally {
         var9.close();
      }

   }

   // $FF: synthetic method
   public static void zipAssetsFolder$default(Context var0, String var1, String var2, String var3, int var4, Object var5) {
      if ((var4 & 8) != 0) {
         var3 = null;
      }

      zipAssetsFolder(var0, var1, var2, var3);
   }

   private static final void zipFiles(AssetManager var0, String var1, String var2, ZipOutputStream var3) throws IOException {
      String[] var7 = var0.list(var1);
      if (var7 != null) {
         byte[] var8 = new byte[1024];
         int var5 = var7.length;

         label49:
         for(int var4 = 0; var4 < var5; ++var4) {
            String var10 = var7[var4];
            StringBuilder var9 = new StringBuilder();
            var9.append(var2);
            var9.append('/');
            var9.append(var10);
            String var17 = var9.toString();
            StringBuilder var11 = new StringBuilder();
            var11.append(var1);
            var11.append('/');
            var11.append(var10);
            var10 = var11.toString();

            label45: {
               InputStream var12;
               boolean var10001;
               try {
                  var12 = var0.open(var10);
                  Intrinsics.checkNotNullExpressionValue(var12, "assetManager.open(fullPath)");
                  ZipEntry var18 = new ZipEntry(var17);
                  var3.putNextEntry(var18);
               } catch (IOException var16) {
                  var10001 = false;
                  break label45;
               }

               while(true) {
                  int var6;
                  try {
                     var6 = var12.read(var8);
                  } catch (IOException var14) {
                     var10001 = false;
                     break;
                  }

                  if (var6 <= 0) {
                     try {
                        var3.closeEntry();
                        var12.close();
                        continue label49;
                     } catch (IOException var13) {
                        var10001 = false;
                        break;
                     }
                  }

                  try {
                     var3.write(var8, 0, var6);
                  } catch (IOException var15) {
                     var10001 = false;
                     break;
                  }
               }
            }

            zipFiles(var0, var10, var17, var3);
         }

      }
   }

   public static final void zipFolder(String var0, String var1) {
      Intrinsics.checkNotNullParameter(var0, "folderPath");
      Intrinsics.checkNotNullParameter(var1, "zipFilePath");
      File var21 = new File(var0);
      if (var21.exists() && var21.isDirectory()) {
         File var2 = (new File(var1)).getParentFile();
         if (var2 == null || var2.exists() || var2.mkdirs()) {
            ZipOutputStream var24 = new ZipOutputStream((OutputStream)(new BufferedOutputStream((OutputStream)(new FileOutputStream(var1)))));

            Throwable var10000;
            label195: {
               IOException var22;
               IOException var25;
               label172: {
                  boolean var10001;
                  label184: {
                     try {
                        try {
                           zipFolderContents(var21, "", var24);
                           break label184;
                        } catch (IOException var19) {
                           var22 = var19;
                        }
                     } catch (Throwable var20) {
                        var10000 = var20;
                        var10001 = false;
                        break label195;
                     }

                     try {
                        var22.printStackTrace();
                     } catch (Throwable var18) {
                        var10000 = var18;
                        var10001 = false;
                        break label195;
                     }

                     try {
                        var24.close();
                        return;
                     } catch (IOException var16) {
                        var25 = var16;
                        var10001 = false;
                        break label172;
                     }
                  }

                  try {
                     var24.close();
                     return;
                  } catch (IOException var17) {
                     var25 = var17;
                     var10001 = false;
                  }
               }

               var22 = var25;
               var22.printStackTrace();
               return;
            }

            Throwable var23 = var10000;

            try {
               var24.close();
            } catch (IOException var15) {
               var15.printStackTrace();
            }

            throw var23;
         }
      }
   }

   private static final void zipFolderContents(File param0, String param1, ZipOutputStream param2) {
      // $FF: Couldn't be decompiled
   }
}
