package com.tpln.msgpush.dialog;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.utils.ToastUtils;
import com.tpln.msgpush.R;
import com.tpln.msgpush.databinding.MsgPushDialogAddWeekBinding;
import com.tpln.msgpush.ui.DialogActivity;
import com.tpln.view.dialog.BaseDialog;
import com.tpln.view.exts.DialogKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0002J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000eH\u0002J\u0010\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0002H\u0016J\b\u0010\u0011\u001a\u00020\tH\u0016J\b\u0010\u0012\u001a\u00020\tH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"},
   d2 = {"Lcom/tpln/msgpush/dialog/WeekSelectDialog;", "Lcom/tpln/view/dialog/BaseDialog;", "Lcom/tpln/msgpush/databinding/MsgPushDialogAddWeekBinding;", "repeatDays", "", "context", "Lcom/tpln/msgpush/ui/DialogActivity;", "(Ljava/lang/String;Lcom/tpln/msgpush/ui/DialogActivity;)V", "clickCommit", "", "dismiss", "getLayoutId", "", "getSelectedData", "", "initView", "binding", "initWidthHeight", "saveData", "msgpush_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class WeekSelectDialog extends BaseDialog<MsgPushDialogAddWeekBinding> {
   private final DialogActivity context;
   private final String repeatDays;

   public WeekSelectDialog(String var1, DialogActivity var2) {
      Intrinsics.checkNotNullParameter(var2, "context");
      super((Context)var2);
      this.repeatDays = var1;
      this.context = var2;
   }

   private final void clickCommit() {
      this.saveData();
   }

   private final List<Integer> getSelectedData() {
      List var3 = (List)(new ArrayList());
      CheckBox var4 = ((MsgPushDialogAddWeekBinding)this.getBinding()).cbWeek1;
      int var1 = 0;
      List var5 = CollectionsKt.listOf(new CheckBox[]{var4, ((MsgPushDialogAddWeekBinding)this.getBinding()).cbWeek2, ((MsgPushDialogAddWeekBinding)this.getBinding()).cbWeek3, ((MsgPushDialogAddWeekBinding)this.getBinding()).cbWeek4, ((MsgPushDialogAddWeekBinding)this.getBinding()).cbWeek5, ((MsgPushDialogAddWeekBinding)this.getBinding()).cbWeek6, ((MsgPushDialogAddWeekBinding)this.getBinding()).cbWeek7});

      for(int var2 = var5.size(); var1 < var2; ++var1) {
         if (((CheckBox)var5.get(var1)).isChecked()) {
            var3.add(var1 + 1);
         }
      }

      return var3;
   }

   private final void saveData() {
      List var3 = this.getSelectedData();
      Collection var2 = (Collection)var3;
      boolean var1;
      if (var2 != null && !var2.isEmpty()) {
         var1 = false;
      } else {
         var1 = true;
      }

      if (var1) {
         ToastUtils.show((Context)this.context, "请选择重复时间！");
      } else {
         Iterable var5 = (Iterable)var3;
         String var4 = CollectionsKt.joinToString$default(var5, (CharSequence)",", (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (Function1)null, 62, (Object)null);
         String var6 = CollectionsKt.joinToString$default(var5, (CharSequence)" ", (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (Function1)null.INSTANCE, 30, (Object)null);
         this.context.updateAddDialogData((Long)null, (Long)null, var4, var6);
         this.dismiss();
      }
   }

   public void dismiss() {
      if (!DialogKt.checkActivityIsDestroyed((BaseDialog)this)) {
         super.dismiss();
      }
   }

   public int getLayoutId() {
      return R.layout.msg_push_dialog_add_week;
   }

   public void initView(MsgPushDialogAddWeekBinding var1) {
      Intrinsics.checkNotNullParameter(var1, "binding");
      String var2 = this.repeatDays;
      if (var2 != null) {
         List var3 = CollectionsKt.toMutableList((Collection)StringsKt.split$default((CharSequence)var2, new String[]{","}, false, 0, 6, (Object)null));
         if (var3.contains("1")) {
            var1.cbWeek1.setChecked(true);
         }

         if (var3.contains("2")) {
            var1.cbWeek2.setChecked(true);
         }

         if (var3.contains("3")) {
            var1.cbWeek3.setChecked(true);
         }

         if (var3.contains("4")) {
            var1.cbWeek4.setChecked(true);
         }

         if (var3.contains("5")) {
            var1.cbWeek5.setChecked(true);
         }

         if (var3.contains("6")) {
            var1.cbWeek6.setChecked(true);
         }

         if (var3.contains("7")) {
            var1.cbWeek7.setChecked(true);
         }
      }

      ViewKt.clickDelay$default((View)var1.btnCommit, (Function1)((Function1)(new Function1<Button, Unit>(this) {
         final WeekSelectDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Button var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.clickCommit();
         }
      })), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.ivClose, (Function1)((Function1)(new Function1<ImageView, Unit>(this) {
         final WeekSelectDialog this$0;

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
      DialogKt.setHeightValue(var1, this.context.getResources().getDimensionPixelOffset(R.dimen.dp_290));
   }
}
