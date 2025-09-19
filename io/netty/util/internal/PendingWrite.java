package io.netty.util.internal;

import io.netty.util.Recycler;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.concurrent.Promise;

public final class PendingWrite {
   private static final Recycler<PendingWrite> RECYCLER = new Recycler<PendingWrite>() {
      protected PendingWrite newObject(Recycler.Handle<PendingWrite> var1) {
         return new PendingWrite(var1);
      }
   };
   private final Recycler.Handle<PendingWrite> handle;
   private Object msg;
   private Promise<Void> promise;

   private PendingWrite(Recycler.Handle<PendingWrite> var1) {
      this.handle = var1;
   }

   // $FF: synthetic method
   PendingWrite(Recycler.Handle var1, Object var2) {
      this(var1);
   }

   public static PendingWrite newInstance(Object var0, Promise<Void> var1) {
      PendingWrite var2 = (PendingWrite)RECYCLER.get();
      var2.msg = var0;
      var2.promise = var1;
      return var2;
   }

   public boolean failAndRecycle(Throwable var1) {
      ReferenceCountUtil.release(this.msg);
      Promise var2 = this.promise;
      if (var2 != null) {
         var2.setFailure(var1);
      }

      return this.recycle();
   }

   public Object msg() {
      return this.msg;
   }

   public Promise<Void> promise() {
      return this.promise;
   }

   public boolean recycle() {
      this.msg = null;
      this.promise = null;
      this.handle.recycle(this);
      return true;
   }

   public Promise<Void> recycleAndGet() {
      Promise var1 = this.promise;
      this.recycle();
      return var1;
   }

   public boolean successAndRecycle() {
      Promise var1 = this.promise;
      if (var1 != null) {
         var1.setSuccess((Object)null);
      }

      return this.recycle();
   }
}
