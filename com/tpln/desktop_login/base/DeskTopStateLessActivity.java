package com.tpln.desktop_login.base;

import android.os.Bundle;
import android.os.Build.VERSION;
import android.view.Window;
import androidx.appcompat.app.ActionBar;
import androidx.databinding.ViewDataBinding;
import com.tpln.mvvm.activity.StateLessActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0002J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014¨\u0006\n"},
   d2 = {"Lcom/tpln/desktop_login/base/DeskTopStateLessActivity;", "T", "Landroidx/databinding/ViewDataBinding;", "Lcom/tpln/mvvm/activity/StateLessActivity;", "()V", "hideActionBar", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public abstract class DeskTopStateLessActivity<T extends ViewDataBinding> extends StateLessActivity<T> {
   private final void hideActionBar() {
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

   protected void onCreate(Bundle var1) {
      super.onCreate(var1);
      this.hideActionBar();
   }
}
