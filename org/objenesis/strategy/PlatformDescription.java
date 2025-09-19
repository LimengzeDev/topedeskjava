package org.objenesis.strategy;

import java.lang.reflect.Field;
import org.objenesis.ObjenesisException;

public final class PlatformDescription {
   public static final int ANDROID_VERSION = getAndroidVersion();
   public static final String DALVIK = "Dalvik";
   public static final String GAE_VERSION = getGaeRuntimeVersion();
   public static final String GNU = "GNU libgcj";
   public static final String HOTSPOT = "Java HotSpot";
   public static final boolean IS_ANDROID_OPENJDK = getIsAndroidOpenJDK();
   public static final String JVM_NAME = System.getProperty("java.vm.name");
   public static final String OPENJDK = "OpenJDK";
   public static final String PERC = "PERC";
   public static final String SPECIFICATION_VERSION = System.getProperty("java.specification.version");
   @Deprecated
   public static final String SUN = "Java HotSpot";
   public static final String VENDOR = System.getProperty("java.vm.vendor");
   public static final String VENDOR_VERSION = System.getProperty("java.vm.version");
   public static final String VM_INFO = System.getProperty("java.vm.info");
   public static final String VM_VERSION = System.getProperty("java.runtime.version");

   private PlatformDescription() {
   }

   public static String describePlatform() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Java ");
      var1.append(SPECIFICATION_VERSION);
      var1.append(" (VM vendor name=\"");
      var1.append(VENDOR);
      var1.append("\", VM vendor version=");
      var1.append(VENDOR_VERSION);
      var1.append(", JVM name=\"");
      var1.append(JVM_NAME);
      var1.append("\", JVM version=");
      var1.append(VM_VERSION);
      var1.append(", JVM info=");
      var1.append(VM_INFO);
      String var2 = var1.toString();
      int var0 = ANDROID_VERSION;
      String var3 = var2;
      if (var0 != 0) {
         var1 = new StringBuilder();
         var1.append(var2);
         var1.append(", API level=");
         var1.append(var0);
         var3 = var1.toString();
      }

      StringBuilder var4 = new StringBuilder();
      var4.append(var3);
      var4.append(")");
      return var4.toString();
   }

   private static int getAndroidVersion() {
      return !isThisJVM("Dalvik") ? 0 : getAndroidVersion0();
   }

   private static int getAndroidVersion0() {
      Class var1;
      try {
         var1 = Class.forName("android.os.Build$VERSION");
      } catch (ClassNotFoundException var5) {
         throw new ObjenesisException(var5);
      }

      Field var2;
      try {
         var2 = var1.getField("SDK_INT");
      } catch (NoSuchFieldException var4) {
         return getOldAndroidVersion(var1);
      }

      try {
         int var0 = (Integer)var2.get((Object)null);
         return var0;
      } catch (IllegalAccessException var3) {
         throw new RuntimeException(var3);
      }
   }

   private static String getGaeRuntimeVersion() {
      return System.getProperty("com.google.appengine.runtime.version");
   }

   private static boolean getIsAndroidOpenJDK() {
      int var0 = getAndroidVersion();
      boolean var2 = false;
      if (var0 == 0) {
         return false;
      } else {
         String var3 = System.getProperty("java.boot.class.path");
         boolean var1 = var2;
         if (var3 != null) {
            var1 = var2;
            if (var3.toLowerCase().contains("core-oj.jar")) {
               var1 = true;
            }
         }

         return var1;
      }
   }

   private static int getOldAndroidVersion(Class<?> var0) {
      Field var3;
      try {
         var3 = var0.getField("SDK");
      } catch (NoSuchFieldException var2) {
         throw new ObjenesisException(var2);
      }

      String var4;
      try {
         var4 = (String)var3.get((Object)null);
      } catch (IllegalAccessException var1) {
         throw new RuntimeException(var1);
      }

      return Integer.parseInt(var4);
   }

   public static boolean isAfterJava11() {
      boolean var1 = isAfterJigsaw();
      boolean var0 = false;
      if (!var1) {
         return false;
      } else {
         if (Integer.parseInt(SPECIFICATION_VERSION) >= 11) {
            var0 = true;
         }

         return var0;
      }
   }

   public static boolean isAfterJigsaw() {
      boolean var0;
      if (SPECIFICATION_VERSION.indexOf(46) < 0) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   public static boolean isAndroidOpenJDK() {
      return IS_ANDROID_OPENJDK;
   }

   public static boolean isGoogleAppEngine() {
      boolean var0;
      if (GAE_VERSION != null) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   public static boolean isThisJVM(String var0) {
      return JVM_NAME.startsWith(var0);
   }
}
