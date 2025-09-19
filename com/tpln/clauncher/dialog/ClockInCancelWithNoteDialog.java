package com.tpln.clauncher.dialog;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tpln.clauncher.bean.DailyPlanItem;
import com.tpln.clauncher.databinding.DialogClockInCancelWithNoteBinding;
import com.tpln.core.exts.ImageViewKt;
import com.tpln.core.exts.ViewKt;
import com.tpln.view.dialog.BaseDialog;
import com.tpln.view.exts.DialogKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\u0010\u000bJ\b\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0002H\u0016J\b\u0010\u001a\u001a\u00020\tH\u0016R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000f¨\u0006\u001b"},
   d2 = {"Lcom/tpln/clauncher/dialog/ClockInCancelWithNoteDialog;", "Lcom/tpln/view/dialog/BaseDialog;", "Lcom/tpln/clauncher/databinding/DialogClockInCancelWithNoteBinding;", "context", "Landroid/content/Context;", "dailyPlanItem", "Lcom/tpln/clauncher/bean/DailyPlanItem;", "cancelClick", "Lkotlin/Function0;", "", "updateClick", "(Landroid/content/Context;Lcom/tpln/clauncher/bean/DailyPlanItem;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getCancelClick", "()Lkotlin/jvm/functions/Function0;", "setCancelClick", "(Lkotlin/jvm/functions/Function0;)V", "getDailyPlanItem", "()Lcom/tpln/clauncher/bean/DailyPlanItem;", "setDailyPlanItem", "(Lcom/tpln/clauncher/bean/DailyPlanItem;)V", "getUpdateClick", "setUpdateClick", "getLayoutId", "", "initView", "binding", "initWidthHeight", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class ClockInCancelWithNoteDialog extends BaseDialog<DialogClockInCancelWithNoteBinding> {
   private Function0<Unit> cancelClick;
   private DailyPlanItem dailyPlanItem;
   private Function0<Unit> updateClick;

   public ClockInCancelWithNoteDialog(Context var1, DailyPlanItem var2, Function0<Unit> var3, Function0<Unit> var4) {
      Intrinsics.checkNotNullParameter(var1, "context");
      Intrinsics.checkNotNullParameter(var2, "dailyPlanItem");
      super(var1);
      this.dailyPlanItem = var2;
      this.cancelClick = var3;
      this.updateClick = var4;
   }

   public final Function0<Unit> getCancelClick() {
      return this.cancelClick;
   }

   public final DailyPlanItem getDailyPlanItem() {
      return this.dailyPlanItem;
   }

   public int getLayoutId() {
      return 2131492960;
   }

   public final Function0<Unit> getUpdateClick() {
      return this.updateClick;
   }

   public void initView(DialogClockInCancelWithNoteBinding var1) {
      Intrinsics.checkNotNullParameter(var1, "binding");
      ViewKt.clickDelay$default((View)var1.imgClose, (Function1)(new Function1<ImageView, Unit>(this) {
         final ClockInCancelWithNoteDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.cancel();
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.tvClockInCancel, (Function1)(new Function1<TextView, Unit>(this) {
         final ClockInCancelWithNoteDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            Function0 var2 = this.this$0.getCancelClick();
            if (var2 != null) {
               var2.invoke();
            }

            this.this$0.cancel();
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.tvUpdate, (Function1)(new Function1<TextView, Unit>(this) {
         final ClockInCancelWithNoteDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            Function0 var2 = this.this$0.getUpdateClick();
            if (var2 != null) {
               var2.invoke();
            }

            this.this$0.cancel();
         }
      }), 0, 0, false, 14, (Object)null);
      ImageView var2 = var1.imgIcon;
      Intrinsics.checkNotNullExpressionValue(var2, "imgIcon");
      ImageViewKt.showImage(var2, this.dailyPlanItem.getDailyPlanIcon());
      var1.tvPlanTime.setText((CharSequence)this.dailyPlanItem.getTimeString());
      var1.tvPlanName.setText((CharSequence)this.dailyPlanItem.getPlanName());
      String var3 = this.dailyPlanItem.getPlanExperience();
      if (var3 != null) {
         var1.tvContent.setText((CharSequence)var3);
      }

   }

   public void initWidthHeight() {
      DialogKt.setWidthHeight((BaseDialog)this, 0.775F, 0.83F);
   }

   public final void setCancelClick(Function0<Unit> var1) {
      this.cancelClick = var1;
   }

   public final void setDailyPlanItem(DailyPlanItem var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.dailyPlanItem = var1;
   }

   public final void setUpdateClick(Function0<Unit> var1) {
      this.updateClick = var1;
   }
}
