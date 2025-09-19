package com.tpln.msgpush.dialog;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import com.bigkoo.pickerview.adapter.ArrayWheelAdapter;
import com.contrarywind.adapter.WheelAdapter;
import com.contrarywind.view.WheelView.DividerType;
import com.tpln.core.exts.ViewKt;
import com.tpln.msgpush.R;
import com.tpln.msgpush.databinding.MsgPushDialogTimePickerBinding;
import com.tpln.msgpush.ui.DialogActivity;
import com.tpln.view.dialog.BaseDialog;
import com.tpln.view.exts.DialogKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0002J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\r\u001a\u00020\u0006H\u0016J\b\u0010\u000e\u001a\u00020\u0004H\u0002J\u0010\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0002H\u0016J\b\u0010\u0011\u001a\u00020\u000bH\u0016J\b\u0010\u0012\u001a\u00020\u000bH\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"},
   d2 = {"Lcom/tpln/msgpush/dialog/TimeSelectDialog;", "Lcom/tpln/view/dialog/BaseDialog;", "Lcom/tpln/msgpush/databinding/MsgPushDialogTimePickerBinding;", "mTimes", "", "timeType", "", "context", "Lcom/tpln/msgpush/ui/DialogActivity;", "(JILcom/tpln/msgpush/ui/DialogActivity;)V", "clickCommit", "", "dismiss", "getLayoutId", "getSelectedData", "initView", "binding", "initWidthHeight", "saveData", "msgpush_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class TimeSelectDialog extends BaseDialog<MsgPushDialogTimePickerBinding> {
   private final DialogActivity context;
   private final long mTimes;
   private final int timeType;

   public TimeSelectDialog(long var1, int var3, DialogActivity var4) {
      Intrinsics.checkNotNullParameter(var4, "context");
      super((Context)var4);
      this.mTimes = var1;
      this.timeType = var3;
      this.context = var4;
   }

   private final void clickCommit() {
      this.saveData();
   }

   private final long getSelectedData() {
      int var1 = ((MsgPushDialogTimePickerBinding)this.getBinding()).weTime.getCurrentItem();
      int var3 = ((MsgPushDialogTimePickerBinding)this.getBinding()).weHour.getCurrentItem() + 1;
      int var2 = ((MsgPushDialogTimePickerBinding)this.getBinding()).weMinute.getCurrentItem();
      if (var1 == 0) {
         var1 = var3 * 60;
      } else {
         var1 = var3 * 60 + 720;
      }

      return (long)(var1 + var2);
   }

   private final void saveData() {
      long var1 = this.getSelectedData();
      if (this.timeType == 0) {
         this.context.updateAddDialogData(var1, (Long)null, (String)null, (String)null);
      } else {
         this.context.updateAddDialogData((Long)null, var1, (String)null, (String)null);
      }

      this.dismiss();
   }

   public void dismiss() {
      if (!DialogKt.checkActivityIsDestroyed((BaseDialog)this)) {
         super.dismiss();
      }
   }

   public int getLayoutId() {
      return R.layout.msg_push_dialog_time_picker;
   }

   public void initView(MsgPushDialogTimePickerBinding var1) {
      Intrinsics.checkNotNullParameter(var1, "binding");
      if (this.timeType == 0) {
         var1.tvTitle.setText((CharSequence)this.context.getString(R.string.msg_push_start_time));
      } else {
         var1.tvTitle.setText((CharSequence)this.context.getString(R.string.msg_push_end_time));
      }

      long var6 = this.mTimes;
      int var2;
      int var3;
      int var4;
      if (var6 < 0L) {
         var2 = 0;
         var3 = 0;
         var4 = 0;
      } else {
         int var5 = (int)var6;
         if (var5 > 779) {
            var2 = 1;
         } else {
            var2 = 0;
         }

         var4 = var5 / 60;
         var3 = var4;
         if (var4 > 12) {
            var3 = var4 - 12;
         }

         var4 = var3 - 1;
         var3 = var5 % 60;
      }

      List var8 = (List)(new ArrayList());
      var8.add("上午");
      var8.add("下午");
      var1.weTime.setAdapter((WheelAdapter)(new ArrayWheelAdapter(var8)));
      var1.weTime.setCyclic(false);
      var1.weTime.setDividerColor(0);
      var1.weTime.setDividerType(DividerType.FILL);
      var1.weTime.setCurrentItem(var2);
      List var9 = (List)(new ArrayList());

      for(var2 = 1; var2 < 13; ++var2) {
         String var10 = String.format("%02d", Arrays.copyOf(new Object[]{var2}, 1));
         Intrinsics.checkNotNullExpressionValue(var10, "format(this, *args)");
         var9.add(var10);
      }

      var1.weHour.setAdapter((WheelAdapter)(new ArrayWheelAdapter(var9)));
      var1.weHour.setItemsVisibleCount(5);
      var1.weHour.setDividerColor(0);
      var1.weHour.setDividerType(DividerType.FILL);
      var1.weHour.setCurrentItem(var4);
      var8 = (List)(new ArrayList());

      for(var2 = 0; var2 < 60; ++var2) {
         String var11 = String.format("%02d", Arrays.copyOf(new Object[]{var2}, 1));
         Intrinsics.checkNotNullExpressionValue(var11, "format(this, *args)");
         var8.add(var11);
      }

      var1.weMinute.setAdapter((WheelAdapter)(new ArrayWheelAdapter(var8)));
      var1.weMinute.setItemsVisibleCount(5);
      var1.weMinute.setDividerColor(0);
      var1.weMinute.setDividerType(DividerType.FILL);
      var1.weMinute.setCurrentItem(var3);
      ViewKt.clickDelay$default((View)var1.btnCommit, (Function1)((Function1)(new Function1<Button, Unit>(this) {
         final TimeSelectDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Button var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.clickCommit();
         }
      })), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.ivClose, (Function1)((Function1)(new Function1<ImageView, Unit>(this) {
         final TimeSelectDialog this$0;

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
      DialogKt.setWidthValue(var1, this.context.getResources().getDimensionPixelOffset(R.dimen.dp_235));
      DialogKt.setHeightValue(var1, this.context.getResources().getDimensionPixelOffset(R.dimen.dp_235));
   }
}
