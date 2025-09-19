package com.tpln.clauncher.dialog;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.tpln.clauncher.activity.AddDailyPlanActivity;
import com.tpln.clauncher.bean.DailyPlanItem;
import com.tpln.clauncher.databinding.DialogRepeatPlanEditBinding;
import com.tpln.core.exts.ViewKt;
import com.tpln.view.dialog.BaseDialog;
import com.tpln.view.exts.DialogKt;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0016J\b\u0010\u0011\u001a\u00020\u000fH\u0016J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\rH\u0002R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0014"},
   d2 = {"Lcom/tpln/clauncher/dialog/EditPlanDialog;", "Lcom/tpln/view/dialog/BaseDialog;", "Lcom/tpln/clauncher/databinding/DialogRepeatPlanEditBinding;", "context", "Landroid/content/Context;", "item", "Lcom/tpln/clauncher/bean/DailyPlanItem;", "(Landroid/content/Context;Lcom/tpln/clauncher/bean/DailyPlanItem;)V", "getItem", "()Lcom/tpln/clauncher/bean/DailyPlanItem;", "setItem", "(Lcom/tpln/clauncher/bean/DailyPlanItem;)V", "getLayoutId", "", "initView", "", "binding", "initWidthHeight", "openEditPlan", "type", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class EditPlanDialog extends BaseDialog<DialogRepeatPlanEditBinding> {
   private DailyPlanItem item;

   public EditPlanDialog(Context var1, DailyPlanItem var2) {
      Intrinsics.checkNotNullParameter(var1, "context");
      Intrinsics.checkNotNullParameter(var2, "item");
      super(var1, 2131886306);
      this.item = var2;
   }

   private final void openEditPlan(int var1) {
      Context var3 = this.getContext();
      Intent var4 = new Intent(this.getContext(), AddDailyPlanActivity.class);
      var4.putExtra("from", 1);
      DailyPlanItem var5 = this.item;
      var5.setUpdateMethod(var1);
      Unit var2 = Unit.INSTANCE;
      var4.putExtra("plan_item", (Serializable)var5);
      var3.startActivity(var4);
      this.dismiss();
   }

   public final DailyPlanItem getItem() {
      return this.item;
   }

   public int getLayoutId() {
      return 2131492997;
   }

   public void initView(DialogRepeatPlanEditBinding var1) {
      Intrinsics.checkNotNullParameter(var1, "binding");
      ViewKt.clickDelay$default((View)var1.tvToday, (Function1)(new Function1<TextView, Unit>(this) {
         final EditPlanDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.openEditPlan(0);
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.tvEveryDay, (Function1)(new Function1<TextView, Unit>(this) {
         final EditPlanDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.openEditPlan(1);
         }
      }), 0, 0, false, 14, (Object)null);
   }

   public void initWidthHeight() {
      BaseDialog var1 = (BaseDialog)this;
      DialogKt.setWidth(var1, 1.0F);
      DialogKt.setHeight(var1, 0.35F);
      Window var2 = this.getWindow();
      WindowManager.LayoutParams var3;
      if (var2 != null) {
         var3 = var2.getAttributes();
      } else {
         var3 = null;
      }

      if (var3 != null) {
         var3.gravity = 80;
      }

      var2 = this.getWindow();
      if (var2 != null) {
         var2.setBackgroundDrawable((Drawable)(new ColorDrawable(0)));
      }

   }

   public final void setItem(DailyPlanItem var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.item = var1;
   }
}
