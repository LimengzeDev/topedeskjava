package io.netty.handler.codec.http2;

import io.netty.util.collection.IntCollections;
import io.netty.util.collection.IntObjectHashMap;
import io.netty.util.collection.IntObjectMap;
import io.netty.util.internal.DefaultPriorityQueue;
import io.netty.util.internal.EmptyPriorityQueue;
import io.netty.util.internal.MathUtil;
import io.netty.util.internal.PriorityQueue;
import io.netty.util.internal.PriorityQueueNode;
import io.netty.util.internal.SystemPropertyUtil;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public final class WeightedFairQueueByteDistributor implements StreamByteDistributor {
   static final boolean $assertionsDisabled = false;
   private static final int DEFAULT_MAX_STATE_ONLY_SIZE = 5;
   static final int INITIAL_CHILDREN_MAP_SIZE = Math.max(1, SystemPropertyUtil.getInt("io.netty.http2.childrenMapSize", 2));
   private int allocationQuantum;
   private final Http2Connection connection;
   private final State connectionState;
   private final int maxStateOnlySize;
   private final Http2Connection.PropertyKey stateKey;
   private final IntObjectMap<State> stateOnlyMap;
   private final PriorityQueue<State> stateOnlyRemovalQueue;

   public WeightedFairQueueByteDistributor(Http2Connection var1) {
      this(var1, 5);
   }

   public WeightedFairQueueByteDistributor(Http2Connection var1, int var2) {
      this.allocationQuantum = 1024;
      if (var2 >= 0) {
         if (var2 == 0) {
            this.stateOnlyMap = IntCollections.emptyMap();
            this.stateOnlyRemovalQueue = EmptyPriorityQueue.instance();
         } else {
            this.stateOnlyMap = new IntObjectHashMap(var2);
            this.stateOnlyRemovalQueue = new DefaultPriorityQueue(WeightedFairQueueByteDistributor.StateOnlyComparator.INSTANCE, var2 + 2);
         }

         this.maxStateOnlySize = var2;
         this.connection = var1;
         Http2Connection.PropertyKey var4 = var1.newKey();
         this.stateKey = var4;
         Http2Stream var3 = var1.connectionStream();
         State var5 = new State(this, var3, 16);
         this.connectionState = var5;
         var3.setProperty(var4, var5);
         var1.addListener(new Http2ConnectionAdapter(this) {
            final WeightedFairQueueByteDistributor this$0;

            {
               this.this$0 = var1;
            }

            public void onStreamActive(Http2Stream var1) {
               this.this$0.state(var1).setStreamReservedOrActivated();
            }

            public void onStreamAdded(Http2Stream var1) {
               State var3 = (State)this.this$0.stateOnlyMap.remove(var1.id());
               if (var3 == null) {
                  var3 = this.this$0.new State(this.this$0, var1);
                  ArrayList var4 = new ArrayList(1);
                  this.this$0.connectionState.takeChild(var3, false, var4);
                  this.this$0.notifyParentChanged(var4);
               } else {
                  this.this$0.stateOnlyRemovalQueue.removeTyped(var3);
                  var3.stream = var1;
               }

               int var2 = null.$SwitchMap$io$netty$handler$codec$http2$Http2Stream$State[var1.state().ordinal()];
               if (var2 == 1 || var2 == 2) {
                  var3.setStreamReservedOrActivated();
               }

               var1.setProperty(this.this$0.stateKey, var3);
            }

            public void onStreamClosed(Http2Stream var1) {
               this.this$0.state(var1).close();
            }

            public void onStreamRemoved(Http2Stream var1) {
               State var2 = this.this$0.state(var1);
               var2.stream = null;
               if (this.this$0.maxStateOnlySize == 0) {
                  var2.parent.removeChild(var2);
               } else {
                  if (this.this$0.stateOnlyRemovalQueue.size() == this.this$0.maxStateOnlySize) {
                     State var3 = (State)this.this$0.stateOnlyRemovalQueue.peek();
                     if (WeightedFairQueueByteDistributor.StateOnlyComparator.INSTANCE.compare(var3, var2) >= 0) {
                        var2.parent.removeChild(var2);
                        return;
                     }

                     this.this$0.stateOnlyRemovalQueue.poll();
                     var3.parent.removeChild(var3);
                     this.this$0.stateOnlyMap.remove(var3.streamId);
                  }

                  this.this$0.stateOnlyRemovalQueue.add(var2);
                  this.this$0.stateOnlyMap.put(var2.streamId, var2);
               }
            }
         });
      } else {
         StringBuilder var6 = new StringBuilder();
         var6.append("maxStateOnlySize: ");
         var6.append(var2);
         var6.append(" (expected: >0)");
         throw new IllegalArgumentException(var6.toString());
      }
   }

   private int distribute(int var1, StreamByteDistributor.Writer var2, State var3) throws Http2Exception {
      if (var3.isActive()) {
         int var4 = Math.min(var1, var3.streamableBytes);
         var3.write(var4, var2);
         if (var4 == 0 && var1 != 0) {
            var3.updateStreamableBytes(var3.streamableBytes, false);
         }

         return var4;
      } else {
         return this.distributeToChildren(var1, var2, var3);
      }
   }

   private int distributeToChildren(int var1, StreamByteDistributor.Writer var2, State var3) throws Http2Exception {
      State var6;
      label91: {
         Throwable var10000;
         label87: {
            long var4 = var3.totalQueuedWeights;
            var6 = var3.pollPseudoTimeQueue();
            State var7 = var3.peekPseudoTimeQueue();
            var6.setDistributing();
            boolean var10001;
            if (var7 != null) {
               try {
                  var1 = Math.min(var1, (int)Math.min((var7.pseudoTimeToWrite - var6.pseudoTimeToWrite) * (long)var6.weight / var4 + (long)this.allocationQuantum, 2147483647L));
               } catch (Throwable var13) {
                  var10000 = var13;
                  var10001 = false;
                  break label87;
               }
            }

            label83:
            try {
               var1 = this.distribute(var1, var2, var6);
               var3.pseudoTime += (long)var1;
               var6.updatePseudoTime(var3, var1, var4);
               break label91;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               break label83;
            }
         }

         Throwable var14 = var10000;
         var6.unsetDistributing();
         if (var6.activeCountForTree != 0) {
            var3.offerPseudoTimeQueue(var6);
         }

         throw var14;
      }

      var6.unsetDistributing();
      if (var6.activeCountForTree != 0) {
         var3.offerPseudoTimeQueue(var6);
      }

      return var1;
   }

   private State state(int var1) {
      Http2Stream var2 = this.connection.stream(var1);
      State var3;
      if (var2 != null) {
         var3 = this.state(var2);
      } else {
         var3 = (State)this.stateOnlyMap.get(var1);
      }

      return var3;
   }

   private State state(Http2Stream var1) {
      return (State)var1.getProperty(this.stateKey);
   }

   public void allocationQuantum(int var1) {
      if (var1 > 0) {
         this.allocationQuantum = var1;
      } else {
         throw new IllegalArgumentException("allocationQuantum must be > 0");
      }
   }

   public boolean distribute(int var1, StreamByteDistributor.Writer var2) throws Http2Exception {
      int var3 = this.connectionState.activeCountForTree;
      boolean var5 = false;
      if (var3 == 0) {
         return false;
      } else {
         while(true) {
            int var4 = this.connectionState.activeCountForTree;
            var3 = var1 - this.distributeToChildren(var1, var2, this.connectionState);
            if (this.connectionState.activeCountForTree == 0) {
               break;
            }

            var1 = var3;
            if (var3 <= 0) {
               var1 = var3;
               if (var4 == this.connectionState.activeCountForTree) {
                  break;
               }
            }
         }

         if (this.connectionState.activeCountForTree != 0) {
            var5 = true;
         }

         return var5;
      }
   }

   boolean isChild(int var1, int var2, short var3) {
      State var6 = this.state(var2);
      boolean var4;
      if (var6.children.containsKey(var1)) {
         State var5 = this.state(var1);
         if (var5.parent == var6 && var5.weight == var3) {
            var4 = true;
            return var4;
         }
      }

      var4 = false;
      return var4;
   }

   void notifyParentChanged(List<ParentChangedEvent> var1) {
      for(int var2 = 0; var2 < var1.size(); ++var2) {
         ParentChangedEvent var3 = (ParentChangedEvent)var1.get(var2);
         this.stateOnlyRemovalQueue.priorityChanged(var3.state);
         if (var3.state.parent != null && var3.state.activeCountForTree != 0) {
            var3.state.parent.offerAndInitializePseudoTime(var3.state);
            var3.state.parent.activeCountChangeForTree(var3.state.activeCountForTree);
         }
      }

   }

   int numChildren(int var1) {
      State var2 = this.state(var1);
      if (var2 == null) {
         var1 = 0;
      } else {
         var1 = var2.children.size();
      }

      return var1;
   }

   public void updateDependencyTree(int var1, int var2, short var3, boolean var4) {
      State var6 = this.state(var1);
      State var5 = var6;
      if (var6 == null) {
         if (this.maxStateOnlySize == 0) {
            return;
         }

         var5 = new State(this, var1);
         this.stateOnlyRemovalQueue.add(var5);
         this.stateOnlyMap.put(var1, var5);
      }

      State var7 = this.state(var2);
      var1 = 0;
      var6 = var7;
      ArrayList var8;
      if (var7 == null) {
         if (this.maxStateOnlySize == 0) {
            return;
         }

         var6 = new State(this, var2);
         this.stateOnlyRemovalQueue.add(var6);
         this.stateOnlyMap.put(var2, var6);
         var8 = new ArrayList(1);
         this.connectionState.takeChild(var6, false, var8);
         this.notifyParentChanged(var8);
      }

      if (var5.activeCountForTree != 0 && var5.parent != null) {
         var7 = var5.parent;
         var7.totalQueuedWeights += (long)(var3 - var5.weight);
      }

      var5.weight = var3;
      if (var6 != var5.parent || var4 && var6.children.size() != 1) {
         if (var6.isDescendantOf(var5)) {
            if (var4) {
               var1 = var6.children.size();
            } else {
               var1 = 0;
            }

            var8 = new ArrayList(var1 + 2);
            var5.parent.takeChild(var6, false, var8);
         } else {
            if (var4) {
               var1 = var6.children.size();
            }

            var8 = new ArrayList(var1 + 1);
         }

         var6.takeChild(var5, var4, var8);
         this.notifyParentChanged(var8);
      }

      while(this.stateOnlyRemovalQueue.size() > this.maxStateOnlySize) {
         var5 = (State)this.stateOnlyRemovalQueue.poll();
         var5.parent.removeChild(var5);
         this.stateOnlyMap.remove(var5.streamId);
      }

   }

   public void updateStreamableBytes(StreamByteDistributor.StreamState var1) {
      State var4 = this.state(var1.stream());
      int var2 = Http2CodecUtil.streamableBytes(var1);
      boolean var3;
      if (var1.hasFrame() && var1.windowSize() >= 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      var4.updateStreamableBytes(var2, var3);
   }

   private static final class ParentChangedEvent {
      final State oldParent;
      final State state;

      ParentChangedEvent(State var1, State var2) {
         this.state = var1;
         this.oldParent = var2;
      }
   }

   private final class State implements PriorityQueueNode {
      static final boolean $assertionsDisabled = false;
      private static final byte STATE_IS_ACTIVE = 1;
      private static final byte STATE_IS_DISTRIBUTING = 2;
      private static final byte STATE_STREAM_ACTIVATED = 4;
      int activeCountForTree;
      IntObjectMap<State> children;
      int dependencyTreeDepth;
      private byte flags;
      State parent;
      long pseudoTime;
      private final PriorityQueue<State> pseudoTimeQueue;
      private int pseudoTimeQueueIndex;
      long pseudoTimeToWrite;
      private int stateOnlyQueueIndex;
      Http2Stream stream;
      final int streamId;
      int streamableBytes;
      final WeightedFairQueueByteDistributor this$0;
      long totalQueuedWeights;
      short weight;

      State(WeightedFairQueueByteDistributor var1, int var2) {
         this(var1, var2, (Http2Stream)null, 0);
      }

      State(WeightedFairQueueByteDistributor var1, int var2, Http2Stream var3, int var4) {
         this.this$0 = var1;
         this.children = IntCollections.emptyMap();
         this.pseudoTimeQueueIndex = -1;
         this.stateOnlyQueueIndex = -1;
         this.weight = 16;
         this.stream = var3;
         this.streamId = var2;
         this.pseudoTimeQueue = new DefaultPriorityQueue(WeightedFairQueueByteDistributor.StatePseudoTimeComparator.INSTANCE, var4);
      }

      State(WeightedFairQueueByteDistributor var1, Http2Stream var2) {
         this(var1, var2, 0);
      }

      State(WeightedFairQueueByteDistributor var1, Http2Stream var2, int var3) {
         this(var1, var2.id(), var2, var3);
      }

      private void initChildren() {
         this.children = new IntObjectHashMap(WeightedFairQueueByteDistributor.INITIAL_CHILDREN_MAP_SIZE);
      }

      private void initChildrenIfEmpty() {
         if (this.children == IntCollections.emptyMap()) {
            this.initChildren();
         }

      }

      private IntObjectMap<State> removeAllChildrenExcept(State var1) {
         State var2 = (State)this.children.remove(var1.streamId);
         IntObjectMap var3 = this.children;
         this.initChildren();
         if (var2 != null) {
            this.children.put(var2.streamId, var2);
         }

         return var3;
      }

      private void setActive() {
         this.flags = (byte)(this.flags | 1);
      }

      private void setParent(State var1) {
         if (this.activeCountForTree != 0) {
            State var3 = this.parent;
            if (var3 != null) {
               var3.removePseudoTimeQueue(this);
               this.parent.activeCountChangeForTree(-this.activeCountForTree);
            }
         }

         this.parent = var1;
         int var2;
         if (var1 == null) {
            var2 = Integer.MAX_VALUE;
         } else {
            var2 = var1.dependencyTreeDepth + 1;
         }

         this.dependencyTreeDepth = var2;
      }

      private void toString(StringBuilder var1) {
         var1.append("{streamId ");
         var1.append(this.streamId);
         var1.append(" streamableBytes ");
         var1.append(this.streamableBytes);
         var1.append(" activeCountForTree ");
         var1.append(this.activeCountForTree);
         var1.append(" pseudoTimeQueueIndex ");
         var1.append(this.pseudoTimeQueueIndex);
         var1.append(" pseudoTimeToWrite ");
         var1.append(this.pseudoTimeToWrite);
         var1.append(" pseudoTime ");
         var1.append(this.pseudoTime);
         var1.append(" flags ");
         var1.append(this.flags);
         var1.append(" pseudoTimeQueue.size() ");
         var1.append(this.pseudoTimeQueue.size());
         var1.append(" stateOnlyQueueIndex ");
         var1.append(this.stateOnlyQueueIndex);
         var1.append(" parent.streamId ");
         State var3 = this.parent;
         int var2;
         if (var3 == null) {
            var2 = -1;
         } else {
            var2 = var3.streamId;
         }

         var1.append(var2);
         var1.append("} [");
         if (!this.pseudoTimeQueue.isEmpty()) {
            Iterator var4 = this.pseudoTimeQueue.iterator();

            while(var4.hasNext()) {
               ((State)var4.next()).toString(var1);
               var1.append(", ");
            }

            var1.setLength(var1.length() - 2);
         }

         var1.append(']');
      }

      private void unsetActive() {
         this.flags &= -2;
      }

      void activeCountChangeForTree(int var1) {
         int var2 = this.activeCountForTree + var1;
         this.activeCountForTree = var2;
         State var3 = this.parent;
         if (var3 != null) {
            if (var2 == 0) {
               var3.removePseudoTimeQueue(this);
            } else if (var2 == var1 && !this.isDistributing()) {
               this.parent.offerAndInitializePseudoTime(this);
            }

            this.parent.activeCountChangeForTree(var1);
         }

      }

      void close() {
         this.updateStreamableBytes(0, false);
         this.stream = null;
      }

      boolean isActive() {
         byte var1 = this.flags;
         boolean var2 = true;
         if ((var1 & 1) == 0) {
            var2 = false;
         }

         return var2;
      }

      boolean isDescendantOf(State var1) {
         for(State var2 = this.parent; var2 != null; var2 = var2.parent) {
            if (var2 == var1) {
               return true;
            }
         }

         return false;
      }

      boolean isDistributing() {
         boolean var1;
         if ((this.flags & 2) != 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      void offerAndInitializePseudoTime(State var1) {
         var1.pseudoTimeToWrite = this.pseudoTime;
         this.offerPseudoTimeQueue(var1);
      }

      void offerPseudoTimeQueue(State var1) {
         this.pseudoTimeQueue.offer(var1);
         this.totalQueuedWeights += (long)var1.weight;
      }

      State peekPseudoTimeQueue() {
         return (State)this.pseudoTimeQueue.peek();
      }

      State pollPseudoTimeQueue() {
         State var1 = (State)this.pseudoTimeQueue.poll();
         this.totalQueuedWeights -= (long)var1.weight;
         return var1;
      }

      public int priorityQueueIndex(DefaultPriorityQueue<?> var1) {
         int var2;
         if (var1 == this.this$0.stateOnlyRemovalQueue) {
            var2 = this.stateOnlyQueueIndex;
         } else {
            var2 = this.pseudoTimeQueueIndex;
         }

         return var2;
      }

      public void priorityQueueIndex(DefaultPriorityQueue<?> var1, int var2) {
         if (var1 == this.this$0.stateOnlyRemovalQueue) {
            this.stateOnlyQueueIndex = var2;
         } else {
            this.pseudoTimeQueueIndex = var2;
         }

      }

      void removeChild(State var1) {
         if (this.children.remove(var1.streamId) != null) {
            ArrayList var2 = new ArrayList(var1.children.size() + 1);
            var2.add(new ParentChangedEvent(var1, var1.parent));
            var1.setParent((State)null);
            Iterator var3 = var1.children.entries().iterator();

            while(var3.hasNext()) {
               this.takeChild(var3, (State)((IntObjectMap.PrimitiveEntry)var3.next()).value(), false, var2);
            }

            this.this$0.notifyParentChanged(var2);
         }

      }

      void removePseudoTimeQueue(State var1) {
         if (this.pseudoTimeQueue.removeTyped(var1)) {
            this.totalQueuedWeights -= (long)var1.weight;
         }

      }

      void setDistributing() {
         this.flags = (byte)(this.flags | 2);
      }

      void setStreamReservedOrActivated() {
         this.flags = (byte)(this.flags | 4);
      }

      void takeChild(State var1, boolean var2, List<ParentChangedEvent> var3) {
         this.takeChild((Iterator)null, var1, var2, var3);
      }

      void takeChild(Iterator<IntObjectMap.PrimitiveEntry<State>> var1, State var2, boolean var3, List<ParentChangedEvent> var4) {
         State var5 = var2.parent;
         if (var5 != this) {
            var4.add(new ParentChangedEvent(var2, var5));
            var2.setParent(this);
            if (var1 != null) {
               var1.remove();
            } else if (var5 != null) {
               var5.children.remove(var2.streamId);
            }

            this.initChildrenIfEmpty();
            State var6 = (State)this.children.put(var2.streamId, var2);
         }

         if (var3 && !this.children.isEmpty()) {
            var1 = this.removeAllChildrenExcept(var2).entries().iterator();

            while(var1.hasNext()) {
               var2.takeChild(var1, (State)((IntObjectMap.PrimitiveEntry)var1.next()).value(), false, var4);
            }
         }

      }

      public String toString() {
         int var1 = this.activeCountForTree;
         if (var1 <= 0) {
            var1 = 1;
         }

         StringBuilder var2 = new StringBuilder(var1 * 256);
         this.toString(var2);
         return var2.toString();
      }

      void unsetDistributing() {
         this.flags &= -3;
      }

      void updatePseudoTime(State var1, int var2, long var3) {
         this.pseudoTimeToWrite = Math.min(this.pseudoTimeToWrite, var1.pseudoTime) + (long)var2 * var3 / (long)this.weight;
      }

      void updateStreamableBytes(int var1, boolean var2) {
         if (this.isActive() != var2) {
            if (var2) {
               this.activeCountChangeForTree(1);
               this.setActive();
            } else {
               this.activeCountChangeForTree(-1);
               this.unsetActive();
            }
         }

         this.streamableBytes = var1;
      }

      boolean wasStreamReservedOrActivated() {
         boolean var1;
         if ((this.flags & 4) != 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      void write(int var1, StreamByteDistributor.Writer var2) throws Http2Exception {
         try {
            var2.write(this.stream, var1);
         } catch (Throwable var4) {
            throw Http2Exception.connectionError(Http2Error.INTERNAL_ERROR, var4, "byte distribution write error");
         }
      }
   }

   private static final class StateOnlyComparator implements Comparator<State>, Serializable {
      static final StateOnlyComparator INSTANCE = new StateOnlyComparator();
      private static final long serialVersionUID = -4806936913002105966L;

      public int compare(State var1, State var2) {
         boolean var4 = var1.wasStreamReservedOrActivated();
         if (var4 != var2.wasStreamReservedOrActivated()) {
            byte var5;
            if (var4) {
               var5 = -1;
            } else {
               var5 = 1;
            }

            return var5;
         } else {
            int var3 = var2.dependencyTreeDepth - var1.dependencyTreeDepth;
            if (var3 == 0) {
               var3 = var1.streamId - var2.streamId;
            }

            return var3;
         }
      }
   }

   private static final class StatePseudoTimeComparator implements Comparator<State>, Serializable {
      static final StatePseudoTimeComparator INSTANCE = new StatePseudoTimeComparator();
      private static final long serialVersionUID = -1437548640227161828L;

      public int compare(State var1, State var2) {
         return MathUtil.compare(var1.pseudoTimeToWrite, var2.pseudoTimeToWrite);
      }
   }
}
