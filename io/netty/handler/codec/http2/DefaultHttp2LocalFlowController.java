package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.internal.ObjectUtil;

public class DefaultHttp2LocalFlowController implements Http2LocalFlowController {
   static final boolean $assertionsDisabled = false;
   public static final float DEFAULT_WINDOW_UPDATE_RATIO = 0.5F;
   private static final FlowState REDUCED_FLOW_STATE = new FlowState() {
      public boolean consumeBytes(int var1) throws Http2Exception {
         return false;
      }

      public void endOfStream(boolean var1) {
         throw new UnsupportedOperationException();
      }

      public void incrementFlowControlWindows(int var1) throws Http2Exception {
      }

      public void incrementInitialStreamWindow(int var1) {
      }

      public int initialWindowSize() {
         return 0;
      }

      public void receiveFlowControlledFrame(int var1) throws Http2Exception {
         throw new UnsupportedOperationException();
      }

      public int unconsumedBytes() {
         return 0;
      }

      public void window(int var1) {
         throw new UnsupportedOperationException();
      }

      public int windowSize() {
         return 0;
      }

      public float windowUpdateRatio() {
         throw new UnsupportedOperationException();
      }

      public void windowUpdateRatio(float var1) {
         throw new UnsupportedOperationException();
      }

      public boolean writeWindowUpdateIfNeeded() throws Http2Exception {
         throw new UnsupportedOperationException();
      }
   };
   private final Http2Connection connection;
   private ChannelHandlerContext ctx;
   private Http2FrameWriter frameWriter;
   private int initialWindowSize;
   private final Http2Connection.PropertyKey stateKey;
   private float windowUpdateRatio;

   public DefaultHttp2LocalFlowController(Http2Connection var1) {
      this(var1, 0.5F, false);
   }

   public DefaultHttp2LocalFlowController(Http2Connection var1, float var2, boolean var3) {
      this.initialWindowSize = 65535;
      this.connection = (Http2Connection)ObjectUtil.checkNotNull(var1, "connection");
      this.windowUpdateRatio(var2);
      Http2Connection.PropertyKey var5 = var1.newKey();
      this.stateKey = var5;
      Object var4;
      if (var3) {
         var4 = new AutoRefillState(this, var1.connectionStream(), this.initialWindowSize);
      } else {
         var4 = new DefaultState(this, var1.connectionStream(), this.initialWindowSize);
      }

      var1.connectionStream().setProperty(var5, var4);
      var1.addListener(new Http2ConnectionAdapter(this) {
         final DefaultHttp2LocalFlowController this$0;

         {
            this.this$0 = var1;
         }

         public void onStreamActive(Http2Stream var1) {
            Http2Connection.PropertyKey var2 = this.this$0.stateKey;
            DefaultHttp2LocalFlowController var3 = this.this$0;
            var1.setProperty(var2, var3.new DefaultState(var3, var1, var3.initialWindowSize));
         }

         public void onStreamAdded(Http2Stream var1) {
            var1.setProperty(this.this$0.stateKey, DefaultHttp2LocalFlowController.REDUCED_FLOW_STATE);
         }

         public void onStreamClosed(Http2Stream param1) {
            // $FF: Couldn't be decompiled
         }
      });
   }

   // $FF: synthetic method
   static FlowState access$500(DefaultHttp2LocalFlowController var0) {
      return var0.connectionState();
   }

   private static void checkValidRatio(float var0) {
      double var1 = (double)var0;
      if (Double.compare(var1, 0.0) <= 0 || Double.compare(var1, 1.0) >= 0) {
         StringBuilder var3 = new StringBuilder();
         var3.append("Invalid ratio: ");
         var3.append(var0);
         throw new IllegalArgumentException(var3.toString());
      }
   }

   private FlowState connectionState() {
      return (FlowState)this.connection.connectionStream().getProperty(this.stateKey);
   }

