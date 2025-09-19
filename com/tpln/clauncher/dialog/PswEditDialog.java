package com.tpln.clauncher.dialog;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import com.tpln.clauncher.databinding.DialogPswEditBinding;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.exts.ViewKt;
import com.tpln.view.dialog.BaseDialog;
import com.tpln.view.exts.DialogKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\u0010\tJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0002H\u0016J\b\u0010\u0012\u001a\u00020\bH\u0016R&\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0013"},
   d2 = {"Lcom/tpln/clauncher/dialog/PswEditDialog;", "Lcom/tpln/view/dialog/BaseDialog;", "Lcom/tpln/clauncher/databinding/DialogPswEditBinding;", "context", "Landroid/content/Context;", "callBack", "Lkotlin/Function1;", "", "", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V", "getCallBack", "()Lkotlin/jvm/functions/Function1;", "setCallBack", "(Lkotlin/jvm/functions/Function1;)V", "getLayoutId", "", "initView", "binding", "initWidthHeight", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class PswEditDialog extends BaseDialog<DialogPswEditBinding> {
   private Function1<? super String, Unit> callBack;

   public PswEditDialog(Context var1, Function1<? super String, Unit> var2) {
      Intrinsics.checkNotNullParameter(var1, "context");
      Intrinsics.checkNotNullParameter(var2, "callBack");
      super(var1);
      this.callBack = var2;
   }

   public final Function1<String, Unit> getCallBack() {
      return this.callBack;
   }

   public int getLayoutId() {
      return 2131492995;
   }

   public void initView(DialogPswEditBinding var1) {
      Intrinsics.checkNotNullParameter(var1, "binding");
      ViewKt.clickDelay$default((View)var1.ivCancel, (Function1)(new Function1<ImageView, Unit>(this) {
         final PswEditDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.cancel();
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.ivSure, (Function1)(new Function1<ImageView, Unit>(this, var1) {
         final DialogPswEditBinding $this_run;
         final PswEditDialog this$0;

         {
            this.this$0 = var1;
            this.$this_run = var2;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.dismiss();
            String var4 = StringsKt.trim((CharSequence)this.$this_run.editPsw.getText().toString()).toString();
            CharSequence var3 = (CharSequence)var4;
            boolean var2;
            if (var3 != null && !StringsKt.isBlank(var3)) {
               var2 = false;
            } else {
               var2 = true;
            }

            if (var2) {
               var4 = this.this$0.getContext().getString(2131821343);
               Intrinsics.checkNotNullExpressionValue(var4, "context.getString(R.string.tpLogin_password_hint)");
               UIExtsKt.globalToast$default(var4, 0, 2, (Object)null);
            } else {
               this.this$0.getCallBack().invoke(var4);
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

   public final void setCallBack(Function1<? super String, Unit> var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.callBack = var1;
   }
}
