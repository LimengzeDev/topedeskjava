package io.netty.util;

import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.SocketUtils;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;

public final class NetUtil {
   private static final int IPV4_MAX_CHAR_BETWEEN_SEPARATOR = 3;
   private static final boolean IPV4_PREFERRED;
   private static final int IPV4_SEPARATORS = 3;
   private static final boolean IPV6_ADDRESSES_PREFERRED;
   private static final int IPV6_BYTE_COUNT = 16;
   private static final int IPV6_MAX_CHAR_BETWEEN_SEPARATOR = 4;
   private static final int IPV6_MAX_CHAR_COUNT = 39;
   private static final int IPV6_MAX_SEPARATORS = 8;
   private static final int IPV6_MIN_SEPARATORS = 2;
   private static final int IPV6_WORD_COUNT = 8;
   public static final InetAddress LOCALHOST;
   public static final Inet4Address LOCALHOST4;
   public static final Inet6Address LOCALHOST6;
   public static final NetworkInterface LOOPBACK_IF;
   public static final int SOMAXCONN;
   private static final InternalLogger logger;

   static {
      boolean var0 = SystemPropertyUtil.getBoolean("java.net.preferIPv4Stack", false);
      IPV4_PREFERRED = var0;
      boolean var1 = SystemPropertyUtil.getBoolean("java.net.preferIPv6Addresses", false);
      IPV6_ADDRESSES_PREFERRED = var1;
      InternalLogger var2 = InternalLoggerFactory.getInstance(NetUtil.class);
      logger = var2;
      var2.debug("-Djava.net.preferIPv4Stack: {}", (Object)var0);
      var2.debug("-Djava.net.preferIPv6Addresses: {}", (Object)var1);
      NetworkInterface var3 = null;

      Object var7;
      try {
         var7 = (Inet4Address)InetAddress.getByAddress("localhost", new byte[]{127, 0, 0, 1});
      } catch (Exception var27) {
         PlatformDependent.throwException(var27);
         var7 = null;
      }

      LOCALHOST4 = (Inet4Address)var7;

      Object var8;
      try {
         var8 = (Inet6Address)InetAddress.getByAddress("localhost", new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1});
      } catch (Exception var26) {
         PlatformDependent.throwException(var26);
         var8 = null;
      }

      LOCALHOST6 = (Inet6Address)var8;
      ArrayList var5 = new ArrayList();

      NetworkInterface var4;
      SocketException var10000;
      boolean var10001;
      label372: {
         label376: {
            Enumeration var40;
            try {
               var40 = NetworkInterface.getNetworkInterfaces();
            } catch (SocketException var39) {
               var10000 = var39;
               var10001 = false;
               break label376;
            }

            if (var40 == null) {
               break label372;
            }

            while(true) {
               try {
                  do {
                     if (!var40.hasMoreElements()) {
                        break label372;
                     }

                     var4 = (NetworkInterface)var40.nextElement();
                  } while(!SocketUtils.addressesFromNetworkInterface(var4).hasMoreElements());

                  var5.add(var4);
               } catch (SocketException var38) {
                  var10000 = var38;
                  var10001 = false;
                  break;
               }
            }
         }

         SocketException var41 = var10000;
         logger.warn("Failed to retrieve the list of available network interfaces", (Throwable)var41);
      }

      Iterator var6 = var5.iterator();

      InetAddress var42;
      label353:
      while(true) {
         if (var6.hasNext()) {
            var4 = (NetworkInterface)var6.next();
            Enumeration var9 = SocketUtils.addressesFromNetworkInterface(var4);

            do {
               if (!var9.hasMoreElements()) {
                  continue label353;
               }

               var42 = (InetAddress)var9.nextElement();
            } while(!var42.isLoopbackAddress());

            var3 = var4;
            break;
         }

         var42 = null;
         break;
      }

