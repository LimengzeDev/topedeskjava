package io.netty.handler.codec.json;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.CorruptedFrameException;
import io.netty.handler.codec.TooLongFrameException;
import java.util.List;

public class JsonObjectDecoder extends ByteToMessageDecoder {
   private static final int ST_CORRUPTED = -1;
   private static final int ST_DECODING_ARRAY_STREAM = 2;
   private static final int ST_DECODING_NORMAL = 1;
   private static final int ST_INIT = 0;
   private int idx;
   private boolean insideString;
   private int lastReaderIndex;
   private final int maxObjectLength;
   private int openBraces;
   private int state;
   private final boolean streamArrayElements;

   public JsonObjectDecoder() {
      this(1048576);
   }

   public JsonObjectDecoder(int var1) {
      this(var1, false);
   }

   public JsonObjectDecoder(int var1, boolean var2) {
      if (var1 >= 1) {
         this.maxObjectLength = var1;
         this.streamArrayElements = var2;
      } else {
         throw new IllegalArgumentException("maxObjectLength must be a positive int");
      }
   }

   public JsonObjectDecoder(boolean var1) {
      this(1048576, var1);
   }

   private void decodeByte(byte var1, ByteBuf var2, int var3) {
      if ((var1 == 123 || var1 == 91) && !this.insideString) {
         ++this.openBraces;
      } else if ((var1 == 125 || var1 == 93) && !this.insideString) {
         --this.openBraces;
      } else if (var1 == 34) {
         if (!this.insideString) {
            this.insideString = true;
         } else {
            var1 = var3 - 1;

            for(var3 = 0; var1 >= 0 && var2.getByte(var1) == 92; --var1) {
               ++var3;
            }

            if (var3 % 2 == 0) {
               this.insideString = false;
            }
         }
      }

   }

   private void initDecoding(byte var1) {
      this.openBraces = 1;
      if (var1 == 91 && this.streamArrayElements) {
         this.state = 2;
      } else {
         this.state = 1;
      }

   }

   private void reset() {
      this.insideString = false;
      this.state = 0;
      this.openBraces = 0;
   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      if (this.state == -1) {
         var2.skipBytes(var2.readableBytes());
      } else {
         if (this.idx > var2.readerIndex() && this.lastReaderIndex != var2.readerIndex()) {
            this.idx = var2.readerIndex();
            if (this.state == 2) {
               this.insideString = false;
               this.openBraces = 1;
            }
         }

         int var5 = this.idx;
         int var7 = var2.writerIndex();
         StringBuilder var10;
         if (var7 > this.maxObjectLength) {
            var2.skipBytes(var2.readableBytes());
            this.reset();
            var10 = new StringBuilder();
            var10.append("object length exceeds ");
            var10.append(this.maxObjectLength);
            var10.append(": ");
            var10.append(var7);
            var10.append(" bytes discarded");
            throw new TooLongFrameException(var10.toString());
         } else {
            for(; var5 < var7; ++var5) {
               byte var4 = var2.getByte(var5);
               int var6 = this.state;
               ByteBuf var9;
               if (var6 == 1) {
                  this.decodeByte(var4, var2, var5);
                  if (this.openBraces == 0) {
                     int var8 = var2.readerIndex();
                     var6 = var5 + 1;
                     var9 = this.extractObject(var1, var2, var8, var6 - var2.readerIndex());
                     if (var9 != null) {
                        var3.add(var9);
                     }

                     var2.readerIndex(var6);
                     this.reset();
                  }
               } else if (var6 == 2) {
                  this.decodeByte(var4, var2, var5);
                  if (!this.insideString) {
                     var6 = this.openBraces;
                     if (var6 == 1 && var4 == 44 || var6 == 0 && var4 == 93) {
                        for(var6 = var2.readerIndex(); Character.isWhitespace(var2.getByte(var6)); ++var6) {
                           var2.skipBytes(1);
                        }

                        for(var6 = var5 - 1; var6 >= var2.readerIndex() && Character.isWhitespace(var2.getByte(var6)); --var6) {
                        }

                        var9 = this.extractObject(var1, var2, var2.readerIndex(), var6 + 1 - var2.readerIndex());
                        if (var9 != null) {
                           var3.add(var9);
                        }

                        var2.readerIndex(var5 + 1);
                        if (var4 == 93) {
                           this.reset();
                        }
                     }
                  }
               } else if (var4 != 123 && var4 != 91) {
                  if (!Character.isWhitespace(var4)) {
                     this.state = -1;
                     var10 = new StringBuilder();
                     var10.append("invalid JSON received at byte position ");
                     var10.append(var5);
                     var10.append(": ");
                     var10.append(ByteBufUtil.hexDump(var2));
                     throw new CorruptedFrameException(var10.toString());
                  }

                  var2.skipBytes(1);
               } else {
                  this.initDecoding(var4);
                  if (this.state == 2) {
                     var2.skipBytes(1);
                  }
               }
            }

            if (var2.readableBytes() == 0) {
               this.idx = 0;
            } else {
               this.idx = var5;
            }

            this.lastReaderIndex = var2.readerIndex();
         }
      }
   }

   protected ByteBuf extractObject(ChannelHandlerContext var1, ByteBuf var2, int var3, int var4) {
      return var2.retainedSlice(var3, var4);
   }
}
