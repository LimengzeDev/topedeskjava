package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelPromise;
import io.netty.util.collection.IntObjectHashMap;
import io.netty.util.collection.IntObjectMap;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.Promise;
import io.netty.util.concurrent.UnaryPromiseNotifier;
import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;

public class DefaultHttp2Connection implements Http2Connection {
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(DefaultHttp2Connection.class);
   final ActiveStreams activeStreams;
   Promise<Void> closePromise;
   final ConnectionStream connectionStream;
   final List<Http2Connection.Listener> listeners;
   final DefaultEndpoint<Http2LocalFlowController> localEndpoint;
   final PropertyKeyRegistry propertyKeyRegistry;
   final DefaultEndpoint<Http2RemoteFlowController> remoteEndpoint;
   final IntObjectMap<Http2Stream> streamMap;

   public DefaultHttp2Connection(boolean var1) {
      this(var1, 100);
   }

   public DefaultHttp2Connection(boolean var1, int var2) {
      IntObjectHashMap var4 = new IntObjectHashMap();
      this.streamMap = var4;
      this.propertyKeyRegistry = new PropertyKeyRegistry(this);
      ConnectionStream var6 = new ConnectionStream(this);
      this.connectionStream = var6;
      ArrayList var5 = new ArrayList(4);
      this.listeners = var5;
      this.activeStreams = new ActiveStreams(this, var5);
      int var3;
      if (var1) {
         var3 = Integer.MAX_VALUE;
      } else {
         var3 = var2;
      }

      this.localEndpoint = new DefaultEndpoint(this, var1, var3);
      this.remoteEndpoint = new DefaultEndpoint(this, var1 ^ true, var2);
      var4.put(var6.id(), var6);
   }

   static Http2Stream.State activeState(int var0, Http2Stream.State var1, boolean var2, boolean var3) throws Http2Exception {
      int var4 = null.$SwitchMap$io$netty$handler$codec$http2$Http2Stream$State[var1.ordinal()];
      if (var4 != 1) {
         if (var4 != 2) {
            if (var4 == 3) {
               return Http2Stream.State.HALF_CLOSED_LOCAL;
            } else {
               Http2Error var5 = Http2Error.PROTOCOL_ERROR;
               StringBuilder var6 = new StringBuilder();
               var6.append("Attempting to open a stream in an invalid state: ");
               var6.append(var1);
               throw Http2Exception.streamError(var0, var5, var6.toString());
            }
         } else {
            return Http2Stream.State.HALF_CLOSED_REMOTE;
         }
      } else {
         if (var3) {
            if (var2) {
               var1 = Http2Stream.State.HALF_CLOSED_LOCAL;
            } else {
               var1 = Http2Stream.State.HALF_CLOSED_REMOTE;
            }
         } else {
            var1 = Http2Stream.State.OPEN;
         }

         return var1;
      }
   }

   private boolean isStreamMapEmpty() {
      int var1 = this.streamMap.size();
      boolean var2 = true;
      if (var1 != 1) {
         var2 = false;
      }

      return var2;
   }

   public void addListener(Http2Connection.Listener var1) {
      this.listeners.add(var1);
   }

   public Future<Void> close(Promise<Void> var1) {
      ObjectUtil.checkNotNull(var1, "promise");
      Promise var2 = this.closePromise;
      if (var2 != null) {
         if (var2 != var1) {
            if (var1 instanceof ChannelPromise && ((ChannelPromise)var2).isVoid()) {
               this.closePromise = var1;
            } else {
               this.closePromise.addListener(new UnaryPromiseNotifier(var1));
            }
         }
      } else {
         this.closePromise = var1;
      }

      if (this.isStreamMapEmpty()) {
         var1.trySuccess((Object)null);
         return var1;
      } else {
         Iterator var6 = this.streamMap.entries().iterator();
         if (this.activeStreams.allowModifications()) {
            this.activeStreams.incrementPendingIterations();

            while(true) {
               boolean var4 = false;

               try {
                  var4 = true;
                  if (!var6.hasNext()) {
                     var4 = false;
                     break;
                  }

                  DefaultStream var8 = (DefaultStream)((IntObjectMap.PrimitiveEntry)var6.next()).value();
                  if (var8.id() != 0) {
                     var8.close(var6);
                     var4 = false;
                  }
               } finally {
                  if (var4) {
                     this.activeStreams.decrementPendingIterations();
                  }
               }
            }

            this.activeStreams.decrementPendingIterations();
         } else {
            while(var6.hasNext()) {
               Http2Stream var7 = (Http2Stream)((IntObjectMap.PrimitiveEntry)var6.next()).value();
               if (var7.id() != 0) {
                  var7.close();
               }
            }
         }

         return this.closePromise;
      }
   }

