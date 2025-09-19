package androidx.work;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

public final class WorkInfo {
   private UUID mId;
   private Data mOutputData;
   private Data mProgress;
   private int mRunAttemptCount;
   private State mState;
   private Set<String> mTags;

   public WorkInfo(UUID var1, State var2, Data var3, List<String> var4, Data var5, int var6) {
      this.mId = var1;
      this.mState = var2;
      this.mOutputData = var3;
      this.mTags = new HashSet(var4);
      this.mProgress = var5;
      this.mRunAttemptCount = var6;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         WorkInfo var2 = (WorkInfo)var1;
         if (this.mRunAttemptCount != var2.mRunAttemptCount) {
            return false;
         } else if (!this.mId.equals(var2.mId)) {
            return false;
         } else if (this.mState != var2.mState) {
            return false;
         } else if (!this.mOutputData.equals(var2.mOutputData)) {
            return false;
         } else {
            return !this.mTags.equals(var2.mTags) ? false : this.mProgress.equals(var2.mProgress);
         }
      } else {
         return false;
      }
   }

   public UUID getId() {
      return this.mId;
   }

   public Data getOutputData() {
      return this.mOutputData;
   }

   public Data getProgress() {
      return this.mProgress;
   }

   public int getRunAttemptCount() {
      return this.mRunAttemptCount;
   }

   public State getState() {
      return this.mState;
   }

   public Set<String> getTags() {
      return this.mTags;
   }

   public int hashCode() {
      return ((((this.mId.hashCode() * 31 + this.mState.hashCode()) * 31 + this.mOutputData.hashCode()) * 31 + this.mTags.hashCode()) * 31 + this.mProgress.hashCode()) * 31 + this.mRunAttemptCount;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("WorkInfo{mId='");
      var1.append(this.mId);
      var1.append('\'');
      var1.append(", mState=");
      var1.append(this.mState);
      var1.append(", mOutputData=");
      var1.append(this.mOutputData);
      var1.append(", mTags=");
      var1.append(this.mTags);
      var1.append(", mProgress=");
      var1.append(this.mProgress);
      var1.append('}');
      return var1.toString();
   }

   public static enum State {
      private static final State[] $VALUES;
      BLOCKED,
      CANCELLED,
      ENQUEUED,
      FAILED,
      RUNNING,
      SUCCEEDED;

      static {
         State var1 = new State("ENQUEUED", 0);
         ENQUEUED = var1;
         State var0 = new State("RUNNING", 1);
         RUNNING = var0;
         State var2 = new State("SUCCEEDED", 2);
         SUCCEEDED = var2;
         State var4 = new State("FAILED", 3);
         FAILED = var4;
         State var3 = new State("BLOCKED", 4);
         BLOCKED = var3;
         State var5 = new State("CANCELLED", 5);
         CANCELLED = var5;
         $VALUES = new State[]{var1, var0, var2, var4, var3, var5};
      }

      public boolean isFinished() {
         boolean var1;
         if (this != SUCCEEDED && this != FAILED && this != CANCELLED) {
            var1 = false;
         } else {
            var1 = true;
         }

         return var1;
      }
   }
}
