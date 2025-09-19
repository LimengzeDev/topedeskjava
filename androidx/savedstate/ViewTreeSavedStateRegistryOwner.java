package androidx.savedstate;

import android.view.View;
import android.view.ViewParent;

public final class ViewTreeSavedStateRegistryOwner {
   private ViewTreeSavedStateRegistryOwner() {
   }

   public static SavedStateRegistryOwner get(View var0) {
      SavedStateRegistryOwner var1 = (SavedStateRegistryOwner)var0.getTag(R.id.view_tree_saved_state_registry_owner);
      if (var1 != null) {
         return var1;
      } else {
         for(ViewParent var2 = var0.getParent(); var1 == null && var2 instanceof View; var2 = var0.getParent()) {
            var0 = (View)var2;
            var1 = (SavedStateRegistryOwner)var0.getTag(R.id.view_tree_saved_state_registry_owner);
         }

         return var1;
      }
   }

   public static void set(View var0, SavedStateRegistryOwner var1) {
      var0.setTag(R.id.view_tree_saved_state_registry_owner, var1);
   }
}