   public Http2Stream connectionStream() {
      return this.connectionStream;
   }

   public Http2Stream forEachActiveStream(Http2StreamVisitor var1) throws Http2Exception {
      return this.activeStreams.forEachActiveStream(var1);
   }

   public void goAwayReceived(int var1, long var2, ByteBuf var4) {
      this.localEndpoint.lastStreamKnownByPeer(var1);

      for(int var5 = 0; var5 < this.listeners.size(); ++var5) {
         try {
            ((Http2Connection.Listener)this.listeners.get(var5)).onGoAwayReceived(var1, var2, var4);
         } catch (Throwable var10) {
            logger.error("Caught Throwable from listener onGoAwayReceived.", var10);
            continue;
         }
      }

      try {
         Http2StreamVisitor var11 = new Http2StreamVisitor(this, var1) {
            final DefaultHttp2Connection this$0;
            final int val$lastKnownStream;

            {
               this.this$0 = var1;
               this.val$lastKnownStream = var2;
            }

            public boolean visit(Http2Stream var1) {
               if (var1.id() > this.val$lastKnownStream && this.this$0.localEndpoint.isValidStreamId(var1.id())) {
                  var1.close();
               }

               return true;
            }
         };
         this.forEachActiveStream(var11);
      } catch (Http2Exception var9) {
         PlatformDependent.throwException(var9);
      }

   }

