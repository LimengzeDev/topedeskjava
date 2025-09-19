package io.netty.handler.codec;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import java.nio.ByteOrder;
import java.util.List;
import java.util.Objects;

public class LengthFieldBasedFrameDecoder extends ByteToMessageDecoder {
   private final ByteOrder byteOrder;
   private long bytesToDiscard;
   private boolean discardingTooLongFrame;
   private final boolean failFast;
   private final int initialBytesToStrip;
   private final int lengthAdjustment;
   private final int lengthFieldEndOffset;
   private final int lengthFieldLength;
   private final int lengthFieldOffset;
   private final int maxFrameLength;
   private long tooLongFrameLength;

   public LengthFieldBasedFrameDecoder(int var1, int var2, int var3) {
      this(var1, var2, var3, 0, 0);
   }

   public LengthFieldBasedFrameDecoder(int var1, int var2, int var3, int var4, int var5) {
      this(var1, var2, var3, var4, var5, true);
   }

   public LengthFieldBasedFrameDecoder(int var1, int var2, int var3, int var4, int var5, boolean var6) {
      this(ByteOrder.BIG_ENDIAN, var1, var2, var3, var4, var5, var6);
   }

   public LengthFieldBasedFrameDecoder(ByteOrder var1, int var2, int var3, int var4, int var5, int var6, boolean var7) {
      Objects.requireNonNull(var1, "byteOrder");
      StringBuilder var8;
      if (var2 > 0) {
         if (var3 >= 0) {
            if (var6 >= 0) {
               if (var3 <= var2 - var4) {
                  this.byteOrder = var1;
                  this.maxFrameLength = var2;
                  this.lengthFieldOffset = var3;
                  this.lengthFieldLength = var4;
                  this.lengthAdjustment = var5;
                  this.lengthFieldEndOffset = var3 + var4;
                  this.initialBytesToStrip = var6;
                  this.failFast = var7;
               } else {
                  var8 = new StringBuilder();
                  var8.append("maxFrameLength (");
                  var8.append(var2);
                  var8.append(") must be equal to or greater than lengthFieldOffset (");
                  var8.append(var3);
                  var8.append(") + lengthFieldLength (");
                  var8.append(var4);
                  var8.append(").");
                  throw new IllegalArgumentException(var8.toString());
               }
            } else {
               var8 = new StringBuilder();
               var8.append("initialBytesToStrip must be a non-negative integer: ");
               var8.append(var6);
               throw new IllegalArgumentException(var8.toString());
            }
         } else {
            var8 = new StringBuilder();
            var8.append("lengthFieldOffset must be a non-negative integer: ");
            var8.append(var3);
            throw new IllegalArgumentException(var8.toString());
         }
      } else {
         var8 = new StringBuilder();
         var8.append("maxFrameLength must be a positive integer: ");
         var8.append(var2);
         throw new IllegalArgumentException(var8.toString());
      }
   }

   private void discardingTooLongFrame(ByteBuf var1) {
      long var3 = this.bytesToDiscard;
      int var2 = (int)Math.min(var3, (long)var1.readableBytes());
      var1.skipBytes(var2);
      this.bytesToDiscard = var3 - (long)var2;
      this.failIfNecessary(false);
   }

   private void exceededFrameLength(ByteBuf var1, long var2) {
      long var4 = var2 - (long)var1.readableBytes();
      this.tooLongFrameLength = var2;
      if (var4 < 0L) {
         var1.skipBytes((int)var2);
      } else {
         this.discardingTooLongFrame = true;
         this.bytesToDiscard = var4;
         var1.skipBytes(var1.readableBytes());
      }

      this.failIfNecessary(true);
   }

   private void fail(long var1) {
      StringBuilder var3;
      if (var1 > 0L) {
         var3 = new StringBuilder();
         var3.append("Adjusted frame length exceeds ");
         var3.append(this.maxFrameLength);
         var3.append(": ");
         var3.append(var1);
         var3.append(" - discarded");
         throw new TooLongFrameException(var3.toString());
      } else {
         var3 = new StringBuilder();
         var3.append("Adjusted frame length exceeds ");
         var3.append(this.maxFrameLength);
         var3.append(" - discarding");
         throw new TooLongFrameException(var3.toString());
      }
   }

