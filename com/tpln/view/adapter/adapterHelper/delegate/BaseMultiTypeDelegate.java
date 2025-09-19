package com.tpln.view.adapter.adapterHelper.delegate;

import android.util.SparseIntArray;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u001e\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\u000bJ\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\f\b\u0001\u0010\u000e\u001a\u00020\u000f\"\u00020\u000bJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0007H\u0002J\u001e\u0010\u0013\u001a\u00020\u000b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00152\u0006\u0010\u0016\u001a\u00020\u000bH&J\u000e\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000bJ\u001a\u0010\u0019\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\u000bH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"},
   d2 = {"Lcom/tpln/view/adapter/adapterHelper/delegate/BaseMultiTypeDelegate;", "T", "", "layouts", "Landroid/util/SparseIntArray;", "(Landroid/util/SparseIntArray;)V", "autoMode", "", "selfMode", "addItemType", "type", "", "layoutResId", "addItemTypeAutoIncrease", "layoutResIds", "", "checkMode", "", "mode", "getItemType", "data", "", "position", "getLayoutId", "viewType", "registerItemType", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public abstract class BaseMultiTypeDelegate<T> {
   private boolean autoMode;
   private SparseIntArray layouts;
   private boolean selfMode;

   public BaseMultiTypeDelegate() {
      this((SparseIntArray)null, 1, (DefaultConstructorMarker)null);
   }

   public BaseMultiTypeDelegate(SparseIntArray var1) {
      Intrinsics.checkNotNullParameter(var1, "layouts");
      super();
      this.layouts = var1;
   }

   // $FF: synthetic method
   public BaseMultiTypeDelegate(SparseIntArray var1, int var2, DefaultConstructorMarker var3) {
      if ((var2 & 1) != 0) {
         var1 = new SparseIntArray();
      }

      this(var1);
   }

   private final void checkMode(boolean var1) {
      if (!(var1 ^ true)) {
         throw new IllegalArgumentException("Don't mess two register mode".toString());
      }
   }

   private final void registerItemType(int var1, int var2) {
      this.layouts.put(var1, var2);
   }

   public final BaseMultiTypeDelegate<T> addItemType(int var1, int var2) {
      this.selfMode = true;
      this.checkMode(this.autoMode);
      this.registerItemType(var1, var2);
      return this;
   }

   public final BaseMultiTypeDelegate<T> addItemTypeAutoIncrease(int... var1) {
      Intrinsics.checkNotNullParameter(var1, "layoutResIds");
      this.autoMode = true;
      this.checkMode(this.selfMode);
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         this.registerItemType(var2, var1[var2]);
      }

      return this;
   }

   public abstract int getItemType(List<? extends T> var1, int var2);

   public final int getLayoutId(int var1) {
      int var3 = this.layouts.get(var1);
      boolean var2;
      if (var3 != 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2) {
         return var3;
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("ViewType: ");
         var4.append(var1);
         var4.append(" found layoutResId，please use registerItemType() first!");
         throw new IllegalArgumentException(var4.toString().toString());
      }
   }
}
