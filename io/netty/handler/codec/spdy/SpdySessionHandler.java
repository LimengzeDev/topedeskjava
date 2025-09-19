package io.netty.handler.codec.spdy;

import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.util.internal.ThrowableUtil;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

public class SpdySessionHandler extends ChannelDuplexHandler {
   private static final int DEFAULT_MAX_CONCURRENT_STREAMS = Integer.MAX_VALUE;
   private static final int DEFAULT_WINDOW_SIZE = 65536;
   private static final SpdyProtocolException PROTOCOL_EXCEPTION;
   private static final SpdyProtocolException STREAM_CLOSED;
   private ChannelFutureListener closeSessionFutureListener;
   private int initialReceiveWindowSize = 65536;
   private int initialSendWindowSize = 65536;
   private volatile int initialSessionReceiveWindowSize = 65536;
   private int lastGoodStreamId;
   private int localConcurrentStreams;
   private final int minorVersion;
   private final AtomicInteger pings;
   private boolean receivedGoAwayFrame;
   private int remoteConcurrentStreams;
   private boolean sentGoAwayFrame;
   private final boolean server;
   private final SpdySession spdySession;

   static {
      Class var0 = SpdySessionHandler.class;
      PROTOCOL_EXCEPTION = (SpdyProtocolException)ThrowableUtil.unknownStackTrace(new SpdyProtocolException(), var0, "handleOutboundMessage(...)");
      STREAM_CLOSED = (SpdyProtocolException)ThrowableUtil.unknownStackTrace(new SpdyProtocolException("Stream closed"), var0, "removeStream(...)");
   }

   public SpdySessionHandler(SpdyVersion var1, boolean var2) {
      this.spdySession = new SpdySession(this.initialSendWindowSize, this.initialReceiveWindowSize);
      this.remoteConcurrentStreams = Integer.MAX_VALUE;
      this.localConcurrentStreams = Integer.MAX_VALUE;
      this.pings = new AtomicInteger();
      Objects.requireNonNull(var1, "version");
      this.server = var2;
      this.minorVersion = var1.getMinorVersion();
   }

   private boolean acceptStream(int var1, byte var2, boolean var3, boolean var4) {
      if (!this.receivedGoAwayFrame && !this.sentGoAwayFrame) {
         boolean var6 = this.isRemoteInitiatedId(var1);
         int var5;
         if (var6) {
            var5 = this.localConcurrentStreams;
         } else {
            var5 = this.remoteConcurrentStreams;
         }

         if (this.spdySession.numActiveStreams(var6) >= var5) {
            return false;
         } else {
            this.spdySession.acceptStream(var1, var2, var3, var4, this.initialSendWindowSize, this.initialReceiveWindowSize, var6);
            if (var6) {
               this.lastGoodStreamId = var1;
            }

            return true;
         }
      } else {
         return false;
      }
   }

   private void halfCloseStream(int var1, boolean var2, ChannelFuture var3) {
      if (var2) {
         this.spdySession.closeRemoteSide(var1, this.isRemoteInitiatedId(var1));
      } else {
         this.spdySession.closeLocalSide(var1, this.isRemoteInitiatedId(var1));
      }

      if (this.closeSessionFutureListener != null && this.spdySession.noActiveStreams()) {
         var3.addListener(this.closeSessionFutureListener);
      }

   }

