package com.tpln.clauncher.dialog;

import android.animation.Animator;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ImageView.ScaleType;
import androidx.constraintlayout.widget.Group;
import androidx.core.content.ContextCompat;
import com.airbnb.lottie.LottieAnimationView;
import com.tpln.clauncher.databinding.LauncherDialogWeekPlantConfirmBinding;
import com.tpln.core.exts.ContextKt;
import com.tpln.core.exts.ViewKt;
import com.tpln.view.dialog.BaseDialog;
import com.tpln.view.exts.DialogKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0015\u001a\u00020\u000bH\u0016J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0002H\u0016J\b\u0010\u0018\u001a\u00020\u0013H\u0016J.\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000bJ\u0014\u0010\u001f\u001a\u00020\u00002\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012J\u0014\u0010 \u001a\u00020\u00002\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012R\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\tR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"},
   d2 = {"Lcom/tpln/clauncher/dialog/ConfirmWeekPlantDialog;", "Lcom/tpln/view/dialog/BaseDialog;", "Lcom/tpln/clauncher/databinding/LauncherDialogWeekPlantConfirmBinding;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "animIn", "", "", "[Ljava/lang/String;", "animIndex", "", "animOut", "listener", "Landroid/animation/Animator$AnimatorListener;", "getListener", "()Landroid/animation/Animator$AnimatorListener;", "onCancelListener", "Lkotlin/Function0;", "", "onConfirmListener", "getLayoutId", "initView", "binding", "initWidthHeight", "setContent", "plantStart", "plantEnd", "name", "planMonth", "seq", "setOnCancelListener", "setOnConfirmListener", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class ConfirmWeekPlantDialog extends BaseDialog<LauncherDialogWeekPlantConfirmBinding> {
   private String[] animIn;
   private int animIndex;
   private String[] animOut;
   private final Animator.AnimatorListener listener;
   private Function0<Unit> onCancelListener;
   private Function0<Unit> onConfirmListener;

   public ConfirmWeekPlantDialog(Context var1) {
      Intrinsics.checkNotNullParameter(var1, "context");
      super(var1, 2131886306);
      this.animIn = new String[]{"calendar_loop.json", "flight_loop.json"};
      this.animOut = new String[]{"calendar_close.json", "flight_close.json"};
      this.listener = (Animator.AnimatorListener)(new Animator.AnimatorListener(this) {
         final ConfirmWeekPlantDialog this$0;

         {
            this.this$0 = var1;
         }

         public void onAnimationCancel(Animator var1) {
         }

         public void onAnimationEnd(Animator var1) {
            Function0 var2;
            if (((LauncherDialogWeekPlantConfirmBinding)this.this$0.getBinding()).ivLook.isSelected()) {
               this.this$0.cancel();
               var2 = this.this$0.onConfirmListener;
               if (var2 != null) {
                  var2.invoke();
               }
            } else {
               this.this$0.dismiss();
               var2 = this.this$0.onCancelListener;
               if (var2 != null) {
                  var2.invoke();
               }
            }

         }

         public void onAnimationRepeat(Animator var1) {
         }

         public void onAnimationStart(Animator var1) {
         }
      });
   }

   public int getLayoutId() {
      return 2131493074;
   }

   public final Animator.AnimatorListener getListener() {
      return this.listener;
   }

   public void initView(LauncherDialogWeekPlantConfirmBinding var1) {
      Intrinsics.checkNotNullParameter(var1, "binding");
      this.setCanceledOnTouchOutside(false);
      ViewKt.clickDelay$default((View)var1.ivReady, (Function1)(new Function1<ImageView, Unit>(var1) {
         final LauncherDialogWeekPlantConfirmBinding $this_run;

         {
            this.$this_run = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            Group var2 = this.$this_run.groupLoop;
            Intrinsics.checkNotNullExpressionValue(var2, "groupLoop");
            ViewKt.gone((View)var2);
            this.$this_run.ivReady.setSelected(true);
            this.$this_run.ivLook.setSelected(false);
            this.$this_run.lavAnimOut.playAnimation();
            LottieAnimationView var3 = this.$this_run.lavAnimOut;
            Intrinsics.checkNotNullExpressionValue(var3, "lavAnimOut");
            ViewKt.visible((View)var3);
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.ivLook, (Function1)(new Function1<ImageView, Unit>(var1) {
         final LauncherDialogWeekPlantConfirmBinding $this_run;

         {
            this.$this_run = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            Group var2 = this.$this_run.groupLoop;
            Intrinsics.checkNotNullExpressionValue(var2, "groupLoop");
            ViewKt.gone((View)var2);
            this.$this_run.ivReady.setSelected(false);
            this.$this_run.ivLook.setSelected(true);
            this.$this_run.lavAnimOut.playAnimation();
            LottieAnimationView var3 = this.$this_run.lavAnimOut;
            Intrinsics.checkNotNullExpressionValue(var3, "lavAnimOut");
            ViewKt.visible((View)var3);
         }
      }), 0, 0, false, 14, (Object)null);
      this.animIndex = RangesKt.random(ArraysKt.getIndices(this.animIn), (Random)Random.Default);
      var1.lavAnim.setScaleType(ScaleType.FIT_XY);
      var1.lavAnim.setImageAssetsFolder("images/");
      var1.lavAnim.setAnimation(this.animIn[this.animIndex]);
      var1.lavAnim.setRepeatCount(-1);
      var1.lavAnim.playAnimation();
      var1.lavAnimOut.setScaleType(ScaleType.FIT_XY);
      var1.lavAnimOut.setImageAssetsFolder("images/");
      var1.lavAnimOut.setAnimation(this.animOut[this.animIndex]);
      var1.lavAnimOut.setRepeatCount(0);
      var1.lavAnimOut.addAnimatorListener(this.listener);
   }

   public void initWidthHeight() {
      BaseDialog var1 = (BaseDialog)this;
      DialogKt.setWidth(var1, 1.0F);
      DialogKt.setHeight(var1, 1.0F);
      Window var2 = this.getWindow();
      if (var2 != null) {
         var2.setBackgroundDrawable((Drawable)(new ColorDrawable(0)));
      }

   }

   public final ConfirmWeekPlantDialog setContent(String var1, String var2, String var3, int var4, int var5) {
      Intrinsics.checkNotNullParameter(var1, "plantStart");
      Intrinsics.checkNotNullParameter(var2, "plantEnd");
      Intrinsics.checkNotNullParameter(var3, "name");
      TextView var8 = ((LauncherDialogWeekPlantConfirmBinding)this.getBinding()).tvTitle;
      StringBuilder var9 = new StringBuilder();
      var9.append(this.getContext().getString(2131821435));
      var9.append(": ");
      var9.append(var1);
      var9.append(" - ");
      var9.append(var2);
      var8.setText((CharSequence)var9.toString());
      ((LauncherDialogWeekPlantConfirmBinding)this.getBinding()).tvName.setText((CharSequence)this.getContext().getString(2131820989, new Object[]{var3}));
      SpannableStringBuilder var10 = new SpannableStringBuilder();
      Context var11 = this.getContext();
      Intrinsics.checkNotNullExpressionValue(var11, "context");
      String[] var12 = ContextKt.getStringArray(var11, 2130903045);
      if (var12 != null) {
         var3 = (String)ArraysKt.getOrNull(var12, this.animIndex);
         if (var3 != null) {
            StringCompanionObject var13 = StringCompanionObject.INSTANCE;
            var2 = String.format(var3, Arrays.copyOf(new Object[]{String.valueOf(var4), String.valueOf(var5)}, 2));
            Intrinsics.checkNotNullExpressionValue(var2, "format(format, *args)");
            var10.append((CharSequence)var2);
         }
      }

      CharSequence var14 = (CharSequence)var10;
      StringBuilder var15 = new StringBuilder();
      var15.append(var4);
      var15.append(this.getContext().getString(2131820869));
      int var7 = StringsKt.indexOf$default(var14, var15.toString(), 0, false, 6, (Object)null);
      var15 = new StringBuilder();
      var15.append(this.getContext().getString(2131820812));
      var15.append(var5);
      int var6 = StringsKt.indexOf$default(var14, var15.toString(), 0, false, 6, (Object)null) + 1;
      var10.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.getContext(), 2131099844)), var7, String.valueOf(var4).length() + var7, 17);
      var10.setSpan(new AbsoluteSizeSpan(30, true), var7, String.valueOf(var4).length() + var7, 17);
      var10.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.getContext(), 2131099844)), var6, String.valueOf(var5).length() + var6, 17);
      var10.setSpan(new AbsoluteSizeSpan(30, true), var6, String.valueOf(var5).length() + var6, 17);
      ((LauncherDialogWeekPlantConfirmBinding)this.getBinding()).tvContent.setText(var14);
      return this;
   }

   public final ConfirmWeekPlantDialog setOnCancelListener(Function0<Unit> var1) {
      Intrinsics.checkNotNullParameter(var1, "onCancelListener");
      this.onCancelListener = var1;
      return this;
   }

   public final ConfirmWeekPlantDialog setOnConfirmListener(Function0<Unit> var1) {
      Intrinsics.checkNotNullParameter(var1, "onConfirmListener");
      this.onConfirmListener = var1;
      return this;
   }
}
