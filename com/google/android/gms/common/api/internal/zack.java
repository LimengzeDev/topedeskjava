package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.tasks.TaskCompletionSource;

final class zack extends TaskApiCall<A, ResultT> {
   private final TaskApiCall.Builder zakn;

   zack(TaskApiCall.Builder var1, Feature[] var2, boolean var3) {
      super(var2, var3, (zaci)null);
      this.zakn = var1;
   }

   protected final void doExecute(A var1, TaskCompletionSource<ResultT> var2) throws RemoteException {
      TaskApiCall.Builder.zaa(this.zakn).accept(var1, var2);
   }
}
