package com.tpln.view.adapter.adapterHelper;

import android.util.SparseIntArray;
import android.view.ViewGroup;
import com.tpln.view.adapter.adapterHelper.entity.MultiItemEntity;
import com.tpln.view.adapter.adapterHelper.viewholder.BaseViewHolder;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00042\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00030\u0005B\u0017\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u001a\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0001\u0010\u0013\u001a\u00020\u0012H\u0004J\u0010\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0012H\u0014J\u001d\u0010\u0016\u001a\u00028\u00012\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0012H\u0014¢\u0006\u0002\u0010\u001aR\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f¨\u0006\u001b"},
   d2 = {"Lcom/tpln/view/adapter/adapterHelper/BaseMultiItemQuickAdapter;", "T", "Lcom/tpln/view/adapter/adapterHelper/entity/MultiItemEntity;", "VH", "Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;", "Lcom/tpln/view/adapter/adapterHelper/BaseQuickAdapter;", "data", "", "(Ljava/util/List;)V", "layouts", "Landroid/util/SparseIntArray;", "getLayouts", "()Landroid/util/SparseIntArray;", "layouts$delegate", "Lkotlin/Lazy;", "addItemType", "", "type", "", "layoutResId", "getDefItemViewType", "position", "onCreateDefViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "(Landroid/view/ViewGroup;I)Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public abstract class BaseMultiItemQuickAdapter<T extends MultiItemEntity, VH extends BaseViewHolder> extends BaseQuickAdapter<T, VH> {
   private final Lazy layouts$delegate;

   public BaseMultiItemQuickAdapter() {
      this((List)null, 1, (DefaultConstructorMarker)null);
   }

   public BaseMultiItemQuickAdapter(List<T> var1) {
      super(0, var1);
      this.layouts$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0)null.INSTANCE);
   }

   // $FF: synthetic method
   public BaseMultiItemQuickAdapter(List var1, int var2, DefaultConstructorMarker var3) {
      if ((var2 & 1) != 0) {
         var1 = null;
      }

      this(var1);
   }

   private final SparseIntArray getLayouts() {
      return (SparseIntArray)this.layouts$delegate.getValue();
   }

   protected final void addItemType(int var1, int var2) {
      this.getLayouts().put(var1, var2);
   }

   protected int getDefItemViewType(int var1) {
      return ((MultiItemEntity)this.getData().get(var1)).getItemType();
   }

   protected VH onCreateDefViewHolder(ViewGroup var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "parent");
      int var4 = this.getLayouts().get(var2);
      boolean var3;
      if (var4 != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (var3) {
         return this.createBaseViewHolder(var1, var4);
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append("ViewType: ");
         var5.append(var2);
         var5.append(" found layoutResId，please use addItemType() first!");
         throw new IllegalArgumentException(var5.toString().toString());
      }
   }
}
