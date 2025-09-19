package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.internal.PlatformDependent;

public class DefaultHttp2FrameReader implements Http2FrameReader, Http2FrameSizePolicy, Http2FrameReader.Configuration {
   private Http2Flags flags;
   private byte frameType;
   private HeadersContinuation headersContinuation;
   private final Http2HeadersDecoder headersDecoder;
   private int maxFrameSize;
   private int payloadLength;
   private boolean readError;
   private boolean readingHeaders;
   private int streamId;

   public DefaultHttp2FrameReader() {
      this(true);
   }

   public DefaultHttp2FrameReader(Http2HeadersDecoder var1) {
      this.readingHeaders = true;
      this.headersDecoder = var1;
      this.maxFrameSize = 16384;
   }

   public DefaultHttp2FrameReader(boolean var1) {
      this(new DefaultHttp2HeadersDecoder(var1));
   }

   private void closeHeadersContinuation() {
      HeadersContinuation var1 = this.headersContinuation;
      if (var1 != null) {
         var1.close();
         this.headersContinuation = null;
      }

   }

   private static int lengthWithoutTrailingPadding(int var0, int var1) {
      if (var1 != 0) {
         var0 -= var1 - 1;
      }

      return var0;
   }

   private void processHeaderState(ByteBuf var1) throws Http2Exception {
      if (var1.readableBytes() >= 9) {
         int var2 = var1.readUnsignedMedium();
         this.payloadLength = var2;
         if (var2 <= this.maxFrameSize) {
            this.frameType = var1.readByte();
            this.flags = new Http2Flags(var1.readUnsignedByte());
            this.streamId = Http2CodecUtil.readUnsignedInt(var1);
            this.readingHeaders = false;
            switch (this.frameType) {
               case 0:
                  this.verifyDataFrame();
                  break;
               case 1:
                  this.verifyHeadersFrame();
                  break;
               case 2:
                  this.verifyPriorityFrame();
                  break;
               case 3:
                  this.verifyRstStreamFrame();
                  break;
               case 4:
                  this.verifySettingsFrame();
                  break;
               case 5:
                  this.verifyPushPromiseFrame();
                  break;
               case 6:
                  this.verifyPingFrame();
                  break;
               case 7:
                  this.verifyGoAwayFrame();
                  break;
               case 8:
                  this.verifyWindowUpdateFrame();
                  break;
               case 9:
                  this.verifyContinuationFrame();
                  break;
               default:
                  this.verifyUnknownFrame();
            }

         } else {
            throw Http2Exception.connectionError(Http2Error.FRAME_SIZE_ERROR, "Frame length: %d exceeds maximum: %d", this.payloadLength, this.maxFrameSize);
         }
      }
   }

   private void processPayloadState(ChannelHandlerContext var1, ByteBuf var2, Http2FrameListener var3) throws Http2Exception {
      int var5 = var2.readableBytes();
      int var4 = this.payloadLength;
      if (var5 >= var4) {
         var2 = var2.readSlice(var4);
         this.readingHeaders = true;
         switch (this.frameType) {
            case 0:
               this.readDataFrame(var1, var2, var3);
               break;
            case 1:
               this.readHeadersFrame(var1, var2, var3);
               break;
            case 2:
               this.readPriorityFrame(var1, var2, var3);
               break;
            case 3:
               this.readRstStreamFrame(var1, var2, var3);
               break;
            case 4:
               this.readSettingsFrame(var1, var2, var3);
               break;
            case 5:
               this.readPushPromiseFrame(var1, var2, var3);
               break;
            case 6:
               this.readPingFrame(var1, var2.readLong(), var3);
               break;
            case 7:
               readGoAwayFrame(var1, var2, var3);
               break;
            case 8:
               this.readWindowUpdateFrame(var1, var2, var3);
               break;
            case 9:
               this.readContinuationFrame(var2, var3);
               break;
            default:
               this.readUnknownFrame(var1, var2, var3);
         }

      }
   }

   private void readContinuationFrame(ByteBuf var1, Http2FrameListener var2) throws Http2Exception {
      var1 = var1.readSlice(var1.readableBytes());
      this.headersContinuation.processFragment(this.flags.endOfHeaders(), var1, var2);
      this.resetHeadersContinuationIfEnd(this.flags.endOfHeaders());
   }