   private void handleOutboundMessage(ChannelHandlerContext var1, Object var2, ChannelPromise var3) throws Exception {
      int var4;
      if (var2 instanceof SpdyDataFrame) {
         SpdyDataFrame var7 = (SpdyDataFrame)var2;
         var4 = var7.streamId();
         if (this.spdySession.isLocalSideClosed(var4)) {
            var7.release();
            var3.setFailure(PROTOCOL_EXCEPTION);
            return;
         }

         int var6 = var7.content().readableBytes();
         int var5 = Math.min(this.spdySession.getSendWindowSize(var4), this.spdySession.getSendWindowSize(0));
         if (var5 <= 0) {
            this.spdySession.putPendingWrite(var4, new SpdySession.PendingWrite(var7, var3));
            return;
         }

         if (var5 < var6) {
            SpdySession var9 = this.spdySession;
            var6 = var5 * -1;
            var9.updateSendWindowSize(var4, var6);
            this.spdySession.updateSendWindowSize(0, var6);
            DefaultSpdyDataFrame var10 = new DefaultSpdyDataFrame(var4, var7.content().readRetainedSlice(var5));
            this.spdySession.putPendingWrite(var4, new SpdySession.PendingWrite(var7, var3));
            var1.write(var10).addListener(new ChannelFutureListener(this, var1) {
               final SpdySessionHandler this$0;
               final ChannelHandlerContext val$context;

               {
                  this.this$0 = var1;
                  this.val$context = var2;
               }

               public void operationComplete(ChannelFuture var1) throws Exception {
                  if (!var1.isSuccess()) {
                     this.this$0.issueSessionError(this.val$context, SpdySessionStatus.INTERNAL_ERROR);
                  }

               }
            });
            return;
         }

         SpdySession var8 = this.spdySession;
         var5 = var6 * -1;
         var8.updateSendWindowSize(var4, var5);
         this.spdySession.updateSendWindowSize(0, var5);
         var3.addListener(new ChannelFutureListener(this, var1) {
            final SpdySessionHandler this$0;
            final ChannelHandlerContext val$context;

            {
               this.this$0 = var1;
               this.val$context = var2;
            }

            public void operationComplete(ChannelFuture var1) throws Exception {
               if (!var1.isSuccess()) {
                  this.this$0.issueSessionError(this.val$context, SpdySessionStatus.INTERNAL_ERROR);
               }

            }
         });
         if (var7.isLast()) {
            this.halfCloseStream(var4, false, var3);
         }
      } else if (var2 instanceof SpdySynStreamFrame) {
         SpdySynStreamFrame var12 = (SpdySynStreamFrame)var2;
         var4 = var12.streamId();
         if (this.isRemoteInitiatedId(var4)) {
            var3.setFailure(PROTOCOL_EXCEPTION);
            return;
         }

         if (!this.acceptStream(var4, var12.priority(), var12.isUnidirectional(), var12.isLast())) {
            var3.setFailure(PROTOCOL_EXCEPTION);
            return;
         }
      } else if (var2 instanceof SpdySynReplyFrame) {
         SpdySynReplyFrame var13 = (SpdySynReplyFrame)var2;
         var4 = var13.streamId();
         if (!this.isRemoteInitiatedId(var4) || this.spdySession.isLocalSideClosed(var4)) {
            var3.setFailure(PROTOCOL_EXCEPTION);
            return;
         }

         if (var13.isLast()) {
            this.halfCloseStream(var4, false, var3);
         }
      } else if (var2 instanceof SpdyRstStreamFrame) {
         this.removeStream(((SpdyRstStreamFrame)var2).streamId(), var3);
      } else if (var2 instanceof SpdySettingsFrame) {
         SpdySettingsFrame var14 = (SpdySettingsFrame)var2;
         var4 = var14.getValue(0);
         if (var4 >= 0 && var4 != this.minorVersion) {
            var3.setFailure(PROTOCOL_EXCEPTION);
            return;
         }

         var4 = var14.getValue(4);
         if (var4 >= 0) {
            this.localConcurrentStreams = var4;
         }

         if (var14.isPersisted(7)) {
            var14.removeValue(7);
         }

         var14.setPersistValue(7, false);
         var4 = var14.getValue(7);
         if (var4 >= 0) {
            this.updateInitialReceiveWindowSize(var4);
         }
      } else if (var2 instanceof SpdyPingFrame) {
         SpdyPingFrame var15 = (SpdyPingFrame)var2;
         if (this.isRemoteInitiatedId(var15.id())) {
            StringBuilder var11 = new StringBuilder();
            var11.append("invalid PING ID: ");
            var11.append(var15.id());
            var1.fireExceptionCaught(new IllegalArgumentException(var11.toString()));
            return;
         }

         this.pings.getAndIncrement();
      } else {
         if (var2 instanceof SpdyGoAwayFrame) {
            var3.setFailure(PROTOCOL_EXCEPTION);
            return;
         }

         if (var2 instanceof SpdyHeadersFrame) {
            SpdyHeadersFrame var16 = (SpdyHeadersFrame)var2;
            var4 = var16.streamId();
            if (this.spdySession.isLocalSideClosed(var4)) {
               var3.setFailure(PROTOCOL_EXCEPTION);
               return;
            }

            if (var16.isLast()) {
               this.halfCloseStream(var4, false, var3);
            }
         } else if (var2 instanceof SpdyWindowUpdateFrame) {
            var3.setFailure(PROTOCOL_EXCEPTION);
            return;
         }
      }

      var1.write(var2, var3);
   }