      NetworkInterface var48 = var3;
      InetAddress var44 = var42;
      if (var3 == null) {
         label377: {
            var4 = var3;
            InetAddress var49 = var42;

            NetworkInterface var45;
            InetAddress var46;
            label340: {
               SocketException var43;
               label339: {
                  label338: {
                     Iterator var10;
                     try {
                        var10 = var5.iterator();
                     } catch (SocketException var35) {
                        var10000 = var35;
                        var10001 = false;
                        break label338;
                     }

                     while(true) {
                        var45 = var3;
                        var46 = var42;
                        var4 = var3;
                        var49 = var42;

                        label379: {
                           try {
                              if (!var10.hasNext()) {
                                 break label379;
                              }
                           } catch (SocketException var37) {
                              var10000 = var37;
                              var10001 = false;
                              break;
                           }

                           var4 = var3;
                           var49 = var42;

                           try {
                              var45 = (NetworkInterface)var10.next();
                           } catch (SocketException var34) {
                              var10000 = var34;
                              var10001 = false;
                              break;
                           }

                           var4 = var3;
                           var49 = var42;

                           try {
                              if (!var45.isLoopback()) {
                                 continue;
                              }
                           } catch (SocketException var36) {
                              var10000 = var36;
                              var10001 = false;
                              break;
                           }

                           var4 = var3;
                           var49 = var42;

                           Enumeration var47;
                           try {
                              var47 = SocketUtils.addressesFromNetworkInterface(var45);
                           } catch (SocketException var33) {
                              var10000 = var33;
                              var10001 = false;
                              break;
                           }

                           var4 = var3;
                           var49 = var42;

                           try {
                              var0 = var47.hasMoreElements();
                           } catch (SocketException var32) {
                              var10000 = var32;
                              var10001 = false;
                              break;
                           }

                           if (!var0) {
                              continue;
                           }

                           try {
                              var46 = (InetAddress)var47.nextElement();
                           } catch (SocketException var31) {
                              var43 = var31;
                              var48 = var45;
                              break label339;
                           }
                        }

                        var48 = var45;
                        var44 = var46;
                        if (var45 != null) {
                           break label377;
                        }

                        var4 = var45;
                        var49 = var46;

                        try {
                           logger.warn("Failed to find the loopback interface");
                           break label340;
                        } catch (SocketException var30) {
                           var10000 = var30;
                           var10001 = false;
                           break;
                        }
                     }
                  }

                  var43 = var10000;
                  var42 = var49;
                  var48 = var4;
               }

               logger.warn("Failed to find the loopback interface", (Throwable)var43);
               var44 = var42;
               break label377;
            }

            var48 = var45;
            var44 = var46;
         }
      }

      label302: {
         if (var48 != null) {
            logger.debug("Loopback interface: {} ({}, {})", var48.getName(), var48.getDisplayName(), var44.getHostAddress());
         } else if (var44 == null) {
            label380: {
               boolean var25 = false;

               label297: {
                  label296: {
                     label295: {
                        try {
                           var25 = true;
                           if (NetworkInterface.getByInetAddress(LOCALHOST6) != null) {
                              logger.debug("Using hard-coded IPv6 localhost address: {}", var8);
                              var25 = false;
                              break label296;
                           }

                           var25 = false;
                           break label295;
                        } catch (Exception var28) {
                           var25 = false;
                        } finally {
                           if (var25) {
                              if (var44 == null) {
                                 logger.debug("Using hard-coded IPv4 localhost address: {}", var7);
                              }

                           }
                        }

                        if (var44 != null) {
                           break label380;
                        }
                        break label297;
                     }

                     var8 = var44;
                  }

                  if (var8 != null) {
                     var7 = var8;
                     break label302;
                  }
               }

               logger.debug("Using hard-coded IPv4 localhost address: {}", var7);
               break label302;
            }
         }

         var7 = var44;
      }

