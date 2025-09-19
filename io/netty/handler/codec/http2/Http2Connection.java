package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.Promise;

public interface Http2Connection {
   void addListener(Listener var1);

   Future<Void> close(Promise<Void> var1);

   Http2Stream connectionStream();

   Http2Stream forEachActiveStream(Http2StreamVisitor var1) throws Http2Exception;

   void goAwayReceived(int var1, long var2, ByteBuf var4);

   boolean goAwayReceived();

   void goAwaySent(int var1, long var2, ByteBuf var4);

   boolean goAwaySent();

   boolean isServer();

   Endpoint<Http2LocalFlowController> local();

   PropertyKey newKey();

   int numActiveStreams();

   Endpoint<Http2RemoteFlowController> remote();

   void removeListener(Listener var1);

   Http2Stream stream(int var1);

   boolean streamMayHaveExisted(int var1);

   public interface Endpoint<F extends Http2FlowController> {
      void allowPushTo(boolean var1);

      boolean allowPushTo();

      boolean canOpenStream();

      Http2Stream createStream(int var1, boolean var2) throws Http2Exception;

      boolean created(Http2Stream var1);

      F flowController();

      void flowController(F var1);

      int incrementAndGetNextStreamId();

      boolean isServer();

      boolean isValidStreamId(int var1);

      int lastStreamCreated();

      int lastStreamKnownByPeer();

      int maxActiveStreams();

      void maxActiveStreams(int var1);

      boolean mayHaveCreatedStream(int var1);

      int numActiveStreams();

      Endpoint<? extends Http2FlowController> opposite();

      Http2Stream reservePushStream(int var1, Http2Stream var2) throws Http2Exception;
   }

   public interface Listener {
      void onGoAwayReceived(int var1, long var2, ByteBuf var4);

      void onGoAwaySent(int var1, long var2, ByteBuf var4);

      void onStreamActive(Http2Stream var1);

      void onStreamAdded(Http2Stream var1);

      void onStreamClosed(Http2Stream var1);

      void onStreamHalfClosed(Http2Stream var1);

      void onStreamRemoved(Http2Stream var1);
   }

   public interface PropertyKey {
   }
}
