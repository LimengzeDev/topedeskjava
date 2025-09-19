package com.tpln.view.doublescrolllist;

import android.content.Context;
import androidx.databinding.ViewDataBinding;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0002*\u00020\u00032\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0004BM\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u001c\b\u0002\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\nH\u0017J\u001a\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\n2\b\b\u0002\u0010\u0014\u001a\u00020\u0015H&J\b\u0010\u0016\u001a\u00020\nH\u0016J\u0018\u0010\u0017\u001a\u00020\u000e2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0018H\u0016J\b\u0010\u0019\u001a\u00020\nH&R\u000e\u0010\u0010\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"},
   d2 = {"Lcom/tpln/view/doublescrolllist/DoubleScrollBaseAdapter;", "T", "B", "Landroidx/databinding/ViewDataBinding;", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "mContext", "Landroid/content/Context;", "mDataList", "", "mLayoutId", "", "mVariableId", "itemClick", "Lkotlin/Function2;", "", "(Landroid/content/Context;Ljava/util/List;IILkotlin/jvm/functions/Function2;)V", "currentPosition", "changePosition", "position", "changePositionState", "isEnable", "", "getPosition", "setData", "", "syncCurrentPosition", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public abstract class DoubleScrollBaseAdapter<T, B extends ViewDataBinding> extends BaseRVSimpleAdapter<T, B> {
   private int currentPosition;

   public DoubleScrollBaseAdapter(Context var1, List<T> var2, int var3, int var4, Function2<? super Integer, ? super T, Unit> var5) {
      Intrinsics.checkNotNullParameter(var1, "mContext");
      super(var1, var2, var3, var4, var5);
      this.currentPosition = this.syncCurrentPosition();
   }

   // $FF: synthetic method
   public DoubleScrollBaseAdapter(Context var1, List var2, int var3, int var4, Function2 var5, int var6, DefaultConstructorMarker var7) {
      if ((var6 & 2) != 0) {
         var2 = null;
      }

      if ((var6 & 16) != 0) {
         var5 = null;
      }

      this(var1, var2, var3, var4, var5);
   }

   // $FF: synthetic method
   public static void changePositionState$default(DoubleScrollBaseAdapter var0, int var1, boolean var2, int var3, Object var4) {
      if (var4 == null) {
         if ((var3 & 2) != 0) {
            var2 = false;
         }

         var0.changePositionState(var1, var2);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: changePositionState");
      }
   }

   public void changePosition(int var1) {
      changePositionState$default(this, this.currentPosition, false, 2, (Object)null);
      this.currentPosition = var1;
      this.changePositionState(var1, true);
      this.notifyDataSetChanged();
   }

   public abstract void changePositionState(int var1, boolean var2);

   public int getPosition() {
      int var1;
      if (this.currentPosition < this.getMAllList().size()) {
         var1 = this.currentPosition;
         if (var1 >= 0) {
            return var1;
         }
      }

      var1 = 0;
      return var1;
   }

   public void setData(List<? extends T> var1) {
      super.setData(var1);
      this.currentPosition = -1;
   }

   public abstract int syncCurrentPosition();
}
