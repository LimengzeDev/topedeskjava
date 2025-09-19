package com.tpln.desktop_login.view;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.desktop_login.R;
import com.tpln.desktop_login.databinding.DialogSecurityQuestionCheckLayoutBinding;
import com.tpln.view.dialog.BaseDialog;
import com.tpln.view.exts.DialogKt;
import com.tpln.view.theme.ThemeExpandKt;
import com.tpln.view.widget.EditTextWithSouGouInput;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0012\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010'\u001a\u00020\u0011H\u0002J\u0006\u0010(\u001a\u00020\"J\b\u0010)\u001a\u00020\tH\u0016J\u0010\u0010*\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u0002H\u0016J\b\u0010,\u001a\u00020\u0011H\u0016J\u000e\u0010-\u001a\u00020\u00112\u0006\u0010.\u001a\u00020\u0006J\u0010\u0010\f\u001a\u00020\u00002\b\b\u0001\u0010\b\u001a\u00020\tJ&\u0010/\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\t2\u0010\b\n\u00100\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H\u0086\bø\u0001\u0000J\u001c\u00101\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\t2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010J\u000e\u00102\u001a\u00020\u00002\u0006\u0010!\u001a\u00020\"J\b\u00103\u001a\u00020\u0011H\u0016R\"\u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0016\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\u0017\u0010\u000b\"\u0004\b\u0018\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\"\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0013\"\u0004\b\u001d\u0010\u0015R\u001e\u0010\u001e\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\u001f\u0010\u000b\"\u0004\b \u0010\rR\u001c\u0010!\u001a\u0004\u0018\u00010\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00064"},
   d2 = {"Lcom/tpln/desktop_login/view/SecurityQuestionCheckDialog;", "Lcom/tpln/view/dialog/BaseDialog;", "Lcom/tpln/desktop_login/databinding/DialogSecurityQuestionCheckLayoutBinding;", "context", "Landroid/content/Context;", "oneChoice", "", "(Landroid/content/Context;Z)V", "des", "", "getDes", "()Ljava/lang/Integer;", "setDes", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "leftClick", "Lkotlin/Function0;", "", "getLeftClick", "()Lkotlin/jvm/functions/Function0;", "setLeftClick", "(Lkotlin/jvm/functions/Function0;)V", "leftDes", "getLeftDes", "setLeftDes", "getOneChoice", "()Z", "rightClick", "getRightClick", "setRightClick", "rightDes", "getRightDes", "setRightDes", "title", "", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "applyTheme", "getAnswer", "getLayoutId", "initView", "binding", "initWidthHeight", "nextStepEnable", "boolean", "setLeftBtn", "click", "setRightBtn", "setTitles", "show", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class SecurityQuestionCheckDialog extends BaseDialog<DialogSecurityQuestionCheckLayoutBinding> {
   private Integer des;
   private Function0<Unit> leftClick;
   private Integer leftDes;
   private final boolean oneChoice;
   private Function0<Unit> rightClick;
   private Integer rightDes;
   private String title;

   // $FF: synthetic method
   public static void $r8$lambda$hSLlbPL7QL5YIfmtRAVHwn_Oxsc/* $FF was: $r8$lambda$hSLlbPL7QL5YIfmtRAVHwn-Oxsc*/(SecurityQuestionCheckDialog var0, View var1) {
      show$lambda$6$lambda$4(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$ry5pZVOesDlDYhtOpqZHJEq2_uA/* $FF was: $r8$lambda$ry5pZVOesDlDYhtOpqZHJEq2-uA*/(SecurityQuestionCheckDialog var0, View var1) {
      show$lambda$6$lambda$5(var0, var1);
   }

   public SecurityQuestionCheckDialog(Context var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "context");
      super(var1);
      this.oneChoice = var2;
   }

   // $FF: synthetic method
   public SecurityQuestionCheckDialog(Context var1, boolean var2, int var3, DefaultConstructorMarker var4) {
      if ((var3 & 2) != 0) {
         var2 = false;
      }

      this(var1, var2);
   }

   private final void applyTheme() {
      RelativeLayout var1 = ((DialogSecurityQuestionCheckLayoutBinding)this.getBinding()).rlContent;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.rlContent");
      ThemeExpandKt.setViewThemeIcon$default((View)var1, "theme_common_icon_bg_dialog", false, false, 6, (Object)null);
      EditTextWithSouGouInput var2 = ((DialogSecurityQuestionCheckLayoutBinding)this.getBinding()).etLoginSecurityAnswer;
      Intrinsics.checkNotNullExpressionValue(var2, "binding.etLoginSecurityAnswer");
      ThemeExpandKt.setViewThemeHitColor$default((View)var2, "theme_common_color_hint", false, false, 6, (Object)null);
      var2 = ((DialogSecurityQuestionCheckLayoutBinding)this.getBinding()).etLoginSecurityAnswer;
      Intrinsics.checkNotNullExpressionValue(var2, "binding.etLoginSecurityAnswer");
      ThemeExpandKt.setViewThemeDrawableColor$default((View)var2, "theme_common_color_dialog_solid", (String)null, 0.0F, 6, (Object)null);
      ImageView var3 = ((DialogSecurityQuestionCheckLayoutBinding)this.getBinding()).ok;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.ok");
      ThemeExpandKt.setViewThemeIcon$default((View)var3, "theme_common_icon_bg_dialog_close", false, false, 6, (Object)null);
   }

   // $FF: synthetic method
   public static SecurityQuestionCheckDialog setLeftBtn$default(SecurityQuestionCheckDialog var0, int var1, Function0 var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = null;
      }

      var0.setLeftDes(var1);
      var0.setLeftClick(var2);
      return var0;
   }

   private static final void show$lambda$6$lambda$4(SecurityQuestionCheckDialog var0, View var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      Function0 var2 = var0.leftClick;
      if (var2 != null) {
         var2.invoke();
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   private static final void show$lambda$6$lambda$5(SecurityQuestionCheckDialog var0, View var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      var0.dismiss();
      Function0 var2 = var0.rightClick;
      if (var2 != null) {
         var2.invoke();
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   public final String getAnswer() {
      return String.valueOf(((DialogSecurityQuestionCheckLayoutBinding)this.getBinding()).etLoginSecurityAnswer.getText());
   }

   public final Integer getDes() {
      return this.des;
   }

   public int getLayoutId() {
      return R.layout.dialog_security_question_check_layout;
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

   public final Function0<Unit> getRightClick() {
      return this.rightClick;
   }

   public final Integer getRightDes() {
      return this.rightDes;
   }

   public final String getTitle() {
      return this.title;
   }

   public void initView(DialogSecurityQuestionCheckLayoutBinding var1) {
      Intrinsics.checkNotNullParameter(var1, "binding");
      this.nextStepEnable(false);
      if (this.oneChoice) {
         TextView var2 = var1.cancel;
         Intrinsics.checkNotNullExpressionValue(var2, "binding.cancel");
         View var4 = (View)var2;
         ViewGroup.LayoutParams var3 = var4.getLayoutParams();
         Objects.requireNonNull(var3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
         var3 = (ViewGroup.LayoutParams)((RelativeLayout.LayoutParams)var3);
         ((RelativeLayout.LayoutParams)var3).addRule(13);
         var4.setLayoutParams(var3);
      }

      var1.etLoginSecurityAnswer.addTextChangedListener((TextWatcher)(new TextWatcher(var1, this) {
         final DialogSecurityQuestionCheckLayoutBinding $binding;
         final SecurityQuestionCheckDialog this$0;

         {
            this.$binding = var1;
            this.this$0 = var2;
         }

         public void afterTextChanged(Editable var1) {
            Intrinsics.checkNotNullParameter(var1, "s");
            if (var1.length() != 0) {
               var1 = this.$binding.etLoginSecurityAnswer.getText();
               CharSequence var3;
               if (var1 != null) {
                  var3 = StringsKt.trim((CharSequence)var1);
               } else {
                  var3 = null;
               }

               boolean var2;
               if (((CharSequence)String.valueOf(var3)).length() > 0) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               if (var2) {
                  this.this$0.nextStepEnable(true);
                  return;
               }
            }

            this.this$0.nextStepEnable(false);
         }

         public void beforeTextChanged(CharSequence var1, int var2, int var3, int var4) {
            Intrinsics.checkNotNullParameter(var1, "s");
         }

         public void onTextChanged(CharSequence var1, int var2, int var3, int var4) {
            Intrinsics.checkNotNullParameter(var1, "s");
         }
      }));
      this.applyTheme();
   }

   public void initWidthHeight() {
      DialogKt.setWidthHeight((BaseDialog)this, 1.0F, 1.0F);
   }

   public final void nextStepEnable(boolean var1) {
      TextView var2;
      if (var1) {
         ((DialogSecurityQuestionCheckLayoutBinding)this.getBinding()).cancel.setClickable(true);
         ((DialogSecurityQuestionCheckLayoutBinding)this.getBinding()).cancel.setBackgroundResource(R.drawable.selector_common_btn_bg_desktop);
         var2 = ((DialogSecurityQuestionCheckLayoutBinding)this.getBinding()).cancel;
         Intrinsics.checkNotNullExpressionValue(var2, "binding.cancel");
         ThemeExpandKt.setViewThemeSelectorDrawable$default((View)var2, CollectionsKt.listOf(new Triple[]{new Triple(16842919, "theme_common_color_hint", 40.0F), new Triple(-16842910, "theme_common_color_btn", 40.0F), new Triple(-16842919, "theme_common_color_hint", 40.0F), new Triple(16842910, "theme_common_color_hint", 40.0F)}), false, 2, (Object)null);
         var2 = ((DialogSecurityQuestionCheckLayoutBinding)this.getBinding()).cancel;
         Intrinsics.checkNotNullExpressionValue(var2, "binding.cancel");
         ThemeExpandKt.setViewThemeColor((View)var2, "theme_common_color_btn");
      } else {
         ((DialogSecurityQuestionCheckLayoutBinding)this.getBinding()).cancel.setClickable(false);
         ((DialogSecurityQuestionCheckLayoutBinding)this.getBinding()).cancel.setBackgroundResource(R.drawable.shape_bg_btn_disable);
         var2 = ((DialogSecurityQuestionCheckLayoutBinding)this.getBinding()).cancel;
         Intrinsics.checkNotNullExpressionValue(var2, "binding.cancel");
         ThemeExpandKt.setViewThemeDrawableColor$default((View)var2, "theme_common_color_hint", (String)null, 0.0F, 6, (Object)null);
         var2 = ((DialogSecurityQuestionCheckLayoutBinding)this.getBinding()).cancel;
         Intrinsics.checkNotNullExpressionValue(var2, "binding.cancel");
         ThemeExpandKt.setViewThemeColor((View)var2, "theme_common_color_dialog_disable");
      }

   }

   public final SecurityQuestionCheckDialog setDes(int var1) {
      this.des = var1;
      return this;
   }

   public final void setDes(Integer var1) {
      this.des = var1;
   }

   public final SecurityQuestionCheckDialog setLeftBtn(int var1, Function0<Unit> var2) {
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

   public final SecurityQuestionCheckDialog setRightBtn(int var1, Function0<Unit> var2) {
      Intrinsics.checkNotNullParameter(var2, "click");
      this.rightDes = var1;
      this.rightClick = var2;
      return this;
   }

   public final void setRightClick(Function0<Unit> var1) {
      this.rightClick = var1;
   }

   public final void setRightDes(Integer var1) {
      this.rightDes = var1;
   }

   public final void setTitle(String var1) {
      this.title = var1;
   }

   public final SecurityQuestionCheckDialog setTitles(String var1) {
      Intrinsics.checkNotNullParameter(var1, "title");
      this.title = var1;
      return this;
   }

   public void show() {
      DialogSecurityQuestionCheckLayoutBinding var2 = (DialogSecurityQuestionCheckLayoutBinding)this.getBinding();
      String var3 = this.title;
      if (var3 != null) {
         var2.title.setText((CharSequence)var3);
      }

      Integer var4 = this.des;
      int var1;
      if (var4 != null) {
         var1 = ((Number)var4).intValue();
         var2.des.setText(var1);
      }

      var4 = this.leftDes;
      if (var4 != null) {
         var1 = ((Number)var4).intValue();
         var2.cancel.setText(var1);
      }

      var2.cancel.setOnClickListener(new SecurityQuestionCheckDialog$$ExternalSyntheticLambda0(this));
      var2.ok.setOnClickListener(new SecurityQuestionCheckDialog$$ExternalSyntheticLambda1(this));
      super.show();
   }
}
