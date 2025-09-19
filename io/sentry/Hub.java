package io.sentry;

import io.sentry.clientreport.DiscardReason;
import io.sentry.hints.SessionEndHint;
import io.sentry.hints.SessionStartHint;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.SentryTransaction;
import io.sentry.protocol.User;
import io.sentry.util.ExceptionUtils;
import io.sentry.util.HintUtils;
import io.sentry.util.Objects;
import io.sentry.util.Pair;
import java.io.Closeable;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

public final class Hub implements IHub {
   private volatile boolean isEnabled;
   private volatile SentryId lastEventId;
   private final SentryOptions options;
   private final Stack stack;
   private final Map<Throwable, Pair<WeakReference<ISpan>, String>> throwableToSpan;
   private final TracesSampler tracesSampler;

   public Hub(SentryOptions var1) {
      this(var1, createRootStackItem(var1));
   }

   private Hub(SentryOptions var1, Stack.StackItem var2) {
      this(var1, new Stack(var1.getLogger(), var2));
   }

   private Hub(SentryOptions var1, Stack var2) {
      this.throwableToSpan = Collections.synchronizedMap(new WeakHashMap());
      validateOptions(var1);
      this.options = var1;
      this.tracesSampler = new TracesSampler(var1);
      this.stack = var2;
      this.lastEventId = SentryId.EMPTY_ID;
      this.isEnabled = true;
   }

   private void assignTraceContext(SentryEvent var1) {
      if (this.options.isTracingEnabled() && var1.getThrowable() != null) {
         Pair var2 = (Pair)this.throwableToSpan.get(ExceptionUtils.findRootCause(var1.getThrowable()));
         if (var2 != null) {
            WeakReference var3 = (WeakReference)var2.getFirst();
            if (var1.getContexts().getTrace() == null && var3 != null) {
               ISpan var5 = (ISpan)var3.get();
               if (var5 != null) {
                  var1.getContexts().setTrace(var5.getSpanContext());
               }
            }

            String var4 = (String)var2.getSecond();
            if (var1.getTransaction() == null && var4 != null) {
               var1.setTransaction(var4);
            }
         }
      }

   }

   private Scope buildLocalScope(Scope var1, ScopeCallback var2) {
      if (var2 != null) {
         try {
            Scope var3 = new Scope(var1);
            var2.run(var3);
            return var3;
         } catch (Throwable var5) {
            this.options.getLogger().log(SentryLevel.ERROR, "Error in the 'ScopeCallback' callback.", var5);
            return var1;
         }
      } else {
         return var1;
      }
   }

   private SentryId captureEventInternal(SentryEvent var1, Hint var2, ScopeCallback var3) {
      SentryId var5 = SentryId.EMPTY_ID;
      SentryId var4;
      if (!this.isEnabled()) {
         this.options.getLogger().log(SentryLevel.WARNING, "Instance is disabled and this 'captureEvent' call is a no-op.");
         var4 = var5;
      } else if (var1 == null) {
         this.options.getLogger().log(SentryLevel.WARNING, "captureEvent called with null parameter.");
         var4 = var5;
      } else {
         var4 = var5;

         SentryId var37;
         label328: {
            Throwable var10000;
            label324: {
               boolean var10001;
               try {
                  this.assignTraceContext(var1);
               } catch (Throwable var36) {
                  var10000 = var36;
                  var10001 = false;
                  break label324;
               }

               var4 = var5;

               Stack.StackItem var6;
               try {
                  var6 = this.stack.peek();
               } catch (Throwable var35) {
                  var10000 = var35;
                  var10001 = false;
                  break label324;
               }

               var4 = var5;

               Scope var39;
               try {
                  var39 = this.buildLocalScope(var6.getScope(), var3);
               } catch (Throwable var34) {
                  var10000 = var34;
                  var10001 = false;
                  break label324;
               }

               var4 = var5;

               try {
                  var37 = var6.getClient().captureEvent(var1, var39, var2);
               } catch (Throwable var33) {
                  var10000 = var33;
                  var10001 = false;
                  break label324;
               }

               var4 = var37;

               label300:
               try {
                  this.lastEventId = var37;
                  break label328;
               } catch (Throwable var32) {
                  var10000 = var32;
                  var10001 = false;
                  break label300;
               }
            }

            Throwable var40 = var10000;
            ILogger var41 = this.options.getLogger();
            SentryLevel var38 = SentryLevel.ERROR;
            StringBuilder var42 = new StringBuilder();
            var42.append("Error while capturing event with id: ");
            var42.append(var1.getEventId());
            var41.log(var38, var42.toString(), var40);
            return var4;
         }

         var4 = var37;
      }

      return var4;
   }

