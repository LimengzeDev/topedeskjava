package io.netty.channel;

import java.net.SocketAddress;

public abstract class AbstractServerChannel extends AbstractChannel implements ServerChannel {
   private static final ChannelMetadata METADATA = new ChannelMetadata(false, 16);

   protected AbstractServerChannel() {
      super((Channel)null);
   }

   protected void doDisconnect() throws Exception {
      throw new UnsupportedOperationException();
   }

   protected void doWrite(ChannelOutboundBuffer var1) throws Exception {
      throw new UnsupportedOperationException();
   }

   protected final Object filterOutboundMessage(Object var1) {
      throw new UnsupportedOperationException();
   }

   public ChannelMetadata metadata() {
      return METADATA;
   }

   protected AbstractChannel.AbstractUnsafe newUnsafe() {
      return new DefaultServerUnsafe(this);
   }

   public SocketAddress remoteAddress() {
      return null;
   }

   protected SocketAddress remoteAddress0() {
      return null;
   }

   private final class DefaultServerUnsafe extends AbstractChannel.AbstractUnsafe {
      final AbstractServerChannel this$0;

      private DefaultServerUnsafe(AbstractServerChannel var1) {
         super();
         this.this$0 = var1;
      }

      // $FF: synthetic method
      DefaultServerUnsafe(AbstractServerChannel var1, Object var2) {
         this(var1);
      }

      public void connect(SocketAddress var1, SocketAddress var2, ChannelPromise var3) {
         this.safeSetFailure(var3, new UnsupportedOperationException());
      }
   }
}
