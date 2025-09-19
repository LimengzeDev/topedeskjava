package io.netty.channel.unix;

import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.ThrowableUtil;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedChannelException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

public class FileDescriptor {
   private static final ClosedChannelException READ_ADDRESS_CLOSED_CHANNEL_EXCEPTION;
   private static final Errors.NativeIoException READ_ADDRESS_CONNECTION_RESET_EXCEPTION;
   private static final ClosedChannelException READ_CLOSED_CHANNEL_EXCEPTION;
   private static final Errors.NativeIoException READ_CONNECTION_RESET_EXCEPTION;
   private static final int STATE_ALL_MASK = 7;
   private static final int STATE_CLOSED_MASK = 1;
   private static final int STATE_INPUT_SHUTDOWN_MASK = 2;
   private static final int STATE_OUTPUT_SHUTDOWN_MASK = 4;
   private static final ClosedChannelException WRITEV_ADDRESSES_CLOSED_CHANNEL_EXCEPTION;
   private static final Errors.NativeIoException WRITEV_ADDRESSES_CONNECTION_RESET_EXCEPTION;
   private static final ClosedChannelException WRITEV_CLOSED_CHANNEL_EXCEPTION;
   private static final Errors.NativeIoException WRITEV_CONNECTION_RESET_EXCEPTION;
   private static final ClosedChannelException WRITE_ADDRESS_CLOSED_CHANNEL_EXCEPTION;
   private static final Errors.NativeIoException WRITE_ADDRESS_CONNECTION_RESET_EXCEPTION;
   private static final ClosedChannelException WRITE_CLOSED_CHANNEL_EXCEPTION;
   private static final Errors.NativeIoException WRITE_CONNECTION_RESET_EXCEPTION;
   private static final AtomicIntegerFieldUpdater<FileDescriptor> stateUpdater;
   final int fd;
   volatile int state;

   static {
      Class var0 = FileDescriptor.class;
      WRITE_CLOSED_CHANNEL_EXCEPTION = (ClosedChannelException)ThrowableUtil.unknownStackTrace(new ClosedChannelException(), var0, "write(..)");
      WRITE_ADDRESS_CLOSED_CHANNEL_EXCEPTION = (ClosedChannelException)ThrowableUtil.unknownStackTrace(new ClosedChannelException(), var0, "writeAddress(..)");
      WRITEV_CLOSED_CHANNEL_EXCEPTION = (ClosedChannelException)ThrowableUtil.unknownStackTrace(new ClosedChannelException(), var0, "writev(..)");
      WRITEV_ADDRESSES_CLOSED_CHANNEL_EXCEPTION = (ClosedChannelException)ThrowableUtil.unknownStackTrace(new ClosedChannelException(), var0, "writevAddresses(..)");
      READ_CLOSED_CHANNEL_EXCEPTION = (ClosedChannelException)ThrowableUtil.unknownStackTrace(new ClosedChannelException(), var0, "read(..)");
      READ_ADDRESS_CLOSED_CHANNEL_EXCEPTION = (ClosedChannelException)ThrowableUtil.unknownStackTrace(new ClosedChannelException(), var0, "readAddress(..)");
      WRITE_CONNECTION_RESET_EXCEPTION = (Errors.NativeIoException)ThrowableUtil.unknownStackTrace(Errors.newConnectionResetException("syscall:write", Errors.ERRNO_EPIPE_NEGATIVE), var0, "write(..)");
      WRITE_ADDRESS_CONNECTION_RESET_EXCEPTION = (Errors.NativeIoException)ThrowableUtil.unknownStackTrace(Errors.newConnectionResetException("syscall:write", Errors.ERRNO_EPIPE_NEGATIVE), var0, "writeAddress(..)");
      WRITEV_CONNECTION_RESET_EXCEPTION = (Errors.NativeIoException)ThrowableUtil.unknownStackTrace(Errors.newConnectionResetException("syscall:writev", Errors.ERRNO_EPIPE_NEGATIVE), var0, "writev(..)");
      WRITEV_ADDRESSES_CONNECTION_RESET_EXCEPTION = (Errors.NativeIoException)ThrowableUtil.unknownStackTrace(Errors.newConnectionResetException("syscall:writev", Errors.ERRNO_EPIPE_NEGATIVE), var0, "writeAddresses(..)");
      READ_CONNECTION_RESET_EXCEPTION = (Errors.NativeIoException)ThrowableUtil.unknownStackTrace(Errors.newConnectionResetException("syscall:read", Errors.ERRNO_ECONNRESET_NEGATIVE), var0, "read(..)");
      READ_ADDRESS_CONNECTION_RESET_EXCEPTION = (Errors.NativeIoException)ThrowableUtil.unknownStackTrace(Errors.newConnectionResetException("syscall:read", Errors.ERRNO_ECONNRESET_NEGATIVE), var0, "readAddress(..)");
      stateUpdater = AtomicIntegerFieldUpdater.newUpdater(var0, "state");
   }

   public FileDescriptor(int var1) {
      if (var1 >= 0) {
         this.fd = var1;
      } else {
         throw new IllegalArgumentException("fd must be >= 0");
      }
   }

