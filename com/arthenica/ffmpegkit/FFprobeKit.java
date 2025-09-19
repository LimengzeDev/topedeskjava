package com.arthenica.ffmpegkit;

import java.util.List;
import java.util.concurrent.ExecutorService;

public class FFprobeKit {
   private FFprobeKit() {
   }

   private static String[] defaultGetMediaInformationCommandArguments(String var0) {
      return new String[]{"-v", "error", "-hide_banner", "-print_format", "json", "-show_format", "-show_streams", "-show_chapters", "-i", var0};
   }

   public static FFprobeSession execute(String var0) {
      return executeWithArguments(FFmpegKitConfig.parseArguments(var0));
   }

   public static FFprobeSession executeAsync(String var0, FFprobeSessionCompleteCallback var1) {
      return executeWithArgumentsAsync(FFmpegKitConfig.parseArguments(var0), var1);
   }

   public static FFprobeSession executeAsync(String var0, FFprobeSessionCompleteCallback var1, LogCallback var2) {
      return executeWithArgumentsAsync(FFmpegKitConfig.parseArguments(var0), var1, var2);
   }

   public static FFprobeSession executeAsync(String var0, FFprobeSessionCompleteCallback var1, LogCallback var2, ExecutorService var3) {
      FFprobeSession var4 = FFprobeSession.create(FFmpegKitConfig.parseArguments(var0), var1, var2);
      FFmpegKitConfig.asyncFFprobeExecute(var4, var3);
      return var4;
   }

   public static FFprobeSession executeAsync(String var0, FFprobeSessionCompleteCallback var1, ExecutorService var2) {
      FFprobeSession var3 = FFprobeSession.create(FFmpegKitConfig.parseArguments(var0), var1);
      FFmpegKitConfig.asyncFFprobeExecute(var3, var2);
      return var3;
   }

   public static FFprobeSession executeWithArguments(String[] var0) {
      FFprobeSession var1 = FFprobeSession.create(var0);
      FFmpegKitConfig.ffprobeExecute(var1);
      return var1;
   }

   public static FFprobeSession executeWithArgumentsAsync(String[] var0, FFprobeSessionCompleteCallback var1) {
      FFprobeSession var2 = FFprobeSession.create(var0, var1);
      FFmpegKitConfig.asyncFFprobeExecute(var2);
      return var2;
   }

   public static FFprobeSession executeWithArgumentsAsync(String[] var0, FFprobeSessionCompleteCallback var1, LogCallback var2) {
      FFprobeSession var3 = FFprobeSession.create(var0, var1, var2);
      FFmpegKitConfig.asyncFFprobeExecute(var3);
      return var3;
   }

   public static FFprobeSession executeWithArgumentsAsync(String[] var0, FFprobeSessionCompleteCallback var1, LogCallback var2, ExecutorService var3) {
      FFprobeSession var4 = FFprobeSession.create(var0, var1, var2);
      FFmpegKitConfig.asyncFFprobeExecute(var4, var3);
      return var4;
   }

   public static FFprobeSession executeWithArgumentsAsync(String[] var0, FFprobeSessionCompleteCallback var1, ExecutorService var2) {
      FFprobeSession var3 = FFprobeSession.create(var0, var1);
      FFmpegKitConfig.asyncFFprobeExecute(var3, var2);
      return var3;
   }

   public static MediaInformationSession getMediaInformation(String var0) {
      MediaInformationSession var1 = MediaInformationSession.create(defaultGetMediaInformationCommandArguments(var0));
      FFmpegKitConfig.getMediaInformationExecute(var1, 5000);
      return var1;
   }

   public static MediaInformationSession getMediaInformation(String var0, int var1) {
      MediaInformationSession var2 = MediaInformationSession.create(defaultGetMediaInformationCommandArguments(var0));
      FFmpegKitConfig.getMediaInformationExecute(var2, var1);
      return var2;
   }

   public static MediaInformationSession getMediaInformationAsync(String var0, MediaInformationSessionCompleteCallback var1) {
      MediaInformationSession var2 = MediaInformationSession.create(defaultGetMediaInformationCommandArguments(var0), var1);
      FFmpegKitConfig.asyncGetMediaInformationExecute(var2, 5000);
      return var2;
   }

   public static MediaInformationSession getMediaInformationAsync(String var0, MediaInformationSessionCompleteCallback var1, LogCallback var2, int var3) {
      MediaInformationSession var4 = MediaInformationSession.create(defaultGetMediaInformationCommandArguments(var0), var1, var2);
      FFmpegKitConfig.asyncGetMediaInformationExecute(var4, var3);
      return var4;
   }

   public static MediaInformationSession getMediaInformationAsync(String var0, MediaInformationSessionCompleteCallback var1, LogCallback var2, ExecutorService var3, int var4) {
      MediaInformationSession var5 = MediaInformationSession.create(defaultGetMediaInformationCommandArguments(var0), var1, var2);
      FFmpegKitConfig.asyncGetMediaInformationExecute(var5, var3, var4);
      return var5;
   }

   public static MediaInformationSession getMediaInformationAsync(String var0, MediaInformationSessionCompleteCallback var1, ExecutorService var2) {
      MediaInformationSession var3 = MediaInformationSession.create(defaultGetMediaInformationCommandArguments(var0), var1);
      FFmpegKitConfig.asyncGetMediaInformationExecute(var3, var2, 5000);
      return var3;
   }

   public static MediaInformationSession getMediaInformationFromCommand(String var0) {
      MediaInformationSession var1 = MediaInformationSession.create(FFmpegKitConfig.parseArguments(var0));
      FFmpegKitConfig.getMediaInformationExecute(var1, 5000);
      return var1;
   }

   private static MediaInformationSession getMediaInformationFromCommandArgumentsAsync(String[] var0, MediaInformationSessionCompleteCallback var1, LogCallback var2, int var3) {
      MediaInformationSession var4 = MediaInformationSession.create(var0, var1, var2);
      FFmpegKitConfig.asyncGetMediaInformationExecute(var4, var3);
      return var4;
   }

   public static MediaInformationSession getMediaInformationFromCommandAsync(String var0, MediaInformationSessionCompleteCallback var1, LogCallback var2, int var3) {
      return getMediaInformationFromCommandArgumentsAsync(FFmpegKitConfig.parseArguments(var0), var1, var2, var3);
   }

   public static List<FFprobeSession> listFFprobeSessions() {
      return FFmpegKitConfig.getFFprobeSessions();
   }

   public static List<MediaInformationSession> listMediaInformationSessions() {
      return FFmpegKitConfig.getMediaInformationSessions();
   }
}
