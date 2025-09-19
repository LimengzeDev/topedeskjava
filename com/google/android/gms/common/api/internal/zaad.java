package com.google.android.gms.common.api.internal;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

final class zaad implements OnCompleteListener<TResult> {
   private final zaab zafn;
   private final TaskCompletionSource zafo;

   zaad(zaab var1, TaskCompletionSource var2) {
      this.zafn = var1;
      this.zafo = var2;
   }

   public final void onComplete(Task<TResult> var1) {
      zaab.zab(this.zafn).remove(this.zafo);
   }
}
