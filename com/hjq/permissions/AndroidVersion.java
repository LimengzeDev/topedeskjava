package com.hjq.permissions;

import android.content.Context;
import android.os.Build.VERSION;

final class AndroidVersion {
   static final int ANDROID_10 = 29;
   static final int ANDROID_11 = 30;
   static final int ANDROID_12 = 31;
   static final int ANDROID_12_L = 32;
   static final int ANDROID_13 = 33;
   static final int ANDROID_4_0 = 14;
   static final int ANDROID_4_1 = 16;
   static final int ANDROID_4_2 = 17;
   static final int ANDROID_4_3 = 18;
   static final int ANDROID_4_4 = 19;
   static final int ANDROID_5 = 21;
   static final int ANDROID_5_1 = 22;
   static final int ANDROID_6 = 23;
   static final int ANDROID_7 = 24;
   static final int ANDROID_7_1 = 25;
   static final int ANDROID_8 = 26;
   static final int ANDROID_8_1 = 27;
   static final int ANDROID_9 = 28;

   static int getAndroidVersionCode() {
      return VERSION.SDK_INT;
   }

   static int getTargetSdkVersionCode(Context var0) {
      return var0.getApplicationInfo().targetSdkVersion;
   }

   static boolean isAndroid10() {
      boolean var0;
      if (VERSION.SDK_INT >= 29) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   static boolean isAndroid11() {
      boolean var0;
      if (VERSION.SDK_INT >= 30) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   static boolean isAndroid12() {
      boolean var0;
      if (VERSION.SDK_INT >= 31) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   static boolean isAndroid13() {
      boolean var0;
      if (VERSION.SDK_INT >= 33) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   static boolean isAndroid4() {
      boolean var0;
      if (VERSION.SDK_INT >= 14) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   static boolean isAndroid4_2() {
      boolean var0;
      if (VERSION.SDK_INT >= 17) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   static boolean isAndroid4_3() {
      boolean var0;
      if (VERSION.SDK_INT >= 18) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   static boolean isAndroid5() {
      boolean var0;
      if (VERSION.SDK_INT >= 21) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   static boolean isAndroid5_1() {
      boolean var0;
      if (VERSION.SDK_INT >= 22) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   static boolean isAndroid6() {
      boolean var0;
      if (VERSION.SDK_INT >= 23) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   static boolean isAndroid8() {
      boolean var0;
      if (VERSION.SDK_INT >= 26) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   static boolean isAndroid9() {
      boolean var0;
      if (VERSION.SDK_INT >= 28) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }
}
