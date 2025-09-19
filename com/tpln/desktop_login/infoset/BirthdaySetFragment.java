package com.tpln.desktop_login.infoset;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.bigkoo.pickerview.builder.TimePickerBuilder;
import com.bigkoo.pickerview.view.TimePickerView;
import com.contrarywind.view.WheelView.DividerType;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.utils.MyUtilsKt;
import com.tpln.desktop_login.R;
import com.tpln.desktop_login.databinding.FragmentBirthdaySetBinding;
import com.tpln.desktop_login.utils.BlackFuncUtil;
import com.tpln.mvvm.fragment.StateLessFragment;
import com.tpln.view.theme.ThemeExpandKt;
import com.tpln.view.theme.ThemeResourceManager;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u000b\u001a\u00020\fH\u0002J\u0006\u0010\r\u001a\u00020\u0006J\b\u0010\u000e\u001a\u00020\u0006H\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0007J\b\u0010\u0011\u001a\u00020\fH\u0016J\b\u0010\u0012\u001a\u00020\fH\u0016J\u0006\u0010\u0013\u001a\u00020\fJ\b\u0010\u0014\u001a\u00020\fH\u0016J\u0010\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\fH\u0016J\u0006\u0010\u0019\u001a\u00020\fR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"},
   d2 = {"Lcom/tpln/desktop_login/infoset/BirthdaySetFragment;", "Lcom/tpln/mvvm/fragment/StateLessFragment;", "Lcom/tpln/desktop_login/databinding/FragmentBirthdaySetBinding;", "Landroid/view/View$OnClickListener;", "()V", "currentAge", "", "pvTime", "Lcom/bigkoo/pickerview/view/TimePickerView;", "selectDate", "Ljava/util/Date;", "applyTheme", "", "getCurrentAge", "getLayoutId", "getSelectBirth", "", "initData", "initObserve", "initTimePickView", "initView", "onClick", "p0", "Landroid/view/View;", "onPause", "stopVoice", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class BirthdaySetFragment extends StateLessFragment<FragmentBirthdaySetBinding> implements View.OnClickListener {
   private int currentAge;
   private TimePickerView pvTime;
   private Date selectDate;

   // $FF: synthetic method
   public static void $r8$lambda$3xH11vdVx9bEkErEA4B9pJT2eDo(Date var0, View var1) {
      initTimePickView$lambda$1(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$Fhg9k0sxZ1oq9Ssg0ZjnScPuW6E(BirthdaySetFragment var0, Date var1) {
      initTimePickView$lambda$2(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$laIMTlEBB4WFzmk2Z0DNJmkwPJs(View var0) {
      initTimePickView$lambda$3(var0);
   }

   private final void applyTheme() {
      View var1 = ((FragmentBirthdaySetBinding)this.getBinding()).viewSignLeft;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.viewSignLeft");
      ThemeExpandKt.setViewThemeDrawableColor$default(var1, "theme_common_color_line", (String)null, 0.0F, 6, (Object)null);
      ImageView var2 = ((FragmentBirthdaySetBinding)this.getBinding()).ivVoice;
      Intrinsics.checkNotNullExpressionValue(var2, "binding.ivVoice");
      ThemeExpandKt.setViewThemeIcon$default((View)var2, "theme_login_icon_bg_media", false, false, 6, (Object)null);
      LinearLayout var3 = ((FragmentBirthdaySetBinding)this.getBinding()).llBirthdaySet;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.llBirthdaySet");
      ThemeExpandKt.setViewThemeDrawableColor$default((View)var3, "theme_common_color_info_set", (String)null, 0.0F, 6, (Object)null);
      TextView var4 = ((FragmentBirthdaySetBinding)this.getBinding()).tvBirthdayStart;
      Intrinsics.checkNotNullExpressionValue(var4, "binding.tvBirthdayStart");
      ThemeExpandKt.setViewThemeColor((View)var4, "theme_common_color_btn");
      var4 = ((FragmentBirthdaySetBinding)this.getBinding()).tvBirthdayEnd;
      Intrinsics.checkNotNullExpressionValue(var4, "binding.tvBirthdayEnd");
      ThemeExpandKt.setViewThemeColor((View)var4, "theme_common_color_btn");
      var4 = ((FragmentBirthdaySetBinding)this.getBinding()).tvYearsOld;
      Intrinsics.checkNotNullExpressionValue(var4, "binding.tvYearsOld");
      ThemeExpandKt.setViewThemeColor((View)var4, "theme_common_color_btn");
   }

   private static final void initTimePickView$lambda$1(Date var0, View var1) {
   }

   private static final void initTimePickView$lambda$2(BirthdaySetFragment var0, Date var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      var0.selectDate = var1;
      var0.currentAge = MyUtilsKt.getAge(var1);
      ((FragmentBirthdaySetBinding)var0.getBinding()).tvYearsOld.setText((CharSequence)String.valueOf(var0.currentAge));
   }

   private static final void initTimePickView$lambda$3(View var0) {
   }

   public final int getCurrentAge() {
      return this.currentAge;
   }

   public int getLayoutId() {
      return R.layout.fragment_birthday_set;
   }

   public final String getSelectBirth() {
      String var1 = (new SimpleDateFormat("yyyy-MM-dd")).format(this.selectDate);
      Intrinsics.checkNotNullExpressionValue(var1, "format.format(selectDate)");
      return var1;
   }

   public void initData() {
      FragmentBirthdaySetBinding var1 = (FragmentBirthdaySetBinding)this.getBinding();
      ImageView var2;
      if (BlackFuncUtil.INSTANCE.getTrumpet()) {
         var2 = var1.ivVoice;
         Intrinsics.checkNotNullExpressionValue(var2, "ivVoice");
         ViewKt.visible((View)var2);
      } else {
         var2 = var1.ivVoice;
         Intrinsics.checkNotNullExpressionValue(var2, "ivVoice");
         ViewKt.gone((View)var2);
      }

   }

   public void initObserve() {
   }

   public final void initTimePickView() {
      Calendar var4 = Calendar.getInstance();
      Calendar var2 = Calendar.getInstance();
      this.selectDate = var4.getTime();
      ((FragmentBirthdaySetBinding)this.getBinding()).tvYearsOld.setText((CharSequence)String.valueOf(this.currentAge));
      Calendar var3 = Calendar.getInstance();
      var3.set(1900, 0, 23);
      TimePickerBuilder var5 = (new TimePickerBuilder((Context)this.getActivity(), BirthdaySetFragment$$ExternalSyntheticLambda2.INSTANCE)).setTimeSelectChangeListener(new BirthdaySetFragment$$ExternalSyntheticLambda1(this)).setLayoutRes(R.layout.login_pickerview_custom_time, BirthdaySetFragment$$ExternalSyntheticLambda0.INSTANCE).setType(new boolean[]{(boolean)1, (boolean)1, (boolean)1, (boolean)0, (boolean)0, (boolean)0}).setLabel(this.getResources().getString(R.string.tpLogin_info_year), this.getResources().getString(R.string.tpLogin_info_month), this.getResources().getString(R.string.tpLogin_info_day), "", "", "");
      Integer var6 = ThemeResourceManager.INSTANCE.getThemeColorResource("theme_common_color_line");
      int var1;
      if (var6 != null) {
         var1 = var6;
      } else {
         var1 = Color.parseColor("#3CC3F9");
      }

      TimePickerBuilder var10 = var5.setDividerColor(var1);
      Integer var9 = ThemeResourceManager.INSTANCE.getThemeColorResource("theme_common_color_line");
      if (var9 != null) {
         var1 = var9;
      } else {
         var1 = Color.parseColor("#3CC3F9");
      }

      var10 = var10.setTextColorCenter(var1);
      var9 = ThemeResourceManager.INSTANCE.getThemeColorResource("theme_common_color_des");
      if (var9 != null) {
         var1 = var9;
      } else {
         var1 = Color.parseColor("#828BB9");
      }

      TimePickerView var8 = var10.setTextColorOut(var1).setDate(var2).setRangDate(var3, var4).setDecorView((ViewGroup)((FragmentBirthdaySetBinding)this.getBinding()).relPicker).setOutSideColor(0).setBgColor(0).setDividerType(DividerType.FILL).setOutSideCancelable(false).setItemVisibleCount(3).setLineSpacingMultiplier(2.5F).build();
      this.pvTime = var8;
      if (var8 != null) {
         var8.setDate(var2);
      }

      TimePickerView var7 = this.pvTime;
      if (var7 != null) {
         var7.setKeyBackCancelable(false);
      }

      var7 = this.pvTime;
      if (var7 != null) {
         var7.show();
      }

   }

   public void initView() {
      this.initTimePickView();
      ((FragmentBirthdaySetBinding)this.getBinding()).ivVoice.setOnClickListener((View.OnClickListener)this);
      ((FragmentBirthdaySetBinding)this.getBinding()).ivVoice.setTag(true);
      this.applyTheme();
   }

   public void onClick(View var1) {
      Intrinsics.checkNotNullParameter(var1, "p0");
      if (var1.getId() == R.id.iv_voice) {
         FragmentActivity var2;
         ImageView var3;
         if (Intrinsics.areEqual(((FragmentBirthdaySetBinding)this.getBinding()).ivVoice.getTag(), true)) {
            ((FragmentBirthdaySetBinding)this.getBinding()).ivVoice.setTag(false);
            var2 = this.getActivity();
            Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type com.tpln.desktop_login.infoset.InfoSetActivity");
            ((InfoSetActivity)var2).stopMediaPlayer();
            ((FragmentBirthdaySetBinding)this.getBinding()).ivVoice.setImageResource(R.mipmap.novoice);
            var3 = ((FragmentBirthdaySetBinding)this.getBinding()).ivVoice;
            Intrinsics.checkNotNullExpressionValue(var3, "binding.ivVoice");
            ThemeExpandKt.setViewThemeIcon$default((View)var3, "theme_login_icon_bg_no_voice", false, false, 6, (Object)null);
         } else {
            ((FragmentBirthdaySetBinding)this.getBinding()).ivVoice.setTag(true);
            var2 = this.getActivity();
            Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type com.tpln.desktop_login.infoset.InfoSetActivity");
            ((InfoSetActivity)var2).startVoice();
            ((FragmentBirthdaySetBinding)this.getBinding()).ivVoice.setImageResource(R.mipmap.login_infoset_media);
            var3 = ((FragmentBirthdaySetBinding)this.getBinding()).ivVoice;
            Intrinsics.checkNotNullExpressionValue(var3, "binding.ivVoice");
            ThemeExpandKt.setViewThemeIcon$default((View)var3, "theme_login_icon_bg_media", false, false, 6, (Object)null);
         }
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   public void onPause() {
      super.onPause();
      this.stopVoice();
   }

   public final void stopVoice() {
      ((FragmentBirthdaySetBinding)this.getBinding()).ivVoice.setTag(false);
      ((FragmentBirthdaySetBinding)this.getBinding()).ivVoice.setImageResource(R.mipmap.novoice);
      ImageView var1 = ((FragmentBirthdaySetBinding)this.getBinding()).ivVoice;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.ivVoice");
      ThemeExpandKt.setViewThemeIcon$default((View)var1, "theme_login_icon_bg_no_voice", false, false, 6, (Object)null);
   }
}
