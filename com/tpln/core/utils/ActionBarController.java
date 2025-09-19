package com.tpln.core.utils;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tpln.core.base.widget.actionbar.TpActionBar;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH&¨\u0006\r"},
   d2 = {"Lcom/tpln/core/utils/ActionBarController;", "Lcom/tpln/core/utils/HeaderController;", "getHeaderLayoutBinding", "", "headerContent", "Landroid/widget/FrameLayout;", "getHeaderView", "Landroid/view/View;", "Landroid/view/ViewGroup;", "onCreateActionBar", "Lcom/tpln/core/base/widget/actionbar/TpActionBar;", "builder", "Lcom/tpln/core/base/widget/actionbar/TpActionBar$Builder;", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public interface ActionBarController extends HeaderController {
   Void getHeaderLayoutBinding(FrameLayout var1);

   View getHeaderView(ViewGroup var1);

   TpActionBar onCreateActionBar(TpActionBar.Builder var1);

   @Metadata(
      k = 3,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class DefaultImpls {
      public static Void getHeaderLayoutBinding(ActionBarController var0, FrameLayout var1) {
         Intrinsics.checkNotNullParameter(var1, "headerContent");
         return null;
      }

      public static View getHeaderView(ActionBarController var0, ViewGroup var1) {
         Intrinsics.checkNotNullParameter(var1, "headerContent");
         return var0.onCreateActionBar(new TpActionBar.Builder(var1)).get();
      }
   }
}
