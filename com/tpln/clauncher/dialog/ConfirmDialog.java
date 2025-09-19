package com.tpln.clauncher.dialog;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.tpln.clauncher.databinding.DialogConfirmBinding;
import com.tpln.core.exts.ViewKt;
import com.tpln.view.dialog.BaseDialog;
import com.tpln.view.exts.DialogKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0006\u0010\f\u001a\u00020\u0000J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016J\b\u0010\u000f\u001a\u00020\bH\u0016J\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0012J\u0014\u0010\u0013\u001a\u00020\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0014\u0010\u0014\u001a\u00020\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u000e\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0012R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"},
   d2 = {"Lcom/tpln/clauncher/dialog/ConfirmDialog;", "Lcom/tpln/view/dialog/BaseDialog;", "Lcom/tpln/clauncher/databinding/DialogConfirmBinding;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "onCancelListener", "Lkotlin/Function0;", "", "onConfirmListener", "getLayoutId", "", "hideContent", "initView", "binding", "initWidthHeight", "setContent", "title", "", "setOnCancelListener", "setOnConfirmListener", "setTitle", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class ConfirmDialog extends BaseDialog<DialogConfirmBinding> {
   private Function0<Unit> onCancelListener;
   private Function0<Unit> onConfirmListener;

   public ConfirmDialog(Context var1) {
      Intrinsics.checkNotNullParameter(var1, "context");
      super(var1, 2131886306);
   }

   public int getLayoutId() {
      return 2131492964;
   }

   public final ConfirmDialog hideContent() {
      TextView var1 = ((DialogConfirmBinding)this.getBinding()).tvContent;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.tvContent");
      ViewKt.gone((View)var1);
      return this;
   }

   public void initView(DialogConfirmBinding var1) {
      Intrinsics.checkNotNullParameter(var1, "binding");
      this.setCanceledOnTouchOutside(true);
      ViewKt.clickDelay$default((View)var1.ivCancel, (Function1)(new Function1<ImageView, Unit>(this) {
         final ConfirmDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.cancel();
            Function0 var2 = this.this$0.onCancelListener;
            if (var2 != null) {
               var2.invoke();
            }

         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.ivSure, (Function1)(new Function1<ImageView, Unit>(this) {
         final ConfirmDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.dismiss();
            Function0 var2 = this.this$0.onConfirmListener;
            if (var2 != null) {
               var2.invoke();
            }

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

   public final ConfirmDialog setContent(String var1) {
      Intrinsics.checkNotNullParameter(var1, "title");
      ((DialogConfirmBinding)this.getBinding()).tvContent.setText((CharSequence)var1);
      return this;
   }

   public final ConfirmDialog setOnCancelListener(Function0<Unit> var1) {
      Intrinsics.checkNotNullParameter(var1, "onCancelListener");
      this.onCancelListener = var1;
      return this;
   }

   public final ConfirmDialog setOnConfirmListener(Function0<Unit> var1) {
      Intrinsics.checkNotNullParameter(var1, "onConfirmListener");
      this.onConfirmListener = var1;
      return this;
   }

   public final ConfirmDialog setTitle(String var1) {
      Intrinsics.checkNotNullParameter(var1, "title");
      ((DialogConfirmBinding)this.getBinding()).tvTitle.setText((CharSequence)var1);
      return this;
   }
}
