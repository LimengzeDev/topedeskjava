package com.tpln.view.exts;

import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import com.tpln.view.adapter.SpaceItemDecoration;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u001a6\u0010\u0005\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0006\"\b\b\u0001\u0010\u0007*\u00020\b*\u00020\u00022\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u0002H\u0006\u0012\u0004\u0012\u0002H\u00070\n2\u0006\u0010\u000b\u001a\u00020\f¨\u0006\r"},
   d2 = {"addDecoration", "", "Landroidx/recyclerview/widget/RecyclerView;", "space", "", "bind", "T", "B", "Landroidx/databinding/ViewDataBinding;", "adapter", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "manager", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "view_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class RecyclerViewExtKt {
   public static final void addDecoration(RecyclerView var0, int var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      var0.addItemDecoration((RecyclerView.ItemDecoration)(new SpaceItemDecoration(var1, 0, 0, false, 14, (DefaultConstructorMarker)null)));
   }

   // $FF: synthetic method
   public static void addDecoration$default(RecyclerView var0, int var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = 20;
      }

      addDecoration(var0, var1);
   }

   public static final <T, B extends ViewDataBinding> void bind(RecyclerView var0, BaseRVSimpleAdapter<T, B> var1, RecyclerView.LayoutManager var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "adapter");
      Intrinsics.checkNotNullParameter(var2, "manager");
      var0.setAdapter((RecyclerView.Adapter)var1);
      var0.setLayoutManager(var2);
   }
}
