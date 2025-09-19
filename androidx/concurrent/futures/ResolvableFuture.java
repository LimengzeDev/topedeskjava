package androidx.concurrent.futures;

import com.google.common.util.concurrent.ListenableFuture;

public final class ResolvableFuture<V> extends AbstractResolvableFuture<V> {
   private ResolvableFuture() {
   }

   public static <V> ResolvableFuture<V> create() {
      return new ResolvableFuture();
   }

   public boolean set(V var1) {
      return super.set(var1);
   }

   public boolean setException(Throwable var1) {
      return super.setException(var1);
   }

   public boolean setFuture(ListenableFuture<? extends V> var1) {
      return super.setFuture(var1);
   }
}
