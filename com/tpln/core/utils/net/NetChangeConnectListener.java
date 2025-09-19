package com.tpln.core.utils.net;

import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"},
   d2 = {"Lcom/tpln/core/utils/net/NetChangeConnectListener;", "Lcom/tpln/core/utils/net/NetChangeListener;", "mobileToWifi", "", "wifiToMobile", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public interface NetChangeConnectListener extends NetChangeListener {
   void mobileToWifi();

   void wifiToMobile();

   @Metadata(
      k = 3,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class DefaultImpls {
      public static void mobileToWifi(NetChangeConnectListener var0) {
      }

      public static void wifiToMobile(NetChangeConnectListener var0) {
      }
   }
}
