package com.bumptech.glide.load.engine;

import androidx.core.util.Pools;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.pool.FactoryPools;
import com.bumptech.glide.util.pool.StateVerifier;

final class LockedResource<Z> implements Resource<Z>, FactoryPools.Poolable {
   private static final Pools.Pool<LockedResource<?>> POOL = FactoryPools.threadSafe(20, new FactoryPools.Factory<LockedResource<?>>() {
      public LockedResource<?> create() {
         return new LockedResource();
      }
   });
   private boolean isLocked;
   private boolean isRecycled;
   private final StateVerifier stateVerifier = StateVerifier.newInstance();
   private Resource<Z> toWrap;

   private void init(Resource<Z> var1) {
      this.isRecycled = false;
      this.isLocked = true;
      this.toWrap = var1;
   }

   static <Z> LockedResource<Z> obtain(Resource<Z> var0) {
      LockedResource var1 = (LockedResource)Preconditions.checkNotNull((LockedResource)POOL.acquire());
      var1.init(var0);
      return var1;
   }

   private void release() {
      this.toWrap = null;
      POOL.release(this);
   }

   public Z get() {
      return this.toWrap.get();
   }

   public Class<Z> getResourceClass() {
      return this.toWrap.getResourceClass();
   }

   public int getSize() {
      return this.toWrap.getSize();
   }

   public StateVerifier getVerifier() {
      return this.stateVerifier;
   }

   public void recycle() {
      synchronized(this){}

      try {
         this.stateVerifier.throwIfRecycled();
         this.isRecycled = true;
         if (!this.isLocked) {
            this.toWrap.recycle();
            this.release();
         }
      } finally {
         ;
      }

   }

   void unlock() {
      synchronized(this){}

      try {
         this.stateVerifier.throwIfRecycled();
         if (!this.isLocked) {
            IllegalStateException var1 = new IllegalStateException("Already unlocked");
            throw var1;
         }

         this.isLocked = false;
         if (this.isRecycled) {
            this.recycle();
         }
      } finally {
         ;
      }

   }
}
