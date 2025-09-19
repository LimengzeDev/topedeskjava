package com.tpln.clauncher.dialog;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.clauncher.bean.AlarmTime;
import com.tpln.clauncher.databinding.DialogAlarmTimeBinding;
import com.tpln.core.exts.ContextKt;
import com.tpln.core.exts.ViewKt;
import com.tpln.view.dialog.BaseDialog;
import com.tpln.view.exts.DialogKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000U\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0000\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B0\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012!\u0010\u0005\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006¢\u0006\u0002\u0010\fJ\b\u0010\u001f\u001a\u00020 H\u0016J\u0010\u0010!\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u0002H\u0016J\b\u0010#\u001a\u00020\u000bH\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\u0005\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00110\u001dX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001e¨\u0006$"},
   d2 = {"Lcom/tpln/clauncher/dialog/AlarmTimeDialog;", "Lcom/tpln/view/dialog/BaseDialog;", "Lcom/tpln/clauncher/databinding/DialogAlarmTimeBinding;", "activity", "Landroidx/fragment/app/FragmentActivity;", "block", "Lkotlin/Function1;", "Lcom/tpln/clauncher/bean/AlarmTime;", "Lkotlin/ParameterName;", "name", "bean", "", "(Landroidx/fragment/app/FragmentActivity;Lkotlin/jvm/functions/Function1;)V", "getActivity", "()Landroidx/fragment/app/FragmentActivity;", "alarmTimes", "", "", "getBlock", "()Lkotlin/jvm/functions/Function1;", "delayArray", "", "timeAdapter", "com/tpln/clauncher/dialog/AlarmTimeDialog$timeAdapter$2$1", "getTimeAdapter", "()Lcom/tpln/clauncher/dialog/AlarmTimeDialog$timeAdapter$2$1;", "timeAdapter$delegate", "Lkotlin/Lazy;", "timeArray", "", "[Ljava/lang/String;", "getLayoutId", "", "initView", "binding", "initWidthHeight", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class AlarmTimeDialog extends BaseDialog<DialogAlarmTimeBinding> {
   private final FragmentActivity activity;
   private final List<String> alarmTimes;
   private final Function1<AlarmTime, Unit> block;
   private final int[] delayArray;
   private final Lazy timeAdapter$delegate;
   private final String[] timeArray;

   public AlarmTimeDialog(FragmentActivity var1, Function1<? super AlarmTime, Unit> var2) {
      // $FF: Couldn't be decompiled
   }

   private final <undefinedtype> getTimeAdapter() {
      return (<undefinedtype>)this.timeAdapter$delegate.getValue();
   }

   public final FragmentActivity getActivity() {
      return this.activity;
   }

   public final Function1<AlarmTime, Unit> getBlock() {
      return this.block;
   }

   public int getLayoutId() {
      return 2131492955;
   }

   public void initView(DialogAlarmTimeBinding var1) {
      Intrinsics.checkNotNullParameter(var1, "binding");
      var1.lTitle.tvTitle.setText((CharSequence)this.activity.getString(2131820801));
      ViewKt.clickDelay$default((View)var1.lTitle.tvOk, (Function1)(new Function1<TextView, Unit>(this) {
         final AlarmTimeDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.dismiss();
            Iterable var3 = (Iterable)this.this$0.getTimeAdapter().getMAllList();
            AlarmTimeDialog var6 = this.this$0;
            Iterator var7 = var3.iterator();

            for(int var2 = 0; var7.hasNext(); ++var2) {
               Object var4 = var7.next();
               if (var2 < 0) {
                  CollectionsKt.throwIndexOverflow();
               }

               AlarmTime var5 = (AlarmTime)var4;
               if (var5.isSelected()) {
                  var5.setDelayTime(var6.delayArray[var2]);
                  Function1 var8 = var6.getBlock();
                  Intrinsics.checkNotNullExpressionValue(var5, "alarmTime");
                  var8.invoke(var5);
               }
            }

         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.lTitle.tvCancel, (Function1)(new Function1<TextView, Unit>(this) {
         final AlarmTimeDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.dismiss();
         }
      }), 0, 0, false, 14, (Object)null);
      RecyclerView var5 = var1.rvTime;
      <undefinedtype> var2 = this.getTimeAdapter();
      Iterable var4 = (Iterable)this.alarmTimes;
      Collection var3 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var4, 10)));
      Iterator var6 = var4.iterator();

      while(var6.hasNext()) {
         var3.add(new AlarmTime((String)var6.next(), (Integer)null, false, 6, (DefaultConstructorMarker)null));
      }

      var2.setData((List)var3);
      var5.setAdapter((RecyclerView.Adapter)var2);
   }

   public void initWidthHeight() {
      BaseDialog var1 = (BaseDialog)this;
      DialogKt.setWidth(var1, 1.0F);
      DialogKt.setHeight(var1, 0.58F);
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
}
