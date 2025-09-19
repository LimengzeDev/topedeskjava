package io.sentry.android.ndk;

import io.sentry.android.core.SentryAndroidOptions;

public final class SentryNdk {
   static {
      System.loadLibrary("log");
      System.loadLibrary("sentry");
      System.loadLibrary("sentry-android");
   }

   private SentryNdk() {
   }

   public static void close() {
      shutdown();
   }

   public static void init(SentryAndroidOptions var0) {
      SentryNdkUtil.addPackage(var0.getSdkVersion());
      initSentryNative(var0);
      if (var0.isEnableScopeSync()) {
         var0.addScopeObserver(new NdkScopeObserver(var0));
      }

      var0.setDebugImagesLoader(new DebugImagesLoader(var0, new NativeModuleListLoader()));
   }

   private static native void initSentryNative(SentryAndroidOptions var0);

   private static native void shutdown();
}
