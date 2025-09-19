package io.netty.handler.codec.http2;

import io.netty.channel.ChannelHandlerContext;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.util.ArrayDeque;
import java.util.Deque;

public class DefaultHttp2RemoteFlowController implements Http2RemoteFlowController {
   static final boolean $assertionsDisabled = false;
   private static final int MIN_WRITABLE_CHUNK = 32768;
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(DefaultHttp2RemoteFlowController.class);
   private final Http2Connection connection;
   private final FlowState connectionState;
   private ChannelHandlerContext ctx;
   private int initialWindowSize;
   private WritabilityMonitor monitor;
   private final Http2Connection.PropertyKey stateKey;
   private final StreamByteDistributor streamByteDistributor;

   public DefaultHttp2RemoteFlowController(Http2Connection var1) {
      Http2RemoteFlowController.Listener var2 = (Http2RemoteFlowController.Listener)null;
      this(var1, (Http2RemoteFlowController.Listener)null);
   }

   public DefaultHttp2RemoteFlowController(Http2Connection var1, Http2RemoteFlowController.Listener var2) {
      this(var1, new WeightedFairQueueByteDistributor(var1), var2);
   }

   public DefaultHttp2RemoteFlowController(Http2Connection var1, StreamByteDistributor var2) {
      this(var1, var2, (Http2RemoteFlowController.Listener)null);
   }

   public DefaultHttp2RemoteFlowController(Http2Connection var1, StreamByteDistributor var2, Http2RemoteFlowController.Listener var3) {
      this.initialWindowSize = 65535;
      this.connection = (Http2Connection)ObjectUtil.checkNotNull(var1, "connection");
      this.streamByteDistributor = (StreamByteDistributor)ObjectUtil.checkNotNull(var2, "streamWriteDistributor");
      Http2Connection.PropertyKey var5 = var1.newKey();
      this.stateKey = var5;
      FlowState var4 = new FlowState(this, var1.connectionStream());
      this.connectionState = var4;
      var1.connectionStream().setProperty(var5, var4);
      this.listener(var3);
      this.monitor.windowSize(var4, this.initialWindowSize);
      var1.addListener(new Http2ConnectionAdapter(this) {
         final DefaultHttp2RemoteFlowController this$0;

         {
            this.this$0 = var1;
         }

         public void onStreamActive(Http2Stream var1) {
            this.this$0.monitor.windowSize(this.this$0.state(var1), this.this$0.initialWindowSize);
         }

         public void onStreamAdded(Http2Stream var1) {
            var1.setProperty(this.this$0.stateKey, this.this$0.new FlowState(this.this$0, var1));
         }

         public void onStreamClosed(Http2Stream var1) {
            this.this$0.state(var1).cancel(Http2Error.STREAM_CLOSED, (Throwable)null);
         }

         public void onStreamHalfClosed(Http2Stream var1) {
            if (Http2Stream.State.HALF_CLOSED_LOCAL == var1.state()) {
               this.this$0.state(var1).cancel(Http2Error.STREAM_CLOSED, (Throwable)null);
            }

         }
      });
   }

   private int connectionWindowSize() {
      return this.connectionState.windowSize();
   }

