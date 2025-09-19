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
public class DatagramDnsQueryDecoder extends MessageToMessageDecoder<DatagramPacket> {
   private final DnsRecordDecoder recordDecoder;

   public DatagramDnsQueryDecoder() {
      this(DnsRecordDecoder.DEFAULT);
   }

   public DatagramDnsQueryDecoder(DnsRecordDecoder var1) {
      this.recordDecoder = (DnsRecordDecoder)ObjectUtil.checkNotNull(var1, "recordDecoder");
   }

   private void decodeQuestions(DnsQuery var1, ByteBuf var2, int var3) throws Exception {
      while(var3 > 0) {
         var1.addRecord(DnsSection.QUESTION, this.recordDecoder.decodeQuestion(var2));
         --var3;
      }

   }

   private void decodeRecords(DnsQuery var1, DnsSection var2, ByteBuf var3, int var4) throws Exception {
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

   private static DnsQuery newQuery(DatagramPacket var0, ByteBuf var1) {
      int var3 = var1.readUnsignedShort();
      int var2 = var1.readUnsignedShort();
      boolean var4 = true;
      if (var2 >> 15 != 1) {
         DatagramDnsQuery var5 = new DatagramDnsQuery((InetSocketAddress)var0.sender(), (InetSocketAddress)var0.recipient(), var3, DnsOpCode.valueOf((byte)(var2 >> 11 & 15)));
         if ((var2 >> 8 & 1) != 1) {
            var4 = false;
         }

         var5.setRecursionDesired(var4);
         var5.setZ(var2 >> 4 & 7);
         return var5;
      } else {
         throw new CorruptedFrameException("not a query");
      }
   }

   protected void decode(ChannelHandlerContext var1, DatagramPacket var2, List<Object> var3) throws Exception {
      ByteBuf var8 = (ByteBuf)var2.content();
      DnsQuery var11 = newQuery(var2, var8);

      try {
         int var6 = var8.readUnsignedShort();
         int var4 = var8.readUnsignedShort();
         int var5 = var8.readUnsignedShort();
         int var7 = var8.readUnsignedShort();
         this.decodeQuestions(var11, var8, var6);
         this.decodeRecords(var11, DnsSection.ANSWER, var8, var4);
         this.decodeRecords(var11, DnsSection.AUTHORITY, var8, var5);
         this.decodeRecords(var11, DnsSection.ADDITIONAL, var8, var7);
         var3.add(var11);
      } finally {
         var11.release();
      }
   }
}