   private SentryId captureExceptionInternal(Throwable var1, Hint var2, ScopeCallback var3) {
      SentryId var4 = SentryId.EMPTY_ID;
      SentryId var9;
      if (!this.isEnabled()) {
         this.options.getLogger().log(SentryLevel.WARNING, "Instance is disabled and this 'captureException' call is a no-op.");
         var9 = var4;
      } else if (var1 == null) {
         this.options.getLogger().log(SentryLevel.WARNING, "captureException called with null parameter.");
         var9 = var4;
      } else {
         label33: {
            SentryId var11;
            try {
               Stack.StackItem var14 = this.stack.peek();
               SentryEvent var5 = new SentryEvent(var1);
               this.assignTraceContext(var5);
               Scope var13 = this.buildLocalScope(var14.getScope(), var3);
               var11 = var14.getClient().captureEvent(var5, var13, var2);
            } catch (Throwable var8) {
               ILogger var6 = this.options.getLogger();
               SentryLevel var12 = SentryLevel.ERROR;
               StringBuilder var10 = new StringBuilder();
               var10.append("Error while capturing exception: ");
               var10.append(var1.getMessage());
               var6.log(var12, var10.toString(), var8);
               var9 = var4;
               break label33;
            }

            var9 = var11;
         }
      }

      this.lastEventId = var9;
      return var9;
   }

   private SentryId captureMessageInternal(String var1, SentryLevel var2, ScopeCallback var3) {
      SentryId var4 = SentryId.EMPTY_ID;
      SentryId var9;
      if (!this.isEnabled()) {
         this.options.getLogger().log(SentryLevel.WARNING, "Instance is disabled and this 'captureMessage' call is a no-op.");
         var9 = var4;
      } else if (var1 == null) {
         this.options.getLogger().log(SentryLevel.WARNING, "captureMessage called with null parameter.");
         var9 = var4;
      } else {
         label33: {
            SentryId var10;
            try {
               Stack.StackItem var13 = this.stack.peek();
               Scope var12 = this.buildLocalScope(var13.getScope(), var3);
               var10 = var13.getClient().captureMessage(var1, var2, var12);
            } catch (Throwable var8) {
               ILogger var11 = this.options.getLogger();
               var2 = SentryLevel.ERROR;
               StringBuilder var5 = new StringBuilder();
               var5.append("Error while capturing message: ");
               var5.append(var1);
               var11.log(var2, var5.toString(), var8);
               var9 = var4;
               break label33;
            }

            var9 = var10;
         }
      }

      this.lastEventId = var9;
      return var9;
   }

   private static Stack.StackItem createRootStackItem(SentryOptions var0) {
      validateOptions(var0);
      Scope var1 = new Scope(var0);
      return new Stack.StackItem(var0, new SentryClient(var0), var1);
   }

   private ITransaction createTransaction(TransactionContext var1, CustomSamplingContext var2, boolean var3, Date var4, boolean var5, Long var6, boolean var7, TransactionFinishedCallback var8) {
      Objects.requireNonNull(var1, "transactionContext is required");
      Object var9;
      if (!this.isEnabled()) {
         this.options.getLogger().log(SentryLevel.WARNING, "Instance is disabled and this 'startTransaction' returns a no-op.");
         var9 = NoOpTransaction.getInstance();
      } else if (!this.options.isTracingEnabled()) {
         this.options.getLogger().log(SentryLevel.INFO, "Tracing is disabled and this 'startTransaction' returns a no-op.");
         var9 = NoOpTransaction.getInstance();
      } else {
         SamplingContext var10 = new SamplingContext(var1, var2);
         TracesSamplingDecision var11 = this.tracesSampler.sample(var10);
         var1.setSamplingDecision(var11);
         var9 = new SentryTracer(var1, this, var4, var5, var6, var7, var8);
         if (var11.getSampled() && var11.getProfileSampled()) {
            this.options.getTransactionProfiler().onTransactionStart((ITransaction)var9);
         }
      }

      if (var3) {
         this.configureScope(new Hub$$ExternalSyntheticLambda0((ITransaction)var9));
      }

      return (ITransaction)var9;
   }

