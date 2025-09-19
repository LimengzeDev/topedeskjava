package com.tpln.desktop_login.view;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.desktop_login.R;
import com.tpln.desktop_login.databinding.DialogRemoteLoginLayoutBinding;
import com.tpln.view.dialog.BaseDialog;
import com.tpln.view.exts.DialogKt;
import com.tpln.view.theme.ThemeExpandKt;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u001d\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010$\u001a\u00020\u0011H\u0002J\b\u0010%\u001a\u00020\tH\u0016J\u0010\u0010&\u001a\u00020\u00112\u0006\u0010'\u001a\u00020\u0002H\u0016J\b\u0010(\u001a\u00020\u0011H\u0016J\u0010\u0010\f\u001a\u00020\u00002\b\b\u0001\u0010\b\u001a\u00020\tJ&\u0010)\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\t2\u0010\b\n\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H\u0086\bø\u0001\u0000J\u001c\u0010+\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\t2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010J\u000e\u0010,\u001a\u00020\u00002\u0006\u0010!\u001a\u00020\tJ\b\u0010-\u001a\u00020\u0011H\u0016R\"\u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0016\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\u0017\u0010\u000b\"\u0004\b\u0018\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\"\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0013\"\u0004\b\u001d\u0010\u0015R\u001e\u0010\u001e\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\u001f\u0010\u000b\"\u0004\b \u0010\rR\u001e\u0010!\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\"\u0010\u000b\"\u0004\b#\u0010\r\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006."},
   d2 = {"Lcom/tpln/desktop_login/view/RemoteLoginDialog;", "Lcom/tpln/view/dialog/BaseDialog;", "Lcom/tpln/desktop_login/databinding/DialogRemoteLoginLayoutBinding;", "context", "Landroid/content/Context;", "oneChoice", "", "(Landroid/content/Context;Z)V", "des", "", "getDes", "()Ljava/lang/Integer;", "setDes", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "leftClick", "Lkotlin/Function0;", "", "getLeftClick", "()Lkotlin/jvm/functions/Function0;", "setLeftClick", "(Lkotlin/jvm/functions/Function0;)V", "leftDes", "getLeftDes", "setLeftDes", "getOneChoice", "()Z", "rightClick", "getRightClick", "setRightClick", "rightDes", "getRightDes", "setRightDes", "title", "getTitle", "setTitle", "applyTheme", "getLayoutId", "initView", "binding", "initWidthHeight", "setLeftBtn", "click", "setRightBtn", "setTitles", "show", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class RemoteLoginDialog extends BaseDialog<DialogRemoteLoginLayoutBinding> {
   private Integer des;
   private Function0<Unit> leftClick;
   private Integer leftDes;
   private final boolean oneChoice;
   private Function0<Unit> rightClick;
   private Integer rightDes;
   private Integer title;

   // $FF: synthetic method
   public static void $r8$lambda$5qby_v4HObOHEyQlT20jueq9oIs(RemoteLoginDialog var0, View var1) {
      show$lambda$7$lambda$4(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$nh86Pb98dke9oRAXOimp8by0fJQ(RemoteLoginDialog var0, View var1) {
      show$lambda$7$lambda$6(var0, var1);
   }

   public RemoteLoginDialog(Context var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "context");
      super(var1);
      this.oneChoice = var2;
   }

   // $FF: synthetic method
   public RemoteLoginDialog(Context var1, boolean var2, int var3, DefaultConstructorMarker var4) {
      if ((var3 & 2) != 0) {
         var2 = false;
      }

      this(var1, var2);
   }

   private final void applyTheme() {
      RelativeLayout var1 = ((DialogRemoteLoginLayoutBinding)this.getBinding()).rlContent;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.rlContent");
      ThemeExpandKt.setViewThemeIcon$default((View)var1, "theme_common_icon_bg_dialog", false, false, 6, (Object)null);
      TextView var3 = ((DialogRemoteLoginLayoutBinding)this.getBinding()).cancel;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.cancel");
      ThemeExpandKt.setViewThemeColor((View)var3, "theme_common_color_btn");
      var3 = ((DialogRemoteLoginLayoutBinding)this.getBinding()).cancel;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.cancel");
      ThemeExpandKt.setViewThemeDrawableColor$default((View)var3, (String)null, "theme_common_color_stroke", 2.0F, 1, (Object)null);
      var3 = ((DialogRemoteLoginLayoutBinding)this.getBinding()).ok;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.ok");
      View var4 = (View)var3;
      Float var2 = 40.0F;
      ThemeExpandKt.setViewThemeSelectorDrawable$default(var4, CollectionsKt.listOf(new Triple[]{new Triple(16842919, "theme_common_color_hint", var2), new Triple(-16842910, "theme_common_color_btn", var2), new Triple(-16842919, "theme_common_color_hint", var2), new Triple(16842910, "theme_common_color_hint", var2)}), false, 2, (Object)null);
      var3 = ((DialogRemoteLoginLayoutBinding)this.getBinding()).ok;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.ok");
      ThemeExpandKt.setViewThemeColor((View)var3, "theme_common_color_btn");
   }

   // $FF: synthetic method
   public static RemoteLoginDialog setLeftBtn$default(RemoteLoginDialog var0, int var1, Function0 var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = null;
      }

      var0.setLeftDes(var1);
      var0.setLeftClick(var2);
      return var0;
   }

   private static final void show$lambda$7$lambda$4(RemoteLoginDialog var0, View var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      var0.dismiss();
      Function0 var2 = var0.leftClick;
      if (var2 != null) {
         var2.invoke();
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   private static final void show$lambda$7$lambda$6(RemoteLoginDialog var0, View var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      var0.dismiss();
      Function0 var2 = var0.rightClick;
      if (var2 != null) {
         var2.invoke();
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   public final Integer getDes() {
      return this.des;
   }

   public int getLayoutId() {
      return R.layout.dialog_remote_login_layout;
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

   public final Integer getTitle() {
      return this.title;
   }

   public void initView(DialogRemoteLoginLayoutBinding var1) {
      Intrinsics.checkNotNullParameter(var1, "binding");
      if (this.oneChoice) {
         TextView var2 = var1.cancel;
         Intrinsics.checkNotNullExpressionValue(var2, "binding.cancel");
         View var5 = (View)var2;
         ViewGroup.LayoutParams var3 = var5.getLayoutParams();
         Objects.requireNonNull(var3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
         var3 = (ViewGroup.LayoutParams)((RelativeLayout.LayoutParams)var3);
         ((RelativeLayout.LayoutParams)var3).addRule(13);
         var5.setLayoutParams(var3);
         TextView var4 = var1.ok;
         Intrinsics.checkNotNullExpressionValue(var4, "binding.ok");
         ((View)var4).setVisibility(8);
      }

      this.applyTheme();
   }

   public void initWidthHeight() {
      DialogKt.setWidth((BaseDialog)this, 0.775F);
   }

   public final RemoteLoginDialog setDes(int var1) {
      this.des = var1;
      return this;
   }

   public final void setDes(Integer var1) {
      this.des = var1;
   }

   public final RemoteLoginDialog setLeftBtn(int var1, Function0<Unit> var2) {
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

   public final RemoteLoginDialog setRightBtn(int var1, Function0<Unit> var2) {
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

   public final void setTitle(Integer var1) {
      this.title = var1;
   }

   public final RemoteLoginDialog setTitles(int var1) {
      this.title = var1;
      return this;
   }

   public void show() {
      DialogRemoteLoginLayoutBinding var2 = (DialogRemoteLoginLayoutBinding)this.getBinding();
      Integer var3 = this.title;
      int var1;
      if (var3 != null) {
         var1 = ((Number)var3).intValue();
         var2.title.setText(var1);
      }

      var3 = this.des;
      if (var3 != null) {
         var1 = ((Number)var3).intValue();
         var2.des.setText(var1);
      }

      var3 = this.leftDes;
      if (var3 != null) {
         var1 = ((Number)var3).intValue();
         var2.cancel.setText(var1);
      }

      var2.cancel.setOnClickListener(new RemoteLoginDialog$$ExternalSyntheticLambda0(this));
      var3 = this.rightDes;
      if (var3 != null) {
         var1 = ((Number)var3).intValue();
         var2.ok.setText(var1);
      }

      var2.ok.setOnClickListener(new RemoteLoginDialog$$ExternalSyntheticLambda1(this));
      super.show();
   }
}
