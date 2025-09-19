package io.netty.handler.codec.spdy;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import java.nio.ByteOrder;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

public class SpdyFrameEncoder {
   private final int version;

   public SpdyFrameEncoder(SpdyVersion var1) {
      Objects.requireNonNull(var1, "spdyVersion");
      this.version = var1.getVersion();
   }

   private void writeControlFrameHeader(ByteBuf var1, int var2, byte var3, int var4) {
      var1.writeShort(this.version | '耀');
      var1.writeShort(var2);
      var1.writeByte(var3);
      var1.writeMedium(var4);
   }

   public ByteBuf encodeDataFrame(ByteBufAllocator var1, int var2, boolean var3, ByteBuf var4) {
      int var5 = var4.readableBytes();
      ByteBuf var6 = var1.ioBuffer(var5 + 8).order(ByteOrder.BIG_ENDIAN);
      var6.writeInt(var2 & Integer.MAX_VALUE);
      var6.writeByte(var3);
      var6.writeMedium(var5);
      var6.writeBytes(var4, var4.readerIndex(), var5);
      return var6;
   }

   public ByteBuf encodeGoAwayFrame(ByteBufAllocator var1, int var2, int var3) {
      ByteBuf var4 = var1.ioBuffer(16).order(ByteOrder.BIG_ENDIAN);
      this.writeControlFrameHeader(var4, 7, (byte)0, 8);
      var4.writeInt(var2);
      var4.writeInt(var3);
      return var4;
   }

   public ByteBuf encodeHeadersFrame(ByteBufAllocator var1, int var2, boolean var3, ByteBuf var4) {
      int var5 = var4.readableBytes();
      int var6 = var5 + 4;
      ByteBuf var7 = var1.ioBuffer(var6 + 8).order(ByteOrder.BIG_ENDIAN);
      this.writeControlFrameHeader(var7, 8, var3, var6);
      var7.writeInt(var2);
      var7.writeBytes(var4, var4.readerIndex(), var5);
      return var7;
   }

   public ByteBuf encodePingFrame(ByteBufAllocator var1, int var2) {
      ByteBuf var3 = var1.ioBuffer(12).order(ByteOrder.BIG_ENDIAN);
      this.writeControlFrameHeader(var3, 6, (byte)0, 4);
      var3.writeInt(var2);
      return var3;
   }

   public ByteBuf encodeRstStreamFrame(ByteBufAllocator var1, int var2, int var3) {
      ByteBuf var4 = var1.ioBuffer(16).order(ByteOrder.BIG_ENDIAN);
      this.writeControlFrameHeader(var4, 3, (byte)0, 8);
      var4.writeInt(var2);
      var4.writeInt(var3);
      return var4;
   }

   public ByteBuf encodeSettingsFrame(ByteBufAllocator var1, SpdySettingsFrame var2) {
      Set var6 = var2.ids();
      int var4 = var6.size();
      byte var3 = var2.clearPreviouslyPersistedSettings();
      int var5 = var4 * 8 + 4;
      ByteBuf var8 = var1.ioBuffer(var5 + 8).order(ByteOrder.BIG_ENDIAN);
      this.writeControlFrameHeader(var8, 4, var3, var5);
      var8.writeInt(var4);
      Iterator var11 = var6.iterator();

      while(var11.hasNext()) {
         Integer var7 = (Integer)var11.next();
         byte var9 = 0;
         if (var2.isPersistValue(var7)) {
            var9 = (byte)1;
         }

         byte var10 = var9;
         if (var2.isPersisted(var7)) {
            var10 = (byte)(var9 | 2);
         }

         var8.writeByte(var10);
         var8.writeMedium(var7);
         var8.writeInt(var2.getValue(var7));
      }

      return var8;
   }

   public ByteBuf encodeSynReplyFrame(ByteBufAllocator var1, int var2, boolean var3, ByteBuf var4) {
      int var5 = var4.readableBytes();
      int var6 = var5 + 4;
      ByteBuf var7 = var1.ioBuffer(var6 + 8).order(ByteOrder.BIG_ENDIAN);
      this.writeControlFrameHeader(var7, 2, var3, var6);
      var7.writeInt(var2);
      var7.writeBytes(var4, var4.readerIndex(), var5);
      return var7;
   }

   public ByteBuf encodeSynStreamFrame(ByteBufAllocator var1, int var2, int var3, byte var4, boolean var5, boolean var6, ByteBuf var7) {
      int var10 = var7.readableBytes();
      byte var8 = var5;
      if (var6) {
         var8 = (byte)(var5 | 2);
      }

      int var9 = var10 + 10;
      ByteBuf var11 = var1.ioBuffer(var9 + 8).order(ByteOrder.BIG_ENDIAN);
      this.writeControlFrameHeader(var11, 1, var8, var9);
      var11.writeInt(var2);
      var11.writeInt(var3);
      var11.writeShort((var4 & 255) << 13);
      var11.writeBytes(var7, var7.readerIndex(), var10);
      return var11;
   }

   public ByteBuf encodeWindowUpdateFrame(ByteBufAllocator var1, int var2, int var3) {
      ByteBuf var4 = var1.ioBuffer(16).order(ByteOrder.BIG_ENDIAN);
      this.writeControlFrameHeader(var4, 9, (byte)0, 8);
      var4.writeInt(var2);
      var4.writeInt(var3);
      return var4;
   }
}
