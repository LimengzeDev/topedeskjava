package io.netty.handler.codec.dns;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.channel.socket.InternetProtocolFamily;
import io.netty.handler.codec.UnsupportedMessageTypeException;
import io.netty.util.internal.StringUtil;

public class DefaultDnsRecordEncoder implements DnsRecordEncoder {
   private static final int PREFIX_MASK = 7;

   protected DefaultDnsRecordEncoder() {
   }

   static int calculateEcsAddressLength(int var0, int var1) {
      byte var2;
      if (var1 != 0) {
         var2 = 1;
      } else {
         var2 = 0;
      }

      return (var0 >>> 3) + var2;
   }

   private void encodeOptEcsRecord(DnsOptEcsRecord var1, ByteBuf var2) throws Exception {
      this.encodeRecord0(var1, var2);
      int var4 = var1.sourcePrefixLength();
      int var5 = var1.scopePrefixLength();
      int var3 = var4 & 7;
      byte[] var9 = var1.address();
      int var6 = var9.length << 3;
      if (var6 >= var4 && var4 >= 0) {
         InternetProtocolFamily var11;
         if (var9.length == 4) {
            var11 = InternetProtocolFamily.IPv4;
         } else {
            var11 = InternetProtocolFamily.IPv6;
         }

         short var8 = (short)var11.addressNumber();
         var6 = calculateEcsAddressLength(var4, var3);
         int var7 = var6 + 8;
         var2.writeShort(var7);
         var2.writeShort(8);
         var2.writeShort(var7 - 4);
         var2.writeShort(var8);
         var2.writeByte(var4);
         var2.writeByte(var5);
         if (var3 > 0) {
            var4 = var6 - 1;
            var2.writeBytes((byte[])var9, 0, var4);
            var2.writeByte(padWithZeros(var9[var4], var3));
         } else {
            var2.writeBytes((byte[])var9, 0, var6);
         }

      } else {
         StringBuilder var10 = new StringBuilder();
         var10.append(var4);
         var10.append(": ");
         var10.append(var4);
         var10.append(" (expected: 0 >= ");
         var10.append(var6);
         var10.append(')');
         throw new IllegalArgumentException(var10.toString());
      }
   }

   private void encodeOptPseudoRecord(DnsOptPseudoRecord var1, ByteBuf var2) throws Exception {
      this.encodeRecord0(var1, var2);
      var2.writeShort(0);
   }

   private void encodePtrRecord(DnsPtrRecord var1, ByteBuf var2) throws Exception {
      this.encodeRecord0(var1, var2);
      this.encodeName(var1.hostname(), var2);
   }

   private void encodeRawRecord(DnsRawRecord var1, ByteBuf var2) throws Exception {
      this.encodeRecord0(var1, var2);
      ByteBuf var4 = var1.content();
      int var3 = var4.readableBytes();
      var2.writeShort(var3);
      var2.writeBytes(var4, var4.readerIndex(), var3);
   }

   private void encodeRecord0(DnsRecord var1, ByteBuf var2) throws Exception {
      this.encodeName(var1.name(), var2);
      var2.writeShort(var1.type().intValue());
      var2.writeShort(var1.dnsClass());
      var2.writeInt((int)var1.timeToLive());
   }

   private static byte padWithZeros(byte var0, int var1) {
      switch (var1) {
         case 0:
            return 0;
         case 1:
            var1 = var0 & 128;
            break;
         case 2:
            var1 = var0 & 192;
            break;
         case 3:
            var1 = var0 & 224;
            break;
         case 4:
            var1 = var0 & 240;
            break;
         case 5:
            var1 = var0 & 248;
            break;
         case 6:
            var1 = var0 & 252;
            break;
         case 7:
            var1 = var0 & 254;
            break;
         case 8:
            return var0;
         default:
            StringBuilder var2 = new StringBuilder();
            var2.append("lowOrderBitsToPreserve: ");
            var2.append(var1);
            throw new IllegalArgumentException(var2.toString());
      }

      return (byte)var1;
   }

   protected void encodeName(String var1, ByteBuf var2) throws Exception {
      if (".".equals(var1)) {
         var2.writeByte(0);
      } else {
         String[] var7 = var1.split("\\.");
         int var4 = var7.length;

         for(int var3 = 0; var3 < var4; ++var3) {
            String var6 = var7[var3];
            int var5 = var6.length();
            if (var5 == 0) {
               break;
            }

            var2.writeByte(var5);
            ByteBufUtil.writeAscii((ByteBuf)var2, var6);
         }

         var2.writeByte(0);
      }
   }

   public final void encodeQuestion(DnsQuestion var1, ByteBuf var2) throws Exception {
      this.encodeName(var1.name(), var2);
      var2.writeShort(var1.type().intValue());
      var2.writeShort(var1.dnsClass());
   }

   public void encodeRecord(DnsRecord var1, ByteBuf var2) throws Exception {
      if (var1 instanceof DnsQuestion) {
         this.encodeQuestion((DnsQuestion)var1, var2);
      } else if (var1 instanceof DnsPtrRecord) {
         this.encodePtrRecord((DnsPtrRecord)var1, var2);
      } else if (var1 instanceof DnsOptEcsRecord) {
         this.encodeOptEcsRecord((DnsOptEcsRecord)var1, var2);
      } else if (var1 instanceof DnsOptPseudoRecord) {
         this.encodeOptPseudoRecord((DnsOptPseudoRecord)var1, var2);
      } else {
         if (!(var1 instanceof DnsRawRecord)) {
            throw new UnsupportedMessageTypeException(StringUtil.simpleClassName((Object)var1));
         }

         this.encodeRawRecord((DnsRawRecord)var1, var2);
      }

   }
}
