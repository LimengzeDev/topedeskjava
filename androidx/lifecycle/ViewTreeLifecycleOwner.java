package androidx.lifecycle;

import android.view.View;
import android.view.ViewParent;
import androidx.lifecycle.runtime.R;

public class ViewTreeLifecycleOwner {
   private ViewTreeLifecycleOwner() {
   }

   public static LifecycleOwner get(View var0) {
      LifecycleOwner var1 = (LifecycleOwner)var0.getTag(R.id.view_tree_lifecycle_owner);
      if (var1 != null) {
         return var1;
      } else {
         for(ViewParent var2 = var0.getParent(); var1 == null && var2 instanceof View; var2 = var0.getParent()) {
            var0 = (View)var2;
            var1 = (LifecycleOwner)var0.getTag(R.id.view_tree_lifecycle_owner);
         }

         return var1;
      }
   }

   public static void set(View var0, LifecycleOwner var1) {
      var0.setTag(R.id.view_tree_lifecycle_owner, var1);
   }
}
