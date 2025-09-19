package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.http.HttpStatusClass;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.util.List;

public class DefaultHttp2ConnectionDecoder implements Http2ConnectionDecoder {
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(DefaultHttp2ConnectionDecoder.class);
   private final Http2Connection connection;
   private final Http2ConnectionEncoder encoder;
   private final Http2FrameReader frameReader;
   private Http2FrameListener internalFrameListener;
   private Http2LifecycleManager lifecycleManager;
   private Http2FrameListener listener;
   private final Http2PromisedRequestVerifier requestVerifier;

   public DefaultHttp2ConnectionDecoder(Http2Connection var1, Http2ConnectionEncoder var2, Http2FrameReader var3) {
      this(var1, var2, var3, Http2PromisedRequestVerifier.ALWAYS_VERIFY);
   }

   public DefaultHttp2ConnectionDecoder(Http2Connection var1, Http2ConnectionEncoder var2, Http2FrameReader var3, Http2PromisedRequestVerifier var4) {
      this.internalFrameListener = new PrefaceFrameListener(this);
      this.connection = (Http2Connection)ObjectUtil.checkNotNull(var1, "connection");
      this.frameReader = (Http2FrameReader)ObjectUtil.checkNotNull(var3, "frameReader");
      this.encoder = (Http2ConnectionEncoder)ObjectUtil.checkNotNull(var2, "encoder");
      this.requestVerifier = (Http2PromisedRequestVerifier)ObjectUtil.checkNotNull(var4, "requestVerifier");
      if (var1.local().flowController() == null) {
         var1.local().flowController(new DefaultHttp2LocalFlowController(var1));
      }

      ((Http2LocalFlowController)var1.local().flowController()).frameWriter(var2.frameWriter());
   }

   // $FF: synthetic method
   static int access$200(DefaultHttp2ConnectionDecoder var0, Http2Stream var1) {
      return var0.unconsumedBytes(var1);
   }

   private int unconsumedBytes(Http2Stream var1) {
      return this.flowController().unconsumedBytes(var1);
   }

   protected long calculateMaxHeaderListSizeGoAway(long var1) {
      return Http2CodecUtil.calculateMaxHeaderListSizeGoAway(var1);
   }

   public void close() {
      this.frameReader.close();
   }

   public Http2Connection connection() {
      return this.connection;
   }

   public void decodeFrame(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Http2Exception {
      this.frameReader.readFrame(var1, var2, this.internalFrameListener);
   }

   public final Http2LocalFlowController flowController() {
      return (Http2LocalFlowController)this.connection.local().flowController();
   }

   public Http2FrameListener frameListener() {
      return this.listener;
   }

   public void frameListener(Http2FrameListener var1) {
      this.listener = (Http2FrameListener)ObjectUtil.checkNotNull(var1, "listener");
   }

   Http2FrameListener internalFrameListener() {
      return this.internalFrameListener;
   }

   public void lifecycleManager(Http2LifecycleManager var1) {
      this.lifecycleManager = (Http2LifecycleManager)ObjectUtil.checkNotNull(var1, "lifecycleManager");
   }

   public Http2Settings localSettings() {
      Http2Settings var2 = new Http2Settings();
      Http2FrameReader.Configuration var3 = this.frameReader.configuration();
      Http2HeadersDecoder.Configuration var1 = var3.headersConfiguration();
      Http2FrameSizePolicy var4 = var3.frameSizePolicy();
      var2.initialWindowSize(this.flowController().initialWindowSize());
      var2.maxConcurrentStreams((long)this.connection.remote().maxActiveStreams());
      var2.headerTableSize(var1.maxHeaderTableSize());
      var2.maxFrameSize(var4.maxFrameSize());
      var2.maxHeaderListSize(var1.maxHeaderListSize());
      if (!this.connection.isServer()) {
         var2.pushEnabled(this.connection.local().allowPushTo());
      }

      return var2;
   }

   void onGoAwayRead0(ChannelHandlerContext var1, int var2, long var3, ByteBuf var5) throws Http2Exception {
      if (this.connection.goAwayReceived() && this.connection.local().lastStreamKnownByPeer() < var2) {
         throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "lastStreamId MUST NOT increase. Current value: %d new value: %d", this.connection.local().lastStreamKnownByPeer(), var2);
      } else {
         this.listener.onGoAwayRead(var1, var2, var3, var5);
         this.connection.goAwayReceived(var2, var3, var5);
      }
   }

