package androidx.room;

import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.lifecycle.LiveData;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

class RoomTrackingLiveData<T> extends LiveData<T> {
   final Callable<T> mComputeFunction;
   final AtomicBoolean mComputing = new AtomicBoolean(false);
   private final InvalidationLiveDataContainer mContainer;
   final RoomDatabase mDatabase;
   final boolean mInTransaction;
   final AtomicBoolean mInvalid = new AtomicBoolean(true);
   final Runnable mInvalidationRunnable = new Runnable(this) {
      final RoomTrackingLiveData this$0;

      {
         this.this$0 = var1;
      }

      public void run() {
         boolean var1 = this.this$0.hasActiveObservers();
         if (this.this$0.mInvalid.compareAndSet(false, true) && var1) {
            this.this$0.getQueryExecutor().execute(this.this$0.mRefreshRunnable);
         }

      }
   };
   final InvalidationTracker.Observer mObserver;
   final Runnable mRefreshRunnable = new Runnable(this) {
      final RoomTrackingLiveData this$0;

      {
         this.this$0 = var1;
      }

      public void run() {
         // $FF: Couldn't be decompiled
      }
   };
   final AtomicBoolean mRegisteredObserver = new AtomicBoolean(false);

   RoomTrackingLiveData(RoomDatabase var1, InvalidationLiveDataContainer var2, boolean var3, Callable<T> var4, String[] var5) {
      this.mDatabase = var1;
      this.mInTransaction = var3;
      this.mComputeFunction = var4;
      this.mContainer = var2;
      this.mObserver = new InvalidationTracker.Observer(this, var5) {
         final RoomTrackingLiveData this$0;

         {
            this.this$0 = var1;
         }

         public void onInvalidated(Set<String> var1) {
            ArchTaskExecutor.getInstance().executeOnMainThread(this.this$0.mInvalidationRunnable);
         }
      };
   }

   // $FF: synthetic method
   static void access$000(RoomTrackingLiveData var0, Object var1) {
      var0.postValue(var1);
   }

   Executor getQueryExecutor() {
      return this.mInTransaction ? this.mDatabase.getTransactionExecutor() : this.mDatabase.getQueryExecutor();
   }

   protected void onActive() {
      super.onActive();
      this.mContainer.onActive(this);
      this.getQueryExecutor().execute(this.mRefreshRunnable);
   }

   protected void onInactive() {
      super.onInactive();
      this.mContainer.onInactive(this);
   }
}
