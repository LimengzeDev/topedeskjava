package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.UnsupportedMessageTypeException;
import io.netty.handler.codec.http.HttpServerUpgradeHandler;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;

public class Http2FrameCodec extends Http2ConnectionHandler {
   static final boolean $assertionsDisabled = false;
   private static final InternalLogger LOG = InternalLoggerFactory.getInstance(Http2FrameCodec.class);
   private ChannelHandlerContext ctx;
   private DefaultHttp2FrameStream frameStreamToInitialize;
   private final Integer initialFlowControlWindowSize;
   private int numBufferedStreams;
   private final Http2Connection.PropertyKey streamKey;
   private final Http2Connection.PropertyKey upgradeKey;

   Http2FrameCodec(Http2ConnectionEncoder var1, Http2ConnectionDecoder var2, Http2Settings var3) {
      super(var2, var1, var3);
      var2.frameListener(new FrameListener(this));
      this.connection().addListener(new ConnectionListener(this));
      ((Http2RemoteFlowController)this.connection().remote().flowController()).listener(new Http2RemoteFlowControllerListener(this));
      this.streamKey = this.connection().newKey();
      this.upgradeKey = this.connection().newKey();
      this.initialFlowControlWindowSize = var3.initialWindowSize();
   }

   // $FF: synthetic method
   static int access$610(Http2FrameCodec var0) {
      int var1 = var0.numBufferedStreams--;
      return var1;
   }

   private void increaseInitialConnectionWindow(int var1) throws Http2Exception {
      ((Http2LocalFlowController)this.connection().local().flowController()).incrementWindowSize(this.connection().connectionStream(), var1);
   }

   private static void notifyHeaderWritePromise(ChannelFuture var0, ChannelPromise var1) {
      Throwable var2 = var0.cause();
      if (var2 == null) {
         var1.setSuccess();
      } else {
         var1.setFailure(var2);
      }

   }

   private void onStreamActive0(Http2Stream var1) {
      if (!this.connection().local().isValidStreamId(var1.id())) {
         DefaultHttp2FrameStream var2 = this.newStream().setStreamAndProperty(this.streamKey, var1);
         this.onHttp2StreamStateChanged(this.ctx, var2);
      }
   }

   private void tryExpandConnectionFlowControlWindow(Http2Connection var1) throws Http2Exception {
      if (this.initialFlowControlWindowSize != null) {
         Http2Stream var3 = var1.connectionStream();
         Http2LocalFlowController var4 = (Http2LocalFlowController)var1.local().flowController();
         int var2 = this.initialFlowControlWindowSize - var4.initialWindowSize(var3);
         if (var2 > 0) {
            var4.incrementWindowSize(var3, Math.max(var2 << 1, var2));
            this.flush(this.ctx);
         }
      }

   }

   private void writeGoAwayFrame(ChannelHandlerContext var1, Http2GoAwayFrame var2, ChannelPromise var3) {
      if (var2.lastStreamId() <= -1) {
         long var6 = (long)this.connection().remote().lastStreamCreated() + (long)var2.extraStreamIds() * 2L;
         long var4 = var6;
         if (var6 > 2147483647L) {
            var4 = 2147483647L;
         }

         this.goAway(var1, (int)var4, var2.errorCode(), var2.content(), var3);
      } else {
         var2.release();
         throw new IllegalArgumentException("Last stream id must not be set on GOAWAY frame");
      }
   }

   private void writeHeadersFrame(ChannelHandlerContext var1, Http2HeadersFrame var2, ChannelPromise var3) {
      if (Http2CodecUtil.isStreamIdValid(var2.stream().id())) {
         this.encoder().writeHeaders(var1, var2.stream().id(), var2.headers(), var2.padding(), var2.isEndStream(), var3);
      } else {
         DefaultHttp2FrameStream var5 = (DefaultHttp2FrameStream)var2.stream();
         int var4 = this.connection().local().incrementAndGetNextStreamId();
         if (var4 < 0) {
            var3.setFailure(new Http2NoMoreStreamIdsException());
            return;
         }

         var5.id = var4;
         this.frameStreamToInitialize = var5;
         ChannelPromise var6 = var1.newPromise();
         this.encoder().writeHeaders(var1, var4, var2.headers(), var2.padding(), var2.isEndStream(), var6);
         if (var6.isDone()) {
            notifyHeaderWritePromise(var6, var3);
         } else {
            ++this.numBufferedStreams;
            var6.addListener(new ChannelFutureListener(this, var3) {
               final Http2FrameCodec this$0;
               final ChannelPromise val$promise;

               {
                  this.this$0 = var1;
                  this.val$promise = var2;
               }

               public void operationComplete(ChannelFuture var1) throws Exception {
                  Http2FrameCodec.access$610(this.this$0);
                  Http2FrameCodec.notifyHeaderWritePromise(var1, this.val$promise);
               }
            });
         }
      }

   }

