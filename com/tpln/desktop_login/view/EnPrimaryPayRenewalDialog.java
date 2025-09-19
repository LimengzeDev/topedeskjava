package com.tpln.desktop_login.view;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tpln.core.exts.ViewKt;
import com.tpln.desktop_login.R;
import com.tpln.desktop_login.databinding.DialogEnPrimaryPayNewwalLayoutBinding;
import com.tpln.view.dialog.BaseDialog;
import com.tpln.view.exts.DialogKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0002H\u0016J\b\u0010\r\u001a\u00020\bH\u0016J\u0014\u0010\u000e\u001a\u00020\u00002\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"},
   d2 = {"Lcom/tpln/desktop_login/view/EnPrimaryPayRenewalDialog;", "Lcom/tpln/view/dialog/BaseDialog;", "Lcom/tpln/desktop_login/databinding/DialogEnPrimaryPayNewwalLayoutBinding;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "mRightClick", "Lkotlin/Function0;", "", "getLayoutId", "", "initView", "binding", "initWidthHeight", "setRightBtnClick", "click", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class EnPrimaryPayRenewalDialog extends BaseDialog<DialogEnPrimaryPayNewwalLayoutBinding> {
   private Function0<Unit> mRightClick;

   public EnPrimaryPayRenewalDialog(Context var1) {
      Intrinsics.checkNotNullParameter(var1, "context");
      super(var1);
   }

   public int getLayoutId() {
      return R.layout.dialog_en_primary_pay_newwal_layout;
   }

   public void initView(DialogEnPrimaryPayNewwalLayoutBinding var1) {
      Intrinsics.checkNotNullParameter(var1, "binding");
      this.setCanceledOnTouchOutside(true);
      ViewKt.clickDelay$default((View)var1.tvLeftBtn, (Function1)((Function1)(new Function1<TextView, Unit>(this) {
         final EnPrimaryPayRenewalDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.dismiss();
         }
      })), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.tvRightBtn, (Function1)((Function1)(new Function1<TextView, Unit>(this) {
         final EnPrimaryPayRenewalDialog this$0;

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
   }

   public void initWidthHeight() {
      BaseDialog var1 = (BaseDialog)this;
      DialogKt.setWidth(var1, 0.881F);
      DialogKt.setHeight(var1, 0.862F);
   }

   public final EnPrimaryPayRenewalDialog setRightBtnClick(Function0<Unit> var1) {
      Intrinsics.checkNotNullParameter(var1, "click");
      this.mRightClick = var1;
      return this;
   }
}
