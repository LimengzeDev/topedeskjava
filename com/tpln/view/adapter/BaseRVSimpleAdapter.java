package com.tpln.view.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.core.R.string;
import com.tpln.core.exts.ViewKt;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0002*\u00020\u00032\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00050\u00042\b\u0012\u0004\u0012\u0002H\u00010\u0006BM\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u001c\b\u0002\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f¢\u0006\u0002\u0010\u0011J\u0016\u0010\u001d\u001a\u00020\u00102\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016J!\u0010\u001f\u001a\u00020\u00102\u0012\u0010 \u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000!\"\u00028\u0000H\u0016¢\u0006\u0002\u0010\"J%\u0010#\u001a\u00020\u00102\u0006\u0010$\u001a\u00028\u00012\u0006\u0010%\u001a\u00028\u00002\u0006\u0010&\u001a\u00020\fH\u0016¢\u0006\u0002\u0010'J\f\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018J\u0015\u0010)\u001a\u00028\u00002\u0006\u0010*\u001a\u00020\fH\u0016¢\u0006\u0002\u0010+J\b\u0010,\u001a\u00020\fH\u0016J\b\u0010-\u001a\u00020\fH\u0016J\u001e\u0010.\u001a\u00020\u00102\f\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00010\u00052\u0006\u0010&\u001a\u00020\fH\u0016J\u001e\u00100\u001a\b\u0012\u0004\u0012\u00028\u00010\u00052\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\fH\u0016J\u0015\u00104\u001a\u00020\u00102\u0006\u0010%\u001a\u00028\u0000H\u0016¢\u0006\u0002\u00105J\u0018\u00106\u001a\u00020\u00102\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\nH\u0016R\u001a\u0010\u0012\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00067"},
   d2 = {"Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "T", "B", "Landroidx/databinding/ViewDataBinding;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tpln/view/adapter/RVHolder;", "Lcom/tpln/view/adapter/IPageAdapter;", "mContext", "Landroid/content/Context;", "mDataList", "", "mLayoutId", "", "mVariableId", "itemClick", "Lkotlin/Function2;", "", "(Landroid/content/Context;Ljava/util/List;IILkotlin/jvm/functions/Function2;)V", "indexTemp", "getIndexTemp", "()I", "setIndexTemp", "(I)V", "mAllList", "Ljava/util/concurrent/CopyOnWriteArrayList;", "getMAllList", "()Ljava/util/concurrent/CopyOnWriteArrayList;", "setMAllList", "(Ljava/util/concurrent/CopyOnWriteArrayList;)V", "addMoreData", "dataList", "addMoreItem", "data", "", "([Ljava/lang/Object;)V", "bindOtherViewIfNeed", "binding", "t", "position", "(Landroidx/databinding/ViewDataBinding;Ljava/lang/Object;I)V", "getData", "getItem", "index", "(I)Ljava/lang/Object;", "getItemClickTips", "getItemCount", "onBindViewHolder", "holder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "removeData", "(Ljava/lang/Object;)V", "setData", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public class BaseRVSimpleAdapter<T, B extends ViewDataBinding> extends RecyclerView.Adapter<RVHolder<B>> implements IPageAdapter<T> {
   private int indexTemp;
   private final Function2<Integer, T, Unit> itemClick;
   private CopyOnWriteArrayList<T> mAllList;
   private final Context mContext;
   private final int mLayoutId;
   private final int mVariableId;

   public BaseRVSimpleAdapter(Context var1, List<? extends T> var2, int var3, int var4, Function2<? super Integer, ? super T, Unit> var5) {
      Intrinsics.checkNotNullParameter(var1, "mContext");
      super();
      this.mContext = var1;
      this.mLayoutId = var3;
      this.mVariableId = var4;
      this.itemClick = var5;
      this.mAllList = new CopyOnWriteArrayList();
      Collection var6 = (Collection)var2;
      boolean var7;
      if (var6 != null && !var6.isEmpty()) {
         var7 = false;
      } else {
         var7 = true;
      }

      if (!var7) {
         this.mAllList.addAll(var6);
      }

   }

   // $FF: synthetic method
   public BaseRVSimpleAdapter(Context var1, List var2, int var3, int var4, Function2 var5, int var6, DefaultConstructorMarker var7) {
      if ((var6 & 2) != 0) {
         var2 = null;
      }

      if ((var6 & 16) != 0) {
         var5 = null;
      }

      this(var1, var2, var3, var4, var5);
   }

   public void addMoreData(List<? extends T> var1) {
      Intrinsics.checkNotNullParameter(var1, "dataList");
      Collection var2 = (Collection)var1;
      if (!var2.isEmpty()) {
         this.mAllList.addAll(var2);
         this.notifyDataSetChanged();
      }

   }

   public void addMoreItem(T... var1) {
      Intrinsics.checkNotNullParameter(var1, "data");
      int var2 = this.mAllList.size();
      CollectionsKt.addAll((Collection)this.mAllList, var1);
      this.notifyItemInserted(var2);
   }

   public void bindOtherViewIfNeed(B var1, T var2, int var3) {
      Intrinsics.checkNotNullParameter(var1, "binding");
   }

   public final CopyOnWriteArrayList<T> getData() {
      return this.mAllList;
   }

   public final int getIndexTemp() {
      return this.indexTemp;
   }

   public T getItem(int var1) {
      this.indexTemp = var1;
      if (var1 >= this.mAllList.size()) {
         this.indexTemp = this.mAllList.size() - 1;
      }

      return this.mAllList.get(this.indexTemp);
   }

   public int getItemClickTips() {
      return string.please_wait_moment;
   }

   public int getItemCount() {
      return this.mAllList.size();
   }

   public final CopyOnWriteArrayList<T> getMAllList() {
      return this.mAllList;
   }

   public void onBindViewHolder(RVHolder<B> var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "holder");
      var1.getBinding().setVariable(this.mVariableId, this.getItem(var2));
      var1.getBinding().executePendingBindings();
      var1.itemView.setTag(var2);
      if (this.itemClick != null) {
         ViewKt.clickDelay$default(var1.itemView, (Function1)(new Function1<View, Unit>(this) {
            final BaseRVSimpleAdapter<T, B> this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke(View var1) {
               Intrinsics.checkNotNullParameter(var1, "it");
               Object var3 = var1.getTag();
               Objects.requireNonNull(var3, "null cannot be cast to non-null type kotlin.Int");
               int var2 = (Integer)var3;
               if (var2 < this.this$0.getMAllList().size()) {
                  this.this$0.itemClick.invoke(var2, this.this$0.getItem(var2));
               }

            }
         }), 1000, this.getItemClickTips(), false, 8, (Object)null);
      }

      this.bindOtherViewIfNeed(var1.getBinding(), this.getItem(var2), var2);
   }

   public RVHolder<B> onCreateViewHolder(ViewGroup var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "parent");
      ViewDataBinding var4 = DataBindingUtil.inflate(LayoutInflater.from(this.mContext), this.mLayoutId, var1, false);
      Intrinsics.checkNotNullExpressionValue(var4, "inflate(LayoutInflater.f…mLayoutId, parent, false)");
      View var3 = var4.getRoot();
      Intrinsics.checkNotNullExpressionValue(var3, "binding.root");
      RVHolder var5 = new RVHolder(var3);
      var5.setBinding(var4);
      return var5;
   }

   public void removeData(T var1) {
      this.mAllList.remove(var1);
      this.notifyDataSetChanged();
   }

   public void setData(List<? extends T> var1) {
      if (var1 != null) {
         this.mAllList = new CopyOnWriteArrayList((Collection)var1);
         this.notifyDataSetChanged();
      }

   }

   public final void setIndexTemp(int var1) {
      this.indexTemp = var1;
   }

   public final void setMAllList(CopyOnWriteArrayList<T> var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.mAllList = var1;
   }
}