   private boolean isRemoteInitiatedId(int var1) {
      boolean var2 = SpdyCodecUtil.isServerId(var1);
      boolean var3 = this.server;
      if ((!var3 || var2) && (var3 || !var2)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   private void issueSessionError(ChannelHandlerContext var1, SpdySessionStatus var2) {
      this.sendGoAwayFrame(var1, var2).addListener(new ClosingChannelFutureListener(var1, var1.newPromise()));
   }

   private void issueStreamError(ChannelHandlerContext var1, int var2, SpdyStreamStatus var3) {
      boolean var4 = this.spdySession.isRemoteSideClosed(var2);
      ChannelPromise var5 = var1.newPromise();
      this.removeStream(var2, var5);
      DefaultSpdyRstStreamFrame var6 = new DefaultSpdyRstStreamFrame(var2, var3);
      var1.writeAndFlush(var6, var5);
      if (var4 ^ true) {
         var1.fireChannelRead(var6);
      }

   }

   private void removeStream(int var1, ChannelFuture var2) {
      this.spdySession.removeStream(var1, STREAM_CLOSED, this.isRemoteInitiatedId(var1));
      if (this.closeSessionFutureListener != null && this.spdySession.noActiveStreams()) {
         var2.addListener(this.closeSessionFutureListener);
      }

   }

   private ChannelFuture sendGoAwayFrame(ChannelHandlerContext var1, SpdySessionStatus var2) {
      if (!this.sentGoAwayFrame) {
         this.sentGoAwayFrame = true;
         return var1.writeAndFlush(new DefaultSpdyGoAwayFrame(this.lastGoodStreamId, var2));
      } else {
         return var1.newSucceededFuture();
      }
   }

   private void sendGoAwayFrame(ChannelHandlerContext var1, ChannelPromise var2) {
      if (!var1.channel().isActive()) {
         var1.close(var2);
      } else {
         ChannelFuture var3 = this.sendGoAwayFrame(var1, SpdySessionStatus.OK);
         if (this.spdySession.noActiveStreams()) {
            var3.addListener(new ClosingChannelFutureListener(var1, var2));
         } else {
            this.closeSessionFutureListener = new ClosingChannelFutureListener(var1, var2);
         }

      }
   }

   private void updateInitialReceiveWindowSize(int var1) {
      int var2 = this.initialReceiveWindowSize;
      this.initialReceiveWindowSize = var1;
      this.spdySession.updateAllReceiveWindowSizes(var1 - var2);
   }

   private void updateInitialSendWindowSize(int var1) {
      int var2 = this.initialSendWindowSize;
      this.initialSendWindowSize = var1;
      this.spdySession.updateAllSendWindowSizes(var1 - var2);
   }

   private void updateSendWindowSize(ChannelHandlerContext var1, int var2, int var3) {
      this.spdySession.updateSendWindowSize(var2, var3);

      while(true) {
         SpdySession.PendingWrite var8 = this.spdySession.getPendingWrite(var2);
         if (var8 == null) {
            return;
         }

         SpdyDataFrame var6 = var8.spdyDataFrame;
         int var5 = var6.content().readableBytes();
         var3 = var6.streamId();
         int var4 = Math.min(this.spdySession.getSendWindowSize(var3), this.spdySession.getSendWindowSize(0));
         if (var4 <= 0) {
            return;
         }

         SpdySession var7;
         if (var4 < var5) {
            var7 = this.spdySession;
            var5 = var4 * -1;
            var7.updateSendWindowSize(var3, var5);
            this.spdySession.updateSendWindowSize(0, var5);
            var1.writeAndFlush(new DefaultSpdyDataFrame(var3, var6.content().readRetainedSlice(var4))).addListener(new ChannelFutureListener(this, var1) {
               final SpdySessionHandler this$0;
               final ChannelHandlerContext val$ctx;

               {
                  this.this$0 = var1;
                  this.val$ctx = var2;
               }

               public void operationComplete(ChannelFuture var1) throws Exception {
                  if (!var1.isSuccess()) {
                     this.this$0.issueSessionError(this.val$ctx, SpdySessionStatus.INTERNAL_ERROR);
                  }

               }
            });
         } else {
            this.spdySession.removePendingWrite(var3);
            var7 = this.spdySession;
            var4 = var5 * -1;
            var7.updateSendWindowSize(var3, var4);
            this.spdySession.updateSendWindowSize(0, var4);
            if (var6.isLast()) {
               this.halfCloseStream(var3, false, var8.promise);
            }

            var1.writeAndFlush(var6, var8.promise).addListener(new ChannelFutureListener(this, var1) {
               final SpdySessionHandler this$0;
               final ChannelHandlerContext val$ctx;

               {
                  this.this$0 = var1;
                  this.val$ctx = var2;
               }

               public void operationComplete(ChannelFuture var1) throws Exception {
                  if (!var1.isSuccess()) {
                     this.this$0.issueSessionError(this.val$ctx, SpdySessionStatus.INTERNAL_ERROR);
                  }

               }
            });
         }
      }
   }

   public void channelInactive(ChannelHandlerContext var1) throws Exception {
      Iterator var2 = this.spdySession.activeStreams().keySet().iterator();

      while(var2.hasNext()) {
         this.removeStream((Integer)var2.next(), var1.newSucceededFuture());
      }

      var1.fireChannelInactive();
   }

   public void channelRead(ChannelHandlerContext var1, Object var2) throws Exception {
      int var3;
      int var4;
      if (var2 instanceof SpdyDataFrame) {
         SpdyDataFrame var12 = (SpdyDataFrame)var2;
         var3 = var12.streamId();
         var4 = var12.content().readableBytes() * -1;
         int var5 = this.spdySession.updateReceiveWindowSize(0, var4);
         if (var5 < 0) {
            this.issueSessionError(var1, SpdySessionStatus.PROTOCOL_ERROR);
            return;
         }

         if (var5 <= this.initialSessionReceiveWindowSize / 2) {
            var5 = this.initialSessionReceiveWindowSize - var5;
            this.spdySession.updateReceiveWindowSize(0, var5);
            var1.writeAndFlush(new DefaultSpdyWindowUpdateFrame(0, var5));
         }

         if (!this.spdySession.isActiveStream(var3)) {
            var12.release();
            if (var3 <= this.lastGoodStreamId) {
               this.issueStreamError(var1, var3, SpdyStreamStatus.PROTOCOL_ERROR);
            } else if (!this.sentGoAwayFrame) {
               this.issueStreamError(var1, var3, SpdyStreamStatus.INVALID_STREAM);
            }

            return;
         }

         if (this.spdySession.isRemoteSideClosed(var3)) {
            var12.release();
            this.issueStreamError(var1, var3, SpdyStreamStatus.STREAM_ALREADY_CLOSED);
            return;
         }

         if (!this.isRemoteInitiatedId(var3) && !this.spdySession.hasReceivedReply(var3)) {
            var12.release();
            this.issueStreamError(var1, var3, SpdyStreamStatus.PROTOCOL_ERROR);
            return;
         }

         var4 = this.spdySession.updateReceiveWindowSize(var3, var4);
         if (var4 < this.spdySession.getReceiveWindowSizeLowerBound(var3)) {
            var12.release();
            this.issueStreamError(var1, var3, SpdyStreamStatus.FLOW_CONTROL_ERROR);
            return;
         }

         if (var4 < 0) {
            while(var12.content().readableBytes() > this.initialReceiveWindowSize) {
               var1.writeAndFlush(new DefaultSpdyDataFrame(var3, var12.content().readRetainedSlice(this.initialReceiveWindowSize)));
            }
         }

         if (var4 <= this.initialReceiveWindowSize / 2 && !var12.isLast()) {
            var4 = this.initialReceiveWindowSize - var4;
            this.spdySession.updateReceiveWindowSize(var3, var4);
            var1.writeAndFlush(new DefaultSpdyWindowUpdateFrame(var3, var4));
         }

         if (var12.isLast()) {
            this.halfCloseStream(var3, true, var1.newSucceededFuture());
         }
      } else if (var2 instanceof SpdySynStreamFrame) {
         SpdySynStreamFrame var11 = (SpdySynStreamFrame)var2;
         var3 = var11.streamId();
         if (var11.isInvalid() || !this.isRemoteInitiatedId(var3) || this.spdySession.isActiveStream(var3)) {
            this.issueStreamError(var1, var3, SpdyStreamStatus.PROTOCOL_ERROR);
            return;
         }

         if (var3 <= this.lastGoodStreamId) {
            this.issueSessionError(var1, SpdySessionStatus.PROTOCOL_ERROR);
            return;
         }

         if (!this.acceptStream(var3, var11.priority(), var11.isLast(), var11.isUnidirectional())) {
            this.issueStreamError(var1, var3, SpdyStreamStatus.REFUSED_STREAM);
            return;
         }
      } else if (var2 instanceof SpdySynReplyFrame) {
         SpdySynReplyFrame var10 = (SpdySynReplyFrame)var2;
         var3 = var10.streamId();
         if (var10.isInvalid() || this.isRemoteInitiatedId(var3) || this.spdySession.isRemoteSideClosed(var3)) {
            this.issueStreamError(var1, var3, SpdyStreamStatus.INVALID_STREAM);
            return;
         }

         if (this.spdySession.hasReceivedReply(var3)) {
            this.issueStreamError(var1, var3, SpdyStreamStatus.STREAM_IN_USE);
            return;
         }

         this.spdySession.receivedReply(var3);
         if (var10.isLast()) {
            this.halfCloseStream(var3, true, var1.newSucceededFuture());
         }
      } else if (var2 instanceof SpdyRstStreamFrame) {
         this.removeStream(((SpdyRstStreamFrame)var2).streamId(), var1.newSucceededFuture());
      } else if (var2 instanceof SpdySettingsFrame) {
         SpdySettingsFrame var6 = (SpdySettingsFrame)var2;
         var3 = var6.getValue(0);
         if (var3 >= 0 && var3 != this.minorVersion) {
            this.issueSessionError(var1, SpdySessionStatus.PROTOCOL_ERROR);
            return;
         }

         var3 = var6.getValue(4);
         if (var3 >= 0) {
            this.remoteConcurrentStreams = var3;
         }

         if (var6.isPersisted(7)) {
            var6.removeValue(7);
         }

         var6.setPersistValue(7, false);
         var3 = var6.getValue(7);
         if (var3 >= 0) {
            this.updateInitialSendWindowSize(var3);
         }
      } else if (var2 instanceof SpdyPingFrame) {
         SpdyPingFrame var7 = (SpdyPingFrame)var2;
         if (this.isRemoteInitiatedId(var7.id())) {
            var1.writeAndFlush(var7);
            return;
         }

         if (this.pings.get() == 0) {
            return;
         }

         this.pings.getAndDecrement();
      } else if (var2 instanceof SpdyGoAwayFrame) {
         this.receivedGoAwayFrame = true;
      } else if (var2 instanceof SpdyHeadersFrame) {
         SpdyHeadersFrame var8 = (SpdyHeadersFrame)var2;
         var3 = var8.streamId();
         if (var8.isInvalid()) {
            this.issueStreamError(var1, var3, SpdyStreamStatus.PROTOCOL_ERROR);
            return;
         }

         if (this.spdySession.isRemoteSideClosed(var3)) {
            this.issueStreamError(var1, var3, SpdyStreamStatus.INVALID_STREAM);
            return;
         }

         if (var8.isLast()) {
            this.halfCloseStream(var3, true, var1.newSucceededFuture());
         }
      } else if (var2 instanceof SpdyWindowUpdateFrame) {
         SpdyWindowUpdateFrame var9 = (SpdyWindowUpdateFrame)var2;
         var4 = var9.streamId();
         var3 = var9.deltaWindowSize();
         if (var4 != 0 && this.spdySession.isLocalSideClosed(var4)) {
            return;
         }

         if (this.spdySession.getSendWindowSize(var4) > Integer.MAX_VALUE - var3) {
            if (var4 == 0) {
               this.issueSessionError(var1, SpdySessionStatus.PROTOCOL_ERROR);
            } else {
               this.issueStreamError(var1, var4, SpdyStreamStatus.FLOW_CONTROL_ERROR);
            }

            return;
         }

         this.updateSendWindowSize(var1, var4, var3);
      }

      var1.fireChannelRead(var2);
   }

   public void close(ChannelHandlerContext var1, ChannelPromise var2) throws Exception {
      this.sendGoAwayFrame(var1, var2);
   }

   public void exceptionCaught(ChannelHandlerContext var1, Throwable var2) throws Exception {
      if (var2 instanceof SpdyProtocolException) {
         this.issueSessionError(var1, SpdySessionStatus.PROTOCOL_ERROR);
      }

      var1.fireExceptionCaught(var2);
   }

   public void setSessionReceiveWindowSize(int var1) {
      if (var1 >= 0) {
         this.initialSessionReceiveWindowSize = var1;
      } else {
         throw new IllegalArgumentException("sessionReceiveWindowSize");
      }
   }

   public void write(ChannelHandlerContext var1, Object var2, ChannelPromise var3) throws Exception {
      if (!(var2 instanceof SpdyDataFrame) && !(var2 instanceof SpdySynStreamFrame) && !(var2 instanceof SpdySynReplyFrame) && !(var2 instanceof SpdyRstStreamFrame) && !(var2 instanceof SpdySettingsFrame) && !(var2 instanceof SpdyPingFrame) && !(var2 instanceof SpdyGoAwayFrame) && !(var2 instanceof SpdyHeadersFrame) && !(var2 instanceof SpdyWindowUpdateFrame)) {
         var1.write(var2, var3);
      } else {
         this.handleOutboundMessage(var1, var2, var3);
      }

   }

   private static final class ClosingChannelFutureListener implements ChannelFutureListener {
      private final ChannelHandlerContext ctx;
      private final ChannelPromise promise;

      ClosingChannelFutureListener(ChannelHandlerContext var1, ChannelPromise var2) {
         this.ctx = var1;
         this.promise = var2;
      }

      public void operationComplete(ChannelFuture var1) throws Exception {
         this.ctx.close(this.promise);
      }
   }
}
