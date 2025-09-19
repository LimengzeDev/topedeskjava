package io.sentry;

import io.sentry.protocol.SentryId;
import io.sentry.protocol.SentryTransaction;

public interface ISentryClient {
   SentryId captureEnvelope(SentryEnvelope var1);

   SentryId captureEnvelope(SentryEnvelope var1, Hint var2);

   SentryId captureEvent(SentryEvent var1);

   SentryId captureEvent(SentryEvent var1, Hint var2);

   SentryId captureEvent(SentryEvent var1, Scope var2);

   SentryId captureEvent(SentryEvent var1, Scope var2, Hint var3);

   SentryId captureException(Throwable var1);

   SentryId captureException(Throwable var1, Hint var2);

   SentryId captureException(Throwable var1, Scope var2);

   SentryId captureException(Throwable var1, Scope var2, Hint var3);

   SentryId captureMessage(String var1, SentryLevel var2);

   SentryId captureMessage(String var1, SentryLevel var2, Scope var3);

   void captureSession(Session var1);

   void captureSession(Session var1, Hint var2);

   SentryId captureTransaction(SentryTransaction var1);

   SentryId captureTransaction(SentryTransaction var1, Scope var2, Hint var3);

   SentryId captureTransaction(SentryTransaction var1, TraceContext var2);

   SentryId captureTransaction(SentryTransaction var1, TraceContext var2, Scope var3, Hint var4);

   void captureUserFeedback(UserFeedback var1);

   void close();

   void flush(long var1);

   boolean isEnabled();
}
