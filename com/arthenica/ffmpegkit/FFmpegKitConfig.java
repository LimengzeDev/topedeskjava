package com.arthenica.ffmpegkit;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.os.Build.VERSION;
import android.util.SparseArray;
import com.arthenica.smartexception.java.Exceptions;
import java.io.File;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

public class FFmpegKitConfig {
   static final String FFMPEG_KIT_NAMED_PIPE_PREFIX = "fk_pipe_";
   static final String TAG = "ffmpeg-kit";
   private static Level activeLogLevel;
   private static int asyncConcurrencyLimit;
   private static ExecutorService asyncExecutorService;
   private static FFmpegSessionCompleteCallback globalFFmpegSessionCompleteCallback;
   private static FFprobeSessionCompleteCallback globalFFprobeSessionCompleteCallback;
   private static LogCallback globalLogCallback;
   private static LogRedirectionStrategy globalLogRedirectionStrategy;
   private static MediaInformationSessionCompleteCallback globalMediaInformationSessionCompleteCallback;
   private static StatisticsCallback globalStatisticsCallback;
   private static final SparseArray<SAFProtocolUrl> safFileDescriptorMap;
   private static final SparseArray<SAFProtocolUrl> safIdMap;
   private static final List<Session> sessionHistoryList;
   private static final Object sessionHistoryLock;
   private static final Map<Long, Session> sessionHistoryMap;
   private static int sessionHistorySize;
   private static final AtomicInteger uniqueIdGenerator;

   static {
      Exceptions.registerRootPackage("com.arthenica");
      android.util.Log.i("ffmpeg-kit", "Loading ffmpeg-kit.");
      NativeLoader.loadFFmpegKit(NativeLoader.loadFFmpeg());
      uniqueIdGenerator = new AtomicInteger(1);
      activeLogLevel = Level.from(NativeLoader.loadLogLevel());
      asyncConcurrencyLimit = 10;
      asyncExecutorService = Executors.newFixedThreadPool(10);
      sessionHistorySize = 10;
      sessionHistoryMap = new LinkedHashMap<Long, Session>() {
         protected boolean removeEldestEntry(Map.Entry<Long, Session> var1) {
            boolean var2;
            if (this.size() > FFmpegKitConfig.sessionHistorySize) {
               var2 = true;
            } else {
               var2 = false;
            }

            return var2;
         }
      };
      sessionHistoryList = new LinkedList();
      sessionHistoryLock = new Object();
      globalLogCallback = null;
      globalStatisticsCallback = null;
      globalFFmpegSessionCompleteCallback = null;
      globalFFprobeSessionCompleteCallback = null;
      globalMediaInformationSessionCompleteCallback = null;
      safIdMap = new SparseArray();
      safFileDescriptorMap = new SparseArray();
      globalLogRedirectionStrategy = LogRedirectionStrategy.PRINT_LOGS_WHEN_NO_CALLBACKS_DEFINED;
      android.util.Log.i("ffmpeg-kit", String.format("Loaded ffmpeg-kit-%s-%s-%s-%s.", NativeLoader.loadPackageName(), NativeLoader.loadAbi(), NativeLoader.loadVersion(), NativeLoader.loadBuildDate()));
   }

   private FFmpegKitConfig() {
   }

   static void addSession(Session var0) {
      Object var1 = sessionHistoryLock;
      synchronized(var1){}

      Throwable var10000;
      boolean var10001;
      label122: {
         try {
            Map var2 = sessionHistoryMap;
            if (!var2.containsKey(var0.getSessionId())) {
               var2.put(var0.getSessionId(), var0);
               sessionHistoryList.add(var0);
               deleteExpiredSessions();
            }
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label122;
         }

         label119:
         try {
            return;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label119;
         }
      }

      while(true) {
         Throwable var15 = var10000;

         try {
            throw var15;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            continue;
         }
      }
   }

   public static String argumentsToString(String[] var0) {
      if (var0 == null) {
         return "null";
      } else {
         StringBuilder var2 = new StringBuilder();

         for(int var1 = 0; var1 < var0.length; ++var1) {
            if (var1 > 0) {
               var2.append(" ");
            }

            var2.append(var0[var1]);
         }

         return var2.toString();
      }
   }

