package io.sentry;

import io.sentry.protocol.SentryId;
import io.sentry.protocol.SentryTransaction;
import io.sentry.protocol.User;
import java.util.List;

public final class NoOpHub implements IHub {
   private static final NoOpHub instance = new NoOpHub();
   private final SentryOptions emptyOptions = SentryOptions.empty();

   private NoOpHub() {
   }

   public static NoOpHub getInstance() {
      return instance;
   }

   // $FF: synthetic method
   public void addBreadcrumb(Breadcrumb var1) {
      IHub$-CC.$default$addBreadcrumb(this, (Breadcrumb)var1);
   }

   public void addBreadcrumb(Breadcrumb var1, Hint var2) {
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
   }

   // $FF: synthetic method
   public SentryId captureEnvelope(SentryEnvelope var1) {
      return IHub$-CC.$default$captureEnvelope(this, var1);
   }

   public SentryId captureEnvelope(SentryEnvelope var1, Hint var2) {
      return SentryId.EMPTY_ID;
   }

   // $FF: synthetic method
   public SentryId captureEvent(SentryEvent var1) {
      return IHub$-CC.$default$captureEvent(this, var1);
   }

   public SentryId captureEvent(SentryEvent var1, Hint var2) {
      return SentryId.EMPTY_ID;
   }

   public SentryId captureEvent(SentryEvent var1, Hint var2, ScopeCallback var3) {
      return SentryId.EMPTY_ID;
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
      return SentryId.EMPTY_ID;
   }

   public SentryId captureException(Throwable var1, Hint var2, ScopeCallback var3) {
      return SentryId.EMPTY_ID;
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
      return SentryId.EMPTY_ID;
   }

   public SentryId captureMessage(String var1, SentryLevel var2, ScopeCallback var3) {
      return SentryId.EMPTY_ID;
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
      return SentryId.EMPTY_ID;
   }

   @Deprecated
   public SentryId captureTransaction(SentryTransaction var1, TraceContext var2, Hint var3, ProfilingTraceData var4) {
      return SentryId.EMPTY_ID;
   }

   public void captureUserFeedback(UserFeedback var1) {
   }

   public void clearBreadcrumbs() {
   }

   public IHub clone() {
      return instance;
   }

   public void close() {
   }

   public void configureScope(ScopeCallback var1) {
   }

   public void endSession() {
   }

   public void flush(long var1) {
   }

   public SentryId getLastEventId() {
      return SentryId.EMPTY_ID;
   }

   public SentryOptions getOptions() {
      return this.emptyOptions;
   }

   public ISpan getSpan() {
      return null;
   }

   public Boolean isCrashedLastRun() {
      return null;
   }

   public boolean isEnabled() {
      return false;
   }

   public void popScope() {
   }

   public void pushScope() {
   }

   public void removeExtra(String var1) {
   }

   public void removeTag(String var1) {
   }

   public void setExtra(String var1, String var2) {
   }

   public void setFingerprint(List<String> var1) {
   }

   public void setLevel(SentryLevel var1) {
   }

   public void setSpanContext(Throwable var1, ISpan var2, String var3) {
   }

   public void setTag(String var1, String var2) {
   }

   public void setTransaction(String var1) {
   }

   public void setUser(User var1) {
   }

   public void startSession() {
   }

   public ITransaction startTransaction(TransactionContext var1) {
      return NoOpTransaction.getInstance();
   }

   // $FF: synthetic method
   public ITransaction startTransaction(TransactionContext var1, CustomSamplingContext var2) {
      return IHub$-CC.$default$startTransaction(this, (TransactionContext)var1, (CustomSamplingContext)var2);
   }

   public ITransaction startTransaction(TransactionContext var1, CustomSamplingContext var2, boolean var3) {
      return NoOpTransaction.getInstance();
   }

   public ITransaction startTransaction(TransactionContext var1, TransactionOptions var2) {
      return NoOpTransaction.getInstance();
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
      return new SentryTraceHeader(SentryId.EMPTY_ID, SpanId.EMPTY_ID, true);
   }

   public void withScope(ScopeCallback var1) {
   }
}
