package com.tpln.desktop_login.base;

import android.app.Activity;
import android.os.Build.VERSION;
import android.view.Window;
import androidx.appcompat.app.ActionBar;
import androidx.databinding.ViewDataBinding;
import com.tpln.desktop_login.utils.LoginUtils;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.network.error.ErrorCodeImpl;
import com.tpln.network.interfaces.IErrorCodeCallBack;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u0006H\u0014¨\u0006\u000b"},
   d2 = {"Lcom/tpln/desktop_login/base/DeskTopUiStateActivity;", "T", "Landroidx/databinding/ViewDataBinding;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "()V", "hideActionBar", "", "initView", "isHideActionBar", "", "onDestroy", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public abstract class DeskTopUiStateActivity<T extends ViewDataBinding> extends UiStateActivity<T> {
   private final void hideActionBar() {
      if (this.isHideActionBar()) {
         Window var1;
         if (VERSION.SDK_INT >= 21) {
            var1 = this.getWindow();
            Intrinsics.checkNotNullExpressionValue(var1, "this.window");
            var1.clearFlags(67108864);
            var1.getDecorView().setSystemUiVisibility(1280);
            var1.addFlags(Integer.MIN_VALUE);
            var1.setStatusBarColor(0);
         } else if (VERSION.SDK_INT >= 19) {
            var1 = this.getWindow();
            Intrinsics.checkNotNullExpressionValue(var1, "this.window");
            var1.addFlags(67108864);
         }

         ActionBar var2 = this.getSupportActionBar();
         if (var2 != null) {
            var2.hide();
         }
      }

   }

   public void initView() {
      this.hideActionBar();
      ErrorCodeImpl.INSTANCE.addErrorCodeLisener((Activity)this, (IErrorCodeCallBack)(new IErrorCodeCallBack() {
         public void handleError(int var1, String var2) {
            Intrinsics.checkNotNullParameter(var2, "message");
         }

         public void loginOut() {
            LoginUtils.Companion.sendBroadcast();
         }
      }));
   }

   public boolean isHideActionBar() {
      return true;
   }

   protected void onDestroy() {
      super.onDestroy();
      ErrorCodeImpl.INSTANCE.removeErrorCodeLisener((Activity)this);
   }
}
