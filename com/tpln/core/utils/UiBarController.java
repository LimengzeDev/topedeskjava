package com.tpln.core.utils;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.core.R.color;
import com.tpln.core.R.drawable;
import com.tpln.core.R.layout;
import com.tpln.core.R.string;
import com.tpln.core.databinding.ViewNavigationBarBinding;
import com.tpln.core.exts.ViewKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\nH\u0016J\u0010\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\b\u0010\u0012\u001a\u00020\u0010H\u0016J\b\u0010\u0013\u001a\u00020\u0010H\u0016J\b\u0010\u0014\u001a\u00020\u0010H\u0016J\b\u0010\u0015\u001a\u00020\u0010H\u0016J\b\u0010\u0016\u001a\u00020\u0007H\u0016¨\u0006\u0017"},
   d2 = {"Lcom/tpln/core/utils/UiBarController;", "Lcom/tpln/core/utils/HeaderController;", "getHeaderLayoutBinding", "Landroidx/databinding/ViewDataBinding;", "headerContent", "Landroid/widget/FrameLayout;", "isShowBack", "", "isShowRight", "onBackClick", "", "onRightClick", "providerHeaderBinding", "headerBinding", "Lcom/tpln/core/databinding/ViewNavigationBarBinding;", "setNavigationBarBgColor", "", "setNavigationBarBgRes", "setRightDrawable", "setRightText", "setTextColor", "setTextTitle", "showNavigationBarTopView", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public interface UiBarController extends HeaderController {
   ViewDataBinding getHeaderLayoutBinding(FrameLayout var1);

   boolean isShowBack();

   boolean isShowRight();

   void onBackClick();

   void onRightClick();

   void providerHeaderBinding(ViewNavigationBarBinding var1);

   int setNavigationBarBgColor();

   int setNavigationBarBgRes();

   int setRightDrawable();

   int setRightText();

   int setTextColor();

   int setTextTitle();

   boolean showNavigationBarTopView();

   @Metadata(
      k = 3,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class DefaultImpls {
      public static ViewDataBinding getHeaderLayoutBinding(UiBarController var0, FrameLayout var1) {
         Intrinsics.checkNotNullParameter(var1, "headerContent");
         ViewDataBinding var6 = DataBindingUtil.inflate(LayoutInflater.from(var1.getContext()), layout.view_navigation_bar, (ViewGroup)var1, false);
         ViewNavigationBarBinding var3 = (ViewNavigationBarBinding)var6;
         Intrinsics.checkNotNullExpressionValue(var3, "this");
         var0.providerHeaderBinding(var3);
         if (var0.isShowBack()) {
            var3.ivViewNavigationBarBack.setVisibility(0);
            var3.ivViewNavigationBarBack.setBackgroundResource(var0.setNavigationBarBgRes());
            ViewKt.clickDelay$default((View)var3.ivViewNavigationBarBack, (Function1)((Function1)(new Function1<ImageView, Unit>(var0) {
               final UiBarController this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(ImageView var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.onBackClick();
               }
            })), 0, 0, false, 14, (Object)null);
         } else {
            var3.ivViewNavigationBarBack.setVisibility(8);
         }

         View var4 = var3.vEmpty;
         Intrinsics.checkNotNullExpressionValue(var4, "vEmpty");
         int var2;
         if (var0.showNavigationBarTopView()) {
            var2 = 0;
         } else {
            var2 = 8;
         }

         var4.setVisibility(var2);
         var3.tvViewNavigationBarTitle.setText((CharSequence)ResourceUtils.getString(var0.setTextTitle()));
         TextView var7 = var3.tvViewNavigationBarTitle;
         Integer var5 = ResourceUtils.getColor(var0.setTextColor());
         if (var5 != null) {
            var2 = var5;
         } else {
            var2 = 0;
         }

         var7.setTextColor(var2);
         ConstraintLayout var8 = var3.clViewNavigationBackground;
         var5 = ResourceUtils.getColor(var0.setNavigationBarBgColor());
         if (var5 != null) {
            var2 = var5;
         } else {
            var2 = 0;
         }

         var8.setBackgroundColor(var2);
         if (var0.isShowRight()) {
            var3.tvViewNavigationBarRight.setVisibility(0);
            var3.tvViewNavigationBarRight.setText(var0.setRightText());
            var3.tvViewNavigationBarRight.setCompoundDrawablesWithIntrinsicBounds(var0.setRightDrawable(), 0, 0, 0);
            ViewKt.clickDelay$default((View)var3.tvViewNavigationBarRight, (Function1)((Function1)(new Function1<TextView, Unit>(var0) {
               final UiBarController this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(TextView var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.onRightClick();
               }
            })), 0, 0, false, 14, (Object)null);
         } else {
            var3.tvViewNavigationBarRight.setVisibility(8);
         }

         return var6;
      }

      public static View getHeaderView(UiBarController var0, ViewGroup var1) {
         Intrinsics.checkNotNullParameter(var1, "headerContent");
         return HeaderController.DefaultImpls.getHeaderView((HeaderController)var0, var1);
      }

      public static boolean isShowBack(UiBarController var0) {
         return true;
      }

      public static boolean isShowRight(UiBarController var0) {
         return false;
      }

      public static void onRightClick(UiBarController var0) {
      }

      public static void providerHeaderBinding(UiBarController var0, ViewNavigationBarBinding var1) {
         Intrinsics.checkNotNullParameter(var1, "headerBinding");
      }

      public static int setNavigationBarBgColor(UiBarController var0) {
         return color.white;
      }

      public static int setNavigationBarBgRes(UiBarController var0) {
         return drawable.icon_back;
      }

      public static int setRightDrawable(UiBarController var0) {
         return 0;
      }

      public static int setRightText(UiBarController var0) {
         return string.AppName;
      }

      public static int setTextColor(UiBarController var0) {
         return color.color_333333;
      }

      public static int setTextTitle(UiBarController var0) {
         return string.AppName;
      }

      public static boolean showNavigationBarTopView(UiBarController var0) {
         return false;
      }
   }
}
