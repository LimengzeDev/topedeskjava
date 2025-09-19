package io.sentry;

import io.sentry.protocol.MeasurementValue;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.SentryTransaction;
import io.sentry.protocol.TransactionNameSource;
import io.sentry.protocol.User;
import io.sentry.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public final class SentryTracer implements ITransaction {
   private final Baggage baggage;
   private final List<Span> children;
   private final SentryId eventId;
   private FinishStatus finishStatus;
   private final IHub hub;
   private final Long idleTimeout;
   private final AtomicBoolean isFinishTimerRunning;
   private final Map<String, MeasurementValue> measurements;
   private String name;
   private final Span root;
   private final SpanByTimestampComparator spanByTimestampComparator;
   private volatile Timer timer;
   private final Object timerLock;
   private volatile TimerTask timerTask;
   private final TransactionFinishedCallback transactionFinishedCallback;
   private TransactionNameSource transactionNameSource;
   private final boolean trimEnd;
   private final boolean waitForChildren;

   public SentryTracer(TransactionContext var1, IHub var2) {
      this(var1, var2, (Date)null);
   }

   SentryTracer(TransactionContext var1, IHub var2, Date var3) {
      this(var1, var2, var3, false, (Long)null, false, (TransactionFinishedCallback)null);
   }

   SentryTracer(TransactionContext var1, IHub var2, Date var3, boolean var4, Long var5, boolean var6, TransactionFinishedCallback var7) {
      this.eventId = new SentryId();
      this.children = new CopyOnWriteArrayList();
      this.finishStatus = SentryTracer.FinishStatus.NOT_FINISHED;
      this.timer = null;
      this.timerLock = new Object();
      this.spanByTimestampComparator = new SpanByTimestampComparator();
      this.isFinishTimerRunning = new AtomicBoolean(false);
      Objects.requireNonNull(var1, "context is required");
      Objects.requireNonNull(var2, "hub is required");
      this.measurements = new ConcurrentHashMap();
      this.root = new Span(var1, this, var2, var3);
      this.name = var1.getName();
      this.hub = var2;
      this.waitForChildren = var4;
      this.idleTimeout = var5;
      this.trimEnd = var6;
      this.transactionFinishedCallback = var7;
      this.transactionNameSource = var1.getTransactionNameSource();
      if (var1.getBaggage() != null) {
         this.baggage = var1.getBaggage();
      } else {
         this.baggage = new Baggage(var2.getOptions().getLogger());
      }

      if (var5 != null) {
         this.timer = new Timer(true);
         this.scheduleFinish();
      }

   }

   public SentryTracer(TransactionContext var1, IHub var2, boolean var3, TransactionFinishedCallback var4) {
      this(var1, var2, (Date)null, var3, (Long)null, false, var4);
   }

   private void cancelTimer() {
      Object var2 = this.timerLock;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label122: {
         try {
            if (this.timerTask != null) {
               this.timerTask.cancel();
               this.isFinishTimerRunning.set(false);
               this.timerTask = null;
            }
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label122;
         }

         label119:
         try {
            return;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label119;
         }
      }

      while(true) {
         Throwable var1 = var10000;

         try {
            throw var1;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            continue;
         }
      }
   }

   private ISpan createChild(SpanId var1, String var2) {
      return this.createChild(var1, var2, (String)null, (Date)null);
   }

   private ISpan createChild(SpanId var1, String var2, String var3, Date var4) {
      if (this.root.isFinished()) {
         return NoOpSpan.getInstance();
      } else {
         Objects.requireNonNull(var1, "parentSpanId is required");
         Objects.requireNonNull(var2, "operation is required");
         this.cancelTimer();
         Span var5 = new Span(this.root.getTraceId(), var1, this, var2, this.hub, var4, new SentryTracer$$ExternalSyntheticLambda3(this));
         var5.setDescription(var3);
         this.children.add(var5);
         return var5;
      }
   }

   private ISpan createChild(String var1, String var2, Date var3) {
      if (this.root.isFinished()) {
         return NoOpSpan.getInstance();
      } else if (this.children.size() < this.hub.getOptions().getMaxSpans()) {
         return this.root.startChild(var1, var2, var3);
      } else {
         this.hub.getOptions().getLogger().log(SentryLevel.WARNING, "Span operation: %s, description: %s dropped due to limit reached. Returning NoOpSpan.", var1, var2);
         return NoOpSpan.getInstance();
      }
   }

   private boolean hasAllChildrenFinished() {
      ArrayList var1 = new ArrayList(this.children);
      if (!var1.isEmpty()) {
         Iterator var2 = var1.iterator();

         while(var2.hasNext()) {
            if (!((Span)var2.next()).isFinished()) {
               return false;
            }
         }
      }

      return true;
   }

   // $FF: synthetic method
   static void lambda$updateBaggageValues$3(AtomicReference var0, Scope var1) {
      var0.set(var1.getUser());
   }

   private void updateBaggageValues() {
      synchronized(this){}

      Throwable var10000;
      boolean var10001;
      label122: {
         try {
            if (this.baggage.isMutable()) {
               AtomicReference var2 = new AtomicReference();
               IHub var3 = this.hub;
               SentryTracer$$ExternalSyntheticLambda2 var1 = new SentryTracer$$ExternalSyntheticLambda2(var2);
               var3.configureScope(var1);
               this.baggage.setValuesFromTransaction(this, (User)var2.get(), this.hub.getOptions(), this.getSamplingDecision());
               this.baggage.freeze();
            }
         } catch (Throwable var15) {
            var10000 = var15;
            var10001 = false;
            break label122;
         }

         label119:
         try {
            return;
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label119;
         }
      }

      while(true) {
         Throwable var16 = var10000;

         try {
            throw var16;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            continue;
         }
      }
   }

   public void finish() {
      this.finish(this.getStatus());
   }

   public void finish(SpanStatus var1) {
      this.finishStatus = SentryTracer.FinishStatus.finishing(var1);
      if (!this.root.isFinished() && (!this.waitForChildren || this.hasAllChildrenFinished())) {
         if (Boolean.TRUE.equals(this.isSampled()) && Boolean.TRUE.equals(this.isProfileSampled())) {
            this.hub.getOptions().getTransactionProfiler().onTransactionFinish(this);
         }

         Long var2 = System.nanoTime();
         Double var3 = this.root.getHighPrecisionTimestamp(var2);
         Double var19 = var3;
         if (var3 == null) {
            var19 = DateUtils.dateToSeconds(DateUtils.getCurrentDateTime());
            var2 = null;
         }

         Iterator var4 = this.children.iterator();

         while(var4.hasNext()) {
            Span var22 = (Span)var4.next();
            if (!var22.isFinished()) {
               var22.setSpanFinishedCallback((SpanFinishedCallback)null);
               var22.finish(SpanStatus.DEADLINE_EXCEEDED, var19, var2);
            }
         }

         Double var26 = var19;
         Long var24 = var2;
         if (!this.children.isEmpty()) {
            var26 = var19;
            var24 = var2;
            if (this.trimEnd) {
               Span var6 = (Span)Collections.max(this.children, this.spanByTimestampComparator);
               Double var5 = var6.getTimestamp();
               var26 = var19;
               var24 = var2;
               if (var5 != null) {
                  var26 = var19;
                  var24 = var2;
                  if (var19 > var5) {
                     var24 = var6.getEndNanos();
                     var26 = var5;
                  }
               }
            }
         }

         this.root.finish(this.finishStatus.spanStatus, var26, var24);
         this.hub.configureScope(new SentryTracer$$ExternalSyntheticLambda1(this));
         SentryTransaction var20 = new SentryTransaction(this);
         TransactionFinishedCallback var23 = this.transactionFinishedCallback;
         if (var23 != null) {
            var23.execute(this);
         }

         if (this.timer != null) {
            label367: {
               Object var25 = this.timerLock;
               synchronized(var25){}

               Throwable var10000;
               boolean var10001;
               label349: {
                  try {
                     if (this.timer != null) {
                        this.timer.cancel();
                        this.timer = null;
                     }
                  } catch (Throwable var18) {
                     var10000 = var18;
                     var10001 = false;
                     break label349;
                  }

                  label346:
                  try {
                     break label367;
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label346;
                  }
               }

               while(true) {
                  Throwable var21 = var10000;

                  try {
                     throw var21;
                  } catch (Throwable var16) {
                     var10000 = var16;
                     var10001 = false;
                     continue;
                  }
               }
            }
         }

         if (this.children.isEmpty() && this.idleTimeout != null) {
            return;
         }

         var20.getMeasurements().putAll(this.measurements);
         this.hub.captureTransaction(var20, this.traceContext(), (Hint)null);
      }

   }

   public List<Span> getChildren() {
      return this.children;
   }

   public Object getData(String var1) {
      return this.root.getData(var1);
   }

   public Map<String, Object> getData() {
      return this.root.getData();
   }

   public String getDescription() {
      return this.root.getDescription();
   }

   public SentryId getEventId() {
      return this.eventId;
   }

   public Double getHighPrecisionTimestamp() {
      return this.root.getHighPrecisionTimestamp();
   }

   public Span getLatestActiveSpan() {
      ArrayList var2 = new ArrayList(this.children);
      if (!var2.isEmpty()) {
         for(int var1 = var2.size() - 1; var1 >= 0; --var1) {
            if (!((Span)var2.get(var1)).isFinished()) {
               return (Span)var2.get(var1);
            }
         }
      }

      return null;
   }

   Map<String, MeasurementValue> getMeasurements() {
      return this.measurements;
   }

   public String getName() {
      return this.name;
   }

   public String getOperation() {
      return this.root.getOperation();
   }

   Span getRoot() {
      return this.root;
   }

   public TracesSamplingDecision getSamplingDecision() {
      return this.root.getSamplingDecision();
   }

   public SpanContext getSpanContext() {
      return this.root.getSpanContext();
   }

   public List<Span> getSpans() {
      return this.children;
   }

   public Date getStartTimestamp() {
      return this.root.getStartTimestamp();
   }

   public SpanStatus getStatus() {
      return this.root.getStatus();
   }

   public String getTag(String var1) {
      return this.root.getTag(var1);
   }

   public Throwable getThrowable() {
      return this.root.getThrowable();
   }

   Timer getTimer() {
      return this.timer;
   }

   TimerTask getTimerTask() {
      return this.timerTask;
   }

   public Double getTimestamp() {
      return this.root.getTimestamp();
   }

   public TransactionNameSource getTransactionNameSource() {
      return this.transactionNameSource;
   }

   AtomicBoolean isFinishTimerRunning() {
      return this.isFinishTimerRunning;
   }

   public boolean isFinished() {
      return this.root.isFinished();
   }

   public Boolean isProfileSampled() {
      return this.root.isProfileSampled();
   }

   public Boolean isSampled() {
      return this.root.isSampled();
   }

   // $FF: synthetic method
   public void lambda$createChild$0$io_sentry_SentryTracer/* $FF was: lambda$createChild$0$io-sentry-SentryTracer*/(Span var1) {
      FinishStatus var2 = this.finishStatus;
      if (this.idleTimeout != null) {
         if (!this.waitForChildren || this.hasAllChildrenFinished()) {
            this.scheduleFinish();
         }
      } else if (var2.isFinishing) {
         this.finish(var2.spanStatus);
      }

   }

   // $FF: synthetic method
   public void lambda$finish$1$io_sentry_SentryTracer/* $FF was: lambda$finish$1$io-sentry-SentryTracer*/(Scope var1, ITransaction var2) {
      if (var2 == this) {
         var1.clearTransaction();
      }

   }

   // $FF: synthetic method
   public void lambda$finish$2$io_sentry_SentryTracer/* $FF was: lambda$finish$2$io-sentry-SentryTracer*/(Scope var1) {
      var1.withTransaction(new SentryTracer$$ExternalSyntheticLambda0(this, var1));
   }

   public void scheduleFinish() {
      Object var1 = this.timerLock;
      synchronized(var1){}

      Throwable var10000;
      boolean var10001;
      label122: {
         try {
            this.cancelTimer();
            if (this.timer != null) {
               this.isFinishTimerRunning.set(true);
               TimerTask var2 = new TimerTask(this) {
                  final SentryTracer this$0;

                  {
                     this.this$0 = var1;
                  }

                  public void run() {
                     SpanStatus var1 = this.this$0.getStatus();
                     SentryTracer var2 = this.this$0;
                     if (var1 == null) {
                        var1 = SpanStatus.OK;
                     }

                     var2.finish(var1);
                     this.this$0.isFinishTimerRunning.set(false);
                  }
               };
               this.timerTask = var2;
               this.timer.schedule(this.timerTask, this.idleTimeout);
            }
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label122;
         }

         label119:
         try {
            return;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label119;
         }
      }

      while(true) {
         Throwable var15 = var10000;

         try {
            throw var15;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            continue;
         }
      }
   }

   public void setData(String var1, Object var2) {
      if (!this.root.isFinished()) {
         this.root.setData(var1, var2);
      }
   }

   public void setDescription(String var1) {
      if (!this.root.isFinished()) {
         this.root.setDescription(var1);
      }
   }

   public void setMeasurement(String var1, Number var2) {
      if (!this.root.isFinished()) {
         this.measurements.put(var1, new MeasurementValue(var2, (String)null));
      }
   }

   public void setMeasurement(String var1, Number var2, MeasurementUnit var3) {
      if (!this.root.isFinished()) {
         this.measurements.put(var1, new MeasurementValue(var2, var3.apiName()));
      }
   }

   public void setName(String var1) {
      if (!this.root.isFinished()) {
         this.name = var1;
      }
   }

   public void setName(String var1, TransactionNameSource var2) {
      this.setName(var1);
      this.transactionNameSource = var2;
   }

   public void setOperation(String var1) {
      if (!this.root.isFinished()) {
         this.root.setOperation(var1);
      }
   }

   public void setStatus(SpanStatus var1) {
      if (!this.root.isFinished()) {
         this.root.setStatus(var1);
      }
   }

   public void setTag(String var1, String var2) {
      if (!this.root.isFinished()) {
         this.root.setTag(var1, var2);
      }
   }

   public void setThrowable(Throwable var1) {
      if (!this.root.isFinished()) {
         this.root.setThrowable(var1);
      }
   }

   ISpan startChild(SpanId var1, String var2, String var3) {
      ISpan var4 = this.createChild(var1, var2);
      var4.setDescription(var3);
      return var4;
   }

   ISpan startChild(SpanId var1, String var2, String var3, Date var4) {
      return this.createChild(var1, var2, var3, var4);
   }

   public ISpan startChild(String var1) {
      String var2 = (String)null;
      return this.startChild(var1, (String)null);
   }

   public ISpan startChild(String var1, String var2) {
      return this.createChild(var1, var2, (Date)null);
   }

   public ISpan startChild(String var1, String var2, Date var3) {
      return this.createChild(var1, var2, var3);
   }

   public BaggageHeader toBaggageHeader(List<String> var1) {
      if (this.hub.getOptions().isTraceSampling()) {
         this.updateBaggageValues();
         return BaggageHeader.fromBaggageAndOutgoingHeader(this.baggage, var1);
      } else {
         return null;
      }
   }

   public SentryTraceHeader toSentryTrace() {
      return this.root.toSentryTrace();
   }

   public TraceContext traceContext() {
      if (this.hub.getOptions().isTraceSampling()) {
         this.updateBaggageValues();
         return this.baggage.toTraceContext();
      } else {
         return null;
      }
   }

   private static final class FinishStatus {
      static final FinishStatus NOT_FINISHED = notFinished();
      private final boolean isFinishing;
      private final SpanStatus spanStatus;

      private FinishStatus(boolean var1, SpanStatus var2) {
         this.isFinishing = var1;
         this.spanStatus = var2;
      }

      static FinishStatus finishing(SpanStatus var0) {
         return new FinishStatus(true, var0);
      }

      private static FinishStatus notFinished() {
         return new FinishStatus(false, (SpanStatus)null);
      }
   }

   private static final class SpanByTimestampComparator implements Comparator<Span> {
      private SpanByTimestampComparator() {
      }

      // $FF: synthetic method
      SpanByTimestampComparator(Object var1) {
         this();
      }

      public int compare(Span var1, Span var2) {
         Double var3 = var1.getHighPrecisionTimestamp();
         Double var4 = var2.getHighPrecisionTimestamp();
         if (var3 == null) {
            return -1;
         } else {
            return var4 == null ? 1 : var3.compareTo(var4);
         }
      }
   }
}
