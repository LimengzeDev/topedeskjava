package com.tpln.view.adapter.adapterHelper;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.view.adapter.adapterHelper.provider.BaseItemProvider;
import com.tpln.view.adapter.adapterHelper.viewholder.BaseViewHolder;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u00020\u00030\u0002B\u0017\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0016\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0016J\u0018\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H\u0014J\u0010\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0003H\u0014J\u0018\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H\u0014J%\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00020\u0014H\u0014¢\u0006\u0002\u0010\u001bJ+\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00028\u00002\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0014¢\u0006\u0002\u0010\u001fJ\u0010\u0010 \u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0014H\u0014J\u0018\u0010!\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u0014H\u0014J\u001e\u0010\"\u001a\u00020\u00142\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d2\u0006\u0010\u001a\u001a\u00020\u0014H$J\u0018\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020%2\u0006\u0010\u0013\u001a\u00020\u0014H\u0014J\u0010\u0010&\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0003H\u0016J\u0010\u0010'\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0003H\u0016R'\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t0\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006("},
   d2 = {"Lcom/tpln/view/adapter/adapterHelper/BaseProviderMultiAdapter;", "T", "Lcom/tpln/view/adapter/adapterHelper/BaseQuickAdapter;", "Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;", "data", "", "(Ljava/util/List;)V", "mItemProviders", "Landroid/util/SparseArray;", "Lcom/tpln/view/adapter/adapterHelper/provider/BaseItemProvider;", "getMItemProviders", "()Landroid/util/SparseArray;", "mItemProviders$delegate", "Lkotlin/Lazy;", "addItemProvider", "", "provider", "bindChildClick", "viewHolder", "viewType", "", "bindClick", "bindViewClickListener", "convert", "holder", "item", "position", "(Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;Ljava/lang/Object;I)V", "payloads", "", "", "(Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;Ljava/lang/Object;Ljava/util/List;)V", "getDefItemViewType", "getItemProvider", "getItemType", "onCreateDefViewHolder", "parent", "Landroid/view/ViewGroup;", "onViewAttachedToWindow", "onViewDetachedFromWindow", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public abstract class BaseProviderMultiAdapter<T> extends BaseQuickAdapter<T, BaseViewHolder> {
   private final Lazy mItemProviders$delegate;

   // $FF: synthetic method
   public static void $r8$lambda$CdfqohwZhd1rf_NS3sVeKatlqMU/* $FF was: $r8$lambda$CdfqohwZhd1rf-NS3sVeKatlqMU*/(BaseViewHolder var0, BaseProviderMultiAdapter var1, View var2) {
      bindClick$lambda-2(var0, var1, var2);
   }

   // $FF: synthetic method
   public static boolean $r8$lambda$ZBLDto0im_ME0jQQNviWDij_TpQ/* $FF was: $r8$lambda$ZBLDto0im-ME0jQQNviWDij-TpQ*/(BaseViewHolder var0, BaseProviderMultiAdapter var1, BaseItemProvider var2, View var3) {
      return bindChildClick$lambda-9$lambda-8$lambda-7(var0, var1, var2, var3);
   }

   // $FF: synthetic method
   public static void $r8$lambda$rlHoKw87XBPdinFt1HVhfQ_JWb4(BaseViewHolder var0, BaseProviderMultiAdapter var1, BaseItemProvider var2, View var3) {
      bindChildClick$lambda-6$lambda-5$lambda-4(var0, var1, var2, var3);
   }

   // $FF: synthetic method
   public static boolean $r8$lambda$z81XwAViy5rc2iJ3pNh9qj9Lif4(BaseViewHolder var0, BaseProviderMultiAdapter var1, View var2) {
      return bindClick$lambda-3(var0, var1, var2);
   }

   public BaseProviderMultiAdapter() {
      this((List)null, 1, (DefaultConstructorMarker)null);
   }

   public BaseProviderMultiAdapter(List<T> var1) {
      super(0, var1);
      this.mItemProviders$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0)null.INSTANCE);
   }

   // $FF: synthetic method
   public BaseProviderMultiAdapter(List var1, int var2, DefaultConstructorMarker var3) {
      if ((var2 & 1) != 0) {
         var1 = null;
      }

      this(var1);
   }

   private static final void bindChildClick$lambda_6$lambda_5$lambda_4/* $FF was: bindChildClick$lambda-6$lambda-5$lambda-4*/(BaseViewHolder var0, BaseProviderMultiAdapter var1, BaseItemProvider var2, View var3) {
      Intrinsics.checkNotNullParameter(var0, "$viewHolder");
      Intrinsics.checkNotNullParameter(var1, "this$0");
      Intrinsics.checkNotNullParameter(var2, "$provider");
      int var4 = var0.getAdapterPosition();
      if (var4 == -1) {
         SensorsDataAutoTrackHelper.trackViewOnClick(var3);
      } else {
         var4 -= var1.getHeaderLayoutCount();
         Intrinsics.checkNotNullExpressionValue(var3, "v");
         var2.onChildClick(var0, var3, var1.getData().get(var4), var4);
         SensorsDataAutoTrackHelper.trackViewOnClick(var3);
      }
   }

   private static final boolean bindChildClick$lambda_9$lambda_8$lambda_7/* $FF was: bindChildClick$lambda-9$lambda-8$lambda-7*/(BaseViewHolder var0, BaseProviderMultiAdapter var1, BaseItemProvider var2, View var3) {
      Intrinsics.checkNotNullParameter(var0, "$viewHolder");
      Intrinsics.checkNotNullParameter(var1, "this$0");
      Intrinsics.checkNotNullParameter(var2, "$provider");
      int var4 = var0.getAdapterPosition();
      if (var4 == -1) {
         return false;
      } else {
         var4 -= var1.getHeaderLayoutCount();
         Intrinsics.checkNotNullExpressionValue(var3, "v");
         return var2.onChildLongClick(var0, var3, var1.getData().get(var4), var4);
      }
   }

   private static final void bindClick$lambda_2/* $FF was: bindClick$lambda-2*/(BaseViewHolder var0, BaseProviderMultiAdapter var1, View var2) {
      Intrinsics.checkNotNullParameter(var0, "$viewHolder");
      Intrinsics.checkNotNullParameter(var1, "this$0");
      int var3 = var0.getAdapterPosition();
      if (var3 == -1) {
         SensorsDataAutoTrackHelper.trackViewOnClick(var2);
      } else {
         var3 -= var1.getHeaderLayoutCount();
         int var4 = var0.getItemViewType();
         BaseItemProvider var5 = (BaseItemProvider)var1.getMItemProviders().get(var4);
         Intrinsics.checkNotNullExpressionValue(var2, "it");
         var5.onClick(var0, var2, var1.getData().get(var3), var3);
         SensorsDataAutoTrackHelper.trackViewOnClick(var2);
      }
   }

   private static final boolean bindClick$lambda_3/* $FF was: bindClick$lambda-3*/(BaseViewHolder var0, BaseProviderMultiAdapter var1, View var2) {
      Intrinsics.checkNotNullParameter(var0, "$viewHolder");
      Intrinsics.checkNotNullParameter(var1, "this$0");
      int var3 = var0.getAdapterPosition();
      if (var3 == -1) {
         return false;
      } else {
         int var4 = var3 - var1.getHeaderLayoutCount();
         var3 = var0.getItemViewType();
         BaseItemProvider var5 = (BaseItemProvider)var1.getMItemProviders().get(var3);
         Intrinsics.checkNotNullExpressionValue(var2, "it");
         return var5.onLongClick(var0, var2, var1.getData().get(var4), var4);
      }
   }

   private final SparseArray<BaseItemProvider<T>> getMItemProviders() {
      return (SparseArray)this.mItemProviders$delegate.getValue();
   }

   public void addItemProvider(BaseItemProvider<T> var1) {
      Intrinsics.checkNotNullParameter(var1, "provider");
      var1.setAdapter$view_release(this);
      this.getMItemProviders().put(var1.getItemViewType(), var1);
   }

   protected void bindChildClick(BaseViewHolder var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "viewHolder");
      Iterator var4;
      if (this.getOnItemChildClickListener() == null) {
         BaseItemProvider var6 = this.getItemProvider(var2);
         if (var6 == null) {
            return;
         }

         var4 = ((Iterable)var6.getChildClickViewIds()).iterator();

         while(var4.hasNext()) {
            int var3 = ((Number)var4.next()).intValue();
            View var5 = var1.itemView.findViewById(var3);
            if (var5 != null) {
               Intrinsics.checkNotNullExpressionValue(var5, "findViewById<View>(id)");
               if (!var5.isClickable()) {
                  var5.setClickable(true);
               }

               var5.setOnClickListener(new BaseProviderMultiAdapter$$ExternalSyntheticLambda1(var1, this, var6));
            }
         }
      }

      if (this.getOnItemChildLongClickListener() == null) {
         BaseItemProvider var7 = this.getItemProvider(var2);
         if (var7 == null) {
            return;
         }

         var4 = ((Iterable)var7.getChildLongClickViewIds()).iterator();

         while(var4.hasNext()) {
            var2 = ((Number)var4.next()).intValue();
            View var8 = var1.itemView.findViewById(var2);
            if (var8 != null) {
               Intrinsics.checkNotNullExpressionValue(var8, "findViewById<View>(id)");
               if (!var8.isLongClickable()) {
                  var8.setLongClickable(true);
               }

               var8.setOnLongClickListener(new BaseProviderMultiAdapter$$ExternalSyntheticLambda3(var1, this, var7));
            }
         }
      }

   }

   protected void bindClick(BaseViewHolder var1) {
      Intrinsics.checkNotNullParameter(var1, "viewHolder");
      if (this.getOnItemClickListener() == null) {
         var1.itemView.setOnClickListener(new BaseProviderMultiAdapter$$ExternalSyntheticLambda0(var1, this));
      }

      if (this.getOnItemLongClickListener() == null) {
         var1.itemView.setOnLongClickListener(new BaseProviderMultiAdapter$$ExternalSyntheticLambda2(var1, this));
      }

   }

   protected void bindViewClickListener(BaseViewHolder var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "viewHolder");
      super.bindViewClickListener(var1, var2);
      this.bindClick(var1);
      this.bindChildClick(var1, var2);
   }

   protected void convert(BaseViewHolder var1, T var2, int var3) {
      Intrinsics.checkNotNullParameter(var1, "holder");
      BaseItemProvider var4 = this.getItemProvider(var1.getItemViewType());
      Intrinsics.checkNotNull(var4);
      var4.convert(var1, var2);
   }

   protected void convert(BaseViewHolder var1, T var2, List<? extends Object> var3) {
      Intrinsics.checkNotNullParameter(var1, "holder");
      Intrinsics.checkNotNullParameter(var3, "payloads");
      BaseItemProvider var4 = this.getItemProvider(var1.getItemViewType());
      Intrinsics.checkNotNull(var4);
      var4.convert(var1, var2, var3);
   }

   protected int getDefItemViewType(int var1) {
      return this.getItemType(this.getData(), var1);
   }

   protected BaseItemProvider<T> getItemProvider(int var1) {
      return (BaseItemProvider)this.getMItemProviders().get(var1);
   }

   protected abstract int getItemType(List<? extends T> var1, int var2);

   protected BaseViewHolder onCreateDefViewHolder(ViewGroup var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "parent");
      BaseItemProvider var3 = this.getItemProvider(var2);
      if (var3 != null) {
         Context var4 = var1.getContext();
         Intrinsics.checkNotNullExpressionValue(var4, "parent.context");
         var3.setContext(var4);
         BaseViewHolder var6 = var3.onCreateViewHolder(var1, var2);
         var3.onViewHolderCreated(var6, var2);
         return var6;
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append("ViewType: ");
         var5.append(var2);
         var5.append(" no such provider found，please use addItemProvider() first!");
         throw new IllegalStateException(var5.toString().toString());
      }
   }

   public void onViewAttachedToWindow(BaseViewHolder var1) {
      Intrinsics.checkNotNullParameter(var1, "holder");
      super.onViewAttachedToWindow(var1);
      BaseItemProvider var2 = this.getItemProvider(var1.getItemViewType());
      if (var2 != null) {
         var2.onViewAttachedToWindow(var1);
      }

   }

   public void onViewDetachedFromWindow(BaseViewHolder var1) {
      Intrinsics.checkNotNullParameter(var1, "holder");
      super.onViewDetachedFromWindow((RecyclerView.ViewHolder)var1);
      BaseItemProvider var2 = this.getItemProvider(var1.getItemViewType());
      if (var2 != null) {
         var2.onViewDetachedFromWindow(var1);
      }

   }
}
