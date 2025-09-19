package com.google.android.gms.tasks;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

final class zzw implements Continuation<Void, List<TResult>> {
   private final Collection zzae;

   zzw(Collection var1) {
      this.zzae = var1;
   }

   // $FF: synthetic method
   public final Object then(Task var1) throws Exception {
      if (this.zzae.size() == 0) {
         return Collections.emptyList();
      } else {
         ArrayList var2 = new ArrayList();
         Iterator var3 = this.zzae.iterator();

         while(var3.hasNext()) {
            var2.add(((Task)var3.next()).getResult());
         }

         return var2;
      }
   }
}
