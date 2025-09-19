package io.sentry;

import io.sentry.exception.SentryEnvelopeException;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.SentryTransaction;
import io.sentry.protocol.User;
import java.util.List;

public final class HubAdapter implements IHub {
   private static final HubAdapter INSTANCE = new HubAdapter();

   private HubAdapter() {
   }

   public static HubAdapter getInstance() {
      return INSTANCE;
   }

   // $FF: synthetic method
   public void addBreadcrumb(Breadcrumb var1) {
      IHub$-CC.$default$addBreadcrumb(this, (Breadcrumb)var1);
   }

   public void addBreadcrumb(Breadcrumb var1, Hint var2) {
      Sentry.addBreadcrumb(var1, var2);
   }

   // $FF: synthetic method
   public void addBreadcrumb(String var1) {
      IHub$-CC.$default$addBreadcrumb(this, (String)var1);
   }

   // $FF: synthetic method
   public void addBreadcrumb(String var1, String var2) {
      IHub$-CC.$default$addBreadcrumb(this, var1, var2);
   }

   public void bindClient(ISentryClient var1) {
      Sentry.bindClient(var1);
   }

   // $FF: synthetic method
   public SentryId captureEnvelope(SentryEnvelope var1) {
      return IHub$-CC.$default$captureEnvelope(this, var1);
   }

   public SentryId captureEnvelope(SentryEnvelope var1, Hint var2) {
      return Sentry.getCurrentHub().captureEnvelope(var1, var2);
   }

   // $FF: synthetic method
   public SentryId captureEvent(SentryEvent var1) {
      return IHub$-CC.$default$captureEvent(this, var1);
   }

   public SentryId captureEvent(SentryEvent var1, Hint var2) {
      return Sentry.captureEvent(var1, var2);
   }

   public SentryId captureEvent(SentryEvent var1, Hint var2, ScopeCallback var3) {
      return Sentry.captureEvent(var1, var2, var3);
   }

   // $FF: synthetic method
   public SentryId captureEvent(SentryEvent var1, ScopeCallback var2) {
      return IHub$-CC.$default$captureEvent(this, var1, var2);
   }

   // $FF: synthetic method
   public SentryId captureException(Throwable var1) {
      return IHub$-CC.$default$captureException(this, var1);
   }

   public SentryId captureException(Throwable var1, Hint var2) {
      return Sentry.captureException(var1, var2);
   }

   public SentryId captureException(Throwable var1, Hint var2, ScopeCallback var3) {
      return Sentry.captureException(var1, var2, var3);
   }

   // $FF: synthetic method
   public SentryId captureException(Throwable var1, ScopeCallback var2) {
      return IHub$-CC.$default$captureException(this, var1, var2);
   }

   // $FF: synthetic method
   public SentryId captureMessage(String var1) {
      return IHub$-CC.$default$captureMessage(this, var1);
   }

   // $FF: synthetic method
   public SentryId captureMessage(String var1, ScopeCallback var2) {
      return IHub$-CC.$default$captureMessage(this, var1, var2);
   }

   public SentryId captureMessage(String var1, SentryLevel var2) {
      return Sentry.captureMessage(var1, var2);
   }

   public SentryId captureMessage(String var1, SentryLevel var2, ScopeCallback var3) {
      return Sentry.captureMessage(var1, var2, var3);
   }

   // $FF: synthetic method
   public SentryId captureTransaction(SentryTransaction var1, Hint var2) {
      return IHub$-CC.$default$captureTransaction(this, var1, (Hint)var2);
   }

   // $FF: synthetic method
   public SentryId captureTransaction(SentryTransaction var1, TraceContext var2) {
      return IHub$-CC.$default$captureTransaction(this, var1, (TraceContext)var2);
   }

   public SentryId captureTransaction(SentryTransaction var1, TraceContext var2, Hint var3) {
      return Sentry.getCurrentHub().captureTransaction(var1, var2, var3);
   }

