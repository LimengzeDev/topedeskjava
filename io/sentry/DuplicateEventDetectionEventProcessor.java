package io.sentry;

import io.sentry.protocol.SentryTransaction;
import io.sentry.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

public final class DuplicateEventDetectionEventProcessor implements EventProcessor {
   private final Map<Throwable, Object> capturedObjects = Collections.synchronizedMap(new WeakHashMap());
   private final SentryOptions options;

   public DuplicateEventDetectionEventProcessor(SentryOptions var1) {
      this.options = (SentryOptions)Objects.requireNonNull(var1, "options are required");
   }

   private static List<Throwable> allCauses(Throwable var0) {
      ArrayList var1;
      for(var1 = new ArrayList(); var0.getCause() != null; var0 = var0.getCause()) {
         var1.add(var0.getCause());
      }

      return var1;
   }

   private static <T> boolean containsAnyKey(Map<T, Object> var0, List<T> var1) {
      Iterator var2 = var1.iterator();

      do {
         if (!var2.hasNext()) {
            return false;
         }
      } while(!var0.containsKey(var2.next()));

      return true;
   }

   public SentryEvent process(SentryEvent var1, Hint var2) {
      if (this.options.isEnableDeduplication()) {
         Throwable var3 = var1.getThrowable();
         if (var3 != null) {
            if (this.capturedObjects.containsKey(var3) || containsAnyKey(this.capturedObjects, allCauses(var3))) {
               this.options.getLogger().log(SentryLevel.DEBUG, "Duplicate Exception detected. Event %s will be discarded.", var1.getEventId());
               return null;
            }

            this.capturedObjects.put(var3, (Object)null);
         }
      } else {
         this.options.getLogger().log(SentryLevel.DEBUG, "Event deduplication is disabled.");
      }

      return var1;
   }

   // $FF: synthetic method
   public SentryTransaction process(SentryTransaction var1, Hint var2) {
      return EventProcessor$-CC.$default$process(this, (SentryTransaction)var1, var2);
   }
}
