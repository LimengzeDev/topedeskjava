package io.netty.handler.codec.dns;

import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.CorruptedFrameException;
import io.netty.util.CharsetUtil;

public class DefaultDnsRecordDecoder implements DnsRecordDecoder {
   static final String ROOT = ".";

   protected DefaultDnsRecordDecoder() {
   }

   public static String decodeName(ByteBuf var0) {
      int var4 = var0.writerIndex();
      int var1 = var0.readableBytes();
      if (var1 == 0) {
         return ".";
      } else {
         StringBuilder var6 = new StringBuilder(var1 << 1);
         int var2 = -1;
         var1 = 0;

         while(var0.isReadable()) {
            short var5 = var0.readUnsignedByte();
            boolean var3;
            if ((var5 & 192) == 192) {
               var3 = true;
            } else {
               var3 = false;
            }

            if (var3) {
               int var7 = var2;
               if (var2 == -1) {
                  var7 = var0.readerIndex() + 1;
               }

               if (!var0.isReadable()) {
                  throw new CorruptedFrameException("truncated pointer in a name");
               }

               var2 = (var5 & 63) << 8 | var0.readUnsignedByte();
               if (var2 >= var4) {
                  throw new CorruptedFrameException("name has an out-of-range pointer");
               }

               var0.readerIndex(var2);
               var1 += 2;
               if (var1 >= var4) {
                  throw new CorruptedFrameException("name contains a loop.");
               }

               var2 = var7;
            } else {
               if (var5 == 0) {
                  break;
               }

               if (!var0.isReadable(var5)) {
                  throw new CorruptedFrameException("truncated label in a name");
               }

               var6.append(var0.toString(var0.readerIndex(), var5, CharsetUtil.UTF_8));
               var6.append('.');
               var0.skipBytes(var5);
            }
         }

         if (var2 != -1) {
            var0.readerIndex(var2);
         }

         if (var6.length() == 0) {
            return ".";
         } else {
            if (var6.charAt(var6.length() - 1) != '.') {
               var6.append('.');
            }

            return var6.toString();
         }
      }
   }

   protected String decodeName0(ByteBuf var1) {
      return decodeName(var1);
   }

   public final DnsQuestion decodeQuestion(ByteBuf var1) throws Exception {
      return new DefaultDnsQuestion(decodeName(var1), DnsRecordType.valueOf(var1.readUnsignedShort()), var1.readUnsignedShort());
   }

   public final <T extends DnsRecord> T decodeRecord(ByteBuf var1) throws Exception {
      int var3 = var1.readerIndex();
      String var9 = decodeName(var1);
      int var6 = var1.writerIndex();
      if (var6 - var3 < 10) {
         var1.readerIndex(var3);
         return null;
      } else {
         DnsRecordType var10 = DnsRecordType.valueOf(var1.readUnsignedShort());
         int var4 = var1.readUnsignedShort();
         long var7 = var1.readUnsignedInt();
         int var2 = var1.readUnsignedShort();
         int var5 = var1.readerIndex();
         if (var6 - var5 < var2) {
            var1.readerIndex(var3);
            return null;
         } else {
            DnsRecord var11 = this.decodeRecord(var9, var10, var4, var7, var1, var5, var2);
            var1.readerIndex(var5 + var2);
            return var11;
         }
      }
   }

   protected DnsRecord decodeRecord(String var1, DnsRecordType var2, int var3, long var4, ByteBuf var6, int var7, int var8) throws Exception {
      return (DnsRecord)(var2 == DnsRecordType.PTR ? new DefaultDnsPtrRecord(var1, var3, var4, this.decodeName0(var6.duplicate().setIndex(var7, var7 + var8))) : new DefaultDnsRawRecord(var1, var2, var3, var4, var6.retainedDuplicate().setIndex(var7, var7 + var8)));
   }
}
