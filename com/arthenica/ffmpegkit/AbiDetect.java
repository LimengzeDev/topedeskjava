package com.arthenica.ffmpegkit;

public class AbiDetect {
   static final String ARM_V7A = "arm-v7a";
   static final String ARM_V7A_NEON = "arm-v7a-neon";
   private static boolean armV7aNeonLoaded;

   static {
      NativeLoader.loadFFmpegKitAbiDetect();
   }

   private AbiDetect() {
   }

   public static String getAbi() {
      return armV7aNeonLoaded ? "arm-v7a-neon" : getNativeAbi();
   }

   public static String getCpuAbi() {
      return getNativeCpuAbi();
   }

   static native String getNativeAbi();

   static native String getNativeBuildConf();

   static native String getNativeCpuAbi();

   static native boolean isNativeLTSBuild();

   static void setArmV7aNeonLoaded() {
      armV7aNeonLoaded = true;
   }
}
