package com.tpln.desktop_login.view;

import android.content.Context;
import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.LineHeightSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.content.ContextCompat;
import com.tpln.core.exts.ImageViewKt;
import com.tpln.core.exts.ViewKt;
import com.tpln.desktop_login.R;
import com.tpln.desktop_login.databinding.DialogPayRenewalDialogBinding;
import com.tpln.view.dialog.BaseDialog;
import com.tpln.view.exts.DialogKt;
import com.tpln.view.theme.ThemeExpandKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\n\u001a\u00020\bH\u0002J&\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u000fJ2\u0010\u0012\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u000f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\rJ\u000e\u0010\u0014\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u0015\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\rJ(\u0010\u0016\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u000fH\u0002J \u0010\u0018\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u000fH\u0002J\u0018\u0010\u0019\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u001a\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\rH\u0002J\u0018\u0010\u001b\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0002J(\u0010\u001c\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u000fH\u0002J\b\u0010\u001d\u001a\u00020\u000fH\u0016J\u0010\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u0002H\u0016J\b\u0010 \u001a\u00020\bH\u0016J\u0018\u0010!\u001a\u00020\u00002\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007J\u0018\u0010#\u001a\u00020\u00002\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"},
   d2 = {"Lcom/tpln/desktop_login/view/PayRenewalDialog;", "Lcom/tpln/view/dialog/BaseDialog;", "Lcom/tpln/desktop_login/databinding/DialogPayRenewalDialogBinding;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "mLeftClick", "Lkotlin/Function0;", "", "mRightClick", "applyTheme", "buildExpired", "projectName", "", "projectExpiredDay", "", "otherProjectName", "otherProjectExpiredDay", "buildExpiredQrCode", "parentQrCodeUrl", "buildNoPower", "buildRenewal", "builderAllProjectExpireContent", "Landroid/text/SpannableStringBuilder;", "builderExpireAndExpiredContent", "builderExpireAndNotExpiredContent", "builderExpiredAndNotExpiredContent", "builderTitle", "expireContentFactory", "getLayoutId", "initView", "binding", "initWidthHeight", "setLeftBtn", "click", "setRightBtn", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class PayRenewalDialog extends BaseDialog<DialogPayRenewalDialogBinding> {
   private Function0<Unit> mLeftClick;
   private Function0<Unit> mRightClick;

   public PayRenewalDialog(Context var1) {
      Intrinsics.checkNotNullParameter(var1, "context");
      super(var1);
   }

   private final void applyTheme() {
      ConstraintLayout var1 = ((DialogPayRenewalDialogBinding)this.getBinding()).clContent;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.clContent");
      ThemeExpandKt.setViewThemeIcon$default((View)var1, "theme_common_icon_bg_dialog", false, false, 6, (Object)null);
      TextView var2 = ((DialogPayRenewalDialogBinding)this.getBinding()).tvLeftBtn;
      Intrinsics.checkNotNullExpressionValue(var2, "binding.tvLeftBtn");
      ThemeExpandKt.setViewThemeColor((View)var2, "theme_common_color_btn");
      var2 = ((DialogPayRenewalDialogBinding)this.getBinding()).tvLeftBtn;
      Intrinsics.checkNotNullExpressionValue(var2, "binding.tvLeftBtn");
      ThemeExpandKt.setViewThemeDrawableColor$default((View)var2, (String)null, "theme_common_color_stroke", 2.0F, 1, (Object)null);
      var2 = ((DialogPayRenewalDialogBinding)this.getBinding()).tvRightBtn;
      Intrinsics.checkNotNullExpressionValue(var2, "binding.tvRightBtn");
      ThemeExpandKt.setViewThemeColor((View)var2, "theme_common_color_btn");
      var2 = ((DialogPayRenewalDialogBinding)this.getBinding()).tvRightBtn;
      Intrinsics.checkNotNullExpressionValue(var2, "binding.tvRightBtn");
      ThemeExpandKt.setViewThemeDrawableColor$default((View)var2, "theme_common_color_hint", (String)null, 0.0F, 6, (Object)null);
      var2 = ((DialogPayRenewalDialogBinding)this.getBinding()).tvQrBtn;
      Intrinsics.checkNotNullExpressionValue(var2, "binding.tvQrBtn");
      ThemeExpandKt.setViewThemeColor((View)var2, "theme_common_color_btn");
      var2 = ((DialogPayRenewalDialogBinding)this.getBinding()).tvQrBtn;
      Intrinsics.checkNotNullExpressionValue(var2, "binding.tvQrBtn");
      ThemeExpandKt.setViewThemeDrawableColor$default((View)var2, "theme_common_color_hint", (String)null, 0.0F, 6, (Object)null);
      var2 = ((DialogPayRenewalDialogBinding)this.getBinding()).tvTip;
      Intrinsics.checkNotNullExpressionValue(var2, "binding.tvTip");
      ThemeExpandKt.setViewThemeColor((View)var2, "theme_login_color_cursor");
   }

   // $FF: synthetic method
   public static PayRenewalDialog buildExpiredQrCode$default(PayRenewalDialog var0, String var1, int var2, String var3, int var4, String var5, int var6, Object var7) {
      if ((var6 & 16) != 0) {
         var5 = null;
      }

      return var0.buildExpiredQrCode(var1, var2, var3, var4, var5);
   }

   private final SpannableStringBuilder builderAllProjectExpireContent(String var1, int var2, String var3, int var4) {
      SpannableStringBuilder var9 = new SpannableStringBuilder();
      var9.append((CharSequence)this.getContext().getString(R.string.login_expiration_date_tip, new Object[]{var1, String.valueOf(var2)}));
      CharSequence var10 = (CharSequence)var9;
      int var6 = StringsKt.indexOf$default(var10, var1, 0, false, 6, (Object)null);
      int var5 = var1.length();
      int var8 = StringsKt.indexOf$default(var10, String.valueOf(var2), 0, false, 6, (Object)null);
      int var7 = String.valueOf(var2).length();
      var9.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.getContext(), R.color.color_FF6644)), var6, var5 + var6, 17);
      var9.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.getContext(), R.color.color_FF6644)), var8, var7 + var8, 17);
      var9.append((CharSequence)this.getContext().getString(R.string.login_expiration_date_tip_1, new Object[]{var3, String.valueOf(var4)}));
      var5 = StringsKt.lastIndexOf$default(var10, var3, 0, false, 6, (Object)null);
      var6 = var3.length();
      var4 = StringsKt.lastIndexOf$default(var10, String.valueOf(var4), 0, false, 6, (Object)null);
      var2 = String.valueOf(var2).length();
      var9.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.getContext(), R.color.color_FF6644)), var5, var6 + var5, 17);
      var9.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.getContext(), R.color.color_FF6644)), var4, var2 + var4, 17);
      return var9;
   }

   private final SpannableStringBuilder builderExpireAndExpiredContent(String var1, String var2, int var3) {
      SpannableStringBuilder var7 = new SpannableStringBuilder();
      var7.append((CharSequence)this.getContext().getString(R.string.login_expired_tip, new Object[]{var1}));
      int var4 = var7.length();
      var7.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.getContext(), R.color.color_FF6644)), 6, var4 - 1, 17);
      var7.append((CharSequence)this.getContext().getString(R.string.login_expiration_date_tip_1, new Object[]{var2, String.valueOf(var3)}));
      CharSequence var8 = (CharSequence)var7;
      int var6 = StringsKt.indexOf$default(var8, var2, 0, false, 6, (Object)null);
      var4 = var2.length();
      int var5 = StringsKt.indexOf$default(var8, String.valueOf(var3), 0, false, 6, (Object)null);
      var3 = String.valueOf(var3).length();
      var7.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.getContext(), R.color.color_FF6644)), var6, var4 + var6, 17);
      var7.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.getContext(), R.color.color_FF6644)), var5, var3 + var5, 17);
      return var7;
   }

   private final SpannableStringBuilder builderExpireAndNotExpiredContent(String var1, int var2) {
      SpannableStringBuilder var6 = new SpannableStringBuilder();
      var6.append((CharSequence)this.getContext().getString(R.string.login_expiration_date_tip, new Object[]{var1, String.valueOf(var2)}));
      CharSequence var7 = (CharSequence)var6;
      int var3 = StringsKt.indexOf$default(var7, var1, 0, false, 6, (Object)null);
      int var4 = var1.length();
      int var5 = StringsKt.indexOf$default(var7, String.valueOf(var2), 0, false, 6, (Object)null);
      var2 = String.valueOf(var2).length();
      var6.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.getContext(), R.color.color_FF6644)), var3, var4 + var3, 17);
      var6.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.getContext(), R.color.color_FF6644)), var5, var2 + var5, 17);
      var6.append((CharSequence)this.getContext().getString(R.string.login_expiration_date_tip_2));
      return var6;
   }

   private final SpannableStringBuilder builderExpiredAndNotExpiredContent(String var1) {
      SpannableStringBuilder var3 = new SpannableStringBuilder();
      var3.append((CharSequence)this.getContext().getString(R.string.login_expired_tip, new Object[]{var1}));
      int var2 = var3.length();
      var3.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.getContext(), R.color.color_FF6644)), 6, var2 - 1, 17);
      var3.append((CharSequence)this.getContext().getString(R.string.login_expired_tip_1));
      return var3;
   }

   private final String builderTitle(int var1, int var2) {
      if (var1 != 0 && var2 != 0) {
         var1 = R.string.login_account_expire_tip;
      } else {
         var1 = R.string.login_account_expired_tip;
      }

      String var3 = this.getContext().getString(var1);
      Intrinsics.checkNotNullExpressionValue(var3, "context.getString(title)");
      return var3;
   }

   private final SpannableStringBuilder expireContentFactory(String var1, int var2, String var3, int var4) {
      boolean var6 = false;
      boolean var5;
      if (1 <= var2 && var2 < 8) {
         var5 = true;
      } else {
         var5 = false;
      }

      SpannableStringBuilder var8;
      if (var5) {
         if (1 <= var4 && var4 < 8) {
            var5 = true;
         } else {
            var5 = false;
         }

         if (var5) {
            var8 = this.builderAllProjectExpireContent(var1, var2, var3, var4);
            return var8;
         }
      }

      if (var2 == 0) {
         if (1 <= var4 && var4 < 8) {
            var5 = true;
         } else {
            var5 = false;
         }

         if (var5) {
            var8 = this.builderExpireAndExpiredContent(var1, var3, var4);
            return var8;
         }
      }

      if (var4 == 0) {
         if (1 <= var2 && var2 < 8) {
            var5 = true;
         } else {
            var5 = false;
         }

         if (var5) {
            var8 = this.builderExpireAndExpiredContent(var3, var1, var2);
            return var8;
         }
      }

      if (var2 == 0 && var4 == 0) {
         StringBuilder var7 = new StringBuilder();
         var7.append(var1);
         var7.append('、');
         var7.append(var3);
         var8 = this.builderExpiredAndNotExpiredContent(var7.toString());
      } else if (var2 == 0) {
         var8 = this.builderExpiredAndNotExpiredContent(var1);
      } else if (var4 == 0) {
         var8 = this.builderExpiredAndNotExpiredContent(var3);
      } else {
         if (1 <= var2 && var2 < 8) {
            var5 = true;
         } else {
            var5 = false;
         }

         if (var5) {
            var8 = this.builderExpireAndNotExpiredContent(var1, var2);
         } else {
            boolean var9 = var6;
            if (1 <= var4) {
               var9 = var6;
               if (var4 < 8) {
                  var9 = true;
               }
            }

            if (var9) {
               var8 = this.builderExpireAndNotExpiredContent(var3, var4);
            } else {
               var8 = new SpannableStringBuilder();
            }
         }
      }

      return var8;
   }

   // $FF: synthetic method
   public static PayRenewalDialog setLeftBtn$default(PayRenewalDialog var0, Function0 var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = null;
      }

      return var0.setLeftBtn(var1);
   }

   // $FF: synthetic method
   public static PayRenewalDialog setRightBtn$default(PayRenewalDialog var0, Function0 var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = null;
      }

      return var0.setRightBtn(var1);
   }

   public final PayRenewalDialog buildExpired(String var1, int var2, String var3, int var4) {
      Intrinsics.checkNotNullParameter(var1, "projectName");
      Intrinsics.checkNotNullParameter(var3, "otherProjectName");
      ((DialogPayRenewalDialogBinding)this.getBinding()).tvTitle.setText((CharSequence)this.builderTitle(var2, var4));
      ((DialogPayRenewalDialogBinding)this.getBinding()).tvRightBtn.setText((CharSequence)this.getContext().getString(R.string.login_renewal));
      ((DialogPayRenewalDialogBinding)this.getBinding()).tvLeftBtn.setText((CharSequence)this.getContext().getString(R.string.login_no_renewal));
      SpannableStringBuilder var5 = new SpannableStringBuilder();
      var5.append((CharSequence)this.expireContentFactory(var1, var2, var3, var4));
      var5.append((CharSequence)this.getContext().getString(R.string.login_renewal_tip_1));
      var2 = var5.length();
      var5.append((CharSequence)this.getContext().getString(R.string.login_renewal_tip_2));
      var4 = var5.length();
      var5.setSpan(new LineHeightSpan() {
         public void chooseHeight(CharSequence var1, int var2, int var3, int var4, int var5, Paint.FontMetricsInt var6) {
            Intrinsics.checkNotNullParameter(var6, "fm");
            var6.descent += var6.descent * 2;
            var6.bottom += var6.bottom * 2;
         }
      }, var2, var4, 17);
      var5.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.getContext(), R.color.color_FF6644)), var2, var4, 17);
      var5.setSpan(new AbsoluteSizeSpan(15, true), var2, var4, 17);
      var5.append((CharSequence)this.getContext().getString(R.string.login_renewal_tip_3));
      ((DialogPayRenewalDialogBinding)this.getBinding()).tvContent.setText((CharSequence)var5);
      return this;
   }

   public final PayRenewalDialog buildExpiredQrCode(String var1, int var2, String var3, int var4, String var5) {
      Intrinsics.checkNotNullParameter(var1, "projectName");
      Intrinsics.checkNotNullParameter(var3, "otherProjectName");
      ((DialogPayRenewalDialogBinding)this.getBinding()).tvTitle.setText((CharSequence)this.builderTitle(var2, var4));
      Group var6 = ((DialogPayRenewalDialogBinding)this.getBinding()).groupExpireContent;
      Intrinsics.checkNotNullExpressionValue(var6, "binding.groupExpireContent");
      ViewKt.gone((View)var6);
      var6 = ((DialogPayRenewalDialogBinding)this.getBinding()).groupQrCodeContent;
      Intrinsics.checkNotNullExpressionValue(var6, "binding.groupQrCodeContent");
      ViewKt.visible((View)var6);
      ImageView var8 = ((DialogPayRenewalDialogBinding)this.getBinding()).ivQrCode;
      Intrinsics.checkNotNullExpressionValue(var8, "binding.ivQrCode");
      ImageViewKt.showImage(var8, var5);
      SpannableStringBuilder var7 = new SpannableStringBuilder();
      var7.append((CharSequence)this.expireContentFactory(var1, var2, var3, var4));
      ((DialogPayRenewalDialogBinding)this.getBinding()).tvContent.setText(StringsKt.removeSuffix((CharSequence)var7, (CharSequence)"\n\n"));
      return this;
   }

   public final PayRenewalDialog buildNoPower(String var1) {
      Intrinsics.checkNotNullParameter(var1, "projectName");
      ((DialogPayRenewalDialogBinding)this.getBinding()).tvLeftBtn.setText((CharSequence)this.getContext().getString(R.string.login_not_opened));
      ((DialogPayRenewalDialogBinding)this.getBinding()).tvRightBtn.setText((CharSequence)this.getContext().getString(R.string.login_opened));
      SpannableStringBuilder var4 = new SpannableStringBuilder();
      var4.append((CharSequence)this.getContext().getString(R.string.login_no_power_tip, new Object[]{var1}));
      int var2 = var4.length();
      var4.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.getContext(), R.color.color_FF6644)), 6, var2, 17);
      var4.append((CharSequence)this.getContext().getString(R.string.login_no_power_tip_1));
      var4.append((CharSequence)this.getContext().getString(R.string.login_no_power_pay_tip));
      var2 = var4.length();
      var4.append((CharSequence)this.getContext().getString(R.string.login_renewal_tip_2));
      int var3 = var4.length();
      var4.setSpan(new LineHeightSpan() {
         public void chooseHeight(CharSequence var1, int var2, int var3, int var4, int var5, Paint.FontMetricsInt var6) {
            Intrinsics.checkNotNullParameter(var6, "fm");
            var6.descent += var6.descent * 2;
            var6.bottom += var6.bottom * 2;
         }
      }, var2, var3, 17);
      var4.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.getContext(), R.color.color_FF6644)), var2, var3, 17);
      var4.setSpan(new AbsoluteSizeSpan(15, true), var2, var3, 17);
      var4.append((CharSequence)this.getContext().getString(R.string.login_renewal_tip_3));
      ((DialogPayRenewalDialogBinding)this.getBinding()).tvContent.setText((CharSequence)var4);
      return this;
   }

   public final PayRenewalDialog buildRenewal(String var1) {
      Intrinsics.checkNotNullParameter(var1, "projectName");
      ((DialogPayRenewalDialogBinding)this.getBinding()).tvLeftBtn.setText((CharSequence)this.getContext().getString(R.string.login_no_renewal));
      ((DialogPayRenewalDialogBinding)this.getBinding()).tvRightBtn.setText((CharSequence)this.getContext().getString(R.string.login_renewal));
      SpannableStringBuilder var4 = new SpannableStringBuilder();
      var4.append((CharSequence)this.getContext().getString(R.string.login_renewal_tip, new Object[]{var1}));
      CharSequence var5 = (CharSequence)var4;
      int var3 = StringsKt.indexOf$default(var5, var1, 0, false, 6, (Object)null);
      int var2 = var1.length();
      var4.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.getContext(), R.color.color_FF6644)), var3, var2 + var3, 17);
      var4.append((CharSequence)this.getContext().getString(R.string.login_renewal_tip_1));
      var2 = var4.length();
      var4.append((CharSequence)this.getContext().getString(R.string.login_renewal_tip_2));
      var3 = var4.length();
      var4.setSpan(new LineHeightSpan() {
         public void chooseHeight(CharSequence var1, int var2, int var3, int var4, int var5, Paint.FontMetricsInt var6) {
            Intrinsics.checkNotNullParameter(var6, "fm");
            var6.descent += var6.descent * 2;
            var6.bottom += var6.bottom * 2;
         }
      }, var2, var3, 17);
      var4.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.getContext(), R.color.color_FF6644)), var2, var3, 17);
      var4.setSpan(new AbsoluteSizeSpan(15, true), var2, var3, 17);
      var4.append((CharSequence)this.getContext().getString(R.string.login_renewal_tip_3));
      ((DialogPayRenewalDialogBinding)this.getBinding()).tvContent.setText(var5);
      return this;
   }

   public int getLayoutId() {
      return R.layout.dialog_pay_renewal_dialog;
   }

   public void initView(DialogPayRenewalDialogBinding var1) {
      Intrinsics.checkNotNullParameter(var1, "binding");
      ViewKt.clickDelay$default((View)var1.tvLeftBtn, (Function1)((Function1)(new Function1<TextView, Unit>(this) {
         final PayRenewalDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            Function0 var2 = this.this$0.mLeftClick;
            if (var2 != null) {
               var2.invoke();
            }

            this.this$0.dismiss();
         }
      })), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.tvRightBtn, (Function1)((Function1)(new Function1<TextView, Unit>(this) {
         final PayRenewalDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            Function0 var2 = this.this$0.mRightClick;
            if (var2 != null) {
               var2.invoke();
            }

            this.this$0.dismiss();
         }
      })), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.tvQrBtn, (Function1)((Function1)(new Function1<TextView, Unit>(this) {
         final PayRenewalDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            Function0 var2 = this.this$0.mLeftClick;
            if (var2 != null) {
               var2.invoke();
            }

            this.this$0.dismiss();
         }
      })), 0, 0, false, 14, (Object)null);
      this.applyTheme();
   }

   public void initWidthHeight() {
      DialogKt.setWidth((BaseDialog)this, 0.775F);
   }

   public final PayRenewalDialog setLeftBtn(Function0<Unit> var1) {
      this.mLeftClick = var1;
      return this;
   }

   public final PayRenewalDialog setRightBtn(Function0<Unit> var1) {
      this.mRightClick = var1;
      return this;
   }
}