   private void readDataFrame(ChannelHandlerContext var1, ByteBuf var2, Http2FrameListener var3) throws Http2Exception {
      int var4 = this.readPadding(var2);
      this.verifyPadding(var4);
      ByteBuf var5 = var2.readSlice(lengthWithoutTrailingPadding(var2.readableBytes(), var4));
      var3.onDataRead(var1, this.streamId, var5, var4, this.flags.endOfStream());
      var2.skipBytes(var2.readableBytes());
   }

   private static void readGoAwayFrame(ChannelHandlerContext var0, ByteBuf var1, Http2FrameListener var2) throws Http2Exception {
      var2.onGoAwayRead(var0, Http2CodecUtil.readUnsignedInt(var1), var1.readUnsignedInt(), var1.readSlice(var1.readableBytes()));
   }

   private void readHeadersFrame(ChannelHandlerContext var1, ByteBuf var2, Http2FrameListener var3) throws Http2Exception {
      int var6 = this.streamId;
      Http2Flags var12 = this.flags;
      int var7 = this.readPadding(var2);
      this.verifyPadding(var7);
      if (this.flags.priorityPresent()) {
         long var10 = var2.readUnsignedInt();
         boolean var9;
         if ((2147483648L & var10) != 0L) {
            var9 = true;
         } else {
            var9 = false;
         }

         int var8 = (int)(var10 & 2147483647L);
         int var5 = this.streamId;
         if (var8 != var5) {
            short var4 = (short)(var2.readUnsignedByte() + 1);
            var2 = var2.readSlice(lengthWithoutTrailingPadding(var2.readableBytes(), var7));
            HeadersContinuation var14 = new HeadersContinuation(this, var6, var1, var8, var4, var9, var7, var12) {
               final DefaultHttp2FrameReader this$0;
               final ChannelHandlerContext val$ctx;
               final boolean val$exclusive;
               final Http2Flags val$headersFlags;
               final int val$headersStreamId;
               final int val$padding;
               final int val$streamDependency;
               final short val$weight;

               {
                  this.this$0 = var1;
                  this.val$headersStreamId = var2;
                  this.val$ctx = var3;
                  this.val$streamDependency = var4;
                  this.val$weight = var5;
                  this.val$exclusive = var6;
                  this.val$padding = var7;
                  this.val$headersFlags = var8;
               }

               public int getStreamId() {
                  return this.val$headersStreamId;
               }

               public void processFragment(boolean var1, ByteBuf var2, Http2FrameListener var3) throws Http2Exception {
                  HeadersBlockBuilder var4 = this.headersBlockBuilder();
                  var4.addFragment(var2, this.val$ctx.alloc(), var1);
                  if (var1) {
                     var3.onHeadersRead(this.val$ctx, this.val$headersStreamId, var4.headers(), this.val$streamDependency, this.val$weight, this.val$exclusive, this.val$padding, this.val$headersFlags.endOfStream());
                  }

               }
            };
            this.headersContinuation = var14;
            var14.processFragment(this.flags.endOfHeaders(), var2, var3);
            this.resetHeadersContinuationIfEnd(this.flags.endOfHeaders());
         } else {
            throw Http2Exception.streamError(var5, Http2Error.PROTOCOL_ERROR, "A stream cannot depend on itself.");
         }
      } else {
         this.headersContinuation = new HeadersContinuation(this, var6, var1, var7, var12) {
            final DefaultHttp2FrameReader this$0;
            final ChannelHandlerContext val$ctx;
            final Http2Flags val$headersFlags;
            final int val$headersStreamId;
            final int val$padding;

            {
               this.this$0 = var1;
               this.val$headersStreamId = var2;
               this.val$ctx = var3;
               this.val$padding = var4;
               this.val$headersFlags = var5;
            }

            public int getStreamId() {
               return this.val$headersStreamId;
            }

            public void processFragment(boolean var1, ByteBuf var2, Http2FrameListener var3) throws Http2Exception {
               HeadersBlockBuilder var4 = this.headersBlockBuilder();
               var4.addFragment(var2, this.val$ctx.alloc(), var1);
               if (var1) {
                  var3.onHeadersRead(this.val$ctx, this.val$headersStreamId, var4.headers(), this.val$padding, this.val$headersFlags.endOfStream());
               }

            }
         };
         ByteBuf var13 = var2.readSlice(lengthWithoutTrailingPadding(var2.readableBytes(), var7));
         this.headersContinuation.processFragment(this.flags.endOfHeaders(), var13, var3);
         this.resetHeadersContinuationIfEnd(this.flags.endOfHeaders());
      }
   }

