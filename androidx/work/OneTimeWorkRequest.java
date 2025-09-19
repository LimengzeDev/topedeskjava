package androidx.work;

import android.os.Build.VERSION;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class OneTimeWorkRequest extends WorkRequest {
   OneTimeWorkRequest(Builder var1) {
      super(var1.mId, var1.mWorkSpec, var1.mTags);
   }

   public static OneTimeWorkRequest from(Class<? extends ListenableWorker> var0) {
      return (OneTimeWorkRequest)(new Builder(var0)).build();
   }

   public static List<OneTimeWorkRequest> from(List<Class<? extends ListenableWorker>> var0) {
      ArrayList var1 = new ArrayList(var0.size());
      Iterator var2 = var0.iterator();

      while(var2.hasNext()) {
         var1.add((new Builder((Class)var2.next())).build());
      }

      return var1;
   }

   public static final class Builder extends WorkRequest.Builder<Builder, OneTimeWorkRequest> {
      public Builder(Class<? extends ListenableWorker> var1) {
         super(var1);
         this.mWorkSpec.inputMergerClassName = OverwritingInputMerger.class.getName();
      }

      OneTimeWorkRequest buildInternal() {
         if (this.mBackoffCriteriaSet && VERSION.SDK_INT >= 23 && this.mWorkSpec.constraints.requiresDeviceIdle()) {
            throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
         } else if (this.mWorkSpec.runInForeground && VERSION.SDK_INT >= 23 && this.mWorkSpec.constraints.requiresDeviceIdle()) {
            throw new IllegalArgumentException("Cannot run in foreground with an idle mode constraint");
         } else {
            return new OneTimeWorkRequest(this);
         }
      }

      Builder getThis() {
         return this;
      }

      public Builder setInputMerger(Class<? extends InputMerger> var1) {
         this.mWorkSpec.inputMergerClassName = var1.getName();
         return this;
      }
   }
}
