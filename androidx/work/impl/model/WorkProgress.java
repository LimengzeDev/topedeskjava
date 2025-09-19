package androidx.work.impl.model;

import androidx.work.Data;

public class WorkProgress {
   public final Data mProgress;
   public final String mWorkSpecId;

   public WorkProgress(String var1, Data var2) {
      this.mWorkSpecId = var1;
      this.mProgress = var2;
   }
}
