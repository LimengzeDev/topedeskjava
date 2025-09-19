package androidx.activity.result;

import androidx.activity.result.contract.ActivityResultContract;

public interface ActivityResultCaller {
   <I, O> ActivityResultLauncher<I> registerForActivityResult(ActivityResultContract<I, O> var1, ActivityResultCallback<O> var2);

   <I, O> ActivityResultLauncher<I> registerForActivityResult(ActivityResultContract<I, O> var1, ActivityResultRegistry var2, ActivityResultCallback<O> var3);
}
