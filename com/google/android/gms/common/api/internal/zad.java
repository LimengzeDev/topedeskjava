package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

abstract class zad<T> extends zac {
   protected final TaskCompletionSource<T> zacn;

   public zad(int var1, TaskCompletionSource<T> var2) {
      super(var1);
      this.zacn = var2;
   }

   public void zaa(Status var1) {
      this.zacn.trySetException(new ApiException(var1));
   }

   public final void zaa(GoogleApiManager.zaa<?> var1) throws DeadObjectException {
      try {
         this.zad(var1);
      } catch (DeadObjectException var2) {
         this.zaa(zab.zab(var2));
         throw var2;
      } catch (RemoteException var3) {
         this.zaa(zab.zab(var3));
      } catch (RuntimeException var4) {
         this.zaa(var4);
      }
   }

   public void zaa(zaab var1, boolean var2) {
   }

   public void zaa(RuntimeException var1) {
      this.zacn.trySetException(var1);
   }

   protected abstract void zad(GoogleApiManager.zaa<?> var1) throws RemoteException;
}
