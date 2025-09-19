package io.netty.channel.epoll;

import io.netty.channel.unix.Errors;
import io.netty.channel.unix.FileDescriptor;
import io.netty.channel.unix.Socket;
import io.netty.util.internal.NativeLibraryLoader;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.ThrowableUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.IOException;
import java.nio.channels.ClosedChannelException;
import java.util.Locale;

public final class Native {
   public static final int EPOLLERR;
   public static final int EPOLLET;
   public static final int EPOLLIN;
   public static final int EPOLLOUT;
   public static final int EPOLLRDHUP;
   public static final boolean IS_SUPPORTING_SENDMMSG;
   public static final boolean IS_SUPPORTING_TCP_FASTOPEN;
   public static final String KERNEL_VERSION;
   private static final ClosedChannelException SENDMMSG_CLOSED_CHANNEL_EXCEPTION;
   private static final Errors.NativeIoException SENDMMSG_CONNECTION_RESET_EXCEPTION;
   private static final ClosedChannelException SPLICE_CLOSED_CHANNEL_EXCEPTION;
   private static final Errors.NativeIoException SPLICE_CONNECTION_RESET_EXCEPTION;
   public static final int TCP_MD5SIG_MAXKEYLEN;
   private static final InternalLogger logger;

   static {
      Class var1 = Native.class;
      logger = InternalLoggerFactory.getInstance(var1);

      try {
         offsetofEpollData();
      } catch (UnsatisfiedLinkError var2) {
         loadNativeLibrary();
      }

      Socket.initialize();
      EPOLLIN = NativeStaticallyReferencedJniMethods.epollin();
      EPOLLOUT = NativeStaticallyReferencedJniMethods.epollout();
      EPOLLRDHUP = NativeStaticallyReferencedJniMethods.epollrdhup();
      EPOLLET = NativeStaticallyReferencedJniMethods.epollet();
      EPOLLERR = NativeStaticallyReferencedJniMethods.epollerr();
      IS_SUPPORTING_SENDMMSG = NativeStaticallyReferencedJniMethods.isSupportingSendmmsg();
      IS_SUPPORTING_TCP_FASTOPEN = NativeStaticallyReferencedJniMethods.isSupportingTcpFastopen();
      TCP_MD5SIG_MAXKEYLEN = NativeStaticallyReferencedJniMethods.tcpMd5SigMaxKeyLen();
      KERNEL_VERSION = NativeStaticallyReferencedJniMethods.kernelVersion();
      SENDMMSG_CLOSED_CHANNEL_EXCEPTION = (ClosedChannelException)ThrowableUtil.unknownStackTrace(new ClosedChannelException(), var1, "sendmmsg(...)");
      SPLICE_CLOSED_CHANNEL_EXCEPTION = (ClosedChannelException)ThrowableUtil.unknownStackTrace(new ClosedChannelException(), var1, "splice(...)");
      SENDMMSG_CONNECTION_RESET_EXCEPTION = Errors.newConnectionResetException("syscall:sendmmsg(...)", Errors.ERRNO_EPIPE_NEGATIVE);
      SPLICE_CONNECTION_RESET_EXCEPTION = Errors.newConnectionResetException("syscall:splice(...)", Errors.ERRNO_EPIPE_NEGATIVE);
   }

   private Native() {
   }

   private static native int epollCreate();

   public static void epollCtlAdd(int var0, int var1, int var2) throws IOException {
      var0 = epollCtlAdd0(var0, var1, var2);
      if (var0 < 0) {
         throw Errors.newIOException("epoll_ctl", var0);
      }
   }

   private static native int epollCtlAdd0(int var0, int var1, int var2);

   public static void epollCtlDel(int var0, int var1) throws IOException {
      var0 = epollCtlDel0(var0, var1);
      if (var0 < 0) {
         throw Errors.newIOException("epoll_ctl", var0);
      }
   }

   private static native int epollCtlDel0(int var0, int var1);

   public static void epollCtlMod(int var0, int var1, int var2) throws IOException {
      var0 = epollCtlMod0(var0, var1, var2);
      if (var0 < 0) {
         throw Errors.newIOException("epoll_ctl", var0);
      }
   }

   private static native int epollCtlMod0(int var0, int var1, int var2);

   public static int epollWait(FileDescriptor var0, EpollEventArray var1, FileDescriptor var2, int var3, int var4) throws IOException {
      var3 = epollWait0(var0.intValue(), var1.memoryAddress(), var1.length(), var2.intValue(), var3, var4);
      if (var3 >= 0) {
         return var3;
      } else {
         throw Errors.newIOException("epoll_wait", var3);
      }
   }

   private static native int epollWait0(int var0, long var1, int var3, int var4, int var5, int var6);

   private static native int eventFd();

   public static native void eventFdRead(int var0);

   public static native void eventFdWrite(int var0, long var1);

   private static void loadNativeLibrary() {
      if (SystemPropertyUtil.get("os.name").toLowerCase(Locale.UK).trim().startsWith("linux")) {
         StringBuilder var0 = new StringBuilder();
         var0.append("netty_transport_native_epoll");
         var0.append('_');
         var0.append(PlatformDependent.normalizedArch());
         String var1 = var0.toString();
         ClassLoader var2 = PlatformDependent.getClassLoader(Native.class);

         try {
            NativeLibraryLoader.load(var1, var2);
         } catch (UnsatisfiedLinkError var4) {
            UnsatisfiedLinkError var5 = var4;

            try {
               NativeLibraryLoader.load("netty_transport_native_epoll", var2);
               logger.debug("Failed to load {}", var1, var5);
            } catch (UnsatisfiedLinkError var3) {
               ThrowableUtil.addSuppressed(var4, (Throwable)var3);
               throw var4;
            }
         }

      } else {
         throw new IllegalStateException("Only supported on Linux");
      }
   }

   public static FileDescriptor newEpollCreate() {
      return new FileDescriptor(epollCreate());
   }

   public static FileDescriptor newEventFd() {
      return new FileDescriptor(eventFd());
   }

   public static FileDescriptor newTimerFd() {
      return new FileDescriptor(timerFd());
   }

   public static native int offsetofEpollData();

   public static int sendmmsg(int var0, NativeDatagramPacketArray.NativeDatagramPacket[] var1, int var2, int var3) throws IOException {
      var0 = sendmmsg0(var0, var1, var2, var3);
      return var0 >= 0 ? var0 : Errors.ioResult("sendmmsg", var0, SENDMMSG_CONNECTION_RESET_EXCEPTION, SENDMMSG_CLOSED_CHANNEL_EXCEPTION);
   }

   private static native int sendmmsg0(int var0, NativeDatagramPacketArray.NativeDatagramPacket[] var1, int var2, int var3);

   public static native int sizeofEpollEvent();

   public static int splice(int var0, long var1, int var3, long var4, long var6) throws IOException {
      var0 = splice0(var0, var1, var3, var4, var6);
      return var0 >= 0 ? var0 : Errors.ioResult("splice", var0, SPLICE_CONNECTION_RESET_EXCEPTION, SPLICE_CLOSED_CHANNEL_EXCEPTION);
   }

   private static native int splice0(int var0, long var1, int var3, long var4, long var6);

   private static native int timerFd();

   static native void timerFdRead(int var0);
}
