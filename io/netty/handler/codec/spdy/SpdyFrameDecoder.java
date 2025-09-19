package io.netty.handler.codec.spdy;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import java.util.Objects;

public class SpdyFrameDecoder {
   private final SpdyFrameDecoderDelegate delegate;
   private byte flags;
   private int length;
   private final int maxChunkSize;
   private int numSettings;
   private final int spdyVersion;
   private State state;
   private int streamId;

   public SpdyFrameDecoder(SpdyVersion var1, SpdyFrameDecoderDelegate var2) {
      this(var1, var2, 8192);
   }

   public SpdyFrameDecoder(SpdyVersion var1, SpdyFrameDecoderDelegate var2, int var3) {
      Objects.requireNonNull(var1, "spdyVersion");
      Objects.requireNonNull(var2, "delegate");
      if (var3 > 0) {
         this.spdyVersion = var1.getVersion();
         this.delegate = var2;
         this.maxChunkSize = var3;
         this.state = SpdyFrameDecoder.State.READ_COMMON_HEADER;
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("maxChunkSize must be a positive integer: ");
         var4.append(var3);
         throw new IllegalArgumentException(var4.toString());
      }
   }

   private static State getNextState(int var0, int var1) {
      switch (var0) {
         case 0:
            return SpdyFrameDecoder.State.READ_DATA_FRAME;
         case 1:
            return SpdyFrameDecoder.State.READ_SYN_STREAM_FRAME;
         case 2:
            return SpdyFrameDecoder.State.READ_SYN_REPLY_FRAME;
         case 3:
            return SpdyFrameDecoder.State.READ_RST_STREAM_FRAME;
         case 4:
            return SpdyFrameDecoder.State.READ_SETTINGS_FRAME;
         case 5:
         default:
            if (var1 != 0) {
               return SpdyFrameDecoder.State.DISCARD_FRAME;
            }

            return SpdyFrameDecoder.State.READ_COMMON_HEADER;
         case 6:
            return SpdyFrameDecoder.State.READ_PING_FRAME;
         case 7:
            return SpdyFrameDecoder.State.READ_GOAWAY_FRAME;
         case 8:
            return SpdyFrameDecoder.State.READ_HEADERS_FRAME;
         case 9:
            return SpdyFrameDecoder.State.READ_WINDOW_UPDATE_FRAME;
      }
   }

