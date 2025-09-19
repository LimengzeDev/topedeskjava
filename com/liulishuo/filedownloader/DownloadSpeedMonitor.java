package com.liulishuo.filedownloader;

import android.os.SystemClock;

public class DownloadSpeedMonitor implements IDownloadSpeed.Monitor, IDownloadSpeed.Lookup {
   private long mLastRefreshSofarBytes;
   private long mLastRefreshTime;
   private int mMinIntervalUpdateSpeed = 1000;
   private int mSpeed;
   private long mStartSofarBytes;
   private long mStartTime;
   private long mTotalBytes;

   public void end(long var1) {
      if (this.mStartTime > 0L) {
         long var3 = var1 - this.mStartSofarBytes;
         this.mLastRefreshTime = 0L;
         var1 = SystemClock.uptimeMillis() - this.mStartTime;
         if (var1 <= 0L) {
            this.mSpeed = (int)var3;
         } else {
            this.mSpeed = (int)(var3 / var1);
         }

      }
   }

   public int getSpeed() {
      return this.mSpeed;
   }

   public void reset() {
      this.mSpeed = 0;
      this.mLastRefreshTime = 0L;
   }

   public void setMinIntervalUpdateSpeed(int var1) {
      this.mMinIntervalUpdateSpeed = var1;
   }

   public void start(long var1) {
      this.mStartTime = SystemClock.uptimeMillis();
      this.mStartSofarBytes = var1;
   }

   public void update(long var1) {
      if (this.mMinIntervalUpdateSpeed > 0) {
         long var5 = this.mLastRefreshTime;
         boolean var3 = true;
         if (var5 != 0L) {
            var5 = SystemClock.uptimeMillis() - this.mLastRefreshTime;
            if (var5 >= (long)this.mMinIntervalUpdateSpeed || this.mSpeed == 0 && var5 > 0L) {
               int var4 = (int)((var1 - this.mLastRefreshSofarBytes) / var5);
               this.mSpeed = var4;
               this.mSpeed = Math.max(0, var4);
            } else {
               var3 = false;
            }
         }

         if (var3) {
            this.mLastRefreshSofarBytes = var1;
            this.mLastRefreshTime = SystemClock.uptimeMillis();
         }

      }
   }
}
