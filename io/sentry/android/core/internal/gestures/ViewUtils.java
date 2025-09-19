package io.sentry.android.core.internal.gestures;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ScrollView;
import androidx.core.view.ScrollingView;
import io.sentry.util.Objects;
import java.util.ArrayDeque;

final class ViewUtils {
   static View findTarget(View var0, float var1, float var2, ViewTargetSelector var3) {
      ArrayDeque var7 = new ArrayDeque();
      var7.add(var0);
      int[] var8 = new int[2];
      View var5 = null;

      while(true) {
         View var6;
         do {
            if (var7.size() <= 0) {
               return var5;
            }

            var6 = (View)Objects.requireNonNull((View)var7.poll(), "view is required");
            var0 = var5;
            if (var3.select(var6)) {
               if (var3.skipChildren()) {
                  return var6;
               }

               var0 = var6;
            }

            var5 = var0;
         } while(!(var6 instanceof ViewGroup));

         ViewGroup var9 = (ViewGroup)var6;
         int var4 = 0;

         while(true) {
            var5 = var0;
            if (var4 >= var9.getChildCount()) {
               break;
            }

            var5 = var9.getChildAt(var4);
            if (touchWithinBounds(var5, var1, var2, var8)) {
               var7.add(var5);
            }

            ++var4;
         }
      }
   }

   static String getResourceId(View var0) throws Resources.NotFoundException {
      int var1 = var0.getId();
      Resources var2 = var0.getContext().getResources();
      String var3;
      if (var2 != null) {
         var3 = var2.getResourceEntryName(var1);
      } else {
         var3 = "";
      }

      return var3;
   }

   static String getResourceIdWithFallback(View var0) {
      int var1 = var0.getId();

      try {
         String var4 = getResourceId(var0);
         return var4;
      } catch (Resources.NotFoundException var2) {
         StringBuilder var3 = new StringBuilder();
         var3.append("0x");
         var3.append(Integer.toString(var1, 16));
         return var3.toString();
      }
   }

   private static boolean isJetpackScrollingView(View var0, boolean var1) {
      return !var1 ? false : ScrollingView.class.isAssignableFrom(var0.getClass());
   }

   static boolean isViewScrollable(View var0, boolean var1) {
      if ((isJetpackScrollingView(var0, var1) || AbsListView.class.isAssignableFrom(var0.getClass()) || ScrollView.class.isAssignableFrom(var0.getClass())) && var0.getVisibility() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   static boolean isViewTappable(View var0) {
      boolean var1;
      if (var0.isClickable() && var0.getVisibility() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static boolean touchWithinBounds(View var0, float var1, float var2, int[] var3) {
      var0.getLocationOnScreen(var3);
      boolean var9 = false;
      int var7 = var3[0];
      int var5 = var3[1];
      int var4 = var0.getWidth();
      int var6 = var0.getHeight();
      boolean var8 = var9;
      if (!(var1 < (float)var7)) {
         var8 = var9;
         if (!(var1 > (float)(var7 + var4))) {
            var8 = var9;
            if (!(var2 < (float)var5)) {
               var8 = var9;
               if (!(var2 > (float)(var5 + var6))) {
                  var8 = true;
               }
            }
         }
      }

      return var8;
   }
}
