package io.sentry;

import io.sentry.protocol.Message;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.SentryTransaction;

// $FF: synthetic class
public final class ISentryClient$-CC {
   public static SentryId $default$captureEnvelope(ISentryClient var0, SentryEnvelope var1) {
      return var0.captureEnvelope(var1, (Hint)null);
   }

   public static SentryId $default$captureEvent(ISentryClient var0, SentryEvent var1) {
      return var0.captureEvent(var1, (Scope)null, (Hint)null);
   }

   public static SentryId $default$captureEvent(ISentryClient var0, SentryEvent var1, Hint var2) {
      return var0.captureEvent(var1, (Scope)null, var2);
   }

   public static SentryId $default$captureEvent(ISentryClient var0, SentryEvent var1, Scope var2) {
      return var0.captureEvent(var1, var2, (Hint)null);
   }

   public static SentryId $default$captureException(ISentryClient var0, Throwable var1) {
      return var0.captureException(var1, (Scope)null, (Hint)null);
   }

   public static SentryId $default$captureException(ISentryClient var0, Throwable var1, Hint var2) {
      return var0.captureException(var1, (Scope)null, var2);
   }

   public static SentryId $default$captureException(ISentryClient var0, Throwable var1, Scope var2) {
      return var0.captureException(var1, var2, (Hint)null);
   }

   public static SentryId $default$captureException(ISentryClient var0, Throwable var1, Scope var2, Hint var3) {
      return var0.captureEvent(new SentryEvent(var1), var2, var3);
   }

   public static SentryId $default$captureMessage(ISentryClient var0, String var1, SentryLevel var2) {
      return var0.captureMessage(var1, var2, (Scope)null);
   }

   public static SentryId $default$captureMessage(ISentryClient var0, String var1, SentryLevel var2, Scope var3) {
      SentryEvent var5 = new SentryEvent();
      Message var4 = new Message();
      var4.setFormatted(var1);
      var5.setMessage(var4);
      var5.setLevel(var2);
      return var0.captureEvent(var5, var3);
   }

   public static void $default$captureSession(ISentryClient var0, Session var1) {
      var0.captureSession(var1, (Hint)null);
   }

   public static SentryId $default$captureTransaction(ISentryClient var0, SentryTransaction var1) {
      return var0.captureTransaction(var1, (TraceContext)null, (Scope)null, (Hint)null);
   }

   public static SentryId $default$captureTransaction(ISentryClient var0, SentryTransaction var1, Scope var2, Hint var3) {
      return var0.captureTransaction(var1, (TraceContext)null, var2, var3);
   }

   public static SentryId $default$captureTransaction(ISentryClient var0, SentryTransaction var1, TraceContext var2) {
      return var0.captureTransaction(var1, var2, (Scope)null, (Hint)null);
   }
}
