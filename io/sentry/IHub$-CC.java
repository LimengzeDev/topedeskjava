package io.sentry;

import io.sentry.protocol.SentryId;
import io.sentry.protocol.SentryTransaction;

// $FF: synthetic class
public final class IHub$-CC {
   public static void $default$addBreadcrumb(IHub var0, Breadcrumb var1) {
      var0.addBreadcrumb(var1, new Hint());
   }

   public static void $default$addBreadcrumb(IHub var0, String var1) {
      var0.addBreadcrumb(new Breadcrumb(var1));
   }

   public static void $default$addBreadcrumb(IHub var0, String var1, String var2) {
      Breadcrumb var3 = new Breadcrumb(var1);
      var3.setCategory(var2);
      var0.addBreadcrumb(var3);
   }

   public static SentryId $default$captureEnvelope(IHub var0, SentryEnvelope var1) {
      return var0.captureEnvelope(var1, new Hint());
   }

   public static SentryId $default$captureEvent(IHub var0, SentryEvent var1) {
      return var0.captureEvent(var1, new Hint());
   }

   public static SentryId $default$captureEvent(IHub var0, SentryEvent var1, ScopeCallback var2) {
      return var0.captureEvent(var1, new Hint(), var2);
   }

   public static SentryId $default$captureException(IHub var0, Throwable var1) {
      return var0.captureException(var1, new Hint());
   }

   public static SentryId $default$captureException(IHub var0, Throwable var1, ScopeCallback var2) {
      return var0.captureException(var1, new Hint(), var2);
   }

   public static SentryId $default$captureMessage(IHub var0, String var1) {
      return var0.captureMessage(var1, SentryLevel.INFO);
   }

   public static SentryId $default$captureMessage(IHub var0, String var1, ScopeCallback var2) {
      return var0.captureMessage(var1, SentryLevel.INFO, var2);
   }

   public static SentryId $default$captureTransaction(IHub var0, SentryTransaction var1, Hint var2) {
      return var0.captureTransaction(var1, (TraceContext)null, var2);
   }

   public static SentryId $default$captureTransaction(IHub var0, SentryTransaction var1, TraceContext var2) {
      return var0.captureTransaction(var1, var2, (Hint)null);
   }

   public static ITransaction $default$startTransaction(IHub var0, TransactionContext var1) {
      return var0.startTransaction(var1, false);
   }

   public static ITransaction $default$startTransaction(IHub var0, TransactionContext var1, CustomSamplingContext var2) {
      return var0.startTransaction(var1, var2, false);
   }

   public static ITransaction $default$startTransaction(IHub var0, TransactionContext var1, boolean var2) {
      return var0.startTransaction((TransactionContext)var1, (CustomSamplingContext)null, var2);
   }

   public static ITransaction $default$startTransaction(IHub var0, String var1, String var2) {
      return var0.startTransaction(var1, var2, (CustomSamplingContext)null);
   }

   public static ITransaction $default$startTransaction(IHub var0, String var1, String var2, CustomSamplingContext var3) {
      return var0.startTransaction(var1, var2, var3, false);
   }

   public static ITransaction $default$startTransaction(IHub var0, String var1, String var2, CustomSamplingContext var3, boolean var4) {
      return var0.startTransaction(new TransactionContext(var1, var2), var3, var4);
   }

   public static ITransaction $default$startTransaction(IHub var0, String var1, String var2, boolean var3) {
      CustomSamplingContext var4 = (CustomSamplingContext)null;
      return var0.startTransaction(var1, var2, (CustomSamplingContext)null, var3);
   }
}
