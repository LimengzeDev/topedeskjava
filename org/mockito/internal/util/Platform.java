package org.mockito.internal.util;

import java.util.Locale;

public abstract class Platform {
   public static final String JAVA_VERSION = System.getProperty("java.specification.version");
   public static final String JVM_INFO = System.getProperty("java.vm.info");
   public static final String JVM_NAME = System.getProperty("java.vm.name");
   public static final String JVM_VENDOR = System.getProperty("java.vm.vendor");
   public static final String JVM_VENDOR_VERSION = System.getProperty("java.vm.version");
   public static final String JVM_VERSION = System.getProperty("java.runtime.version");
   public static final String OS_NAME = System.getProperty("os.name");
   public static final String OS_VERSION = System.getProperty("os.version");

   private Platform() {
   }

   public static String describe() {
      String var1 = String.format("Java               : %s\nJVM vendor name    : %s\nJVM vendor version : %s\nJVM name           : %s\nJVM version        : %s\nJVM info           : %s\nOS name            : %s\nOS version         : %s\n", JAVA_VERSION, JVM_VENDOR, JVM_VENDOR_VERSION, JVM_NAME, JVM_VERSION, JVM_INFO, OS_NAME, OS_VERSION);
      String var0 = var1;
      if (isAndroid()) {
         var0 = StringUtil.join("IMPORTANT INFORMATION FOR ANDROID USERS:", "", "The regular Byte Buddy mock makers cannot generate code on an Android VM!", "To resolve this, please use the 'mockito-android' dependency for your application:", "https://search.maven.org/artifact/org.mockito/mockito-android", "", var1);
      }

      return var0;
   }

   public static boolean isAndroid() {
      return System.getProperty("java.vendor", "").toLowerCase(Locale.US).contains("android");
   }

   public static boolean isAndroidMockMakerRequired() {
      return Boolean.getBoolean("org.mockito.mock.android");
   }

   public static String warnForVM(String var0, String var1, String var2, String var3) {
      return warnForVM(JVM_NAME, var0, var1, var2, var3);
   }

   static String warnForVM(String var0, String var1, String var2, String var3, String var4) {
      if (var1 != null && var0.contains(var1)) {
         return var2;
      } else {
         return var3 != null && var0.contains(var3) ? var4 : "";
      }
   }
}
