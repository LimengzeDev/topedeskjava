package com.tpln.view.adapter.adapterHelper;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.view.adapter.adapterHelper.binder.BaseItemBinder;
import com.tpln.view.adapter.adapterHelper.viewholder.BaseViewHolder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0016\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001-B\u0017\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J9\u0010\u0011\u001a\u00020\u0000\"\n\b\u0000\u0010\u0012\u0018\u0001*\u00020\u00022\u0010\u0010\u0013\u001a\f\u0012\u0004\u0012\u0002H\u0012\u0012\u0002\b\u00030\u000e2\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u0002H\u0012\u0018\u00010\nH\u0086\bJF\u0010\u0011\u001a\u00020\u0000\"\b\b\u0000\u0010\u0012*\u00020\u00022\u000e\u0010\u0015\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00120\t2\u0010\u0010\u0013\u001a\f\u0012\u0004\u0012\u0002H\u0012\u0012\u0002\b\u00030\u000e2\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u0002H\u0012\u0018\u00010\nH\u0007J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0010H\u0014J\u0010\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0003H\u0014J\u0018\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0010H\u0014J \u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u0010H\u0014J&\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u00022\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00020!H\u0014J\u0014\u0010\"\u001a\u00020\u00102\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\tH\u0004J\u0010\u0010#\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u0010H\u0014J\u001c\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u000e2\u0006\u0010\u0019\u001a\u00020\u0010H\u0016J\u001e\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e2\u0006\u0010\u0019\u001a\u00020\u0010H\u0016J\u0018\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020(2\u0006\u0010\u0019\u001a\u00020\u0010H\u0014J\u0010\u0010)\u001a\u00020*2\u0006\u0010\u001d\u001a\u00020\u0003H\u0016J\u0010\u0010+\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u0003H\u0016J\u0010\u0010,\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u0003H\u0016RB\u0010\u0007\u001a6\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n0\bj\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\f\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u0002\u0012\u0002\b\u00030\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R2\u0010\u000f\u001a&\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\u0004\u0012\u00020\u00100\bj\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\u0004\u0012\u00020\u0010`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006."},
   d2 = {"Lcom/tpln/view/adapter/adapterHelper/BaseBinderAdapter;", "Lcom/tpln/view/adapter/adapterHelper/BaseQuickAdapter;", "", "Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;", "list", "", "(Ljava/util/List;)V", "classDiffMap", "Ljava/util/HashMap;", "Ljava/lang/Class;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lkotlin/collections/HashMap;", "mBinderArray", "Landroid/util/SparseArray;", "Lcom/tpln/view/adapter/adapterHelper/binder/BaseItemBinder;", "mTypeMap", "", "addItemBinder", "T", "baseItemBinder", "callback", "clazz", "bindChildClick", "", "viewHolder", "viewType", "bindClick", "bindViewClickListener", "convert", "holder", "item", "position", "payloads", "", "findViewType", "getDefItemViewType", "getItemBinder", "getItemBinderOrNull", "onCreateDefViewHolder", "parent", "Landroid/view/ViewGroup;", "onFailedToRecycleView", "", "onViewAttachedToWindow", "onViewDetachedFromWindow", "ItemCallback", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public class BaseBinderAdapter extends BaseQuickAdapter<Object, BaseViewHolder> {
   private final HashMap<Class<?>, DiffUtil.ItemCallback<Object>> classDiffMap;
   private final SparseArray<BaseItemBinder<Object, ?>> mBinderArray;
   private final HashMap<Class<?>, Integer> mTypeMap;

   // $FF: synthetic method
   public static boolean $r8$lambda$2e_40GGdyykHApDRFWdaIg9JzJc/* $FF was: $r8$lambda$2e-40GGdyykHApDRFWdaIg9JzJc*/(BaseViewHolder var0, BaseBinderAdapter var1, BaseItemBinder var2, View var3) {
      return bindChildClick$lambda-11$lambda-10$lambda-9(var0, var1, var2, var3);
   }

   // $FF: synthetic method
   public static void $r8$lambda$jrwvHpvTGI3DE8hlZw1k4AN55Ck(BaseViewHolder var0, BaseBinderAdapter var1, BaseItemBinder var2, View var3) {
      bindChildClick$lambda-8$lambda-7$lambda-6(var0, var1, var2, var3);
   }

   // $FF: synthetic method
   public static boolean $r8$lambda$oF1_1VRdTAPvCN4R0eKeNcFTS1Q(BaseViewHolder var0, BaseBinderAdapter var1, View var2) {
      return bindClick$lambda-5(var0, var1, var2);
   }

   // $FF: synthetic method
   public static void $r8$lambda$z6z_4oumQnATWfU_t9AYmpG4g5A/* $FF was: $r8$lambda$z6z-4oumQnATWfU_t9AYmpG4g5A*/(BaseViewHolder var0, BaseBinderAdapter var1, View var2) {
      bindClick$lambda-4(var0, var1, var2);
   }

   public BaseBinderAdapter() {
      this((List)null, 1, (DefaultConstructorMarker)null);
   }

   public BaseBinderAdapter(List<Object> var1) {
      super(0, var1);
      this.classDiffMap = new HashMap();
      this.mTypeMap = new HashMap();
      this.mBinderArray = new SparseArray();
      this.setDiffCallback((DiffUtil.ItemCallback)(new ItemCallback(this)));
   }

   // $FF: synthetic method
   public BaseBinderAdapter(List var1, int var2, DefaultConstructorMarker var3) {
      if ((var2 & 1) != 0) {
         var1 = null;
      }

      this(var1);
   }

   // $FF: synthetic method
   public static BaseBinderAdapter addItemBinder$default(BaseBinderAdapter var0, BaseItemBinder var1, DiffUtil.ItemCallback var2, int var3, Object var4) {
      if (var4 == null) {
         if ((var3 & 2) != 0) {
            var2 = null;
         }

         Intrinsics.checkNotNullParameter(var1, "baseItemBinder");
         Intrinsics.reifiedOperationMarker(4, "T");
         Class var6 = Object.class;
         Class var5 = (Class)var6;
         var0.addItemBinder(var6, var1, var2);
         return var0;
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addItemBinder");
      }
   }

   // $FF: synthetic method
   public static BaseBinderAdapter addItemBinder$default(BaseBinderAdapter var0, Class var1, BaseItemBinder var2, DiffUtil.ItemCallback var3, int var4, Object var5) {
      if (var5 == null) {
         if ((var4 & 4) != 0) {
            var3 = null;
         }

         return var0.addItemBinder(var1, var2, var3);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addItemBinder");
      }
   }

   private static final boolean bindChildClick$lambda_11$lambda_10$lambda_9/* $FF was: bindChildClick$lambda-11$lambda-10$lambda-9*/(BaseViewHolder var0, BaseBinderAdapter var1, BaseItemBinder var2, View var3) {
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

   private static final void bindChildClick$lambda_8$lambda_7$lambda_6/* $FF was: bindChildClick$lambda-8$lambda-7$lambda-6*/(BaseViewHolder var0, BaseBinderAdapter var1, BaseItemBinder var2, View var3) {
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

   private static final void bindClick$lambda_4/* $FF was: bindClick$lambda-4*/(BaseViewHolder var0, BaseBinderAdapter var1, View var2) {
      Intrinsics.checkNotNullParameter(var0, "$viewHolder");
      Intrinsics.checkNotNullParameter(var1, "this$0");
      int var3 = var0.getAdapterPosition();
      if (var3 == -1) {
         SensorsDataAutoTrackHelper.trackViewOnClick(var2);
      } else {
         var3 -= var1.getHeaderLayoutCount();
         BaseItemBinder var4 = var1.getItemBinder(var0.getItemViewType());
         Intrinsics.checkNotNullExpressionValue(var2, "it");
         var4.onClick(var0, var2, var1.getData().get(var3), var3);
         SensorsDataAutoTrackHelper.trackViewOnClick(var2);
      }
   }

   private static final boolean bindClick$lambda_5/* $FF was: bindClick$lambda-5*/(BaseViewHolder var0, BaseBinderAdapter var1, View var2) {
      Intrinsics.checkNotNullParameter(var0, "$viewHolder");
      Intrinsics.checkNotNullParameter(var1, "this$0");
      int var3 = var0.getAdapterPosition();
      if (var3 == -1) {
         return false;
      } else {
         var3 -= var1.getHeaderLayoutCount();
         BaseItemBinder var4 = var1.getItemBinder(var0.getItemViewType());
         Intrinsics.checkNotNullExpressionValue(var2, "it");
         return var4.onLongClick(var0, var2, var1.getData().get(var3), var3);
      }
   }

   // $FF: synthetic method
   public final <T> BaseBinderAdapter addItemBinder(BaseItemBinder<T, ?> var1, DiffUtil.ItemCallback<T> var2) {
      Intrinsics.checkNotNullParameter(var1, "baseItemBinder");
      Intrinsics.reifiedOperationMarker(4, "T");
      Class var3 = Object.class;
      Class var4 = (Class)var3;
      this.addItemBinder(var3, var1, var2);
      return this;
   }

   public final <T> BaseBinderAdapter addItemBinder(Class<? extends T> var1, BaseItemBinder<T, ?> var2) {
      Intrinsics.checkNotNullParameter(var1, "clazz");
      Intrinsics.checkNotNullParameter(var2, "baseItemBinder");
      return addItemBinder$default(this, var1, var2, (DiffUtil.ItemCallback)null, 4, (Object)null);
   }

   public final <T> BaseBinderAdapter addItemBinder(Class<? extends T> var1, BaseItemBinder<T, ?> var2, DiffUtil.ItemCallback<T> var3) {
      Intrinsics.checkNotNullParameter(var1, "clazz");
      Intrinsics.checkNotNullParameter(var2, "baseItemBinder");
      int var4 = this.mTypeMap.size() + 1;
      ((Map)this.mTypeMap).put(var1, var4);
      this.mBinderArray.append(var4, var2);
      var2.set_adapter$view_release(this);
      if (var3 != null) {
         ((Map)this.classDiffMap).put(var1, var3);
      }

      return this;
   }

   protected void bindChildClick(BaseViewHolder var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "viewHolder");
      if (this.getOnItemChildClickListener() == null) {
         BaseItemBinder var5 = this.getItemBinder(var2);
         Iterator var6 = ((Iterable)var5.getChildClickViewIds()).iterator();

         while(var6.hasNext()) {
            int var3 = ((Number)var6.next()).intValue();
            View var4 = var1.itemView.findViewById(var3);
            if (var4 != null) {
               Intrinsics.checkNotNullExpressionValue(var4, "findViewById<View>(id)");
               if (!var4.isClickable()) {
                  var4.setClickable(true);
               }

               var4.setOnClickListener(new BaseBinderAdapter$$ExternalSyntheticLambda1(var1, this, var5));
            }
         }
      }

      if (this.getOnItemChildLongClickListener() == null) {
         BaseItemBinder var9 = this.getItemBinder(var2);
         Iterator var7 = ((Iterable)var9.getChildLongClickViewIds()).iterator();

         while(var7.hasNext()) {
            var2 = ((Number)var7.next()).intValue();
            View var8 = var1.itemView.findViewById(var2);
            if (var8 != null) {
               Intrinsics.checkNotNullExpressionValue(var8, "findViewById<View>(id)");
               if (!var8.isLongClickable()) {
                  var8.setLongClickable(true);
               }

               var8.setOnLongClickListener(new BaseBinderAdapter$$ExternalSyntheticLambda3(var1, this, var9));
            }
         }
      }

   }

   protected void bindClick(BaseViewHolder var1) {
      Intrinsics.checkNotNullParameter(var1, "viewHolder");
      if (this.getOnItemClickListener() == null) {
         var1.itemView.setOnClickListener(new BaseBinderAdapter$$ExternalSyntheticLambda0(var1, this));
      }

      if (this.getOnItemLongClickListener() == null) {
         var1.itemView.setOnLongClickListener(new BaseBinderAdapter$$ExternalSyntheticLambda2(var1, this));
      }

   }

   protected void bindViewClickListener(BaseViewHolder var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "viewHolder");
      super.bindViewClickListener(var1, var2);
      this.bindClick(var1);
      this.bindChildClick(var1, var2);
   }

   protected void convert(BaseViewHolder var1, Object var2, int var3) {
      Intrinsics.checkNotNullParameter(var1, "holder");
      Intrinsics.checkNotNullParameter(var2, "item");
      this.getItemBinder(var1.getItemViewType()).convert(var1, var2);
   }

   protected void convert(BaseViewHolder var1, Object var2, List<? extends Object> var3) {
      Intrinsics.checkNotNullParameter(var1, "holder");
      Intrinsics.checkNotNullParameter(var2, "item");
      Intrinsics.checkNotNullParameter(var3, "payloads");
      this.getItemBinder(var1.getItemViewType()).convert(var1, var2, var3);
   }

   protected final int findViewType(Class<?> var1) {
      Intrinsics.checkNotNullParameter(var1, "clazz");
      Integer var2 = (Integer)this.mTypeMap.get(var1);
      if (var2 != null) {
         return var2;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("findViewType: ViewType: ");
         var3.append(var1);
         var3.append(" Not Find!");
         throw new IllegalStateException(var3.toString().toString());
      }
   }

   protected int getDefItemViewType(int var1) {
      return this.findViewType(this.getData().get(var1).getClass());
   }

   public BaseItemBinder<Object, BaseViewHolder> getItemBinder(int var1) {
      BaseItemBinder var2 = (BaseItemBinder)this.mBinderArray.get(var1);
      if (var2 != null) {
         return var2;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("getItemBinder: viewType '");
         var3.append(var1);
         var3.append("' no such Binder found，please use addItemBinder() first!");
         throw new IllegalStateException(var3.toString().toString());
      }
   }

   public BaseItemBinder<Object, BaseViewHolder> getItemBinderOrNull(int var1) {
      BaseItemBinder var3 = (BaseItemBinder)this.mBinderArray.get(var1);
      BaseItemBinder var2 = var3;
      if (var3 == null) {
         var2 = null;
      }

      return var2;
   }

   protected BaseViewHolder onCreateDefViewHolder(ViewGroup var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "parent");
      BaseItemBinder var3 = this.getItemBinder(var2);
      var3.set_context$view_release(this.getContext());
      return var3.onCreateViewHolder(var1, var2);
   }

   public boolean onFailedToRecycleView(BaseViewHolder var1) {
      Intrinsics.checkNotNullParameter(var1, "holder");
      BaseItemBinder var3 = this.getItemBinderOrNull(var1.getItemViewType());
      boolean var2;
      if (var3 != null) {
         var2 = var3.onFailedToRecycleView(var1);
      } else {
         var2 = false;
      }

      return var2;
   }

   public void onViewAttachedToWindow(BaseViewHolder var1) {
      Intrinsics.checkNotNullParameter(var1, "holder");
      super.onViewAttachedToWindow(var1);
      BaseItemBinder var2 = this.getItemBinderOrNull(var1.getItemViewType());
      if (var2 != null) {
         var2.onViewAttachedToWindow(var1);
      }

   }

   public void onViewDetachedFromWindow(BaseViewHolder var1) {
      Intrinsics.checkNotNullParameter(var1, "holder");
      super.onViewDetachedFromWindow((RecyclerView.ViewHolder)var1);
      BaseItemBinder var2 = this.getItemBinderOrNull(var1.getItemViewType());
      if (var2 != null) {
         var2.onViewDetachedFromWindow(var1);
      }

   }

   @Metadata(
      d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0017J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u001a\u0010\t\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\n"},
      d2 = {"Lcom/tpln/view/adapter/adapterHelper/BaseBinderAdapter$ItemCallback;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "", "(Lcom/tpln/view/adapter/adapterHelper/BaseBinderAdapter;)V", "areContentsTheSame", "", "oldItem", "newItem", "areItemsTheSame", "getChangePayload", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   private final class ItemCallback extends DiffUtil.ItemCallback<Object> {
      final BaseBinderAdapter this$0;

      public ItemCallback(BaseBinderAdapter var1) {
         this.this$0 = var1;
      }

      public boolean areContentsTheSame(Object var1, Object var2) {
         Intrinsics.checkNotNullParameter(var1, "oldItem");
         Intrinsics.checkNotNullParameter(var2, "newItem");
         if (Intrinsics.areEqual((Object)var1.getClass(), (Object)var2.getClass())) {
            DiffUtil.ItemCallback var3 = (DiffUtil.ItemCallback)this.this$0.classDiffMap.get(var1.getClass());
            if (var3 != null) {
               return var3.areContentsTheSame(var1, var2);
            }
         }

         return true;
      }

      public boolean areItemsTheSame(Object var1, Object var2) {
         Intrinsics.checkNotNullParameter(var1, "oldItem");
         Intrinsics.checkNotNullParameter(var2, "newItem");
         if (Intrinsics.areEqual((Object)var1.getClass(), (Object)var2.getClass())) {
            DiffUtil.ItemCallback var3 = (DiffUtil.ItemCallback)this.this$0.classDiffMap.get(var1.getClass());
            if (var3 != null) {
               return var3.areItemsTheSame(var1, var2);
            }
         }

         return Intrinsics.areEqual(var1, var2);
      }

      public Object getChangePayload(Object var1, Object var2) {
         Intrinsics.checkNotNullParameter(var1, "oldItem");
         Intrinsics.checkNotNullParameter(var2, "newItem");
         boolean var3 = Intrinsics.areEqual((Object)var1.getClass(), (Object)var2.getClass());
         Object var5 = null;
         Object var4 = var5;
         if (var3) {
            DiffUtil.ItemCallback var6 = (DiffUtil.ItemCallback)this.this$0.classDiffMap.get(var1.getClass());
            var4 = var5;
            if (var6 != null) {
               var4 = var6.getChangePayload(var1, var2);
            }
         }

         return var4;
      }
   }
}
