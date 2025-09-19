package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

public final class zag<ResultT> extends zac {
   private final TaskCompletionSource<ResultT> zacn;
   private final TaskApiCall<Api.AnyClient, ResultT> zacr;
   private final StatusExceptionMapper zacs;

   public zag(int var1, TaskApiCall<Api.AnyClient, ResultT> var2, TaskCompletionSource<ResultT> var3, StatusExceptionMapper var4) {
      super(var1);
      this.zacn = var3;
      this.zacr = var2;
      this.zacs = var4;
   }

   public final void zaa(Status var1) {
      this.zacn.trySetException(this.zacs.getException(var1));
   }

   public final void zaa(GoogleApiManager.zaa<?> var1) throws DeadObjectException {
      try {
         this.zacr.doExecute(var1.zaab(), this.zacn);
      } catch (DeadObjectException var2) {
         throw var2;
      } catch (RemoteException var3) {
         this.zaa(zab.zab(var3));
      } catch (RuntimeException var4) {
         this.zaa(var4);
      }
   }

   public final void zaa(zaab var1, boolean var2) {
      var1.zaa(this.zacn, var2);
   }

   public final void zaa(RuntimeException var1) {
      this.zacn.trySetException(var1);
   }

   public final Feature[] zab(GoogleApiManager.zaa<?> var1) {
      return this.zacr.zabt();
   }

   public final boolean zac(GoogleApiManager.zaa<?> var1) {
      return this.zacr.shouldAutoResolveMissingFeatures();
   }
}