   public static void asyncFFmpegExecute(FFmpegSession var0) {
      AsyncFFmpegExecuteTask var1 = new AsyncFFmpegExecuteTask(var0);
      var0.setFuture(asyncExecutorService.submit(var1));
   }

   public static void asyncFFmpegExecute(FFmpegSession var0, ExecutorService var1) {
      var0.setFuture(var1.submit(new AsyncFFmpegExecuteTask(var0)));
   }

   public static void asyncFFprobeExecute(FFprobeSession var0) {
      AsyncFFprobeExecuteTask var1 = new AsyncFFprobeExecuteTask(var0);
      var0.setFuture(asyncExecutorService.submit(var1));
   }

   public static void asyncFFprobeExecute(FFprobeSession var0, ExecutorService var1) {
      var0.setFuture(var1.submit(new AsyncFFprobeExecuteTask(var0)));
   }

   public static void asyncGetMediaInformationExecute(MediaInformationSession var0, int var1) {
      AsyncGetMediaInformationTask var2 = new AsyncGetMediaInformationTask(var0, var1);
      var0.setFuture(asyncExecutorService.submit(var2));
   }

   public static void asyncGetMediaInformationExecute(MediaInformationSession var0, ExecutorService var1, int var2) {
      var0.setFuture(var1.submit(new AsyncGetMediaInformationTask(var0, var2)));
   }

   public static void clearSessions() {
      // $FF: Couldn't be decompiled
   }

   public static void closeFFmpegPipe(String var0) {
      File var1 = new File(var0);
      if (var1.exists()) {
         var1.delete();
      }

   }

   private static void deleteExpiredSessions() {
      while(true) {
         List var0 = sessionHistoryList;
         if (var0.size() <= sessionHistorySize) {
            return;
         }

         boolean var10001;
         Session var3;
         try {
            var3 = (Session)var0.remove(0);
         } catch (IndexOutOfBoundsException var2) {
            var10001 = false;
            continue;
         }

         if (var3 != null) {
            try {
               sessionHistoryMap.remove(var3.getSessionId());
            } catch (IndexOutOfBoundsException var1) {
               var10001 = false;
            }
         }
      }
   }

   private static native void disableNativeRedirection();

   public static void disableRedirection() {
      disableNativeRedirection();
   }

   public static void enableFFmpegSessionCompleteCallback(FFmpegSessionCompleteCallback var0) {
      globalFFmpegSessionCompleteCallback = var0;
   }

   public static void enableFFprobeSessionCompleteCallback(FFprobeSessionCompleteCallback var0) {
      globalFFprobeSessionCompleteCallback = var0;
   }

   public static void enableLogCallback(LogCallback var0) {
      globalLogCallback = var0;
   }

   public static void enableMediaInformationSessionCompleteCallback(MediaInformationSessionCompleteCallback var0) {
      globalMediaInformationSessionCompleteCallback = var0;
   }

   private static native void enableNativeRedirection();

   public static void enableRedirection() {
      enableNativeRedirection();
   }

   public static void enableStatisticsCallback(StatisticsCallback var0) {
      globalStatisticsCallback = var0;
   }

   static String extractExtensionFromSafDisplayName(String var0) {
      String var1;
      if (var0.lastIndexOf(".") >= 0) {
         var1 = var0.substring(var0.lastIndexOf("."));
      } else {
         var1 = var0;
      }

      try {
         StringTokenizer var2 = new StringTokenizer(var1, " .");
         var1 = var2.nextToken();
         return var1;
      } catch (Exception var3) {
         android.util.Log.w("ffmpeg-kit", String.format("Failed to extract extension from saf display name: %s.%s", var0, Exceptions.getStackTraceString(var3)));
         return "raw";
      }
   }

   public static void ffmpegExecute(FFmpegSession var0) {
      var0.startRunning();

      try {
         int var1 = nativeFFmpegExecute(var0.getSessionId(), var0.getArguments());
         ReturnCode var2 = new ReturnCode(var1);
         var0.complete(var2);
      } catch (Exception var3) {
         var0.fail(var3);
         android.util.Log.w("ffmpeg-kit", String.format("FFmpeg execute failed: %s.%s", argumentsToString(var0.getArguments()), Exceptions.getStackTraceString(var3)));
      }

   }

