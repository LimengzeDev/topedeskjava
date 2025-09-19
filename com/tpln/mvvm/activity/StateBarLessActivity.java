package com.tpln.mvvm.activity;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.ViewKt;
import androidx.databinding.ViewDataBinding;
import com.tpln.core.base.ui.activity.BaseActivity;
import com.tpln.core.databinding.ViewNavigationBarBinding;
import com.tpln.core.utils.HeaderController;
import com.tpln.core.utils.UiBarController;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\u00020\u00042\u00020\u0005B\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\nH\u0016J\u0010\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\u0010\u001a\u00020\rH\u0016J\u0010\u0010\u0011\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"},
   d2 = {"Lcom/tpln/mvvm/activity/StateBarLessActivity;", "T", "Landroidx/databinding/ViewDataBinding;", "Lcom/tpln/core/base/ui/activity/BaseActivity;", "Lcom/tpln/core/utils/HeaderController;", "Lcom/tpln/core/utils/UiBarController;", "()V", "headerBinding", "Lcom/tpln/core/databinding/ViewNavigationBarBinding;", "bindAction", "", "hideHeader", "visibility", "", "onBackClick", "providerHeaderBinding", "showNavigationBarTopView", "updateTitleText", "title", "", "mvvm_release"},
   k = 1,
   mv = {1, 4, 0}
)
public abstract class StateBarLessActivity<T extends ViewDataBinding> extends BaseActivity<T> implements HeaderController, UiBarController {
   private ViewNavigationBarBinding headerBinding;

   public void bindAction() {
   }

   public ViewDataBinding getHeaderLayoutBinding(FrameLayout var1) {
      Intrinsics.checkNotNullParameter(var1, "headerContent");
      return UiBarController.DefaultImpls.getHeaderLayoutBinding(this, var1);
   }

   public View getHeaderView(ViewGroup var1) {
      Intrinsics.checkNotNullParameter(var1, "headerContent");
      return HeaderController.DefaultImpls.getHeaderView(this, var1);
   }

   public void hideHeader(boolean var1) {
      Object var3;
      ViewParent var5;
      label20: {
         ViewNavigationBarBinding var2 = this.headerBinding;
         var3 = null;
         if (var2 != null) {
            View var4 = var2.getRoot();
            if (var4 != null) {
               var5 = var4.getParent();
               break label20;
            }
         }

         var5 = null;
      }

      if (!(var5 instanceof ViewGroup)) {
         var5 = (ViewParent)var3;
      }

      ViewGroup var6 = (ViewGroup)var5;
      if (var6 != null) {
         ViewKt.setVisible((View)var6, var1 ^ true);
      }

   }

   public boolean isShowBack() {
      return UiBarController.DefaultImpls.isShowBack(this);
   }

   public boolean isShowRight() {
      return UiBarController.DefaultImpls.isShowRight(this);
   }

   public void onBackClick() {
      this.finish();
   }

   public void onRightClick() {
      UiBarController.DefaultImpls.onRightClick(this);
   }

   public void providerHeaderBinding(ViewNavigationBarBinding var1) {
      Intrinsics.checkNotNullParameter(var1, "headerBinding");
      this.headerBinding = var1;
   }

   public int setNavigationBarBgColor() {
      return UiBarController.DefaultImpls.setNavigationBarBgColor(this);
   }

   public int setNavigationBarBgRes() {
      return UiBarController.DefaultImpls.setNavigationBarBgRes(this);
   }

   public int setRightDrawable() {
      return UiBarController.DefaultImpls.setRightDrawable(this);
   }

   public int setRightText() {
      return UiBarController.DefaultImpls.setRightText(this);
   }

   public int setTextColor() {
      return UiBarController.DefaultImpls.setTextColor(this);
   }

   public int setTextTitle() {
      return UiBarController.DefaultImpls.setTextTitle(this);
   }

   public boolean showNavigationBarTopView() {
      return UiBarController.DefaultImpls.showNavigationBarTopView(this);
   }

   public final void updateTitleText(String var1) {
      if (var1 != null) {
         ViewNavigationBarBinding var2 = this.headerBinding;
         if (var2 != null) {
            TextView var3 = var2.tvViewNavigationBarTitle;
            if (var3 != null) {
               var3.setText((CharSequence)var1);
            }
         }
      }

   }
}
