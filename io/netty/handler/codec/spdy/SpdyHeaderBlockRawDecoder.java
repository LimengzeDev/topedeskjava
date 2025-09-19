package io.netty.handler.codec.spdy;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import java.util.Objects;

public class SpdyHeaderBlockRawDecoder extends SpdyHeaderBlockDecoder {
   private static final int LENGTH_FIELD_SIZE = 4;
   private ByteBuf cumulation;
   private int headerSize;
   private int length;
   private final int maxHeaderSize;
   private String name;
   private int numHeaders;
   private State state;

   public SpdyHeaderBlockRawDecoder(SpdyVersion var1, int var2) {
      Objects.requireNonNull(var1, "spdyVersion");
      this.maxHeaderSize = var2;
      this.state = SpdyHeaderBlockRawDecoder.State.READ_NUM_HEADERS;
   }

   private static int readLengthField(ByteBuf var0) {
      int var1 = SpdyCodecUtil.getSignedInt(var0, var0.readerIndex());
      var0.skipBytes(4);
      return var1;
   }

   private void releaseBuffer() {
      ByteBuf var1 = this.cumulation;
      if (var1 != null) {
         var1.release();
         this.cumulation = null;
      }

   }

   void decode(ByteBufAllocator var1, ByteBuf var2, SpdyHeadersFrame var3) throws Exception {
      Objects.requireNonNull(var2, "headerBlock");
      Objects.requireNonNull(var3, "frame");
      ByteBuf var4 = this.cumulation;
      if (var4 == null) {
         this.decodeHeaderBlock(var2, var3);
         if (var2.isReadable()) {
            ByteBuf var5 = var1.buffer(var2.readableBytes());
            this.cumulation = var5;
            var5.writeBytes(var2);
         }
      } else {
         var4.writeBytes(var2);
         this.decodeHeaderBlock(this.cumulation, var3);
         if (this.cumulation.isReadable()) {
            this.cumulation.discardReadBytes();
         } else {
            this.releaseBuffer();
         }
      }

   }