   // $FF: synthetic method
   static void lambda$createTransaction$0(ITransaction var0, Scope var1) {
      var1.setTransaction(var0);
   }

   private static void validateOptions(SentryOptions var0) {
      Objects.requireNonNull(var0, "SentryOptions is required.");
      if (var0.getDsn() == null || var0.getDsn().isEmpty()) {
         throw new IllegalArgumentException("Hub requires a DSN to be instantiated. Considering using the NoOpHub if no DSN is available.");
      }
   }

   // $FF: synthetic method
   public void addBreadcrumb(Breadcrumb var1) {
      IHub$-CC.$default$addBreadcrumb(this, (Breadcrumb)var1);
   }

   public void addBreadcrumb(Breadcrumb var1, Hint var2) {
      if (!this.isEnabled()) {
         this.options.getLogger().log(SentryLevel.WARNING, "Instance is disabled and this 'addBreadcrumb' call is a no-op.");
      } else if (var1 == null) {
         this.options.getLogger().log(SentryLevel.WARNING, "addBreadcrumb called with null parameter.");
      } else {
         this.stack.peek().getScope().addBreadcrumb(var1, var2);
      }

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
      if (!this.isEnabled()) {
         this.options.getLogger().log(SentryLevel.WARNING, "Instance is disabled and this 'bindClient' call is a no-op.");
      } else {
         Stack.StackItem var2 = this.stack.peek();
         if (var1 != null) {
            this.options.getLogger().log(SentryLevel.DEBUG, "New client bound to scope.");
            var2.setClient(var1);
         } else {
            this.options.getLogger().log(SentryLevel.DEBUG, "NoOp client bound to scope.");
            var2.setClient(NoOpSentryClient.getInstance());
         }
      }

   }

   // $FF: synthetic method
   public SentryId captureEnvelope(SentryEnvelope var1) {
      return IHub$-CC.$default$captureEnvelope(this, var1);
   }

   public SentryId captureEnvelope(SentryEnvelope var1, Hint var2) {
      Objects.requireNonNull(var1, "SentryEnvelope is required.");
      SentryId var3 = SentryId.EMPTY_ID;
      SentryId var6;
      if (!this.isEnabled()) {
         this.options.getLogger().log(SentryLevel.WARNING, "Instance is disabled and this 'captureEnvelope' call is a no-op.");
         var6 = var3;
      } else {
         SentryId var7;
         try {
            var7 = this.stack.peek().getClient().captureEnvelope(var1, var2);
         } catch (Throwable var5) {
            this.options.getLogger().log(SentryLevel.ERROR, "Error while capturing envelope.", var5);
            var6 = var3;
            return var6;
         }

         var6 = var3;
         if (var7 != null) {
            var6 = var7;
         }
      }

      return var6;
   }

   // $FF: synthetic method
   public SentryId captureEvent(SentryEvent var1) {
      return IHub$-CC.$default$captureEvent(this, var1);
   }

   public SentryId captureEvent(SentryEvent var1, Hint var2) {
      return this.captureEventInternal(var1, var2, (ScopeCallback)null);
   }

   public SentryId captureEvent(SentryEvent var1, Hint var2, ScopeCallback var3) {
      return this.captureEventInternal(var1, var2, var3);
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
      return this.captureExceptionInternal(var1, var2, (ScopeCallback)null);
   }

   public SentryId captureException(Throwable var1, Hint var2, ScopeCallback var3) {
      return this.captureExceptionInternal(var1, var2, var3);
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
      return this.captureMessageInternal(var1, var2, (ScopeCallback)null);
   }

