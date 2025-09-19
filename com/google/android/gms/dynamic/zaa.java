package com.google.android.gms.dynamic;

import android.os.Bundle;
import java.util.Iterator;

final class zaa implements OnDelegateCreatedListener<T> {
   private final DeferredLifecycleHelper zarj;

   zaa(DeferredLifecycleHelper var1) {
      this.zarj = var1;
   }

   public final void onDelegateCreated(T var1) {
      DeferredLifecycleHelper.zaa(this.zarj, var1);
      Iterator var2 = DeferredLifecycleHelper.zaa(this.zarj).iterator();

      while(var2.hasNext()) {
         ((DeferredLifecycleHelper.zaa)var2.next()).zaa(DeferredLifecycleHelper.zab(this.zarj));
      }

      DeferredLifecycleHelper.zaa(this.zarj).clear();
      DeferredLifecycleHelper.zaa((DeferredLifecycleHelper)this.zarj, (Bundle)null);
   }
}
