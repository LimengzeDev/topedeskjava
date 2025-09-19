package io.netty.handler.codec.haproxy;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.ProtocolDetectionResult;
import io.netty.util.CharsetUtil;
import java.util.List;

public class HAProxyMessageDecoder extends ByteToMessageDecoder {
   private static final byte[] BINARY_PREFIX;
   private static final int BINARY_PREFIX_LENGTH;
   private static final int DELIMITER_LENGTH = 2;
   private static final ProtocolDetectionResult<HAProxyProtocolVersion> DETECTION_RESULT_V1;
   private static final ProtocolDetectionResult<HAProxyProtocolVersion> DETECTION_RESULT_V2;
   private static final byte[] TEXT_PREFIX;
   private static final int V1_MAX_LENGTH = 108;
   private static final int V2_MAX_LENGTH = 65551;
   private static final int V2_MAX_TLV = 65319;
   private static final int V2_MIN_LENGTH = 232;
   private int discardedBytes;
   private boolean discarding;
   private boolean finished;
   private final int v2MaxHeaderSize;
   private int version = -1;

   static {
      byte[] var0 = new byte[]{13, 10, 13, 10, 0, 13, 10, 81, 85, 73, 84, 10};
      BINARY_PREFIX = var0;
      TEXT_PREFIX = new byte[]{80, 82, 79, 88, 89};
      BINARY_PREFIX_LENGTH = var0.length;
      DETECTION_RESULT_V1 = ProtocolDetectionResult.detected(HAProxyProtocolVersion.V1);
      DETECTION_RESULT_V2 = ProtocolDetectionResult.detected(HAProxyProtocolVersion.V2);
   }

   public HAProxyMessageDecoder() {
      this.v2MaxHeaderSize = 65551;
   }

   public HAProxyMessageDecoder(int var1) {
      if (var1 < 1) {
         this.v2MaxHeaderSize = 232;
      } else if (var1 > 65319) {
         this.v2MaxHeaderSize = 65551;
      } else {
         var1 += 232;
         if (var1 > 65551) {
            this.v2MaxHeaderSize = 65551;
         } else {
            this.v2MaxHeaderSize = var1;
         }
      }

   }

   private ByteBuf decodeLine(ChannelHandlerContext var1, ByteBuf var2) throws Exception {
      int var4 = findEndOfLine(var2);
      boolean var5 = this.discarding;
      int var3 = 1;
      if (!var5) {
         if (var4 >= 0) {
            var3 = var4 - var2.readerIndex();
            if (var3 > 108) {
               var2.readerIndex(var4 + 2);
               this.failOverLimit(var1, var3);
               return null;
            } else {
               ByteBuf var6 = var2.readSlice(var3);
               var2.skipBytes(2);
               return var6;
            }
         } else {
            var3 = var2.readableBytes();
            if (var3 > 108) {
               this.discardedBytes = var3;
               var2.skipBytes(var3);
               this.discarding = true;
               StringBuilder var7 = new StringBuilder();
               var7.append("over ");
               var7.append(this.discardedBytes);
               this.failOverLimit(var1, var7.toString());
            }

            return null;
         }
      } else {
         if (var4 >= 0) {
            if (var2.getByte(var4) == 13) {
               var3 = 2;
            }

            var2.readerIndex(var4 + var3);
            this.discardedBytes = 0;
            this.discarding = false;
         } else {
            var3 = var2.readableBytes();
            this.discardedBytes = var3;
            var2.skipBytes(var3);
         }

         return null;
      }
   }

   private ByteBuf decodeStruct(ChannelHandlerContext var1, ByteBuf var2) throws Exception {
      int var3 = findEndOfHeader(var2);
      if (!this.discarding) {
         if (var3 >= 0) {
            int var4 = var3 - var2.readerIndex();
            if (var4 > this.v2MaxHeaderSize) {
               var2.readerIndex(var3);
               this.failOverLimit(var1, var4);
               return null;
            } else {
               return var2.readSlice(var4);
            }
         } else {
            var3 = var2.readableBytes();
            if (var3 > this.v2MaxHeaderSize) {
               this.discardedBytes = var3;
               var2.skipBytes(var3);
               this.discarding = true;
               StringBuilder var5 = new StringBuilder();
               var5.append("over ");
               var5.append(this.discardedBytes);
               this.failOverLimit(var1, var5.toString());
            }

            return null;
         }
      } else {
         if (var3 >= 0) {
            var2.readerIndex(var3);
            this.discardedBytes = 0;
            this.discarding = false;
         } else {
            var3 = var2.readableBytes();
            this.discardedBytes = var3;
            var2.skipBytes(var3);
         }

         return null;
      }
   }