   private int readPadding(ByteBuf var1) {
      return !this.flags.paddingPresent() ? 0 : var1.readUnsignedByte() + 1;
   }

   private void readPingFrame(ChannelHandlerContext var1, long var2, Http2FrameListener var4) throws Http2Exception {
      if (this.flags.ack()) {
         var4.onPingAckRead(var1, var2);
      } else {
         var4.onPingRead(var1, var2);
      }

   }

   private void readPriorityFrame(ChannelHandlerContext var1, ByteBuf var2, Http2FrameListener var3) throws Http2Exception {
      long var8 = var2.readUnsignedInt();
      boolean var7;
      if ((2147483648L & var8) != 0L) {
         var7 = true;
      } else {
         var7 = false;
      }

      int var6 = (int)(var8 & 2147483647L);
      int var5 = this.streamId;
      if (var6 != var5) {
         short var4 = (short)(var2.readUnsignedByte() + 1);
         var3.onPriorityRead(var1, this.streamId, var6, var4, var7);
      } else {
         throw Http2Exception.streamError(var5, Http2Error.PROTOCOL_ERROR, "A stream cannot depend on itself.");
      }
   }

   private void readPushPromiseFrame(ChannelHandlerContext var1, ByteBuf var2, Http2FrameListener var3) throws Http2Exception {
      int var5 = this.streamId;
      int var4 = this.readPadding(var2);
      this.verifyPadding(var4);
      this.headersContinuation = new HeadersContinuation(this, var5, var1, Http2CodecUtil.readUnsignedInt(var2), var4) {
         final DefaultHttp2FrameReader this$0;
         final ChannelHandlerContext val$ctx;
         final int val$padding;
         final int val$promisedStreamId;
         final int val$pushPromiseStreamId;

         {
            this.this$0 = var1;
            this.val$pushPromiseStreamId = var2;
            this.val$ctx = var3;
            this.val$promisedStreamId = var4;
            this.val$padding = var5;
         }

         public int getStreamId() {
            return this.val$pushPromiseStreamId;
         }

         public void processFragment(boolean var1, ByteBuf var2, Http2FrameListener var3) throws Http2Exception {
            this.headersBlockBuilder().addFragment(var2, this.val$ctx.alloc(), var1);
            if (var1) {
               var3.onPushPromiseRead(this.val$ctx, this.val$pushPromiseStreamId, this.val$promisedStreamId, this.headersBlockBuilder().headers(), this.val$padding);
            }

         }
      };
      ByteBuf var6 = var2.readSlice(lengthWithoutTrailingPadding(var2.readableBytes(), var4));
      this.headersContinuation.processFragment(this.flags.endOfHeaders(), var6, var3);
      this.resetHeadersContinuationIfEnd(this.flags.endOfHeaders());
   }

   private void readRstStreamFrame(ChannelHandlerContext var1, ByteBuf var2, Http2FrameListener var3) throws Http2Exception {
      long var4 = var2.readUnsignedInt();
      var3.onRstStreamRead(var1, this.streamId, var4);
   }

   private void readSettingsFrame(ChannelHandlerContext var1, ByteBuf var2, Http2FrameListener var3) throws Http2Exception {
      if (this.flags.ack()) {
         var3.onSettingsAckRead(var1);
      } else {
         int var6 = this.payloadLength / 6;
         Http2Settings var9 = new Http2Settings();

         for(int var5 = 0; var5 < var6; ++var5) {
            char var4 = (char)var2.readUnsignedShort();
            long var7 = var2.readUnsignedInt();

            try {
               var9.put(var4, var7);
            } catch (IllegalArgumentException var10) {
               if (var4 != 4) {
                  if (var4 != 5) {
                     throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, var10, var10.getMessage());
                  }

                  throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, var10, var10.getMessage());
               }

               throw Http2Exception.connectionError(Http2Error.FLOW_CONTROL_ERROR, var10, var10.getMessage());
            }
         }