   protected void decodeHeaderBlock(ByteBuf var1, SpdyHeadersFrame var2) throws Exception {
      while(var1.isReadable()) {
         int var3;
         int var4;
         int var5;
         switch (null.$SwitchMap$io$netty$handler$codec$spdy$SpdyHeaderBlockRawDecoder$State[this.state.ordinal()]) {
            case 1:
               if (var1.readableBytes() < 4) {
                  return;
               }

               var3 = readLengthField(var1);
               this.numHeaders = var3;
               if (var3 < 0) {
                  this.state = SpdyHeaderBlockRawDecoder.State.ERROR;
                  var2.setInvalid();
               } else {
                  if (var3 == 0) {
                     this.state = SpdyHeaderBlockRawDecoder.State.END_HEADER_BLOCK;
                     break;
                  }

                  this.state = SpdyHeaderBlockRawDecoder.State.READ_NAME_LENGTH;
               }
               break;
            case 2:
               if (var1.readableBytes() < 4) {
                  return;
               }

               var5 = readLengthField(var1);
               this.length = var5;
               if (var5 <= 0) {
                  this.state = SpdyHeaderBlockRawDecoder.State.ERROR;
                  var2.setInvalid();
               } else {
                  var4 = this.maxHeaderSize;
                  if (var5 <= var4) {
                     var3 = this.headerSize;
                     if (var3 <= var4 - var5) {
                        this.headerSize = var3 + var5;
                        this.state = SpdyHeaderBlockRawDecoder.State.READ_NAME;
                        break;
                     }
                  }

                  this.headerSize = var4 + 1;
                  this.state = SpdyHeaderBlockRawDecoder.State.SKIP_NAME;
                  var2.setTruncated();
               }
               break;
            case 3:
               var3 = var1.readableBytes();
               var4 = this.length;
               if (var3 < var4) {
                  return;
               }

               byte[] var10 = new byte[var4];
               var1.readBytes(var10);
               this.name = new String(var10, "UTF-8");
               if (var2.headers().contains(this.name)) {
                  this.state = SpdyHeaderBlockRawDecoder.State.ERROR;
                  var2.setInvalid();
                  break;
               }

               this.state = SpdyHeaderBlockRawDecoder.State.READ_VALUE_LENGTH;
               break;
            case 4:
               var3 = Math.min(var1.readableBytes(), this.length);
               var1.skipBytes(var3);
               var3 = this.length - var3;
               this.length = var3;
               if (var3 == 0) {
                  this.state = SpdyHeaderBlockRawDecoder.State.READ_VALUE_LENGTH;
               }
               break;
            case 5:
               if (var1.readableBytes() < 4) {
                  return;
               }

               var4 = readLengthField(var1);
               this.length = var4;
               if (var4 < 0) {
                  this.state = SpdyHeaderBlockRawDecoder.State.ERROR;
                  var2.setInvalid();
               } else if (var4 == 0) {
                  if (!var2.isTruncated()) {
                     var2.headers().add(this.name, "");
                  }

                  this.name = null;
                  var3 = this.numHeaders - 1;
                  this.numHeaders = var3;
                  if (var3 == 0) {
                     this.state = SpdyHeaderBlockRawDecoder.State.END_HEADER_BLOCK;
                     break;
                  }

                  this.state = SpdyHeaderBlockRawDecoder.State.READ_NAME_LENGTH;
               } else {
                  var5 = this.maxHeaderSize;
                  if (var4 <= var5) {
                     var3 = this.headerSize;
                     if (var3 <= var5 - var4) {
                        this.headerSize = var3 + var4;
                        this.state = SpdyHeaderBlockRawDecoder.State.READ_VALUE;
                        break;
                     }
                  }

                  this.headerSize = var5 + 1;
                  this.name = null;
                  this.state = SpdyHeaderBlockRawDecoder.State.SKIP_VALUE;
                  var2.setTruncated();
               }
               break;
            case 6:
               var3 = var1.readableBytes();
               var5 = this.length;
               if (var3 < var5) {
                  return;
               }

               byte[] var8 = new byte[var5];
               var1.readBytes(var8);
               var3 = 0;
               if (var8[0] == 0) {
                  this.state = SpdyHeaderBlockRawDecoder.State.ERROR;
                  var2.setInvalid();
               } else {
                  for(var4 = 0; var3 < this.length; var3 = var4) {
                     while(var3 < var5 && var8[var3] != 0) {
                        ++var3;
                     }

                     if (var3 < var5) {
                        int var6 = var3 + 1;
                        if (var6 == var5 || var8[var6] == 0) {
                           this.state = SpdyHeaderBlockRawDecoder.State.ERROR;
                           var2.setInvalid();
                           break;
                        }
                     }

                     String var7 = new String(var8, var4, var3 - var4, "UTF-8");

                     try {
                        var2.headers().add(this.name, var7);
                     } catch (IllegalArgumentException var9) {
                        this.state = SpdyHeaderBlockRawDecoder.State.ERROR;
                        var2.setInvalid();
                        break;
                     }

                     var4 = var3 + 1;
                  }

                  this.name = null;
                  if (this.state != SpdyHeaderBlockRawDecoder.State.ERROR) {
                     var3 = this.numHeaders - 1;
                     this.numHeaders = var3;
                     if (var3 == 0) {
                        this.state = SpdyHeaderBlockRawDecoder.State.END_HEADER_BLOCK;
                     } else {
                        this.state = SpdyHeaderBlockRawDecoder.State.READ_NAME_LENGTH;
                     }
                  }
               }
               break;
            case 7:
               var3 = Math.min(var1.readableBytes(), this.length);
               var1.skipBytes(var3);
               var3 = this.length - var3;
               this.length = var3;
               if (var3 != 0) {
                  break;
               }

               var3 = this.numHeaders - 1;
               this.numHeaders = var3;
               if (var3 == 0) {
                  this.state = SpdyHeaderBlockRawDecoder.State.END_HEADER_BLOCK;
                  break;
               }

               this.state = SpdyHeaderBlockRawDecoder.State.READ_NAME_LENGTH;
               break;
            case 8:
               this.state = SpdyHeaderBlockRawDecoder.State.ERROR;
               var2.setInvalid();
               break;
            case 9:
               var1.skipBytes(var1.readableBytes());
               return;
            default:
               throw new Error("Shouldn't reach here.");
         }
      }

   }

   void end() {
      this.releaseBuffer();
   }

   void endHeaderBlock(SpdyHeadersFrame var1) throws Exception {
      if (this.state != SpdyHeaderBlockRawDecoder.State.END_HEADER_BLOCK) {
         var1.setInvalid();
      }

      this.releaseBuffer();
      this.headerSize = 0;
      this.name = null;
      this.state = SpdyHeaderBlockRawDecoder.State.READ_NUM_HEADERS;
   }

   private static enum State {
      private static final State[] $VALUES;
      END_HEADER_BLOCK,
      ERROR,
      READ_NAME,
      READ_NAME_LENGTH,
      READ_NUM_HEADERS,
      READ_VALUE,
      READ_VALUE_LENGTH,
      SKIP_NAME,
      SKIP_VALUE;

      static {
         State var1 = new State("READ_NUM_HEADERS", 0);
         READ_NUM_HEADERS = var1;
         State var5 = new State("READ_NAME_LENGTH", 1);
         READ_NAME_LENGTH = var5;
         State var8 = new State("READ_NAME", 2);
         READ_NAME = var8;
         State var7 = new State("SKIP_NAME", 3);
         SKIP_NAME = var7;
         State var2 = new State("READ_VALUE_LENGTH", 4);
         READ_VALUE_LENGTH = var2;
         State var6 = new State("READ_VALUE", 5);
         READ_VALUE = var6;
         State var0 = new State("SKIP_VALUE", 6);
         SKIP_VALUE = var0;
         State var3 = new State("END_HEADER_BLOCK", 7);
         END_HEADER_BLOCK = var3;
         State var4 = new State("ERROR", 8);
         ERROR = var4;
         $VALUES = new State[]{var1, var5, var8, var7, var2, var6, var0, var3, var4};
      }
   }
}
