package com.google.android.gms.tasks;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

final class zzx implements Continuation<Void, Task<List<Task<?>>>> {
   private final Collection zzae;

   zzx(Collection var1) {
      this.zzae = var1;
   }

   // $FF: synthetic method
   public final Object then(Task var1) throws Exception {
      ArrayList var2 = new ArrayList();
      var2.addAll(this.zzae);
      return Tasks.forResult(var2);
   }
}
