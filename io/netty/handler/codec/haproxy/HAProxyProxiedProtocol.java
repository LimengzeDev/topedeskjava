package io.netty.handler.codec.haproxy;

public enum HAProxyProxiedProtocol {
   private static final HAProxyProxiedProtocol[] $VALUES;
   TCP4,
   TCP6,
   UDP4,
   UDP6,
   UNIX_DGRAM,
   UNIX_STREAM,
   UNKNOWN;

   private final AddressFamily addressFamily;
   private final byte byteValue;
   private final TransportProtocol transportProtocol;

   static {
      HAProxyProxiedProtocol var5 = new HAProxyProxiedProtocol("UNKNOWN", 0, (byte)0, HAProxyProxiedProtocol.AddressFamily.AF_UNSPEC, HAProxyProxiedProtocol.TransportProtocol.UNSPEC);
      UNKNOWN = var5;
      HAProxyProxiedProtocol var2 = new HAProxyProxiedProtocol("TCP4", 1, (byte)17, HAProxyProxiedProtocol.AddressFamily.AF_IPv4, HAProxyProxiedProtocol.TransportProtocol.STREAM);
      TCP4 = var2;
      HAProxyProxiedProtocol var3 = new HAProxyProxiedProtocol("TCP6", 2, (byte)33, HAProxyProxiedProtocol.AddressFamily.AF_IPv6, HAProxyProxiedProtocol.TransportProtocol.STREAM);
      TCP6 = var3;
      HAProxyProxiedProtocol var0 = new HAProxyProxiedProtocol("UDP4", 3, (byte)18, HAProxyProxiedProtocol.AddressFamily.AF_IPv4, HAProxyProxiedProtocol.TransportProtocol.DGRAM);
      UDP4 = var0;
      HAProxyProxiedProtocol var6 = new HAProxyProxiedProtocol("UDP6", 4, (byte)34, HAProxyProxiedProtocol.AddressFamily.AF_IPv6, HAProxyProxiedProtocol.TransportProtocol.DGRAM);
      UDP6 = var6;
      HAProxyProxiedProtocol var1 = new HAProxyProxiedProtocol("UNIX_STREAM", 5, (byte)49, HAProxyProxiedProtocol.AddressFamily.AF_UNIX, HAProxyProxiedProtocol.TransportProtocol.STREAM);
      UNIX_STREAM = var1;
      HAProxyProxiedProtocol var4 = new HAProxyProxiedProtocol("UNIX_DGRAM", 6, (byte)50, HAProxyProxiedProtocol.AddressFamily.AF_UNIX, HAProxyProxiedProtocol.TransportProtocol.DGRAM);
      UNIX_DGRAM = var4;
      $VALUES = new HAProxyProxiedProtocol[]{var5, var2, var3, var0, var6, var1, var4};
   }

   private HAProxyProxiedProtocol(byte var3, AddressFamily var4, TransportProtocol var5) {
      this.byteValue = var3;
      this.addressFamily = var4;
      this.transportProtocol = var5;
   }

   public static HAProxyProxiedProtocol valueOf(byte var0) {
      if (var0 != 0) {
         if (var0 != 17) {
            if (var0 != 18) {
               if (var0 != 33) {
                  if (var0 != 34) {
                     if (var0 != 49) {
                        if (var0 == 50) {
                           return UNIX_DGRAM;
                        } else {
                           StringBuilder var1 = new StringBuilder();
                           var1.append("unknown transport protocol + address family: ");
                           var1.append(var0 & 255);
                           throw new IllegalArgumentException(var1.toString());
                        }
                     } else {
                        return UNIX_STREAM;
                     }
                  } else {
                     return UDP6;
                  }
               } else {
                  return TCP6;
               }
            } else {
               return UDP4;
            }
         } else {
            return TCP4;
         }
      } else {
         return UNKNOWN;
      }
   }

   public AddressFamily addressFamily() {
      return this.addressFamily;
   }

   public byte byteValue() {
      return this.byteValue;
   }

   public TransportProtocol transportProtocol() {
      return this.transportProtocol;
   }

   public static enum AddressFamily {
      private static final AddressFamily[] $VALUES;
      AF_IPv4,
      AF_IPv6,
      AF_UNIX,
      AF_UNSPEC;

      private static final byte FAMILY_MASK = -16;
      private final byte byteValue;

      static {
         AddressFamily var3 = new AddressFamily("AF_UNSPEC", 0, (byte)0);
         AF_UNSPEC = var3;
         AddressFamily var2 = new AddressFamily("AF_IPv4", 1, (byte)16);
         AF_IPv4 = var2;
         AddressFamily var1 = new AddressFamily("AF_IPv6", 2, (byte)32);
         AF_IPv6 = var1;
         AddressFamily var0 = new AddressFamily("AF_UNIX", 3, (byte)48);
         AF_UNIX = var0;
         $VALUES = new AddressFamily[]{var3, var2, var1, var0};
      }

      private AddressFamily(byte var3) {
         this.byteValue = var3;
      }

      public static AddressFamily valueOf(byte var0) {
         int var1 = var0 & -16;
         var0 = (byte)var1;
         if (var0 != 0) {
            if (var0 != 16) {
               if (var0 != 32) {
                  if (var0 == 48) {
                     return AF_UNIX;
                  } else {
                     StringBuilder var2 = new StringBuilder();
                     var2.append("unknown address family: ");
                     var2.append(var1);
                     throw new IllegalArgumentException(var2.toString());
                  }
               } else {
                  return AF_IPv6;
               }
            } else {
               return AF_IPv4;
            }
         } else {
            return AF_UNSPEC;
         }
      }

      public byte byteValue() {
         return this.byteValue;
      }
   }

   public static enum TransportProtocol {
      private static final TransportProtocol[] $VALUES;
      DGRAM,
      STREAM;

      private static final byte TRANSPORT_MASK = 15;
      UNSPEC;

      private final byte transportByte;

      static {
         TransportProtocol var1 = new TransportProtocol("UNSPEC", 0, (byte)0);
         UNSPEC = var1;
         TransportProtocol var0 = new TransportProtocol("STREAM", 1, (byte)1);
         STREAM = var0;
         TransportProtocol var2 = new TransportProtocol("DGRAM", 2, (byte)2);
         DGRAM = var2;
         $VALUES = new TransportProtocol[]{var1, var0, var2};
      }

      private TransportProtocol(byte var3) {
         this.transportByte = var3;
      }

      public static TransportProtocol valueOf(byte var0) {
         int var1 = var0 & 15;
         var0 = (byte)var1;
         if (var0 != 0) {
            if (var0 != 1) {
               if (var0 == 2) {
                  return DGRAM;
               } else {
                  StringBuilder var2 = new StringBuilder();
                  var2.append("unknown transport protocol: ");
                  var2.append(var1);
                  throw new IllegalArgumentException(var2.toString());
               }
            } else {
               return STREAM;
            }
         } else {
            return UNSPEC;
         }
      }

      public byte byteValue() {
         return this.transportByte;
      }
   }
}