   void onUnknownFrame0(ChannelHandlerContext var1, byte var2, int var3, Http2Flags var4, ByteBuf var5) throws Http2Exception {
      this.listener.onUnknownFrame(var1, var2, var3, var4, var5);
   }

   public boolean prefaceReceived() {
      boolean var1;
      if (FrameReadListener.class == this.internalFrameListener.getClass()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private final class FrameReadListener implements Http2FrameListener {
      final DefaultHttp2ConnectionDecoder this$0;

      private FrameReadListener(DefaultHttp2ConnectionDecoder var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      FrameReadListener(DefaultHttp2ConnectionDecoder var1, Object var2) {
         this(var1);
      }

      private void applyLocalSettings(Http2Settings var1) throws Http2Exception {
         Boolean var4 = var1.pushEnabled();
         Http2FrameReader.Configuration var2 = this.this$0.frameReader.configuration();
         Http2HeadersDecoder.Configuration var3 = var2.headersConfiguration();
         Http2FrameSizePolicy var6 = var2.frameSizePolicy();
         if (var4 != null) {
            if (this.this$0.connection.isServer()) {
               throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Server sending SETTINGS frame with ENABLE_PUSH specified");
            }

            this.this$0.connection.local().allowPushTo(var4);
         }

         Long var8 = var1.maxConcurrentStreams();
         if (var8 != null) {
            this.this$0.connection.remote().maxActiveStreams((int)Math.min(var8, 2147483647L));
         }

         var8 = var1.headerTableSize();
         if (var8 != null) {
            var3.maxHeaderTableSize(var8);
         }

         var8 = var1.maxHeaderListSize();
         if (var8 != null) {
            var3.maxHeaderListSize(var8, this.this$0.calculateMaxHeaderListSizeGoAway(var8));
         }

         Integer var7 = var1.maxFrameSize();
         if (var7 != null) {
            var6.maxFrameSize(var7);
         }

         Integer var5 = var1.initialWindowSize();
         if (var5 != null) {
            this.this$0.flowController().initialWindowSize(var5);
         }

      }

      private boolean shouldIgnoreHeadersOrDataFrame(ChannelHandlerContext var1, int var2, Http2Stream var3, String var4) throws Http2Exception {
         if (var3 == null) {
            if (this.streamCreatedAfterGoAwaySent(var2)) {
               DefaultHttp2ConnectionDecoder.logger.info("{} ignoring {} frame for stream {}. Stream sent after GOAWAY sent", var1.channel(), var4, var2);
               return true;
            } else {
               throw Http2Exception.streamError(var2, Http2Error.STREAM_CLOSED, "Received %s frame for an unknown stream %d", var4, var2);
            }
         } else if (!var3.isResetSent() && !this.streamCreatedAfterGoAwaySent(var2)) {
            return false;
         } else {
            if (DefaultHttp2ConnectionDecoder.logger.isInfoEnabled()) {
               InternalLogger var5 = DefaultHttp2ConnectionDecoder.logger;
               Channel var6 = var1.channel();
               String var7;
               if (var3.isResetSent()) {
                  var7 = "RST_STREAM sent.";
               } else {
                  StringBuilder var8 = new StringBuilder();
                  var8.append("Stream created after GOAWAY sent. Last known stream by peer ");
                  var8.append(this.this$0.connection.remote().lastStreamKnownByPeer());
                  var7 = var8.toString();
               }

               var5.info("{} ignoring {} frame for stream {} {}", var6, var4, var7);
            }

            return true;
         }
      }

      private boolean streamCreatedAfterGoAwaySent(int var1) {
         Http2Connection.Endpoint var3 = this.this$0.connection.remote();
         boolean var2;
         if (this.this$0.connection.goAwaySent() && var3.isValidStreamId(var1) && var1 > var3.lastStreamKnownByPeer()) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      private void verifyStreamMayHaveExisted(int var1) throws Http2Exception {
         if (!this.this$0.connection.streamMayHaveExisted(var1)) {
            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Stream %d does not exist", var1);
         }
      }

      public int onDataRead(ChannelHandlerContext param1, int param2, ByteBuf param3, int param4, boolean param5) throws Http2Exception {
         // $FF: Couldn't be decompiled
      }

      public void onGoAwayRead(ChannelHandlerContext var1, int var2, long var3, ByteBuf var5) throws Http2Exception {
         this.this$0.onGoAwayRead0(var1, var2, var3, var5);
      }

      public void onHeadersRead(ChannelHandlerContext var1, int var2, Http2Headers var3, int var4, short var5, boolean var6, int var7, boolean var8) throws Http2Exception {
         Http2Stream var12 = this.this$0.connection.stream(var2);
         boolean var9;
         if (var12 == null && !this.this$0.connection.streamMayHaveExisted(var2)) {
            var12 = this.this$0.connection.remote().createStream(var2, var8);
            if (var12.state() == Http2Stream.State.HALF_CLOSED_REMOTE) {
               var9 = true;
            } else {
               var9 = false;
            }
         } else {
            var9 = false;
         }

         if (!this.shouldIgnoreHeadersOrDataFrame(var1, var2, var12, "HEADERS")) {
            boolean var11;
            if (!this.this$0.connection.isServer() && HttpStatusClass.valueOf(var3.status()) == HttpStatusClass.INFORMATIONAL) {
               var11 = true;
            } else {
               var11 = false;
            }

            if ((!var11 && var8 || !var12.isHeadersReceived()) && !var12.isTrailersReceived()) {
               int var10 = null.$SwitchMap$io$netty$handler$codec$http2$Http2Stream$State[var12.state().ordinal()];
               if (var10 != 1 && var10 != 2) {
                  if (var10 != 3) {
                     if (var10 == 4) {
                        throw Http2Exception.streamError(var12.id(), Http2Error.STREAM_CLOSED, "Stream %d in unexpected state: %s", var12.id(), var12.state());
                     }

                     if (var10 != 5) {
                        throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Stream %d in unexpected state: %s", var12.id(), var12.state());
                     }

                     var12.open(var8);
                  } else if (!var9) {
                     throw Http2Exception.streamError(var12.id(), Http2Error.STREAM_CLOSED, "Stream %d in unexpected state: %s", var12.id(), var12.state());
                  }
               }

               var12.headersReceived(var11);
               this.this$0.encoder.flowController().updateDependencyTree(var2, var4, var5, var6);
               this.this$0.listener.onHeadersRead(var1, var2, var3, var4, var5, var6, var7, var8);
               if (var8) {
                  this.this$0.lifecycleManager.closeStreamRemote(var12, var1.newSucceededFuture());
               }

            } else {
               throw Http2Exception.streamError(var2, Http2Error.PROTOCOL_ERROR, "Stream %d received too many headers EOS: %s state: %s", var2, var8, var12.state());
            }
         }
      }

      public void onHeadersRead(ChannelHandlerContext var1, int var2, Http2Headers var3, int var4, boolean var5) throws Http2Exception {
         this.onHeadersRead(var1, var2, var3, 0, (short)16, false, var4, var5);
      }

      public void onPingAckRead(ChannelHandlerContext var1, long var2) throws Http2Exception {
         this.this$0.listener.onPingAckRead(var1, var2);
      }

      public void onPingRead(ChannelHandlerContext var1, long var2) throws Http2Exception {
         this.this$0.encoder.writePing(var1, true, var2, var1.newPromise());
         this.this$0.listener.onPingRead(var1, var2);
      }

      public void onPriorityRead(ChannelHandlerContext var1, int var2, int var3, short var4, boolean var5) throws Http2Exception {
         this.this$0.encoder.flowController().updateDependencyTree(var2, var3, var4, var5);
         this.this$0.listener.onPriorityRead(var1, var2, var3, var4, var5);
      }

      public void onPushPromiseRead(ChannelHandlerContext var1, int var2, int var3, Http2Headers var4, int var5) throws Http2Exception {
         if (!this.this$0.connection().isServer()) {
            Http2Stream var7 = this.this$0.connection.stream(var2);
            if (!this.shouldIgnoreHeadersOrDataFrame(var1, var2, var7, "PUSH_PROMISE")) {
               if (var7 != null) {
                  int var6 = null.$SwitchMap$io$netty$handler$codec$http2$Http2Stream$State[var7.state().ordinal()];
                  if (var6 != 1 && var6 != 2) {
                     throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Stream %d in unexpected state for receiving push promise: %s", var7.id(), var7.state());
                  } else if (this.this$0.requestVerifier.isAuthoritative(var1, var4)) {
                     if (this.this$0.requestVerifier.isCacheable(var4)) {
                        if (this.this$0.requestVerifier.isSafe(var4)) {
                           this.this$0.connection.remote().reservePushStream(var3, var7);
                           this.this$0.listener.onPushPromiseRead(var1, var2, var3, var4, var5);
                        } else {
                           throw Http2Exception.streamError(var3, Http2Error.PROTOCOL_ERROR, "Promised request on stream %d for promised stream %d is not known to be safe", var2, var3);
                        }
                     } else {
                        throw Http2Exception.streamError(var3, Http2Error.PROTOCOL_ERROR, "Promised request on stream %d for promised stream %d is not known to be cacheable", var2, var3);
                     }
                  } else {
                     throw Http2Exception.streamError(var3, Http2Error.PROTOCOL_ERROR, "Promised request on stream %d for promised stream %d is not authoritative", var2, var3);
                  }
               } else {
                  throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Stream %d does not exist", var2);
               }
            }
         } else {
            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "A client cannot push.");
         }
      }

      public void onRstStreamRead(ChannelHandlerContext var1, int var2, long var3) throws Http2Exception {
         Http2Stream var6 = this.this$0.connection.stream(var2);
         if (var6 == null) {
            this.verifyStreamMayHaveExisted(var2);
         } else {
            int var5 = null.$SwitchMap$io$netty$handler$codec$http2$Http2Stream$State[var6.state().ordinal()];
            if (var5 != 4) {
               if (var5 != 6) {
                  this.this$0.listener.onRstStreamRead(var1, var2, var3);
                  this.this$0.lifecycleManager.closeStream(var6, var1.newSucceededFuture());
               } else {
                  throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "RST_STREAM received for IDLE stream %d", var2);
               }
            }
         }
      }

      public void onSettingsAckRead(ChannelHandlerContext var1) throws Http2Exception {
         Http2Settings var2 = this.this$0.encoder.pollSentSettings();
         if (var2 != null) {
            this.applyLocalSettings(var2);
         }

         this.this$0.listener.onSettingsAckRead(var1);
      }

      public void onSettingsRead(ChannelHandlerContext var1, Http2Settings var2) throws Http2Exception {
         this.this$0.encoder.writeSettingsAck(var1, var1.newPromise());
         this.this$0.encoder.remoteSettings(var2);
         this.this$0.listener.onSettingsRead(var1, var2);
      }

      public void onUnknownFrame(ChannelHandlerContext var1, byte var2, int var3, Http2Flags var4, ByteBuf var5) throws Http2Exception {
         this.this$0.onUnknownFrame0(var1, var2, var3, var4, var5);
      }

      public void onWindowUpdateRead(ChannelHandlerContext var1, int var2, int var3) throws Http2Exception {
         Http2Stream var4 = this.this$0.connection.stream(var2);
         if (var4 != null && var4.state() != Http2Stream.State.CLOSED && !this.streamCreatedAfterGoAwaySent(var2)) {
            this.this$0.encoder.flowController().incrementWindowSize(var4, var3);
            this.this$0.listener.onWindowUpdateRead(var1, var2, var3);
         } else {
            this.verifyStreamMayHaveExisted(var2);
         }
      }
   }

   private final class PrefaceFrameListener implements Http2FrameListener {
      final DefaultHttp2ConnectionDecoder this$0;

      private PrefaceFrameListener(DefaultHttp2ConnectionDecoder var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      PrefaceFrameListener(DefaultHttp2ConnectionDecoder var1, Object var2) {
         this(var1);
      }

      private void verifyPrefaceReceived() throws Http2Exception {
         if (!this.this$0.prefaceReceived()) {
            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Received non-SETTINGS as first frame.");
         }
      }

      public int onDataRead(ChannelHandlerContext var1, int var2, ByteBuf var3, int var4, boolean var5) throws Http2Exception {
         this.verifyPrefaceReceived();
         return this.this$0.internalFrameListener.onDataRead(var1, var2, var3, var4, var5);
      }

      public void onGoAwayRead(ChannelHandlerContext var1, int var2, long var3, ByteBuf var5) throws Http2Exception {
         this.this$0.onGoAwayRead0(var1, var2, var3, var5);
      }

      public void onHeadersRead(ChannelHandlerContext var1, int var2, Http2Headers var3, int var4, short var5, boolean var6, int var7, boolean var8) throws Http2Exception {
         this.verifyPrefaceReceived();
         this.this$0.internalFrameListener.onHeadersRead(var1, var2, var3, var4, var5, var6, var7, var8);
      }

      public void onHeadersRead(ChannelHandlerContext var1, int var2, Http2Headers var3, int var4, boolean var5) throws Http2Exception {
         this.verifyPrefaceReceived();
         this.this$0.internalFrameListener.onHeadersRead(var1, var2, var3, var4, var5);
      }

      public void onPingAckRead(ChannelHandlerContext var1, long var2) throws Http2Exception {
         this.verifyPrefaceReceived();
         this.this$0.internalFrameListener.onPingAckRead(var1, var2);
      }

      public void onPingRead(ChannelHandlerContext var1, long var2) throws Http2Exception {
         this.verifyPrefaceReceived();
         this.this$0.internalFrameListener.onPingRead(var1, var2);
      }

      public void onPriorityRead(ChannelHandlerContext var1, int var2, int var3, short var4, boolean var5) throws Http2Exception {
         this.verifyPrefaceReceived();
         this.this$0.internalFrameListener.onPriorityRead(var1, var2, var3, var4, var5);
      }

      public void onPushPromiseRead(ChannelHandlerContext var1, int var2, int var3, Http2Headers var4, int var5) throws Http2Exception {
         this.verifyPrefaceReceived();
         this.this$0.internalFrameListener.onPushPromiseRead(var1, var2, var3, var4, var5);
      }

      public void onRstStreamRead(ChannelHandlerContext var1, int var2, long var3) throws Http2Exception {
         this.verifyPrefaceReceived();
         this.this$0.internalFrameListener.onRstStreamRead(var1, var2, var3);
      }

      public void onSettingsAckRead(ChannelHandlerContext var1) throws Http2Exception {
         this.verifyPrefaceReceived();
         this.this$0.internalFrameListener.onSettingsAckRead(var1);
      }

      public void onSettingsRead(ChannelHandlerContext var1, Http2Settings var2) throws Http2Exception {
         if (!this.this$0.prefaceReceived()) {
            DefaultHttp2ConnectionDecoder var3 = this.this$0;
            var3.internalFrameListener = var3.new FrameReadListener(var3);
         }

         this.this$0.internalFrameListener.onSettingsRead(var1, var2);
      }

      public void onUnknownFrame(ChannelHandlerContext var1, byte var2, int var3, Http2Flags var4, ByteBuf var5) throws Http2Exception {
         this.this$0.onUnknownFrame0(var1, var2, var3, var4, var5);
      }

      public void onWindowUpdateRead(ChannelHandlerContext var1, int var2, int var3) throws Http2Exception {
         this.verifyPrefaceReceived();
         this.this$0.internalFrameListener.onWindowUpdateRead(var1, var2, var3);
      }
   }
}
