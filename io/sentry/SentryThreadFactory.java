package io.sentry;

import io.sentry.protocol.SentryStackTrace;
import io.sentry.protocol.SentryThread;
import io.sentry.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

final class SentryThreadFactory {
   private final SentryOptions options;
   private final SentryStackTraceFactory sentryStackTraceFactory;

   public SentryThreadFactory(SentryStackTraceFactory var1, SentryOptions var2) {
      this.sentryStackTraceFactory = (SentryStackTraceFactory)Objects.requireNonNull(var1, "The SentryStackTraceFactory is required.");
      this.options = (SentryOptions)Objects.requireNonNull(var2, "The SentryOptions is required");
   }

   private SentryThread getSentryThread(boolean var1, StackTraceElement[] var2, Thread var3) {
      SentryThread var4 = new SentryThread();
      var4.setName(var3.getName());
      var4.setPriority(var3.getPriority());
      var4.setId(var3.getId());
      var4.setDaemon(var3.isDaemon());
      var4.setState(var3.getState().name());
      var4.setCrashed(var1);
      List var5 = this.sentryStackTraceFactory.getStackFrames(var2);
      if (this.options.isAttachStacktrace() && var5 != null && !var5.isEmpty()) {
         SentryStackTrace var6 = new SentryStackTrace(var5);
         var6.setSnapshot(true);
         var4.setStacktrace(var6);
      }

      return var4;
   }

   List<SentryThread> getCurrentThread() {
      HashMap var1 = new HashMap();
      Thread var2 = Thread.currentThread();
      var1.put(var2, var2.getStackTrace());
      return this.getCurrentThreads(var1, (List)null);
   }

   List<SentryThread> getCurrentThreads(List<Long> var1) {
      return this.getCurrentThreads(Thread.getAllStackTraces(), var1);
   }

   List<SentryThread> getCurrentThreads(Map<Thread, StackTraceElement[]> var1, List<Long> var2) {
      Thread var5 = Thread.currentThread();
      ArrayList var8;
      if (!var1.isEmpty()) {
         ArrayList var4 = new ArrayList();
         if (!var1.containsKey(var5)) {
            var1.put(var5, var5.getStackTrace());
         }

         Iterator var6 = var1.entrySet().iterator();

         while(true) {
            var8 = var4;
            if (!var6.hasNext()) {
               break;
            }

            Map.Entry var7 = (Map.Entry)var6.next();
            Thread var9 = (Thread)var7.getKey();
            boolean var3;
            if (var9 == var5 || var2 != null && var2.contains(var9.getId())) {
               var3 = true;
            } else {
               var3 = false;
            }

            var4.add(this.getSentryThread(var3, (StackTraceElement[])var7.getValue(), (Thread)var7.getKey()));
         }
      } else {
         var8 = null;
      }

      return var8;
   }
}