   public boolean goAwayReceived() {
      boolean var1;
      if (this.localEndpoint.lastStreamKnownByPeer >= 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void goAwaySent(int var1, long var2, ByteBuf var4) {
      this.remoteEndpoint.lastStreamKnownByPeer(var1);

      for(int var5 = 0; var5 < this.listeners.size(); ++var5) {
         try {
            ((Http2Connection.Listener)this.listeners.get(var5)).onGoAwaySent(var1, var2, var4);
         } catch (Throwable var10) {
            logger.error("Caught Throwable from listener onGoAwaySent.", var10);
            continue;
         }
      }

      try {
         Http2StreamVisitor var11 = new Http2StreamVisitor(this, var1) {
            final DefaultHttp2Connection this$0;
            final int val$lastKnownStream;

            {
               this.this$0 = var1;
               this.val$lastKnownStream = var2;
            }

            public boolean visit(Http2Stream var1) {
               if (var1.id() > this.val$lastKnownStream && this.this$0.remoteEndpoint.isValidStreamId(var1.id())) {
                  var1.close();
               }

               return true;
            }
         };
         this.forEachActiveStream(var11);
      } catch (Http2Exception var9) {
         PlatformDependent.throwException(var9);
      }

   }

   public boolean goAwaySent() {
      boolean var1;
      if (this.remoteEndpoint.lastStreamKnownByPeer >= 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   final boolean isClosed() {
      boolean var1;
      if (this.closePromise != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isServer() {
      return this.localEndpoint.isServer();
   }

   public Http2Connection.Endpoint<Http2LocalFlowController> local() {
      return this.localEndpoint;
   }

   public Http2Connection.PropertyKey newKey() {
      return this.propertyKeyRegistry.newKey();
   }

   void notifyClosed(Http2Stream var1) {
      for(int var2 = 0; var2 < this.listeners.size(); ++var2) {
         try {
            ((Http2Connection.Listener)this.listeners.get(var2)).onStreamClosed(var1);
         } catch (Throwable var5) {
            logger.error("Caught Throwable from listener onStreamClosed.", var5);
            continue;
         }
      }

   }

   void notifyHalfClosed(Http2Stream var1) {
      for(int var2 = 0; var2 < this.listeners.size(); ++var2) {
         try {
            ((Http2Connection.Listener)this.listeners.get(var2)).onStreamHalfClosed(var1);
         } catch (Throwable var5) {
            logger.error("Caught Throwable from listener onStreamHalfClosed.", var5);
            continue;
         }
      }

   }

   public int numActiveStreams() {
      return this.activeStreams.size();
   }

   public Http2Connection.Endpoint<Http2RemoteFlowController> remote() {
      return this.remoteEndpoint;
   }

   public void removeListener(Http2Connection.Listener var1) {
      this.listeners.remove(var1);
   }

   void removeStream(DefaultStream var1, Iterator<?> var2) {
      byte var4 = 0;
      boolean var3 = true;
      if (var2 == null) {
         if (this.streamMap.remove(var1.id()) == null) {
            var3 = false;
         }
      } else {
         var2.remove();
      }

      if (var3) {
         for(int var7 = var4; var7 < this.listeners.size(); ++var7) {
            try {
               ((Http2Connection.Listener)this.listeners.get(var7)).onStreamRemoved(var1);
            } catch (Throwable var6) {
               logger.error("Caught Throwable from listener onStreamRemoved.", var6);
               continue;
            }
         }

         if (this.closePromise != null && this.isStreamMapEmpty()) {
            this.closePromise.trySuccess((Object)null);
         }
      }

   }

   public Http2Stream stream(int var1) {
      return (Http2Stream)this.streamMap.get(var1);
   }

   public boolean streamMayHaveExisted(int var1) {
      boolean var2;
      if (!this.remoteEndpoint.mayHaveCreatedStream(var1) && !this.localEndpoint.mayHaveCreatedStream(var1)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   final DefaultPropertyKey verifyKey(Http2Connection.PropertyKey var1) {
      return ((DefaultPropertyKey)ObjectUtil.checkNotNull((DefaultPropertyKey)var1, "key")).verifyConnection(this);
   }

   private final class ActiveStreams {
      private final List<Http2Connection.Listener> listeners;
      private final Queue<Event> pendingEvents;
      private int pendingIterations;
      private final Set<Http2Stream> streams;
      final DefaultHttp2Connection this$0;

      public ActiveStreams(DefaultHttp2Connection var1, List var2) {
         this.this$0 = var1;
         this.pendingEvents = new ArrayDeque(4);
         this.streams = new LinkedHashSet();
         this.listeners = var2;
      }

      public void activate(DefaultStream var1) {
         if (this.allowModifications()) {
            this.addToActiveStreams(var1);
         } else {
            this.pendingEvents.add(new Event(this, var1) {
               final ActiveStreams this$1;
               final DefaultStream val$stream;

               {
                  this.this$1 = var1;
                  this.val$stream = var2;
               }

               public void process() {
                  this.this$1.addToActiveStreams(this.val$stream);
               }
            });
         }

      }

      void addToActiveStreams(DefaultStream var1) {
         if (this.streams.add(var1)) {
            DefaultEndpoint var3 = var1.createdBy();
            ++var3.numActiveStreams;

            for(int var2 = 0; var2 < this.listeners.size(); ++var2) {
               try {
                  ((Http2Connection.Listener)this.listeners.get(var2)).onStreamActive(var1);
               } catch (Throwable var5) {
                  DefaultHttp2Connection.logger.error("Caught Throwable from listener onStreamActive.", var5);
                  continue;
               }
            }
         }

      }

      boolean allowModifications() {
         boolean var1;
         if (this.pendingIterations == 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public void deactivate(DefaultStream var1, Iterator<?> var2) {
         if (!this.allowModifications() && var2 == null) {
            this.pendingEvents.add(new Event(this, var1, var2) {
               final ActiveStreams this$1;
               final Iterator val$itr;
               final DefaultStream val$stream;

               {
                  this.this$1 = var1;
                  this.val$stream = var2;
                  this.val$itr = var3;
               }

               public void process() {
                  this.this$1.removeFromActiveStreams(this.val$stream, this.val$itr);
               }
            });
         } else {
            this.removeFromActiveStreams(var1, var2);
         }

      }

      void decrementPendingIterations() {
         --this.pendingIterations;
         if (this.allowModifications()) {
            while(true) {
               Event var1 = (Event)this.pendingEvents.poll();
               if (var1 == null) {
                  break;
               }

               try {
                  var1.process();
               } catch (Throwable var3) {
                  DefaultHttp2Connection.logger.error("Caught Throwable while processing pending ActiveStreams$Event.", var3);
                  continue;
               }
            }
         }

      }

      public Http2Stream forEachActiveStream(Http2StreamVisitor var1) throws Http2Exception {
         this.incrementPendingIterations();

         label84: {
            Throwable var10000;
            label83: {
               boolean var10001;
               Iterator var3;
               try {
                  var3 = this.streams.iterator();
               } catch (Throwable var10) {
                  var10000 = var10;
                  var10001 = false;
                  break label83;
               }

               while(true) {
                  boolean var2;
                  Http2Stream var4;
                  try {
                     if (!var3.hasNext()) {
                        break label84;
                     }

                     var4 = (Http2Stream)var3.next();
                     var2 = var1.visit(var4);
                  } catch (Throwable var9) {
                     var10000 = var9;
                     var10001 = false;
                     break;
                  }

                  if (!var2) {
                     this.decrementPendingIterations();
                     return var4;
                  }
               }
            }

            Throwable var11 = var10000;
            this.decrementPendingIterations();
            throw var11;
         }

         this.decrementPendingIterations();
         return null;
      }

      void incrementPendingIterations() {
         ++this.pendingIterations;
      }

      void removeFromActiveStreams(DefaultStream var1, Iterator<?> var2) {
         if (this.streams.remove(var1)) {
            DefaultEndpoint var3 = var1.createdBy();
            --var3.numActiveStreams;
            this.this$0.notifyClosed(var1);
         }

         this.this$0.removeStream(var1, var2);
      }

      public int size() {
         return this.streams.size();
      }
   }

   private final class ConnectionStream extends DefaultStream {
      final DefaultHttp2Connection this$0;

      ConnectionStream(DefaultHttp2Connection var1) {
         super(var1, 0, Http2Stream.State.IDLE);
         this.this$0 = var1;
      }

      public Http2Stream close() {
         throw new UnsupportedOperationException();
      }

      public Http2Stream closeLocalSide() {
         throw new UnsupportedOperationException();
      }

      public Http2Stream closeRemoteSide() {
         throw new UnsupportedOperationException();
      }

      DefaultEndpoint<? extends Http2FlowController> createdBy() {
         return null;
      }

      public Http2Stream headersSent(boolean var1) {
         throw new UnsupportedOperationException();
      }

      public boolean isHeadersSent() {
         throw new UnsupportedOperationException();
      }

      public boolean isPushPromiseSent() {
         throw new UnsupportedOperationException();
      }

      public boolean isResetSent() {
         return false;
      }

      public Http2Stream open(boolean var1) {
         throw new UnsupportedOperationException();
      }

      public Http2Stream pushPromiseSent() {
         throw new UnsupportedOperationException();
      }

      public Http2Stream resetSent() {
         throw new UnsupportedOperationException();
      }
   }

   private final class DefaultEndpoint<F extends Http2FlowController> implements Http2Connection.Endpoint<F> {
      static final boolean $assertionsDisabled = false;
      private F flowController;
      private int lastStreamKnownByPeer;
      private int maxActiveStreams;
      private final int maxReservedStreams;
      private int maxStreams;
      private int nextReservationStreamId;
      private int nextStreamIdToCreate;
      int numActiveStreams;
      int numStreams;
      private boolean pushToAllowed;
      private final boolean server;
      final DefaultHttp2Connection this$0;

      DefaultEndpoint(DefaultHttp2Connection var1, boolean var2, int var3) {
         this.this$0 = var1;
         this.lastStreamKnownByPeer = -1;
         this.pushToAllowed = true;
         this.server = var2;
         if (var2) {
            this.nextStreamIdToCreate = 2;
            this.nextReservationStreamId = 0;
         } else {
            this.nextStreamIdToCreate = 1;
            this.nextReservationStreamId = 1;
         }

         this.pushToAllowed = true ^ var2;
         this.maxActiveStreams = Integer.MAX_VALUE;
         this.maxReservedStreams = ObjectUtil.checkPositiveOrZero(var3, "maxReservedStreams");
         this.updateMaxStreams();
      }

      private void addStream(DefaultStream var1) {
         this.this$0.streamMap.put(var1.id(), var1);

         for(int var2 = 0; var2 < this.this$0.listeners.size(); ++var2) {
            try {
               ((Http2Connection.Listener)this.this$0.listeners.get(var2)).onStreamAdded(var1);
            } catch (Throwable var5) {
               DefaultHttp2Connection.logger.error("Caught Throwable from listener onStreamAdded.", var5);
               continue;
            }
         }

      }

      private void checkNewStreamAllowed(int var1, Http2Stream.State var2) throws Http2Exception {
         if (this.this$0.goAwayReceived() && var1 > this.this$0.localEndpoint.lastStreamKnownByPeer()) {
            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Cannot create stream %d since this endpoint has received a GOAWAY frame with last stream id %d.", var1, this.this$0.localEndpoint.lastStreamKnownByPeer());
         } else if (!this.isValidStreamId(var1)) {
            if (var1 >= 0) {
               Http2Error var4 = Http2Error.PROTOCOL_ERROR;
               String var5;
               if (this.server) {
                  var5 = "server";
               } else {
                  var5 = "client";
               }

               throw Http2Exception.connectionError(var4, "Request stream %d is not correct for %s connection", var1, var5);
            } else {
               throw new Http2NoMoreStreamIdsException();
            }
         } else {
            int var3 = this.nextStreamIdToCreate;
            if (var1 >= var3) {
               if (var3 <= 0) {
                  throw Http2Exception.connectionError(Http2Error.REFUSED_STREAM, "Stream IDs are exhausted for this endpoint.");
               } else {
                  boolean var6;
                  if (var2 != Http2Stream.State.RESERVED_LOCAL && var2 != Http2Stream.State.RESERVED_REMOTE) {
                     var6 = false;
                  } else {
                     var6 = true;
                  }

                  if (!var6 && !this.canOpenStream() || var6 && this.numStreams >= this.maxStreams) {
                     throw Http2Exception.streamError(var1, Http2Error.REFUSED_STREAM, "Maximum active streams violated for this endpoint.");
                  } else if (this.this$0.isClosed()) {
                     throw Http2Exception.connectionError(Http2Error.INTERNAL_ERROR, "Attempted to create stream id %d after connection was closed", var1);
                  }
               }
            } else {
               throw Http2Exception.closedStreamError(Http2Error.PROTOCOL_ERROR, "Request stream %d is behind the next expected stream %d", var1, this.nextStreamIdToCreate);
            }
         }
      }

      private void incrementExpectedStreamId(int var1) {
         int var2 = this.nextReservationStreamId;
         if (var1 > var2 && var2 >= 0) {
            this.nextReservationStreamId = var1;
         }

         this.nextStreamIdToCreate = var1 + 2;
         ++this.numStreams;
      }

      private boolean isLocal() {
         boolean var1;
         if (this == this.this$0.localEndpoint) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      private void lastStreamKnownByPeer(int var1) {
         this.lastStreamKnownByPeer = var1;
      }

      private void updateMaxStreams() {
         this.maxStreams = (int)Math.min(2147483647L, (long)this.maxActiveStreams + (long)this.maxReservedStreams);
      }

      public void allowPushTo(boolean var1) {
         if (var1 && this.server) {
            throw new IllegalArgumentException("Servers do not allow push");
         } else {
            this.pushToAllowed = var1;
         }
      }

      public boolean allowPushTo() {
         return this.pushToAllowed;
      }

      public boolean canOpenStream() {
         boolean var1;
         if (this.numActiveStreams < this.maxActiveStreams) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public DefaultStream createStream(int var1, boolean var2) throws Http2Exception {
         Http2Stream.State var3 = DefaultHttp2Connection.activeState(var1, Http2Stream.State.IDLE, this.isLocal(), var2);
         this.checkNewStreamAllowed(var1, var3);
         DefaultStream var4 = this.this$0.new DefaultStream(this.this$0, var1, var3);
         this.incrementExpectedStreamId(var1);
         this.addStream(var4);
         var4.activate();
         return var4;
      }

      public boolean created(Http2Stream var1) {
         boolean var2;
         if (var1 instanceof DefaultStream && ((DefaultStream)var1).createdBy() == this) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public F flowController() {
         return this.flowController;
      }

      public void flowController(F var1) {
         this.flowController = (Http2FlowController)ObjectUtil.checkNotNull(var1, "flowController");
      }

      public int incrementAndGetNextStreamId() {
         int var2 = this.nextReservationStreamId;
         int var1 = var2;
         if (var2 >= 0) {
            var1 = var2 + 2;
            this.nextReservationStreamId = var1;
         }

         return var1;
      }

      public boolean isServer() {
         return this.server;
      }

      public boolean isValidStreamId(int var1) {
         boolean var4 = false;
         boolean var2 = var4;
         if (var1 > 0) {
            boolean var5 = this.server;
            boolean var3;
            if ((var1 & 1) == 0) {
               var3 = true;
            } else {
               var3 = false;
            }

            var2 = var4;
            if (var5 == var3) {
               var2 = true;
            }
         }

         return var2;
      }

      public int lastStreamCreated() {
         int var1 = this.nextStreamIdToCreate;
         if (var1 > 1) {
            var1 -= 2;
         } else {
            var1 = 0;
         }

         return var1;
      }

      public int lastStreamKnownByPeer() {
         return this.lastStreamKnownByPeer;
      }

      public int maxActiveStreams() {
         return this.maxActiveStreams;
      }

      public void maxActiveStreams(int var1) {
         this.maxActiveStreams = var1;
         this.updateMaxStreams();
      }

      public boolean mayHaveCreatedStream(int var1) {
         boolean var2;
         if (this.isValidStreamId(var1) && var1 <= this.lastStreamCreated()) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public int numActiveStreams() {
         return this.numActiveStreams;
      }

      public Http2Connection.Endpoint<? extends Http2FlowController> opposite() {
         DefaultEndpoint var1;
         if (this.isLocal()) {
            var1 = this.this$0.remoteEndpoint;
         } else {
            var1 = this.this$0.localEndpoint;
         }

         return var1;
      }

      public DefaultStream reservePushStream(int var1, Http2Stream var2) throws Http2Exception {
         if (var2 == null) {
            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Parent stream missing");
         } else {
            label27: {
               if (this.isLocal()) {
                  if (var2.state().localSideOpen()) {
                     break label27;
                  }
               } else if (var2.state().remoteSideOpen()) {
                  break label27;
               }

               throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Stream %d is not open for sending push promise", var2.id());
            }

            if (this.opposite().allowPushTo()) {
               Http2Stream.State var3;
               if (this.isLocal()) {
                  var3 = Http2Stream.State.RESERVED_LOCAL;
               } else {
                  var3 = Http2Stream.State.RESERVED_REMOTE;
               }

               this.checkNewStreamAllowed(var1, var3);
               DefaultStream var4 = this.this$0.new DefaultStream(this.this$0, var1, var3);
               this.incrementExpectedStreamId(var1);
               this.addStream(var4);
               return var4;
            } else {
               throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Server push not allowed to opposite endpoint");
            }
         }
      }
   }

   final class DefaultPropertyKey implements Http2Connection.PropertyKey {
      final int index;
      final DefaultHttp2Connection this$0;

      DefaultPropertyKey(DefaultHttp2Connection var1, int var2) {
         this.this$0 = var1;
         this.index = var2;
      }

      DefaultPropertyKey verifyConnection(Http2Connection var1) {
         if (var1 == this.this$0) {
            return this;
         } else {
            throw new IllegalArgumentException("Using a key that was not created by this connection");
         }
      }
   }

   private class DefaultStream implements Http2Stream {
      private static final byte META_STATE_RECV_HEADERS = 16;
      private static final byte META_STATE_RECV_TRAILERS = 32;
      private static final byte META_STATE_SENT_HEADERS = 2;
      private static final byte META_STATE_SENT_PUSHPROMISE = 8;
      private static final byte META_STATE_SENT_RST = 1;
      private static final byte META_STATE_SENT_TRAILERS = 4;
      private final int id;
      private byte metaState;
      private final PropertyMap properties;
      private Http2Stream.State state;
      final DefaultHttp2Connection this$0;

      DefaultStream(DefaultHttp2Connection var1, int var2, Http2Stream.State var3) {
         this.this$0 = var1;
         this.properties = new PropertyMap(this);
         this.id = var2;
         this.state = var3;
      }

      void activate() {
         this.this$0.activeStreams.activate(this);
      }

      public Http2Stream close() {
         return this.close((Iterator)null);
      }

      Http2Stream close(Iterator<?> var1) {
         if (this.state == Http2Stream.State.CLOSED) {
            return this;
         } else {
            this.state = Http2Stream.State.CLOSED;
            DefaultEndpoint var2 = this.createdBy();
            --var2.numStreams;
            this.this$0.activeStreams.deactivate(this, var1);
            return this;
         }
      }

      public Http2Stream closeLocalSide() {
         int var1 = null.$SwitchMap$io$netty$handler$codec$http2$Http2Stream$State[this.state.ordinal()];
         if (var1 != 4) {
            if (var1 != 5) {
               this.close();
            }
         } else {
            this.state = Http2Stream.State.HALF_CLOSED_LOCAL;
            this.this$0.notifyHalfClosed(this);
         }

         return this;
      }

      public Http2Stream closeRemoteSide() {
         int var1 = null.$SwitchMap$io$netty$handler$codec$http2$Http2Stream$State[this.state.ordinal()];
         if (var1 != 4) {
            if (var1 != 6) {
               this.close();
            }
         } else {
            this.state = Http2Stream.State.HALF_CLOSED_REMOTE;
            this.this$0.notifyHalfClosed(this);
         }

         return this;
      }

      DefaultEndpoint<? extends Http2FlowController> createdBy() {
         DefaultEndpoint var1;
         if (this.this$0.localEndpoint.isValidStreamId(this.id)) {
            var1 = this.this$0.localEndpoint;
         } else {
            var1 = this.this$0.remoteEndpoint;
         }

         return var1;
      }

      public final <V> V getProperty(Http2Connection.PropertyKey var1) {
         return this.properties.get(this.this$0.verifyKey(var1));
      }

      public Http2Stream headersReceived(boolean var1) {
         if (!var1) {
            byte var3 = this.metaState;
            byte var2;
            if (this.isHeadersReceived()) {
               var2 = 32;
            } else {
               var2 = 16;
            }

            this.metaState = (byte)(var3 | var2);
         }

         return this;
      }

      public Http2Stream headersSent(boolean var1) {
         if (!var1) {
            byte var3 = this.metaState;
            byte var2;
            if (this.isHeadersSent()) {
               var2 = 4;
            } else {
               var2 = 2;
            }

            this.metaState = (byte)(var3 | var2);
         }

         return this;
      }

      public final int id() {
         return this.id;
      }

      public boolean isHeadersReceived() {
         boolean var1;
         if ((this.metaState & 16) != 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean isHeadersSent() {
         boolean var1;
         if ((this.metaState & 2) != 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      final boolean isLocal() {
         return this.this$0.localEndpoint.isValidStreamId(this.id);
      }

      public boolean isPushPromiseSent() {
         boolean var1;
         if ((this.metaState & 8) != 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean isResetSent() {
         byte var1 = this.metaState;
         boolean var2 = true;
         if ((var1 & 1) == 0) {
            var2 = false;
         }

         return var2;
      }

      public boolean isTrailersReceived() {
         boolean var1;
         if ((this.metaState & 32) != 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean isTrailersSent() {
         boolean var1;
         if ((this.metaState & 4) != 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public Http2Stream open(boolean var1) throws Http2Exception {
         this.state = DefaultHttp2Connection.activeState(this.id, this.state, this.isLocal(), var1);
         if (this.createdBy().canOpenStream()) {
            this.activate();
            return this;
         } else {
            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Maximum active streams violated for this endpoint.");
         }
      }

      public Http2Stream pushPromiseSent() {
         this.metaState = (byte)(this.metaState | 8);
         return this;
      }

      public final <V> V removeProperty(Http2Connection.PropertyKey var1) {
         return this.properties.remove(this.this$0.verifyKey(var1));
      }

      public Http2Stream resetSent() {
         this.metaState = (byte)(this.metaState | 1);
         return this;
      }

      public final <V> V setProperty(Http2Connection.PropertyKey var1, V var2) {
         return this.properties.add(this.this$0.verifyKey(var1), var2);
      }

      public final Http2Stream.State state() {
         return this.state;
      }

      private class PropertyMap {
         final DefaultStream this$1;
         Object[] values;

         private PropertyMap(DefaultStream var1) {
            this.this$1 = var1;
            this.values = EmptyArrays.EMPTY_OBJECTS;
         }

         // $FF: synthetic method
         PropertyMap(DefaultStream var1, Object var2) {
            this(var1);
         }

         <V> V add(DefaultPropertyKey var1, V var2) {
            this.resizeIfNecessary(var1.index);
            Object var3 = this.values[var1.index];
            this.values[var1.index] = var2;
            return var3;
         }

         <V> V get(DefaultPropertyKey var1) {
            int var2 = var1.index;
            Object[] var3 = this.values;
            return var2 >= var3.length ? null : var3[var1.index];
         }

         <V> V remove(DefaultPropertyKey var1) {
            int var3 = var1.index;
            Object[] var5 = this.values;
            int var2 = var5.length;
            Object var4 = null;
            if (var3 < var2) {
               var4 = var5[var1.index];
               this.values[var1.index] = null;
            }

            return var4;
         }

         void resizeIfNecessary(int var1) {
            Object[] var2 = this.values;
            if (var1 >= var2.length) {
               this.values = Arrays.copyOf(var2, this.this$1.this$0.propertyKeyRegistry.size());
            }

         }
      }
   }

   interface Event {
      void process();
   }

   private final class PropertyKeyRegistry {
      final List<DefaultPropertyKey> keys;
      final DefaultHttp2Connection this$0;

      private PropertyKeyRegistry(DefaultHttp2Connection var1) {
         this.this$0 = var1;
         this.keys = new ArrayList(4);
      }

      // $FF: synthetic method
      PropertyKeyRegistry(DefaultHttp2Connection var1, Object var2) {
         this(var1);
      }

      DefaultPropertyKey newKey() {
         DefaultPropertyKey var1 = this.this$0.new DefaultPropertyKey(this.this$0, this.keys.size());
         this.keys.add(var1);
         return var1;
      }

      int size() {
         return this.keys.size();
      }
   }
}