   @Deprecated
   public SentryId captureTransaction(SentryTransaction var1, TraceContext var2, Hint var3, ProfilingTraceData var4) {
      if (var4 != null) {
         try {
            this.captureEnvelope(SentryEnvelope.from(this.getOptions().getSerializer(), var4, this.getOptions().getMaxTraceFileSize(), this.getOptions().getSdkVersion()));
         } catch (SentryEnvelopeException var5) {
            this.getOptions().getLogger().log(SentryLevel.ERROR, "Failed to capture profile.", (Throwable)var5);
         }
      }

      return this.captureTransaction(var1, var2, var3);
   }

   public void captureUserFeedback(UserFeedback var1) {
      Sentry.captureUserFeedback(var1);
   }

   public void clearBreadcrumbs() {
      Sentry.clearBreadcrumbs();
   }

   public IHub clone() {
      return Sentry.getCurrentHub().clone();
   }

   public void close() {
      Sentry.close();
   }

   public void configureScope(ScopeCallback var1) {
      Sentry.configureScope(var1);
   }

   public void endSession() {
      Sentry.endSession();
   }

   public void flush(long var1) {
      Sentry.flush(var1);
   }

   public SentryId getLastEventId() {
      return Sentry.getLastEventId();
   }

   public SentryOptions getOptions() {
      return Sentry.getCurrentHub().getOptions();
   }

   public ISpan getSpan() {
      return Sentry.getCurrentHub().getSpan();
   }

   public Boolean isCrashedLastRun() {
      return Sentry.isCrashedLastRun();
   }

   public boolean isEnabled() {
      return Sentry.isEnabled();
   }

   public void popScope() {
      Sentry.popScope();
   }

   public void pushScope() {
      Sentry.pushScope();
   }

   public void removeExtra(String var1) {
      Sentry.removeExtra(var1);
   }

   public void removeTag(String var1) {
      Sentry.removeTag(var1);
   }

   public void setExtra(String var1, String var2) {
      Sentry.setExtra(var1, var2);
   }

   public void setFingerprint(List<String> var1) {
      Sentry.setFingerprint(var1);
   }

   public void setLevel(SentryLevel var1) {
      Sentry.setLevel(var1);
   }

   public void setSpanContext(Throwable var1, ISpan var2, String var3) {
      Sentry.getCurrentHub().setSpanContext(var1, var2, var3);
   }

   public void setTag(String var1, String var2) {
      Sentry.setTag(var1, var2);
   }

   public void setTransaction(String var1) {
      Sentry.setTransaction(var1);
   }

   public void setUser(User var1) {
      Sentry.setUser(var1);
   }

   public void startSession() {
      Sentry.startSession();
   }

   public ITransaction startTransaction(TransactionContext var1) {
      return Sentry.startTransaction(var1);
   }

   // $FF: synthetic method
   public ITransaction startTransaction(TransactionContext var1, CustomSamplingContext var2) {
      return IHub$-CC.$default$startTransaction(this, (TransactionContext)var1, (CustomSamplingContext)var2);
   }

   public ITransaction startTransaction(TransactionContext var1, CustomSamplingContext var2, boolean var3) {
      return Sentry.startTransaction(var1, var2, var3);
   }

   public ITransaction startTransaction(TransactionContext var1, TransactionOptions var2) {
      return Sentry.startTransaction(var1, var2);
   }

   // $FF: synthetic method
   public ITransaction startTransaction(TransactionContext var1, boolean var2) {
      return IHub$-CC.$default$startTransaction(this, var1, var2);
   }

   // $FF: synthetic method
   public ITransaction startTransaction(String var1, String var2) {
      return IHub$-CC.$default$startTransaction(this, (String)var1, (String)var2);
   }

   // $FF: synthetic method
   public ITransaction startTransaction(String var1, String var2, CustomSamplingContext var3) {
      return IHub$-CC.$default$startTransaction(this, var1, var2, var3);
   }

   // $FF: synthetic method
   public ITransaction startTransaction(String var1, String var2, CustomSamplingContext var3, boolean var4) {
      return IHub$-CC.$default$startTransaction(this, var1, var2, var3, var4);
   }

   // $FF: synthetic method
   public ITransaction startTransaction(String var1, String var2, boolean var3) {
      return IHub$-CC.$default$startTransaction(this, var1, var2, var3);
   }

   public SentryTraceHeader traceHeaders() {
      return Sentry.traceHeaders();
   }

   public void withScope(ScopeCallback var1) {
      Sentry.withScope(var1);
   }
}
