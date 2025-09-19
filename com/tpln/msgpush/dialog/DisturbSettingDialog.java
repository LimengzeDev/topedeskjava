package com.tpln.msgpush.dialog;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.Switch;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.storage.TPSKV;
import com.tpln.msgpush.R;
import com.tpln.msgpush.adapter.DisturbItemAdapter;
import com.tpln.msgpush.databinding.MsgPushDialogDisturbSetBinding;
import com.tpln.msgpush.entity.DisturbTimeEntity;
import com.tpln.msgpush.exts.TpskvExtKt;
import com.tpln.msgpush.ui.DialogActivity;
import com.tpln.msgpush.utils.MsgPushUtils;
import com.tpln.view.adapter.SpaceItemDecoration;
import com.tpln.view.adapter.adapterHelper.BaseQuickAdapter;
import com.tpln.view.dialog.BaseDialog;
import com.tpln.view.exts.DialogKt;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005J\u000e\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010J\b\u0010\u0011\u001a\u00020\fH\u0016J\b\u0010\u0012\u001a\u00020\u0010H\u0016J\u0010\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0002H\u0016J\b\u0010\u0015\u001a\u00020\fH\u0016J\b\u0010\u0016\u001a\u00020\fH\u0002J\u0016\u0010\u0017\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"},
   d2 = {"Lcom/tpln/msgpush/dialog/DisturbSettingDialog;", "Lcom/tpln/view/dialog/BaseDialog;", "Lcom/tpln/msgpush/databinding/MsgPushDialogDisturbSetBinding;", "datas", "", "Lcom/tpln/msgpush/entity/DisturbTimeEntity;", "context", "Lcom/tpln/msgpush/ui/DialogActivity;", "(Ljava/util/List;Lcom/tpln/msgpush/ui/DialogActivity;)V", "adapter", "Lcom/tpln/msgpush/adapter/DisturbItemAdapter;", "addData", "", "disturbTimeEntity", "deleteData", "position", "", "dismiss", "getLayoutId", "initView", "binding", "initWidthHeight", "setRecycleView", "updateData", "msgpush_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class DisturbSettingDialog extends BaseDialog<MsgPushDialogDisturbSetBinding> {
   private DisturbItemAdapter adapter;
   private final DialogActivity context;
   private final List<DisturbTimeEntity> datas;

   // $FF: synthetic method
   public static void $r8$lambda$fWG8zTKqmCzx_PhTQ_7I7w43tDk/* $FF was: $r8$lambda$fWG8zTKqmCzx-PhTQ_7I7w43tDk*/(DisturbSettingDialog var0, BaseQuickAdapter var1, View var2, int var3) {
      setRecycleView$lambda-1(var0, var1, var2, var3);
   }

   // $FF: synthetic method
   public static void $r8$lambda$pB42uVsGS6ViMjpp00Lr07W_DCI/* $FF was: $r8$lambda$pB42uVsGS6ViMjpp00Lr07W-DCI*/(DisturbSettingDialog var0, CompoundButton var1, boolean var2) {
      initView$lambda-0(var0, var1, var2);
   }

   public DisturbSettingDialog(List<DisturbTimeEntity> var1, DialogActivity var2) {
      Intrinsics.checkNotNullParameter(var1, "datas");
      Intrinsics.checkNotNullParameter(var2, "context");
      super((Context)var2);
      this.datas = var1;
      this.context = var2;
   }

   private static final void initView$lambda_0/* $FF was: initView$lambda-0*/(DisturbSettingDialog var0, CompoundButton var1, boolean var2) {
      int var3;
      label22: {
         Intrinsics.checkNotNullParameter(var0, "this$0");
         TpskvExtKt.setDisturbAll(TPSKV.INSTANCE, var2);
         DisturbItemAdapter var4 = var0.adapter;
         if (var4 != null) {
            List var6 = var4.getData();
            if (var6 != null) {
               var3 = var6.size();
               break label22;
            }
         }

         var3 = 0;
      }

      if (var3 > 0) {
         DisturbItemAdapter var5 = var0.adapter;
         if (var5 != null) {
            var5.notifyDataSetChanged();
         }
      }

      if (var2) {
         MsgPushUtils.INSTANCE.bindTracks("设置按钮");
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   private final void setRecycleView() {
      ((MsgPushDialogDisturbSetBinding)this.getBinding()).rvDisturb.setLayoutManager((RecyclerView.LayoutManager)(new LinearLayoutManager((Context)this.context)));
      this.adapter = new DisturbItemAdapter((List)null);
      View var1 = LayoutInflater.from((Context)this.context).inflate(R.layout.item_disturb_time_footer, (ViewGroup)null);
      ViewKt.clickDelay$default(var1, (Function1)((Function1)(new Function1<View, Unit>(this) {
         final DisturbSettingDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(View var1) {
            if (!TpskvExtKt.getDisturbAll(TPSKV.INSTANCE)) {
               this.this$0.context.showAddEditDialog((DisturbTimeEntity)null, -1);
            }
         }
      })), 0, 0, false, 14, (Object)null);
      DisturbItemAdapter var2 = this.adapter;
      if (var2 != null) {
         BaseQuickAdapter var4 = (BaseQuickAdapter)var2;
         Intrinsics.checkNotNullExpressionValue(var1, "footer");
         BaseQuickAdapter.setFooterView$default(var4, var1, 0, 0, 6, (Object)null);
      }

      ((MsgPushDialogDisturbSetBinding)this.getBinding()).rvDisturb.setAdapter((RecyclerView.Adapter)this.adapter);
      ((MsgPushDialogDisturbSetBinding)this.getBinding()).rvDisturb.addItemDecoration((RecyclerView.ItemDecoration)(new SpaceItemDecoration(6, 0, 0, false, 14, (DefaultConstructorMarker)null)));
      DisturbItemAdapter var3 = this.adapter;
      if (var3 != null) {
         var3.setList((Collection)this.datas);
      }

      var3 = this.adapter;
      if (var3 != null) {
         var3.setOnItemClickListener(new DisturbSettingDialog$$ExternalSyntheticLambda1(this));
      }

      ViewKt.clickDelay$default((View)((MsgPushDialogDisturbSetBinding)this.getBinding()).ivClose, (Function1)((Function1)(new Function1<ImageView, Unit>(this) {
         final DisturbSettingDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            if (!DialogKt.checkActivityIsDestroyed((BaseDialog)this.this$0)) {
               this.this$0.dismiss();
               this.this$0.context.finish();
            }

         }
      })), 0, 0, false, 14, (Object)null);
   }

   private static final void setRecycleView$lambda_1/* $FF was: setRecycleView$lambda-1*/(DisturbSettingDialog var0, BaseQuickAdapter var1, View var2, int var3) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      Intrinsics.checkNotNullParameter(var1, "<anonymous parameter 0>");
      Intrinsics.checkNotNullParameter(var2, "<anonymous parameter 1>");
      if (!TpskvExtKt.getDisturbAll(TPSKV.INSTANCE)) {
         int var4;
         DisturbItemAdapter var5;
         List var6;
         label28: {
            var5 = var0.adapter;
            if (var5 != null) {
               var6 = var5.getData();
               if (var6 != null) {
                  var4 = var6.size();
                  break label28;
               }
            }

            var4 = 0;
         }

         if (var3 <= var4) {
            DisturbTimeEntity var7;
            label22: {
               var5 = var0.adapter;
               if (var5 != null) {
                  var6 = var5.getData();
                  if (var6 != null) {
                     var7 = (DisturbTimeEntity)var6.get(var3);
                     break label22;
                  }
               }

               var7 = null;
            }

            var0.context.showAddEditDialog(var7, var3);
         }
      }
   }

   public final void addData(DisturbTimeEntity var1) {
      Intrinsics.checkNotNullParameter(var1, "disturbTimeEntity");
      DisturbItemAdapter var2 = this.adapter;
      if (var2 != null) {
         var2.addData(var1);
      }

   }

   public final void deleteData(int var1) {
      int var2;
      DisturbItemAdapter var3;
      label20: {
         var3 = this.adapter;
         if (var3 != null) {
            List var4 = var3.getData();
            if (var4 != null) {
               var2 = var4.size();
               break label20;
            }
         }

         var2 = 0;
      }

      if (var1 <= var2) {
         var3 = this.adapter;
         if (var3 != null) {
            var3.removeAt(var1);
         }

      }
   }

   public void dismiss() {
      if (!DialogKt.checkActivityIsDestroyed((BaseDialog)this)) {
         this.adapter = null;
         super.dismiss();
      }
   }

   public int getLayoutId() {
      return R.layout.msg_push_dialog_disturb_set;
   }

   public void initView(MsgPushDialogDisturbSetBinding var1) {
      Intrinsics.checkNotNullParameter(var1, "binding");
      Switch var2 = (Switch)this.findViewById(R.id.sw_enable_all);
      var2.setChecked(TpskvExtKt.getDisturbAll(TPSKV.INSTANCE));
      var2.setOnCheckedChangeListener(new DisturbSettingDialog$$ExternalSyntheticLambda0(this));
      this.setRecycleView();
   }

   public void initWidthHeight() {
      BaseDialog var1 = (BaseDialog)this;
      DialogKt.setWidthValue(var1, this.context.getResources().getDimensionPixelOffset(R.dimen.dp_360));
      DialogKt.setHeightValue(var1, this.context.getResources().getDimensionPixelOffset(R.dimen.dp_250));
   }

   public final void updateData(DisturbTimeEntity var1, int var2) {
      int var3;
      DisturbItemAdapter var4;
      label24: {
         Intrinsics.checkNotNullParameter(var1, "disturbTimeEntity");
         var4 = this.adapter;
         if (var4 != null) {
            List var5 = var4.getData();
            if (var5 != null) {
               var3 = var5.size();
               break label24;
            }
         }

         var3 = 0;
      }

      if (var2 <= var3) {
         var4 = this.adapter;
         if (var4 != null) {
            var4.removeAt(var2);
         }

         var4 = this.adapter;
         if (var4 != null) {
            var4.addData(var2, var1);
         }

      }
   }
}
