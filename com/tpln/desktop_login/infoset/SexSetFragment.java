package com.tpln.desktop_login.infoset;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.storage.TPSKV;
import com.tpln.desktop_login.R;
import com.tpln.desktop_login.databinding.FragmentSexSetBinding;
import com.tpln.desktop_login.utils.BlackFuncUtil;
import com.tpln.mvvm.fragment.StateLessFragment;
import com.tpln.view.theme.ThemeExpandKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\r\u001a\u00020\u000eH\u0002J\b\u0010\u000f\u001a\u00020\tH\u0016J\u0006\u0010\u0010\u001a\u00020\tJ\b\u0010\u0011\u001a\u00020\u000eH\u0002J\b\u0010\u0012\u001a\u00020\u000eH\u0016J\b\u0010\u0013\u001a\u00020\u000eH\u0016J\b\u0010\u0014\u001a\u00020\u000eH\u0016J\u0010\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0006H\u0016J\b\u0010\u0017\u001a\u00020\u000eH\u0016J\u0006\u0010\u0018\u001a\u00020\u000eR\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"},
   d2 = {"Lcom/tpln/desktop_login/infoset/SexSetFragment;", "Lcom/tpln/mvvm/fragment/StateLessFragment;", "Lcom/tpln/desktop_login/databinding/FragmentSexSetBinding;", "Landroid/view/View$OnClickListener;", "()V", "llSexMan", "Landroid/view/View;", "llSexWoman", "sex", "", "tvSexMan", "Landroid/widget/TextView;", "tvSexWoman", "applyTheme", "", "getLayoutId", "getUserSex", "initContentView", "initData", "initObserve", "initView", "onClick", "v", "onPause", "stopVoice", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class SexSetFragment extends StateLessFragment<FragmentSexSetBinding> implements View.OnClickListener {
   private View llSexMan;
   private View llSexWoman;
   private int sex;
   private TextView tvSexMan;
   private TextView tvSexWoman;

   private final void applyTheme() {
      View var1 = ((FragmentSexSetBinding)this.getBinding()).viewSignLeft;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.viewSignLeft");
      ThemeExpandKt.setViewThemeDrawableColor$default(var1, "theme_common_color_line", (String)null, 0.0F, 6, (Object)null);
      ImageView var2 = ((FragmentSexSetBinding)this.getBinding()).ivVoice;
      Intrinsics.checkNotNullExpressionValue(var2, "binding.ivVoice");
      ThemeExpandKt.setViewThemeIcon$default((View)var2, "theme_login_icon_bg_media", false, false, 6, (Object)null);
      LinearLayout var3 = ((FragmentSexSetBinding)this.getBinding()).llSexBg;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.llSexBg");
      ThemeExpandKt.setViewThemeDrawableColor$default((View)var3, "theme_common_color_info_set", (String)null, 0.0F, 6, (Object)null);
      TextView var4 = this.tvSexMan;
      if (var4 != null) {
         ThemeExpandKt.setViewThemeDrawableColor$default((View)var4, "theme_login_color_man_uncheck", (String)null, 0.0F, 6, (Object)null);
      }

      var4 = this.tvSexWoman;
      if (var4 != null) {
         ThemeExpandKt.setViewThemeDrawableColor$default((View)var4, "theme_login_color_woman_uncheck", (String)null, 0.0F, 6, (Object)null);
      }

   }

   private final void initContentView() {
      View var1;
      if (TPSKV.INSTANCE.getIsInsure()) {
         var1 = View.inflate(this.getContext(), R.layout.fragment_sex_set_content_insure, (ViewGroup)null);
      } else {
         var1 = View.inflate(this.getContext(), R.layout.fragment_sex_set_content, (ViewGroup)null);
      }

      this.llSexMan = var1.findViewById(R.id.ll_sex_man);
      this.llSexWoman = var1.findViewById(R.id.ll_sex_woman);
      this.tvSexMan = (TextView)var1.findViewById(R.id.tv_sex_man);
      this.tvSexWoman = (TextView)var1.findViewById(R.id.tv_sex_woman);
      ((FragmentSexSetBinding)this.getBinding()).llSexContent.addView(var1, -1, -2);
   }

   public int getLayoutId() {
      return R.layout.fragment_sex_set;
   }

   public final int getUserSex() {
      return this.sex;
   }

   public void initData() {
      FragmentSexSetBinding var1 = (FragmentSexSetBinding)this.getBinding();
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

   public void initView() {
      FragmentSexSetBinding var1 = (FragmentSexSetBinding)this.getBinding();
      this.initContentView();
      View var2 = this.llSexMan;
      if (var2 != null) {
         var2.setOnClickListener((View.OnClickListener)this);
      }

      var2 = this.llSexWoman;
      if (var2 != null) {
         var2.setOnClickListener((View.OnClickListener)this);
      }

      var1.ivVoice.setOnClickListener((View.OnClickListener)this);
      var1.ivVoice.setTag(true);
      this.applyTheme();
   }

   public void onClick(View var1) {
      Intrinsics.checkNotNullParameter(var1, "v");
      int var2 = var1.getId();
      int var3 = R.id.ll_sex_man;
      Boolean var4 = true;
      FragmentSexSetBinding var5;
      TextView var6;
      if (var2 == var3) {
         var5 = (FragmentSexSetBinding)this.getBinding();
         this.sex = 1;
         if (!TPSKV.INSTANCE.getIsInsure()) {
            var6 = this.tvSexMan;
            if (var6 != null) {
               var6.setBackgroundResource(R.drawable.shape_man_select);
            }

            var6 = this.tvSexWoman;
            if (var6 != null) {
               var6.setBackgroundResource(R.drawable.shape_woman_un_select);
            }

            var6 = this.tvSexMan;
            if (var6 != null) {
               ThemeExpandKt.setViewThemeDrawableColor$default((View)var6, "theme_login_color_man_check", (String)null, 0.0F, 6, (Object)null);
            }

            var6 = this.tvSexWoman;
            if (var6 != null) {
               ThemeExpandKt.setViewThemeDrawableColor$default((View)var6, "theme_login_color_woman_uncheck", (String)null, 0.0F, 6, (Object)null);
            }
         } else {
            var6 = this.tvSexMan;
            if (var6 != null) {
               var6.setBackgroundResource(R.mipmap.icon_check_issure);
            }

            var6 = this.tvSexWoman;
            if (var6 != null) {
               var6.setBackgroundResource(R.mipmap.icon_nocheck_issure);
            }
         }
      } else if (var2 == R.id.ll_sex_woman) {
         var5 = (FragmentSexSetBinding)this.getBinding();
         if (!TPSKV.INSTANCE.getIsInsure()) {
            var6 = this.tvSexWoman;
            if (var6 != null) {
               var6.setBackgroundResource(R.drawable.shape_woman_select);
            }

            var6 = this.tvSexMan;
            if (var6 != null) {
               var6.setBackgroundResource(R.drawable.shape_man_un_select);
            }

            var6 = this.tvSexWoman;
            if (var6 != null) {
               ThemeExpandKt.setViewThemeDrawableColor$default((View)var6, "theme_common_color_btn", (String)null, 0.0F, 6, (Object)null);
            }

            var6 = this.tvSexMan;
            if (var6 != null) {
               ThemeExpandKt.setViewThemeDrawableColor$default((View)var6, "theme_login_color_man_uncheck", (String)null, 0.0F, 6, (Object)null);
            }
         } else {
            var6 = this.tvSexWoman;
            if (var6 != null) {
               var6.setBackgroundResource(R.mipmap.icon_check_issure);
            }

            var6 = this.tvSexMan;
            if (var6 != null) {
               var6.setBackgroundResource(R.mipmap.icon_nocheck_issure);
            }
         }

         this.sex = 2;
      } else if (var2 == R.id.iv_voice) {
         FragmentActivity var7;
         ImageView var8;
         if (Intrinsics.areEqual(((FragmentSexSetBinding)this.getBinding()).ivVoice.getTag(), var4)) {
            ((FragmentSexSetBinding)this.getBinding()).ivVoice.setTag(false);
            var7 = this.getActivity();
            Intrinsics.checkNotNull(var7, "null cannot be cast to non-null type com.tpln.desktop_login.infoset.InfoSetActivity");
            ((InfoSetActivity)var7).stopMediaPlayer();
            ((FragmentSexSetBinding)this.getBinding()).ivVoice.setImageResource(R.mipmap.novoice);
            var8 = ((FragmentSexSetBinding)this.getBinding()).ivVoice;
            Intrinsics.checkNotNullExpressionValue(var8, "binding.ivVoice");
            ThemeExpandKt.setViewThemeIcon$default((View)var8, "theme_login_icon_bg_no_voice", false, false, 6, (Object)null);
         } else {
            ((FragmentSexSetBinding)this.getBinding()).ivVoice.setTag(var4);
            var7 = this.getActivity();
            Intrinsics.checkNotNull(var7, "null cannot be cast to non-null type com.tpln.desktop_login.infoset.InfoSetActivity");
            ((InfoSetActivity)var7).startVoice();
            ((FragmentSexSetBinding)this.getBinding()).ivVoice.setImageResource(R.mipmap.login_infoset_media);
            var8 = ((FragmentSexSetBinding)this.getBinding()).ivVoice;
            Intrinsics.checkNotNullExpressionValue(var8, "binding.ivVoice");
            ThemeExpandKt.setViewThemeIcon$default((View)var8, "theme_login_icon_bg_media", false, false, 6, (Object)null);
         }
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   public void onPause() {
      super.onPause();
      this.stopVoice();
   }

   public final void stopVoice() {
      ((FragmentSexSetBinding)this.getBinding()).ivVoice.setTag(false);
      ((FragmentSexSetBinding)this.getBinding()).ivVoice.setImageResource(R.mipmap.novoice);
      ImageView var1 = ((FragmentSexSetBinding)this.getBinding()).ivVoice;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.ivVoice");
      ThemeExpandKt.setViewThemeIcon$default((View)var1, "theme_login_icon_bg_no_voice", false, false, 6, (Object)null);
   }
}
