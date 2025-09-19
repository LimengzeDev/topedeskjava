package com.tpln.desktop_login.fragment;

import android.os.CountDownTimer;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.tpln.core.exts.ViewKt;
import com.tpln.desktop_login.R;
import com.tpln.desktop_login.activity.ForgetPassWordActivity;
import com.tpln.desktop_login.databinding.FragmentSetPasswordSuccessBinding;
import com.tpln.mvvm.fragment.StateLessFragment;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016J\b\u0010\u000b\u001a\u00020\u0007H\u0016J\b\u0010\f\u001a\u00020\u0007H\u0016J\u0006\u0010\r\u001a\u00020\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"},
   d2 = {"Lcom/tpln/desktop_login/fragment/SetPassWordSuccessFragment;", "Lcom/tpln/mvvm/fragment/StateLessFragment;", "Lcom/tpln/desktop_login/databinding/FragmentSetPasswordSuccessBinding;", "()V", "timerUtils", "Landroid/os/CountDownTimer;", "cancelTime", "", "getLayoutId", "", "initData", "initObserve", "initView", "startTime", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class SetPassWordSuccessFragment extends StateLessFragment<FragmentSetPasswordSuccessBinding> {
   private CountDownTimer timerUtils;

   public final void cancelTime() {
      CountDownTimer var1 = this.timerUtils;
      if (var1 != null) {
         var1.cancel();
      }

   }

   public int getLayoutId() {
      return R.layout.fragment_set_password_success;
   }

   public void initData() {
      FragmentActivity var1 = this.getActivity();
      Intrinsics.checkNotNull(var1, "null cannot be cast to non-null type com.tpln.desktop_login.activity.ForgetPassWordActivity");
      ForgetPassWordActivity var3 = (ForgetPassWordActivity)var1;
      TextView var2 = ((FragmentSetPasswordSuccessBinding)this.getBinding()).tvLoginSetSuccess;
      Intrinsics.checkNotNullExpressionValue(var2, "binding.tvLoginSetSuccess");
      this.timerUtils = (CountDownTimer)(new TimerUtils(var2, 3000L, 1000L, var3));
   }

   public void initObserve() {
   }

   public void initView() {
      ViewKt.clickDelay$default((View)((FragmentSetPasswordSuccessBinding)this.getBinding()).tvLoginSetSuccess, (Function1)((Function1)(new Function1<TextView, Unit>(this) {
         final SetPassWordSuccessFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            CountDownTimer var2 = this.this$0.timerUtils;
            if (var2 != null) {
               var2.cancel();
            }

            FragmentActivity var3 = this.this$0.getActivity();
            Intrinsics.checkNotNull(var3, "null cannot be cast to non-null type com.tpln.desktop_login.activity.ForgetPassWordActivity");
            ((ForgetPassWordActivity)var3).finish();
         }
      })), 0, 0, false, 14, (Object)null);
   }

   public final void startTime() {
      CountDownTimer var1 = this.timerUtils;
      if (var1 != null) {
         var1.start();
      }

   }
}
