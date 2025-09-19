package io.netty.handler.codec.haproxy;

import io.netty.buffer.ByteBuf;
import io.netty.util.ByteProcessor;
import io.netty.util.CharsetUtil;
import io.netty.util.NetUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class HAProxyMessage {
   private static final HAProxyMessage V1_UNKNOWN_MSG;
   private static final HAProxyMessage V2_LOCAL_MSG;
   private static final HAProxyMessage V2_UNKNOWN_MSG;
   private final HAProxyCommand command;
   private final String destinationAddress;
   private final int destinationPort;
   private final HAProxyProtocolVersion protocolVersion;
   private final HAProxyProxiedProtocol proxiedProtocol;
   private final String sourceAddress;
   private final int sourcePort;
   private final List<HAProxyTLV> tlvs;

   static {
      V1_UNKNOWN_MSG = new HAProxyMessage(HAProxyProtocolVersion.V1, HAProxyCommand.PROXY, HAProxyProxiedProtocol.UNKNOWN, (String)null, (String)null, 0, 0);
      V2_UNKNOWN_MSG = new HAProxyMessage(HAProxyProtocolVersion.V2, HAProxyCommand.PROXY, HAProxyProxiedProtocol.UNKNOWN, (String)null, (String)null, 0, 0);
      V2_LOCAL_MSG = new HAProxyMessage(HAProxyProtocolVersion.V2, HAProxyCommand.LOCAL, HAProxyProxiedProtocol.UNKNOWN, (String)null, (String)null, 0, 0);
   }

   private HAProxyMessage(HAProxyProtocolVersion var1, HAProxyCommand var2, HAProxyProxiedProtocol var3, String var4, String var5, int var6, int var7) {
      this(var1, var2, var3, var4, var5, var6, var7, Collections.emptyList());
   }

   private HAProxyMessage(HAProxyProtocolVersion var1, HAProxyCommand var2, HAProxyProxiedProtocol var3, String var4, String var5, int var6, int var7, List<HAProxyTLV> var8) {
      Objects.requireNonNull(var3, "proxiedProtocol");
      HAProxyProxiedProtocol.AddressFamily var9 = var3.addressFamily();
      checkAddress(var4, var9);
      checkAddress(var5, var9);
      checkPort(var6);
      checkPort(var7);
      this.protocolVersion = var1;
      this.command = var2;
      this.proxiedProtocol = var3;
      this.sourceAddress = var4;
      this.destinationAddress = var5;
      this.sourcePort = var6;
      this.destinationPort = var7;
      this.tlvs = Collections.unmodifiableList(var8);
   }

   private HAProxyMessage(HAProxyProtocolVersion var1, HAProxyCommand var2, HAProxyProxiedProtocol var3, String var4, String var5, String var6, String var7) {
      this(var1, var2, var3, var4, var5, portStringToInt(var6), portStringToInt(var7));
   }

   private static void checkAddress(String var0, HAProxyProxiedProtocol.AddressFamily var1) {
      Objects.requireNonNull(var1, "addrFamily");
      int var2 = null.$SwitchMap$io$netty$handler$codec$haproxy$HAProxyProxiedProtocol$AddressFamily[var1.ordinal()];
      StringBuilder var3;
      if (var2 != 1) {
         if (var2 != 2) {
            Objects.requireNonNull(var0, "address");
            var2 = null.$SwitchMap$io$netty$handler$codec$haproxy$HAProxyProxiedProtocol$AddressFamily[var1.ordinal()];
            if (var2 != 3) {
               if (var2 != 4) {
                  throw new Error();
               }

               if (!NetUtil.isValidIpV6Address(var0)) {
                  var3 = new StringBuilder();
                  var3.append("invalid IPv6 address: ");
                  var3.append(var0);
                  throw new HAProxyProtocolException(var3.toString());
               }
            } else if (!NetUtil.isValidIpV4Address(var0)) {
               var3 = new StringBuilder();
               var3.append("invalid IPv4 address: ");
               var3.append(var0);
               throw new HAProxyProtocolException(var3.toString());
            }

         }
      } else if (var0 != null) {
         var3 = new StringBuilder();
         var3.append("unable to validate an AF_UNSPEC address: ");
         var3.append(var0);
         throw new HAProxyProtocolException(var3.toString());
      }
   }

   private static void checkPort(int var0) {
      if (var0 < 0 || var0 > 65535) {
         StringBuilder var1 = new StringBuilder();
         var1.append("invalid port: ");
         var1.append(var0);
         var1.append(" (expected: 1 ~ 65535)");
         throw new HAProxyProtocolException(var1.toString());
      }
   }

   static HAProxyMessage decodeHeader(ByteBuf var0) {
      Objects.requireNonNull(var0, "header");
      int var3 = var0.readableBytes();
      int var2 = 16;
      StringBuilder var4;
      if (var3 >= 16) {
         var0.skipBytes(12);
         byte var1 = var0.readByte();

         HAProxyProtocolVersion var8;
         try {
            var8 = HAProxyProtocolVersion.valueOf(var1);
         } catch (IllegalArgumentException var12) {
            throw new HAProxyProtocolException(var12);
         }

         StringBuilder var13;
         if (var8 == HAProxyProtocolVersion.V2) {
            HAProxyCommand var7;
            try {
               var7 = HAProxyCommand.valueOf(var1);
            } catch (IllegalArgumentException var11) {
               throw new HAProxyProtocolException(var11);
            }

            if (var7 == HAProxyCommand.LOCAL) {
               return V2_LOCAL_MSG;
            } else {
               HAProxyProxiedProtocol var9;
               try {
                  var9 = HAProxyProxiedProtocol.valueOf(var0.readByte());
               } catch (IllegalArgumentException var10) {
                  throw new HAProxyProtocolException(var10);
               }

               if (var9 == HAProxyProxiedProtocol.UNKNOWN) {
                  return V2_UNKNOWN_MSG;
               } else {
                  var3 = var0.readUnsignedShort();
                  HAProxyProxiedProtocol.AddressFamily var14 = var9.addressFamily();
                  String var5;
                  String var6;
                  String var15;
                  if (var14 == HAProxyProxiedProtocol.AddressFamily.AF_UNIX) {
                     if (var3 < 216 || var0.readableBytes() < 216) {
                        var4 = new StringBuilder();
                        var4.append("incomplete UNIX socket address information: ");
                        var4.append(Math.min(var3, var0.readableBytes()));
                        var4.append(" bytes (expected: 216+ bytes)");
                        throw new HAProxyProtocolException(var4.toString());
                     }

                     var3 = var0.readerIndex();
                     var2 = var0.forEachByte(var3, 108, ByteProcessor.FIND_NUL);
                     if (var2 == -1) {
                        var2 = 108;
                     } else {
                        var2 -= var3;
                     }

                     var5 = var0.toString(var3, var2, CharsetUtil.US_ASCII);
                     var3 += 108;
                     var2 = var0.forEachByte(var3, 108, ByteProcessor.FIND_NUL);
                     if (var2 == -1) {
                        var2 = 108;
                     } else {
                        var2 -= var3;
                     }

                     var15 = var0.toString(var3, var2, CharsetUtil.US_ASCII);
                     var0.readerIndex(var3 + 108);
                     var2 = 0;
                     var3 = 0;
                     var6 = var15;
                  } else {
                     if (var14 == HAProxyProxiedProtocol.AddressFamily.AF_IPv4) {
                        if (var3 < 12 || var0.readableBytes() < 12) {
                           var4 = new StringBuilder();
                           var4.append("incomplete IPv4 address information: ");
                           var4.append(Math.min(var3, var0.readableBytes()));
                           var4.append(" bytes (expected: 12+ bytes)");
                           throw new HAProxyProtocolException(var4.toString());
                        }

                        var2 = 4;
                     } else {
                        if (var14 != HAProxyProxiedProtocol.AddressFamily.AF_IPv6) {
                           var13 = new StringBuilder();
                           var13.append("unable to parse address information (unknown address family: ");
                           var13.append(var14);
                           var13.append(')');
                           throw new HAProxyProtocolException(var13.toString());
                        }

                        if (var3 < 36 || var0.readableBytes() < 36) {
                           var4 = new StringBuilder();
                           var4.append("incomplete IPv6 address information: ");
                           var4.append(Math.min(var3, var0.readableBytes()));
                           var4.append(" bytes (expected: 36+ bytes)");
                           throw new HAProxyProtocolException(var4.toString());
                        }
                     }

                     var15 = ipBytesToString(var0, var2);
                     var6 = ipBytesToString(var0, var2);
                     var2 = var0.readUnsignedShort();
                     var3 = var0.readUnsignedShort();
                     var5 = var15;
                  }

                  return new HAProxyMessage(var8, var7, var9, var5, var6, var2, var3, readTlvs(var0));
               }
            }
         } else {
            var13 = new StringBuilder();
            var13.append("version 1 unsupported: 0x");
            var13.append(Integer.toHexString(var1));
            throw new HAProxyProtocolException(var13.toString());
         }
      } else {
         var4 = new StringBuilder();
         var4.append("incomplete header: ");
         var4.append(var0.readableBytes());
         var4.append(" bytes (expected: 16+ bytes)");
         throw new HAProxyProtocolException(var4.toString());
      }
   }

   static HAProxyMessage decodeHeader(String var0) {
      if (var0 != null) {
         String[] var2 = var0.split(" ");
         int var1 = var2.length;
         StringBuilder var6;
         if (var1 >= 2) {
            StringBuilder var5;
            if ("PROXY".equals(var2[0])) {
               HAProxyProxiedProtocol var3;
               try {
                  var3 = HAProxyProxiedProtocol.valueOf(var2[1]);
               } catch (IllegalArgumentException var4) {
                  throw new HAProxyProtocolException(var4);
               }

               if (var3 != HAProxyProxiedProtocol.TCP4 && var3 != HAProxyProxiedProtocol.TCP6 && var3 != HAProxyProxiedProtocol.UNKNOWN) {
                  var5 = new StringBuilder();
                  var5.append("unsupported v1 proxied protocol: ");
                  var5.append(var2[1]);
                  throw new HAProxyProtocolException(var5.toString());
               } else if (var3 == HAProxyProxiedProtocol.UNKNOWN) {
                  return V1_UNKNOWN_MSG;
               } else if (var1 == 6) {
                  return new HAProxyMessage(HAProxyProtocolVersion.V1, HAProxyCommand.PROXY, var3, var2[2], var2[3], var2[4], var2[5]);
               } else {
                  var6 = new StringBuilder();
                  var6.append("invalid TCP4/6 header: ");
                  var6.append(var0);
                  var6.append(" (expected: 6 parts)");
                  throw new HAProxyProtocolException(var6.toString());
               }
            } else {
               var5 = new StringBuilder();
               var5.append("unknown identifier: ");
               var5.append(var2[0]);
               throw new HAProxyProtocolException(var5.toString());
            }
         } else {
            var6 = new StringBuilder();
            var6.append("invalid header: ");
            var6.append(var0);
            var6.append(" (expected: 'PROXY' and proxied protocol values)");
            throw new HAProxyProtocolException(var6.toString());
         }
      } else {
         throw new HAProxyProtocolException("header");
      }
   }

   private static String ipBytesToString(ByteBuf var0, int var1) {
      StringBuilder var2 = new StringBuilder();
      if (var1 == 4) {
         var2.append(var0.readByte() & 255);
         var2.append('.');
         var2.append(var0.readByte() & 255);
         var2.append('.');
         var2.append(var0.readByte() & 255);
         var2.append('.');
         var2.append(var0.readByte() & 255);
      } else {
         var2.append(Integer.toHexString(var0.readUnsignedShort()));
         var2.append(':');
         var2.append(Integer.toHexString(var0.readUnsignedShort()));
         var2.append(':');
         var2.append(Integer.toHexString(var0.readUnsignedShort()));
         var2.append(':');
         var2.append(Integer.toHexString(var0.readUnsignedShort()));
         var2.append(':');
         var2.append(Integer.toHexString(var0.readUnsignedShort()));
         var2.append(':');
         var2.append(Integer.toHexString(var0.readUnsignedShort()));
         var2.append(':');
         var2.append(Integer.toHexString(var0.readUnsignedShort()));
         var2.append(':');
         var2.append(Integer.toHexString(var0.readUnsignedShort()));
      }

      return var2.toString();
   }

   private static int portStringToInt(String var0) {
      int var1;
      StringBuilder var2;
      try {
         var1 = Integer.parseInt(var0);
      } catch (NumberFormatException var4) {
         var2 = new StringBuilder();
         var2.append("invalid port: ");
         var2.append(var0);
         throw new HAProxyProtocolException(var2.toString(), var4);
      }

      if (var1 > 0 && var1 <= 65535) {
         return var1;
      } else {
         var2 = new StringBuilder();
         var2.append("invalid port: ");
         var2.append(var0);
         var2.append(" (expected: 1 ~ 65535)");
         throw new HAProxyProtocolException(var2.toString());
      }
   }

   private static HAProxyTLV readNextTLV(ByteBuf var0) {
      if (var0.readableBytes() < 4) {
         return null;
      } else {
         byte var1 = var0.readByte();
         HAProxyTLV.Type var3 = HAProxyTLV.Type.typeForByteValue(var1);
         int var2 = var0.readUnsignedShort();
         switch (null.$SwitchMap$io$netty$handler$codec$haproxy$HAProxyTLV$Type[var3.ordinal()]) {
            case 1:
               ByteBuf var7 = var0.retainedSlice(var0.readerIndex(), var2);
               ByteBuf var4 = var0.readSlice(var2);
               var1 = var4.readByte();
               var2 = var4.readInt();
               if (var4.readableBytes() < 4) {
                  return new HAProxySSLTLV(var2, var1, Collections.emptyList(), var7);
               }

               ArrayList var6 = new ArrayList(4);

               do {
                  HAProxyTLV var5 = readNextTLV(var4);
                  if (var5 == null) {
                     break;
                  }

                  var6.add(var5);
               } while(var4.readableBytes() >= 4);

               return new HAProxySSLTLV(var2, var1, var6, var7);
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
               return new HAProxyTLV(var3, var1, var0.readRetainedSlice(var2));
            default:
               return null;
         }
      }
   }

   private static List<HAProxyTLV> readTlvs(ByteBuf var0) {
      HAProxyTLV var1 = readNextTLV(var0);
      if (var1 == null) {
         return Collections.emptyList();
      } else {
         ArrayList var3 = new ArrayList(4);

         HAProxyTLV var2;
         do {
            var3.add(var1);
            if (var1 instanceof HAProxySSLTLV) {
               var3.addAll(((HAProxySSLTLV)var1).encapsulatedTLVs());
            }

            var2 = readNextTLV(var0);
            var1 = var2;
         } while(var2 != null);

         return var3;
      }
   }

   public HAProxyCommand command() {
      return this.command;
   }

   public String destinationAddress() {
      return this.destinationAddress;
   }

   public int destinationPort() {
      return this.destinationPort;
   }

   public HAProxyProtocolVersion protocolVersion() {
      return this.protocolVersion;
   }

   public HAProxyProxiedProtocol proxiedProtocol() {
      return this.proxiedProtocol;
   }

   public String sourceAddress() {
      return this.sourceAddress;
   }

   public int sourcePort() {
      return this.sourcePort;
   }

   public List<HAProxyTLV> tlvs() {
      return this.tlvs;
   }
}
