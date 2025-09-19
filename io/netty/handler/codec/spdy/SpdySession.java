package io.netty.handler.codec.spdy;

import io.netty.channel.ChannelPromise;
import io.netty.util.internal.PlatformDependent;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;

final class SpdySession {
   private final AtomicInteger activeLocalStreams = new AtomicInteger();
   private final AtomicInteger activeRemoteStreams = new AtomicInteger();
   private final Map<Integer, StreamState> activeStreams = PlatformDependent.newConcurrentHashMap();
   private final AtomicInteger receiveWindowSize;
   private final AtomicInteger sendWindowSize;
   private final StreamComparator streamComparator = new StreamComparator(this);

   SpdySession(int var1, int var2) {
      this.sendWindowSize = new AtomicInteger(var1);
      this.receiveWindowSize = new AtomicInteger(var2);
   }

   private StreamState removeActiveStream(int var1, boolean var2) {
      StreamState var3 = (StreamState)this.activeStreams.remove(var1);
      if (var3 != null) {
         if (var2) {
            this.activeRemoteStreams.decrementAndGet();
         } else {
            this.activeLocalStreams.decrementAndGet();
         }
      }

      return var3;
   }

   void acceptStream(int var1, byte var2, boolean var3, boolean var4, int var5, int var6, boolean var7) {
      if ((!var3 || !var4) && (StreamState)this.activeStreams.put(var1, new StreamState(var2, var3, var4, var5, var6)) == null) {
         if (var7) {
            this.activeRemoteStreams.incrementAndGet();
         } else {
            this.activeLocalStreams.incrementAndGet();
         }
      }

   }

   Map<Integer, StreamState> activeStreams() {
      TreeMap var1 = new TreeMap(this.streamComparator);
      var1.putAll(this.activeStreams);
      return var1;
   }

   void closeLocalSide(int var1, boolean var2) {
      StreamState var3 = (StreamState)this.activeStreams.get(var1);
      if (var3 != null) {
         var3.closeLocalSide();
         if (var3.isRemoteSideClosed()) {
            this.removeActiveStream(var1, var2);
         }
      }

   }

   void closeRemoteSide(int var1, boolean var2) {
      StreamState var3 = (StreamState)this.activeStreams.get(var1);
      if (var3 != null) {
         var3.closeRemoteSide();
         if (var3.isLocalSideClosed()) {
            this.removeActiveStream(var1, var2);
         }
      }

   }