   final boolean consumeBytes(int var1, int var2) throws Http2Exception {
      Http2Stream var3 = this.connection().stream(var1);
      if (var1 == 1) {
         Boolean var4 = (Boolean)var3.getProperty(this.upgradeKey);
         if (Boolean.TRUE.equals(var4)) {
            return false;
         }
      }

      return ((Http2LocalFlowController)this.connection().local().flowController()).consumeBytes(var3, var2);
   }

   final void forEachActiveStream(Http2FrameStreamVisitor var1) throws Http2Exception {
      this.connection().forEachActiveStream(new Http2StreamVisitor(this, var1) {
         final Http2FrameCodec this$0;
         final Http2FrameStreamVisitor val$streamVisitor;

         {
            this.this$0 = var1;
            this.val$streamVisitor = var2;
         }

         public boolean visit(Http2Stream var1) {
            try {
               boolean var2 = this.val$streamVisitor.visit((Http2FrameStream)var1.getProperty(this.this$0.streamKey));
               return var2;
            } catch (Throwable var5) {
               Http2FrameCodec var6 = this.this$0;
               var6.onError(var6.ctx, false, var5);
               return false;
            }
         }
      });
   }

   public final void handlerAdded(ChannelHandlerContext var1) throws Exception {
      this.ctx = var1;
      super.handlerAdded(var1);
      this.handlerAdded0(var1);
      Http2Connection var2 = this.connection();
      if (var2.isServer()) {
         this.tryExpandConnectionFlowControlWindow(var2);
      }

   }

   void handlerAdded0(ChannelHandlerContext var1) throws Exception {
   }

