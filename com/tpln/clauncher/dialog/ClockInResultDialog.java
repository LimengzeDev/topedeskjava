package com.tpln.clauncher.dialog;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.clauncher.bean.DailyPlanItem;
import com.tpln.clauncher.databinding.DialogClockInResultBinding;
import com.tpln.clauncher.databinding.DialogItemClockinResultBinding;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.utils.DateUtil;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import com.tpln.view.dialog.BaseDialog;
import com.tpln.view.exts.DialogKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0002H\u0016J\b\u0010\u001a\u001a\u00020\u0015H\u0016J\b\u0010\u001b\u001a\u00020\u0015H\u0002R'\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000b0\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001c"},
   d2 = {"Lcom/tpln/clauncher/dialog/ClockInResultDialog;", "Lcom/tpln/view/dialog/BaseDialog;", "Lcom/tpln/clauncher/databinding/DialogClockInResultBinding;", "context", "Landroid/content/Context;", "datas", "", "Lcom/tpln/clauncher/bean/DailyPlanItem;", "(Landroid/content/Context;Ljava/util/List;)V", "adapter", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "Lcom/tpln/clauncher/databinding/DialogItemClockinResultBinding;", "getAdapter", "()Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "adapter$delegate", "Lkotlin/Lazy;", "getDatas", "()Ljava/util/List;", "setDatas", "(Ljava/util/List;)V", "dismiss", "", "getLayoutId", "", "initView", "binding", "initWidthHeight", "startAnimation", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class ClockInResultDialog extends BaseDialog<DialogClockInResultBinding> {
   private final Lazy adapter$delegate;
   private List<DailyPlanItem> datas;

   public ClockInResultDialog(Context var1, List<DailyPlanItem> var2) {
      // $FF: Couldn't be decompiled
   }

   private final void startAnimation() {
      ((DialogClockInResultBinding)this.getBinding()).lottieAnimation.setImageAssetsFolder("images/");
      ((DialogClockInResultBinding)this.getBinding()).lottieAnimation.setAnimation("yijian.json");
      ((DialogClockInResultBinding)this.getBinding()).lottieAnimation.setRepeatCount(-1);
      ((DialogClockInResultBinding)this.getBinding()).lottieAnimation.playAnimation();
   }

   public void dismiss() {
      super.dismiss();
      ((DialogClockInResultBinding)this.getBinding()).lottieAnimation.cancelAnimation();
   }

   public final BaseRVSimpleAdapter<DailyPlanItem, DialogItemClockinResultBinding> getAdapter() {
      return (BaseRVSimpleAdapter)this.adapter$delegate.getValue();
   }

   public final List<DailyPlanItem> getDatas() {
      return this.datas;
   }

   public int getLayoutId() {
      return 2131492962;
   }

   public void initView(DialogClockInResultBinding var1) {
      Intrinsics.checkNotNullParameter(var1, "binding");
      this.startAnimation();
      TextView var3 = var1.tvDkTime;
      StringBuilder var2 = new StringBuilder();
      var2.append(this.getContext().getString(2131820813));
      var2.append(DateUtil.INSTANCE.getCurrentDate("yyyy-MM-dd HH:mm"));
      var3.setText((CharSequence)var2.toString());
      ViewKt.clickDelay$default((View)var1.imgClose, (Function1)(new Function1<ImageView, Unit>(this) {
         final ClockInResultDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.cancel();
         }
      }), 0, 0, false, 14, (Object)null);
      var1.recyclerView.setAdapter((RecyclerView.Adapter)this.getAdapter());
      this.getAdapter().setData(this.datas);
   }

   public void initWidthHeight() {
      DialogKt.setWidthHeight((BaseDialog)this, 1.0F, 1.0F);
   }

   public final void setDatas(List<DailyPlanItem> var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.datas = var1;
   }
}
