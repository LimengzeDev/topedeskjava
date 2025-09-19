package io.netty.channel.epoll;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.channel.socket.DatagramPacket;
import io.netty.channel.unix.IovArray;
import io.netty.channel.unix.Limits;
import io.netty.channel.unix.NativeInetAddress;
import io.netty.util.concurrent.FastThreadLocal;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;

final class NativeDatagramPacketArray implements ChannelOutboundBuffer.MessageProcessor {
   private static final FastThreadLocal<NativeDatagramPacketArray> ARRAY = new FastThreadLocal<NativeDatagramPacketArray>() {
      protected NativeDatagramPacketArray initialValue() throws Exception {
         return new NativeDatagramPacketArray();
      }

      protected void onRemoval(NativeDatagramPacketArray var1) throws Exception {
         NativeDatagramPacket[] var4 = var1.packets;
         int var3 = var4.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            var4[var2].release();
         }

      }
   };
   private int count;
   private final NativeDatagramPacket[] packets;

   private NativeDatagramPacketArray() {
      this.packets = new NativeDatagramPacket[Limits.UIO_MAX_IOV];
      int var1 = 0;

      while(true) {
         NativeDatagramPacket[] var2 = this.packets;
         if (var1 >= var2.length) {
            return;
         }

         var2[var1] = new NativeDatagramPacket();
         ++var1;
      }
   }

   // $FF: synthetic method
   NativeDatagramPacketArray(Object var1) {
      this();
   }

   static NativeDatagramPacketArray getInstance(ChannelOutboundBuffer var0) throws Exception {
      NativeDatagramPacketArray var1 = (NativeDatagramPacketArray)ARRAY.get();
      var1.count = 0;
      var0.forEachFlushedMessage(var1);
      return var1;
   }

   boolean add(DatagramPacket var1) {
      if (this.count == this.packets.length) {
         return false;
      } else {
         ByteBuf var2 = (ByteBuf)var1.content();
         if (var2.readableBytes() == 0) {
            return true;
         } else if (!this.packets[this.count].init(var2, (InetSocketAddress)var1.recipient())) {
            return false;
         } else {
            ++this.count;
            return true;
         }
      }
   }

   int count() {
      return this.count;
   }

   NativeDatagramPacket[] packets() {
      return this.packets;
   }

   public boolean processMessage(Object var1) throws Exception {
      boolean var2;
      if (var1 instanceof DatagramPacket && this.add((DatagramPacket)var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   static final class NativeDatagramPacket {
      private byte[] addr;
      private final IovArray array = new IovArray();
      private int count;
      private long memoryAddress;
      private int port;
      private int scopeId;

      private boolean init(ByteBuf var1, InetSocketAddress var2) {
         this.array.clear();
         if (!this.array.add(var1)) {
            return false;
         } else {
            this.memoryAddress = this.array.memoryAddress(0);
            this.count = this.array.count();
            InetAddress var3 = var2.getAddress();
            if (var3 instanceof Inet6Address) {
               this.addr = var3.getAddress();
               this.scopeId = ((Inet6Address)var3).getScopeId();
            } else {
               this.addr = NativeInetAddress.ipv4MappedIpv6Address(var3.getAddress());
               this.scopeId = 0;
            }

            this.port = var2.getPort();
            return true;
         }
      }

      private void release() {
         this.array.release();
      }
   }
}