   protected final boolean isGracefulShutdownComplete() {
      boolean var1;
      if (super.isGracefulShutdownComplete() && this.numBufferedStreams == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   final boolean isWritable(DefaultHttp2FrameStream var1) {
      Http2Stream var3 = var1.stream;
      boolean var2;
      if (var3 != null && ((Http2RemoteFlowController)this.connection().remote().flowController()).isWritable(var3)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   DefaultHttp2FrameStream newStream() {
      return new DefaultHttp2FrameStream();
   }

   protected void onConnectionError(ChannelHandlerContext var1, boolean var2, Throwable var3, Http2Exception var4) {
      if (!var2) {
         var1.fireExceptionCaught(var3);
      }

      super.onConnectionError(var1, var2, var3, var4);
   }

   void onHttp2Frame(ChannelHandlerContext var1, Http2Frame var2) {
      var1.fireChannelRead(var2);
   }

   void onHttp2FrameStreamException(ChannelHandlerContext var1, Http2FrameStreamException var2) {
      var1.fireExceptionCaught(var2);
   }

   void onHttp2StreamStateChanged(ChannelHandlerContext var1, Http2FrameStream var2) {
      var1.fireUserEventTriggered(Http2FrameStreamEvent.stateChanged(var2));
   }

   void onHttp2StreamWritabilityChanged(ChannelHandlerContext var1, Http2FrameStream var2, boolean var3) {
      var1.fireUserEventTriggered(Http2FrameStreamEvent.writabilityChanged(var2));
   }

   void onHttp2UnknownStreamError(ChannelHandlerContext var1, Throwable var2, Http2Exception.StreamException var3) {
      LOG.warn("Stream exception thrown for unkown stream {}.", var3.streamId(), var2);
   }

   protected final void onStreamError(ChannelHandlerContext var1, boolean var2, Throwable var3, Http2Exception.StreamException var4) {
      int var5 = var4.streamId();
      Http2Stream var6 = this.connection().stream(var5);
      if (var6 == null) {
         this.onHttp2UnknownStreamError(var1, var3, var4);
         super.onStreamError(var1, var2, var3, var4);
      } else {
         Http2FrameStream var7 = (Http2FrameStream)var6.getProperty(this.streamKey);
         if (var7 == null) {
            LOG.warn("Stream exception thrown without stream object attached.", var3);
            super.onStreamError(var1, var2, var3, var4);
         } else {
            if (!var2) {
               this.onHttp2FrameStreamException(var1, new Http2FrameStreamException(var7, var4.error(), var3));
            }

         }
      }
   }

   void onUpgradeEvent(ChannelHandlerContext var1, HttpServerUpgradeHandler.UpgradeEvent var2) {
      var1.fireUserEventTriggered(var2);
   }

   public final void userEventTriggered(ChannelHandlerContext var1, Object var2) throws Exception {
      if (var2 == Http2ConnectionPrefaceAndSettingsFrameWrittenEvent.INSTANCE) {
         this.tryExpandConnectionFlowControlWindow(this.connection());
      } else if (var2 instanceof HttpServerUpgradeHandler.UpgradeEvent) {
         HttpServerUpgradeHandler.UpgradeEvent var6 = (HttpServerUpgradeHandler.UpgradeEvent)var2;

         try {
            this.onUpgradeEvent(var1, var6.retain());
            Http2Stream var3 = this.connection().stream(1);
            if (var3.getProperty(this.streamKey) == null) {
               this.onStreamActive0(var3);
            }

            var6.upgradeRequest().headers().setInt(HttpConversionUtil.ExtensionHeaderNames.STREAM_ID.text(), 1);
            var3.setProperty(this.upgradeKey, true);
            InboundHttpToHttp2Adapter.handle(var1, this.connection(), this.decoder().frameListener(), var6.upgradeRequest().retain());
         } finally {
            var6.release();
         }

         return;
      }

      super.userEventTriggered(var1, var2);
   }

   public void write(ChannelHandlerContext var1, Object var2, ChannelPromise var3) {
      if (var2 instanceof Http2DataFrame) {
         Http2DataFrame var18 = (Http2DataFrame)var2;
         this.encoder().writeData(var1, var18.stream().id(), var18.content(), var18.padding(), var18.isEndStream(), var3);
      } else if (var2 instanceof Http2HeadersFrame) {
         this.writeHeadersFrame(var1, (Http2HeadersFrame)var2, var3);
      } else if (var2 instanceof Http2WindowUpdateFrame) {
         Throwable var10000;
         label196: {
            Http2WindowUpdateFrame var16 = (Http2WindowUpdateFrame)var2;
            Http2FrameStream var19 = var16.stream();
            boolean var10001;
            if (var19 == null) {
               try {
                  this.increaseInitialConnectionWindow(var16.windowSizeIncrement());
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label196;
               }
            } else {
               try {
                  this.consumeBytes(var19.id(), var16.windowSizeIncrement());
               } catch (Throwable var14) {
                  var10000 = var14;
                  var10001 = false;
                  break label196;
               }
            }

            label190:
            try {
               var3.setSuccess();
               return;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label190;
            }
         }

         Throwable var17 = var10000;
         var3.setFailure(var17);
      } else if (var2 instanceof Http2ResetFrame) {
         Http2ResetFrame var20 = (Http2ResetFrame)var2;
         this.encoder().writeRstStream(var1, var20.stream().id(), var20.errorCode(), var3);
      } else if (var2 instanceof Http2PingFrame) {
         Http2PingFrame var21 = (Http2PingFrame)var2;
         this.encoder().writePing(var1, var21.ack(), var21.content(), var3);
      } else if (var2 instanceof Http2SettingsFrame) {
         this.encoder().writeSettings(var1, ((Http2SettingsFrame)var2).settings(), var3);
      } else if (var2 instanceof Http2GoAwayFrame) {
         this.writeGoAwayFrame(var1, (Http2GoAwayFrame)var2, var3);
      } else {
         if (var2 instanceof Http2Frame) {
            ReferenceCountUtil.release(var2);
            throw new UnsupportedMessageTypeException(var2, new Class[0]);
         }

         var1.write(var2, var3);
      }

   }

   private final class ConnectionListener extends Http2ConnectionAdapter {
      final Http2FrameCodec this$0;

      private ConnectionListener(Http2FrameCodec var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      ConnectionListener(Http2FrameCodec var1, Object var2) {
         this(var1);
      }

      public void onStreamActive(Http2Stream var1) {
         this.this$0.onStreamActive0(var1);
      }

      public void onStreamAdded(Http2Stream var1) {
         if (this.this$0.frameStreamToInitialize != null && var1.id() == this.this$0.frameStreamToInitialize.id()) {
            this.this$0.frameStreamToInitialize.setStreamAndProperty(this.this$0.streamKey, var1);
            this.this$0.frameStreamToInitialize = null;
         }

      }

      public void onStreamClosed(Http2Stream var1) {
         DefaultHttp2FrameStream var3 = (DefaultHttp2FrameStream)var1.getProperty(this.this$0.streamKey);
         if (var3 != null) {
            Http2FrameCodec var2 = this.this$0;
            var2.onHttp2StreamStateChanged(var2.ctx, var3);
         }

      }

      public void onStreamHalfClosed(Http2Stream var1) {
         DefaultHttp2FrameStream var2 = (DefaultHttp2FrameStream)var1.getProperty(this.this$0.streamKey);
         if (var2 != null) {
            Http2FrameCodec var3 = this.this$0;
            var3.onHttp2StreamStateChanged(var3.ctx, var2);
         }

      }
   }

   static class DefaultHttp2FrameStream implements Http2FrameStream {
      static final boolean $assertionsDisabled = false;
      private volatile int id = -1;
      volatile Http2Stream stream;

      public int id() {
         Http2Stream var2 = this.stream;
         int var1;
         if (var2 == null) {
            var1 = this.id;
         } else {
            var1 = var2.id();
         }

         return var1;
      }

      DefaultHttp2FrameStream setStreamAndProperty(Http2Connection.PropertyKey var1, Http2Stream var2) {
         this.stream = var2;
         var2.setProperty(var1, this);
         return this;
      }

      public Http2Stream.State state() {
         Http2Stream var1 = this.stream;
         Http2Stream.State var2;
         if (var1 == null) {
            var2 = Http2Stream.State.IDLE;
         } else {
            var2 = var1.state();
         }

         return var2;
      }

      public String toString() {
         return String.valueOf(this.id());
      }
   }

   private final class FrameListener implements Http2FrameListener {
      final Http2FrameCodec this$0;

      private FrameListener(Http2FrameCodec var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      FrameListener(Http2FrameCodec var1, Object var2) {
         this(var1);
      }

      private Http2FrameStream requireStream(int var1) {
         Http2FrameStream var2 = (Http2FrameStream)this.this$0.connection().stream(var1).getProperty(this.this$0.streamKey);
         if (var2 != null) {
            return var2;
         } else {
            StringBuilder var3 = new StringBuilder();
            var3.append("Stream object required for identifier: ");
            var3.append(var1);
            throw new IllegalStateException(var3.toString());
         }
      }

      public int onDataRead(ChannelHandlerContext var1, int var2, ByteBuf var3, int var4, boolean var5) {
         this.this$0.onHttp2Frame(var1, (new DefaultHttp2DataFrame(var3, var5, var4)).stream(this.requireStream(var2)).retain());
         return 0;
      }

      public void onGoAwayRead(ChannelHandlerContext var1, int var2, long var3, ByteBuf var5) {
         this.this$0.onHttp2Frame(var1, (new DefaultHttp2GoAwayFrame(var2, var3, var5)).retain());
      }

      public void onHeadersRead(ChannelHandlerContext var1, int var2, Http2Headers var3, int var4, short var5, boolean var6, int var7, boolean var8) {
         this.onHeadersRead(var1, var2, var3, var7, var8);
      }

      public void onHeadersRead(ChannelHandlerContext var1, int var2, Http2Headers var3, int var4, boolean var5) {
         this.this$0.onHttp2Frame(var1, (new DefaultHttp2HeadersFrame(var3, var5, var4)).stream(this.requireStream(var2)));
      }

      public void onPingAckRead(ChannelHandlerContext var1, long var2) {
         this.this$0.onHttp2Frame(var1, new DefaultHttp2PingFrame(var2, true));
      }

      public void onPingRead(ChannelHandlerContext var1, long var2) {
         this.this$0.onHttp2Frame(var1, new DefaultHttp2PingFrame(var2, false));
      }

      public void onPriorityRead(ChannelHandlerContext var1, int var2, int var3, short var4, boolean var5) {
      }

      public void onPushPromiseRead(ChannelHandlerContext var1, int var2, int var3, Http2Headers var4, int var5) {
      }

      public void onRstStreamRead(ChannelHandlerContext var1, int var2, long var3) {
         this.this$0.onHttp2Frame(var1, (new DefaultHttp2ResetFrame(var3)).stream(this.requireStream(var2)));
      }

      public void onSettingsAckRead(ChannelHandlerContext var1) {
      }

      public void onSettingsRead(ChannelHandlerContext var1, Http2Settings var2) {
         this.this$0.onHttp2Frame(var1, new DefaultHttp2SettingsFrame(var2));
      }

      public void onUnknownFrame(ChannelHandlerContext var1, byte var2, int var3, Http2Flags var4, ByteBuf var5) {
         this.this$0.onHttp2Frame(var1, (new DefaultHttp2UnknownFrame(var2, var4, var5)).stream(this.requireStream(var3)).retain());
      }

      public void onWindowUpdateRead(ChannelHandlerContext var1, int var2, int var3) {
         if (var2 != 0) {
            this.this$0.onHttp2Frame(var1, (new DefaultHttp2WindowUpdateFrame(var3)).stream(this.requireStream(var2)));
         }
      }
   }

   private final class Http2RemoteFlowControllerListener implements Http2RemoteFlowController.Listener {
      final Http2FrameCodec this$0;

      private Http2RemoteFlowControllerListener(Http2FrameCodec var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      Http2RemoteFlowControllerListener(Http2FrameCodec var1, Object var2) {
         this(var1);
      }

      public void writabilityChanged(Http2Stream var1) {
         Http2FrameStream var2 = (Http2FrameStream)var1.getProperty(this.this$0.streamKey);
         if (var2 != null) {
            Http2FrameCodec var3 = this.this$0;
            var3.onHttp2StreamWritabilityChanged(var3.ctx, var2, ((Http2RemoteFlowController)this.this$0.connection().remote().flowController()).isWritable(var1));
         }
      }
   }
}
