package io.netty.handler.codec.dns;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.socket.DatagramPacket;
import io.netty.handler.codec.CorruptedFrameException;
import io.netty.handler.codec.MessageToMessageDecoder;
import io.netty.util.internal.ObjectUtil;
import java.net.InetSocketAddress;
import java.util.List;

@ChannelHandler.Sharable
public class DatagramDnsResponseDecoder extends MessageToMessageDecoder<DatagramPacket> {
   private final DnsRecordDecoder recordDecoder;

   public DatagramDnsResponseDecoder() {
      this(DnsRecordDecoder.DEFAULT);
   }

   public DatagramDnsResponseDecoder(DnsRecordDecoder var1) {
      this.recordDecoder = (DnsRecordDecoder)ObjectUtil.checkNotNull(var1, "recordDecoder");
   }

   private void decodeQuestions(DnsResponse var1, ByteBuf var2, int var3) throws Exception {
      while(var3 > 0) {
         var1.addRecord(DnsSection.QUESTION, this.recordDecoder.decodeQuestion(var2));
         --var3;
      }

   }

   private void decodeRecords(DnsResponse var1, DnsSection var2, ByteBuf var3, int var4) throws Exception {
      while(true) {
         if (var4 > 0) {
            DnsRecord var5 = this.recordDecoder.decodeRecord(var3);
            if (var5 != null) {
               var1.addRecord(var2, var5);
               --var4;
               continue;
            }
         }

         return;
      }
   }

   private static DnsResponse newResponse(DatagramPacket var0, ByteBuf var1) {
      int var3 = var1.readUnsignedShort();
      int var2 = var1.readUnsignedShort();
      if (var2 >> 15 != 0) {
         DatagramDnsResponse var6 = new DatagramDnsResponse((InetSocketAddress)var0.sender(), (InetSocketAddress)var0.recipient(), var3, DnsOpCode.valueOf((byte)(var2 >> 11 & 15)), DnsResponseCode.valueOf((byte)(var2 & 15)));
         boolean var5 = true;
         boolean var4;
         if ((var2 >> 8 & 1) == 1) {
            var4 = true;
         } else {
            var4 = false;
         }

         var6.setRecursionDesired(var4);
         if ((var2 >> 10 & 1) == 1) {
            var4 = true;
         } else {
            var4 = false;
         }

         var6.setAuthoritativeAnswer(var4);
         if ((var2 >> 9 & 1) == 1) {
            var4 = true;
         } else {
            var4 = false;
         }

         var6.setTruncated(var4);
         if ((var2 >> 7 & 1) == 1) {
            var4 = var5;
         } else {
            var4 = false;
         }

         var6.setRecursionAvailable(var4);
         var6.setZ(var2 >> 4 & 7);
         return var6;
      } else {
         throw new CorruptedFrameException("not a response");
      }
   }

   protected void decode(ChannelHandlerContext var1, DatagramPacket var2, List<Object> var3) throws Exception {
      ByteBuf var10 = (ByteBuf)var2.content();
      DnsResponse var11 = newResponse(var2, var10);

      try {
         int var7 = var10.readUnsignedShort();
         int var5 = var10.readUnsignedShort();
         int var4 = var10.readUnsignedShort();
         int var6 = var10.readUnsignedShort();
         this.decodeQuestions(var11, var10, var7);
         this.decodeRecords(var11, DnsSection.ANSWER, var10, var5);
         this.decodeRecords(var11, DnsSection.AUTHORITY, var10, var4);
         this.decodeRecords(var11, DnsSection.ADDITIONAL, var10, var6);
         var3.add(var11);
      } finally {
         var11.release();
      }
   }
}
