package io.netty.channel.kqueue;

import io.netty.channel.DefaultFileRegion;
import io.netty.channel.unix.Errors;
import io.netty.channel.unix.PeerCredentials;
import io.netty.channel.unix.Socket;
import io.netty.util.internal.ThrowableUtil;
import java.io.IOException;
import java.nio.channels.ClosedChannelException;

final class BsdSocket extends Socket {
   private static final int APPLE_SND_LOW_AT_MAX = 131072;
   static final int BSD_SND_LOW_AT_MAX = Math.min(131072, 32768);
   private static final int FREEBSD_SND_LOW_AT_MAX = 32768;
   private static final ClosedChannelException SENDFILE_CLOSED_CHANNEL_EXCEPTION = (ClosedChannelException)ThrowableUtil.unknownStackTrace(new ClosedChannelException(), Native.class, "sendfile(..)");
   private static final Errors.NativeIoException SENDFILE_CONNECTION_RESET_EXCEPTION;

   static {
      SENDFILE_CONNECTION_RESET_EXCEPTION = Errors.newConnectionResetException("syscall:sendfile", Errors.ERRNO_EPIPE_NEGATIVE);
   }

   BsdSocket(int var1) {
      super(var1);
   }

   private static native String[] getAcceptFilter(int var0) throws IOException;

   private static native PeerCredentials getPeerCredentials(int var0) throws IOException;

   private static native int getSndLowAt(int var0) throws IOException;

   private static native int getTcpNoPush(int var0) throws IOException;

   public static BsdSocket newSocketDgram() {
      return new BsdSocket(newSocketDgram0());
   }

   public static BsdSocket newSocketDomain() {
      return new BsdSocket(newSocketDomain0());
   }

   public static BsdSocket newSocketStream() {
      return new BsdSocket(newSocketStream0());
   }

   private static native long sendFile(int var0, DefaultFileRegion var1, long var2, long var4, long var6) throws IOException;

   private static native void setAcceptFilter(int var0, String var1, String var2) throws IOException;

   private static native void setSndLowAt(int var0, int var1) throws IOException;

   private static native void setTcpNoPush(int var0, int var1) throws IOException;

   AcceptFilter getAcceptFilter() throws IOException {
      String[] var1 = getAcceptFilter(this.intValue());
      AcceptFilter var2;
      if (var1 == null) {
         var2 = AcceptFilter.PLATFORM_UNSUPPORTED;
      } else {
         var2 = new AcceptFilter(var1[0], var1[1]);
      }

      return var2;
   }

   PeerCredentials getPeerCredentials() throws IOException {
      return getPeerCredentials(this.intValue());
   }

   int getSndLowAt() throws IOException {
      return getSndLowAt(this.intValue());
   }

   boolean isTcpNoPush() throws IOException {
      boolean var1;
      if (getTcpNoPush(this.intValue()) != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   long sendFile(DefaultFileRegion var1, long var2, long var4, long var6) throws IOException {
      var1.open();
      var2 = sendFile(this.intValue(), var1, var2, var4, var6);
      return var2 >= 0L ? var2 : (long)Errors.ioResult("sendfile", (int)var2, SENDFILE_CONNECTION_RESET_EXCEPTION, SENDFILE_CLOSED_CHANNEL_EXCEPTION);
   }

   void setAcceptFilter(AcceptFilter var1) throws IOException {
      setAcceptFilter(this.intValue(), var1.filterName(), var1.filterArgs());
   }

   void setSndLowAt(int var1) throws IOException {
      setSndLowAt(this.intValue(), var1);
   }

   void setTcpNoPush(boolean var1) throws IOException {
      setTcpNoPush(this.intValue(), var1);
   }
}
