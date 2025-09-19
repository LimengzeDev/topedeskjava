package io.netty.handler.codec.http2;

import io.netty.util.internal.ObjectUtil;
import java.util.ArrayDeque;
import java.util.Deque;

public final class UniformStreamByteDistributor implements StreamByteDistributor {
   private int minAllocationChunk = 1024;
   private final Deque<State> queue = new ArrayDeque(4);
   private final Http2Connection.PropertyKey stateKey;
   private long totalStreamableBytes;

   public UniformStreamByteDistributor(Http2Connection var1) {
      Http2Connection.PropertyKey var2 = var1.newKey();
      this.stateKey = var2;
      Http2Stream var3 = var1.connectionStream();
      var3.setProperty(var2, new State(this, var3));
      var1.addListener(new Http2ConnectionAdapter(this) {
         final UniformStreamByteDistributor this$0;

         {
            this.this$0 = var1;
         }

         public void onStreamAdded(Http2Stream var1) {
            var1.setProperty(this.this$0.stateKey, this.this$0.new State(this.this$0, var1));
         }

         public void onStreamClosed(Http2Stream var1) {
            this.this$0.state(var1).close();
         }
      });
   }

   private State state(Http2Stream var1) {
      return (State)((Http2Stream)ObjectUtil.checkNotNull(var1, "stream")).getProperty(this.stateKey);
   }

   public boolean distribute(int var1, StreamByteDistributor.Writer var2) throws Http2Exception {
      int var3 = this.queue.size();
      boolean var5 = true;
      boolean var6 = true;
      if (var3 == 0) {
         if (this.totalStreamableBytes > 0L) {
            var5 = var6;
         } else {
            var5 = false;
         }

         return var5;
      } else {
         var3 = Math.max(this.minAllocationChunk, var1 / var3);
         State var7 = (State)this.queue.pollFirst();

         State var8;
         do {
            var7.enqueued = false;
            if (!var7.windowNegative) {
               if (var1 == 0 && var7.streamableBytes > 0) {
                  this.queue.addFirst(var7);
                  var7.enqueued = true;
                  break;
               }

               int var4 = Math.min(var3, Math.min(var1, var7.streamableBytes));
               var1 -= var4;
               var7.write(var4, var2);
            }

            var8 = (State)this.queue.pollFirst();
            var7 = var8;
         } while(var8 != null);

         if (this.totalStreamableBytes <= 0L) {
            var5 = false;
         }

         return var5;
      }
   }

   public void minAllocationChunk(int var1) {
      if (var1 > 0) {
         this.minAllocationChunk = var1;
      } else {
         throw new IllegalArgumentException("minAllocationChunk must be > 0");
      }
   }

   public void updateDependencyTree(int var1, int var2, short var3, boolean var4) {
   }

   public void updateStreamableBytes(StreamByteDistributor.StreamState var1) {
      this.state(var1.stream()).updateStreamableBytes(Http2CodecUtil.streamableBytes(var1), var1.hasFrame(), var1.windowSize());
   }

   private final class State {
      static final boolean $assertionsDisabled = false;
      boolean enqueued;
      final Http2Stream stream;
      int streamableBytes;
      final UniformStreamByteDistributor this$0;
      boolean windowNegative;
      boolean writing;

      State(UniformStreamByteDistributor var1, Http2Stream var2) {
         this.this$0 = var1;
         this.stream = var2;
      }

      void addToQueue() {
         if (!this.enqueued) {
            this.enqueued = true;
            this.this$0.queue.addLast(this);
         }

      }

      void close() {
         this.removeFromQueue();
         this.updateStreamableBytes(0, false, 0);
      }

      void removeFromQueue() {
         if (this.enqueued) {
            this.enqueued = false;
            this.this$0.queue.remove(this);
         }

      }

      void updateStreamableBytes(int var1, boolean var2, int var3) {
         int var4 = var1 - this.streamableBytes;
         if (var4 != 0) {
            this.streamableBytes = var1;
            UniformStreamByteDistributor var6 = this.this$0;
            var6.totalStreamableBytes = var6.totalStreamableBytes + (long)var4;
         }

         boolean var5;
         if (var3 < 0) {
            var5 = true;
         } else {
            var5 = false;
         }

         this.windowNegative = var5;
         if (var2 && (var3 > 0 || var3 == 0 && !this.writing)) {
            this.addToQueue();
         }

      }

      void write(int var1, StreamByteDistributor.Writer var2) throws Http2Exception {
         this.writing = true;

         try {
            var2.write(this.stream, var1);
         } catch (Throwable var8) {
            Throwable var9 = var8;

            try {
               throw Http2Exception.connectionError(Http2Error.INTERNAL_ERROR, var9, "byte distribution write error");
            } finally {
               this.writing = false;
            }
         }

         this.writing = false;
      }
   }
}
