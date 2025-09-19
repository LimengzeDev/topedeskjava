package com.tpln.clauncher.notification;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.clauncher.activity.AddWeekPlanActivity;
import com.tpln.clauncher.bean.EnumWeeklyMQttTypeCode;
import com.tpln.clauncher.bean.NotificationItemBean;
import com.tpln.clauncher.databinding.ItemNotificationLayoutBinding;
import com.tpln.clauncher.dialog.CommentMessageDialog;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.utils.ResourceUtils;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001(B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ\u0014\u0010\u0016\u001a\u00020\u00112\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u0018J\u000e\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u0007J\b\u0010\u001b\u001a\u00020\fH\u0016J\u0018\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\fH\u0016J\u0018\u0010\u001f\u001a\u00020\u00022\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\fH\u0016J\u000e\u0010#\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\fJ\u0014\u0010$\u001a\u00020\u00112\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006J\u000e\u0010&\u001a\u00020\u00112\u0006\u0010'\u001a\u00020\fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR(\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006)"},
   d2 = {"Lcom/tpln/clauncher/notification/NotificationAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tpln/clauncher/notification/NotificationAdapter$NotificationViewHolder;", "activity", "Landroid/app/Activity;", "mData", "", "Lcom/tpln/clauncher/bean/NotificationItemBean;", "(Landroid/app/Activity;Ljava/util/List;)V", "getActivity", "()Landroid/app/Activity;", "displayCount", "", "getMData", "()Ljava/util/List;", "onItemClick", "Lkotlin/Function1;", "", "getOnItemClick", "()Lkotlin/jvm/functions/Function1;", "setOnItemClick", "(Lkotlin/jvm/functions/Function1;)V", "addNotifies", "notifyItemBeans", "", "addNotify", "notifyItemBean", "getItemCount", "onBindViewHolder", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "removeItemByPosition", "showAllNotify", "notifyList", "updateDisplayCount", "count", "NotificationViewHolder", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class NotificationAdapter extends RecyclerView.Adapter<NotificationViewHolder> {
   private final Activity activity;
   private int displayCount;
   private final List<NotificationItemBean> mData;
   private Function1<? super Integer, Unit> onItemClick;

   // $FF: synthetic method
   public static void $r8$lambda$dkaibN6i6egLpE1C9WEuPjei4R4(int var0, NotificationAdapter var1, View var2) {
      onBindViewHolder$lambda$1(var0, var1, var2);
   }

   public NotificationAdapter(Activity var1, List<NotificationItemBean> var2) {
      Intrinsics.checkNotNullParameter(var1, "activity");
      Intrinsics.checkNotNullParameter(var2, "mData");
      super();
      this.activity = var1;
      this.mData = var2;
      this.displayCount = 1;
   }

   private static final void onBindViewHolder$lambda$1(int var0, NotificationAdapter var1, View var2) {
      Intrinsics.checkNotNullParameter(var1, "this$0");
      if (var0 == 0) {
         Function1 var3 = var1.onItemClick;
         if (var3 != null) {
            var3.invoke(var0);
         }
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var2);
   }

   public final void addNotifies(List<NotificationItemBean> var1) {
      Intrinsics.checkNotNullParameter(var1, "notifyItemBeans");
      int var2 = this.mData.size();
      this.mData.addAll((Collection)var1);
      this.notifyItemRangeInserted(var2, var1.size());
   }

   public final void addNotify(NotificationItemBean var1) {
      Intrinsics.checkNotNullParameter(var1, "notifyItemBean");
      this.mData.add(var1);
      this.notifyItemInserted(this.mData.size() - 1);
   }

   public final Activity getActivity() {
      return this.activity;
   }

   public int getItemCount() {
      int var1 = this.displayCount;
      if (var1 == -1) {
         var1 = this.mData.size();
      } else {
         var1 = Math.min(var1, this.mData.size());
      }

      return var1;
   }

   public final List<NotificationItemBean> getMData() {
      return this.mData;
   }

   public final Function1<Integer, Unit> getOnItemClick() {
      return this.onItemClick;
   }

   public void onBindViewHolder(NotificationViewHolder var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "holder");
      NotificationItemBean var4 = (NotificationItemBean)this.mData.get(var2);
      ItemNotificationLayoutBinding var5 = var1.getBinding();
      var5.tvNotificationTime.setText((CharSequence)var4.getTime());
      var5.tvContent.setText((CharSequence)var4.getContent());
      EnumWeeklyMQttTypeCode var6 = var4.getTypeCode();
      int var3;
      if (var6 == null) {
         var3 = -1;
      } else {
         var3 = NotificationAdapter.WhenMappings.$EnumSwitchMapping$0[var6.ordinal()];
      }

      TextView var7;
      if (var3 != 1) {
         if (var3 != 2) {
            var7 = var5.tvContentAction;
            Intrinsics.checkNotNullExpressionValue(var7, "tvContentAction");
            ViewKt.gone((View)var7);
         } else {
            var5.tvContentAction.setText((CharSequence)ResourceUtils.getString(2131820907));
            ViewKt.clickDelay$default((View)var5.tvContentAction, (Function1)(new Function1<TextView, Unit>(this, var4) {
               final NotificationItemBean $t;
               final NotificationAdapter this$0;

               {
                  this.this$0 = var1;
                  this.$t = var2;
               }

               public final void invoke(TextView var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  (new CommentMessageDialog((Context)this.this$0.getActivity())).setPlanId(Long.parseLong(this.$t.getActionTargetId())).show();
               }
            }), 0, 0, false, 14, (Object)null);
            var7 = var5.tvContentAction;
            Intrinsics.checkNotNullExpressionValue(var7, "tvContentAction");
            ViewKt.visible((View)var7);
         }
      } else {
         var5.tvContentAction.setText((CharSequence)ResourceUtils.getString(2131820906));
         ViewKt.clickDelay$default((View)var5.tvContentAction, (Function1)(new Function1<TextView, Unit>(this) {
            final NotificationAdapter this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke(TextView var1) {
               Intrinsics.checkNotNullParameter(var1, "it");
               this.this$0.getActivity().startActivity(new Intent((Context)this.this$0.getActivity(), AddWeekPlanActivity.class));
            }
         }), 0, 0, false, 14, (Object)null);
         var7 = var5.tvContentAction;
         Intrinsics.checkNotNullExpressionValue(var7, "tvContentAction");
         ViewKt.visible((View)var7);
      }

      var1.itemView.setOnClickListener(new NotificationAdapter$$ExternalSyntheticLambda0(var2, this));
   }

   public NotificationViewHolder onCreateViewHolder(ViewGroup var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "parent");
      ItemNotificationLayoutBinding var3 = (ItemNotificationLayoutBinding)DataBindingUtil.inflate(LayoutInflater.from((Context)this.activity), 2131493059, var1, false);
      Intrinsics.checkNotNullExpressionValue(var3, "binding");
      return new NotificationViewHolder(var3);
   }

   public final void removeItemByPosition(int var1) {
      if (var1 >= 0 && var1 < this.mData.size()) {
         this.mData.remove(var1);
         this.notifyItemRemoved(var1);
      }

   }

   public final void setOnItemClick(Function1<? super Integer, Unit> var1) {
      this.onItemClick = var1;
   }

   public final void showAllNotify(List<NotificationItemBean> var1) {
      Intrinsics.checkNotNullParameter(var1, "notifyList");
      this.mData.clear();
      this.mData.addAll((Collection)var1);
      this.notifyDataSetChanged();
   }

   public final void updateDisplayCount(int var1) {
      this.displayCount = var1;
   }

   @Metadata(
      d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"},
      d2 = {"Lcom/tpln/clauncher/notification/NotificationAdapter$NotificationViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/tpln/clauncher/databinding/ItemNotificationLayoutBinding;", "(Lcom/tpln/clauncher/databinding/ItemNotificationLayoutBinding;)V", "getBinding", "()Lcom/tpln/clauncher/databinding/ItemNotificationLayoutBinding;", "app_tclRelease"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class NotificationViewHolder extends RecyclerView.ViewHolder {
      private final ItemNotificationLayoutBinding binding;

      public NotificationViewHolder(ItemNotificationLayoutBinding var1) {
         Intrinsics.checkNotNullParameter(var1, "binding");
         super(var1.getRoot());
         this.binding = var1;
      }

      public final ItemNotificationLayoutBinding getBinding() {
         return this.binding;
      }
   }

   // $FF: synthetic class
   @Metadata(
      k = 3,
      mv = {1, 7, 1},
      xi = 48
   )
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[EnumWeeklyMQttTypeCode.values().length];

         try {
            var0[EnumWeeklyMQttTypeCode.NOTIFY_CREATE.ordinal()] = 1;
         } catch (NoSuchFieldError var3) {
         }

         try {
            var0[EnumWeeklyMQttTypeCode.NOTIFY_TEACHER_EDIT.ordinal()] = 2;
         } catch (NoSuchFieldError var2) {
         }

         $EnumSwitchMapping$0 = var0;
      }
   }
}
