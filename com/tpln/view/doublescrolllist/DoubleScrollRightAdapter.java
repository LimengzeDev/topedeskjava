package com.tpln.view.doublescrolllist;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.exts.ViewKt;
import com.tpln.view.BR;
import com.tpln.view.R;
import com.tpln.view.databinding.ItemDoubleScrollListRightBinding;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u0002BA\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\b\u0012\u001e\b\u0002\u0010\t\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\f\u0018\u00010\n¢\u0006\u0002\u0010\rJ&\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0011\u001a\u00020\u000bH\u0016J\u0018\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u000bH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\t\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\f\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"},
   d2 = {"Lcom/tpln/view/doublescrolllist/DoubleScrollRightAdapter;", "T", "Lcom/tpln/view/doublescrolllist/DoubleScrollBaseAdapter;", "Lcom/tpln/view/doublescrolllist/DoubleScrollListItemEntity;", "Lcom/tpln/view/databinding/ItemDoubleScrollListRightBinding;", "context", "Landroid/content/Context;", "mDataList", "", "itemClick", "Lkotlin/Function2;", "", "", "(Landroid/content/Context;Ljava/util/List;Lkotlin/jvm/functions/Function2;)V", "bindOtherViewIfNeed", "binding", "t", "position", "changePositionState", "isEnable", "", "syncCurrentPosition", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class DoubleScrollRightAdapter<T> extends DoubleScrollBaseAdapter<DoubleScrollListItemEntity<T>, ItemDoubleScrollListRightBinding> {
   private final Context context;
   private final Function2<Integer, T, Unit> itemClick;

   public DoubleScrollRightAdapter(Context var1, List<DoubleScrollListItemEntity<T>> var2, Function2<? super Integer, ? super T, Unit> var3) {
      Intrinsics.checkNotNullParameter(var1, "context");
      Intrinsics.checkNotNullParameter(var2, "mDataList");
      super(var1, var2, R.layout.item_double_scroll_list_right, BR.itemDoubleScrollListLeft, (Function2)null, 16, (DefaultConstructorMarker)null);
      this.context = var1;
      this.itemClick = var3;
   }

   // $FF: synthetic method
   public DoubleScrollRightAdapter(Context var1, List var2, Function2 var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 4) != 0) {
         var3 = null;
      }

      this(var1, var2, var3);
   }

   public void bindOtherViewIfNeed(ItemDoubleScrollListRightBinding var1, DoubleScrollListItemEntity<T> var2, int var3) {
      Intrinsics.checkNotNullParameter(var1, "binding");
      Intrinsics.checkNotNullParameter(var2, "t");
      super.bindOtherViewIfNeed((ViewDataBinding)var1, var2, var3);
      var1.tvItemDoubleScrollListRight.setText((CharSequence)var2.getShowContent());
      ViewKt.clickDelay$default((View)var1.llItemDoubleScrollListRight, (Function1)(new Function1<LinearLayout, Unit>(var2, this, var3) {
         final int $position;
         final DoubleScrollListItemEntity<T> $t;
         final DoubleScrollRightAdapter<T> this$0;

         {
            this.$t = var1;
            this.this$0 = var2;
            this.$position = var3;
         }

         public final void invoke(LinearLayout var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            if (this.$t.isLocking()) {
               UIExtsKt.toast$default(this.this$0.context, R.string.please_unlocking, 0, 2, (Object)null);
            } else {
               Function2 var2 = this.this$0.itemClick;
               if (var2 != null) {
                  var2.invoke(this.$position, this.$t.getData());
               }
            }

         }
      }), 0, 0, false, 14, (Object)null);
   }

   public void changePositionState(int var1, boolean var2) {
      if (var1 >= 0 && var1 < this.getMAllList().size()) {
         ((DoubleScrollListItemEntity)this.getMAllList().get(var1)).setSelecting(var2);
      }

   }

   public int syncCurrentPosition() {
      Iterator var3 = ((Iterable)this.getData()).iterator();
      int var2 = 0;

      for(int var1 = 0; var3.hasNext(); ++var1) {
         Object var4 = var3.next();
         if (var1 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         if (((DoubleScrollListItemEntity)var4).isSelecting()) {
            var2 = var1;
         }
      }

      return var2;
   }
}
