package io.netty.util.internal;

import io.netty.util.NetUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

public final class MacAddressUtil {
   private static final int EUI48_MAC_ADDRESS_LENGTH = 6;
   private static final int EUI64_MAC_ADDRESS_LENGTH = 8;
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(MacAddressUtil.class);

   private MacAddressUtil() {
   }

   public static byte[] bestAvailableMac() {
      byte[] var4 = EmptyArrays.EMPTY_BYTES;
      Object var5 = NetUtil.LOCALHOST4;
      LinkedHashMap var6 = new LinkedHashMap();

      label88: {
         SocketException var10000;
         label92: {
            Enumeration var8;
            boolean var10001;
            try {
               var8 = NetworkInterface.getNetworkInterfaces();
            } catch (SocketException var12) {
               var10000 = var12;
               var10001 = false;
               break label92;
            }

            if (var8 == null) {
               break label88;
            }

            while(true) {
               try {
                  NetworkInterface var16;
                  InetAddress var19;
                  do {
                     Enumeration var9;
                     do {
                        if (!var8.hasMoreElements()) {
                           break label88;
                        }

                        var16 = (NetworkInterface)var8.nextElement();
                        var9 = SocketUtils.addressesFromNetworkInterface(var16);
                     } while(!var9.hasMoreElements());

                     var19 = (InetAddress)var9.nextElement();
                  } while(var19.isLoopbackAddress());

                  var6.put(var16, var19);
               } catch (SocketException var11) {
                  var10000 = var11;
                  var10001 = false;
                  break;
               }
            }
         }

         SocketException var7 = var10000;
         logger.warn("Failed to retrieve the list of available network interfaces", (Throwable)var7);
      }

      Iterator var18 = var6.entrySet().iterator();

      while(true) {
         boolean var1;
         byte[] var15;
         InetAddress var17;
         while(true) {
            NetworkInterface var20;
            do {
               boolean var3 = var18.hasNext();
               var1 = false;
               if (!var3) {
                  if (var4 == EmptyArrays.EMPTY_BYTES) {
                     return null;
                  }

                  if (var4.length != 6) {
                     var4 = Arrays.copyOf(var4, 8);
                  } else {
                     byte[] var13 = new byte[8];
                     System.arraycopy(var4, 0, var13, 0, 3);
                     var13[3] = -1;
                     var13[4] = -2;
                     System.arraycopy(var4, 3, var13, 5, 3);
                     var4 = var13;
                  }

                  return var4;
               }

               Map.Entry var14 = (Map.Entry)var18.next();
               var20 = (NetworkInterface)var14.getKey();
               var17 = (InetAddress)var14.getValue();
            } while(var20.isVirtual());

            try {
               var15 = SocketUtils.hardwareAddressFromNetworkInterface(var20);
               break;
            } catch (SocketException var10) {
               logger.debug("Failed to get the hardware address of a network interface: {}", var20, var10);
            }
         }

         boolean var0;
         label63: {
            int var2 = compareAddresses(var4, var15);
            if (var2 >= 0) {
               var0 = var1;
               if (var2 != 0) {
                  break label63;
               }

               var2 = compareAddresses((InetAddress)var5, (InetAddress)var17);
               if (var2 >= 0) {
                  var0 = var1;
                  if (var2 != 0) {
                     break label63;
                  }

                  var0 = var1;
                  if (var4.length >= var15.length) {
                     break label63;
                  }
               }
            }

            var0 = true;
         }

         if (var0) {
            var5 = var17;
            var4 = var15;
         }
      }
   }

   private static int compareAddresses(InetAddress var0, InetAddress var1) {
      return scoreAddress(var0) - scoreAddress(var1);
   }

   static int compareAddresses(byte[] var0, byte[] var1) {
      if (var1 != null && var1.length >= 6) {
         int var3 = var1.length;
         int var2 = 0;

         boolean var5;
         while(true) {
            if (var2 >= var3) {
               var5 = true;
               break;
            }

            byte var4 = var1[var2];
            if (var4 != 0 && var4 != 1) {
               var5 = false;
               break;
            }

            ++var2;
         }

         if (var5) {
            return 1;
         } else if ((var1[0] & 1) != 0) {
            return 1;
         } else if ((var1[0] & 2) == 0) {
            return var0.length != 0 && (var0[0] & 2) == 0 ? 0 : -1;
         } else {
            return var0.length != 0 && (var0[0] & 2) == 0 ? 1 : 0;
         }
      } else {
         return 1;
      }
   }

   public static byte[] defaultMachineId() {
      byte[] var1 = bestAvailableMac();
      byte[] var0 = var1;
      if (var1 == null) {
         var0 = new byte[8];
         PlatformDependent.threadLocalRandom().nextBytes(var0);
         logger.warn("Failed to find a usable hardware address from the network interfaces; using random bytes: {}", (Object)formatAddress(var0));
      }

      return var0;
   }

   public static String formatAddress(byte[] var0) {
      StringBuilder var3 = new StringBuilder(24);
      int var2 = var0.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         var3.append(String.format("%02x:", var0[var1] & 255));
      }

      return var3.substring(0, var3.length() - 1);
   }

   public static byte[] parseMAC(String var0) {
      int var2 = var0.length();
      char var1;
      byte[] var6;
      if (var2 != 17) {
         if (var2 != 23) {
            throw new IllegalArgumentException("value is not supported [MAC-48, EUI-48, EUI-64]");
         }

         var1 = var0.charAt(2);
         validateMacSeparator(var1);
         var6 = new byte[8];
      } else {
         var1 = var0.charAt(2);
         validateMacSeparator(var1);
         var6 = new byte[6];
      }

      int var4 = var6.length - 1;
      int var3 = 0;

      for(var2 = 0; var3 < var4; var2 += 3) {
         int var5 = var2 + 2;
         var6[var3] = StringUtil.decodeHexByte(var0, var2);
         if (var0.charAt(var5) != var1) {
            StringBuilder var7 = new StringBuilder();
            var7.append("expected separator '");
            var7.append(var1);
            var7.append(" but got '");
            var7.append(var0.charAt(var5));
            var7.append("' at index: ");
            var7.append(var5);
            throw new IllegalArgumentException(var7.toString());
         }

         ++var3;
      }

      var6[var4] = StringUtil.decodeHexByte(var0, var2);
      return var6;
   }

   private static int scoreAddress(InetAddress var0) {
      if (!var0.isAnyLocalAddress() && !var0.isLoopbackAddress()) {
         if (var0.isMulticastAddress()) {
            return 1;
         } else if (var0.isLinkLocalAddress()) {
            return 2;
         } else {
            return var0.isSiteLocalAddress() ? 3 : 4;
         }
      } else {
         return 0;
      }
   }

   private static void validateMacSeparator(char var0) {
      if (var0 != ':' && var0 != '-') {
         StringBuilder var1 = new StringBuilder();
         var1.append("unsupported separator: ");
         var1.append(var0);
         var1.append(" (expected: [:-])");
         throw new IllegalArgumentException(var1.toString());
      }
   }
}
