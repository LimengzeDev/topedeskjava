package com.aliyun.ams.ipdetector;

public class UdpConnectType {
   private static native int nativeTestUdpConnectIpv4();

   private static native int nativeTestUdpConnectIpv6();

   public static boolean testUdpConnectIpv4() {
      boolean var0;
      if (nativeTestUdpConnectIpv4() != 0) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   public static boolean testUdpConnectIpv6() {
      boolean var0;
      if (nativeTestUdpConnectIpv6() != 0) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }
}