   private boolean isChannelWritable() {
      boolean var1;
      if (this.ctx != null && this.isChannelWritable0()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private boolean isChannelWritable0() {
      return this.ctx.channel().isWritable();
   }

   private int maxUsableChannelBytes() {
      int var1 = (int)Math.min(2147483647L, this.ctx.channel().bytesBeforeUnwritable());
      if (var1 > 0) {
         var1 = Math.max(var1, this.minUsableChannelBytes());
      } else {
         var1 = 0;
      }

      return Math.min(this.connectionState.windowSize(), var1);
   }

   private int minUsableChannelBytes() {
      return Math.max(this.ctx.channel().config().getWriteBufferLowWaterMark(), 32768);
   }

   private FlowState state(Http2Stream var1) {
      return (FlowState)var1.getProperty(this.stateKey);
   }

   private int writableBytes() {
      return Math.min(this.connectionWindowSize(), this.maxUsableChannelBytes());
   }

   public void addFlowControlled(Http2Stream var1, Http2RemoteFlowController.FlowControlled var2) {
      ObjectUtil.checkNotNull(var2, "frame");

      try {
         this.monitor.enqueueFrame(this.state(var1), var2);
      } catch (Throwable var4) {
         var2.error(this.ctx, var4);
         return;
      }

   }

   public ChannelHandlerContext channelHandlerContext() {
      return this.ctx;
   }

   public void channelHandlerContext(ChannelHandlerContext var1) throws Http2Exception {
      this.ctx = (ChannelHandlerContext)ObjectUtil.checkNotNull(var1, "ctx");
      this.channelWritabilityChanged();
      if (this.isChannelWritable()) {
         this.writePendingBytes();
      }

   }

   public void channelWritabilityChanged() throws Http2Exception {
      this.monitor.channelWritabilityChange();
   }

   public boolean hasFlowControlled(Http2Stream var1) {
      return this.state(var1).hasFrame();
   }

   public void incrementWindowSize(Http2Stream var1, int var2) throws Http2Exception {
      this.monitor.incrementWindowSize(this.state(var1), var2);
   }

   public int initialWindowSize() {
      return this.initialWindowSize;
   }

   public void initialWindowSize(int var1) throws Http2Exception {
      this.monitor.initialWindowSize(var1);
   }

   public boolean isWritable(Http2Stream var1) {
      return this.monitor.isWritable(this.state(var1));
   }

   public void listener(Http2RemoteFlowController.Listener var1) {
      Object var2;
      if (var1 == null) {
         var2 = new WritabilityMonitor(this);
      } else {
         var2 = new ListenerWritabilityMonitor(this, var1);
      }

      this.monitor = (WritabilityMonitor)var2;
   }

   public void updateDependencyTree(int var1, int var2, short var3, boolean var4) {
      this.streamByteDistributor.updateDependencyTree(var1, var2, var3, var4);
   }

   public int windowSize(Http2Stream var1) {
      return this.state(var1).windowSize();
   }

   public void writePendingBytes() throws Http2Exception {
      this.monitor.writePendingBytes();
   }

   private final class FlowState implements StreamByteDistributor.StreamState {
      static final boolean $assertionsDisabled = false;
      private boolean cancelled;
      private boolean markedWritable;
      private long pendingBytes;
      private final Deque<Http2RemoteFlowController.FlowControlled> pendingWriteQueue;
      private final Http2Stream stream;
      final DefaultHttp2RemoteFlowController this$0;
      private int window;
      private boolean writing;

      FlowState(DefaultHttp2RemoteFlowController var1, Http2Stream var2) {
         this.this$0 = var1;
         this.stream = var2;
         this.pendingWriteQueue = new ArrayDeque(2);
      }

      private void decrementFlowControlWindow(int var1) {
         var1 = -var1;

         try {
            this.this$0.connectionState.incrementStreamWindow(var1);
            this.incrementStreamWindow(var1);
         } catch (Http2Exception var4) {
            StringBuilder var3 = new StringBuilder();
            var3.append("Invalid window state when writing frame: ");
            var3.append(var4.getMessage());
            throw new IllegalStateException(var3.toString(), var4);
         }
      }

      private void decrementPendingBytes(int var1, boolean var2) {
         this.incrementPendingBytes(-var1, var2);
      }

      private void enqueueFrameWithoutMerge(Http2RemoteFlowController.FlowControlled var1) {
         this.pendingWriteQueue.offer(var1);
         this.incrementPendingBytes(var1.size(), true);
      }

      private void incrementPendingBytes(int var1, boolean var2) {
         this.pendingBytes += (long)var1;
         this.this$0.monitor.incrementPendingBytes(var1);
         if (var2) {
            this.this$0.streamByteDistributor.updateStreamableBytes(this);
         }

      }

      private Http2RemoteFlowController.FlowControlled peek() {
         return (Http2RemoteFlowController.FlowControlled)this.pendingWriteQueue.peek();
      }

      private int writableWindow() {
         return Math.min(this.window, this.this$0.connectionWindowSize());
      }

      private void writeError(Http2RemoteFlowController.FlowControlled var1, Http2Exception var2) {
         this.decrementPendingBytes(var1.size(), true);
         var1.error(this.this$0.ctx, var2);
      }

      void cancel(Http2Error var1, Throwable var2) {
         this.cancelled = true;
         if (!this.writing) {
            Http2RemoteFlowController.FlowControlled var3 = (Http2RemoteFlowController.FlowControlled)this.pendingWriteQueue.poll();
            if (var3 != null) {
               Http2Exception var4 = Http2Exception.streamError(this.stream.id(), var1, var2, "Stream closed before write could take place");
               Http2RemoteFlowController.FlowControlled var5 = var3;

               Http2RemoteFlowController.FlowControlled var6;
               do {
                  this.writeError(var5, var4);
                  var6 = (Http2RemoteFlowController.FlowControlled)this.pendingWriteQueue.poll();
                  var5 = var6;
               } while(var6 != null);
            }

            this.this$0.streamByteDistributor.updateStreamableBytes(this);
            this.this$0.monitor.stateCancelled(this);
         }
      }

      void enqueueFrame(Http2RemoteFlowController.FlowControlled var1) {
         Http2RemoteFlowController.FlowControlled var3 = (Http2RemoteFlowController.FlowControlled)this.pendingWriteQueue.peekLast();
         if (var3 == null) {
            this.enqueueFrameWithoutMerge(var1);
         } else {
            int var2 = var3.size();
            if (var3.merge(this.this$0.ctx, var1)) {
               this.incrementPendingBytes(var3.size() - var2, true);
            } else {
               this.enqueueFrameWithoutMerge(var1);
            }
         }
      }

      public boolean hasFrame() {
         return this.pendingWriteQueue.isEmpty() ^ true;
      }

      int incrementStreamWindow(int var1) throws Http2Exception {
         if (var1 > 0 && Integer.MAX_VALUE - var1 < this.window) {
            throw Http2Exception.streamError(this.stream.id(), Http2Error.FLOW_CONTROL_ERROR, "Window size overflow for stream: %d", this.stream.id());
         } else {
            this.window += var1;
            this.this$0.streamByteDistributor.updateStreamableBytes(this);
            return this.window;
         }
      }

      boolean isWritable() {
         boolean var1;
         if ((long)this.windowSize() > this.pendingBytes() && !this.cancelled) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      void markedWritability(boolean var1) {
         this.markedWritable = var1;
      }

      boolean markedWritability() {
         return this.markedWritable;
      }

      public long pendingBytes() {
         return this.pendingBytes;
      }

      public Http2Stream stream() {
         return this.stream;
      }

      public int windowSize() {
         return this.window;
      }

      void windowSize(int var1) {
         this.window = var1;
      }

      int writeAllocatedBytes(int var1) {
         try {
            this.writing = true;
         } finally {
            ;
         }

         int var3 = var1;
         boolean var4 = false;

         while(true) {
            int var2 = var3;

            label1437: {
               Throwable var10000;
               label1438: {
                  boolean var10001;
                  try {
                     if (this.cancelled) {
                        break label1437;
                     }
                  } catch (Throwable var134) {
                     var10000 = var134;
                     var10001 = false;
                     break label1438;
                  }

                  var2 = var3;

                  Http2RemoteFlowController.FlowControlled var6;
                  try {
                     var6 = this.peek();
                  } catch (Throwable var133) {
                     var10000 = var133;
                     var10001 = false;
                     break label1438;
                  }

                  if (var6 == null) {
                     break label1437;
                  }

                  var2 = var3;

                  int var5;
                  try {
                     var5 = Math.min(var3, this.writableWindow());
                  } catch (Throwable var132) {
                     var10000 = var132;
                     var10001 = false;
                     break label1438;
                  }

                  if (var5 <= 0) {
                     var2 = var3;

                     try {
                        if (var6.size() > 0) {
                           break label1437;
                        }
                     } catch (Throwable var131) {
                        var10000 = var131;
                        var10001 = false;
                        break label1438;
                     }
                  }

                  var2 = var3;

                  int var135;
                  try {
                     var135 = var6.size();
                  } catch (Throwable var130) {
                     var10000 = var130;
                     var10001 = false;
                     break label1438;
                  }

                  boolean var64 = false;

                  try {
                     var64 = true;
                     var6.write(this.this$0.ctx, Math.max(0, var5));
                     if (var6.size() == 0) {
                        this.pendingWriteQueue.remove();
                        var6.writeComplete();
                        var64 = false;
                     } else {
                        var64 = false;
                     }
                  } finally {
                     if (var64) {
                        var2 = var3;

                        try {
                           var3 -= var135 - var6.size();
                        } catch (Throwable var127) {
                           var10000 = var127;
                           var10001 = false;
                           break label1438;
                        }

                     }
                  }

                  var2 = var3;

                  try {
                     var3 -= var135 - var6.size();
                  } catch (Throwable var128) {
                     var10000 = var128;
                     var10001 = false;
                     break label1438;
                  }

                  var4 = true;
                  continue;
               }

               Throwable var136 = var10000;
               boolean var19 = false;

               try {
                  var19 = true;
                  this.cancelled = true;
                  var19 = false;
               } finally {
                  if (var19) {
                     this.writing = false;
                     var1 -= var2;
                     this.decrementPendingBytes(var1, false);
                     this.decrementFlowControlWindow(var1);
                     if (this.cancelled) {
                        this.cancel(Http2Error.INTERNAL_ERROR, (Throwable)null);
                     }

                  }
               }

               this.writing = false;
               var2 = var1 - var2;
               this.decrementPendingBytes(var2, false);
               this.decrementFlowControlWindow(var2);
               var1 = var2;
               if (this.cancelled) {
                  this.cancel(Http2Error.INTERNAL_ERROR, var136);
                  var1 = var2;
               }
               break;
            }

            if (!var4) {
               this.writing = false;
               var1 -= var3;
               this.decrementPendingBytes(var1, false);
               this.decrementFlowControlWindow(var1);
               if (this.cancelled) {
                  this.cancel(Http2Error.INTERNAL_ERROR, (Throwable)null);
               }

               return -1;
            }

            this.writing = false;
            var2 = var1 - var3;
            this.decrementPendingBytes(var2, false);
            this.decrementFlowControlWindow(var2);
            var1 = var2;
            if (this.cancelled) {
               this.cancel(Http2Error.INTERNAL_ERROR, (Throwable)null);
               var1 = var2;
            }
            break;
         }

         return var1;
      }
   }

   private final class ListenerWritabilityMonitor extends WritabilityMonitor implements Http2StreamVisitor {
      private final Http2RemoteFlowController.Listener listener;
      final DefaultHttp2RemoteFlowController this$0;

      ListenerWritabilityMonitor(DefaultHttp2RemoteFlowController var1, Http2RemoteFlowController.Listener var2) {
         super(var1, null);
         this.this$0 = var1;
         this.listener = var2;
      }

      private void checkAllWritabilityChanged() throws Http2Exception {
         this.this$0.connectionState.markedWritability(this.isWritableConnection());
         this.this$0.connection.forEachActiveStream(this);
      }

      private void checkConnectionThenStreamWritabilityChanged(FlowState var1) throws Http2Exception {
         if (this.isWritableConnection() != this.this$0.connectionState.markedWritability()) {
            this.checkAllWritabilityChanged();
         } else if (this.isWritable(var1) != var1.markedWritability()) {
            this.notifyWritabilityChanged(var1);
         }

      }

      private void checkStateWritability(FlowState var1) throws Http2Exception {
         if (this.isWritable(var1) != var1.markedWritability()) {
            if (var1 == this.this$0.connectionState) {
               this.checkAllWritabilityChanged();
            } else {
               this.notifyWritabilityChanged(var1);
            }
         }

      }

      private void notifyWritabilityChanged(FlowState var1) {
         var1.markedWritability(var1.markedWritability() ^ true);

         try {
            this.listener.writabilityChanged(var1.stream);
         } catch (Throwable var3) {
            DefaultHttp2RemoteFlowController.logger.error("Caught Throwable from listener.writabilityChanged", var3);
            return;
         }

      }

      void channelWritabilityChange() throws Http2Exception {
         if (this.this$0.connectionState.markedWritability() != this.this$0.isChannelWritable()) {
            this.checkAllWritabilityChanged();
         }

      }

      void enqueueFrame(FlowState var1, Http2RemoteFlowController.FlowControlled var2) throws Http2Exception {
         super.enqueueFrame(var1, var2);
         this.checkConnectionThenStreamWritabilityChanged(var1);
      }

      void incrementWindowSize(FlowState var1, int var2) throws Http2Exception {
         super.incrementWindowSize(var1, var2);
         this.checkStateWritability(var1);
      }

      void initialWindowSize(int var1) throws Http2Exception {
         super.initialWindowSize(var1);
         if (this.isWritableConnection()) {
            this.checkAllWritabilityChanged();
         }

      }

      void stateCancelled(FlowState var1) {
         try {
            this.checkConnectionThenStreamWritabilityChanged(var1);
         } catch (Http2Exception var2) {
            throw new RuntimeException("Caught unexpected exception from checkAllWritabilityChanged", var2);
         }
      }

      public boolean visit(Http2Stream var1) throws Http2Exception {
         FlowState var2 = this.this$0.state(var1);
         if (this.isWritable(var2) != var2.markedWritability()) {
            this.notifyWritabilityChanged(var2);
         }

         return true;
      }

      void windowSize(FlowState var1, int var2) {
         super.windowSize(var1, var2);

         try {
            this.checkStateWritability(var1);
         } catch (Http2Exception var3) {
            throw new RuntimeException("Caught unexpected exception from window", var3);
         }
      }
   }

   private class WritabilityMonitor implements StreamByteDistributor.Writer {
      private boolean inWritePendingBytes;
      final DefaultHttp2RemoteFlowController this$0;
      private long totalPendingBytes;

      private WritabilityMonitor(DefaultHttp2RemoteFlowController var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      WritabilityMonitor(DefaultHttp2RemoteFlowController var1, Object var2) {
         this(var1);
      }

      void channelWritabilityChange() throws Http2Exception {
      }

      void enqueueFrame(FlowState var1, Http2RemoteFlowController.FlowControlled var2) throws Http2Exception {
         var1.enqueueFrame(var2);
      }

      final void incrementPendingBytes(int var1) {
         this.totalPendingBytes += (long)var1;
      }

      void incrementWindowSize(FlowState var1, int var2) throws Http2Exception {
         var1.incrementStreamWindow(var2);
      }

      void initialWindowSize(int var1) throws Http2Exception {
         if (var1 >= 0) {
            int var2 = var1 - this.this$0.initialWindowSize;
            this.this$0.initialWindowSize = var1;
            this.this$0.connection.forEachActiveStream(new Http2StreamVisitor(this, var2) {
               final WritabilityMonitor this$1;
               final int val$delta;

               {
                  this.this$1 = var1;
                  this.val$delta = var2;
               }

               public boolean visit(Http2Stream var1) throws Http2Exception {
                  this.this$1.this$0.state(var1).incrementStreamWindow(this.val$delta);
                  return true;
               }
            });
            if (var2 > 0 && this.this$0.isChannelWritable()) {
               this.writePendingBytes();
            }

         } else {
            StringBuilder var3 = new StringBuilder();
            var3.append("Invalid initial window size: ");
            var3.append(var1);
            throw new IllegalArgumentException(var3.toString());
         }
      }

      final boolean isWritable(FlowState var1) {
         boolean var2;
         if (this.isWritableConnection() && var1.isWritable()) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      final boolean isWritableConnection() {
         boolean var1;
         if ((long)this.this$0.connectionState.windowSize() - this.totalPendingBytes > 0L && this.this$0.isChannelWritable()) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      void stateCancelled(FlowState var1) {
      }

      void windowSize(FlowState var1, int var2) {
         var1.windowSize(var2);
      }

      public final void write(Http2Stream var1, int var2) {
         this.this$0.state(var1).writeAllocatedBytes(var2);
      }

      final void writePendingBytes() throws Http2Exception {
         if (!this.inWritePendingBytes) {
            this.inWritePendingBytes = true;

            label154: {
               Throwable var10000;
               label153: {
                  int var1;
                  boolean var10001;
                  try {
                     var1 = this.this$0.writableBytes();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label153;
                  }

                  while(true) {
                     try {
                        if (!this.this$0.streamByteDistributor.distribute(var1, this)) {
                           break label154;
                        }

                        var1 = this.this$0.writableBytes();
                     } catch (Throwable var14) {
                        var10000 = var14;
                        var10001 = false;
                        break;
                     }

                     if (var1 <= 0) {
                        break label154;
                     }

                     boolean var2;
                     try {
                        var2 = this.this$0.isChannelWritable0();
                     } catch (Throwable var13) {
                        var10000 = var13;
                        var10001 = false;
                        break;
                     }

                     if (!var2) {
                        break label154;
                     }
                  }
               }

               Throwable var3 = var10000;
               this.inWritePendingBytes = false;
               throw var3;
            }

            this.inWritePendingBytes = false;
         }
      }
   }
}
