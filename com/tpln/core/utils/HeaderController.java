package com.tpln.core.utils;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\bH\u0016¨\u0006\t"},
   d2 = {"Lcom/tpln/core/utils/HeaderController;", "", "getHeaderLayoutBinding", "Landroidx/databinding/ViewDataBinding;", "headerContent", "Landroid/widget/FrameLayout;", "getHeaderView", "Landroid/view/View;", "Landroid/view/ViewGroup;", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public interface HeaderController {
   ViewDataBinding getHeaderLayoutBinding(FrameLayout var1);

   View getHeaderView(ViewGroup var1);

   @Metadata(
      k = 3,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class DefaultImpls {
      public static ViewDataBinding getHeaderLayoutBinding(HeaderController var0, FrameLayout var1) {
         Intrinsics.checkNotNullParameter(var1, "headerContent");
         return null;
      }

      public static View getHeaderView(HeaderController var0, ViewGroup var1) {
         Intrinsics.checkNotNullParameter(var1, "headerContent");
         return null;
      }
   }
}
