package com.alibaba.sdk.android.oss.common;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import com.alibaba.sdk.android.oss.ClientConfiguration;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;

public class OSSLogToFileUtils {
   private static final String LOG_DIR_NAME = "OSSLog";
   private static long LOG_MAX_SIZE = 5242880L;
   private static OSSLogToFileUtils instance;
   private static LogThreadPoolManager logService = LogThreadPoolManager.newInstance();
   private static Context sContext;
   private static File sLogFile;
   private static SimpleDateFormat sLogSDF = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
   private boolean useSdCard = true;

   private OSSLogToFileUtils() {
   }

   private String getFunctionInfo(StackTraceElement[] var1) {
      String var3;
      if (var1 == null) {
         StringBuilder var2 = new StringBuilder();
         var2.append("[");
         var2.append(sLogSDF.format(new Date()));
         var2.append("]");
         var3 = var2.toString();
      } else {
         var3 = null;
      }

      return var3;
   }

   public static OSSLogToFileUtils getInstance() {
      if (instance == null) {
         Class var0 = OSSLogToFileUtils.class;
         synchronized(var0){}

         Throwable var10000;
         boolean var10001;
         label144: {
            try {
               if (instance == null) {
                  OSSLogToFileUtils var1 = new OSSLogToFileUtils();
                  instance = var1;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label144;
            }

            label141:
            try {
               return instance;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               break label141;
            }
         }

         while(true) {
            Throwable var14 = var10000;

            try {
               throw var14;
            } catch (Throwable var11) {
               var10000 = var11;
               var10001 = false;
               continue;
            }
         }
      } else {
         return instance;
      }
   }

   public static long getLocalLogFileSize() {
      return getLogFileSize(sLogFile);
   }

   private File getLogFile() {
      boolean var3 = this.useSdCard;
      boolean var2 = true;
      boolean var1 = true;
      StringBuilder var4;
      File var6;
      if (var3 && Environment.getExternalStorageState().equals("mounted")) {
         if (this.readSDCardSpace() <= LOG_MAX_SIZE / 1024L) {
            var1 = false;
         }

         var4 = new StringBuilder();
         var4.append(Environment.getExternalStorageDirectory().getPath());
         var4.append(File.separator);
         var4.append("OSSLog");
         var6 = new File(var4.toString());
      } else {
         if (this.readSystemSpace() > LOG_MAX_SIZE / 1024L) {
            var1 = var2;
         } else {
            var1 = false;
         }

         var4 = new StringBuilder();
         var4.append(sContext.getFilesDir().getPath());
         var4.append(File.separator);
         var4.append("OSSLog");
         var6 = new File(var4.toString());
      }

      File var5 = null;
      if (var1) {
         if (!var6.exists()) {
            var6.mkdirs();
         }

         StringBuilder var7 = new StringBuilder();
         var7.append(var6.getPath());
         var7.append("/logs.csv");
         var6 = new File(var7.toString());
         var5 = var6;
         if (!var6.exists()) {
            this.createNewFile(var6);
            var5 = var6;
         }
      }

      return var5;
   }

   public static long getLogFileSize(File var0) {
      long var1;
      if (var0 != null && var0.exists()) {
         var1 = var0.length();
      } else {
         var1 = 0L;
      }

      return var1;
   }

   public static void init(Context var0, ClientConfiguration var1) {
      OSSLog.logDebug("init ...", false);
      if (var1 != null) {
         LOG_MAX_SIZE = var1.getMaxLogSize();
      }

      if (sContext != null && instance != null) {
         File var2 = sLogFile;
         if (var2 != null && var2.exists()) {
            OSSLog.logDebug("LogToFileUtils has been init ...", false);
            return;
         }
      }

      sContext = var0.getApplicationContext();
      instance = getInstance();
      logService.addExecuteTask(new Runnable() {
         public void run() {
            OSSLogToFileUtils.sLogFile = OSSLogToFileUtils.instance.getLogFile();
            if (OSSLogToFileUtils.sLogFile != null) {
               StringBuilder var3 = new StringBuilder();
               var3.append("LogFilePath is: ");
               var3.append(OSSLogToFileUtils.sLogFile.getPath());
               OSSLog.logInfo(var3.toString(), false);
               long var1 = OSSLogToFileUtils.getLogFileSize(OSSLogToFileUtils.sLogFile);
               if (OSSLogToFileUtils.LOG_MAX_SIZE < var1) {
                  OSSLog.logInfo("init reset log file", false);
                  OSSLogToFileUtils.instance.resetLogFile();
               }
            }

         }
      });
   }

   private long readSDCardSpace() {
      long var1;
      if ("mounted".equals(Environment.getExternalStorageState())) {
         StatFs var3 = new StatFs(Environment.getExternalStorageDirectory().getPath());
         var1 = (long)var3.getBlockSize();
         var1 = (long)var3.getAvailableBlocks() * var1;
      } else {
         var1 = 0L;
      }

      StringBuilder var4 = new StringBuilder();
      var4.append("sd卡存储空间:");
      var4.append(String.valueOf(var1));
      var4.append("kb");
      OSSLog.logDebug(var4.toString(), false);
      return var1;
   }

   private long readSystemSpace() {
      StatFs var3 = new StatFs(Environment.getRootDirectory().getPath());
      long var1 = (long)var3.getBlockSize();
      var1 = (long)var3.getAvailableBlocks() * var1 / 1024L;
      StringBuilder var4 = new StringBuilder();
      var4.append("内部存储空间:");
      var4.append(String.valueOf(var1));
      var4.append("kb");
      OSSLog.logDebug(var4.toString(), false);
      return var1;
   }

   public static void reset() {
      sContext = null;
      instance = null;
      sLogFile = null;
   }

   public void createNewFile(File var1) {
      try {
         var1.createNewFile();
      } catch (Exception var3) {
         StringBuilder var4 = new StringBuilder();
         var4.append("Create log file failure !!! ");
         var4.append(var3.toString());
         OSSLog.logError(var4.toString(), false);
      }

   }

   public void deleteLogFile() {
      StringBuilder var1 = new StringBuilder();
      var1.append(sLogFile.getParent());
      var1.append("/logs.csv");
      File var2 = new File(var1.toString());
      if (var2.exists()) {
         OSSLog.logDebug("delete Log File ... ", false);
         var2.delete();
      }

   }

   public void deleteLogFileDir() {
      this.deleteLogFile();
      StringBuilder var1 = new StringBuilder();
      var1.append(Environment.getExternalStorageDirectory().getPath());
      var1.append(File.separator);
      var1.append("OSSLog");
      File var2 = new File(var1.toString());
      if (var2.exists()) {
         OSSLog.logDebug("delete Log FileDir ... ", false);
         var2.delete();
      }

   }

   public void resetLogFile() {
      OSSLog.logDebug("Reset Log File ... ", false);
      if (!sLogFile.getParentFile().exists()) {
         OSSLog.logDebug("Reset Log make File dir ... ", false);
         sLogFile.getParentFile().mkdir();
      }

      StringBuilder var1 = new StringBuilder();
      var1.append(sLogFile.getParent());
      var1.append("/logs.csv");
      File var2 = new File(var1.toString());
      if (var2.exists()) {
         var2.delete();
      }

      this.createNewFile(var2);
   }

   public void setUseSdCard(boolean var1) {
      this.useSdCard = var1;
   }

   public void write(Object var1) {
      synchronized(this){}

      Throwable var10000;
      label197: {
         boolean var10001;
         File var2;
         try {
            if (!OSSLog.isEnableLog()) {
               return;
            }

            if (sContext == null || instance == null) {
               return;
            }

            var2 = sLogFile;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label197;
         }

         if (var2 == null) {
            return;
         }

         try {
            if (!var2.exists()) {
               this.resetLogFile();
            }
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label197;
         }

         try {
            WriteCall var16 = new WriteCall(var1);
            logService.addExecuteTask(var16);
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            break label197;
         }

         return;
      }

      Throwable var15 = var10000;
      throw var15;
   }

   private static class WriteCall implements Runnable {
      private Object mStr;

      public WriteCall(Object var1) {
         this.mStr = var1;
      }

      private PrintWriter printEx(PrintWriter var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("crash_time：");
         var2.append(OSSLogToFileUtils.sLogSDF.format(new Date()));
         var1.println(var2.toString());
         ((Throwable)this.mStr).printStackTrace(var1);
         return var1;
      }

      public void run() {
         if (OSSLogToFileUtils.sLogFile != null) {
            OSSLogToFileUtils.getInstance();
            if (OSSLogToFileUtils.getLogFileSize(OSSLogToFileUtils.sLogFile) > OSSLogToFileUtils.LOG_MAX_SIZE) {
               OSSLogToFileUtils.getInstance().resetLogFile();
            }

            IOException var10000;
            label42: {
               PrintWriter var1;
               boolean var10001;
               label34: {
                  try {
                     FileWriter var2 = new FileWriter(OSSLogToFileUtils.sLogFile, true);
                     var1 = new PrintWriter(var2, true);
                     if (this.mStr instanceof Throwable) {
                        this.printEx(var1);
                        break label34;
                     }
                  } catch (IOException var5) {
                     var10000 = var5;
                     var10001 = false;
                     break label42;
                  }

                  try {
                     StringBuilder var7 = new StringBuilder();
                     var7.append(OSSLogToFileUtils.getInstance().getFunctionInfo((StackTraceElement[])null));
                     var7.append(" - ");
                     var7.append(this.mStr.toString());
                     var1.println(var7.toString());
                  } catch (IOException var4) {
                     var10000 = var4;
                     var10001 = false;
                     break label42;
                  }
               }

               try {
                  var1.println("------>end of log");
                  var1.println();
                  var1.close();
                  return;
               } catch (IOException var3) {
                  var10000 = var3;
                  var10001 = false;
               }
            }

            IOException var6 = var10000;
            var6.printStackTrace();
         }

      }
   }
}
