package com.tpln.view.adapter.adapterHelper.provider;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tpln.view.adapter.adapterHelper.BaseProviderMultiAdapter;
import com.tpln.view.adapter.adapterHelper.util.AdapterUtilsKt;
import com.tpln.view.adapter.adapterHelper.viewholder.BaseViewHolder;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0014\u0010\u001d\u001a\u00020\u001e2\f\b\u0001\u0010\u001f\u001a\u00020 \"\u00020\u0006J\u0014\u0010!\u001a\u00020\u001e2\f\b\u0001\u0010\u001f\u001a\u00020 \"\u00020\u0006J\u001d\u0010\"\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00028\u0000H&¢\u0006\u0002\u0010&J+\u0010\"\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00028\u00002\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00020(H\u0016¢\u0006\u0002\u0010)J\u0010\u0010*\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001cH\u0016J\u0016\u0010+\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007J\u0016\u0010,\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007J-\u0010-\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020$2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00028\u00002\u0006\u00101\u001a\u00020\u0006H\u0016¢\u0006\u0002\u00102J-\u00103\u001a\u0002042\u0006\u0010#\u001a\u00020$2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00028\u00002\u0006\u00101\u001a\u00020\u0006H\u0016¢\u0006\u0002\u00105J-\u00106\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020$2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00028\u00002\u0006\u00101\u001a\u00020\u0006H\u0016¢\u0006\u0002\u00102J\u0018\u00107\u001a\u00020$2\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020\u0006H\u0016J-\u0010;\u001a\u0002042\u0006\u0010#\u001a\u00020$2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00028\u00002\u0006\u00101\u001a\u00020\u0006H\u0016¢\u0006\u0002\u00105J\u0010\u0010<\u001a\u00020\u001e2\u0006\u0010=\u001a\u00020$H\u0016J\u0010\u0010>\u001a\u00020\u001e2\u0006\u0010=\u001a\u00020$H\u0016J\u0018\u0010?\u001a\u00020\u001e2\u0006\u0010@\u001a\u00020$2\u0006\u0010:\u001a\u00020\u0006H\u0016J\u001b\u0010A\u001a\u00020\u001e2\f\u0010B\u001a\b\u0012\u0004\u0012\u00028\u00000\u001cH\u0000¢\u0006\u0002\bCR+\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0012\u001a\u00020\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00068gX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014R+\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u000b\u001a\u0004\b\u0018\u0010\tR\u001c\u0010\u001a\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001c\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006D"},
   d2 = {"Lcom/tpln/view/adapter/adapterHelper/provider/BaseItemProvider;", "T", "", "()V", "clickViewIds", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "getClickViewIds", "()Ljava/util/ArrayList;", "clickViewIds$delegate", "Lkotlin/Lazy;", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "itemViewType", "getItemViewType", "()I", "layoutId", "getLayoutId", "longClickViewIds", "getLongClickViewIds", "longClickViewIds$delegate", "weakAdapter", "Ljava/lang/ref/WeakReference;", "Lcom/tpln/view/adapter/adapterHelper/BaseProviderMultiAdapter;", "addChildClickViewIds", "", "ids", "", "addChildLongClickViewIds", "convert", "helper", "Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;", "item", "(Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;Ljava/lang/Object;)V", "payloads", "", "(Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;Ljava/lang/Object;Ljava/util/List;)V", "getAdapter", "getChildClickViewIds", "getChildLongClickViewIds", "onChildClick", "view", "Landroid/view/View;", "data", "position", "(Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;Landroid/view/View;Ljava/lang/Object;I)V", "onChildLongClick", "", "(Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;Landroid/view/View;Ljava/lang/Object;I)Z", "onClick", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onLongClick", "onViewAttachedToWindow", "holder", "onViewDetachedFromWindow", "onViewHolderCreated", "viewHolder", "setAdapter", "adapter", "setAdapter$view_release", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public abstract class BaseItemProvider<T> {
   private final Lazy clickViewIds$delegate;
   public Context context;
   private final Lazy longClickViewIds$delegate;
   private WeakReference<BaseProviderMultiAdapter<T>> weakAdapter;

   public BaseItemProvider() {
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

   public abstract void convert(BaseViewHolder var1, T var2);

   public void convert(BaseViewHolder var1, T var2, List<? extends Object> var3) {
      Intrinsics.checkNotNullParameter(var1, "helper");
      Intrinsics.checkNotNullParameter(var3, "payloads");
   }

   public BaseProviderMultiAdapter<T> getAdapter() {
      WeakReference var1 = this.weakAdapter;
      BaseProviderMultiAdapter var2;
      if (var1 != null) {
         var2 = (BaseProviderMultiAdapter)var1.get();
      } else {
         var2 = null;
      }

      return var2;
   }

   public final ArrayList<Integer> getChildClickViewIds() {
      return this.getClickViewIds();
   }

   public final ArrayList<Integer> getChildLongClickViewIds() {
      return this.getLongClickViewIds();
   }

   public final Context getContext() {
      Context var1 = this.context;
      if (var1 != null) {
         return var1;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("context");
         return null;
      }
   }

   public abstract int getItemViewType();

   public abstract int getLayoutId();

   public void onChildClick(BaseViewHolder var1, View var2, T var3, int var4) {
      Intrinsics.checkNotNullParameter(var1, "helper");
      Intrinsics.checkNotNullParameter(var2, "view");
   }

   public boolean onChildLongClick(BaseViewHolder var1, View var2, T var3, int var4) {
      Intrinsics.checkNotNullParameter(var1, "helper");
      Intrinsics.checkNotNullParameter(var2, "view");
      return false;
   }

   public void onClick(BaseViewHolder var1, View var2, T var3, int var4) {
      Intrinsics.checkNotNullParameter(var1, "helper");
      Intrinsics.checkNotNullParameter(var2, "view");
   }

   public BaseViewHolder onCreateViewHolder(ViewGroup var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "parent");
      return new BaseViewHolder(AdapterUtilsKt.getItemView(var1, this.getLayoutId()));
   }

   public boolean onLongClick(BaseViewHolder var1, View var2, T var3, int var4) {
      Intrinsics.checkNotNullParameter(var1, "helper");
      Intrinsics.checkNotNullParameter(var2, "view");
      return false;
   }

   public void onViewAttachedToWindow(BaseViewHolder var1) {
      Intrinsics.checkNotNullParameter(var1, "holder");
   }

   public void onViewDetachedFromWindow(BaseViewHolder var1) {
      Intrinsics.checkNotNullParameter(var1, "holder");
   }

   public void onViewHolderCreated(BaseViewHolder var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "viewHolder");
   }

   public final void setAdapter$view_release(BaseProviderMultiAdapter<T> var1) {
      Intrinsics.checkNotNullParameter(var1, "adapter");
      this.weakAdapter = new WeakReference(var1);
   }

   public final void setContext(Context var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.context = var1;
   }
}