   private static boolean isClosed(Http2Stream var0) {
      boolean var1;
      if (var0.state() == Http2Stream.State.CLOSED) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private FlowState state(Http2Stream var1) {
      return (FlowState)var1.getProperty(this.stateKey);
   }

   public void channelHandlerContext(ChannelHandlerContext var1) {
      this.ctx = (ChannelHandlerContext)ObjectUtil.checkNotNull(var1, "ctx");
   }

   public boolean consumeBytes(Http2Stream var1, int var2) throws Http2Exception {
      if (var2 >= 0) {
         if (var2 == 0) {
            return false;
         } else if (var1 != null && !isClosed(var1)) {
            if (var1.id() != 0) {
               boolean var3 = this.connectionState().consumeBytes(var2);
               return this.state(var1).consumeBytes(var2) | var3;
            } else {
               throw new UnsupportedOperationException("Returning bytes for the connection window is not supported");
            }
         } else {
            return false;
         }
      } else {
         throw new IllegalArgumentException("numBytes must not be negative");
      }
   }

   public DefaultHttp2LocalFlowController frameWriter(Http2FrameWriter var1) {
      this.frameWriter = (Http2FrameWriter)ObjectUtil.checkNotNull(var1, "frameWriter");
      return this;
   }

   public void incrementWindowSize(Http2Stream var1, int var2) throws Http2Exception {
      FlowState var3 = this.state(var1);
      var3.incrementInitialStreamWindow(var2);
      var3.writeWindowUpdateIfNeeded();
   }

   public int initialWindowSize() {
      return this.initialWindowSize;
   }

   public int initialWindowSize(Http2Stream var1) {
      return this.state(var1).initialWindowSize();
   }

   public void initialWindowSize(int var1) throws Http2Exception {
      int var2 = this.initialWindowSize;
      this.initialWindowSize = var1;
      WindowUpdateVisitor var3 = new WindowUpdateVisitor(this, var1 - var2);
      this.connection.forEachActiveStream(var3);
      var3.throwIfError();
   }

   public void receiveFlowControlledFrame(Http2Stream var1, ByteBuf var2, int var3, boolean var4) throws Http2Exception {
      var3 += var2.readableBytes();
      FlowState var6 = this.connectionState();
      var6.receiveFlowControlledFrame(var3);
      if (var1 != null && !isClosed(var1)) {
         FlowState var5 = this.state(var1);
         var5.endOfStream(var4);
         var5.receiveFlowControlledFrame(var3);
      } else if (var3 > 0) {
         var6.consumeBytes(var3);
      }

   }

   public int unconsumedBytes(Http2Stream var1) {
      return this.state(var1).unconsumedBytes();
   }

   public int windowSize(Http2Stream var1) {
      return this.state(var1).windowSize();
   }

   public float windowUpdateRatio() {
      return this.windowUpdateRatio;
   }

   public float windowUpdateRatio(Http2Stream var1) throws Http2Exception {
      return this.state(var1).windowUpdateRatio();
   }

   public void windowUpdateRatio(float var1) {
      checkValidRatio(var1);
      this.windowUpdateRatio = var1;
   }

   public void windowUpdateRatio(Http2Stream var1, float var2) throws Http2Exception {
      checkValidRatio(var2);
      FlowState var3 = this.state(var1);
      var3.windowUpdateRatio(var2);
      var3.writeWindowUpdateIfNeeded();
   }

   private final class AutoRefillState extends DefaultState {
      final DefaultHttp2LocalFlowController this$0;

      public AutoRefillState(DefaultHttp2LocalFlowController var1, Http2Stream var2, int var3) {
         super(var1, var2, var3);
         this.this$0 = var1;
      }

      public boolean consumeBytes(int var1) throws Http2Exception {
         return false;
      }

      public void receiveFlowControlledFrame(int var1) throws Http2Exception {
         super.receiveFlowControlledFrame(var1);
         super.consumeBytes(var1);
      }
   }

   private class DefaultState implements FlowState {
      static final boolean $assertionsDisabled = false;
      private boolean endOfStream;
      private int initialStreamWindowSize;
      private int lowerBound;
      private int processedWindow;
      private final Http2Stream stream;
      private float streamWindowUpdateRatio;
      final DefaultHttp2LocalFlowController this$0;
      private int window;

      public DefaultState(DefaultHttp2LocalFlowController var1, Http2Stream var2, int var3) {
         this.this$0 = var1;
         this.stream = var2;
         this.window(var3);
         this.streamWindowUpdateRatio = var1.windowUpdateRatio;
      }

      private void returnProcessedBytes(int var1) throws Http2Exception {
         int var2 = this.processedWindow;
         if (var2 - var1 >= this.window) {
            this.processedWindow = var2 - var1;
         } else {
            throw Http2Exception.streamError(this.stream.id(), Http2Error.INTERNAL_ERROR, "Attempting to return too many bytes for stream %d", this.stream.id());
         }
      }

      private void writeWindowUpdate() throws Http2Exception {
         int var1 = this.initialStreamWindowSize - this.processedWindow;

         try {
            this.incrementFlowControlWindows(var1);
         } catch (Throwable var4) {
            throw Http2Exception.connectionError(Http2Error.INTERNAL_ERROR, var4, "Attempting to return too many bytes for stream %d", this.stream.id());
         }

         this.this$0.frameWriter.writeWindowUpdate(this.this$0.ctx, this.stream.id(), var1, this.this$0.ctx.newPromise());
      }

      public boolean consumeBytes(int var1) throws Http2Exception {
         this.returnProcessedBytes(var1);
         return this.writeWindowUpdateIfNeeded();
      }

      public void endOfStream(boolean var1) {
         this.endOfStream = var1;
      }

      public void incrementFlowControlWindows(int var1) throws Http2Exception {
         if (var1 > 0 && this.window > Integer.MAX_VALUE - var1) {
            throw Http2Exception.streamError(this.stream.id(), Http2Error.FLOW_CONTROL_ERROR, "Flow control window overflowed for stream: %d", this.stream.id());
         } else {
            this.window += var1;
            this.processedWindow += var1;
            if (var1 >= 0) {
               var1 = 0;
            }

            this.lowerBound = var1;
         }
      }

      public void incrementInitialStreamWindow(int var1) {
         int var2 = (int)Math.min(2147483647L, Math.max(0L, (long)this.initialStreamWindowSize + (long)var1));
         var1 = this.initialStreamWindowSize;
         this.initialStreamWindowSize = var1 + (var2 - var1);
      }

      public int initialWindowSize() {
         return this.initialStreamWindowSize;
      }

      public void receiveFlowControlledFrame(int var1) throws Http2Exception {
         var1 = this.window - var1;
         this.window = var1;
         if (var1 < this.lowerBound) {
            throw Http2Exception.streamError(this.stream.id(), Http2Error.FLOW_CONTROL_ERROR, "Flow control window exceeded for stream: %d", this.stream.id());
         }
      }

      public int unconsumedBytes() {
         return this.processedWindow - this.window;
      }

      public void window(int var1) {
         this.initialStreamWindowSize = var1;
         this.processedWindow = var1;
         this.window = var1;
      }

      public int windowSize() {
         return this.window;
      }

      public float windowUpdateRatio() {
         return this.streamWindowUpdateRatio;
      }

      public void windowUpdateRatio(float var1) {
         this.streamWindowUpdateRatio = var1;
      }

      public boolean writeWindowUpdateIfNeeded() throws Http2Exception {
         if (!this.endOfStream) {
            int var1 = this.initialStreamWindowSize;
            if (var1 > 0) {
               var1 = (int)((float)var1 * this.streamWindowUpdateRatio);
               if (this.processedWindow <= var1) {
                  this.writeWindowUpdate();
                  return true;
               }
            }
         }

         return false;
      }
   }

   private interface FlowState {
      boolean consumeBytes(int var1) throws Http2Exception;

      void endOfStream(boolean var1);

      void incrementFlowControlWindows(int var1) throws Http2Exception;

      void incrementInitialStreamWindow(int var1);

      int initialWindowSize();

      void receiveFlowControlledFrame(int var1) throws Http2Exception;

      int unconsumedBytes();

      void window(int var1);

      int windowSize();

      float windowUpdateRatio();

      void windowUpdateRatio(float var1);

      boolean writeWindowUpdateIfNeeded() throws Http2Exception;
   }

   private final class WindowUpdateVisitor implements Http2StreamVisitor {
      private Http2Exception.CompositeStreamException compositeException;
      private final int delta;
      final DefaultHttp2LocalFlowController this$0;

      public WindowUpdateVisitor(DefaultHttp2LocalFlowController var1, int var2) {
         this.this$0 = var1;
         this.delta = var2;
      }

      public void throwIfError() throws Http2Exception.CompositeStreamException {
         Http2Exception.CompositeStreamException var1 = this.compositeException;
         if (var1 != null) {
            throw var1;
         }
      }

      public boolean visit(Http2Stream var1) throws Http2Exception {
         try {
            FlowState var3 = this.this$0.state(var1);
            var3.incrementFlowControlWindows(this.delta);
            var3.incrementInitialStreamWindow(this.delta);
         } catch (Http2Exception.StreamException var2) {
            if (this.compositeException == null) {
               this.compositeException = new Http2Exception.CompositeStreamException(var2.error(), 4);
            }

            this.compositeException.add(var2);
         }

         return true;
      }
   }
}
