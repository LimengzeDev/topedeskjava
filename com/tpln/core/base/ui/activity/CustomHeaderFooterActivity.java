package com.tpln.core.base.ui.activity;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import com.tpln.core.utils.FooterController;
import com.tpln.core.utils.HeaderController;
import com.tpln.core.utils.HeaderController.DefaultImpls;
import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\u00020\u00042\u00020\u0005B\u0005¢\u0006\u0002\u0010\u0006¨\u0006\u0007"},
   d2 = {"Lcom/tpln/core/base/ui/activity/CustomHeaderFooterActivity;", "T", "Landroidx/databinding/ViewDataBinding;", "Lcom/tpln/core/base/ui/activity/BaseActivity;", "Lcom/tpln/core/utils/HeaderController;", "Lcom/tpln/core/utils/FooterController;", "()V", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public abstract class CustomHeaderFooterActivity<T extends ViewDataBinding> extends BaseActivity<T> implements HeaderController, FooterController {
   public ViewDataBinding getHeaderLayoutBinding(FrameLayout var1) {
      return DefaultImpls.getHeaderLayoutBinding(this, var1);
   }

   public View getHeaderView(ViewGroup var1) {
      return DefaultImpls.getHeaderView(this, var1);
   }
}
