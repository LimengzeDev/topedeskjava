package androidx.lifecycle;

import android.view.View;
import android.view.ViewParent;
import androidx.lifecycle.viewmodel.R;

public class ViewTreeViewModelStoreOwner {
   private ViewTreeViewModelStoreOwner() {
   }

   public static ViewModelStoreOwner get(View var0) {
      ViewModelStoreOwner var1 = (ViewModelStoreOwner)var0.getTag(R.id.view_tree_view_model_store_owner);
      if (var1 != null) {
         return var1;
      } else {
         for(ViewParent var2 = var0.getParent(); var1 == null && var2 instanceof View; var2 = var0.getParent()) {
            var0 = (View)var2;
            var1 = (ViewModelStoreOwner)var0.getTag(R.id.view_tree_view_model_store_owner);
         }

         return var1;
      }
   }

   public static void set(View var0, ViewModelStoreOwner var1) {
      var0.setTag(R.id.view_tree_view_model_store_owner, var1);
   }
}
