package com.noober.background;

public class BLAutoInjectController {
   private static boolean enableAutoInject;

   public static boolean isEnableAutoInject() {
      return enableAutoInject;
   }

   public static void setEnableAutoInject(boolean var0) {
      enableAutoInject = var0;
   }
}
