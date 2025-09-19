package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.channel.CoalescingBufferQueue;
import io.netty.handler.codec.http.HttpStatusClass;
import io.netty.util.internal.ObjectUtil;
import java.util.ArrayDeque;

public class DefaultHttp2ConnectionEncoder implements Http2ConnectionEncoder {
   private final Http2Connection connection;
   private final Http2FrameWriter frameWriter;
   private Http2LifecycleManager lifecycleManager;
   private final ArrayDeque<Http2Settings> outstandingLocalSettingsQueue = new ArrayDeque(4);

   public DefaultHttp2ConnectionEncoder(Http2Connection var1, Http2FrameWriter var2) {
      this.connection = (Http2Connection)ObjectUtil.checkNotNull(var1, "connection");
      this.frameWriter = (Http2FrameWriter)ObjectUtil.checkNotNull(var2, "frameWriter");
      if (var1.remote().flowController() == null) {
         var1.remote().flowController(new DefaultHttp2RemoteFlowController(var1));
      }

   }

   private void notifyLifecycleManagerOnError(ChannelFuture var1, ChannelHandlerContext var2) {
      var1.addListener(new ChannelFutureListener(this, var2) {
         final DefaultHttp2ConnectionEncoder this$0;
         final ChannelHandlerContext val$ctx;

         {
            this.this$0 = var1;
            this.val$ctx = var2;
         }

         public void operationComplete(ChannelFuture var1) throws Exception {
            Throwable var2 = var1.cause();
            if (var2 != null) {
               this.this$0.lifecycleManager.onError(this.val$ctx, true, var2);
            }

         }
      });
   }

   private Http2Stream requireStream(int var1) {
      Http2Stream var2 = this.connection.stream(var1);
      if (var2 == null) {
         StringBuilder var3;
         String var4;
         if (this.connection.streamMayHaveExisted(var1)) {
            var3 = new StringBuilder();
            var3.append("Stream no longer exists: ");
            var3.append(var1);
            var4 = var3.toString();
         } else {
            var3 = new StringBuilder();
            var3.append("Stream does not exist: ");
            var3.append(var1);
            var4 = var3.toString();
         }

         throw new IllegalArgumentException(var4);
      } else {
         return var2;
      }
   }

   private static boolean validateHeadersSentState(Http2Stream var0, Http2Headers var1, boolean var2, boolean var3) {
      if (var2 && HttpStatusClass.valueOf(var1.status()) == HttpStatusClass.INFORMATIONAL) {
         var2 = true;
      } else {
         var2 = false;
      }

      if ((!var2 && var3 || !var0.isHeadersSent()) && !var0.isTrailersSent()) {
         return var2;
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("Stream ");
         var4.append(var0.id());
         var4.append(" sent too many headers EOS: ");
         var4.append(var3);
         throw new IllegalStateException(var4.toString());
      }
   }

   public void close() {
      this.frameWriter.close();
   }

   public Http2FrameWriter.Configuration configuration() {
      return this.frameWriter.configuration();
   }

   public Http2Connection connection() {
      return this.connection;
   }

   public final Http2RemoteFlowController flowController() {
      return (Http2RemoteFlowController)this.connection().remote().flowController();
   }

   public Http2FrameWriter frameWriter() {
      return this.frameWriter;
   }

   public void lifecycleManager(Http2LifecycleManager var1) {
      this.lifecycleManager = (Http2LifecycleManager)ObjectUtil.checkNotNull(var1, "lifecycleManager");
   }

   public Http2Settings pollSentSettings() {
      return (Http2Settings)this.outstandingLocalSettingsQueue.poll();
   }

   public void remoteSettings(Http2Settings var1) throws Http2Exception {
      Boolean var4 = var1.pushEnabled();
      Http2FrameWriter.Configuration var3 = this.configuration();
      Http2HeadersEncoder.Configuration var2 = var3.headersConfiguration();
      Http2FrameSizePolicy var7 = var3.frameSizePolicy();
      if (var4 != null) {
         if (!this.connection.isServer() && var4) {
            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Client received a value of ENABLE_PUSH specified to other than 0");
         }

         this.connection.remote().allowPushTo(var4);
      }

      Long var8 = var1.maxConcurrentStreams();
      if (var8 != null) {
         this.connection.local().maxActiveStreams((int)Math.min(var8, 2147483647L));
      }

      var8 = var1.headerTableSize();
      if (var8 != null) {
         var2.maxHeaderTableSize((long)((int)Math.min(var8, 2147483647L)));
      }

      var8 = var1.maxHeaderListSize();
      if (var8 != null) {
         var2.maxHeaderListSize(var8);
      }

      Integer var6 = var1.maxFrameSize();
      if (var6 != null) {
         var7.maxFrameSize(var6);
      }

      Integer var5 = var1.initialWindowSize();
      if (var5 != null) {
         this.flowController().initialWindowSize(var5);
      }

   }