   PendingWrite getPendingWrite(int var1) {
      PendingWrite var2 = null;
      StreamState var3;
      if (var1 == 0) {
         Iterator var4 = this.activeStreams().entrySet().iterator();

         while(var4.hasNext()) {
            var3 = (StreamState)((Map.Entry)var4.next()).getValue();
            if (var3.getSendWindowSize() > 0) {
               PendingWrite var5 = var3.getPendingWrite();
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      } else {
         var3 = (StreamState)this.activeStreams.get(var1);
         if (var3 != null) {
            var2 = var3.getPendingWrite();
         }

         return var2;
      }
   }

   int getReceiveWindowSizeLowerBound(int var1) {
      byte var2 = 0;
      if (var1 == 0) {
         return 0;
      } else {
         StreamState var3 = (StreamState)this.activeStreams.get(var1);
         var1 = var2;
         if (var3 != null) {
            var1 = var3.getReceiveWindowSizeLowerBound();
         }

         return var1;
      }
   }

   int getSendWindowSize(int var1) {
      if (var1 == 0) {
         return this.sendWindowSize.get();
      } else {
         StreamState var2 = (StreamState)this.activeStreams.get(var1);
         if (var2 != null) {
            var1 = var2.getSendWindowSize();
         } else {
            var1 = -1;
         }

         return var1;
      }
   }

   boolean hasReceivedReply(int var1) {
      StreamState var3 = (StreamState)this.activeStreams.get(var1);
      boolean var2;
      if (var3 != null && var3.hasReceivedReply()) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   boolean isActiveStream(int var1) {
      return this.activeStreams.containsKey(var1);
   }

   boolean isLocalSideClosed(int var1) {
      StreamState var3 = (StreamState)this.activeStreams.get(var1);
      boolean var2;
      if (var3 != null && !var3.isLocalSideClosed()) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   boolean isRemoteSideClosed(int var1) {
      StreamState var3 = (StreamState)this.activeStreams.get(var1);
      boolean var2;
      if (var3 != null && !var3.isRemoteSideClosed()) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   boolean noActiveStreams() {
      return this.activeStreams.isEmpty();
   }

   int numActiveStreams(boolean var1) {
      return var1 ? this.activeRemoteStreams.get() : this.activeLocalStreams.get();
   }

   boolean putPendingWrite(int var1, PendingWrite var2) {
      StreamState var4 = (StreamState)this.activeStreams.get(var1);
      boolean var3;
      if (var4 != null && var4.putPendingWrite(var2)) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   void receivedReply(int var1) {
      StreamState var2 = (StreamState)this.activeStreams.get(var1);
      if (var2 != null) {
         var2.receivedReply();
      }

   }

   PendingWrite removePendingWrite(int var1) {
      StreamState var2 = (StreamState)this.activeStreams.get(var1);
      PendingWrite var3;
      if (var2 != null) {
         var3 = var2.removePendingWrite();
      } else {
         var3 = null;
      }

      return var3;
   }

   void removeStream(int var1, Throwable var2, boolean var3) {
      StreamState var4 = this.removeActiveStream(var1, var3);
      if (var4 != null) {
         var4.clearPendingWrites(var2);
      }

   }

   void updateAllReceiveWindowSizes(int var1) {
      Iterator var3 = this.activeStreams.values().iterator();

      while(var3.hasNext()) {
         StreamState var2 = (StreamState)var3.next();
         var2.updateReceiveWindowSize(var1);
         if (var1 < 0) {
            var2.setReceiveWindowSizeLowerBound(var1);
         }
      }

   }

   void updateAllSendWindowSizes(int var1) {
      Iterator var2 = this.activeStreams.values().iterator();

      while(var2.hasNext()) {
         ((StreamState)var2.next()).updateSendWindowSize(var1);
      }

   }

   int updateReceiveWindowSize(int var1, int var2) {
      if (var1 == 0) {
         return this.receiveWindowSize.addAndGet(var2);
      } else {
         StreamState var3 = (StreamState)this.activeStreams.get(var1);
         if (var3 == null) {
            return -1;
         } else {
            if (var2 > 0) {
               var3.setReceiveWindowSizeLowerBound(0);
            }

            return var3.updateReceiveWindowSize(var2);
         }
      }
   }

   int updateSendWindowSize(int var1, int var2) {
      if (var1 == 0) {
         return this.sendWindowSize.addAndGet(var2);
      } else {
         StreamState var3 = (StreamState)this.activeStreams.get(var1);
         if (var3 != null) {
            var1 = var3.updateSendWindowSize(var2);
         } else {
            var1 = -1;
         }

         return var1;
      }
   }

   public static final class PendingWrite {
      final ChannelPromise promise;
      final SpdyDataFrame spdyDataFrame;

      PendingWrite(SpdyDataFrame var1, ChannelPromise var2) {
         this.spdyDataFrame = var1;
         this.promise = var2;
      }

      void fail(Throwable var1) {
         this.spdyDataFrame.release();
         this.promise.setFailure(var1);
      }
   }

   private final class StreamComparator implements Comparator<Integer> {
      final SpdySession this$0;

      StreamComparator(SpdySession var1) {
         this.this$0 = var1;
      }

      public int compare(Integer var1, Integer var2) {
         StreamState var4 = (StreamState)this.this$0.activeStreams.get(var1);
         StreamState var5 = (StreamState)this.this$0.activeStreams.get(var2);
         int var3 = var4.getPriority() - var5.getPriority();
         return var3 != 0 ? var3 : var1 - var2;
      }
   }

   private static final class StreamState {
      private boolean localSideClosed;
      private final Queue<PendingWrite> pendingWriteQueue = new ConcurrentLinkedQueue();
      private final byte priority;
      private final AtomicInteger receiveWindowSize;
      private int receiveWindowSizeLowerBound;
      private boolean receivedReply;
      private boolean remoteSideClosed;
      private final AtomicInteger sendWindowSize;

      StreamState(byte var1, boolean var2, boolean var3, int var4, int var5) {
         this.priority = var1;
         this.remoteSideClosed = var2;
         this.localSideClosed = var3;
         this.sendWindowSize = new AtomicInteger(var4);
         this.receiveWindowSize = new AtomicInteger(var5);
      }

      void clearPendingWrites(Throwable var1) {
         while(true) {
            PendingWrite var2 = (PendingWrite)this.pendingWriteQueue.poll();
            if (var2 == null) {
               return;
            }

            var2.fail(var1);
         }
      }

      void closeLocalSide() {
         this.localSideClosed = true;
      }

      void closeRemoteSide() {
         this.remoteSideClosed = true;
      }

      PendingWrite getPendingWrite() {
         return (PendingWrite)this.pendingWriteQueue.peek();
      }

      byte getPriority() {
         return this.priority;
      }

      int getReceiveWindowSizeLowerBound() {
         return this.receiveWindowSizeLowerBound;
      }

      int getSendWindowSize() {
         return this.sendWindowSize.get();
      }

      boolean hasReceivedReply() {
         return this.receivedReply;
      }

      boolean isLocalSideClosed() {
         return this.localSideClosed;
      }

      boolean isRemoteSideClosed() {
         return this.remoteSideClosed;
      }

      boolean putPendingWrite(PendingWrite var1) {
         return this.pendingWriteQueue.offer(var1);
      }

      void receivedReply() {
         this.receivedReply = true;
      }

      PendingWrite removePendingWrite() {
         return (PendingWrite)this.pendingWriteQueue.poll();
      }

      void setReceiveWindowSizeLowerBound(int var1) {
         this.receiveWindowSizeLowerBound = var1;
      }

      int updateReceiveWindowSize(int var1) {
         return this.receiveWindowSize.addAndGet(var1);
      }

      int updateSendWindowSize(int var1) {
         return this.sendWindowSize.addAndGet(var1);
      }
   }
}
