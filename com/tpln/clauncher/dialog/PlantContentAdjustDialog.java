package com.tpln.clauncher.dialog;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.tpln.clauncher.bean.SubjectModuleBean;
import com.tpln.clauncher.bean.SubjectWeekBean;
import com.tpln.clauncher.databinding.DialogPlantContentAdjustBinding;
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
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0006\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0002\u0010\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u0002H\u0016J\b\u0010\u001e\u001a\u00020\nH\u0016J\u0014\u0010\u001f\u001a\u00020\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tJ)\u0010 \u001a\u00020\u00002!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0005\u0012\u0004\u0012\u00020\n0\fJ\u0018\u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020%R\u0016\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010\u000b\u001a\u001f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0005\u0012\u0004\u0012\u00020\n\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0017\u0010\u0018¨\u0006&"},
   d2 = {"Lcom/tpln/clauncher/dialog/PlantContentAdjustDialog;", "Lcom/tpln/view/dialog/BaseDialog;", "Lcom/tpln/clauncher/databinding/DialogPlantContentAdjustBinding;", "context", "Landroid/content/Context;", "subjectWeekBean", "Lcom/tpln/clauncher/bean/SubjectWeekBean;", "(Landroid/content/Context;Lcom/tpln/clauncher/bean/SubjectWeekBean;)V", "onCancelListener", "Lkotlin/Function0;", "", "onConfirmListener", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "selectAdapter", "com/tpln/clauncher/dialog/PlantContentAdjustDialog$selectAdapter$2$1", "getSelectAdapter", "()Lcom/tpln/clauncher/dialog/PlantContentAdjustDialog$selectAdapter$2$1;", "selectAdapter$delegate", "Lkotlin/Lazy;", "unSelectAdapter", "com/tpln/clauncher/dialog/PlantContentAdjustDialog$unSelectAdapter$2$1", "getUnSelectAdapter", "()Lcom/tpln/clauncher/dialog/PlantContentAdjustDialog$unSelectAdapter$2$1;", "unSelectAdapter$delegate", "getLayoutId", "", "initView", "binding", "initWidthHeight", "setOnCancelListener", "setOnConfirmListener", "updateData", "item", "Lcom/tpln/clauncher/bean/SubjectModuleBean;", "selectState", "", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class PlantContentAdjustDialog extends BaseDialog<DialogPlantContentAdjustBinding> {
   private Function0<Unit> onCancelListener;
   private Function1<? super SubjectWeekBean, Unit> onConfirmListener;
   private final Lazy selectAdapter$delegate;
   private final SubjectWeekBean subjectWeekBean;
   private final Lazy unSelectAdapter$delegate;

   public PlantContentAdjustDialog(Context var1, SubjectWeekBean var2) {
      // $FF: Couldn't be decompiled
   }

   private final <undefinedtype> getSelectAdapter() {
      return (<undefinedtype>)this.selectAdapter$delegate.getValue();
   }

   private final <undefinedtype> getUnSelectAdapter() {
      return (<undefinedtype>)this.unSelectAdapter$delegate.getValue();
   }

   // $FF: synthetic method
   public static void updateData$default(PlantContentAdjustDialog var0, SubjectModuleBean var1, boolean var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = false;
      }

      var0.updateData(var1, var2);
   }

   public int getLayoutId() {
      return 2131492994;
   }

   public void initView(DialogPlantContentAdjustBinding var1) {
      Intrinsics.checkNotNullParameter(var1, "binding");
      Window var3 = this.getWindow();
      if (var3 != null) {
         var3.setSoftInputMode(2);
      }

      this.setCanceledOnTouchOutside(true);
      ViewKt.clickDelay$default((View)var1.tvCancel, (Function1)(new Function1<TextView, Unit>(this) {
         final PlantContentAdjustDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            Function0 var2 = this.this$0.onCancelListener;
            if (var2 != null) {
               var2.invoke();
            }

            this.this$0.cancel();
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.tvConfirm, (Function1)(new Function1<TextView, Unit>(this) {
         final PlantContentAdjustDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            Function1 var2 = this.this$0.onConfirmListener;
            if (var2 != null) {
               var2.invoke(this.this$0.subjectWeekBean);
            }

            this.this$0.cancel();
         }
      }), 0, 0, false, 14, (Object)null);
      var1.tvContent.setText((CharSequence)this.subjectWeekBean.getResourceName());
      FlexboxLayoutManager var4 = new FlexboxLayoutManager(this.getContext(), 0);
      var4.setJustifyContent(0);
      var1.rvSelectContent.setLayoutManager((RecyclerView.LayoutManager)var4);
      var1.rvSelectContent.setAdapter((RecyclerView.Adapter)this.getSelectAdapter());
      FlexboxLayoutManager var8 = new FlexboxLayoutManager(this.getContext(), 0);
      var4.setJustifyContent(0);
      var1.rvUnSelectContent.setLayoutManager((RecyclerView.LayoutManager)var8);
      var1.rvUnSelectContent.setAdapter((RecyclerView.Adapter)this.getUnSelectAdapter());
      Iterable var9 = (Iterable)this.subjectWeekBean.getModuleList();
      Collection var6 = (Collection)(new ArrayList());
      Iterator var11 = var9.iterator();

      while(var11.hasNext()) {
         Object var10 = var11.next();
         if (((SubjectModuleBean)var10).getSelected()) {
            var6.add(var10);
         }
      }

      List var7 = (List)var6;
      this.getSelectAdapter().setNewInstance(CollectionsKt.toMutableList((Collection)var7));
      var9 = (Iterable)this.subjectWeekBean.getModuleList();
      var6 = (Collection)(new ArrayList());
      var11 = var9.iterator();

      while(var11.hasNext()) {
         Object var5 = var11.next();
         SubjectModuleBean var12 = (SubjectModuleBean)var5;
         boolean var2;
         if (!var12.getSelected() && !var12.getDisabled()) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (var2) {
            var6.add(var5);
         }
      }

      var7 = (List)var6;
      this.getUnSelectAdapter().setNewInstance(CollectionsKt.toMutableList((Collection)var7));
   }

   public void initWidthHeight() {
      DialogKt.setWidth((BaseDialog)this, 1.0F);
      Window var1 = this.getWindow();
      WindowManager.LayoutParams var2;
      if (var1 != null) {
         var2 = var1.getAttributes();
      } else {
         var2 = null;
      }

      if (var2 != null) {
         var2.gravity = 80;
      }

      var1 = this.getWindow();
      if (var1 != null) {
         var1.setBackgroundDrawable((Drawable)(new ColorDrawable(0)));
      }

   }

   public final PlantContentAdjustDialog setOnCancelListener(Function0<Unit> var1) {
      Intrinsics.checkNotNullParameter(var1, "onCancelListener");
      this.onCancelListener = var1;
      return this;
   }

   public final PlantContentAdjustDialog setOnConfirmListener(Function1<? super SubjectWeekBean, Unit> var1) {
      Intrinsics.checkNotNullParameter(var1, "onConfirmListener");
      this.onConfirmListener = var1;
      return this;
   }

   public final void updateData(SubjectModuleBean var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "item");
      if (var2) {
         this.getSelectAdapter().remove(var1);
         this.getUnSelectAdapter().addData(var1);
      } else {
         if (((Collection)this.getSelectAdapter().getData()).isEmpty() ^ true && Intrinsics.areEqual(((SubjectModuleBean)CollectionsKt.last(this.getSelectAdapter().getData())).getModuleCode(), "5") && Intrinsics.areEqual(this.subjectWeekBean.getSubjectType(), "24")) {
            this.getSelectAdapter().addData(this.getSelectAdapter().getData().size() - 1, var1);
         } else {
            this.getSelectAdapter().addData(var1);
         }

         this.getUnSelectAdapter().remove(var1);
      }

   }
}
