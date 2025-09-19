package com.tpln.desktop_login.fragment;

import android.os.CountDownTimer;
import android.widget.TextView;
import com.tpln.core.utils.L;
import com.tpln.desktop_login.R;
import com.tpln.desktop_login.activity.ForgetPassWordActivity;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

@Metadata(
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0005H\u0016R\u000e\u0010\n\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"},
   d2 = {"Lcom/tpln/desktop_login/fragment/TimerUtils;", "Landroid/os/CountDownTimer;", "mTextView", "Landroid/widget/TextView;", "millisInFuture", "", "countDownInterval", "context", "Lcom/tpln/desktop_login/activity/ForgetPassWordActivity;", "(Landroid/widget/TextView;JJLcom/tpln/desktop_login/activity/ForgetPassWordActivity;)V", "mContext", "onFinish", "", "onTick", "millisUntilFinished", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class TimerUtils extends CountDownTimer {
   private final ForgetPassWordActivity mContext;
   private final TextView mTextView;

   public TimerUtils(TextView var1, long var2, long var4, ForgetPassWordActivity var6) {
      Intrinsics.checkNotNullParameter(var1, "mTextView");
      Intrinsics.checkNotNullParameter(var6, "context");
      super(var2, var4);
      this.mTextView = var1;
      this.mContext = var6;
   }

   public void onFinish() {
      this.mContext.finish();
   }

   public void onTick(long var1) {
      var1 /= (long)1000;
      StringCompanionObject var3;
      String var5;
      if (var1 == 0L) {
         var3 = StringCompanionObject.INSTANCE;
         var5 = this.mContext.getString(R.string.tpLogin_set_password_to_read);
         Intrinsics.checkNotNullExpressionValue(var5, "mContext.getString(R.str…gin_set_password_to_read)");
         var5 = String.format(var5, Arrays.copyOf(new Object[]{""}, 1));
         Intrinsics.checkNotNullExpressionValue(var5, "format(format, *args)");
      } else {
         var3 = StringCompanionObject.INSTANCE;
         var5 = this.mContext.getString(R.string.tpLogin_set_password_to_read);
         Intrinsics.checkNotNullExpressionValue(var5, "mContext.getString(R.str…gin_set_password_to_read)");
         StringBuilder var4 = new StringBuilder();
         var4.append('(');
         var4.append(var1);
         var4.append(')');
         var5 = String.format(var5, Arrays.copyOf(new Object[]{var4.toString()}, 1));
         Intrinsics.checkNotNullExpressionValue(var5, "format(format, *args)");
      }

      L.e(var5);
      this.mTextView.setText((CharSequence)var5);
   }
}
