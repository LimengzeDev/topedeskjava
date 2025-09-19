package com.tpln.mvvm.activity;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import com.tpln.core.databinding.ViewNavigationBarBinding;
import com.tpln.core.utils.HeaderController;
import com.tpln.core.utils.UiBarController;
import com.tpln.mvvm.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\u00020\u00042\u00020\u0005B\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016¨\u0006\u000e"},
   d2 = {"Lcom/tpln/mvvm/activity/UiBarStateActivity;", "T", "Landroidx/databinding/ViewDataBinding;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/core/utils/HeaderController;", "Lcom/tpln/core/utils/UiBarController;", "()V", "onBackClick", "", "showNavigationBarTopView", "", "updateTitle", "title", "", "mvvm_release"},
   k = 1,
   mv = {1, 4, 0}
)
public abstract class UiBarStateActivity<T extends ViewDataBinding> extends UiStateActivity<T> implements HeaderController, UiBarController {
   public ViewDataBinding getHeaderLayoutBinding(FrameLayout var1) {
      Intrinsics.checkNotNullParameter(var1, "headerContent");
      return UiBarController.DefaultImpls.getHeaderLayoutBinding(this, var1);
   }

   public View getHeaderView(ViewGroup var1) {
      Intrinsics.checkNotNullParameter(var1, "headerContent");
      return HeaderController.DefaultImpls.getHeaderView(this, var1);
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
      UiBarController.DefaultImpls.providerHeaderBinding(this, var1);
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

   public void updateTitle(String var1) {
      if (var1 != null) {
         View var2 = this.findViewById(R.id.tv_view_navigation_bar_title);
         Intrinsics.checkNotNullExpressionValue(var2, "findViewById<TextView>(R…iew_navigation_bar_title)");
         ((TextView)var2).setText((CharSequence)var1);
      }

   }
}
