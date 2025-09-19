package androidx.databinding.adapters;

import android.widget.TabHost;
import androidx.databinding.InverseBindingListener;

public class TabHostBindingAdapter {
   public static int getCurrentTab(TabHost var0) {
      return var0.getCurrentTab();
   }

   public static String getCurrentTabTag(TabHost var0) {
      return var0.getCurrentTabTag();
   }

   public static void setCurrentTab(TabHost var0, int var1) {
      if (var0.getCurrentTab() != var1) {
         var0.setCurrentTab(var1);
      }

   }

   public static void setCurrentTabTag(TabHost var0, String var1) {
      String var2 = var0.getCurrentTabTag();
      if (var2 != null && !var2.equals(var1) || var2 == null && var1 != null) {
         var0.setCurrentTabByTag(var1);
      }

   }

   public static void setListeners(TabHost var0, TabHost.OnTabChangeListener var1, InverseBindingListener var2) {
      if (var2 == null) {
         var0.setOnTabChangedListener(var1);
      } else {
         var0.setOnTabChangedListener(new TabHost.OnTabChangeListener(var1, var2) {
            final InverseBindingListener val$attrChange;
            final TabHost.OnTabChangeListener val$listener;

            {
               this.val$listener = var1;
               this.val$attrChange = var2;
            }

            public void onTabChanged(String var1) {
               TabHost.OnTabChangeListener var2 = this.val$listener;
               if (var2 != null) {
                  var2.onTabChanged(var1);
               }

               this.val$attrChange.onChange();
            }
         });
      }

   }
}
