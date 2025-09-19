package io.sentry;

import io.sentry.protocol.SentryId;
import io.sentry.protocol.SentryTransaction;

final class NoOpSentryClient implements ISentryClient {
   private static final NoOpSentryClient instance = new NoOpSentryClient();

   private NoOpSentryClient() {
   }

   public static NoOpSentryClient getInstance() {
      return instance;
   }

   // $FF: synthetic method
   public SentryId captureEnvelope(SentryEnvelope var1) {
      return ISentryClient$-CC.$default$captureEnvelope(this, var1);
   }

   public SentryId captureEnvelope(SentryEnvelope var1, Hint var2) {
      return SentryId.EMPTY_ID;
   }

   // $FF: synthetic method
   public SentryId captureEvent(SentryEvent var1) {
      return ISentryClient$-CC.$default$captureEvent(this, var1);
   }

   // $FF: synthetic method
   public SentryId captureEvent(SentryEvent var1, Hint var2) {
      return ISentryClient$-CC.$default$captureEvent(this, var1, (Hint)var2);
   }

   // $FF: synthetic method
   public SentryId captureEvent(SentryEvent var1, Scope var2) {
      return ISentryClient$-CC.$default$captureEvent(this, var1, (Scope)var2);
   }

   public SentryId captureEvent(SentryEvent var1, Scope var2, Hint var3) {
      return SentryId.EMPTY_ID;
   }

   // $FF: synthetic method
   public SentryId captureException(Throwable var1) {
      return ISentryClient$-CC.$default$captureException(this, var1);
   }

   // $FF: synthetic method
   public SentryId captureException(Throwable var1, Hint var2) {
      return ISentryClient$-CC.$default$captureException(this, var1, (Hint)var2);
   }

   // $FF: synthetic method
   public SentryId captureException(Throwable var1, Scope var2) {
      return ISentryClient$-CC.$default$captureException(this, var1, (Scope)var2);
   }

   // $FF: synthetic method
   public SentryId captureException(Throwable var1, Scope var2, Hint var3) {
      return ISentryClient$-CC.$default$captureException(this, var1, var2, var3);
   }

   // $FF: synthetic method
   public SentryId captureMessage(String var1, SentryLevel var2) {
      return ISentryClient$-CC.$default$captureMessage(this, var1, var2);
   }

   // $FF: synthetic method
   public SentryId captureMessage(String var1, SentryLevel var2, Scope var3) {
      return ISentryClient$-CC.$default$captureMessage(this, var1, var2, var3);
   }

   // $FF: synthetic method
   public void captureSession(Session var1) {
      ISentryClient$-CC.$default$captureSession(this, var1);
   }

   public void captureSession(Session var1, Hint var2) {
   }

   // $FF: synthetic method
   public SentryId captureTransaction(SentryTransaction var1) {
      return ISentryClient$-CC.$default$captureTransaction(this, var1);
   }

   // $FF: synthetic method
   public SentryId captureTransaction(SentryTransaction var1, Scope var2, Hint var3) {
      return ISentryClient$-CC.$default$captureTransaction(this, var1, var2, var3);
   }

   // $FF: synthetic method
   public SentryId captureTransaction(SentryTransaction var1, TraceContext var2) {
      return ISentryClient$-CC.$default$captureTransaction(this, var1, var2);
   }

   public SentryId captureTransaction(SentryTransaction var1, TraceContext var2, Scope var3, Hint var4) {
      return SentryId.EMPTY_ID;
   }

   public void captureUserFeedback(UserFeedback var1) {
   }

   public void close() {
   }

   public void flush(long var1) {
   }

   public boolean isEnabled() {
      return false;
   }
}