   public SentryId captureMessage(String var1, SentryLevel var2, ScopeCallback var3) {
      return this.captureMessageInternal(var1, var2, var3);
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
      Objects.requireNonNull(var1, "transaction is required");
      SentryId var4 = SentryId.EMPTY_ID;
      SentryId var9;
      if (!this.isEnabled()) {
         this.options.getLogger().log(SentryLevel.WARNING, "Instance is disabled and this 'captureTransaction' call is a no-op.");
         var9 = var4;
      } else if (!var1.isFinished()) {
         this.options.getLogger().log(SentryLevel.WARNING, "Transaction: %s is not finished and this 'captureTransaction' call is a no-op.", var1.getEventId());
         var9 = var4;
      } else if (!Boolean.TRUE.equals(var1.isSampled())) {
         this.options.getLogger().log(SentryLevel.DEBUG, "Transaction %s was dropped due to sampling decision.", var1.getEventId());
         this.options.getClientReportRecorder().recordLostEvent(DiscardReason.SAMPLE_RATE, DataCategory.Transaction);
         var9 = var4;
      } else {
         SentryId var11;
         try {
            Stack.StackItem var5 = this.stack.peek();
            var11 = var5.getClient().captureTransaction(var1, var2, var5.getScope(), var3);
         } catch (Throwable var8) {
            ILogger var12 = this.options.getLogger();
            SentryLevel var6 = SentryLevel.ERROR;
            StringBuilder var10 = new StringBuilder();
            var10.append("Error while capturing transaction with id: ");
            var10.append(var1.getEventId());
            var12.log(var6, var10.toString(), var8);
            var9 = var4;
            return var9;
         }

         var9 = var11;
      }

      return var9;
   }

   public void captureUserFeedback(UserFeedback var1) {
      if (!this.isEnabled()) {
         this.options.getLogger().log(SentryLevel.WARNING, "Instance is disabled and this 'captureUserFeedback' call is a no-op.");
      } else {
         try {
            this.stack.peek().getClient().captureUserFeedback(var1);
         } catch (Throwable var7) {
            ILogger var2 = this.options.getLogger();
            SentryLevel var4 = SentryLevel.ERROR;
            StringBuilder var5 = new StringBuilder();
            var5.append("Error while capturing captureUserFeedback: ");
            var5.append(var1.toString());
            var2.log(var4, var5.toString(), var7);
            return;
         }
      }

   }

   public void clearBreadcrumbs() {
      if (!this.isEnabled()) {
         this.options.getLogger().log(SentryLevel.WARNING, "Instance is disabled and this 'clearBreadcrumbs' call is a no-op.");
      } else {
         this.stack.peek().getScope().clearBreadcrumbs();
      }

   }

   public IHub clone() {
      if (!this.isEnabled()) {
         this.options.getLogger().log(SentryLevel.WARNING, "Disabled Hub cloned.");
      }

      return new Hub(this.options, new Stack(this.stack));
   }

   public void close() {
      if (!this.isEnabled()) {
         this.options.getLogger().log(SentryLevel.WARNING, "Instance is disabled and this 'close' call is a no-op.");
      } else {
         label158: {
            Throwable var10000;
            label162: {
               boolean var10001;
               Iterator var2;
               try {
                  var2 = this.options.getIntegrations().iterator();
               } catch (Throwable var13) {
                  var10000 = var13;
                  var10001 = false;
                  break label162;
               }

               while(true) {
                  try {
                     if (!var2.hasNext()) {
                        break;
                     }

                     Integration var1 = (Integration)var2.next();
                     if (var1 instanceof Closeable) {
                        ((Closeable)var1).close();
                     }
                  } catch (Throwable var14) {
                     var10000 = var14;
                     var10001 = false;
                     break label162;
                  }
               }

               label144:
               try {
                  this.options.getExecutorService().close(this.options.getShutdownTimeoutMillis());
                  this.stack.peek().getClient().close();
                  break label158;
               } catch (Throwable var12) {
                  var10000 = var12;
                  var10001 = false;
                  break label144;
               }
            }

            Throwable var15 = var10000;
            this.options.getLogger().log(SentryLevel.ERROR, "Error while closing the Hub.", var15);
         }

         this.isEnabled = false;
      }

   }