   public static void ffprobeExecute(FFprobeSession var0) {
      var0.startRunning();

      try {
         int var1 = nativeFFprobeExecute(var0.getSessionId(), var0.getArguments());
         ReturnCode var2 = new ReturnCode(var1);
         var0.complete(var2);
      } catch (Exception var3) {
         var0.fail(var3);
         android.util.Log.w("ffmpeg-kit", String.format("FFprobe execute failed: %s.%s", argumentsToString(var0.getArguments()), Exceptions.getStackTraceString(var3)));
      }

   }

   public static int getAsyncConcurrencyLimit() {
      return asyncConcurrencyLimit;
   }

   public static String getBuildDate() {
      return getNativeBuildDate();
   }

   public static FFmpegSessionCompleteCallback getFFmpegSessionCompleteCallback() {
      return globalFFmpegSessionCompleteCallback;
   }

   public static List<FFmpegSession> getFFmpegSessions() {
      LinkedList var2 = new LinkedList();
      Object var0 = sessionHistoryLock;
      synchronized(var0){}

      Throwable var10000;
      boolean var10001;
      label221: {
         Iterator var3;
         try {
            var3 = sessionHistoryList.iterator();
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            break label221;
         }

         while(true) {
            try {
               while(var3.hasNext()) {
                  Session var1 = (Session)var3.next();
                  if (var1.isFFmpeg()) {
                     var2.add((FFmpegSession)var1);
                  }
               }
            } catch (Throwable var23) {
               var10000 = var23;
               var10001 = false;
               break;
            }

            try {
               return var2;
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               break;
            }
         }
      }

      while(true) {
         Throwable var24 = var10000;

         try {
            throw var24;
         } catch (Throwable var20) {
            var10000 = var20;
            var10001 = false;
            continue;
         }
      }
   }

   public static String getFFmpegVersion() {
      return getNativeFFmpegVersion();
   }

   public static FFprobeSessionCompleteCallback getFFprobeSessionCompleteCallback() {
      return globalFFprobeSessionCompleteCallback;
   }

   public static List<FFprobeSession> getFFprobeSessions() {
      LinkedList var3 = new LinkedList();
      Object var0 = sessionHistoryLock;
      synchronized(var0){}

      Throwable var10000;
      boolean var10001;
      label221: {
         Iterator var1;
         try {
            var1 = sessionHistoryList.iterator();
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            break label221;
         }

         while(true) {
            try {
               while(var1.hasNext()) {
                  Session var2 = (Session)var1.next();
                  if (var2.isFFprobe()) {
                     var3.add((FFprobeSession)var2);
                  }
               }
            } catch (Throwable var23) {
               var10000 = var23;
               var10001 = false;
               break;
            }

            try {
               return var3;
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               break;
            }
         }
      }

      while(true) {
         Throwable var24 = var10000;

         try {
            throw var24;
         } catch (Throwable var20) {
            var10000 = var20;
            var10001 = false;
            continue;
         }
      }
   }

   public static Session getLastCompletedSession() {
      Object var1 = sessionHistoryLock;
      synchronized(var1){}

      Throwable var10000;
      boolean var10001;
      label213: {
         int var0;
         try {
            var0 = sessionHistoryList.size() - 1;
         } catch (Throwable var21) {
            var10000 = var21;
            var10001 = false;
            break label213;
         }

         while(true) {
            if (var0 < 0) {
               try {
                  return null;
               } catch (Throwable var20) {
                  var10000 = var20;
                  var10001 = false;
                  break;
               }
            }

            try {
               Session var2 = (Session)sessionHistoryList.get(var0);
               if (var2.getState() == SessionState.COMPLETED) {
                  return var2;
               }
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break;
            }

            --var0;
         }
      }

      while(true) {
         Throwable var23 = var10000;

         try {
            throw var23;
         } catch (Throwable var19) {
            var10000 = var19;
            var10001 = false;
            continue;
         }
      }
   }