   private static boolean hasFlag(byte var0, byte var1) {
      boolean var2;
      if ((var0 & var1) != 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private static boolean isValidFrameHeader(int var0, int var1, byte var2, int var3) {
      boolean var10 = false;
      boolean var4 = false;
      boolean var12 = false;
      boolean var6 = false;
      boolean var5 = false;
      boolean var7 = false;
      boolean var8 = false;
      boolean var9 = false;
      boolean var11 = false;
      switch (var1) {
         case 0:
            var4 = var9;
            if (var0 != 0) {
               var4 = true;
            }

            return var4;
         case 1:
            var4 = var8;
            if (var3 >= 10) {
               var4 = true;
            }

            return var4;
         case 2:
            var4 = var7;
            if (var3 >= 4) {
               var4 = true;
            }

            return var4;
         case 3:
            var4 = var5;
            if (var2 == 0) {
               var4 = var5;
               if (var3 == 8) {
                  var4 = true;
               }
            }

            return var4;
         case 4:
            var4 = var6;
            if (var3 >= 4) {
               var4 = true;
            }

            return var4;
         case 5:
         default:
            return true;
         case 6:
            var4 = var12;
            if (var3 == 4) {
               var4 = true;
            }

            return var4;
         case 7:
            if (var3 == 8) {
               var4 = true;
            }

            return var4;
         case 8:
            var4 = var10;
            if (var3 >= 4) {
               var4 = true;
            }

            return var4;
         case 9:
            var4 = var11;
            if (var3 == 8) {
               var4 = true;
            }

            return var4;
      }
   }

   public void decode(ByteBuf var1) {
      while(true) {
         int var5 = null.$SwitchMap$io$netty$handler$codec$spdy$SpdyFrameDecoder$State[this.state.ordinal()];
         int var4 = 0;
         boolean var7 = false;
         boolean var3 = true;
         byte var2;
         boolean var6;
         ByteBuf var8;
         int var9;
         switch (var5) {
            case 1:
               if (var1.readableBytes() < 8) {
                  return;
               }

               var5 = var1.readerIndex();
               var1.skipBytes(8);
               if ((var1.getByte(var5) & 128) == 0) {
                  var3 = false;
               }

               if (var3) {
                  var9 = SpdyCodecUtil.getUnsignedShort(var1, var5) & 32767;
                  var4 = SpdyCodecUtil.getUnsignedShort(var1, var5 + 2);
                  this.streamId = 0;
               } else {
                  var9 = this.spdyVersion;
                  this.streamId = SpdyCodecUtil.getUnsignedInt(var1, var5);
               }

               this.flags = var1.getByte(var5 + 4);
               var5 = SpdyCodecUtil.getUnsignedMedium(var1, var5 + 5);
               this.length = var5;
               if (var9 != this.spdyVersion) {
                  this.state = SpdyFrameDecoder.State.FRAME_ERROR;
                  this.delegate.readFrameError("Invalid SPDY Version");
               } else {
                  if (!isValidFrameHeader(this.streamId, var4, this.flags, var5)) {
                     this.state = SpdyFrameDecoder.State.FRAME_ERROR;
                     this.delegate.readFrameError("Invalid Frame Error");
                     break;
                  }

                  this.state = getNextState(var4, this.length);
               }
               break;
            case 2:
               var9 = this.length;
               if (var9 == 0) {
                  this.state = SpdyFrameDecoder.State.READ_COMMON_HEADER;
                  this.delegate.readDataFrame(this.streamId, hasFlag(this.flags, (byte)1), Unpooled.buffer(0));
                  break;
               }

               var9 = Math.min(this.maxChunkSize, var9);
               if (var1.readableBytes() < var9) {
                  return;
               }

               var8 = var1.alloc().buffer(var9);
               var8.writeBytes(var1, var9);
               var9 = this.length - var9;
               this.length = var9;
               if (var9 == 0) {
                  this.state = SpdyFrameDecoder.State.READ_COMMON_HEADER;
               }

               var6 = var7;
               if (this.length == 0) {
                  var6 = var7;
                  if (hasFlag(this.flags, (byte)1)) {
                     var6 = true;
                  }
               }

               this.delegate.readDataFrame(this.streamId, var6, var8);
               break;
            case 3:
               if (var1.readableBytes() < 10) {
                  return;
               }

               var4 = var1.readerIndex();
               this.streamId = SpdyCodecUtil.getUnsignedInt(var1, var4);
               var9 = SpdyCodecUtil.getUnsignedInt(var1, var4 + 4);
               var2 = (byte)(var1.getByte(var4 + 8) >> 5 & 7);
               var7 = hasFlag(this.flags, (byte)1);
               var6 = hasFlag(this.flags, (byte)2);
               var1.skipBytes(10);
               this.length -= 10;
               if (this.streamId == 0) {
                  this.state = SpdyFrameDecoder.State.FRAME_ERROR;
                  this.delegate.readFrameError("Invalid SYN_STREAM Frame");
                  break;
               }

               this.state = SpdyFrameDecoder.State.READ_HEADER_BLOCK;
               this.delegate.readSynStreamFrame(this.streamId, var9, var2, var7, var6);
               break;
            case 4:
               if (var1.readableBytes() < 4) {
                  return;
               }

               this.streamId = SpdyCodecUtil.getUnsignedInt(var1, var1.readerIndex());
               var6 = hasFlag(this.flags, (byte)1);
               var1.skipBytes(4);
               this.length -= 4;
               if (this.streamId == 0) {
                  this.state = SpdyFrameDecoder.State.FRAME_ERROR;
                  this.delegate.readFrameError("Invalid SYN_REPLY Frame");
                  break;
               }

               this.state = SpdyFrameDecoder.State.READ_HEADER_BLOCK;
               this.delegate.readSynReplyFrame(this.streamId, var6);
               break;
            case 5:
               if (var1.readableBytes() < 8) {
                  return;
               }

               this.streamId = SpdyCodecUtil.getUnsignedInt(var1, var1.readerIndex());
               var9 = SpdyCodecUtil.getSignedInt(var1, var1.readerIndex() + 4);
               var1.skipBytes(8);
               if (this.streamId != 0 && var9 != 0) {
                  this.state = SpdyFrameDecoder.State.READ_COMMON_HEADER;
                  this.delegate.readRstStreamFrame(this.streamId, var9);
                  break;
               }

               this.state = SpdyFrameDecoder.State.FRAME_ERROR;
               this.delegate.readFrameError("Invalid RST_STREAM Frame");
               break;
            case 6:
               if (var1.readableBytes() < 4) {
                  return;
               }

               var6 = hasFlag(this.flags, (byte)1);
               this.numSettings = SpdyCodecUtil.getUnsignedInt(var1, var1.readerIndex());
               var1.skipBytes(4);
               var9 = this.length - 4;
               this.length = var9;
               if ((var9 & 7) == 0 && var9 >> 3 == this.numSettings) {
                  this.state = SpdyFrameDecoder.State.READ_SETTING;
                  this.delegate.readSettingsFrame(var6);
                  break;
               }

               this.state = SpdyFrameDecoder.State.FRAME_ERROR;
               this.delegate.readFrameError("Invalid SETTINGS Frame");
               break;
            case 7:
               if (this.numSettings == 0) {
                  this.state = SpdyFrameDecoder.State.READ_COMMON_HEADER;
                  this.delegate.readSettingsEnd();
                  break;
               }

               if (var1.readableBytes() < 8) {
                  return;
               }

               var2 = var1.getByte(var1.readerIndex());
               var9 = SpdyCodecUtil.getUnsignedMedium(var1, var1.readerIndex() + 1);
               var4 = SpdyCodecUtil.getSignedInt(var1, var1.readerIndex() + 4);
               var6 = hasFlag(var2, (byte)1);
               var7 = hasFlag(var2, (byte)2);
               var1.skipBytes(8);
               --this.numSettings;
               this.delegate.readSetting(var9, var4, var6, var7);
               break;
            case 8:
               if (var1.readableBytes() < 4) {
                  return;
               }

               var9 = SpdyCodecUtil.getSignedInt(var1, var1.readerIndex());
               var1.skipBytes(4);
               this.state = SpdyFrameDecoder.State.READ_COMMON_HEADER;
               this.delegate.readPingFrame(var9);
               break;
            case 9:
               if (var1.readableBytes() < 8) {
                  return;
               }

               var9 = SpdyCodecUtil.getUnsignedInt(var1, var1.readerIndex());
               var4 = SpdyCodecUtil.getSignedInt(var1, var1.readerIndex() + 4);
               var1.skipBytes(8);
               this.state = SpdyFrameDecoder.State.READ_COMMON_HEADER;
               this.delegate.readGoAwayFrame(var9, var4);
               break;
            case 10:
               if (var1.readableBytes() < 4) {
                  return;
               }

               this.streamId = SpdyCodecUtil.getUnsignedInt(var1, var1.readerIndex());
               var6 = hasFlag(this.flags, (byte)1);
               var1.skipBytes(4);
               this.length -= 4;
               if (this.streamId == 0) {
                  this.state = SpdyFrameDecoder.State.FRAME_ERROR;
                  this.delegate.readFrameError("Invalid HEADERS Frame");
                  break;
               }

               this.state = SpdyFrameDecoder.State.READ_HEADER_BLOCK;
               this.delegate.readHeadersFrame(this.streamId, var6);
               break;
            case 11:
               if (var1.readableBytes() < 8) {
                  return;
               }

               this.streamId = SpdyCodecUtil.getUnsignedInt(var1, var1.readerIndex());
               var9 = SpdyCodecUtil.getUnsignedInt(var1, var1.readerIndex() + 4);
               var1.skipBytes(8);
               if (var9 == 0) {
                  this.state = SpdyFrameDecoder.State.FRAME_ERROR;
                  this.delegate.readFrameError("Invalid WINDOW_UPDATE Frame");
                  break;
               }

               this.state = SpdyFrameDecoder.State.READ_COMMON_HEADER;
               this.delegate.readWindowUpdateFrame(this.streamId, var9);
               break;
            case 12:
               if (this.length == 0) {
                  this.state = SpdyFrameDecoder.State.READ_COMMON_HEADER;
                  this.delegate.readHeaderBlockEnd();
                  break;
               }

               if (!var1.isReadable()) {
                  return;
               }

               var9 = Math.min(var1.readableBytes(), this.length);
               var8 = var1.alloc().buffer(var9);
               var8.writeBytes(var1, var9);
               this.length -= var9;
               this.delegate.readHeaderBlock(var8);
               break;
            case 13:
               var9 = Math.min(var1.readableBytes(), this.length);
               var1.skipBytes(var9);
               var9 = this.length - var9;
               this.length = var9;
               if (var9 == 0) {
                  this.state = SpdyFrameDecoder.State.READ_COMMON_HEADER;
                  break;
               }

               return;
            case 14:
               var1.skipBytes(var1.readableBytes());
               return;
            default:
               throw new Error("Shouldn't reach here.");
         }
      }
   }

   private static enum State {
      private static final State[] $VALUES;
      DISCARD_FRAME,
      FRAME_ERROR,
      READ_COMMON_HEADER,
      READ_DATA_FRAME,
      READ_GOAWAY_FRAME,
      READ_HEADERS_FRAME,
      READ_HEADER_BLOCK,
      READ_PING_FRAME,
      READ_RST_STREAM_FRAME,
      READ_SETTING,
      READ_SETTINGS_FRAME,
      READ_SYN_REPLY_FRAME,
      READ_SYN_STREAM_FRAME,
      READ_WINDOW_UPDATE_FRAME;

      static {
         State var12 = new State("READ_COMMON_HEADER", 0);
         READ_COMMON_HEADER = var12;
         State var6 = new State("READ_DATA_FRAME", 1);
         READ_DATA_FRAME = var6;
         State var3 = new State("READ_SYN_STREAM_FRAME", 2);
         READ_SYN_STREAM_FRAME = var3;
         State var4 = new State("READ_SYN_REPLY_FRAME", 3);
         READ_SYN_REPLY_FRAME = var4;
         State var0 = new State("READ_RST_STREAM_FRAME", 4);
         READ_RST_STREAM_FRAME = var0;
         State var8 = new State("READ_SETTINGS_FRAME", 5);
         READ_SETTINGS_FRAME = var8;
         State var7 = new State("READ_SETTING", 6);
         READ_SETTING = var7;
         State var1 = new State("READ_PING_FRAME", 7);
         READ_PING_FRAME = var1;
         State var13 = new State("READ_GOAWAY_FRAME", 8);
         READ_GOAWAY_FRAME = var13;
         State var10 = new State("READ_HEADERS_FRAME", 9);
         READ_HEADERS_FRAME = var10;
         State var9 = new State("READ_WINDOW_UPDATE_FRAME", 10);
         READ_WINDOW_UPDATE_FRAME = var9;
         State var2 = new State("READ_HEADER_BLOCK", 11);
         READ_HEADER_BLOCK = var2;
         State var5 = new State("DISCARD_FRAME", 12);
         DISCARD_FRAME = var5;
         State var11 = new State("FRAME_ERROR", 13);
         FRAME_ERROR = var11;
         $VALUES = new State[]{var12, var6, var3, var4, var0, var8, var7, var1, var13, var10, var9, var2, var5, var11};
      }
   }
}
