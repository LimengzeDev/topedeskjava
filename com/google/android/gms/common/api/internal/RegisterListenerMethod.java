package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.tasks.TaskCompletionSource;

public abstract class RegisterListenerMethod<A extends Api.AnyClient, L> {
   private final ListenerHolder<L> zaju;
   private final Feature[] zajv;
   private final boolean zajw;

   protected RegisterListenerMethod(ListenerHolder<L> var1) {
      this.zaju = var1;
      this.zajv = null;
      this.zajw = false;
   }

   protected RegisterListenerMethod(ListenerHolder<L> var1, Feature[] var2, boolean var3) {
      this.zaju = var1;
      this.zajv = var2;
      this.zajw = var3;
   }

   public void clearListener() {
      this.zaju.clear();
   }

   public ListenerHolder.ListenerKey<L> getListenerKey() {
      return this.zaju.getListenerKey();
   }

   public Feature[] getRequiredFeatures() {
      return this.zajv;
   }

   protected abstract void registerListener(A var1, TaskCompletionSource<Void> var2) throws RemoteException;

   public final boolean shouldAutoResolveMissingFeatures() {
      return this.zajw;
   }
}
