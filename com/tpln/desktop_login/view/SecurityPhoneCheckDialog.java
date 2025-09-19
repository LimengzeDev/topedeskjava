package com.tpln.desktop_login.view;

import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.utils.MD5Utils;
import com.tpln.desktop_login.R;
import com.tpln.desktop_login.activity.LoginActivity;
import com.tpln.desktop_login.databinding.DialogSecurityPhoneCheckLayoutBinding;
import com.tpln.desktop_login.utils.CountDownTimerUtils;
import com.tpln.desktop_login.utils.IdentifyingCode;
import com.tpln.verification.widget.BlockPuzzleDialog;
import com.tpln.view.NoShareEditText;
import com.tpln.view.dialog.BaseDialog;
import com.tpln.view.exts.DialogKt;
import com.tpln.view.theme.ThemeExpandKt;
import java.util.Arrays;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0012\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0012\u00101\u001a\u00020\u00122\b\u00102\u001a\u0004\u0018\u000103H\u0016J\b\u00104\u001a\u00020\u0012H\u0002J*\u00105\u001a\u00020\u00122\b\u00102\u001a\u0004\u0018\u0001062\u0006\u00107\u001a\u00020\n2\u0006\u00108\u001a\u00020\n2\u0006\u00109\u001a\u00020\nH\u0016J\u000e\u0010:\u001a\u00020\u00122\u0006\u0010;\u001a\u00020\u0007J\b\u0010<\u001a\u00020\nH\u0016J\u0006\u0010=\u001a\u00020\u0012J\u0010\u0010>\u001a\u00020\u00122\u0006\u0010?\u001a\u00020\u0002H\u0016J\b\u0010@\u001a\u00020\u0012H\u0016J\u000e\u0010A\u001a\u00020\u00122\u0006\u0010;\u001a\u00020\u0007J*\u0010B\u001a\u00020\u00122\b\u00102\u001a\u0004\u0018\u0001062\u0006\u00107\u001a\u00020\n2\u0006\u00108\u001a\u00020\n2\u0006\u00109\u001a\u00020\nH\u0016J\u0010\u0010\r\u001a\u00020\u00002\b\b\u0001\u0010\t\u001a\u00020\nJ&\u0010C\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\n2\u0010\b\n\u0010D\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0086\bø\u0001\u0000J\u000e\u0010&\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020#J\u000e\u0010E\u001a\u00020\u00002\u0006\u0010F\u001a\u00020#J\b\u0010G\u001a\u00020\u0012H\u0016R\"\u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0017\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u0018\u0010\f\"\u0004\b\u0019\u0010\u000eR\u001b\u0010\u001a\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001c\u0010\"\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0014\"\u0004\b*\u0010\u0016R\u001e\u0010+\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b,\u0010\f\"\u0004\b-\u0010\u000eR\u001c\u0010.\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010%\"\u0004\b0\u0010'\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006H"},
   d2 = {"Lcom/tpln/desktop_login/view/SecurityPhoneCheckDialog;", "Lcom/tpln/view/dialog/BaseDialog;", "Lcom/tpln/desktop_login/databinding/DialogSecurityPhoneCheckLayoutBinding;", "Landroid/text/TextWatcher;", "context", "Landroid/content/Context;", "oneChoice", "", "(Landroid/content/Context;Z)V", "des", "", "getDes", "()Ljava/lang/Integer;", "setDes", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "leftClick", "Lkotlin/Function0;", "", "getLeftClick", "()Lkotlin/jvm/functions/Function0;", "setLeftClick", "(Lkotlin/jvm/functions/Function0;)V", "leftDes", "getLeftDes", "setLeftDes", "mBlockPuzzleDialog", "Lcom/tpln/verification/widget/BlockPuzzleDialog;", "getMBlockPuzzleDialog", "()Lcom/tpln/verification/widget/BlockPuzzleDialog;", "mBlockPuzzleDialog$delegate", "Lkotlin/Lazy;", "getOneChoice", "()Z", "phoneMd5", "", "getPhoneMd5", "()Ljava/lang/String;", "setPhoneMd5", "(Ljava/lang/String;)V", "rightClick", "getRightClick", "setRightClick", "rightDes", "getRightDes", "setRightDes", "titleDes", "getTitleDes", "setTitleDes", "afterTextChanged", "p0", "Landroid/text/Editable;", "applyTheme", "beforeTextChanged", "", "p1", "p2", "p3", "getCodeEnable", "boolean", "getLayoutId", "getPhoneCodeSuccess", "initView", "binding", "initWidthHeight", "nextStepEnable", "onTextChanged", "setLeftBtn", "click", "setTitles", "title", "show", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class SecurityPhoneCheckDialog extends BaseDialog<DialogSecurityPhoneCheckLayoutBinding> implements TextWatcher {
   private Integer des;
   private Function0<Unit> leftClick;
   private Integer leftDes;
   private final Lazy mBlockPuzzleDialog$delegate;
   private final boolean oneChoice;
   private String phoneMd5;
   private Function0<Unit> rightClick;
   private Integer rightDes;
   private String titleDes;

   // $FF: synthetic method
   public static void $r8$lambda$XO5TQXy7ZUCBkQdjSY00_QSTt8I(SecurityPhoneCheckDialog var0, View var1) {
      show$lambda$8$lambda$4(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$ZAPBjOe2XIQudE_F8y591QI4Nhw/* $FF was: $r8$lambda$ZAPBjOe2XIQudE-F8y591QI4Nhw*/(SecurityPhoneCheckDialog var0, View var1) {
      show$lambda$8$lambda$6(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$ZW8BsJXcOwUP4Yzh1wzSthrprKg(SecurityPhoneCheckDialog var0, View var1) {
      show$lambda$8$lambda$5(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$fjzgUVxTk_aTGY7lnGe5DOoJA38/* $FF was: $r8$lambda$fjzgUVxTk-aTGY7lnGe5DOoJA38*/(SecurityPhoneCheckDialog var0, View var1) {
      show$lambda$8$lambda$7(var0, var1);
   }

   public SecurityPhoneCheckDialog(Context var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "context");
      super(var1);
      this.oneChoice = var2;
      this.mBlockPuzzleDialog$delegate = LazyKt.lazy((Function0)(new Function0<BlockPuzzleDialog>(var1) {
         final Context $context;

         {
            this.$context = var1;
         }

         public final BlockPuzzleDialog invoke() {
            return new BlockPuzzleDialog(this.$context);
         }
      }));
   }

   // $FF: synthetic method
   public SecurityPhoneCheckDialog(Context var1, boolean var2, int var3, DefaultConstructorMarker var4) {
      if ((var3 & 2) != 0) {
         var2 = false;
      }

      this(var1, var2);
   }

   private final void applyTheme() {
      RelativeLayout var1 = ((DialogSecurityPhoneCheckLayoutBinding)this.getBinding()).rlContent;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.rlContent");
      ThemeExpandKt.setViewThemeIcon$default((View)var1, "theme_common_icon_bg_dialog", false, false, 6, (Object)null);
      ImageView var2 = ((DialogSecurityPhoneCheckLayoutBinding)this.getBinding()).ivDesktopClose;
      Intrinsics.checkNotNullExpressionValue(var2, "binding.ivDesktopClose");
      ThemeExpandKt.setViewThemeIcon$default((View)var2, "theme_common_icon_bg_dialog_close", false, false, 6, (Object)null);
      NoShareEditText var3 = ((DialogSecurityPhoneCheckLayoutBinding)this.getBinding()).etLoginSecurityCode;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.etLoginSecurityCode");
      ThemeExpandKt.setViewThemeHitColor$default((View)var3, "theme_common_color_hint", false, false, 6, (Object)null);
      var3 = ((DialogSecurityPhoneCheckLayoutBinding)this.getBinding()).etLoginSecurityCode;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.etLoginSecurityCode");
      ThemeExpandKt.setViewThemeDrawableColor$default((View)var3, "theme_common_color_dialog_solid", (String)null, 0.0F, 6, (Object)null);
      LinearLayout var4 = ((DialogSecurityPhoneCheckLayoutBinding)this.getBinding()).llPhone;
      Intrinsics.checkNotNullExpressionValue(var4, "binding.llPhone");
      ThemeExpandKt.setViewThemeDrawableColor$default((View)var4, "theme_common_color_dialog_solid", (String)null, 0.0F, 6, (Object)null);
      var3 = ((DialogSecurityPhoneCheckLayoutBinding)this.getBinding()).etLoginSecurityPhoneNum;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.etLoginSecurityPhoneNum");
      ThemeExpandKt.setViewThemeHitColor$default((View)var3, "theme_common_color_hint", false, false, 6, (Object)null);
      var3 = ((DialogSecurityPhoneCheckLayoutBinding)this.getBinding()).etLoginSecurityPhoneNum;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.etLoginSecurityPhoneNum");
      ThemeExpandKt.setViewThemeDrawableColor$default((View)var3, "theme_common_color_dialog_solid", (String)null, 0.0F, 6, (Object)null);
      TextView var5 = ((DialogSecurityPhoneCheckLayoutBinding)this.getBinding()).tvCheckPhoneNumTips;
      Intrinsics.checkNotNullExpressionValue(var5, "binding.tvCheckPhoneNumTips");
      ThemeExpandKt.setViewThemeColor((View)var5, "theme_common_color_des");
      var3 = ((DialogSecurityPhoneCheckLayoutBinding)this.getBinding()).etLoginSecurityPhoneCode;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.etLoginSecurityPhoneCode");
      ThemeExpandKt.setViewThemeHitColor$default((View)var3, "theme_common_color_hint", false, false, 6, (Object)null);
      var3 = ((DialogSecurityPhoneCheckLayoutBinding)this.getBinding()).etLoginSecurityPhoneCode;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.etLoginSecurityPhoneCode");
      ThemeExpandKt.setViewThemeDrawableColor$default((View)var3, "theme_common_color_dialog_solid", (String)null, 0.0F, 6, (Object)null);
   }

   private final BlockPuzzleDialog getMBlockPuzzleDialog() {
      return (BlockPuzzleDialog)this.mBlockPuzzleDialog$delegate.getValue();
   }

   // $FF: synthetic method
   public static SecurityPhoneCheckDialog setLeftBtn$default(SecurityPhoneCheckDialog var0, int var1, Function0 var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = null;
      }

      var0.setLeftDes(var1);
      var0.setLeftClick(var2);
      return var0;
   }

   private static final void show$lambda$8$lambda$4(SecurityPhoneCheckDialog var0, View var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      Editable var2 = ((DialogSecurityPhoneCheckLayoutBinding)var0.getBinding()).etLoginSecurityPhoneNum.getText();
      CharSequence var4;
      if (var2 != null) {
         var4 = StringsKt.trim((CharSequence)var2);
      } else {
         var4 = null;
      }

      if (TextUtils.isEmpty(var4)) {
         UIExtsKt.toast$default((Context)var0.getContext(), var0.getContext().getResources().getString(R.string.pLogin_login_security_phone_num_1), 0, 2, (Object)null);
         SensorsDataAutoTrackHelper.trackViewOnClick(var1);
      } else {
         String var3 = var0.phoneMd5;
         var2 = ((DialogSecurityPhoneCheckLayoutBinding)var0.getBinding()).etLoginSecurityPhoneNum.getText();
         if (var2 != null) {
            var4 = StringsKt.trim((CharSequence)var2);
         } else {
            var4 = null;
         }

         if (Intrinsics.areEqual(var3, MD5Utils.MD5(String.valueOf(var4)))) {
            var0.getMBlockPuzzleDialog().show();
            var0.getMBlockPuzzleDialog().setOnResultsListener((BlockPuzzleDialog.OnResultsListener)(new BlockPuzzleDialog.OnResultsListener(var0) {
               final SecurityPhoneCheckDialog this$0;

               {
                  this.this$0 = var1;
               }

               public void onResultsClick(String var1) {
                  Intrinsics.checkNotNullParameter(var1, "result");
                  this.this$0.getMBlockPuzzleDialog().refresh();
                  this.this$0.getMBlockPuzzleDialog().dismiss();
                  Context var2 = this.this$0.getContext();
                  Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type android.content.ContextWrapper");
                  var2 = ((ContextWrapper)var2).getBaseContext();
                  Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type com.tpln.desktop_login.activity.LoginActivity");
                  LoginActivity var3 = (LoginActivity)var2;
                  Editable var4 = ((DialogSecurityPhoneCheckLayoutBinding)this.this$0.getBinding()).etLoginSecurityPhoneNum.getText();
                  CharSequence var5;
                  if (var4 != null) {
                     var5 = StringsKt.trim((CharSequence)var4);
                  } else {
                     var5 = null;
                  }

                  var3.getCode(String.valueOf(var5), var1);
               }
            }));
         } else {
            UIExtsKt.toast$default((Context)var0.getContext(), var0.getContext().getResources().getString(R.string.pLogin_login_security_phone_num_error), 0, 2, (Object)null);
         }

         SensorsDataAutoTrackHelper.trackViewOnClick(var1);
      }
   }

   private static final void show$lambda$8$lambda$5(SecurityPhoneCheckDialog var0, View var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      Context var2 = var0.getContext();
      Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type android.content.ContextWrapper");
      var2 = ((ContextWrapper)var2).getBaseContext();
      Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type com.tpln.desktop_login.activity.LoginActivity");
      LoginActivity var4 = (LoginActivity)var2;
      Editable var7 = ((DialogSecurityPhoneCheckLayoutBinding)var0.getBinding()).etLoginSecurityPhoneNum.getText();
      Object var3 = null;
      CharSequence var8;
      if (var7 != null) {
         var8 = StringsKt.trim((CharSequence)var7);
      } else {
         var8 = null;
      }

      String var9 = String.valueOf(var8);
      Editable var5 = ((DialogSecurityPhoneCheckLayoutBinding)var0.getBinding()).etLoginSecurityPhoneCode.getText();
      CharSequence var6 = (CharSequence)var3;
      if (var5 != null) {
         var6 = StringsKt.trim((CharSequence)var5);
      }

      var4.checkMsgCodeAndLogin(var9, String.valueOf(var6));
      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   private static final void show$lambda$8$lambda$6(SecurityPhoneCheckDialog var0, View var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      var0.dismiss();
      Function0 var2 = var0.rightClick;
      if (var2 != null) {
         var2.invoke();
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   private static final void show$lambda$8$lambda$7(SecurityPhoneCheckDialog var0, View var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      Bitmap var2 = IdentifyingCode.getInstance().createBitmap();
      ((DialogSecurityPhoneCheckLayoutBinding)var0.getBinding()).ivCode.setImageBitmap(var2);
      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   public void afterTextChanged(Editable var1) {
   }

   public void beforeTextChanged(CharSequence var1, int var2, int var3, int var4) {
   }

   public final void getCodeEnable(boolean var1) {
      String var2 = ((DialogSecurityPhoneCheckLayoutBinding)this.getBinding()).tvGetCode.getText().toString();
      String var3 = this.getContext().getString(R.string.tpLogin_forget_psw_get_code_remain_time1);
      Intrinsics.checkNotNullExpressionValue(var3, "context.getString(R.stri…sw_get_code_remain_time1)");
      if (!StringsKt.startsWith$default(var2, var3, false, 2, (Object)null) || ((DialogSecurityPhoneCheckLayoutBinding)this.getBinding()).tvGetCode.getText().toString().length() <= 4) {
         TextView var4;
         if (var1) {
            ((DialogSecurityPhoneCheckLayoutBinding)this.getBinding()).tvGetCode.setEnabled(true);
            ((DialogSecurityPhoneCheckLayoutBinding)this.getBinding()).tvGetCode.setBackgroundResource(R.drawable.shape_bg_btn_phonecode_clickable);
            var4 = ((DialogSecurityPhoneCheckLayoutBinding)this.getBinding()).tvGetCode;
            Intrinsics.checkNotNullExpressionValue(var4, "binding.tvGetCode");
            ThemeExpandKt.setViewThemeColor((View)var4, "theme_common_color_btn");
            var4 = ((DialogSecurityPhoneCheckLayoutBinding)this.getBinding()).tvGetCode;
            Intrinsics.checkNotNullExpressionValue(var4, "binding.tvGetCode");
            ThemeExpandKt.setViewThemeDrawableColor$default((View)var4, "theme_common_color_hint", (String)null, 0.0F, 6, (Object)null);
         } else {
            ((DialogSecurityPhoneCheckLayoutBinding)this.getBinding()).tvGetCode.setEnabled(false);
            ((DialogSecurityPhoneCheckLayoutBinding)this.getBinding()).tvGetCode.setBackgroundResource(R.drawable.shape_bg_btn_get_code);
            var4 = ((DialogSecurityPhoneCheckLayoutBinding)this.getBinding()).tvGetCode;
            Intrinsics.checkNotNullExpressionValue(var4, "binding.tvGetCode");
            ThemeExpandKt.setViewThemeDrawableColor$default((View)var4, "theme_common_color_hint_50", (String)null, 0.0F, 6, (Object)null);
            var4 = ((DialogSecurityPhoneCheckLayoutBinding)this.getBinding()).tvGetCode;
            Intrinsics.checkNotNullExpressionValue(var4, "binding.tvGetCode");
            ThemeExpandKt.setViewThemeColor((View)var4, "theme_common_color_disable");
         }

      }
   }

   public final Integer getDes() {
      return this.des;
   }

   public int getLayoutId() {
      return R.layout.dialog_security_phone_check_layout;
   }

   public final Function0<Unit> getLeftClick() {
      return this.leftClick;
   }

   public final Integer getLeftDes() {
      return this.leftDes;
   }

   public final boolean getOneChoice() {
      return this.oneChoice;
   }

   public final void getPhoneCodeSuccess() {
      TextView var1 = ((DialogSecurityPhoneCheckLayoutBinding)this.getBinding()).tvGetCode;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.tvGetCode");
      Context var2 = this.getContext();
      Intrinsics.checkNotNullExpressionValue(var2, "context");
      (new CountDownTimerUtils(var1, 180000L, 1000L, var2)).start();
   }

   public final String getPhoneMd5() {
      return this.phoneMd5;
   }

   public final Function0<Unit> getRightClick() {
      return this.rightClick;
   }

   public final Integer getRightDes() {
      return this.rightDes;
   }

   public final String getTitleDes() {
      return this.titleDes;
   }

   public void initView(DialogSecurityPhoneCheckLayoutBinding var1) {
      Intrinsics.checkNotNullParameter(var1, "binding");
      if (this.oneChoice) {
         TextView var3 = var1.cancel;
         Intrinsics.checkNotNullExpressionValue(var3, "binding.cancel");
         View var4 = (View)var3;
         ViewGroup.LayoutParams var2 = var4.getLayoutParams();
         Objects.requireNonNull(var2, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
         var2 = (ViewGroup.LayoutParams)((RelativeLayout.LayoutParams)var2);
         ((RelativeLayout.LayoutParams)var2).addRule(13);
         var4.setLayoutParams(var2);
      }

      this.applyTheme();
   }

   public void initWidthHeight() {
      DialogKt.setWidth((BaseDialog)this, 0.775F);
   }

   public final void nextStepEnable(boolean var1) {
      TextView var2;
      if (var1) {
         ((DialogSecurityPhoneCheckLayoutBinding)this.getBinding()).cancel.setEnabled(true);
         ((DialogSecurityPhoneCheckLayoutBinding)this.getBinding()).cancel.setBackgroundResource(R.drawable.selector_common_btn_bg_desktop);
         var2 = ((DialogSecurityPhoneCheckLayoutBinding)this.getBinding()).cancel;
         Intrinsics.checkNotNullExpressionValue(var2, "binding.cancel");
         ThemeExpandKt.setViewThemeSelectorDrawable$default((View)var2, CollectionsKt.listOf(new Triple[]{new Triple(16842919, "theme_common_color_hint", 40.0F), new Triple(-16842910, "theme_common_color_btn", 40.0F), new Triple(-16842919, "theme_common_color_hint", 40.0F), new Triple(16842910, "theme_common_color_hint", 40.0F)}), false, 2, (Object)null);
         var2 = ((DialogSecurityPhoneCheckLayoutBinding)this.getBinding()).cancel;
         Intrinsics.checkNotNullExpressionValue(var2, "binding.cancel");
         ThemeExpandKt.setViewThemeColor((View)var2, "theme_common_color_btn");
      } else {
         ((DialogSecurityPhoneCheckLayoutBinding)this.getBinding()).cancel.setEnabled(false);
         ((DialogSecurityPhoneCheckLayoutBinding)this.getBinding()).cancel.setBackgroundResource(R.drawable.shape_bg_btn_get_code);
         var2 = ((DialogSecurityPhoneCheckLayoutBinding)this.getBinding()).cancel;
         Intrinsics.checkNotNullExpressionValue(var2, "binding.cancel");
         ThemeExpandKt.setViewThemeDrawableColor$default((View)var2, "theme_common_color_hint_50", (String)null, 0.0F, 6, (Object)null);
         var2 = ((DialogSecurityPhoneCheckLayoutBinding)this.getBinding()).cancel;
         Intrinsics.checkNotNullExpressionValue(var2, "binding.cancel");
         ThemeExpandKt.setViewThemeColor((View)var2, "theme_common_color_disable");
      }

   }

   public void onTextChanged(CharSequence var1, int var2, int var3, int var4) {
      DialogSecurityPhoneCheckLayoutBinding var6 = (DialogSecurityPhoneCheckLayoutBinding)this.getBinding();
      Editable var7 = var6.etLoginSecurityPhoneCode.getText();
      Object var5 = null;
      if (var7 != null) {
         Intrinsics.checkNotNullExpressionValue(var7, "text");
         var1 = StringsKt.trim((CharSequence)var7);
      } else {
         var1 = null;
      }

      label30: {
         if (String.valueOf(var1).length() == 6) {
            var7 = var6.etLoginSecurityPhoneNum.getText();
            if (var7 != null) {
               Intrinsics.checkNotNullExpressionValue(var7, "text");
               var1 = StringsKt.trim((CharSequence)var7);
            } else {
               var1 = null;
            }

            if (String.valueOf(var1).length() == 11) {
               this.nextStepEnable(true);
               break label30;
            }
         }

         this.nextStepEnable(false);
      }

      Editable var8 = var6.etLoginSecurityPhoneNum.getText();
      var1 = (CharSequence)var5;
      if (var8 != null) {
         Intrinsics.checkNotNullExpressionValue(var8, "text");
         var1 = StringsKt.trim((CharSequence)var8);
      }

      if (String.valueOf(var1).length() == 11) {
         this.getCodeEnable(true);
      } else {
         this.getCodeEnable(false);
      }

   }

   public final SecurityPhoneCheckDialog setDes(int var1) {
      this.des = var1;
      return this;
   }

   public final void setDes(Integer var1) {
      this.des = var1;
   }

   public final SecurityPhoneCheckDialog setLeftBtn(int var1, Function0<Unit> var2) {
      this.setLeftDes(var1);
      this.setLeftClick(var2);
      return this;
   }

   public final void setLeftClick(Function0<Unit> var1) {
      this.leftClick = var1;
   }

   public final void setLeftDes(Integer var1) {
      this.leftDes = var1;
   }

   public final SecurityPhoneCheckDialog setPhoneMd5(String var1) {
      Intrinsics.checkNotNullParameter(var1, "phoneMd5");
      this.phoneMd5 = var1;
      return this;
   }

   public final void setPhoneMd5(String var1) {
      this.phoneMd5 = var1;
   }

   public final void setRightClick(Function0<Unit> var1) {
      this.rightClick = var1;
   }

   public final void setRightDes(Integer var1) {
      this.rightDes = var1;
   }

   public final void setTitleDes(String var1) {
      this.titleDes = var1;
   }

   public final SecurityPhoneCheckDialog setTitles(String var1) {
      Intrinsics.checkNotNullParameter(var1, "title");
      this.titleDes = var1;
      return this;
   }

   public void show() {
      this.getCodeEnable(false);
      this.nextStepEnable(false);
      DialogSecurityPhoneCheckLayoutBinding var2 = (DialogSecurityPhoneCheckLayoutBinding)this.getBinding();
      NoShareEditText var4 = var2.etLoginSecurityPhoneCode;
      TextWatcher var3 = (TextWatcher)this;
      var4.addTextChangedListener(var3);
      var2.etLoginSecurityPhoneNum.addTextChangedListener(var3);
      TextView var5 = var2.tvCheckPhoneNumTips;
      StringCompanionObject var7 = StringCompanionObject.INSTANCE;
      String var9 = this.getContext().getString(R.string.tpLogin_login_by_security_phone_num);
      Intrinsics.checkNotNullExpressionValue(var9, "context.getString(R.stri…in_by_security_phone_num)");
      var9 = String.format(var9, Arrays.copyOf(new Object[]{this.titleDes}, 1));
      Intrinsics.checkNotNullExpressionValue(var9, "format(format, *args)");
      var5.setText((CharSequence)var9);
      Integer var6 = this.des;
      int var1;
      if (var6 != null) {
         var1 = ((Number)var6).intValue();
         var2.des.setText(var1);
      }

      var6 = this.leftDes;
      if (var6 != null) {
         var1 = ((Number)var6).intValue();
         var2.cancel.setText(var1);
      }

      var2.tvGetCode.setOnClickListener(new SecurityPhoneCheckDialog$$ExternalSyntheticLambda0(this));
      var2.cancel.setOnClickListener(new SecurityPhoneCheckDialog$$ExternalSyntheticLambda2(this));
      var2.ivDesktopClose.setOnClickListener(new SecurityPhoneCheckDialog$$ExternalSyntheticLambda1(this));
      Bitmap var8 = IdentifyingCode.getInstance().createBitmap();
      var2.ivCode.setImageBitmap(var8);
      var2.ivCode.setOnClickListener(new SecurityPhoneCheckDialog$$ExternalSyntheticLambda3(this));
      super.show();
   }
}
