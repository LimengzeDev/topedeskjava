package io.sentry.clientreport;

import io.sentry.DataCategory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

final class AtomicClientReportStorage implements IClientReportStorage {
   private final Map<ClientReportKey, AtomicLong> lostEventCounts;

   public AtomicClientReportStorage() {
      ConcurrentHashMap var7 = new ConcurrentHashMap();
      DiscardReason[] var6 = DiscardReason.values();
      int var3 = var6.length;

      for(int var1 = 0; var1 < var3; ++var1) {
         DiscardReason var8 = var6[var1];
         DataCategory[] var5 = DataCategory.values();
         int var4 = var5.length;

         for(int var2 = 0; var2 < var4; ++var2) {
            DataCategory var9 = var5[var2];
            var7.put(new ClientReportKey(var8.getReason(), var9.getCategory()), new AtomicLong(0L));
         }
      }

      this.lostEventCounts = Collections.unmodifiableMap(var7);
   }

   public void addCount(ClientReportKey var1, Long var2) {
      AtomicLong var3 = (AtomicLong)this.lostEventCounts.get(var1);
      if (var3 != null) {
         var3.addAndGet(var2);
      }

   }

   public List<DiscardedEvent> resetCountsAndGet() {
      ArrayList var2 = new ArrayList();
      Iterator var3 = this.lostEventCounts.entrySet().iterator();

      while(var3.hasNext()) {
         Map.Entry var4 = (Map.Entry)var3.next();
         Long var1 = ((AtomicLong)var4.getValue()).getAndSet(0L);
         if (var1 > 0L) {
            var2.add(new DiscardedEvent(((ClientReportKey)var4.getKey()).getReason(), ((ClientReportKey)var4.getKey()).getCategory(), var1));
         }
      }

      return var2;
   }
}