      LOOPBACK_IF = var48;
      LOCALHOST = (InetAddress)var7;
      SOMAXCONN = (Integer)AccessController.doPrivileged(new PrivilegedAction<Integer>() {
         public Integer run() {
            // $FF: Couldn't be decompiled
         }
      });
   }

   private NetUtil() {
   }

   // $FF: synthetic method
   static InternalLogger access$000() {
      return logger;
   }

   // $FF: synthetic method
   static Integer access$100(String var0) throws IOException {
      return sysctlGetInt(var0);
   }

   public static String bytesToIpAddress(byte[] var0) {
      return bytesToIpAddress(var0, 0, var0.length);
   }

   public static String bytesToIpAddress(byte[] var0, int var1, int var2) {
      if (var2 != 4) {
         if (var2 == 16) {
            return toAddressString(var0, var1, false);
         } else {
            StringBuilder var4 = new StringBuilder();
            var4.append("length: ");
            var4.append(var2);
            var4.append(" (expected: 4 or 16)");
            throw new IllegalArgumentException(var4.toString());
         }
      } else {
         StringBuilder var3 = new StringBuilder(15);
         var3.append(var0[var1] & 255);
         var3.append('.');
         var3.append(var0[var1 + 1] & 255);
         var3.append('.');
         var3.append(var0[var1 + 2] & 255);
         var3.append('.');
         var3.append(var0[var1 + 3] & 255);
         return var3.toString();
      }
   }

   public static byte[] createByteArrayFromIpAddressString(String var0) {
      if (isValidIpV4Address(var0)) {
         return validIpV4ToBytes(var0);
      } else if (isValidIpV6Address(var0)) {
         String var2 = var0;
         if (var0.charAt(0) == '[') {
            var2 = var0.substring(1, var0.length() - 1);
         }

         int var1 = var2.indexOf(37);
         var0 = var2;
         if (var1 >= 0) {
            var0 = var2.substring(0, var1);
         }

         return getIPv6ByName(var0, true);
      } else {
         return null;
      }
   }

   private static int decimalDigit(String var0, int var1) {
      return var0.charAt(var1) - 48;
   }

   public static Inet6Address getByName(CharSequence var0) {
      return getByName(var0, true);
   }

   public static Inet6Address getByName(CharSequence var0, boolean var1) {
      byte[] var3 = getIPv6ByName(var0, var1);
      if (var3 == null) {
         return null;
      } else {
         try {
            Inet6Address var4 = Inet6Address.getByAddress((String)null, var3, -1);
            return var4;
         } catch (UnknownHostException var2) {
            throw new RuntimeException(var2);
         }
      }
   }

   public static String getHostname(InetSocketAddress var0) {
      String var1;
      if (PlatformDependent.javaVersion() >= 7) {
         var1 = var0.getHostString();
      } else {
         var1 = var0.getHostName();
      }

      return var1;
   }

   private static byte[] getIPv6ByName(CharSequence var0, boolean var1) {
      byte[] var20 = new byte[16];
      int var18 = var0.length();
      int var4 = 0;
      int var5 = 0;
      int var7 = 0;
      int var10 = -1;
      int var6 = 0;
      int var12 = 0;
      int var3 = 0;
      int var9 = 0;

      boolean var8;
      int var11;
      int var13;
      int var22;
      for(var8 = false; var4 < var18; var10 = var11) {
         label346: {
            char var2 = var0.charAt(var4);
            boolean var23;
            if (var2 != '.') {
               if (var2 != ':') {
                  if (!isValidHexChar(var2) || var7 > 0 && !isValidNumericChar(var2)) {
                     return null;
                  }

                  if (var10 < 0) {
                     var11 = var4;
                  } else {
                     var11 = var10;
                     if (var4 - var10 > 4) {
                        return null;
                     }
                  }

                  var9 += StringUtil.decodeHexNibble(var2) << (var4 - var11 << 2);
                  break label346;
               }

               int var16 = var6 + 1;
               var10 = var4 - var10;
               if (var10 > 4 || var7 > 0 || var16 > 8) {
                  return null;
               }

               var6 = var12 + 1;
               if (var6 >= 16) {
                  return null;
               }

               int var19 = var9 << (4 - var10 << 2);
               int var14 = var3;
               if (var3 > 0) {
                  var14 = var3 - 2;
               }

               var20[var12] = (byte)((var19 & 15) << 4 | var19 >> 4 & 15);
               int var15 = var6 + 1;
               var20[var6] = (byte)((var19 >> 8 & 15) << 4 | var19 >> 12 & 15);
               int var17 = var4 + 1;
               var11 = var4;
               var13 = var5;
               var12 = var7;
               var6 = var16;
               var9 = var15;
               var3 = var14;
               var23 = var8;
               if (var17 < var18) {
                  var11 = var4;
                  var13 = var5;
                  var12 = var7;
                  var6 = var16;
                  var9 = var15;
                  var3 = var14;
                  var23 = var8;
                  if (var0.charAt(var17) == ':') {
                     var3 = var17 + 1;
                     if (var5 != 0 || var3 < var18 && var0.charAt(var3) == ':') {
                        return null;
                     }

                     var6 = var16 + 1;
                     boolean var21;
                     if (var6 == 2 && var19 == 0) {
                        var21 = true;
                     } else {
                        var21 = false;
                     }

                     var23 = var21;
                     var3 = 16 - var15 - 2;
                     var13 = var15;
                     var11 = var17;
                     var12 = var7;
                     var9 = var15;
                  }
               }
            } else {
               label347: {
                  ++var7;
                  var11 = var4 - var10;
                  if (var11 <= 3 && var10 >= 0 && var7 <= 3 && (var6 <= 0 || var12 + var3 >= 12) && var4 + 1 < var18 && var12 < 16 && (var7 != 1 || var1 && (var12 == 0 || isValidIPv4Mapped(var20, var12, var5, var3)) && (var11 != 3 || isValidNumericChar(var0.charAt(var4 - 1)) && isValidNumericChar(var0.charAt(var4 - 2)) && isValidNumericChar(var0.charAt(var4 - 3))) && (var11 != 2 || isValidNumericChar(var0.charAt(var4 - 1)) && isValidNumericChar(var0.charAt(var4 - 2))) && (var11 != 1 || isValidNumericChar(var0.charAt(var4 - 1))))) {
                     var9 <<= 3 - var11 << 2;
                     var9 = (var9 & 15) * 100 + (var9 >> 4 & 15) * 10 + (var9 >> 8 & 15);
                     if (var9 >= 0 && var9 <= 255) {
                        var20[var12] = (byte)var9;
                        var9 = var12 + 1;
                        var11 = var4;
                        var13 = var5;
                        var12 = var7;
                        var23 = var8;
                        break label347;
                     }
                  }

                  return null;
               }
            }

            byte var25 = -1;
            var22 = 0;
            var4 = var11;
            var5 = var13;
            var7 = var12;
            var11 = var25;
            var12 = var9;
            var9 = var22;
            var8 = var23;
         }

         ++var4;
      }

      boolean var24;
      if (var5 > 0) {
         var24 = true;
      } else {
         var24 = false;
      }

      if (var7 > 0) {
         if (var10 > 0 && var4 - var10 > 3 || var7 != 3 || var12 >= 16) {
            return null;
         }

         if (var6 == 0) {
            var3 = 12;
         } else {
            if (var6 < 2 || (var24 || var6 != 6 || var0.charAt(0) == ':') && (!var24 || var6 >= 8 || var0.charAt(0) == ':' && var5 > 2)) {
               return null;
            }

            var3 -= 2;
         }

         var4 = var9 << (3 - (var4 - var10) << 2);
         var6 = (var4 & 15) * 100 + (var4 >> 4 & 15) * 10 + (var4 >> 8 & 15);
         if (var6 < 0 || var6 > 255) {
            return null;
         }

         var4 = var12 + 1;
         var20[var12] = (byte)var6;
      } else {
         var13 = var18 - 1;
         if (var10 > 0 && var4 - var10 > 4 || var6 < 2 || !var24 && (var6 + 1 != 8 || var0.charAt(0) == ':' || var0.charAt(var13) == ':') || var24 && (var6 > 8 || var6 == 8 && (var5 <= 2 && var0.charAt(0) != ':' || var5 >= 14 && var0.charAt(var13) != ':'))) {
            return null;
         }

         var11 = var12 + 1;
         if (var11 >= 16 || var10 < 0 && var0.charAt(var13 - 1) != ':' || var5 > 2 && var0.charAt(0) == ':') {
            return null;
         }

         if (var10 >= 0) {
            var6 = var4 - var10;
            var4 = var9;
            if (var6 <= 4) {
               var4 = var9 << (4 - var6 << 2);
            }
         } else {
            var4 = var9;
         }

         var20[var12] = (byte)(var4 >> 4 & 15 | (var4 & 15) << 4);
         var6 = var11 + 1;
         var20[var11] = (byte)((var4 >> 8 & 15) << 4 | var4 >> 12 & 15);
         var4 = var6;
      }

      var9 = var4 + var3;
      if (!var8 && var9 < 16) {
         for(var4 = 0; var4 < var3; ++var4) {
            var22 = var4 + var5;
            var6 = var22 + var3;
            if (var6 >= 16) {
               break;
            }

            var20[var6] = var20[var22];
            var20[var22] = 0;
         }
      } else {
         var6 = var4;
         var3 = var5;
         if (var9 >= 16) {
            var3 = var5 + 1;
            var6 = var4;
         }

         while(var6 < 16) {
            for(var4 = 15; var4 >= var3; --var4) {
               var20[var4] = var20[var4 - 1];
            }

            var20[var4] = 0;
            ++var3;
            ++var6;
         }
      }

      if (var7 > 0) {
         var20[11] = -1;
         var20[10] = -1;
      }

      return var20;
   }

   private static boolean inRangeEndExclusive(int var0, int var1, int var2) {
      boolean var3;
      if (var0 >= var1 && var0 < var2) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public static String intToIpAddress(int var0) {
      StringBuilder var1 = new StringBuilder(15);
      var1.append(var0 >> 24 & 255);
      var1.append('.');
      var1.append(var0 >> 16 & 255);
      var1.append('.');
      var1.append(var0 >> 8 & 255);
      var1.append('.');
      var1.append(var0 & 255);
      return var1.toString();
   }

   private static byte ipv4WordToByte(String var0, int var1, int var2) {
      int var3 = decimalDigit(var0, var1);
      ++var1;
      if (var1 == var2) {
         return (byte)var3;
      } else {
         var3 = var3 * 10 + decimalDigit(var0, var1);
         ++var1;
         return var1 == var2 ? (byte)var3 : (byte)(var3 * 10 + decimalDigit(var0, var1));
      }
   }

   public static boolean isIpV4StackPreferred() {
      return IPV4_PREFERRED;
   }

   public static boolean isIpV6AddressesPreferred() {
      return IPV6_ADDRESSES_PREFERRED;
   }

   private static boolean isValidHexChar(char var0) {
      boolean var1;
      if ((var0 < '0' || var0 > '9') && (var0 < 'A' || var0 > 'F') && (var0 < 'a' || var0 > 'f')) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private static boolean isValidIPv4Mapped(byte[] var0, int var1, int var2, int var3) {
      boolean var5 = true;
      boolean var4;
      if (var3 + var2 >= 14) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var1 <= 12 && var1 >= 2 && (!var4 || var2 < 12) && isValidIPv4MappedSeparators(var0[var1 - 1], var0[var1 - 2], var4) && PlatformDependent.isZero(var0, 0, var1 - 3)) {
         var4 = var5;
      } else {
         var4 = false;
      }

      return var4;
   }

   private static boolean isValidIPv4MappedChar(char var0) {
      boolean var1;
      if (var0 != 'f' && var0 != 'F') {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private static boolean isValidIPv4MappedSeparators(byte var0, byte var1, boolean var2) {
      if (var0 != var1 || var0 != 0 && (var2 || var1 != -1)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   private static boolean isValidIpV4Address(AsciiString var0, int var1, int var2) {
      int var3 = var2 - var1;
      boolean var4 = true;
      if (var3 <= 15 && var3 >= 7) {
         var3 = var0.indexOf('.', var1 + 1);
         if (var3 > 0 && isValidIpV4Word(var0, var1, var3)) {
            var1 = var3 + 2;
            var3 = var0.indexOf('.', var1);
            if (var3 > 0 && isValidIpV4Word(var0, var1 - 1, var3)) {
               var3 += 2;
               var1 = var0.indexOf('.', var3);
               if (var1 > 0 && isValidIpV4Word(var0, var3 - 1, var1) && isValidIpV4Word(var0, var1 + 1, var2)) {
                  return var4;
               }
            }
         }
      }

      var4 = false;
      return var4;
   }

   public static boolean isValidIpV4Address(CharSequence var0) {
      return isValidIpV4Address((CharSequence)var0, 0, var0.length());
   }

   private static boolean isValidIpV4Address(CharSequence var0, int var1, int var2) {
      boolean var3;
      if (var0 instanceof String) {
         var3 = isValidIpV4Address((String)var0, var1, var2);
      } else if (var0 instanceof AsciiString) {
         var3 = isValidIpV4Address((AsciiString)var0, var1, var2);
      } else {
         var3 = isValidIpV4Address0(var0, var1, var2);
      }

      return var3;
   }

   public static boolean isValidIpV4Address(String var0) {
      return isValidIpV4Address((String)var0, 0, var0.length());
   }

   private static boolean isValidIpV4Address(String var0, int var1, int var2) {
      int var3 = var2 - var1;
      boolean var4 = true;
      if (var3 <= 15 && var3 >= 7) {
         var3 = var0.indexOf(46, var1 + 1);
         if (var3 > 0 && isValidIpV4Word(var0, var1, var3)) {
            var3 += 2;
            var1 = var0.indexOf(46, var3);
            if (var1 > 0 && isValidIpV4Word(var0, var3 - 1, var1)) {
               var1 += 2;
               var3 = var0.indexOf(46, var1);
               if (var3 > 0 && isValidIpV4Word(var0, var1 - 1, var3) && isValidIpV4Word(var0, var3 + 1, var2)) {
                  return var4;
               }
            }
         }
      }

      var4 = false;
      return var4;
   }

   private static boolean isValidIpV4Address0(CharSequence var0, int var1, int var2) {
      int var3 = var2 - var1;
      boolean var4 = true;
      if (var3 <= 15 && var3 >= 7) {
         var3 = AsciiString.indexOf(var0, '.', var1 + 1);
         if (var3 > 0 && isValidIpV4Word(var0, var1, var3)) {
            var1 = var3 + 2;
            var3 = AsciiString.indexOf(var0, '.', var1);
            if (var3 > 0 && isValidIpV4Word(var0, var1 - 1, var3)) {
               var3 += 2;
               var1 = AsciiString.indexOf(var0, '.', var3);
               if (var1 > 0 && isValidIpV4Word(var0, var3 - 1, var1) && isValidIpV4Word(var0, var1 + 1, var2)) {
                  return var4;
               }
            }
         }
      }

      var4 = false;
      return var4;
   }

   private static boolean isValidIpV4Word(CharSequence var0, int var1, int var2) {
      int var3 = var2 - var1;
      boolean var6 = false;
      boolean var5 = false;
      boolean var4 = var6;
      if (var3 >= 1) {
         var4 = var6;
         if (var3 <= 3) {
            char var8 = var0.charAt(var1);
            if (var8 < '0') {
               var4 = var6;
            } else {
               if (var3 == 3) {
                  char var9 = var0.charAt(var1 + 1);
                  var4 = var5;
                  if (var9 >= '0') {
                     char var7 = var0.charAt(var1 + 2);
                     var4 = var5;
                     if (var7 >= '0') {
                        if (var8 > '1' || var9 > '9' || var7 > '9') {
                           var4 = var5;
                           if (var8 != '2') {
                              return var4;
                           }

                           var4 = var5;
                           if (var9 > '5') {
                              return var4;
                           }

                           if (var7 > '5') {
                              var4 = var5;
                              if (var9 >= '5') {
                                 return var4;
                              }

                              var4 = var5;
                              if (var7 > '9') {
                                 return var4;
                              }
                           }
                        }

                        var4 = true;
                     }
                  }

                  return var4;
               }

               var4 = var6;
               if (var8 <= '9') {
                  if (var3 != 1) {
                     var4 = var6;
                     if (!isValidNumericChar(var0.charAt(var1 + 1))) {
                        return var4;
                     }
                  }

                  var4 = true;
               }
            }
         }
      }

      return var4;
   }

   public static boolean isValidIpV6Address(CharSequence var0) {
      int var2 = var0.length();
      int var7 = 2;
      boolean var10 = false;
      boolean var11 = false;
      if (var2 < 2) {
         return false;
      } else {
         int var4 = var0.charAt(0);
         int var3;
         if (var4 == 91) {
            --var2;
            if (var0.charAt(var2) != ']') {
               return false;
            }

            var4 = var0.charAt(1);
            var3 = 1;
         } else {
            var3 = 0;
         }

         int var5;
         if (var4 == 58) {
            if (var0.charAt(var3 + 1) != ':') {
               return false;
            }

            var4 = var3 + 2;
            var5 = var3;
            var3 = var4;
         } else {
            var7 = 0;
            var5 = -1;
         }

         var4 = var3;
         int var6 = 0;

         int var8;
         while(true) {
            var8 = var2;
            if (var4 >= var2) {
               break;
            }

            char var1 = var0.charAt(var4);
            if (isValidHexChar(var1)) {
               if (var6 >= 4) {
                  return false;
               }

               ++var6;
            } else {
               if (var1 == '%') {
                  var8 = var4;
                  break;
               }

               if (var1 == '.') {
                  if ((var5 >= 0 || var7 == 6) && (var7 != 7 || var5 < var3) && var7 <= 7) {
                     var6 = var4 - var6;
                     var5 = var6 - 2;
                     var4 = var5;
                     if (isValidIPv4MappedChar(var0.charAt(var5))) {
                        if (!isValidIPv4MappedChar(var0.charAt(var5 - 1)) || !isValidIPv4MappedChar(var0.charAt(var5 - 2)) || !isValidIPv4MappedChar(var0.charAt(var5 - 3))) {
                           return false;
                        }

                        var4 = var5 - 5;
                     }

                     while(var4 >= var3) {
                        char var12 = var0.charAt(var4);
                        if (var12 != '0' && var12 != ':') {
                           return false;
                        }

                        --var4;
                     }

                     var3 = AsciiString.indexOf(var0, '%', var6 + 7);
                     if (var3 >= 0) {
                        var2 = var3;
                     }

                     return isValidIpV4Address(var0, var6, var2);
                  }

                  return false;
               }

               if (var1 != ':') {
                  return false;
               }

               if (var7 > 7) {
                  return false;
               }

               var8 = var4 - 1;
               if (var0.charAt(var8) == ':') {
                  if (var5 >= 0) {
                     return false;
                  }

                  var5 = var8;
               } else {
                  var6 = 0;
               }

               ++var7;
            }

            ++var4;
         }

         boolean var9;
         if (var5 < 0) {
            var9 = var11;
            if (var7 == 7) {
               var9 = var11;
               if (var6 > 0) {
                  var9 = true;
               }
            }

            return var9;
         } else {
            if (var5 + 2 != var8) {
               var9 = var10;
               if (var6 <= 0) {
                  return var9;
               }

               if (var7 >= 8) {
                  var9 = var10;
                  if (var5 > var3) {
                     return var9;
                  }
               }
            }

            var9 = true;
            return var9;
         }
      }
   }

   public static boolean isValidIpV6Address(String var0) {
      return isValidIpV6Address((CharSequence)var0);
   }

   private static boolean isValidNumericChar(char var0) {
      boolean var1;
      if (var0 >= '0' && var0 <= '9') {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static StringBuilder newSocketAddressStringBuilder(String var0, String var1, boolean var2) {
      int var3 = var0.length();
      StringBuilder var4;
      if (var2) {
         var4 = new StringBuilder(var3 + 1 + var1.length());
         var4.append(var0);
         return var4;
      } else {
         var4 = new StringBuilder(var3 + 3 + var1.length());
         if (var3 > 1 && var0.charAt(0) == '[' && var0.charAt(var3 - 1) == ']') {
            var4.append(var0);
            return var4;
         } else {
            var4.append('[');
            var4.append(var0);
            var4.append(']');
            return var4;
         }
      }
   }

   private static Integer sysctlGetInt(String var0) throws IOException {
      Process var2 = (new ProcessBuilder(new String[]{"sysctl", var0})).start();

      Throwable var47;
      Throwable var10000;
      label532: {
         BufferedReader var49;
         boolean var10001;
         try {
            InputStream var3 = var2.getInputStream();
            InputStreamReader var4 = new InputStreamReader(var3);
            var49 = new BufferedReader(var4);
         } catch (Throwable var46) {
            var10000 = var46;
            var10001 = false;
            break label532;
         }

         label533: {
            Integer var48;
            label534: {
               label522: {
                  int var1;
                  String var50;
                  try {
                     var50 = var49.readLine();
                     if (!var50.startsWith(var0)) {
                        break label522;
                     }

                     var1 = var50.length() - 1;
                  } catch (Throwable var45) {
                     var10000 = var45;
                     var10001 = false;
                     break label533;
                  }

                  while(true) {
                     try {
                        if (var1 <= var0.length()) {
                           break;
                        }

                        if (!Character.isDigit(var50.charAt(var1))) {
                           var48 = Integer.valueOf(var50.substring(var1 + 1, var50.length()));
                           break label534;
                        }
                     } catch (Throwable var44) {
                        var10000 = var44;
                        var10001 = false;
                        break label533;
                     }

                     --var1;
                  }
               }

               try {
                  var49.close();
               } catch (Throwable var43) {
                  var10000 = var43;
                  var10001 = false;
                  break label532;
               }

               if (var2 != null) {
                  var2.destroy();
               }

               return null;
            }

            try {
               var49.close();
            } catch (Throwable var42) {
               var10000 = var42;
               var10001 = false;
               break label532;
            }

            if (var2 != null) {
               var2.destroy();
            }

            return var48;
         }

         var47 = var10000;

         label499:
         try {
            var49.close();
            throw var47;
         } catch (Throwable var41) {
            var10000 = var41;
            var10001 = false;
            break label499;
         }
      }

      var47 = var10000;
      if (var2 != null) {
         var2.destroy();
      }

      throw var47;
   }

   public static String toAddressString(InetAddress var0) {
      return toAddressString(var0, false);
   }

   public static String toAddressString(InetAddress var0, boolean var1) {
      if (var0 instanceof Inet4Address) {
         return var0.getHostAddress();
      } else if (var0 instanceof Inet6Address) {
         return toAddressString(var0.getAddress(), 0, var1);
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Unhandled type: ");
         var2.append(var0);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   private static String toAddressString(byte[] var0, int var1, boolean var2) {
      int[] var13 = new int[8];
      int var3 = var1;

      while(true) {
         byte var9 = 1;
         byte var11 = 1;
         int var4;
         int var5;
         if (var3 >= var1 + 8) {
            byte var12 = -1;
            boolean var10 = false;
            var5 = 0;
            var4 = -1;
            var1 = 0;

            int var7;
            for(var3 = -1; var5 < 8; var3 = var7) {
               int var6;
               int var8;
               if (var13[var5] == 0) {
                  var6 = var4;
                  var8 = var1;
                  var7 = var3;
                  if (var4 < 0) {
                     var6 = var5;
                     var8 = var1;
                     var7 = var3;
                  }
               } else {
                  var6 = var4;
                  var8 = var1;
                  var7 = var3;
                  if (var4 >= 0) {
                     var6 = var5 - var4;
                     if (var6 > var1) {
                        var1 = var6;
                     } else {
                        var4 = var3;
                     }

                     var6 = -1;
                     var7 = var4;
                     var8 = var1;
                  }
               }

               ++var5;
               var4 = var6;
               var1 = var8;
            }

            label92: {
               if (var4 >= 0) {
                  var5 -= var4;
                  if (var5 > var1) {
                     var1 = var5;
                     break label92;
                  }
               }

               var4 = var3;
            }

            if (var1 == 1) {
               var1 = 0;
               var3 = var12;
            } else {
               var3 = var4;
            }

            var5 = var1 + var3;
            StringBuilder var14 = new StringBuilder(39);
            if (var5 < 0) {
               var14.append(Integer.toHexString(var13[0]));

               for(var1 = var11; var1 < 8; ++var1) {
                  var14.append(':');
                  var14.append(Integer.toHexString(var13[var1]));
               }
            } else {
               boolean var15;
               if (inRangeEndExclusive(0, var3, var5)) {
                  var14.append("::");
                  var1 = var9;
                  var15 = var10;
                  if (var2) {
                     var1 = var9;
                     var15 = var10;
                     if (var5 == 5) {
                        var1 = var9;
                        var15 = var10;
                        if (var13[5] == 65535) {
                           var15 = true;
                           var1 = var9;
                        }
                     }
                  }
               } else {
                  var14.append(Integer.toHexString(var13[0]));
                  var15 = var10;
                  var1 = var9;
               }

               for(; var1 < 8; ++var1) {
                  if (inRangeEndExclusive(var1, var3, var5)) {
                     if (!inRangeEndExclusive(var1 - 1, var3, var5)) {
                        var14.append("::");
                     }
                  } else {
                     if (!inRangeEndExclusive(var1 - 1, var3, var5)) {
                        if (var15 && var1 != 6) {
                           var14.append('.');
                        } else {
                           var14.append(':');
                        }
                     }

                     if (var15 && var1 > 5) {
                        var14.append(var13[var1] >> 8);
                        var14.append('.');
                        var14.append(var13[var1] & 255);
                     } else {
                        var14.append(Integer.toHexString(var13[var1]));
                     }
                  }
               }
            }

            return var14.toString();
         }

         var4 = var3 << 1;
         var5 = var0[var4];
         var13[var3] = var0[var4 + 1] & 255 | (var5 & 255) << 8;
         ++var3;
      }
   }

   public static String toSocketAddressString(String var0, int var1) {
      String var2 = String.valueOf(var1);
      StringBuilder var3 = newSocketAddressStringBuilder(var0, var2, isValidIpV6Address(var0) ^ true);
      var3.append(':');
      var3.append(var2);
      return var3.toString();
   }

   public static String toSocketAddressString(InetSocketAddress var0) {
      String var1 = String.valueOf(var0.getPort());
      StringBuilder var3;
      if (var0.isUnresolved()) {
         String var2 = getHostname(var0);
         var3 = newSocketAddressStringBuilder(var2, var1, isValidIpV6Address(var2) ^ true);
      } else {
         InetAddress var4 = var0.getAddress();
         var3 = newSocketAddressStringBuilder(toAddressString(var4), var1, var4 instanceof Inet4Address);
      }

      var3.append(':');
      var3.append(var1);
      return var3.toString();
   }

   static byte[] validIpV4ToBytes(String var0) {
      int var4 = var0.indexOf(46, 1);
      byte var1 = ipv4WordToByte(var0, 0, var4);
      int var3 = var0.indexOf(46, var4 + 2);
      byte var2 = ipv4WordToByte(var0, var4 + 1, var3);
      var4 = var0.indexOf(46, var3 + 2);
      return new byte[]{var1, var2, ipv4WordToByte(var0, var3 + 1, var4), ipv4WordToByte(var0, var4 + 1, var0.length())};
   }
}
