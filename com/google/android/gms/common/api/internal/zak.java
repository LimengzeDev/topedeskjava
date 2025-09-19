package com.google.android.gms.common.api.internal;

import androidx.collection.ArrayMap;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AvailabilityException;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public final class zak {
   private final ArrayMap<zai<?>, ConnectionResult> zaay = new ArrayMap();
   private final ArrayMap<zai<?>, String> zadb = new ArrayMap();
   private final TaskCompletionSource<Map<zai<?>, String>> zadc = new TaskCompletionSource();
   private int zadd;
   private boolean zade = false;

   public zak(Iterable<? extends GoogleApi<?>> var1) {
      Iterator var3 = var1.iterator();

      while(var3.hasNext()) {
         GoogleApi var2 = (GoogleApi)var3.next();
         this.zaay.put(var2.zak(), (Object)null);
      }

      this.zadd = this.zaay.keySet().size();
   }

   public final Task<Map<zai<?>, String>> getTask() {
      return this.zadc.getTask();
   }

   public final void zaa(zai<?> var1, ConnectionResult var2, String var3) {
      this.zaay.put(var1, var2);
      this.zadb.put(var1, var3);
      --this.zadd;
      if (!var2.isSuccess()) {
         this.zade = true;
      }

      if (this.zadd == 0) {
         if (this.zade) {
            AvailabilityException var4 = new AvailabilityException(this.zaay);
            this.zadc.setException(var4);
            return;
         }

         this.zadc.setResult(this.zadb);
      }

   }

   public final Set<zai<?>> zap() {
      return this.zaay.keySet();
   }
}