         var3.onSettingsRead(var1, var9);
      }

   }

   private void readUnknownFrame(ChannelHandlerContext var1, ByteBuf var2, Http2FrameListener var3) throws Http2Exception {
      var2 = var2.readSlice(var2.readableBytes());
      var3.onUnknownFrame(var1, this.frameType, this.streamId, this.flags, var2);
   }

   private void readWindowUpdateFrame(ChannelHandlerContext var1, ByteBuf var2, Http2FrameListener var3) throws Http2Exception {
      int var4 = Http2CodecUtil.readUnsignedInt(var2);
      if (var4 != 0) {
         var3.onWindowUpdateRead(var1, this.streamId, var4);
      } else {
         throw Http2Exception.streamError(this.streamId, Http2Error.PROTOCOL_ERROR, "Received WINDOW_UPDATE with delta 0 for stream: %d", this.streamId);
      }
   }

   private void resetHeadersContinuationIfEnd(boolean var1) {
      if (var1) {
         this.closeHeadersContinuation();
      }

   }

   private void verifyAssociatedWithAStream() throws Http2Exception {
      if (this.streamId == 0) {
         throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Frame of type %s must be associated with a stream.", this.frameType);
      }
   }

   private void verifyContinuationFrame() throws Http2Exception {
      this.verifyAssociatedWithAStream();
      this.verifyPayloadLength(this.payloadLength);
      HeadersContinuation var1 = this.headersContinuation;
      if (var1 != null) {
         if (this.streamId == var1.getStreamId()) {
            if (this.payloadLength < this.flags.getPaddingPresenceFieldLength()) {
               throw Http2Exception.streamError(this.streamId, Http2Error.FRAME_SIZE_ERROR, "Frame length %d too small for padding.", this.payloadLength);
            }
         } else {
            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Continuation stream ID does not match pending headers. Expected %d, but received %d.", this.headersContinuation.getStreamId(), this.streamId);
         }
      } else {
         throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Received %s frame but not currently processing headers.", this.frameType);
      }
   }

   private void verifyDataFrame() throws Http2Exception {
      this.verifyAssociatedWithAStream();
      this.verifyNotProcessingHeaders();
      this.verifyPayloadLength(this.payloadLength);
      if (this.payloadLength < this.flags.getPaddingPresenceFieldLength()) {
         throw Http2Exception.streamError(this.streamId, Http2Error.FRAME_SIZE_ERROR, "Frame length %d too small.", this.payloadLength);
      }
   }

   private void verifyGoAwayFrame() throws Http2Exception {
      this.verifyNotProcessingHeaders();
      this.verifyPayloadLength(this.payloadLength);
      if (this.streamId == 0) {
         if (this.payloadLength < 8) {
            throw Http2Exception.connectionError(Http2Error.FRAME_SIZE_ERROR, "Frame length %d too small.", this.payloadLength);
         }
      } else {
         throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "A stream ID must be zero.");
      }
   }

   private void verifyHeadersFrame() throws Http2Exception {
      this.verifyAssociatedWithAStream();
      this.verifyNotProcessingHeaders();
      this.verifyPayloadLength(this.payloadLength);
      int var2 = this.flags.getPaddingPresenceFieldLength();
      int var1 = this.flags.getNumPriorityBytes();
      if (this.payloadLength < var2 + var1) {
         var1 = this.streamId;
         Http2Error var4 = Http2Error.FRAME_SIZE_ERROR;
         StringBuilder var3 = new StringBuilder();
         var3.append("Frame length too small.");
         var3.append(this.payloadLength);
         throw Http2Exception.streamError(var1, var4, var3.toString());
      }
   }

   private void verifyNotProcessingHeaders() throws Http2Exception {
      if (this.headersContinuation != null) {
         throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Received frame of type %s while processing headers on stream %d.", this.frameType, this.headersContinuation.getStreamId());
      }
   }

   private void verifyPadding(int var1) throws Http2Exception {
      if (lengthWithoutTrailingPadding(this.payloadLength, var1) < 0) {
         throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Frame payload too small for padding.");
      }
   }

   private void verifyPayloadLength(int var1) throws Http2Exception {
      if (var1 > this.maxFrameSize) {
         throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Total payload length %d exceeds max frame length.", var1);
      }
   }

   private void verifyPingFrame() throws Http2Exception {
      this.verifyNotProcessingHeaders();
      if (this.streamId == 0) {
         if (this.payloadLength != 8) {
            throw Http2Exception.connectionError(Http2Error.FRAME_SIZE_ERROR, "Frame length %d incorrect size for ping.", this.payloadLength);
         }
      } else {
         throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "A stream ID must be zero.");
      }
   }

   private void verifyPriorityFrame() throws Http2Exception {
      this.verifyAssociatedWithAStream();
      this.verifyNotProcessingHeaders();
      if (this.payloadLength != 5) {
         throw Http2Exception.streamError(this.streamId, Http2Error.FRAME_SIZE_ERROR, "Invalid frame length %d.", this.payloadLength);
      }
   }

   private void verifyPushPromiseFrame() throws Http2Exception {
      this.verifyNotProcessingHeaders();
      this.verifyPayloadLength(this.payloadLength);
      int var1 = this.flags.getPaddingPresenceFieldLength();
      if (this.payloadLength < var1 + 4) {
         throw Http2Exception.streamError(this.streamId, Http2Error.FRAME_SIZE_ERROR, "Frame length %d too small.", this.payloadLength);
      }
   }

   private void verifyRstStreamFrame() throws Http2Exception {
      this.verifyAssociatedWithAStream();
      this.verifyNotProcessingHeaders();
      if (this.payloadLength != 4) {
         throw Http2Exception.connectionError(Http2Error.FRAME_SIZE_ERROR, "Invalid frame length %d.", this.payloadLength);
      }
   }

   private void verifySettingsFrame() throws Http2Exception {
      this.verifyNotProcessingHeaders();
      this.verifyPayloadLength(this.payloadLength);
      if (this.streamId == 0) {
         if (this.flags.ack() && this.payloadLength > 0) {
            throw Http2Exception.connectionError(Http2Error.FRAME_SIZE_ERROR, "Ack settings frame must have an empty payload.");
         } else if (this.payloadLength % 6 > 0) {
            throw Http2Exception.connectionError(Http2Error.FRAME_SIZE_ERROR, "Frame length %d invalid.", this.payloadLength);
         }
      } else {
         throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "A stream ID must be zero.");
      }
   }

   private static void verifyStreamOrConnectionId(int var0, String var1) throws Http2Exception {
      if (var0 < 0) {
         throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "%s must be >= 0", var1);
      }
   }

   private void verifyUnknownFrame() throws Http2Exception {
      this.verifyNotProcessingHeaders();
   }

   private void verifyWindowUpdateFrame() throws Http2Exception {
      this.verifyNotProcessingHeaders();
      verifyStreamOrConnectionId(this.streamId, "Stream ID");
      if (this.payloadLength != 4) {
         throw Http2Exception.connectionError(Http2Error.FRAME_SIZE_ERROR, "Invalid frame length %d.", this.payloadLength);
      }
   }

   public void close() {
      this.closeHeadersContinuation();
   }

   public Http2FrameReader.Configuration configuration() {
      return this;
   }

   public Http2FrameSizePolicy frameSizePolicy() {
      return this;
   }

   public Http2HeadersDecoder.Configuration headersConfiguration() {
      return this.headersDecoder.configuration();
   }

   public int maxFrameSize() {
      return this.maxFrameSize;
   }

   public void maxFrameSize(int var1) throws Http2Exception {
      if (Http2CodecUtil.isMaxFrameSizeValid(var1)) {
         this.maxFrameSize = var1;
      } else {
         throw Http2Exception.streamError(this.streamId, Http2Error.FRAME_SIZE_ERROR, "Invalid MAX_FRAME_SIZE specified in sent settings: %d", var1);
      }
   }

   public void readFrame(ChannelHandlerContext var1, ByteBuf var2, Http2FrameListener var3) throws Http2Exception {
      if (this.readError) {
         var2.skipBytes(var2.readableBytes());
      } else {
         boolean var4;
         do {
            RuntimeException var11;
            label86: {
               Http2Exception var12;
               try {
                  try {
                     if (this.readingHeaders) {
                        this.processHeaderState(var2);
                        if (this.readingHeaders) {
                           return;
                        }
                     }

                     this.processPayloadState(var1, var2, var3);
                     if (!this.readingHeaders) {
                        return;
                     }

                     var4 = var2.isReadable();
                     continue;
                  } catch (Http2Exception var8) {
                     var12 = var8;
                  } catch (RuntimeException var9) {
                     var11 = var9;
                     break label86;
                  }
               } catch (Throwable var10) {
                  this.readError = true;
                  PlatformDependent.throwException(var10);
                  break;
               }

               this.readError = Http2Exception.isStreamError(var12) ^ true;
               throw var12;
            }

            this.readError = true;
            throw var11;
         } while(var4);

      }
   }

   protected class HeadersBlockBuilder {
      private ByteBuf headerBlock;
      final DefaultHttp2FrameReader this$0;

      protected HeadersBlockBuilder(DefaultHttp2FrameReader var1) {
         this.this$0 = var1;
      }

      private void headerSizeExceeded() throws Http2Exception {
         this.close();
         Http2CodecUtil.headerListSizeExceeded(this.this$0.headersDecoder.configuration().maxHeaderListSizeGoAway());
      }

      final void addFragment(ByteBuf var1, ByteBufAllocator var2, boolean var3) throws Http2Exception {
         ByteBuf var4;
         if (this.headerBlock == null) {
            if ((long)var1.readableBytes() > this.this$0.headersDecoder.configuration().maxHeaderListSizeGoAway()) {
               this.headerSizeExceeded();
            }

            if (var3) {
               this.headerBlock = var1.retain();
            } else {
               var4 = var2.buffer(var1.readableBytes());
               this.headerBlock = var4;
               var4.writeBytes(var1);
            }

         } else {
            if (this.this$0.headersDecoder.configuration().maxHeaderListSizeGoAway() - (long)var1.readableBytes() < (long)this.headerBlock.readableBytes()) {
               this.headerSizeExceeded();
            }

            if (this.headerBlock.isWritable(var1.readableBytes())) {
               this.headerBlock.writeBytes(var1);
            } else {
               var4 = var2.buffer(this.headerBlock.readableBytes() + var1.readableBytes());
               var4.writeBytes(this.headerBlock);
               var4.writeBytes(var1);
               this.headerBlock.release();
               this.headerBlock = var4;
            }

         }
      }

      void close() {
         ByteBuf var1 = this.headerBlock;
         if (var1 != null) {
            var1.release();
            this.headerBlock = null;
         }

         this.this$0.headersContinuation = null;
      }

      Http2Headers headers() throws Http2Exception {
         Http2Headers var1;
         try {
            var1 = this.this$0.headersDecoder.decodeHeaders(this.this$0.streamId, this.headerBlock);
         } finally {
            this.close();
         }

         return var1;
      }
   }

   private abstract class HeadersContinuation {
      private final HeadersBlockBuilder builder;
      final DefaultHttp2FrameReader this$0;

      private HeadersContinuation(DefaultHttp2FrameReader var1) {
         this.this$0 = var1;
         this.builder = var1.new HeadersBlockBuilder(var1);
      }

      // $FF: synthetic method
      HeadersContinuation(DefaultHttp2FrameReader var1, Object var2) {
         this(var1);
      }

      final void close() {
         this.builder.close();
      }

      abstract int getStreamId();

      final HeadersBlockBuilder headersBlockBuilder() {
         return this.builder;
      }

      abstract void processFragment(boolean var1, ByteBuf var2, Http2FrameListener var3) throws Http2Exception;
   }
}
