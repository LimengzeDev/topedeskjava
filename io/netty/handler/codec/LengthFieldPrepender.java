package io.netty.handler.codec;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.internal.ObjectUtil;
import java.nio.ByteOrder;
import java.util.List;

@ChannelHandler.Sharable
public class LengthFieldPrepender extends MessageToMessageEncoder<ByteBuf> {
   private final ByteOrder byteOrder;
   private final int lengthAdjustment;
   private final int lengthFieldLength;
   private final boolean lengthIncludesLengthFieldLength;

   public LengthFieldPrepender(int var1) {
      this(var1, false);
   }

   public LengthFieldPrepender(int var1, int var2) {
      this(var1, var2, false);
   }

   public LengthFieldPrepender(int var1, int var2, boolean var3) {
      this(ByteOrder.BIG_ENDIAN, var1, var2, var3);
   }

   public LengthFieldPrepender(int var1, boolean var2) {
      this(var1, 0, var2);
   }

   public LengthFieldPrepender(ByteOrder var1, int var2, int var3, boolean var4) {
      if (var2 != 1 && var2 != 2 && var2 != 3 && var2 != 4 && var2 != 8) {
         StringBuilder var5 = new StringBuilder();
         var5.append("lengthFieldLength must be either 1, 2, 3, 4, or 8: ");
         var5.append(var2);
         throw new IllegalArgumentException(var5.toString());
      } else {
         ObjectUtil.checkNotNull(var1, "byteOrder");
         this.byteOrder = var1;
         this.lengthFieldLength = var2;
         this.lengthIncludesLengthFieldLength = var4;
         this.lengthAdjustment = var3;
      }
   }

   protected void encode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      int var5 = var2.readableBytes() + this.lengthAdjustment;
      int var4 = var5;
      if (this.lengthIncludesLengthFieldLength) {
         var4 = var5 + this.lengthFieldLength;
      }

      StringBuilder var6;
      if (var4 >= 0) {
         var5 = this.lengthFieldLength;
         if (var5 != 1) {
            if (var5 != 2) {
               if (var5 != 3) {
                  if (var5 != 4) {
                     if (var5 != 8) {
                        throw new Error("should not reach here");
                     }

                     var3.add(var1.alloc().buffer(8).order(this.byteOrder).writeLong((long)var4));
                  } else {
                     var3.add(var1.alloc().buffer(4).order(this.byteOrder).writeInt(var4));
                  }
               } else {
                  if (var4 >= 16777216) {
                     var6 = new StringBuilder();
                     var6.append("length does not fit into a medium integer: ");
                     var6.append(var4);
                     throw new IllegalArgumentException(var6.toString());
                  }

                  var3.add(var1.alloc().buffer(3).order(this.byteOrder).writeMedium(var4));
               }
            } else {
               if (var4 >= 65536) {
                  var6 = new StringBuilder();
                  var6.append("length does not fit into a short integer: ");
                  var6.append(var4);
                  throw new IllegalArgumentException(var6.toString());
               }

               var3.add(var1.alloc().buffer(2).order(this.byteOrder).writeShort((short)var4));
            }
         } else {
            if (var4 >= 256) {
               var6 = new StringBuilder();
               var6.append("length does not fit into a byte: ");
               var6.append(var4);
               throw new IllegalArgumentException(var6.toString());
            }

            var3.add(var1.alloc().buffer(1).order(this.byteOrder).writeByte((byte)var4));
         }

         var3.add(var2.retain());
      } else {
         var6 = new StringBuilder();
         var6.append("Adjusted frame length (");
         var6.append(var4);
         var6.append(") is less than zero");
         throw new IllegalArgumentException(var6.toString());
      }
   }
}
