package com.arthenica.ffmpegkit;

import java.util.List;
import java.util.concurrent.ExecutorService;

public class FFmpegKit {
   private FFmpegKit() {
   }

   public static void cancel() {
      FFmpegKitConfig.nativeFFmpegCancel(0L);
   }

   public static void cancel(long var0) {
      FFmpegKitConfig.nativeFFmpegCancel(var0);
   }

   public static FFmpegSession execute(String var0) {
      return executeWithArguments(FFmpegKitConfig.parseArguments(var0));
   }

   public static FFmpegSession executeAsync(String var0, FFmpegSessionCompleteCallback var1) {
      return executeWithArgumentsAsync(FFmpegKitConfig.parseArguments(var0), var1);
   }

   public static FFmpegSession executeAsync(String var0, FFmpegSessionCompleteCallback var1, LogCallback var2, StatisticsCallback var3) {
      return executeWithArgumentsAsync(FFmpegKitConfig.parseArguments(var0), var1, var2, var3);
   }

   public static FFmpegSession executeAsync(String var0, FFmpegSessionCompleteCallback var1, LogCallback var2, StatisticsCallback var3, ExecutorService var4) {
      FFmpegSession var5 = FFmpegSession.create(FFmpegKitConfig.parseArguments(var0), var1, var2, var3);
      FFmpegKitConfig.asyncFFmpegExecute(var5, var4);
      return var5;
   }

   public static FFmpegSession executeAsync(String var0, FFmpegSessionCompleteCallback var1, ExecutorService var2) {
      FFmpegSession var3 = FFmpegSession.create(FFmpegKitConfig.parseArguments(var0), var1);
      FFmpegKitConfig.asyncFFmpegExecute(var3, var2);
      return var3;
   }

   public static FFmpegSession executeWithArguments(String[] var0) {
      FFmpegSession var1 = FFmpegSession.create(var0);
      FFmpegKitConfig.ffmpegExecute(var1);
      return var1;
   }

   public static FFmpegSession executeWithArgumentsAsync(String[] var0, FFmpegSessionCompleteCallback var1) {
      FFmpegSession var2 = FFmpegSession.create(var0, var1);
      FFmpegKitConfig.asyncFFmpegExecute(var2);
      return var2;
   }

   public static FFmpegSession executeWithArgumentsAsync(String[] var0, FFmpegSessionCompleteCallback var1, LogCallback var2, StatisticsCallback var3) {
      FFmpegSession var4 = FFmpegSession.create(var0, var1, var2, var3);
      FFmpegKitConfig.asyncFFmpegExecute(var4);
      return var4;
   }

   public static FFmpegSession executeWithArgumentsAsync(String[] var0, FFmpegSessionCompleteCallback var1, LogCallback var2, StatisticsCallback var3, ExecutorService var4) {
      FFmpegSession var5 = FFmpegSession.create(var0, var1, var2, var3);
      FFmpegKitConfig.asyncFFmpegExecute(var5, var4);
      return var5;
   }

   public static FFmpegSession executeWithArgumentsAsync(String[] var0, FFmpegSessionCompleteCallback var1, ExecutorService var2) {
      FFmpegSession var3 = FFmpegSession.create(var0, var1);
      FFmpegKitConfig.asyncFFmpegExecute(var3, var2);
      return var3;
   }

   public static List<FFmpegSession> listSessions() {
      return FFmpegKitConfig.getFFmpegSessions();
   }
}
