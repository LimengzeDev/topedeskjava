package io.netty.handler.codec.http2;

public interface Http2Stream {
   Http2Stream close();

   Http2Stream closeLocalSide();

   Http2Stream closeRemoteSide();

   <V> V getProperty(Http2Connection.PropertyKey var1);

   Http2Stream headersReceived(boolean var1);

   Http2Stream headersSent(boolean var1);

   int id();

   boolean isHeadersReceived();

   boolean isHeadersSent();

   boolean isPushPromiseSent();

   boolean isResetSent();

   boolean isTrailersReceived();

   boolean isTrailersSent();

   Http2Stream open(boolean var1) throws Http2Exception;

   Http2Stream pushPromiseSent();

   <V> V removeProperty(Http2Connection.PropertyKey var1);

   Http2Stream resetSent();

   <V> V setProperty(Http2Connection.PropertyKey var1, V var2);

   State state();

   public static enum State {
      private static final State[] $VALUES;
      CLOSED,
      HALF_CLOSED_LOCAL,
      HALF_CLOSED_REMOTE,
      IDLE,
      OPEN,
      RESERVED_LOCAL,
      RESERVED_REMOTE;

      private final boolean localSideOpen;
      private final boolean remoteSideOpen;

      static {
         State var2 = new State("IDLE", 0, false, false);
         IDLE = var2;
         State var6 = new State("RESERVED_LOCAL", 1, false, false);
         RESERVED_LOCAL = var6;
         State var0 = new State("RESERVED_REMOTE", 2, false, false);
         RESERVED_REMOTE = var0;
         State var5 = new State("OPEN", 3, true, true);
         OPEN = var5;
         State var1 = new State("HALF_CLOSED_LOCAL", 4, false, true);
         HALF_CLOSED_LOCAL = var1;
         State var4 = new State("HALF_CLOSED_REMOTE", 5, true, false);
         HALF_CLOSED_REMOTE = var4;
         State var3 = new State("CLOSED", 6, false, false);
         CLOSED = var3;
         $VALUES = new State[]{var2, var6, var0, var5, var1, var4, var3};
      }

      private State(boolean var3, boolean var4) {
         this.localSideOpen = var3;
         this.remoteSideOpen = var4;
      }

      public boolean localSideOpen() {
         return this.localSideOpen;
      }

      public boolean remoteSideOpen() {
         return this.remoteSideOpen;
      }
   }
}
