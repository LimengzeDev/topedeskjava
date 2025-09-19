package com.tpln.view.adapter.adapterHelper;

import android.view.ViewGroup;
import com.tpln.view.adapter.adapterHelper.delegate.BaseMultiTypeDelegate;
import com.tpln.view.adapter.adapterHelper.viewholder.BaseViewHolder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0002*\u00020\u00032\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0004B\u0017\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0014J\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\tJ\u001d\u0010\u000e\u001a\u00028\u00012\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000bH\u0014¢\u0006\u0002\u0010\u0012J\u0014\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\tR\u0016\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"},
   d2 = {"Lcom/tpln/view/adapter/adapterHelper/BaseDelegateMultiAdapter;", "T", "VH", "Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;", "Lcom/tpln/view/adapter/adapterHelper/BaseQuickAdapter;", "data", "", "(Ljava/util/List;)V", "mMultiTypeDelegate", "Lcom/tpln/view/adapter/adapterHelper/delegate/BaseMultiTypeDelegate;", "getDefItemViewType", "", "position", "getMultiTypeDelegate", "onCreateDefViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "(Landroid/view/ViewGroup;I)Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;", "setMultiTypeDelegate", "", "multiTypeDelegate", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public abstract class BaseDelegateMultiAdapter<T, VH extends BaseViewHolder> extends BaseQuickAdapter<T, VH> {
   private BaseMultiTypeDelegate<T> mMultiTypeDelegate;

   public BaseDelegateMultiAdapter() {
      this((List)null, 1, (DefaultConstructorMarker)null);
   }

   public BaseDelegateMultiAdapter(List<T> var1) {
      super(0, var1);
   }

   // $FF: synthetic method
   public BaseDelegateMultiAdapter(List var1, int var2, DefaultConstructorMarker var3) {
      if ((var2 & 1) != 0) {
         var1 = null;
      }

      this(var1);
   }

   protected int getDefItemViewType(int var1) {
      BaseMultiTypeDelegate var2 = this.getMultiTypeDelegate();
      if (var2 != null) {
         return var2.getItemType(this.getData(), var1);
      } else {
         throw new IllegalStateException("Please use setMultiTypeDelegate first!".toString());
      }
   }

   public final BaseMultiTypeDelegate<T> getMultiTypeDelegate() {
      return this.mMultiTypeDelegate;
   }

   protected VH onCreateDefViewHolder(ViewGroup var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "parent");
      BaseMultiTypeDelegate var3 = this.getMultiTypeDelegate();
      if (var3 != null) {
         return this.createBaseViewHolder(var1, var3.getLayoutId(var2));
      } else {
         throw new IllegalStateException("Please use setMultiTypeDelegate first!".toString());
      }
   }

   public final void setMultiTypeDelegate(BaseMultiTypeDelegate<T> var1) {
      Intrinsics.checkNotNullParameter(var1, "multiTypeDelegate");
      this.mMultiTypeDelegate = var1;
   }
}
