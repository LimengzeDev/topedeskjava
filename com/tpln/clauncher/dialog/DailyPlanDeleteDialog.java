package com.tpln.clauncher.dialog;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.tpln.clauncher.bean.DailyPlanItem;
import com.tpln.clauncher.databinding.DialogDailyPlanDeleteBinding;
import com.tpln.core.exts.ViewKt;
import com.tpln.view.dialog.BaseDialog;
import com.tpln.view.exts.DialogKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B:\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012#\u0010\u0007\u001a\u001f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r\u0018\u00010\b¢\u0006\u0002\u0010\u000eJ\b\u0010\u0018\u001a\u00020\tH\u0016J\u0010\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0002H\u0016J\b\u0010\u001b\u001a\u00020\rH\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R7\u0010\u0007\u001a\u001f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"},
   d2 = {"Lcom/tpln/clauncher/dialog/DailyPlanDeleteDialog;", "Lcom/tpln/view/dialog/BaseDialog;", "Lcom/tpln/clauncher/databinding/DialogDailyPlanDeleteBinding;", "context", "Landroid/content/Context;", "dailyPlanItem", "Lcom/tpln/clauncher/bean/DailyPlanItem;", "deleteClick", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "type", "", "(Landroid/content/Context;Lcom/tpln/clauncher/bean/DailyPlanItem;Lkotlin/jvm/functions/Function1;)V", "getDailyPlanItem", "()Lcom/tpln/clauncher/bean/DailyPlanItem;", "setDailyPlanItem", "(Lcom/tpln/clauncher/bean/DailyPlanItem;)V", "getDeleteClick", "()Lkotlin/jvm/functions/Function1;", "setDeleteClick", "(Lkotlin/jvm/functions/Function1;)V", "isDeleteToday", "getLayoutId", "initView", "binding", "initWidthHeight", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class DailyPlanDeleteDialog extends BaseDialog<DialogDailyPlanDeleteBinding> {
   private DailyPlanItem dailyPlanItem;
   private Function1<? super Integer, Unit> deleteClick;
   private int isDeleteToday;

   public DailyPlanDeleteDialog(Context var1, DailyPlanItem var2, Function1<? super Integer, Unit> var3) {
      Intrinsics.checkNotNullParameter(var1, "context");
      Intrinsics.checkNotNullParameter(var2, "dailyPlanItem");
      super(var1, 2131886306);
      this.dailyPlanItem = var2;
      this.deleteClick = var3;
      this.isDeleteToday = -1;
   }

   public final DailyPlanItem getDailyPlanItem() {
      return this.dailyPlanItem;
   }

   public final Function1<Integer, Unit> getDeleteClick() {
      return this.deleteClick;
   }

   public int getLayoutId() {
      return 2131492965;
   }

   public void initView(DialogDailyPlanDeleteBinding var1) {
      Intrinsics.checkNotNullParameter(var1, "binding");
      boolean var2;
      if (!TextUtils.equals((CharSequence)this.dailyPlanItem.getFrequency(), (CharSequence)"0") && this.dailyPlanItem.getPlanMark() != 4) {
         var2 = true;
      } else {
         var2 = false;
      }

      var1.setRepeat(var2);
      ViewKt.clickDelay$default((View)var1.tvCancel, (Function1)(new Function1<TextView, Unit>(this) {
         final DailyPlanDeleteDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.cancel();
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.tvSure, (Function1)(new Function1<TextView, Unit>(this) {
         final DailyPlanDeleteDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            Function1 var2 = this.this$0.getDeleteClick();
            if (var2 != null) {
               var2.invoke(this.this$0.isDeleteToday);
            }

            this.this$0.cancel();
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.tvOnlyToday, (Function1)(new Function1<TextView, Unit>(this, var1) {
         final DialogDailyPlanDeleteBinding $this_run;
         final DailyPlanDeleteDialog this$0;

         {
            this.this$0 = var1;
            this.$this_run = var2;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.isDeleteToday = 0;
            this.$this_run.setRepeat(false);
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.tvAllDay, (Function1)(new Function1<TextView, Unit>(this, var1) {
         final DialogDailyPlanDeleteBinding $this_run;
         final DailyPlanDeleteDialog this$0;

         {
            this.this$0 = var1;
            this.$this_run = var2;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.isDeleteToday = 1;
            this.$this_run.setRepeat(false);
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

   public final void setDailyPlanItem(DailyPlanItem var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.dailyPlanItem = var1;
   }

   public final void setDeleteClick(Function1<? super Integer, Unit> var1) {
      this.deleteClick = var1;
   }
}
