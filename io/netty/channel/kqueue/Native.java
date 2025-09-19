package io.netty.channel.kqueue;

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
import java.util.Locale;

final class Native {
   static final short EVFILT_READ;
   static final short EVFILT_SOCK;
   static final short EVFILT_USER;
   static final short EVFILT_WRITE;
   static final short EV_ADD;
   static final short EV_ADD_CLEAR_ENABLE;
   static final short EV_CLEAR;
   static final short EV_DELETE;
   static final short EV_DELETE_DISABLE;
   static final short EV_DISABLE;
   static final short EV_ENABLE;
   static final short EV_EOF;
   static final short EV_ERROR;
   static final int NOTE_CONNRESET;
   static final int NOTE_DISCONNECTED;
   static final int NOTE_RDHUP;
   static final int NOTE_READCLOSED;
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(Native.class);

   static {
      try {
         sizeofKEvent();
      } catch (UnsatisfiedLinkError var9) {
         loadNativeLibrary();
      }

      Socket.initialize();
      short var1 = KQueueStaticallyReferencedJniMethods.evAdd();
      EV_ADD = var1;
      short var4 = KQueueStaticallyReferencedJniMethods.evEnable();
      EV_ENABLE = var4;
      short var2 = KQueueStaticallyReferencedJniMethods.evDisable();
      EV_DISABLE = var2;
      short var3 = KQueueStaticallyReferencedJniMethods.evDelete();
      EV_DELETE = var3;
      short var0 = KQueueStaticallyReferencedJniMethods.evClear();
      EV_CLEAR = var0;
      EV_ERROR = KQueueStaticallyReferencedJniMethods.evError();
      EV_EOF = KQueueStaticallyReferencedJniMethods.evEOF();
      short var5 = KQueueStaticallyReferencedJniMethods.noteReadClosed();
      NOTE_READCLOSED = var5;
      short var7 = KQueueStaticallyReferencedJniMethods.noteConnReset();
      NOTE_CONNRESET = var7;
      short var6 = KQueueStaticallyReferencedJniMethods.noteDisconnected();
      NOTE_DISCONNECTED = var6;
      NOTE_RDHUP = var5 | var7 | var6;
      EV_ADD_CLEAR_ENABLE = (short)(var1 | var0 | var4);
      EV_DELETE_DISABLE = (short)(var3 | var2);
      EVFILT_READ = KQueueStaticallyReferencedJniMethods.evfiltRead();
      EVFILT_WRITE = KQueueStaticallyReferencedJniMethods.evfiltWrite();
      EVFILT_USER = KQueueStaticallyReferencedJniMethods.evfiltUser();
      EVFILT_SOCK = KQueueStaticallyReferencedJniMethods.evfiltSock();
   }

   private Native() {
   }

   static native int keventAddUserEvent(int var0, int var1);

   static native int keventTriggerUserEvent(int var0, int var1);

   private static native int keventWait(int var0, long var1, int var3, long var4, int var6, int var7, int var8);

   static int keventWait(int var0, KQueueEventArray var1, KQueueEventArray var2, int var3, int var4) throws IOException {
      var0 = keventWait(var0, var1.memoryAddress(), var1.size(), var2.memoryAddress(), var2.capacity(), var3, var4);
      if (var0 >= 0) {
         return var0;
      } else {
         throw Errors.newIOException("kevent", var0);
      }
   }

   private static native int kqueueCreate();

   private static void loadNativeLibrary() {
      String var0 = SystemPropertyUtil.get("os.name").toLowerCase(Locale.UK).trim();
      if (!var0.startsWith("mac") && !var0.contains("bsd") && !var0.startsWith("darwin")) {
         throw new IllegalStateException("Only supported on BSD");
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append("netty_transport_native_kqueue");
         var5.append('_');
         var5.append(PlatformDependent.normalizedArch());
         String var1 = var5.toString();
         ClassLoader var2 = PlatformDependent.getClassLoader(Native.class);

         try {
            NativeLibraryLoader.load(var1, var2);
         } catch (UnsatisfiedLinkError var4) {
            UnsatisfiedLinkError var6 = var4;

            try {
               NativeLibraryLoader.load("netty_transport_native_kqueue", var2);
               logger.debug("Failed to load {}", var1, var6);
            } catch (UnsatisfiedLinkError var3) {
               ThrowableUtil.addSuppressed(var4, (Throwable)var3);
               throw var4;
            }
         }

      }
   }

   static FileDescriptor newKQueue() {
      return new FileDescriptor(kqueueCreate());
   }

   static native int offsetofKEventFFlags();

   static native int offsetofKEventFilter();

   static native int offsetofKEventFlags();

   static native int offsetofKEventIdent();

   static native int offsetofKeventData();

   static native int sizeofKEvent();
}