   public void configureScope(ScopeCallback var1) {
      if (!this.isEnabled()) {
         this.options.getLogger().log(SentryLevel.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.");
      } else {
         try {
            var1.run(this.stack.peek().getScope());
         } catch (Throwable var3) {
            this.options.getLogger().log(SentryLevel.ERROR, "Error in the 'configureScope' callback.", var3);
            return;
         }
      }

   }

   public void endSession() {
      if (!this.isEnabled()) {
         this.options.getLogger().log(SentryLevel.WARNING, "Instance is disabled and this 'endSession' call is a no-op.");
      } else {
         Stack.StackItem var2 = this.stack.peek();
         Session var3 = var2.getScope().endSession();
         if (var3 != null) {
            Hint var1 = HintUtils.createWithTypeCheckHint(new SessionEndHint());
            var2.getClient().captureSession(var3, var1);
         }
      }

   }

   public void flush(long var1) {
      if (!this.isEnabled()) {
         this.options.getLogger().log(SentryLevel.WARNING, "Instance is disabled and this 'flush' call is a no-op.");
      } else {
         try {
            this.stack.peek().getClient().flush(var1);
         } catch (Throwable var5) {
            this.options.getLogger().log(SentryLevel.ERROR, "Error in the 'client.flush'.", var5);
            return;
         }
      }

   }

   public SentryId getLastEventId() {
      return this.lastEventId;
   }

   public SentryOptions getOptions() {
      return this.stack.peek().getOptions();
   }

   public ISpan getSpan() {
      ISpan var1;
      if (!this.isEnabled()) {
         this.options.getLogger().log(SentryLevel.WARNING, "Instance is disabled and this 'getSpan' call is a no-op.");
         var1 = null;
      } else {
         var1 = this.stack.peek().getScope().getSpan();
      }

      return var1;
   }

   SpanContext getSpanContext(Throwable var1) {
      Objects.requireNonNull(var1, "throwable is required");
      var1 = ExceptionUtils.findRootCause(var1);
      Pair var2 = (Pair)this.throwableToSpan.get(var1);
      if (var2 != null) {
         WeakReference var3 = (WeakReference)var2.getFirst();
         if (var3 != null) {
            ISpan var4 = (ISpan)var3.get();
            if (var4 != null) {
               return var4.getSpanContext();
            }
         }
      }

      return null;
   }

   public Boolean isCrashedLastRun() {
      return SentryCrashLastRunState.getInstance().isCrashedLastRun(this.options.getCacheDirPath(), this.options.isEnableAutoSessionTracking() ^ true);
   }

   public boolean isEnabled() {
      return this.isEnabled;
   }

   public void popScope() {
      if (!this.isEnabled()) {
         this.options.getLogger().log(SentryLevel.WARNING, "Instance is disabled and this 'popScope' call is a no-op.");
      } else {
         this.stack.pop();
      }

   }

   public void pushScope() {
      if (!this.isEnabled()) {
         this.options.getLogger().log(SentryLevel.WARNING, "Instance is disabled and this 'pushScope' call is a no-op.");
      } else {
         Stack.StackItem var1 = this.stack.peek();
         var1 = new Stack.StackItem(this.options, var1.getClient(), new Scope(var1.getScope()));
         this.stack.push(var1);
      }

   }

   public void removeExtra(String var1) {
      if (!this.isEnabled()) {
         this.options.getLogger().log(SentryLevel.WARNING, "Instance is disabled and this 'removeExtra' call is a no-op.");
      } else if (var1 == null) {
         this.options.getLogger().log(SentryLevel.WARNING, "removeExtra called with null parameter.");
      } else {
         this.stack.peek().getScope().removeExtra(var1);
      }

   }

   public void removeTag(String var1) {
      if (!this.isEnabled()) {
         this.options.getLogger().log(SentryLevel.WARNING, "Instance is disabled and this 'removeTag' call is a no-op.");
      } else if (var1 == null) {
         this.options.getLogger().log(SentryLevel.WARNING, "removeTag called with null parameter.");
      } else {
         this.stack.peek().getScope().removeTag(var1);
      }

   }

   public void setExtra(String var1, String var2) {
      if (!this.isEnabled()) {
         this.options.getLogger().log(SentryLevel.WARNING, "Instance is disabled and this 'setExtra' call is a no-op.");
      } else if (var1 != null && var2 != null) {
         this.stack.peek().getScope().setExtra(var1, var2);
      } else {
         this.options.getLogger().log(SentryLevel.WARNING, "setExtra called with null parameter.");
      }

   }

   public void setFingerprint(List<String> var1) {
      if (!this.isEnabled()) {
         this.options.getLogger().log(SentryLevel.WARNING, "Instance is disabled and this 'setFingerprint' call is a no-op.");
      } else if (var1 == null) {
         this.options.getLogger().log(SentryLevel.WARNING, "setFingerprint called with null parameter.");
      } else {
         this.stack.peek().getScope().setFingerprint(var1);
      }

   }

   public void setLevel(SentryLevel var1) {
      if (!this.isEnabled()) {
         this.options.getLogger().log(SentryLevel.WARNING, "Instance is disabled and this 'setLevel' call is a no-op.");
      } else {
         this.stack.peek().getScope().setLevel(var1);
      }

   }

   public void setSpanContext(Throwable var1, ISpan var2, String var3) {
      Objects.requireNonNull(var1, "throwable is required");
      Objects.requireNonNull(var2, "span is required");
      Objects.requireNonNull(var3, "transactionName is required");
      var1 = ExceptionUtils.findRootCause(var1);
      if (!this.throwableToSpan.containsKey(var1)) {
         this.throwableToSpan.put(var1, new Pair(new WeakReference(var2), var3));
      }

   }

   public void setTag(String var1, String var2) {
      if (!this.isEnabled()) {
         this.options.getLogger().log(SentryLevel.WARNING, "Instance is disabled and this 'setTag' call is a no-op.");
      } else if (var1 != null && var2 != null) {
         this.stack.peek().getScope().setTag(var1, var2);
      } else {
         this.options.getLogger().log(SentryLevel.WARNING, "setTag called with null parameter.");
      }

   }

   public void setTransaction(String var1) {
      if (!this.isEnabled()) {
         this.options.getLogger().log(SentryLevel.WARNING, "Instance is disabled and this 'setTransaction' call is a no-op.");
      } else if (var1 != null) {
         this.stack.peek().getScope().setTransaction(var1);
      } else {
         this.options.getLogger().log(SentryLevel.WARNING, "Transaction cannot be null");
      }

   }

   public void setUser(User var1) {
      if (!this.isEnabled()) {
         this.options.getLogger().log(SentryLevel.WARNING, "Instance is disabled and this 'setUser' call is a no-op.");
      } else {
         this.stack.peek().getScope().setUser(var1);
      }

   }

   public void startSession() {
      if (!this.isEnabled()) {
         this.options.getLogger().log(SentryLevel.WARNING, "Instance is disabled and this 'startSession' call is a no-op.");
      } else {
         Stack.StackItem var1 = this.stack.peek();
         Scope.SessionPair var2 = var1.getScope().startSession();
         if (var2 != null) {
            Hint var3;
            if (var2.getPrevious() != null) {
               var3 = HintUtils.createWithTypeCheckHint(new SessionEndHint());
               var1.getClient().captureSession(var2.getPrevious(), var3);
            }

            var3 = HintUtils.createWithTypeCheckHint(new SessionStartHint());
            var1.getClient().captureSession(var2.getCurrent(), var3);
         } else {
            this.options.getLogger().log(SentryLevel.WARNING, "Session could not be started.");
         }
      }

   }

   // $FF: synthetic method
   public ITransaction startTransaction(TransactionContext var1) {
      return IHub$-CC.$default$startTransaction(this, var1);
   }

   // $FF: synthetic method
   public ITransaction startTransaction(TransactionContext var1, CustomSamplingContext var2) {
      return IHub$-CC.$default$startTransaction(this, (TransactionContext)var1, (CustomSamplingContext)var2);
   }

   public ITransaction startTransaction(TransactionContext var1, CustomSamplingContext var2, boolean var3) {
      return this.createTransaction(var1, var2, var3, (Date)null, false, (Long)null, false, (TransactionFinishedCallback)null);
   }

   public ITransaction startTransaction(TransactionContext var1, TransactionOptions var2) {
      return this.createTransaction(var1, var2.getCustomSamplingContext(), var2.isBindToScope(), var2.getStartTimestamp(), var2.isWaitForChildren(), var2.getIdleTimeout(), var2.isTrimEnd(), var2.getTransactionFinishedCallback());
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
      SentryTraceHeader var2;
      if (!this.isEnabled()) {
         this.options.getLogger().log(SentryLevel.WARNING, "Instance is disabled and this 'traceHeaders' call is a no-op.");
      } else {
         ISpan var1 = this.stack.peek().getScope().getSpan();
         if (var1 != null) {
            var2 = var1.toSentryTrace();
            return var2;
         }
      }

      var2 = null;
      return var2;
   }

   public void withScope(ScopeCallback var1) {
      if (!this.isEnabled()) {
         this.options.getLogger().log(SentryLevel.WARNING, "Instance is disabled and this 'withScope' call is a no-op.");
      } else {
         this.pushScope();

         label32:
         try {
            var1.run(this.stack.peek().getScope());
         } catch (Throwable var3) {
            this.options.getLogger().log(SentryLevel.ERROR, "Error in the 'withScope' callback.", var3);
            break label32;
         }

         this.popScope();
      }

   }
}
