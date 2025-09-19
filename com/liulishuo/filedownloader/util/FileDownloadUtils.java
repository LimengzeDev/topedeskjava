package com.liulishuo.filedownloader.util;

import android.app.ActivityManager;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Environment;
import android.os.PowerManager;
import android.os.Process;
import android.os.StatFs;
import android.os.Build.VERSION;
import android.text.TextUtils;
import com.liulishuo.filedownloader.connection.FileDownloadConnection;
import com.liulishuo.filedownloader.download.CustomComponentHolder;
import com.liulishuo.filedownloader.exception.FileDownloadGiveUpRetryException;
import com.liulishuo.filedownloader.exception.FileDownloadSecurityException;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.stream.FileDownloadOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLDecoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class FileDownloadUtils {
   private static final Pattern CONTENT_DISPOSITION_WITHOUT_ASTERISK_PATTERN = Pattern.compile("attachment;\\s*filename\\s*=\\s*\"*([^\"\\n]*)\"*");
   private static final Pattern CONTENT_DISPOSITION_WITH_ASTERISK_PATTERN = Pattern.compile("attachment;\\s*filename\\*\\s*=\\s*\"*([^\"]*)'\\S*'([^\"]*)\"*");
   private static final String FILEDOWNLOADER_PREFIX = "FileDownloader";
   private static final String INTERNAL_DOCUMENT_NAME = "filedownloader";
   private static final String OLD_FILE_CONVERTED_FILE_NAME = ".old_file_converted";
   private static String defaultSaveRootPath;
   private static Boolean filenameConverted;
   private static Boolean isDownloaderProcess;
   private static int minProgressStep;
   private static long minProgressTime;

   public static boolean checkPermission(String var0) {
      boolean var1;
      if (FileDownloadHelper.getAppContext().checkCallingOrSelfPermission(var0) == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static long convertContentLengthString(String var0) {
      long var1 = -1L;
      if (var0 == null) {
         return -1L;
      } else {
         long var3;
         try {
            var3 = Long.parseLong(var0);
         } catch (NumberFormatException var5) {
            return var1;
         }

         var1 = var3;
         return var1;
      }
   }

   public static String[] convertHeaderString(String var0) {
      String[] var3 = var0.split("\n");
      String[] var4 = new String[var3.length * 2];

      for(int var1 = 0; var1 < var3.length; ++var1) {
         String[] var5 = var3[var1].split(": ");
         int var2 = var1 * 2;
         var4[var2] = var5[0];
         var4[var2 + 1] = var5[1];
      }

      return var4;
   }

   public static FileDownloadOutputStream createOutputStream(String var0) throws IOException {
      if (!TextUtils.isEmpty(var0)) {
         if (isFilenameValid(var0)) {
            File var1 = new File(var0);
            if (var1.exists() && var1.isDirectory()) {
               throw new RuntimeException(formatString("found invalid internal destination path[%s], & path is directory[%B]", var0, var1.isDirectory()));
            } else if (!var1.exists() && !var1.createNewFile()) {
               throw new IOException(formatString("create new file error  %s", var1.getAbsolutePath()));
            } else {
               return CustomComponentHolder.getImpl().createOutputStream(var1);
            }
         } else {
            throw new RuntimeException(formatString("found invalid internal destination filename %s", var0));
         }
      } else {
         throw new RuntimeException("found invalid internal destination path, empty");
      }
   }

   public static String defaultUserAgent() {
      return formatString("FileDownloader/%s", "1.0.0");
   }

   public static void deleteTargetFile(String var0) {
      if (var0 != null) {
         File var1 = new File(var0);
         if (var1.exists()) {
            var1.delete();
         }
      }

   }

   public static void deleteTaskFiles(String var0, String var1) {
      deleteTempFile(var1);
      deleteTargetFile(var0);
   }

   public static void deleteTempFile(String var0) {
      if (var0 != null) {
         File var1 = new File(var0);
         if (var1.exists()) {
            var1.delete();
         }
      }

   }

   public static long findContentLength(int var0, FileDownloadConnection var1) {
      long var5 = convertContentLengthString(var1.getResponseHeaderField("Content-Length"));
      String var7 = var1.getResponseHeaderField("Transfer-Encoding");
      long var3 = var5;
      if (var5 < 0L) {
         boolean var2;
         if (var7 != null && var7.equals("chunked")) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (!var2) {
            if (!FileDownloadProperties.getImpl().httpLenient) {
               throw new FileDownloadGiveUpRetryException("can't know the size of the download file, and its Transfer-Encoding is not Chunked either.\nyou can ignore such exception by add http.lenient=true to the filedownloader.properties");
            }

            if (FileDownloadLog.NEED_LOG) {
               FileDownloadLog.d(FileDownloadUtils.class, "%d response header is not legal but HTTP lenient is true, so handle as the case of transfer encoding chunk", var0);
            }
         }

         var3 = -1L;
      }

      return var3;
   }

   public static long findContentLengthFromContentRange(FileDownloadConnection var0) {
      long var3 = parseContentLengthFromContentRange(getContentRangeHeader(var0));
      long var1 = var3;
      if (var3 < 0L) {
         var1 = -1L;
      }

      return var1;
   }

   public static String findEtag(int var0, FileDownloadConnection var1) {
      if (var1 != null) {
         String var2 = var1.getResponseHeaderField("Etag");
         if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.d(FileDownloadUtils.class, "etag find %s for task(%d)", var2, var0);
         }

         return var2;
      } else {
         throw new RuntimeException("connection is null when findEtag");
      }
   }

   static String findFileNameFromUrl(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         boolean var1;
         try {
            URL var2 = new URL(var0);
            var0 = var2.getPath();
            var0 = var0.substring(var0.lastIndexOf(47) + 1);
            var1 = var0.isEmpty();
         } catch (MalformedURLException var3) {
            return null;
         }

         if (var1) {
            return null;
         } else {
            return var0;
         }
      } else {
         return null;
      }
   }

   public static String findFilename(FileDownloadConnection var0, String var1) throws FileDownloadSecurityException {
      String var2 = parseContentDisposition(var0.getResponseHeaderField("Content-Disposition"));
      String var3 = var2;
      if (TextUtils.isEmpty(var2)) {
         var3 = findFileNameFromUrl(var1);
      }

      if (TextUtils.isEmpty(var3)) {
         var3 = generateFileName(var1);
      } else if (var3.contains("../")) {
         throw new FileDownloadSecurityException(formatString("The filename [%s] from the response is not allowable, because it contains '../', which can raise the directory traversal vulnerability", var3));
      }

      return var3;
   }

   public static long findInstanceLengthForTrial(FileDownloadConnection var0) {
      long var5 = findInstanceLengthFromContentRange(var0);
      long var3 = -1L;
      long var1 = var5;
      if (var5 < 0L) {
         FileDownloadLog.w(FileDownloadUtils.class, "don't get instance length fromContent-Range header");
         var1 = -1L;
      }

      if (var1 == 0L && FileDownloadProperties.getImpl().trialConnectionHeadMethod) {
         var1 = var3;
      }

      return var1;
   }

   public static long findInstanceLengthFromContentRange(FileDownloadConnection var0) {
      return parseContentRangeFoInstanceLength(getContentRangeHeader(var0));
   }

   public static String formatString(String var0, Object... var1) {
      return String.format(Locale.ENGLISH, var0, var1);
   }

   public static String generateFileName(String var0) {
      return md5(var0);
   }

   public static String generateFilePath(String var0, String var1) {
      if (var1 != null) {
         if (var0 != null) {
            return formatString("%s%s%s", var0, File.separator, var1);
         } else {
            throw new IllegalStateException("can't generate real path, the directory is null");
         }
      } else {
         throw new IllegalStateException("can't generate real path, the file name is null");
      }
   }

   public static int generateId(String var0, String var1) {
      return CustomComponentHolder.getImpl().getIdGeneratorInstance().generateId(var0, var1, false);
   }

   public static int generateId(String var0, String var1, boolean var2) {
      return CustomComponentHolder.getImpl().getIdGeneratorInstance().generateId(var0, var1, var2);
   }

   private static String getContentRangeHeader(FileDownloadConnection var0) {
      return var0.getResponseHeaderField("Content-Range");
   }

   public static File getConvertedMarkedFile(Context var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append(var0.getFilesDir().getAbsolutePath());
      var1.append(File.separator);
      var1.append("filedownloader");
      return new File(var1.toString(), ".old_file_converted");
   }

   public static String getDefaultSaveFilePath(String var0) {
      return generateFilePath(getDefaultSaveRootPath(), generateFileName(var0));
   }

   public static String getDefaultSaveRootPath() {
      if (!TextUtils.isEmpty(defaultSaveRootPath)) {
         return defaultSaveRootPath;
      } else {
         boolean var1 = false;
         boolean var0 = var1;
         if (FileDownloadHelper.getAppContext().getExternalCacheDir() != null) {
            var0 = var1;
            if (Environment.getExternalStorageState().equals("mounted")) {
               var0 = var1;
               if (Environment.getExternalStorageDirectory().getFreeSpace() > 0L) {
                  var0 = true;
               }
            }
         }

         return var0 ? FileDownloadHelper.getAppContext().getExternalCacheDir().getAbsolutePath() : FileDownloadHelper.getAppContext().getCacheDir().getAbsolutePath();
      }
   }

   public static long getFreeSpaceBytes(String var0) {
      StatFs var3 = new StatFs(var0);
      long var1;
      if (VERSION.SDK_INT >= 18) {
         var1 = var3.getAvailableBytes();
      } else {
         var1 = (long)var3.getAvailableBlocks() * (long)var3.getBlockSize();
      }

      return var1;
   }

   public static int getMinProgressStep() {
      return minProgressStep;
   }

   public static long getMinProgressTime() {
      return minProgressTime;
   }

   public static String getParent(String var0) {
      int var4 = var0.length();
      char var1 = File.separatorChar;
      int var2 = 2;
      byte var5;
      if (var1 == '\\' && var4 > 2 && var0.charAt(1) == ':') {
         var5 = 2;
      } else {
         var5 = 0;
      }

      int var3 = var0.lastIndexOf(File.separatorChar);
      if (var3 != -1 || var5 <= 0) {
         var2 = var3;
      }

      if (var2 != -1 && var0.charAt(var4 - 1) != File.separatorChar) {
         return var0.indexOf(File.separatorChar) == var2 && var0.charAt(var5) == File.separatorChar ? var0.substring(0, var2 + 1) : var0.substring(0, var2);
      } else {
         return null;
      }
   }

   public static String getStack() {
      return getStack(true);
   }

   public static String getStack(boolean var0) {
      return getStack((new Throwable()).getStackTrace(), var0);
   }

   public static String getStack(StackTraceElement[] var0, boolean var1) {
      if (var0 != null && var0.length >= 4) {
         StringBuilder var3 = new StringBuilder();

         for(int var2 = 3; var2 < var0.length; ++var2) {
            if (var0[var2].getClassName().contains("com.liulishuo.filedownloader")) {
               var3.append("[");
               var3.append(var0[var2].getClassName().substring(28));
               var3.append(":");
               var3.append(var0[var2].getMethodName());
               if (var1) {
                  var3.append("(");
                  var3.append(var0[var2].getLineNumber());
                  var3.append(")]");
               } else {
                  var3.append("]");
               }
            }
         }

         return var3.toString();
      } else {
         return "";
      }
   }

   public static String getTargetFilePath(String var0, boolean var1, String var2) {
      if (var0 == null) {
         return null;
      } else {
         String var3 = var0;
         if (var1) {
            if (var2 == null) {
               return null;
            }

            var3 = generateFilePath(var0, var2);
         }

         return var3;
      }
   }

   public static String getTempPath(String var0) {
      return formatString("%s.temp", var0);
   }

   public static String getThreadPoolName(String var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append("FileDownloader-");
      var1.append(var0);
      return var1.toString();
   }

   public static boolean isAcceptRange(int var0, FileDownloadConnection var1) {
      return var0 != 206 && var0 != 1 ? "bytes".equals(var1.getResponseHeaderField("Accept-Ranges")) : true;
   }

   private static boolean isAppOnForeground(Context var0) {
      ActivityManager var1 = (ActivityManager)var0.getApplicationContext().getSystemService("activity");
      if (var1 == null) {
         return false;
      } else {
         List var4 = var1.getRunningAppProcesses();
         if (var4 == null) {
            return false;
         } else {
            PowerManager var2 = (PowerManager)var0.getSystemService("power");
            if (var2 == null) {
               return false;
            } else {
               if (VERSION.SDK_INT > 19) {
                  if (!var2.isInteractive()) {
                     return false;
                  }
               } else if (!var2.isScreenOn()) {
                  return false;
               }

               String var3 = var0.getApplicationContext().getPackageName();
               Iterator var5 = var4.iterator();

               ActivityManager.RunningAppProcessInfo var6;
               do {
                  if (!var5.hasNext()) {
                     return false;
                  }

                  var6 = (ActivityManager.RunningAppProcessInfo)var5.next();
               } while(!var6.processName.equals(var3) || var6.importance != 100);

               return true;
            }
         }
      }
   }

   public static boolean isBreakpointAvailable(int var0, FileDownloadModel var1) {
      return isBreakpointAvailable(var0, var1, (Boolean)null);
   }

   public static boolean isBreakpointAvailable(int var0, FileDownloadModel var1, Boolean var2) {
      Class var3 = FileDownloadUtils.class;
      if (var1 == null) {
         if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.d(var3, "can't continue %d model == null", var0);
         }

         return false;
      } else if (var1.getTempFilePath() == null) {
         if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.d(var3, "can't continue %d temp path == null", var0);
         }

         return false;
      } else {
         return isBreakpointAvailable(var0, var1, var1.getTempFilePath(), var2);
      }
   }

   public static boolean isBreakpointAvailable(int var0, FileDownloadModel var1, String var2, Boolean var3) {
      Class var14 = FileDownloadUtils.class;
      boolean var11 = false;
      boolean var10;
      if (var2 == null) {
         var10 = var11;
         if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.d(var14, "can't continue %d path = null", var0);
            var10 = var11;
         }
      } else {
         File var15 = new File(var2);
         boolean var12 = var15.exists();
         boolean var13 = var15.isDirectory();
         if (var12 && !var13) {
            long var4 = var15.length();
            long var8 = var1.getSoFar();
            if (var1.getConnectionCount() <= 1 && var8 == 0L) {
               var10 = var11;
               if (FileDownloadLog.NEED_LOG) {
                  FileDownloadLog.d(var14, "can't continue %d the downloaded-record is zero.", var0);
                  var10 = var11;
               }
            } else {
               long var6 = var1.getTotal();
               if (var4 < var8 || var6 != -1L && (var4 > var6 || var8 >= var6)) {
                  var10 = var11;
                  if (FileDownloadLog.NEED_LOG) {
                     FileDownloadLog.d(var14, "can't continue %d dirty data fileLength[%d] sofar[%d] total[%d]", var0, var4, var8, var6);
                     var10 = var11;
                  }
               } else if (var3 != null && !var3 && var6 == var4) {
                  var10 = var11;
                  if (FileDownloadLog.NEED_LOG) {
                     FileDownloadLog.d(var14, "can't continue %d, because of the output stream doesn't support seek, but the task has already pre-allocated, so we only can download it from the very beginning.", var0);
                     var10 = var11;
                  }
               } else {
                  var10 = true;
               }
            }
         } else {
            var10 = var11;
            if (FileDownloadLog.NEED_LOG) {
               FileDownloadLog.d(var14, "can't continue %d file not suit, exists[%B], directory[%B]", var0, var12, var13);
               var10 = var11;
            }
         }
      }

      return var10;
   }

   public static boolean isDownloaderProcess(Context var0) {
      Class var4 = FileDownloadUtils.class;
      Boolean var5 = isDownloaderProcess;
      if (var5 != null) {
         return var5;
      } else {
         boolean var2 = FileDownloadProperties.getImpl().processNonSeparate;
         boolean var3 = false;
         if (var2) {
            var2 = true;
         } else {
            int var1 = Process.myPid();
            ActivityManager var6 = (ActivityManager)var0.getSystemService("activity");
            if (var6 == null) {
               FileDownloadLog.w(var4, "fail to get the activity manager!");
               return false;
            }

            List var7 = var6.getRunningAppProcesses();
            if (var7 == null || var7.isEmpty()) {
               FileDownloadLog.w(var4, "The running app process info list from ActivityManager is null or empty, maybe current App is not running.");
               return false;
            }

            Iterator var10 = var7.iterator();

            while(true) {
               var2 = var3;
               if (!var10.hasNext()) {
                  break;
               }

               ActivityManager.RunningAppProcessInfo var8 = (ActivityManager.RunningAppProcessInfo)var10.next();
               if (var8.pid == var1) {
                  var2 = var8.processName.endsWith(":filedownloader");
                  break;
               }
            }
         }

         Boolean var9 = var2;
         isDownloaderProcess = var9;
         return var9;
      }
   }

   public static boolean isFilenameConverted(Context var0) {
      if (filenameConverted == null) {
         filenameConverted = getConvertedMarkedFile(var0).exists();
      }

      return filenameConverted;
   }

   public static boolean isFilenameValid(String var0) {
      return true;
   }

   public static boolean isNeedSync(long var0, long var2) {
      boolean var4;
      if (var0 > (long)getMinProgressStep() && var2 > getMinProgressTime()) {
         var4 = true;
      } else {
         var4 = false;
      }

      return var4;
   }

   public static boolean isNetworkNotOnWifiType() {
      ConnectivityManager var1 = (ConnectivityManager)FileDownloadHelper.getAppContext().getSystemService("connectivity");
      boolean var0 = false;
      if (var1 == null) {
         FileDownloadLog.w(FileDownloadUtils.class, "failed to get connectivity manager!");
         return true;
      } else {
         NetworkInfo var2 = var1.getActiveNetworkInfo();
         if (var2 == null || var2.getType() != 1) {
            var0 = true;
         }

         return var0;
      }
   }

   public static void markConverted(Context var0) {
      File var2 = getConvertedMarkedFile(var0);

      try {
         var2.getParentFile().mkdirs();
         var2.createNewFile();
      } catch (IOException var1) {
         var1.printStackTrace();
      }

   }

   public static String md5(String var0) {
      byte[] var4;
      try {
         var4 = MessageDigest.getInstance("MD5").digest(var0.getBytes("UTF-8"));
      } catch (NoSuchAlgorithmException var5) {
         throw new RuntimeException("Huh, MD5 should be supported?", var5);
      } catch (UnsupportedEncodingException var6) {
         throw new RuntimeException("Huh, UTF-8 should be supported?", var6);
      }

      StringBuilder var7 = new StringBuilder(var4.length * 2);
      int var2 = var4.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         int var3 = var4[var1] & 255;
         if (var3 < 16) {
            var7.append("0");
         }

         var7.append(Integer.toHexString(var3));
      }

      return var7.toString();
   }

   public static boolean needMakeServiceForeground(Context var0) {
      boolean var1;
      if (VERSION.SDK_INT >= 26 && !isAppOnForeground(var0)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static String parseContentDisposition(String var0) {
      if (var0 == null) {
         return null;
      } else {
         try {
            Matcher var1 = CONTENT_DISPOSITION_WITH_ASTERISK_PATTERN.matcher(var0);
            if (var1.find()) {
               var0 = var1.group(1);
               return URLDecoder.decode(var1.group(2), var0);
            }

            Matcher var3 = CONTENT_DISPOSITION_WITHOUT_ASTERISK_PATTERN.matcher(var0);
            if (var3.find()) {
               var0 = var3.group(1);
               return var0;
            }
         } catch (UnsupportedEncodingException | IllegalStateException var2) {
         }

         return null;
      }
   }

   public static long parseContentLengthFromContentRange(String var0) {
      if (var0 != null && var0.length() != 0) {
         try {
            Matcher var6 = Pattern.compile("bytes (\\d+)-(\\d+)/\\d+").matcher(var0);
            if (var6.find()) {
               long var3 = Long.parseLong(var6.group(1));
               long var1 = Long.parseLong(var6.group(2));
               return var1 - var3 + 1L;
            }
         } catch (Exception var5) {
            FileDownloadLog.e(FileDownloadUtils.class, var5, "parse content length from content range error");
         }
      }

      return -1L;
   }

   public static long parseContentRangeFoInstanceLength(String var0) {
      if (var0 == null) {
         return -1L;
      } else {
         String[] var3 = var0.split("/");
         if (var3.length >= 2) {
            try {
               long var1 = Long.parseLong(var3[1]);
               return var1;
            } catch (NumberFormatException var4) {
               FileDownloadLog.w(FileDownloadUtils.class, "parse instance length failed with %s", var0);
            }
         }

         return -1L;
      }
   }

   public static void setDefaultSaveRootPath(String var0) {
      defaultSaveRootPath = var0;
   }

   public static void setMinProgressStep(int var0) throws IllegalAccessException {
      if (isDownloaderProcess(FileDownloadHelper.getAppContext())) {
         minProgressStep = var0;
      } else {
         throw new IllegalAccessException("This value is used in the :filedownloader process, so set this value in your process is without effect. You can add 'process.non-separate=true' in 'filedownloader.properties' to share the main process to FileDownloadService. Or you can configure this value in 'filedownloader.properties' by 'download.min-progress-step'.");
      }
   }

   public static void setMinProgressTime(long var0) throws IllegalAccessException {
      if (isDownloaderProcess(FileDownloadHelper.getAppContext())) {
         minProgressTime = var0;
      } else {
         throw new IllegalAccessException("This value is used in the :filedownloader process, so set this value in your process is without effect. You can add 'process.non-separate=true' in 'filedownloader.properties' to share the main process to FileDownloadService. Or you can configure this value in 'filedownloader.properties' by 'download.min-progress-time'.");
      }
   }
}
