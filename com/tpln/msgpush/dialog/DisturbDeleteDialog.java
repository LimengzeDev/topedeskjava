package com.tpln.msgpush.dialog;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import com.tpln.core.exts.ViewKt;
import com.tpln.msgpush.R;
import com.tpln.msgpush.databinding.MsgPushDialogDeleteBinding;
import com.tpln.view.dialog.BaseDialog;
import com.tpln.view.exts.DialogKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0002H\u0016J\b\u0010\u000e\u001a\u00020\u0005H\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"},
   d2 = {"Lcom/tpln/msgpush/dialog/DisturbDeleteDialog;", "Lcom/tpln/view/dialog/BaseDialog;", "Lcom/tpln/msgpush/databinding/MsgPushDialogDeleteBinding;", "delete", "Lkotlin/Function0;", "", "context", "Landroid/content/Context;", "(Lkotlin/jvm/functions/Function0;Landroid/content/Context;)V", "dismiss", "getLayoutId", "", "initView", "binding", "initWidthHeight", "msgpush_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class DisturbDeleteDialog extends BaseDialog<MsgPushDialogDeleteBinding> {
   private final Function0<Unit> delete;

   public DisturbDeleteDialog(Function0<Unit> var1, Context var2) {
      Intrinsics.checkNotNullParameter(var1, "delete");
      Intrinsics.checkNotNullParameter(var2, "context");
      super(var2);
      this.delete = var1;
   }

   public void dismiss() {
      if (!DialogKt.checkActivityIsDestroyed((BaseDialog)this)) {
         super.dismiss();
      }
   }

   public int getLayoutId() {
      return R.layout.msg_push_dialog_delete;
   }

   public void initView(MsgPushDialogDeleteBinding var1) {
      Intrinsics.checkNotNullParameter(var1, "binding");
      ViewKt.clickDelay$default((View)var1.btnDelete, (Function1)((Function1)(new Function1<Button, Unit>(this) {
         final DisturbDeleteDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Button var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.dismiss();
            this.this$0.delete.invoke();
         }
      })), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.ivClose, (Function1)((Function1)(new Function1<ImageView, Unit>(this) {
         final DisturbDeleteDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            if (!DialogKt.checkActivityIsDestroyed((BaseDialog)this.this$0)) {
               this.this$0.dismiss();
            }

         }
      })), 0, 0, false, 14, (Object)null);
   }

   public void initWidthHeight() {
      BaseDialog var1 = (BaseDialog)this;
      DialogKt.setWidthValue(var1, this.getContext().getResources().getDimensionPixelOffset(R.dimen.dp_235));
      DialogKt.setHeightValue(var1, this.getContext().getResources().getDimensionPixelOffset(R.dimen.dp_140));
   }
}