   private void failIfNecessary(boolean var1) {
      if (this.bytesToDiscard == 0L) {
         long var2 = this.tooLongFrameLength;
         this.tooLongFrameLength = 0L;
         this.discardingTooLongFrame = false;
         if (!this.failFast || var1) {
            this.fail(var2);
         }
      } else if (this.failFast && var1) {
         this.fail(this.tooLongFrameLength);
      }

   }

   private static void failOnFrameLengthLessThanInitialBytesToStrip(ByteBuf var0, long var1, int var3) {
      var0.skipBytes((int)var1);
      StringBuilder var4 = new StringBuilder();
      var4.append("Adjusted frame length (");
      var4.append(var1);
      var4.append(") is less than initialBytesToStrip: ");
      var4.append(var3);
      throw new CorruptedFrameException(var4.toString());
   }

   private static void failOnFrameLengthLessThanLengthFieldEndOffset(ByteBuf var0, long var1, int var3) {
      var0.skipBytes(var3);
      StringBuilder var4 = new StringBuilder();
      var4.append("Adjusted frame length (");
      var4.append(var1);
      var4.append(") is less than lengthFieldEndOffset: ");
      var4.append(var3);
      throw new CorruptedFrameException(var4.toString());
   }

   private static void failOnNegativeLengthField(ByteBuf var0, long var1, int var3) {
      var0.skipBytes(var3);
      StringBuilder var4 = new StringBuilder();
      var4.append("negative pre-adjustment length field: ");
      var4.append(var1);
      throw new CorruptedFrameException(var4.toString());
   }

   protected Object decode(ChannelHandlerContext var1, ByteBuf var2) throws Exception {
      if (this.discardingTooLongFrame) {
         this.discardingTooLongFrame(var2);
      }

      if (var2.readableBytes() < this.lengthFieldEndOffset) {
         return null;
      } else {
         long var5 = this.getUnadjustedFrameLength(var2, var2.readerIndex() + this.lengthFieldOffset, this.lengthFieldLength, this.byteOrder);
         if (var5 < 0L) {
            failOnNegativeLengthField(var2, var5, this.lengthFieldEndOffset);
         }

         int var4 = this.lengthAdjustment;
         int var3 = this.lengthFieldEndOffset;
         var5 += (long)(var4 + var3);
         if (var5 < (long)var3) {
            failOnFrameLengthLessThanLengthFieldEndOffset(var2, var5, var3);
         }

         if (var5 > (long)this.maxFrameLength) {
            this.exceededFrameLength(var2, var5);
            return null;
         } else {
            var3 = (int)var5;
            if (var2.readableBytes() < var3) {
               return null;
            } else {
               var4 = this.initialBytesToStrip;
               if (var4 > var3) {
                  failOnFrameLengthLessThanInitialBytesToStrip(var2, var5, var4);
               }

               var2.skipBytes(this.initialBytesToStrip);
               var4 = var2.readerIndex();
               var3 -= this.initialBytesToStrip;
               ByteBuf var7 = this.extractFrame(var1, var2, var4, var3);
               var2.readerIndex(var4 + var3);
               return var7;
            }
         }
      }
   }

   protected final void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      Object var4 = this.decode(var1, var2);
      if (var4 != null) {
         var3.add(var4);
      }

   }

   protected ByteBuf extractFrame(ChannelHandlerContext var1, ByteBuf var2, int var3, int var4) {
      return var2.retainedSlice(var3, var4);
   }

   protected long getUnadjustedFrameLength(ByteBuf var1, int var2, int var3, ByteOrder var4) {
      var1 = var1.order(var4);
      long var5;
      if (var3 != 1) {
         if (var3 != 2) {
            if (var3 != 3) {
               if (var3 != 4) {
                  if (var3 != 8) {
                     StringBuilder var7 = new StringBuilder();
                     var7.append("unsupported lengthFieldLength: ");
                     var7.append(this.lengthFieldLength);
                     var7.append(" (expected: 1, 2, 3, 4, or 8)");
                     throw new DecoderException(var7.toString());
                  }

                  var5 = var1.getLong(var2);
               } else {
                  var5 = var1.getUnsignedInt(var2);
               }

               return var5;
            }

            var2 = var1.getUnsignedMedium(var2);
         } else {
            var2 = var1.getUnsignedShort(var2);
         }
      } else {
         var2 = var1.getUnsignedByte(var2);
      }

      var5 = (long)var2;
      return var5;
   }
}