   public static Session getLastSession() {
      Object var0 = sessionHistoryLock;
      synchronized(var0){}

      Throwable var10000;
      boolean var10001;
      label123: {
         try {
            List var1 = sessionHistoryList;
            if (var1.size() > 0) {
               Session var15 = (Session)var1.get(var1.size() - 1);
               return var15;
            }
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label123;
         }

         label117:
         try {
            return null;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            break label117;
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
   }

   public static Level getLogLevel() {
      return activeLogLevel;
   }

   public static LogRedirectionStrategy getLogRedirectionStrategy() {
      return globalLogRedirectionStrategy;
   }

   public static void getMediaInformationExecute(MediaInformationSession var0, int var1) {
      var0.startRunning();

      Exception var10000;
      label45: {
         int var2;
         List var4;
         StringBuilder var9;
         boolean var10001;
         try {
            var2 = nativeFFprobeExecute(var0.getSessionId(), var0.getArguments());
            ReturnCode var3 = new ReturnCode(var2);
            var0.complete(var3);
            if (!var3.isValueSuccess()) {
               return;
            }

            var4 = var0.getAllLogs(var1);
            var9 = new StringBuilder();
            var2 = var4.size();
         } catch (Exception var8) {
            var10000 = var8;
            var10001 = false;
            break label45;
         }

         var1 = 0;

         while(true) {
            if (var1 >= var2) {
               try {
                  var0.setMediaInformation(MediaInformationJsonParser.fromWithError(var9.toString()));
                  return;
               } catch (Exception var6) {
                  var10000 = var6;
                  var10001 = false;
                  break;
               }
            }

            try {
               Log var5 = (Log)var4.get(var1);
               if (var5.getLevel() == Level.AV_LOG_STDERR) {
                  var9.append(var5.getMessage());
               }
            } catch (Exception var7) {
               var10000 = var7;
               var10001 = false;
               break;
            }

            ++var1;
         }
      }

      Exception var10 = var10000;
      var0.fail(var10);
      android.util.Log.w("ffmpeg-kit", String.format("Get media information execute failed: %s.%s", argumentsToString(var0.getArguments()), Exceptions.getStackTraceString(var10)));
   }

   public static MediaInformationSessionCompleteCallback getMediaInformationSessionCompleteCallback() {
      return globalMediaInformationSessionCompleteCallback;
   }

   public static List<MediaInformationSession> getMediaInformationSessions() {
      LinkedList var2 = new LinkedList();
      Object var0 = sessionHistoryLock;
      synchronized(var0){}

      Throwable var10000;
      boolean var10001;
      label221: {
         Iterator var3;
         try {
            var3 = sessionHistoryList.iterator();
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            break label221;
         }

         while(true) {
            try {
               while(var3.hasNext()) {
                  Session var1 = (Session)var3.next();
                  if (var1.isMediaInformation()) {
                     var2.add((MediaInformationSession)var1);
                  }
               }
            } catch (Throwable var23) {
               var10000 = var23;
               var10001 = false;
               break;
            }

            try {
               return var2;
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               break;
            }
         }
      }

      while(true) {
         Throwable var24 = var10000;

         try {
            throw var24;
         } catch (Throwable var20) {
            var10000 = var20;
            var10001 = false;
            continue;
         }
      }
   }

   private static native String getNativeBuildDate();

   private static native String getNativeFFmpegVersion();

   static native int getNativeLogLevel();

   private static native String getNativeVersion();

   public static String getSafParameter(Context var0, Uri var1, String var2) {
      if (VERSION.SDK_INT < 19) {
         android.util.Log.i("ffmpeg-kit", String.format("getSafParameter is not supported on API Level %d", VERSION.SDK_INT));
         return "";
      } else {
         String var4;
         label375: {
            Throwable var10000;
            Throwable var48;
            label380: {
               Cursor var5;
               boolean var10001;
               try {
                  var5 = var0.getContentResolver().query(var1, (String[])null, (String)null, (String[])null, (String)null);
               } catch (Throwable var47) {
                  var10000 = var47;
                  var10001 = false;
                  break label380;
               }

               label370: {
                  if (var5 != null) {
                     try {
                        if (var5.moveToFirst()) {
                           var4 = var5.getString(var5.getColumnIndex("_display_name"));
                           break label370;
                        }
                     } catch (Throwable var46) {
                        var48 = var46;
                        if (var5 != null) {
                           try {
                              var5.close();
                           } catch (Throwable var44) {
                              Throwable var50 = var44;

                              label356:
                              try {
                                 var48.addSuppressed(var50);
                                 break label356;
                              } catch (Throwable var43) {
                                 var10000 = var43;
                                 var10001 = false;
                                 break label380;
                              }
                           }
                        }

                        try {
                           throw var48;
                        } catch (Throwable var42) {
                           var10000 = var42;
                           var10001 = false;
                           break label380;
                        }
                     }
                  }

                  var4 = "unknown";
               }

               if (var5 == null) {
                  break label375;
               }

               label363:
               try {
                  var5.close();
                  break label375;
               } catch (Throwable var45) {
                  var10000 = var45;
                  var10001 = false;
                  break label363;
               }
            }

            var48 = var10000;
            android.util.Log.e("ffmpeg-kit", String.format("Failed to get %s column for %s.%s", "_display_name", var1.toString(), Exceptions.getStackTraceString(var48)));
            throw var48;
         }

         int var3 = uniqueIdGenerator.getAndIncrement();
         safIdMap.put(var3, new SAFProtocolUrl(var3, var1, var2, var0.getContentResolver()));
         StringBuilder var49 = new StringBuilder();
         var49.append("saf:");
         var49.append(var3);
         var49.append(".");
         var49.append(extractExtensionFromSafDisplayName(var4));
         return var49.toString();
      }
   }

   public static String getSafParameterForRead(Context var0, Uri var1) {
      return getSafParameter(var0, var1, "r");
   }

   public static String getSafParameterForWrite(Context var0, Uri var1) {
      return getSafParameter(var0, var1, "w");
   }

   public static Session getSession(long param0) {
      // $FF: Couldn't be decompiled
   }

   public static int getSessionHistorySize() {
      return sessionHistorySize;
   }

   public static List<Session> getSessions() {
      // $FF: Couldn't be decompiled
   }

   public static List<Session> getSessionsByState(SessionState var0) {
      LinkedList var4 = new LinkedList();
      Object var1 = sessionHistoryLock;
      synchronized(var1){}

      Throwable var10000;
      boolean var10001;
      label221: {
         Iterator var3;
         try {
            var3 = sessionHistoryList.iterator();
         } catch (Throwable var23) {
            var10000 = var23;
            var10001 = false;
            break label221;
         }

         while(true) {
            try {
               while(var3.hasNext()) {
                  Session var2 = (Session)var3.next();
                  if (var2.getState() == var0) {
                     var4.add(var2);
                  }
               }
            } catch (Throwable var24) {
               var10000 = var24;
               var10001 = false;
               break;
            }

            try {
               return var4;
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break;
            }
         }
      }

      while(true) {
         Throwable var25 = var10000;

         try {
            throw var25;
         } catch (Throwable var21) {
            var10000 = var21;
            var10001 = false;
            continue;
         }
      }
   }

   public static List<String> getSupportedCameraIds(Context var0) {
      ArrayList var1 = new ArrayList();
      if (VERSION.SDK_INT >= 24) {
         var1.addAll(CameraSupport.extractSupportedCameraIds(var0));
      }

      return var1;
   }

   public static String getVersion() {
      return isLTSBuild() ? String.format("%s-lts", getNativeVersion()) : getNativeVersion();
   }

   private static native void ignoreNativeSignal(int var0);

   public static void ignoreSignal(Signal var0) {
      ignoreNativeSignal(var0.getValue());
   }

   public static boolean isLTSBuild() {
      return AbiDetect.isNativeLTSBuild();
   }

   private static void log(long var0, int var2, byte[] var3) {
      Level var7 = Level.from(var2);
      String var8 = new String(var3);
      Log var9 = new Log(var0, var7, var8);
      LogRedirectionStrategy var14 = globalLogRedirectionStrategy;
      if ((activeLogLevel != Level.AV_LOG_QUIET || var2 == Level.AV_LOG_STDERR.getValue()) && var2 <= activeLogLevel.getValue()) {
         boolean var4;
         boolean var13;
         label71: {
            Session var10 = getSession(var0);
            var4 = false;
            if (var10 != null) {
               LogRedirectionStrategy var6 = var10.getLogRedirectionStrategy();
               var10.addLog(var9);
               var14 = var6;
               if (var10.getLogCallback() != null) {
                  try {
                     var10.getLogCallback().apply(var9);
                  } catch (Exception var12) {
                     android.util.Log.e("ffmpeg-kit", String.format("Exception thrown inside session log callback.%s", Exceptions.getStackTraceString(var12)));
                  }

                  var13 = true;
                  var14 = var6;
                  break label71;
               }
            }

            var13 = false;
         }

         LogCallback var15 = globalLogCallback;
         if (var15 != null) {
            try {
               var15.apply(var9);
            } catch (Exception var11) {
               android.util.Log.e("ffmpeg-kit", String.format("Exception thrown inside global log callback.%s", Exceptions.getStackTraceString(var11)));
            }

            var4 = true;
         }

         int var5 = null.$SwitchMap$com$arthenica$ffmpegkit$LogRedirectionStrategy[var14.ordinal()];
         if (var5 != 1) {
            if (var5 != 2) {
               if (var5 != 3) {
                  if (var5 == 4 && (var4 || var13)) {
                     return;
                  }
               } else if (var13) {
                  return;
               }
            } else if (var4) {
               return;
            }

            switch (null.$SwitchMap$com$arthenica$ffmpegkit$Level[var7.ordinal()]) {
               case 1:
                  break;
               case 2:
               case 3:
                  android.util.Log.d("ffmpeg-kit", var8);
                  break;
               case 4:
                  android.util.Log.i("ffmpeg-kit", var8);
                  break;
               case 5:
                  android.util.Log.w("ffmpeg-kit", var8);
                  break;
               case 6:
               case 7:
               case 8:
                  android.util.Log.e("ffmpeg-kit", var8);
                  break;
               default:
                  android.util.Log.v("ffmpeg-kit", var8);
            }
         }

      }
   }

   public static native int messagesInTransmit(long var0);

   static native void nativeFFmpegCancel(long var0);

   private static native int nativeFFmpegExecute(long var0, String[] var2);

   static native int nativeFFprobeExecute(long var0, String[] var2);

   public static String[] parseArguments(String var0) {
      ArrayList var9 = new ArrayList();
      StringBuilder var7 = new StringBuilder();
      int var5 = 0;
      boolean var6 = false;

      boolean var3;
      for(boolean var4 = false; var5 < var0.length(); var4 = var3) {
         Character var8;
         if (var5 > 0) {
            var8 = var0.charAt(var5 - 1);
         } else {
            var8 = null;
         }

         char var1 = var0.charAt(var5);
         boolean var2;
         StringBuilder var10;
         if (var1 == ' ') {
            if (!var6 && !var4) {
               var10 = var7;
               var2 = var6;
               var3 = var4;
               if (var7.length() > 0) {
                  var9.add(var7.toString());
                  var10 = new StringBuilder();
                  var2 = var6;
                  var3 = var4;
               }
            } else {
               var7.append(var1);
               var10 = var7;
               var2 = var6;
               var3 = var4;
            }
         } else if (var1 == '\'' && (var8 == null || var8 != '\\')) {
            if (var6) {
               var2 = false;
               var10 = var7;
               var3 = var4;
            } else if (var4) {
               var7.append(var1);
               var10 = var7;
               var2 = var6;
               var3 = var4;
            } else {
               var2 = true;
               var10 = var7;
               var3 = var4;
            }
         } else if (var1 != '"' || var8 != null && var8 == '\\') {
            var7.append(var1);
            var3 = var4;
            var2 = var6;
            var10 = var7;
         } else if (var4) {
            var3 = false;
            var10 = var7;
            var2 = var6;
         } else if (var6) {
            var7.append(var1);
            var10 = var7;
            var2 = var6;
            var3 = var4;
         } else {
            var3 = true;
            var10 = var7;
            var2 = var6;
         }

         ++var5;
         var7 = var10;
         var6 = var2;
      }

      if (var7.length() > 0) {
         var9.add(var7.toString());
      }

      return (String[])var9.toArray(new String[0]);
   }

   public static void printToLogcat(int var0, String var1) {
      String var3 = var1;

      do {
         if (var3.length() <= 4000) {
            android.util.Log.println(var0, "ffmpeg-kit", var3);
            var1 = "";
         } else {
            int var2 = var3.substring(0, 4000).lastIndexOf(10);
            if (var2 < 0) {
               android.util.Log.println(var0, "ffmpeg-kit", var3.substring(0, 4000));
               var1 = var3.substring(4000);
            } else {
               android.util.Log.println(var0, "ffmpeg-kit", var3.substring(0, var2));
               var1 = var3.substring(var2);
            }
         }

         var3 = var1;
      } while(var1.length() > 0);

   }

   public static String registerNewFFmpegPipe(Context var0) {
      File var2 = new File(var0.getCacheDir(), "pipes");
      if (!var2.exists() && !var2.mkdirs()) {
         android.util.Log.e("ffmpeg-kit", String.format("Failed to create pipes directory: %s.", var2.getAbsolutePath()));
         return null;
      } else {
         String var3 = MessageFormat.format("{0}{1}{2}{3}", var2, File.separator, "fk_pipe_", uniqueIdGenerator.getAndIncrement());
         closeFFmpegPipe(var3);
         int var1 = registerNewNativeFFmpegPipe(var3);
         if (var1 == 0) {
            return var3;
         } else {
            android.util.Log.e("ffmpeg-kit", String.format("Failed to register new FFmpeg pipe %s. Operation failed with rc=%d.", var3, var1));
            return null;
         }
      }
   }

   private static native int registerNewNativeFFmpegPipe(String var0);

   private static int safClose(int var0) {
      Throwable var10000;
      label211: {
         SAFProtocolUrl var1;
         boolean var10001;
         SparseArray var3;
         try {
            var3 = safFileDescriptorMap;
            var1 = (SAFProtocolUrl)var3.get(var0);
         } catch (Throwable var33) {
            var10000 = var33;
            var10001 = false;
            break label211;
         }

         if (var1 != null) {
            label205: {
               ParcelFileDescriptor var2;
               try {
                  var2 = var1.getParcelFileDescriptor();
               } catch (Throwable var31) {
                  var10000 = var31;
                  var10001 = false;
                  break label205;
               }

               if (var2 != null) {
                  label198:
                  try {
                     var3.delete(var0);
                     safIdMap.delete(var1.getSafId());
                     var2.close();
                     return 1;
                  } catch (Throwable var29) {
                     var10000 = var29;
                     var10001 = false;
                     break label198;
                  }
               } else {
                  label201:
                  try {
                     android.util.Log.e("ffmpeg-kit", String.format("ParcelFileDescriptor for SAF fd %d not found.", var0));
                     return 0;
                  } catch (Throwable var30) {
                     var10000 = var30;
                     var10001 = false;
                     break label201;
                  }
               }
            }
         } else {
            label207:
            try {
               android.util.Log.e("ffmpeg-kit", String.format("SAF fd %d not found.", var0));
               return 0;
            } catch (Throwable var32) {
               var10000 = var32;
               var10001 = false;
               break label207;
            }
         }
      }

      Throwable var34 = var10000;
      android.util.Log.e("ffmpeg-kit", String.format("Failed to close SAF fd: %d.%s", var0, Exceptions.getStackTraceString(var34)));
      return 0;
   }

   private static int safOpen(int var0) {
      Throwable var10000;
      label96: {
         boolean var10001;
         SAFProtocolUrl var2;
         try {
            var2 = (SAFProtocolUrl)safIdMap.get(var0);
         } catch (Throwable var15) {
            var10000 = var15;
            var10001 = false;
            break label96;
         }

         if (var2 != null) {
            label89:
            try {
               ParcelFileDescriptor var3 = var2.getContentResolver().openFileDescriptor(var2.getUri(), var2.getOpenMode());
               var2.setParcelFileDescriptor(var3);
               int var1 = var3.getFd();
               safFileDescriptorMap.put(var1, var2);
               return var1;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label89;
            }
         } else {
            label92:
            try {
               android.util.Log.e("ffmpeg-kit", String.format("SAF id %d not found.", var0));
               return 0;
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label92;
            }
         }
      }

      Throwable var16 = var10000;
      android.util.Log.e("ffmpeg-kit", String.format("Failed to open SAF id: %d.%s", var0, Exceptions.getStackTraceString(var16)));
      return 0;
   }

   public static String sessionStateToString(SessionState var0) {
      return var0.toString();
   }

   public static void setAsyncConcurrencyLimit(int var0) {
      if (var0 > 0) {
         asyncConcurrencyLimit = var0;
         ExecutorService var1 = asyncExecutorService;
         asyncExecutorService = Executors.newFixedThreadPool(var0);
         var1.shutdown();
      }

   }

   public static int setEnvironmentVariable(String var0, String var1) {
      return setNativeEnvironmentVariable(var0, var1);
   }

   public static void setFontDirectory(Context var0, String var1, Map<String, String> var2) {
      setFontDirectoryList(var0, Collections.singletonList(var1), var2);
   }

   public static void setFontDirectoryList(Context param0, List<String> param1, Map<String, String> param2) {
      // $FF: Couldn't be decompiled
   }

   public static int setFontconfigConfigurationPath(String var0) {
      return setNativeEnvironmentVariable("FONTCONFIG_PATH", var0);
   }

   public static void setLogLevel(Level var0) {
      if (var0 != null) {
         activeLogLevel = var0;
         setNativeLogLevel(var0.getValue());
      }

   }

   public static void setLogRedirectionStrategy(LogRedirectionStrategy var0) {
      globalLogRedirectionStrategy = var0;
   }

   private static native int setNativeEnvironmentVariable(String var0, String var1);

   private static native void setNativeLogLevel(int var0);

   public static void setSessionHistorySize(int var0) {
      if (var0 < 1000) {
         if (var0 > 0) {
            sessionHistorySize = var0;
            deleteExpiredSessions();
         }

      } else {
         throw new IllegalArgumentException("Session history size must not exceed the hard limit!");
      }
   }

   private static void statistics(long var0, int var2, float var3, float var4, long var5, double var7, double var9, double var11) {
      Statistics var13 = new Statistics(var0, var2, var3, var4, var5, var7, var9, var11);
      Session var14 = getSession(var0);
      if (var14 != null && var14.isFFmpeg()) {
         FFmpegSession var17 = (FFmpegSession)var14;
         var17.addStatistics(var13);
         if (var17.getStatisticsCallback() != null) {
            try {
               var17.getStatisticsCallback().apply(var13);
            } catch (Exception var16) {
               android.util.Log.e("ffmpeg-kit", String.format("Exception thrown inside session statistics callback.%s", Exceptions.getStackTraceString(var16)));
            }
         }
      }

      StatisticsCallback var18 = globalStatisticsCallback;
      if (var18 != null) {
         try {
            var18.apply(var13);
         } catch (Exception var15) {
            android.util.Log.e("ffmpeg-kit", String.format("Exception thrown inside global statistics callback.%s", Exceptions.getStackTraceString(var15)));
         }
      }

   }

   static class SAFProtocolUrl {
      private final ContentResolver contentResolver;
      private final String openMode;
      private ParcelFileDescriptor parcelFileDescriptor;
      private final Integer safId;
      private final Uri uri;

      public SAFProtocolUrl(Integer var1, Uri var2, String var3, ContentResolver var4) {
         this.safId = var1;
         this.uri = var2;
         this.openMode = var3;
         this.contentResolver = var4;
      }

      public ContentResolver getContentResolver() {
         return this.contentResolver;
      }

      public String getOpenMode() {
         return this.openMode;
      }

      public ParcelFileDescriptor getParcelFileDescriptor() {
         return this.parcelFileDescriptor;
      }

      public Integer getSafId() {
         return this.safId;
      }

      public Uri getUri() {
         return this.uri;
      }

      public void setParcelFileDescriptor(ParcelFileDescriptor var1) {
         this.parcelFileDescriptor = var1;
      }
   }
}
