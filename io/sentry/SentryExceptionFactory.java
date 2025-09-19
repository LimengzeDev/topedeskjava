package io.sentry;

import io.sentry.exception.ExceptionMechanismException;
import io.sentry.protocol.Mechanism;
import io.sentry.protocol.SentryException;
import io.sentry.protocol.SentryStackTrace;
import io.sentry.util.Objects;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;

final class SentryExceptionFactory {
   private final SentryStackTraceFactory sentryStackTraceFactory;

   public SentryExceptionFactory(SentryStackTraceFactory var1) {
      this.sentryStackTraceFactory = (SentryStackTraceFactory)Objects.requireNonNull(var1, "The SentryStackTraceFactory is required.");
   }

   private SentryException getSentryException(Throwable var1, Mechanism var2, Thread var3, boolean var4) {
      Package var9 = var1.getClass().getPackage();
      String var6 = var1.getClass().getName();
      SentryException var7 = new SentryException();
      String var8 = var1.getMessage();
      String var5 = var6;
      if (var9 != null) {
         StringBuilder var12 = new StringBuilder();
         var12.append(var9.getName());
         var12.append(".");
         var5 = var6.replace(var12.toString(), "");
      }

      if (var9 != null) {
         var6 = var9.getName();
      } else {
         var6 = null;
      }

      List var10 = this.sentryStackTraceFactory.getStackFrames(var1.getStackTrace());
      if (var10 != null && !var10.isEmpty()) {
         SentryStackTrace var11 = new SentryStackTrace(var10);
         if (var4) {
            var11.setSnapshot(true);
         }

         var7.setStacktrace(var11);
      }

      if (var3 != null) {
         var7.setThreadId(var3.getId());
      }

      var7.setType(var5);
      var7.setMechanism(var2);
      var7.setModule(var6);
      var7.setValue(var8);
      return var7;
   }

   private List<SentryException> getSentryExceptions(Deque<SentryException> var1) {
      return new ArrayList(var1);
   }

   Deque<SentryException> extractExceptionQueue(Throwable var1) {
      ArrayDeque var7 = new ArrayDeque();

      Throwable var3;
      for(HashSet var6 = new HashSet(); var1 != null && var6.add(var1); var1 = var3.getCause()) {
         boolean var2;
         Thread var4;
         ExceptionMechanismException var5;
         Mechanism var8;
         if (var1 instanceof ExceptionMechanismException) {
            var5 = (ExceptionMechanismException)var1;
            var8 = var5.getExceptionMechanism();
            var3 = var5.getThrowable();
            var4 = var5.getThread();
            var2 = var5.isSnapshot();
         } else {
            var4 = Thread.currentThread();
            var5 = null;
            var2 = false;
            var3 = var1;
            var8 = var5;
         }

         var7.addFirst(this.getSentryException(var3, var8, var4, var2));
      }

      return var7;
   }

   List<SentryException> getSentryExceptions(Throwable var1) {
      return this.getSentryExceptions(this.extractExceptionQueue(var1));
   }
}
