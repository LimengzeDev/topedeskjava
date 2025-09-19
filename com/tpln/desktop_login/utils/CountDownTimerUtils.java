package com.tpln.desktop_login.utils;

import android.content.Context;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.TextView;
import com.tpln.desktop_login.R;
import com.tpln.view.theme.ThemeExpandKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

@Metadata(
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0005H\u0016R\u000e\u0010\n\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"},
   d2 = {"Lcom/tpln/desktop_login/utils/CountDownTimerUtils;", "Landroid/os/CountDownTimer;", "mTextView", "Landroid/widget/TextView;", "millisInFuture", "", "countDownInterval", "context", "Landroid/content/Context;", "(Landroid/widget/TextView;JJLandroid/content/Context;)V", "mContext", "onFinish", "", "onTick", "millisUntilFinished", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class CountDownTimerUtils extends CountDownTimer {
   private final Context mContext;
   private final TextView mTextView;

   public CountDownTimerUtils(TextView var1, long var2, long var4, Context var6) {
      Intrinsics.checkNotNullParameter(var1, "mTextView");
      Intrinsics.checkNotNullParameter(var6, "context");
      super(var2, var4);
      this.mTextView = var1;
      this.mContext = var6;
   }

   public void onFinish() {
      this.mTextView.setText((CharSequence)this.mContext.getString(R.string.tpLogin_forget_psw_get_code_remain_time1));
      this.mTextView.setClickable(true);
      this.mTextView.setBackgroundResource(R.drawable.shape_bg_btn_phonecode_clickable);
      ThemeExpandKt.setViewThemeColor((View)this.mTextView, "theme_common_color_btn");
      ThemeExpandKt.setViewThemeDrawableColor$default((View)this.mTextView, "theme_common_color_hint", (String)null, 0.0F, 6, (Object)null);
   }

   public void onTick(long var1) {
      this.mTextView.setClickable(false);
      var1 /= (long)1000;
      String var3;
      if (var1 == 0L) {
         var3 = this.mContext.getString(R.string.tpLogin_forget_psw_get_code_remain_time1);
         Intrinsics.checkNotNullExpressionValue(var3, "mContext.getString(R.str…sw_get_code_remain_time1)");
      } else {
         StringCompanionObject var4 = StringCompanionObject.INSTANCE;
         var3 = this.mContext.getString(R.string.tpLogin_forget_psw_get_code_remain_time);
         Intrinsics.checkNotNullExpressionValue(var3, "mContext.getString(R.str…psw_get_code_remain_time)");
         var3 = String.format(var3, Arrays.copyOf(new Object[]{var1}, 1));
         Intrinsics.checkNotNullExpressionValue(var3, "format(format, *args)");
      }

      this.mTextView.setText((CharSequence)var3);
      this.mTextView.setBackgroundResource(R.drawable.shape_bg_btn_unclick);
      ThemeExpandKt.setViewThemeDrawableColor$default((View)this.mTextView, "theme_common_color_hint_50", (String)null, 0.0F, 6, (Object)null);
      ThemeExpandKt.setViewThemeColor((View)this.mTextView, "theme_common_color_disable");
   }
}
