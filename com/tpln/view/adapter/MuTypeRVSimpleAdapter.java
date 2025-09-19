package com.tpln.view.adapter;

import android.view.ViewGroup;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.view.common.MuItemType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u0000*\n\b\u0000\u0010\u0001 \u0000*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00042\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u00060\u0005B\u0017\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u0014\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\bJ%\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00028\u00012\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u0013H&¢\u0006\u0002\u0010\u0014J\u001e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00010\u00062\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0018H&J\b\u0010\u0019\u001a\u00020\u0013H\u0016J\u0010\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u001e\u0010\u001b\u001a\u00020\r2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00010\u00062\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u001e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00010\u00062\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u0013H\u0016J\u0013\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00028\u0000¢\u0006\u0002\u0010\u001fJ\u0014\u0010 \u001a\u00020\r2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\bR\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bX\u0088\u0004¢\u0006\u0002\n\u0000¨\u0006!"},
   d2 = {"Lcom/tpln/view/adapter/MuTypeRVSimpleAdapter;", "T", "Lcom/tpln/view/common/MuItemType;", "B", "Landroidx/databinding/ViewDataBinding;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tpln/view/adapter/RVHolder;", "mDataList", "", "(Ljava/util/List;)V", "mAllList", "", "addMoreData", "", "dataList", "bindOtherViewIfNeed", "binding", "t", "position", "", "(Landroidx/databinding/ViewDataBinding;Lcom/tpln/view/common/MuItemType;I)V", "createYourHolder", "viewType", "parent", "Landroid/view/ViewGroup;", "getItemCount", "getItemViewType", "onBindViewHolder", "holder", "onCreateViewHolder", "removeData", "(Lcom/tpln/view/common/MuItemType;)V", "setData", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public abstract class MuTypeRVSimpleAdapter<T extends MuItemType, B extends ViewDataBinding> extends RecyclerView.Adapter<RVHolder<B>> {
   private final List<T> mAllList;

   public MuTypeRVSimpleAdapter() {
      this((List)null, 1, (DefaultConstructorMarker)null);
   }

   public MuTypeRVSimpleAdapter(List<? extends T> var1) {
      List var3 = (List)(new ArrayList());
      this.mAllList = var3;
      Collection var4 = (Collection)var1;
      boolean var2;
      if (var4 != null && !var4.isEmpty()) {
         var2 = false;
      } else {
         var2 = true;
      }

      if (!var2) {
         var3.addAll(var4);
      }

   }

   // $FF: synthetic method
   public MuTypeRVSimpleAdapter(List var1, int var2, DefaultConstructorMarker var3) {
      if ((var2 & 1) != 0) {
         var1 = null;
      }

      this(var1);
   }

   public final void addMoreData(List<? extends T> var1) {
      Intrinsics.checkNotNullParameter(var1, "dataList");
      this.mAllList.addAll((Collection)var1);
      this.notifyDataSetChanged();
   }

   public abstract void bindOtherViewIfNeed(B var1, T var2, int var3);

   public abstract RVHolder<B> createYourHolder(int var1, ViewGroup var2);

   public int getItemCount() {
      return this.mAllList.size();
   }

   public int getItemViewType(int var1) {
      return ((MuItemType)this.mAllList.get(var1)).getItemType();
   }

   public void onBindViewHolder(RVHolder<B> var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "holder");
      this.bindOtherViewIfNeed(var1.getBinding(), (MuItemType)this.mAllList.get(var2), var2);
   }

   public RVHolder<B> onCreateViewHolder(ViewGroup var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "parent");
      return this.createYourHolder(var2, var1);
   }

   public final void removeData(T var1) {
      Intrinsics.checkNotNullParameter(var1, "t");
      this.mAllList.remove(var1);
      this.notifyDataSetChanged();
   }

   public final void setData(List<? extends T> var1) {
      Intrinsics.checkNotNullParameter(var1, "mDataList");
      this.mAllList.clear();
      this.mAllList.addAll((Collection)var1);
      this.notifyDataSetChanged();
   }
}
