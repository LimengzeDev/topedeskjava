package androidx.databinding.adapters;

import android.widget.AbsListView;

public class AbsListViewBindingAdapter {
   public static void setOnScroll(AbsListView var0, OnScroll var1, OnScrollStateChanged var2) {
      var0.setOnScrollListener(new AbsListView.OnScrollListener(var2, var1) {
         final OnScroll val$scrollListener;
         final OnScrollStateChanged val$scrollStateListener;

         {
            this.val$scrollStateListener = var1;
            this.val$scrollListener = var2;
         }

         public void onScroll(AbsListView var1, int var2, int var3, int var4) {
            OnScroll var5 = this.val$scrollListener;
            if (var5 != null) {
               var5.onScroll(var1, var2, var3, var4);
            }

         }

         public void onScrollStateChanged(AbsListView var1, int var2) {
            OnScrollStateChanged var3 = this.val$scrollStateListener;
            if (var3 != null) {
               var3.onScrollStateChanged(var1, var2);
            }

         }
      });
   }

   public interface OnScroll {
      void onScroll(AbsListView var1, int var2, int var3, int var4);
   }

   public interface OnScrollStateChanged {
      void onScrollStateChanged(AbsListView var1, int var2);
   }
}
