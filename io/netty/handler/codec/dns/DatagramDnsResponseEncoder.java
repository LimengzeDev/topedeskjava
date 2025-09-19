package io.netty.handler.codec.dns;

import io.netty.buffer.ByteBuf;
import io.netty.channel.AddressedEnvelope;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.socket.DatagramPacket;
import io.netty.handler.codec.MessageToMessageEncoder;
import io.netty.util.internal.ObjectUtil;
import java.net.InetSocketAddress;
import java.util.List;

@ChannelHandler.Sharable
public class DatagramDnsResponseEncoder extends MessageToMessageEncoder<AddressedEnvelope<DnsResponse, InetSocketAddress>> {
   private final DnsRecordEncoder recordEncoder;

   public DatagramDnsResponseEncoder() {
      this(DnsRecordEncoder.DEFAULT);
   }

   public DatagramDnsResponseEncoder(DnsRecordEncoder var1) {
      this.recordEncoder = (DnsRecordEncoder)ObjectUtil.checkNotNull(var1, "recordEncoder");
   }

   private static void encodeHeader(DnsResponse var0, ByteBuf var1) {
      var1.writeShort(var0.id());
      int var3 = (var0.opCode().byteValue() & 255) << 11 | '耀';
      int var2 = var3;
      if (var0.isAuthoritativeAnswer()) {
         var2 = var3 | 1024;
      }

      var3 = var2;
      if (var0.isTruncated()) {
         var3 = var2 | 512;
      }

      var2 = var3;
      if (var0.isRecursionDesired()) {
         var2 = var3 | 256;
      }

      var3 = var2;
      if (var0.isRecursionAvailable()) {
         var3 = var2 | 128;
      }

      var1.writeShort(var3 | var0.z() << 4 | var0.code().intValue());
      var1.writeShort(var0.count(DnsSection.QUESTION));
      var1.writeShort(var0.count(DnsSection.ANSWER));
      var1.writeShort(var0.count(DnsSection.AUTHORITY));
      var1.writeShort(var0.count(DnsSection.ADDITIONAL));
   }

   private void encodeQuestions(DnsResponse var1, ByteBuf var2) throws Exception {
      int var4 = var1.count(DnsSection.QUESTION);

      for(int var3 = 0; var3 < var4; ++var3) {
         this.recordEncoder.encodeQuestion((DnsQuestion)var1.recordAt(DnsSection.QUESTION, var3), var2);
      }

   }

   private void encodeRecords(DnsResponse var1, DnsSection var2, ByteBuf var3) throws Exception {
      int var5 = var1.count(var2);

      for(int var4 = 0; var4 < var5; ++var4) {
         this.recordEncoder.encodeRecord(var1.recordAt(var2, var4), var3);
      }

   }

   protected ByteBuf allocateBuffer(ChannelHandlerContext var1, AddressedEnvelope<DnsResponse, InetSocketAddress> var2) throws Exception {
      return var1.alloc().ioBuffer(1024);
   }

   protected void encode(ChannelHandlerContext var1, AddressedEnvelope<DnsResponse, InetSocketAddress> var2, List<Object> var3) throws Exception {
      InetSocketAddress var5 = (InetSocketAddress)var2.recipient();
      DnsResponse var4 = (DnsResponse)var2.content();
      ByteBuf var9 = this.allocateBuffer(var1, var2);
      boolean var7 = false;

      try {
         var7 = true;
         encodeHeader(var4, var9);
         this.encodeQuestions(var4, var9);
         this.encodeRecords(var4, DnsSection.ANSWER, var9);
         this.encodeRecords(var4, DnsSection.AUTHORITY, var9);
         this.encodeRecords(var4, DnsSection.ADDITIONAL, var9);
         var7 = false;
      } finally {
         if (var7) {
            var9.release();
         }
      }

      var3.add(new DatagramPacket(var9, var5, (InetSocketAddress)null));
   }
}
