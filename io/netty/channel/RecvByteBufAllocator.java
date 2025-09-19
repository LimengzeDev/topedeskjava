package io.netty.channel;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.util.UncheckedBooleanSupplier;
import io.netty.util.internal.ObjectUtil;

public interface RecvByteBufAllocator {
   Handle newHandle();

   public static class DelegatingHandle implements Handle {
      private final Handle delegate;

      public DelegatingHandle(Handle var1) {
         this.delegate = (Handle)ObjectUtil.checkNotNull(var1, "delegate");
      }

      public ByteBuf allocate(ByteBufAllocator var1) {
         return this.delegate.allocate(var1);
      }

      public int attemptedBytesRead() {
         return this.delegate.attemptedBytesRead();
      }

      public void attemptedBytesRead(int var1) {
         this.delegate.attemptedBytesRead(var1);
      }

      public boolean continueReading() {
         return this.delegate.continueReading();
      }

      protected final Handle delegate() {
         return this.delegate;
      }

      public int guess() {
         return this.delegate.guess();
      }

      public void incMessagesRead(int var1) {
         this.delegate.incMessagesRead(var1);
      }

      public int lastBytesRead() {
         return this.delegate.lastBytesRead();
      }

      public void lastBytesRead(int var1) {
         this.delegate.lastBytesRead(var1);
      }

      public void readComplete() {
         this.delegate.readComplete();
      }

      public void reset(ChannelConfig var1) {
         this.delegate.reset(var1);
      }
   }

   public interface ExtendedHandle extends Handle {
      boolean continueReading(UncheckedBooleanSupplier var1);
   }

   @Deprecated
   public interface Handle {
      ByteBuf allocate(ByteBufAllocator var1);

      int attemptedBytesRead();

      void attemptedBytesRead(int var1);

      boolean continueReading();

      int guess();

      void incMessagesRead(int var1);

      int lastBytesRead();

      void lastBytesRead(int var1);

      void readComplete();

      void reset(ChannelConfig var1);
   }
}
