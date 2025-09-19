package com.tpln.core.utils;

import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import com.tpln.core.R.dimen;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000F\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a#\u0010\n\u001a\u00020\u000b2\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0010\u001a\u001c\u0010\u0000\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\rH\u0007\u001a\u001e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\r\u001a\u0006\u0010\u001b\u001a\u00020\u0016\"\u001a\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u001c"},
   d2 = {"interceptFastClick", "Ljava/util/WeakHashMap;", "", "", "mLayoutInflater", "Landroid/view/LayoutInflater;", "getMLayoutInflater", "()Landroid/view/LayoutInflater;", "setMLayoutInflater", "(Landroid/view/LayoutInflater;)V", "inflateView", "Landroid/view/View;", "layoutResId", "", "rootView", "Landroid/view/ViewGroup;", "(Ljava/lang/Integer;Landroid/view/ViewGroup;)Landroid/view/View;", "", "obj", "", "spaceTime", "setGridOrListViewHeightBasedOnChildren", "", "listView", "Landroid/widget/GridView;", "numColumns", "verticalSpacing", "updateLayoutInflater", "core_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class ViewUtilsKt {
   private static final WeakHashMap<String, Long> interceptFastClick;
   private static LayoutInflater mLayoutInflater;

   static {
      Application var0 = AppManagerKt.getApplication();
      Context var1;
      if (var0 != null) {
         var1 = var0.getApplicationContext();
      } else {
         var1 = null;
      }

      mLayoutInflater = LayoutInflater.from(var1);
      interceptFastClick = new WeakHashMap();
   }

   public static final LayoutInflater getMLayoutInflater() {
      return mLayoutInflater;
   }

   public static final View inflateView(Integer var0, ViewGroup var1) {
      Object var3 = null;
      View var6;
      if (var0 != null) {
         int var2 = ((Number)var0).intValue();
         LayoutInflater var4 = mLayoutInflater;
         View var5;
         if (var4 != null) {
            var5 = var4.inflate(var2, var1, false);
         } else {
            var5 = null;
         }

         var6 = var5;
         if (var5 != null) {
            return var6;
         }
      }

      Application var7 = AppManagerKt.getApplication();
      Context var8 = (Context)var3;
      if (var7 != null) {
         var8 = var7.getApplicationContext();
      }

      var6 = new View(var8);
      return var6;
   }

   // $FF: synthetic method
   public static View inflateView$default(Integer var0, ViewGroup var1, int var2, Object var3) {
      if ((var2 & 2) != 0) {
         var1 = null;
      }

      return inflateView(var0, var1);
   }

   public static final boolean interceptFastClick(Object var0) {
      return interceptFastClick$default(var0, 0, 2, (Object)null);
   }

   public static final boolean interceptFastClick(Object var0, int var1) {
      boolean var4 = false;
      boolean var5 = false;
      if (var0 != null) {
         long var2 = System.currentTimeMillis();
         WeakHashMap var8 = interceptFastClick;
         Long var7 = (Long)var8.get(String.valueOf(System.identityHashCode(var0)));
         Long var6 = var7;
         if (var7 == null) {
            var6 = 0L;
         }

         Intrinsics.checkNotNullExpressionValue(var6, "interceptFastClick[Syste…ode(obj).toString()] ?: 0");
         var4 = var5;
         if (var2 - ((Number)var6).longValue() >= (long)var1) {
            var4 = true;
         }

         ((Map)var8).put(String.valueOf(System.identityHashCode(var0)), var2);
      }

      return var4;
   }

   // $FF: synthetic method
   public static boolean interceptFastClick$default(Object var0, int var1, int var2, Object var3) {
      if ((var2 & 2) != 0) {
         var1 = 1000;
      }

      return interceptFastClick(var0, var1);
   }

   public static final void setGridOrListViewHeightBasedOnChildren(GridView var0, int var1, int var2) {
      Intrinsics.checkNotNullParameter(var0, "listView");
      ListAdapter var6 = var0.getAdapter();
      if (var6 != null) {
         int var5 = var6.getCount() - 1;
         int var4 = 0;

         int var3;
         for(var3 = 0; var4 < var5; var4 += var1) {
            View var7 = var6.getView(var4, (View)null, (ViewGroup)var0);
            var7.measure(0, 0);
            var3 += var7.getMeasuredHeight() + var2;
         }

         ViewGroup.LayoutParams var8 = var0.getLayoutParams();
         var2 = var3 - var2;
         var8.height = var2;
         if (var1 >= var5) {
            label22: {
               Application var9 = AppManagerKt.getApplication();
               if (var9 != null) {
                  Resources var10 = var9.getResources();
                  if (var10 != null) {
                     var1 = var10.getDimensionPixelOffset(dimen.dp_4);
                     break label22;
                  }
               }

               var1 = 8;
            }

            var8.height = var3 + var1;
         } else {
            var8.height = var2;
         }

         var0.setLayoutParams(var8);
      }
   }

   public static final void setMLayoutInflater(LayoutInflater var0) {
      mLayoutInflater = var0;
   }

   public static final void updateLayoutInflater() {
      Application var0 = AppManagerKt.getApplication();
      Context var1;
      if (var0 != null) {
         var1 = var0.getApplicationContext();
      } else {
         var1 = null;
      }

      mLayoutInflater = LayoutInflater.from(var1);
   }
}
