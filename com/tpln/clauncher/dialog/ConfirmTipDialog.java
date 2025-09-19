package com.tpln.clauncher.dialog;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import com.tpln.clauncher.databinding.LauncherDialogConfirmBinding;
import com.tpln.core.exts.ViewKt;
import com.tpln.view.dialog.BaseDialog;
import com.tpln.view.exts.DialogKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\bJ\u0006\u0010\u0010\u001a\u00020\u0000J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0006\u0010\u0013\u001a\u00020\u0000J\u0010\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0002H\u0016J\b\u0010\u0016\u001a\u00020\fH\u0016J\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0019J)\u0010\u001a\u001a\u00020\u00002!\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0007J)\u0010\u001b\u001a\u00020\u00002!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0007J\u0010\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\bH\u0002R+\u0010\u0006\u001a\u001f\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010\r\u001a\u001f\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"},
   d2 = {"Lcom/tpln/clauncher/dialog/ConfirmTipDialog;", "Lcom/tpln/view/dialog/BaseDialog;", "Lcom/tpln/clauncher/databinding/LauncherDialogConfirmBinding;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "onCancelListener", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "isSelectTip", "", "onConfirmListener", "buildPlantContent", "isCreate", "buildPlantSelectTimeContent", "getLayoutId", "", "hideContent", "initView", "binding", "initWidthHeight", "setContent", "title", "", "setOnCancelListener", "setOnConfirmListener", "updateStatus", "isSelect", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class ConfirmTipDialog extends BaseDialog<LauncherDialogConfirmBinding> {
   private Function1<? super Boolean, Unit> onCancelListener;
   private Function1<? super Boolean, Unit> onConfirmListener;

   public ConfirmTipDialog(Context var1) {
      Intrinsics.checkNotNullParameter(var1, "context");
      super(var1, 2131886306);
   }

   private final void updateStatus(boolean var1) {
      int var2;
      if (var1) {
         var2 = 2131624112;
      } else {
         var2 = 2131624111;
      }

      ((LauncherDialogConfirmBinding)this.getBinding()).tvTip.setCompoundDrawablesWithIntrinsicBounds(AppCompatResources.getDrawable(this.getContext(), var2), (Drawable)null, (Drawable)null, (Drawable)null);
   }

   public final ConfirmTipDialog buildPlantContent(boolean var1) {
      ((LauncherDialogConfirmBinding)this.getBinding()).ivCancel.setImageResource(2131624118);
      ((LauncherDialogConfirmBinding)this.getBinding()).ivSure.setImageResource(2131624115);
      TextView var4 = ((LauncherDialogConfirmBinding)this.getBinding()).tvContent;
      Resources var5 = this.getContext().getResources();
      Integer var3 = 2131820815;
      ((Number)var3).intValue();
      if (!var1) {
         var3 = null;
      }

      int var2;
      if (var3 != null) {
         var2 = var3;
      } else {
         var2 = 2131820816;
      }

      var4.setText((CharSequence)var5.getString(var2));
      return this;
   }

   public final ConfirmTipDialog buildPlantSelectTimeContent() {
      ((LauncherDialogConfirmBinding)this.getBinding()).tvContent.setText((CharSequence)this.getContext().getResources().getString(2131820817));
      ((LauncherDialogConfirmBinding)this.getBinding()).ivCancel.setImageResource(2131624121);
      ((LauncherDialogConfirmBinding)this.getBinding()).ivSure.setImageResource(2131624114);
      this.hideContent();
      return this;
   }

   public int getLayoutId() {
      return 2131493072;
   }

   public final ConfirmTipDialog hideContent() {
      TextView var1 = ((LauncherDialogConfirmBinding)this.getBinding()).tvTip;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.tvTip");
      ViewKt.gone((View)var1);
      return this;
   }

   public void initView(LauncherDialogConfirmBinding var1) {
      Intrinsics.checkNotNullParameter(var1, "binding");
      this.setCanceledOnTouchOutside(false);
      ViewKt.clickDelay$default((View)var1.ivCancel, (Function1)(new Function1<ImageView, Unit>(this, var1) {
         final LauncherDialogConfirmBinding $this_run;
         final ConfirmTipDialog this$0;

         {
            this.this$0 = var1;
            this.$this_run = var2;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.cancel();
            Function1 var2 = this.this$0.onCancelListener;
            if (var2 != null) {
               var2.invoke(this.$this_run.tvTip.isSelected());
            }

         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.ivSure, (Function1)(new Function1<ImageView, Unit>(this, var1) {
         final LauncherDialogConfirmBinding $this_run;
         final ConfirmTipDialog this$0;

         {
            this.this$0 = var1;
            this.$this_run = var2;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.dismiss();
            Function1 var2 = this.this$0.onConfirmListener;
            if (var2 != null) {
               var2.invoke(this.$this_run.tvTip.isSelected());
            }

         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.tvTip, (Function1)(new Function1<TextView, Unit>(this) {
         final ConfirmTipDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            var1.setSelected(var1.isSelected() ^ true);
            this.this$0.updateStatus(var1.isSelected());
         }
      }), 0, 0, false, 14, (Object)null);
   }

   public void initWidthHeight() {
      BaseDialog var1 = (BaseDialog)this;
      DialogKt.setWidth(var1, 0.8F);
      DialogKt.setHeight(var1, 0.5F);
      Window var2 = this.getWindow();
      WindowManager.LayoutParams var3;
      if (var2 != null) {
         var3 = var2.getAttributes();
      } else {
         var3 = null;
      }

      if (var3 != null) {
         var3.gravity = 17;
      }

      var2 = this.getWindow();
      if (var2 != null) {
         var2.setBackgroundDrawable((Drawable)(new ColorDrawable(0)));
      }

   }

   public final ConfirmTipDialog setContent(String var1) {
      Intrinsics.checkNotNullParameter(var1, "title");
      ((LauncherDialogConfirmBinding)this.getBinding()).tvContent.setText((CharSequence)var1);
      return this;
   }

   public final ConfirmTipDialog setOnCancelListener(Function1<? super Boolean, Unit> var1) {
      Intrinsics.checkNotNullParameter(var1, "onCancelListener");
      this.onCancelListener = var1;
      return this;
   }

   public final ConfirmTipDialog setOnConfirmListener(Function1<? super Boolean, Unit> var1) {
      Intrinsics.checkNotNullParameter(var1, "onConfirmListener");
      this.onConfirmListener = var1;
      return this;
   }
}
