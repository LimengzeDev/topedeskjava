package com.sensorsdata.analytics.android.sdk;

import android.os.Process;

class SensorsDataExceptionHandler implements Thread.UncaughtExceptionHandler {
   private static final int SLEEP_TIMEOUT_MS = 500;
   private static boolean isTrackCrash;
   private static SensorsDataExceptionHandler sInstance;
   private Thread.UncaughtExceptionHandler mDefaultExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();

   private SensorsDataExceptionHandler() {
      Thread.setDefaultUncaughtExceptionHandler(this);
   }

   static void enableAppCrash() {
      isTrackCrash = true;
   }

   static void init() {
      Class var0 = SensorsDataExceptionHandler.class;
      synchronized(var0){}

      try {
         if (sInstance == null) {
            SensorsDataExceptionHandler var1 = new SensorsDataExceptionHandler();
            sInstance = var1;
         }
      } finally {
         ;
      }

   }

   private void killProcessAndExit() {
      try {
         Process.killProcess(Process.myPid());
         System.exit(10);
      } catch (Exception var2) {
      }

   }

   public void uncaughtException(Thread param1, Throwable param2) {
      // $FF: Couldn't be decompiled
   }
}
