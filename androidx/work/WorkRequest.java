package androidx.work;

import androidx.work.impl.model.WorkSpec;
import java.time.Duration;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

public abstract class WorkRequest {
   public static final long DEFAULT_BACKOFF_DELAY_MILLIS = 30000L;
   public static final long MAX_BACKOFF_MILLIS = 18000000L;
   public static final long MIN_BACKOFF_MILLIS = 10000L;
   private UUID mId;
   private Set<String> mTags;
   private WorkSpec mWorkSpec;

   protected WorkRequest(UUID var1, WorkSpec var2, Set<String> var3) {
      this.mId = var1;
      this.mWorkSpec = var2;
      this.mTags = var3;
   }

   public UUID getId() {
      return this.mId;
   }

   public String getStringId() {
      return this.mId.toString();
   }

   public Set<String> getTags() {
      return this.mTags;
   }

   public WorkSpec getWorkSpec() {
      return this.mWorkSpec;
   }

   public abstract static class Builder<B extends Builder<?, ?>, W extends WorkRequest> {
      boolean mBackoffCriteriaSet = false;
      UUID mId = UUID.randomUUID();
      Set<String> mTags = new HashSet();
      WorkSpec mWorkSpec;
      Class<? extends ListenableWorker> mWorkerClass;

      Builder(Class<? extends ListenableWorker> var1) {
         this.mWorkerClass = var1;
         this.mWorkSpec = new WorkSpec(this.mId.toString(), var1.getName());
         this.addTag(var1.getName());
      }

      public final B addTag(String var1) {
         this.mTags.add(var1);
         return this.getThis();
      }

      public final W build() {
         WorkRequest var2 = this.buildInternal();
         this.mId = UUID.randomUUID();
         WorkSpec var1 = new WorkSpec(this.mWorkSpec);
         this.mWorkSpec = var1;
         var1.id = this.mId.toString();
         return var2;
      }

      abstract W buildInternal();

      abstract B getThis();

      public final B keepResultsForAtLeast(long var1, TimeUnit var3) {
         this.mWorkSpec.minimumRetentionDuration = var3.toMillis(var1);
         return this.getThis();
      }

      public final B keepResultsForAtLeast(Duration var1) {
         this.mWorkSpec.minimumRetentionDuration = var1.toMillis();
         return this.getThis();
      }

      public final B setBackoffCriteria(BackoffPolicy var1, long var2, TimeUnit var4) {
         this.mBackoffCriteriaSet = true;
         this.mWorkSpec.backoffPolicy = var1;
         this.mWorkSpec.setBackoffDelayDuration(var4.toMillis(var2));
         return this.getThis();
      }

      public final B setBackoffCriteria(BackoffPolicy var1, Duration var2) {
         this.mBackoffCriteriaSet = true;
         this.mWorkSpec.backoffPolicy = var1;
         this.mWorkSpec.setBackoffDelayDuration(var2.toMillis());
         return this.getThis();
      }

      public final B setConstraints(Constraints var1) {
         this.mWorkSpec.constraints = var1;
         return this.getThis();
      }

      public B setInitialDelay(long var1, TimeUnit var3) {
         this.mWorkSpec.initialDelay = var3.toMillis(var1);
         return this.getThis();
      }

      public B setInitialDelay(Duration var1) {
         this.mWorkSpec.initialDelay = var1.toMillis();
         return this.getThis();
      }

      public final B setInitialRunAttemptCount(int var1) {
         this.mWorkSpec.runAttemptCount = var1;
         return this.getThis();
      }

      public final B setInitialState(WorkInfo.State var1) {
         this.mWorkSpec.state = var1;
         return this.getThis();
      }

      public final B setInputData(Data var1) {
         this.mWorkSpec.input = var1;
         return this.getThis();
      }

      public final B setPeriodStartTime(long var1, TimeUnit var3) {
         this.mWorkSpec.periodStartTime = var3.toMillis(var1);
         return this.getThis();
      }

      public final B setScheduleRequestedAt(long var1, TimeUnit var3) {
         this.mWorkSpec.scheduleRequestedAt = var3.toMillis(var1);
         return this.getThis();
      }
   }
}