   private static native int close(int var0);

   public static FileDescriptor from(File var0) throws IOException {
      return from(((File)ObjectUtil.checkNotNull(var0, "file")).getPath());
   }

   public static FileDescriptor from(String var0) throws IOException {
      ObjectUtil.checkNotNull(var0, "path");
      int var1 = open(var0);
      if (var1 >= 0) {
         return new FileDescriptor(var1);
      } else {
         throw Errors.newIOException("open", var1);
      }
   }

   static int inputShutdown(int var0) {
      return var0 | 2;
   }

   static boolean isClosed(int var0) {
      boolean var1 = true;
      if ((var0 & 1) == 0) {
         var1 = false;
      }

      return var1;
   }

   static boolean isInputShutdown(int var0) {
      boolean var1;
      if ((var0 & 2) != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   static boolean isOutputShutdown(int var0) {
      boolean var1;
      if ((var0 & 4) != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static native long newPipe();

   private static native int open(String var0);

   static int outputShutdown(int var0) {
      return var0 | 4;
   }

   public static FileDescriptor[] pipe() throws IOException {
      long var0 = newPipe();
      if (var0 >= 0L) {
         return new FileDescriptor[]{new FileDescriptor((int)(var0 >>> 32)), new FileDescriptor((int)var0)};
      } else {
         throw Errors.newIOException("newPipe", (int)var0);
      }
   }

   private static native int read(int var0, ByteBuffer var1, int var2, int var3);

   private static native int readAddress(int var0, long var1, int var3, int var4);

   private static native int write(int var0, ByteBuffer var1, int var2, int var3);

   private static native int writeAddress(int var0, long var1, int var3, int var4);

   private static native long writev(int var0, ByteBuffer[] var1, int var2, int var3, long var4);

   private static native long writevAddresses(int var0, long var1, int var3);

   final boolean casState(int var1, int var2) {
      return stateUpdater.compareAndSet(this, var1, var2);
   }

   public void close() throws IOException {
      int var1;
      do {
         var1 = this.state;
         if (isClosed(var1)) {
            return;
         }
      } while(!this.casState(var1, var1 | 7));

      var1 = close(this.fd);
      if (var1 < 0) {
         throw Errors.newIOException("close", var1);
      }
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof FileDescriptor)) {
         return false;
      } else {
         if (this.fd != ((FileDescriptor)var1).fd) {
            var2 = false;
         }

         return var2;
      }
   }

   public int hashCode() {
      return this.fd;
   }

   public final int intValue() {
      return this.fd;
   }

   public boolean isOpen() {
      return isClosed(this.state) ^ true;
   }

   public final int read(ByteBuffer var1, int var2, int var3) throws IOException {
      var2 = read(this.fd, var1, var2, var3);
      if (var2 > 0) {
         return var2;
      } else {
         return var2 == 0 ? -1 : Errors.ioResult("read", var2, READ_CONNECTION_RESET_EXCEPTION, READ_CLOSED_CHANNEL_EXCEPTION);
      }
   }

   public final int readAddress(long var1, int var3, int var4) throws IOException {
      var3 = readAddress(this.fd, var1, var3, var4);
      if (var3 > 0) {
         return var3;
      } else {
         return var3 == 0 ? -1 : Errors.ioResult("readAddress", var3, READ_ADDRESS_CONNECTION_RESET_EXCEPTION, READ_ADDRESS_CLOSED_CHANNEL_EXCEPTION);
      }
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("FileDescriptor{fd=");
      var1.append(this.fd);
      var1.append('}');
      return var1.toString();
   }

   public final int write(ByteBuffer var1, int var2, int var3) throws IOException {
      var2 = write(this.fd, var1, var2, var3);
      return var2 >= 0 ? var2 : Errors.ioResult("write", var2, WRITE_CONNECTION_RESET_EXCEPTION, WRITE_CLOSED_CHANNEL_EXCEPTION);
   }

   public final int writeAddress(long var1, int var3, int var4) throws IOException {
      var3 = writeAddress(this.fd, var1, var3, var4);
      return var3 >= 0 ? var3 : Errors.ioResult("writeAddress", var3, WRITE_ADDRESS_CONNECTION_RESET_EXCEPTION, WRITE_ADDRESS_CLOSED_CHANNEL_EXCEPTION);
   }

   public final long writev(ByteBuffer[] var1, int var2, int var3, long var4) throws IOException {
      var4 = writev(this.fd, var1, var2, Math.min(Limits.IOV_MAX, var3), var4);
      return var4 >= 0L ? var4 : (long)Errors.ioResult("writev", (int)var4, WRITEV_CONNECTION_RESET_EXCEPTION, WRITEV_CLOSED_CHANNEL_EXCEPTION);
   }

   public final long writevAddresses(long var1, int var3) throws IOException {
      var1 = writevAddresses(this.fd, var1, var3);
      return var1 >= 0L ? var1 : (long)Errors.ioResult("writevAddresses", (int)var1, WRITEV_ADDRESSES_CONNECTION_RESET_EXCEPTION, WRITEV_ADDRESSES_CLOSED_CHANNEL_EXCEPTION);
   }
}
