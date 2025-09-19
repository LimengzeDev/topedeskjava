package androidx.viewbinding;

import android.view.View;
import android.view.ViewGroup;

public class ViewBindings {
   private ViewBindings() {
   }

   public static <T extends View> T findChildViewById(View var0, int var1) {
      if (!(var0 instanceof ViewGroup)) {
         return null;
      } else {
         ViewGroup var4 = (ViewGroup)var0;
         int var3 = var4.getChildCount();

         for(int var2 = 0; var2 < var3; ++var2) {
            var0 = var4.getChildAt(var2).findViewById(var1);
            if (var0 != null) {
               return var0;
            }
         }

         return null;
      }
   }
}
