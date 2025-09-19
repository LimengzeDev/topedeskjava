package androidx.activity.result;

import androidx.activity.result.contract.ActivityResultContract;
import androidx.core.app.ActivityOptionsCompat;

public abstract class ActivityResultLauncher<I> {
   public abstract ActivityResultContract<I, ?> getContract();

   public void launch(I var1) {
      this.launch(var1, (ActivityOptionsCompat)null);
   }

   public abstract void launch(I var1, ActivityOptionsCompat var2);

   public abstract void unregister();
}
