package com.google.android.gms.common;

import com.google.android.gms.common.api.internal.zai;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.util.Map;

final class zaa implements Continuation<Map<zai<?>, String>, Void> {
   zaa(GoogleApiAvailability var1) {
   }

   // $FF: synthetic method
   public final Object then(Task var1) throws Exception {
      var1.getResult();
      return null;
   }
}