   public ChannelFuture writeData(ChannelHandlerContext param1, int param2, ByteBuf param3, int param4, boolean param5, ChannelPromise param6) {
      // $FF: Couldn't be decompiled
   }

   public ChannelFuture writeFrame(ChannelHandlerContext var1, byte var2, int var3, Http2Flags var4, ByteBuf var5, ChannelPromise var6) {
      return this.frameWriter.writeFrame(var1, var2, var3, var4, var5, var6);
   }

   public ChannelFuture writeGoAway(ChannelHandlerContext var1, int var2, long var3, ByteBuf var5, ChannelPromise var6) {
      return this.lifecycleManager.goAway(var1, var2, var3, var5, var6);
   }

   public ChannelFuture writeHeaders(ChannelHandlerContext param1, int param2, Http2Headers param3, int param4, short param5, boolean param6, int param7, boolean param8, ChannelPromise param9) {
      // $FF: Couldn't be decompiled
   }

   public ChannelFuture writeHeaders(ChannelHandlerContext var1, int var2, Http2Headers var3, int var4, boolean var5, ChannelPromise var6) {
      return this.writeHeaders(var1, var2, var3, 0, (short)16, false, var4, var5, var6);
   }

   public ChannelFuture writePing(ChannelHandlerContext var1, boolean var2, long var3, ChannelPromise var5) {
      return this.frameWriter.writePing(var1, var2, var3, var5);
   }

   public ChannelFuture writePriority(ChannelHandlerContext var1, int var2, int var3, short var4, boolean var5, ChannelPromise var6) {
      return this.frameWriter.writePriority(var1, var2, var3, var4, var5, var6);
   }

   public ChannelFuture writePushPromise(ChannelHandlerContext var1, int var2, int var3, Http2Headers var4, int var5, ChannelPromise var6) {
      Throwable var10000;
      label227: {
         Http2Stream var7;
         ChannelFuture var39;
         Throwable var8;
         boolean var10001;
         label224: {
            try {
               if (!this.connection.goAwayReceived()) {
                  var7 = this.requireStream(var2);
                  this.connection.local().reservePushStream(var3, var7);
                  var39 = this.frameWriter.writePushPromise(var1, var2, var3, var4, var5, var6);
                  var8 = var39.cause();
                  break label224;
               }
            } catch (Throwable var38) {
               var10000 = var38;
               var10001 = false;
               break label227;
            }

            try {
               throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Sending PUSH_PROMISE after GO_AWAY received.");
            } catch (Throwable var37) {
               var10000 = var37;
               var10001 = false;
               break label227;
            }
         }

         if (var8 == null) {
            try {
               var7.pushPromiseSent();
               if (!var39.isSuccess()) {
                  this.notifyLifecycleManagerOnError(var39, var1);
               }
            } catch (Throwable var35) {
               var10000 = var35;
               var10001 = false;
               break label227;
            }
         } else {
            try {
               this.lifecycleManager.onError(var1, true, var8);
            } catch (Throwable var36) {
               var10000 = var36;
               var10001 = false;
               break label227;
            }
         }

         label210:
         try {
            return var39;
         } catch (Throwable var34) {
            var10000 = var34;
            var10001 = false;
            break label210;
         }
      }

      Throwable var40 = var10000;
      this.lifecycleManager.onError(var1, true, var40);
      var6.tryFailure(var40);
      return var6;
   }

   public ChannelFuture writeRstStream(ChannelHandlerContext var1, int var2, long var3, ChannelPromise var5) {
      return this.lifecycleManager.resetStream(var1, var2, var3, var5);
   }

   public ChannelFuture writeSettings(ChannelHandlerContext var1, Http2Settings var2, ChannelPromise var3) {
      this.outstandingLocalSettingsQueue.add(var2);

      try {
         if (var2.pushEnabled() != null && this.connection.isServer()) {
            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Server sending SETTINGS frame with ENABLE_PUSH specified");
         }
      } catch (Throwable var5) {
         return var3.setFailure(var5);
      }

      return this.frameWriter.writeSettings(var1, var2, var3);
   }

   public ChannelFuture writeSettingsAck(ChannelHandlerContext var1, ChannelPromise var2) {
      return this.frameWriter.writeSettingsAck(var1, var2);
   }

   public ChannelFuture writeWindowUpdate(ChannelHandlerContext var1, int var2, int var3, ChannelPromise var4) {
      return var4.setFailure(new UnsupportedOperationException("Use the Http2[Inbound|Outbound]FlowController objects to control window sizes"));
   }

   public abstract class FlowControlledBase implements Http2RemoteFlowController.FlowControlled, ChannelFutureListener {
      protected boolean endOfStream;
      protected int padding;
      protected ChannelPromise promise;
      protected final Http2Stream stream;
      final DefaultHttp2ConnectionEncoder this$0;