   public static ProtocolDetectionResult<HAProxyProtocolVersion> detectProtocol(ByteBuf var0) {
      if (var0.readableBytes() < 12) {
         return ProtocolDetectionResult.needsMoreData();
      } else {
         int var1 = var0.readerIndex();
         if (match(BINARY_PREFIX, var0, var1)) {
            return DETECTION_RESULT_V2;
         } else {
            return match(TEXT_PREFIX, var0, var1) ? DETECTION_RESULT_V1 : ProtocolDetectionResult.invalid();
         }
      }
   }

   private void fail(ChannelHandlerContext var1, String var2, Exception var3) {
      this.finished = true;
      var1.close();
      HAProxyProtocolException var4;
      if (var2 != null && var3 != null) {
         var4 = new HAProxyProtocolException(var2, var3);
      } else if (var2 == null) {
         if (var3 != null) {
            var4 = new HAProxyProtocolException(var3);
         } else {
            var4 = new HAProxyProtocolException();
         }
      } else {
         var4 = new HAProxyProtocolException(var2);
      }

      throw var4;
   }

   private void failOverLimit(ChannelHandlerContext var1, int var2) {
      this.failOverLimit(var1, String.valueOf(var2));
   }

   private void failOverLimit(ChannelHandlerContext var1, String var2) {
      int var3;
      if (this.version == 1) {
         var3 = 108;
      } else {
         var3 = this.v2MaxHeaderSize;
      }

      StringBuilder var4 = new StringBuilder();
      var4.append("header length (");
      var4.append(var2);
      var4.append(") exceeds the allowed maximum (");
      var4.append(var3);
      var4.append(')');
      this.fail(var1, var4.toString(), (Exception)null);
   }

   private static int findEndOfHeader(ByteBuf var0) {
      int var2 = var0.readableBytes();
      if (var2 < 16) {
         return -1;
      } else {
         int var1 = var0.getUnsignedShort(var0.readerIndex() + 14) + 16;
         return var2 >= var1 ? var1 : -1;
      }
   }

   private static int findEndOfLine(ByteBuf var0) {
      int var2 = var0.writerIndex();

      for(int var1 = var0.readerIndex(); var1 < var2; ++var1) {
         if (var0.getByte(var1) == 13 && var1 < var2 - 1 && var0.getByte(var1 + 1) == 10) {
            return var1;
         }
      }

      return -1;
   }

   private static int findVersion(ByteBuf var0) {
      if (var0.readableBytes() < 13) {
         return -1;
      } else {
         int var1 = var0.readerIndex();
         byte var2;
         if (match(BINARY_PREFIX, var0, var1)) {
            var2 = var0.getByte(var1 + BINARY_PREFIX_LENGTH);
         } else {
            var2 = 1;
         }

         return var2;
      }
   }

   private static boolean match(byte[] var0, ByteBuf var1, int var2) {
      for(int var3 = 0; var3 < var0.length; ++var3) {
         if (var1.getByte(var2 + var3) != var0[var3]) {
            return false;
         }
      }

      return true;
   }

   public void channelRead(ChannelHandlerContext var1, Object var2) throws Exception {
      super.channelRead(var1, var2);
      if (this.finished) {
         var1.pipeline().remove((ChannelHandler)this);
      }

   }

   protected final void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      if (this.version == -1) {
         int var4 = findVersion(var2);
         this.version = var4;
         if (var4 == -1) {
            return;
         }
      }

      if (this.version == 1) {
         var2 = this.decodeLine(var1, var2);
      } else {
         var2 = this.decodeStruct(var1, var2);
      }

      if (var2 != null) {
         this.finished = true;

         try {
            if (this.version == 1) {
               var3.add(HAProxyMessage.decodeHeader(var2.toString(CharsetUtil.US_ASCII)));
            } else {
               var3.add(HAProxyMessage.decodeHeader(var2));
            }
         } catch (HAProxyProtocolException var5) {
            this.fail(var1, (String)null, var5);
         }
      }

   }

   public boolean isSingleDecode() {
      return true;
   }
}
