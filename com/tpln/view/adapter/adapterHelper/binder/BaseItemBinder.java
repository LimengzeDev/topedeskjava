package com.tpln.view.adapter.adapterHelper.binder;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tpln.view.adapter.adapterHelper.BaseBinderAdapter;
import com.tpln.view.adapter.adapterHelper.viewholder.BaseViewHolder;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0002*\u00020\u00032\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0014\u0010%\u001a\u00020&2\f\b\u0001\u0010'\u001a\u00020(\"\u00020\u0016J\u0014\u0010)\u001a\u00020&2\f\b\u0001\u0010'\u001a\u00020(\"\u00020\u0016J\u001d\u0010*\u001a\u00020&2\u0006\u0010+\u001a\u00028\u00012\u0006\u0010\u001e\u001a\u00028\u0000H&¢\u0006\u0002\u0010,J+\u0010*\u001a\u00020&2\u0006\u0010+\u001a\u00028\u00012\u0006\u0010\u001e\u001a\u00028\u00002\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00040.H\u0016¢\u0006\u0002\u0010/J\u0016\u00100\u001a\u0012\u0012\u0004\u0012\u00020\u00160\u0015j\b\u0012\u0004\u0012\u00020\u0016`\u0017J\u0016\u00101\u001a\u0012\u0012\u0004\u0012\u00020\u00160\u0015j\b\u0012\u0004\u0012\u00020\u0016`\u0017J-\u00102\u001a\u00020&2\u0006\u0010+\u001a\u00028\u00012\u0006\u00103\u001a\u0002042\u0006\u0010\u001e\u001a\u00028\u00002\u0006\u00105\u001a\u00020\u0016H\u0016¢\u0006\u0002\u00106J-\u00107\u001a\u0002082\u0006\u0010+\u001a\u00028\u00012\u0006\u00103\u001a\u0002042\u0006\u0010\u001e\u001a\u00028\u00002\u0006\u00105\u001a\u00020\u0016H\u0016¢\u0006\u0002\u00109J-\u0010:\u001a\u00020&2\u0006\u0010+\u001a\u00028\u00012\u0006\u00103\u001a\u0002042\u0006\u0010\u001e\u001a\u00028\u00002\u0006\u00105\u001a\u00020\u0016H\u0016¢\u0006\u0002\u00106J\u001d\u0010;\u001a\u00028\u00012\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u0016H&¢\u0006\u0002\u0010?J\u0015\u0010@\u001a\u0002082\u0006\u0010+\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010AJ-\u0010B\u001a\u0002082\u0006\u0010+\u001a\u00028\u00012\u0006\u00103\u001a\u0002042\u0006\u0010\u001e\u001a\u00028\u00002\u0006\u00105\u001a\u00020\u0016H\u0016¢\u0006\u0002\u00109J\u0015\u0010C\u001a\u00020&2\u0006\u0010+\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010DJ\u0015\u0010E\u001a\u00020&2\u0006\u0010+\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010DR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\tR+\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00160\u0015j\b\u0012\u0004\u0012\u00020\u0016`\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001c\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u000fR\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u001f8F¢\u0006\u0006\u001a\u0004\b \u0010!R+\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\u00160\u0015j\b\u0012\u0004\u0012\u00020\u0016`\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u001b\u001a\u0004\b#\u0010\u0019¨\u0006F"},
   d2 = {"Lcom/tpln/view/adapter/adapterHelper/binder/BaseItemBinder;", "T", "VH", "Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;", "", "()V", "_adapter", "Lcom/tpln/view/adapter/adapterHelper/BaseBinderAdapter;", "get_adapter$view_release", "()Lcom/tpln/view/adapter/adapterHelper/BaseBinderAdapter;", "set_adapter$view_release", "(Lcom/tpln/view/adapter/adapterHelper/BaseBinderAdapter;)V", "_context", "Landroid/content/Context;", "get_context$view_release", "()Landroid/content/Context;", "set_context$view_release", "(Landroid/content/Context;)V", "adapter", "getAdapter", "clickViewIds", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "getClickViewIds", "()Ljava/util/ArrayList;", "clickViewIds$delegate", "Lkotlin/Lazy;", "context", "getContext", "data", "", "getData", "()Ljava/util/List;", "longClickViewIds", "getLongClickViewIds", "longClickViewIds$delegate", "addChildClickViewIds", "", "ids", "", "addChildLongClickViewIds", "convert", "holder", "(Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;Ljava/lang/Object;)V", "payloads", "", "(Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;Ljava/lang/Object;Ljava/util/List;)V", "getChildClickViewIds", "getChildLongClickViewIds", "onChildClick", "view", "Landroid/view/View;", "position", "(Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;Landroid/view/View;Ljava/lang/Object;I)V", "onChildLongClick", "", "(Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;Landroid/view/View;Ljava/lang/Object;I)Z", "onClick", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "(Landroid/view/ViewGroup;I)Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;", "onFailedToRecycleView", "(Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;)Z", "onLongClick", "onViewAttachedToWindow", "(Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;)V", "onViewDetachedFromWindow", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public abstract class BaseItemBinder<T, VH extends BaseViewHolder> {
   private BaseBinderAdapter _adapter;
   private Context _context;
   private final Lazy clickViewIds$delegate;
   private final Lazy longClickViewIds$delegate;

   public BaseItemBinder() {
      this.clickViewIds$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0)null.INSTANCE);
      this.longClickViewIds$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0)null.INSTANCE);
   }

   private final ArrayList<Integer> getClickViewIds() {
      return (ArrayList)this.clickViewIds$delegate.getValue();
   }

   private final ArrayList<Integer> getLongClickViewIds() {
      return (ArrayList)this.longClickViewIds$delegate.getValue();
   }

   public final void addChildClickViewIds(int... var1) {
      Intrinsics.checkNotNullParameter(var1, "ids");
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         int var4 = var1[var2];
         this.getClickViewIds().add(var4);
      }

   }

   public final void addChildLongClickViewIds(int... var1) {
      Intrinsics.checkNotNullParameter(var1, "ids");
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         int var4 = var1[var2];
         this.getLongClickViewIds().add(var4);
      }

   }

   public abstract void convert(VH var1, T var2);

   public void convert(VH var1, T var2, List<? extends Object> var3) {
      Intrinsics.checkNotNullParameter(var1, "holder");
      Intrinsics.checkNotNullParameter(var3, "payloads");
   }

   public final BaseBinderAdapter getAdapter() {
      BaseBinderAdapter var1 = this._adapter;
      if (var1 != null) {
         Intrinsics.checkNotNull(var1);
         return var1;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("This ");
         var2.append(this);
         var2.append(" has not been attached to BaseBinderAdapter yet.\n                    You should not call the method before addItemBinder().");
         throw new IllegalStateException(var2.toString().toString());
      }
   }

   public final ArrayList<Integer> getChildClickViewIds() {
      return this.getClickViewIds();
   }

   public final ArrayList<Integer> getChildLongClickViewIds() {
      return this.getLongClickViewIds();
   }

   public final Context getContext() {
      Context var1 = this._context;
      if (var1 != null) {
         Intrinsics.checkNotNull(var1);
         return var1;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("This ");
         var2.append(this);
         var2.append(" has not been attached to BaseBinderAdapter yet.\n                    You should not call the method before onCreateViewHolder().");
         throw new IllegalStateException(var2.toString().toString());
      }
   }

   public final List<Object> getData() {
      return this.getAdapter().getData();
   }

   public final BaseBinderAdapter get_adapter$view_release() {
      return this._adapter;
   }

   public final Context get_context$view_release() {
      return this._context;
   }

   public void onChildClick(VH var1, View var2, T var3, int var4) {
      Intrinsics.checkNotNullParameter(var1, "holder");
      Intrinsics.checkNotNullParameter(var2, "view");
   }

   public boolean onChildLongClick(VH var1, View var2, T var3, int var4) {
      Intrinsics.checkNotNullParameter(var1, "holder");
      Intrinsics.checkNotNullParameter(var2, "view");
      return false;
   }

   public void onClick(VH var1, View var2, T var3, int var4) {
      Intrinsics.checkNotNullParameter(var1, "holder");
      Intrinsics.checkNotNullParameter(var2, "view");
   }

   public abstract VH onCreateViewHolder(ViewGroup var1, int var2);

   public boolean onFailedToRecycleView(VH var1) {
      Intrinsics.checkNotNullParameter(var1, "holder");
      return false;
   }

   public boolean onLongClick(VH var1, View var2, T var3, int var4) {
      Intrinsics.checkNotNullParameter(var1, "holder");
      Intrinsics.checkNotNullParameter(var2, "view");
      return false;
   }

   public void onViewAttachedToWindow(VH var1) {
      Intrinsics.checkNotNullParameter(var1, "holder");
   }

   public void onViewDetachedFromWindow(VH var1) {
      Intrinsics.checkNotNullParameter(var1, "holder");
   }

   public final void set_adapter$view_release(BaseBinderAdapter var1) {
      this._adapter = var1;
   }

   public final void set_context$view_release(Context var1) {
      this._context = var1;
   }
}