      FlowControlledBase(DefaultHttp2ConnectionEncoder var1, Http2Stream var2, int var3, boolean var4, ChannelPromise var5) {
         this.this$0 = var1;
         if (var3 >= 0) {
            this.padding = var3;
            this.endOfStream = var4;
            this.stream = var2;
            this.promise = var5;
         } else {
            throw new IllegalArgumentException("padding must be >= 0");
         }
      }

      public void operationComplete(ChannelFuture var1) throws Exception {
         if (!var1.isSuccess()) {
            this.error(this.this$0.flowController().channelHandlerContext(), var1.cause());
         }

      }

      public void writeComplete() {
         if (this.endOfStream) {
            this.this$0.lifecycleManager.closeStreamLocal(this.stream, this.promise);
         }

      }
   }

   private final class FlowControlledData extends FlowControlledBase {
      private int dataSize;
      private final CoalescingBufferQueue queue;
      final DefaultHttp2ConnectionEncoder this$0;

      FlowControlledData(DefaultHttp2ConnectionEncoder var1, Http2Stream var2, ByteBuf var3, int var4, boolean var5, ChannelPromise var6) {
         super(var1, var2, var4, var5, var6);
         this.this$0 = var1;
         CoalescingBufferQueue var7 = new CoalescingBufferQueue(var6.channel());
         this.queue = var7;
         var7.add(var3, var6);
         this.dataSize = var7.readableBytes();
      }

      public void error(ChannelHandlerContext var1, Throwable var2) {
         this.queue.releaseAndFailAll(var2);
         this.this$0.lifecycleManager.onError(var1, true, var2);
      }

      public boolean merge(ChannelHandlerContext var1, Http2RemoteFlowController.FlowControlled var2) {
         if (FlowControlledData.class == var2.getClass()) {
            FlowControlledData var3 = (FlowControlledData)var2;
            if (Integer.MAX_VALUE - var3.size() >= this.size()) {
               var3.queue.copyTo(this.queue);
               this.dataSize = this.queue.readableBytes();
               this.padding = Math.max(this.padding, var3.padding);
               this.endOfStream = var3.endOfStream;
               return true;
            }
         }

         return false;
      }

      public int size() {
         return this.dataSize + this.padding;
      }

      public void write(ChannelHandlerContext var1, int var2) {
         int var3 = this.queue.readableBytes();
         if (!this.endOfStream) {
            if (var3 == 0) {
               ChannelPromise var8 = var1.newPromise().addListener(this);
               var1.write(this.queue.remove(0, var8), var8);
               return;
            }

            if (var2 == 0) {
               return;
            }
         }

         var3 = Math.min(var3, var2);
         ChannelPromise var7 = var1.newPromise().addListener(this);
         ByteBuf var6 = this.queue.remove(var3, var7);
         this.dataSize = this.queue.readableBytes();
         var3 = Math.min(var2 - var3, this.padding);
         this.padding -= var3;
         Http2FrameWriter var5 = this.this$0.frameWriter();
         var2 = this.stream.id();
         boolean var4;
         if (this.endOfStream && this.size() == 0) {
            var4 = true;
         } else {
            var4 = false;
         }

         var5.writeData(var1, var2, var6, var3, var4, var7);
      }
   }

   private final class FlowControlledHeaders extends FlowControlledBase {
      private final boolean exclusive;
      private final Http2Headers headers;
      private final int streamDependency;
      final DefaultHttp2ConnectionEncoder this$0;
      private final short weight;

      FlowControlledHeaders(DefaultHttp2ConnectionEncoder var1, Http2Stream var2, Http2Headers var3, int var4, short var5, boolean var6, int var7, boolean var8, ChannelPromise var9) {
         super(var1, var2, var7, var8, var9);
         this.this$0 = var1;
         this.headers = var3;
         this.streamDependency = var4;
         this.weight = var5;
         this.exclusive = var6;
      }

      public void error(ChannelHandlerContext var1, Throwable var2) {
         if (var1 != null) {
            this.this$0.lifecycleManager.onError(var1, true, var2);
         }

         this.promise.tryFailure(var2);
      }

      public boolean merge(ChannelHandlerContext var1, Http2RemoteFlowController.FlowControlled var2) {
         return false;
      }

      public int size() {
         return 0;
      }

      public void write(ChannelHandlerContext var1, int var2) {
         boolean var3 = DefaultHttp2ConnectionEncoder.validateHeadersSentState(this.stream, this.headers, this.this$0.connection.isServer(), this.endOfStream);
         if (this.promise.isVoid()) {
            this.promise = var1.newPromise();
         }

         this.promise.addListener(this);
         if (this.this$0.frameWriter.writeHeaders(var1, this.stream.id(), this.headers, this.streamDependency, this.weight, this.exclusive, this.padding, this.endOfStream, this.promise).cause() == null) {
            this.stream.headersSent(var3);
         }

      }
   }
}
