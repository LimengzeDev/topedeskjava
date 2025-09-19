package com.tpln.view.binding;

import androidx.databinding.BindingAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u001a&\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u0002H\u0002\u0018\u00010\u0006H\u0007\u001a&\u0010\u0007\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u0002H\u0002\u0018\u00010\bH\u0007\u001a&\u0010\t\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u0002H\u0002\u0018\u00010\bH\u0007¨\u0006\n"},
   d2 = {"bindAdapterList", "", "T", "view", "Landroidx/recyclerview/widget/RecyclerView;", "list", "", "bindAdapterMoreList", "", "bindDefaultAdapterList", "view_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class RecyclerViewBindingKt {
   @BindingAdapter({"adapterList"})
   public static final <T> void bindAdapterList(RecyclerView var0, List<T> var1) {
      Intrinsics.checkNotNullParameter(var0, "view");
      Collection var3 = (Collection)var1;
      boolean var2;
      if (var3 != null && !var3.isEmpty()) {
         var2 = false;
      } else {
         var2 = true;
      }

      if (!var2) {
         RecyclerView.Adapter var4 = var0.getAdapter();
         BaseRVSimpleAdapter var5;
         if (var4 instanceof BaseRVSimpleAdapter) {
            var5 = (BaseRVSimpleAdapter)var4;
         } else {
            var5 = null;
         }

         if (var5 != null) {
            var5.setData(var1);
         }
      }

   }

   @BindingAdapter({"adapterMoreList"})
   public static final <T> void bindAdapterMoreList(RecyclerView var0, List<? extends T> var1) {
      Intrinsics.checkNotNullParameter(var0, "view");
      Collection var3 = (Collection)var1;
      boolean var2;
      if (var3 != null && !var3.isEmpty()) {
         var2 = false;
      } else {
         var2 = true;
      }

      if (!var2) {
         RecyclerView.Adapter var4 = var0.getAdapter();
         BaseRVSimpleAdapter var5;
         if (var4 instanceof BaseRVSimpleAdapter) {
            var5 = (BaseRVSimpleAdapter)var4;
         } else {
            var5 = null;
         }

         if (var5 != null) {
            var5.addMoreData(var1);
         }
      }

   }

   @BindingAdapter({"adapterDefaultList"})
   public static final <T> void bindDefaultAdapterList(RecyclerView var0, List<? extends T> var1) {
      Intrinsics.checkNotNullParameter(var0, "view");
      Collection var3 = (Collection)var1;
      boolean var2;
      if (var3 != null && !var3.isEmpty()) {
         var2 = false;
      } else {
         var2 = true;
      }

      if (!var2) {
         RecyclerView.Adapter var4 = var0.getAdapter();
         BaseRVSimpleAdapter var5;
         if (var4 instanceof BaseRVSimpleAdapter) {
            var5 = (BaseRVSimpleAdapter)var4;
         } else {
            var5 = null;
         }

         if (var5 != null) {
            var5.setData(var1);
         }
      }

   }
}
