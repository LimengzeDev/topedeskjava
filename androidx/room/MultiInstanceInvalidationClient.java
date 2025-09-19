package androidx.room;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

class MultiInstanceInvalidationClient {
   final Context mAppContext;
   final IMultiInstanceInvalidationCallback mCallback = new IMultiInstanceInvalidationCallback.Stub(this) {
      final MultiInstanceInvalidationClient this$0;

      {
         this.this$0 = var1;
      }

      public void onInvalidation(String[] var1) {
         this.this$0.mExecutor.execute(new Runnable(this, var1) {
            final <undefinedtype> this$1;
            final String[] val$tables;

            {
               this.this$1 = var1;
               this.val$tables = var2;
            }

            public void run() {
               this.this$1.this$0.mInvalidationTracker.notifyObserversByTableNames(this.val$tables);
            }
         });
      }
   };
   int mClientId;
   final Executor mExecutor;
   final InvalidationTracker mInvalidationTracker;
   final String mName;
   final InvalidationTracker.Observer mObserver;
   final Runnable mRemoveObserverRunnable;
   IMultiInstanceInvalidationService mService;
   final ServiceConnection mServiceConnection;
   final Runnable mSetUpRunnable;
   final AtomicBoolean mStopped = new AtomicBoolean(false);

   MultiInstanceInvalidationClient(Context var1, String var2, Intent var3, InvalidationTracker var4, Executor var5) {
      ServiceConnection var6 = new ServiceConnection(this) {
         final MultiInstanceInvalidationClient this$0;

         {
            this.this$0 = var1;
         }

         public void onServiceConnected(ComponentName var1, IBinder var2) {
            this.this$0.mService = IMultiInstanceInvalidationService.Stub.asInterface(var2);
            this.this$0.mExecutor.execute(this.this$0.mSetUpRunnable);
         }

         public void onServiceDisconnected(ComponentName var1) {
            this.this$0.mExecutor.execute(this.this$0.mRemoveObserverRunnable);
            this.this$0.mService = null;
         }
      };
      this.mServiceConnection = var6;
      this.mSetUpRunnable = new Runnable(this) {
         final MultiInstanceInvalidationClient this$0;

         {
            this.this$0 = var1;
         }

         public void run() {
            // $FF: Couldn't be decompiled
         }
      };
      this.mRemoveObserverRunnable = new Runnable(this) {
         final MultiInstanceInvalidationClient this$0;

         {
            this.this$0 = var1;
         }

         public void run() {
            this.this$0.mInvalidationTracker.removeObserver(this.this$0.mObserver);
         }
      };
      var1 = var1.getApplicationContext();
      this.mAppContext = var1;
      this.mName = var2;
      this.mInvalidationTracker = var4;
      this.mExecutor = var5;
      this.mObserver = new InvalidationTracker.Observer(this, (String[])var4.mTableIdLookup.keySet().toArray(new String[0])) {
         final MultiInstanceInvalidationClient this$0;

         {
            this.this$0 = var1;
         }

         boolean isRemote() {
            return true;
         }

         public void onInvalidated(Set<String> var1) {
            if (!this.this$0.mStopped.get()) {
               RemoteException var10000;
               label30: {
                  boolean var10001;
                  IMultiInstanceInvalidationService var2;
                  try {
                     var2 = this.this$0.mService;
                  } catch (RemoteException var4) {
                     var10000 = var4;
                     var10001 = false;
                     break label30;
                  }

                  if (var2 == null) {
                     return;
                  }

                  try {
                     var2.broadcastInvalidation(this.this$0.mClientId, (String[])var1.toArray(new String[0]));
                     return;
                  } catch (RemoteException var3) {
                     var10000 = var3;
                     var10001 = false;
                  }
               }

               RemoteException var5 = var10000;
               Log.w("ROOM", "Cannot broadcast invalidation", var5);
            }
         }
      };
      var1.bindService(var3, var6, 1);
   }

   void stop() {
      if (this.mStopped.compareAndSet(false, true)) {
         this.mInvalidationTracker.removeObserver(this.mObserver);

         label26: {
            RemoteException var10000;
            label32: {
               IMultiInstanceInvalidationService var1;
               boolean var10001;
               try {
                  var1 = this.mService;
               } catch (RemoteException var3) {
                  var10000 = var3;
                  var10001 = false;
                  break label32;
               }

               if (var1 == null) {
                  break label26;
               }

               try {
                  var1.unregisterCallback(this.mCallback, this.mClientId);
                  break label26;
               } catch (RemoteException var2) {
                  var10000 = var2;
                  var10001 = false;
               }
            }

            RemoteException var4 = var10000;
            Log.w("ROOM", "Cannot unregister multi-instance invalidation callback", var4);
         }

         this.mAppContext.unbindService(this.mServiceConnection);
      }

   }
}
