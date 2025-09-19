package com.arthenica.ffmpegkit;

import java.util.LinkedList;
import java.util.List;

public class FFmpegSession extends AbstractSession implements Session {
   private final FFmpegSessionCompleteCallback completeCallback;
   private final List<Statistics> statistics;
   private final StatisticsCallback statisticsCallback;
   private final Object statisticsLock;

   private FFmpegSession(String[] var1, FFmpegSessionCompleteCallback var2, LogCallback var3, StatisticsCallback var4, LogRedirectionStrategy var5) {
      super(var1, var3, var5);
      this.completeCallback = var2;
      this.statisticsCallback = var4;
      this.statistics = new LinkedList();
      this.statisticsLock = new Object();
   }

   public static FFmpegSession create(String[] var0) {
      return new FFmpegSession(var0, (FFmpegSessionCompleteCallback)null, (LogCallback)null, (StatisticsCallback)null, FFmpegKitConfig.getLogRedirectionStrategy());
   }

   public static FFmpegSession create(String[] var0, FFmpegSessionCompleteCallback var1) {
      return new FFmpegSession(var0, var1, (LogCallback)null, (StatisticsCallback)null, FFmpegKitConfig.getLogRedirectionStrategy());
   }

   public static FFmpegSession create(String[] var0, FFmpegSessionCompleteCallback var1, LogCallback var2, StatisticsCallback var3) {
      return new FFmpegSession(var0, var1, var2, var3, FFmpegKitConfig.getLogRedirectionStrategy());
   }

   public static FFmpegSession create(String[] var0, FFmpegSessionCompleteCallback var1, LogCallback var2, StatisticsCallback var3, LogRedirectionStrategy var4) {
      return new FFmpegSession(var0, var1, var2, var3, var4);
   }

   public void addStatistics(Statistics param1) {
      // $FF: Couldn't be decompiled
   }

   public List<Statistics> getAllStatistics() {
      return this.getAllStatistics(5000);
   }

   public List<Statistics> getAllStatistics(int var1) {
      this.waitForAsynchronousMessagesInTransmit(var1);
      if (this.thereAreAsynchronousMessagesInTransmit()) {
         android.util.Log.i("ffmpeg-kit", String.format("getAllStatistics was called to return all statistics but there are still statistics being transmitted for session id %d.", this.sessionId));
      }

      return this.getStatistics();
   }

   public FFmpegSessionCompleteCallback getCompleteCallback() {
      return this.completeCallback;
   }

   public Statistics getLastReceivedStatistics() {
      Object var1 = this.statisticsLock;
      synchronized(var1){}

      Throwable var10000;
      boolean var10001;
      label123: {
         try {
            if (this.statistics.size() > 0) {
               List var15 = this.statistics;
               Statistics var16 = (Statistics)var15.get(var15.size() - 1);
               return var16;
            }
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label123;
         }

         label117:
         try {
            return null;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label117;
         }
      }

      while(true) {
         Throwable var2 = var10000;

         try {
            throw var2;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            continue;
         }
      }
   }

   public List<Statistics> getStatistics() {
      // $FF: Couldn't be decompiled
   }

   public StatisticsCallback getStatisticsCallback() {
      return this.statisticsCallback;
   }

   public boolean isFFmpeg() {
      return true;
   }

   public boolean isFFprobe() {
      return false;
   }

   public boolean isMediaInformation() {
      return false;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("FFmpegSession{");
      var1.append("sessionId=");
      var1.append(this.sessionId);
      var1.append(", createTime=");
      var1.append(this.createTime);
      var1.append(", startTime=");
      var1.append(this.startTime);
      var1.append(", endTime=");
      var1.append(this.endTime);
      var1.append(", arguments=");
      var1.append(FFmpegKitConfig.argumentsToString(this.arguments));
      var1.append(", logs=");
      var1.append(this.getLogsAsString());
      var1.append(", state=");
      var1.append(this.state);
      var1.append(", returnCode=");
      var1.append(this.returnCode);
      var1.append(", failStackTrace=");
      var1.append('\'');
      var1.append(this.failStackTrace);
      var1.append('\'');
      var1.append('}');
      return var1.toString();
   }
}
