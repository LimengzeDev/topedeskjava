package com.tpln.view.doublescrolllist;

import android.content.Context;
import android.view.Window;
import android.view.WindowManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.core.utils.L;
import com.tpln.core.utils.gson.JsonUtil;
import com.tpln.view.R;
import com.tpln.view.databinding.DialogDoubleScrollListRootBinding;
import com.tpln.view.dialog.BaseDialog;
import com.tpln.view.exts.DialogKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

@Metadata(
   d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003By\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\b\u0012&\u0010\t\u001a\"\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\f\u0012\u0004\u0012\u00020\r0\n\u0012*\b\u0002\u0010\u000e\u001a$\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\f\u0012\u0004\u0012\u00020\r\u0018\u00010\n¢\u0006\u0002\u0010\u000fJ\b\u0010\"\u001a\u00020\rH\u0016J\b\u0010#\u001a\u00020\u000bH\u0016J\u0014\u0010$\u001a\b\u0012\u0004\u0012\u0002H\u00020%\"\u0004\b\u0002\u0010\u0002H\u0002J\u0010\u0010&\u001a\u00020\r2\u0006\u0010'\u001a\u00020\u0004H\u0017J\b\u0010(\u001a\u00020\rH\u0016J\u0018\u0010)\u001a\u00020\r2\u000e\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010,0+H\u0002J\u0010\u0010-\u001a\u00020\r2\u0006\u0010.\u001a\u00020\u0011H\u0016J\u0010\u0010/\u001a\u00020\r2\u0006\u00100\u001a\u00020\u000bH\u0016J\u0010\u00101\u001a\u00020\r2\u0006\u00100\u001a\u00020\u000bH\u0016R.\u0010\t\u001a\"\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\f\u0012\u0004\u0012\u00020\r0\nX\u0082\u0004¢\u0006\u0002\n\u0000R0\u0010\u000e\u001a$\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\f\u0012\u0004\u0012\u00020\r\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R'\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00138BX\u0082\u0084\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000R!\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00010\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0019\u001a\u0004\b\u001e\u0010\u001fR\u000e\u0010!\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000¨\u00062"},
   d2 = {"Lcom/tpln/view/doublescrolllist/DoubleScrollListDialog;", "T", "M", "Lcom/tpln/view/dialog/BaseDialog;", "Lcom/tpln/view/databinding/DialogDoubleScrollListRootBinding;", "context", "Landroid/content/Context;", "data", "Lcom/tpln/view/doublescrolllist/DoubleScrollListEntity;", "callback", "Lkotlin/Function3;", "", "Lcom/tpln/view/doublescrolllist/DoubleScrollListItemEntity;", "", "cancel", "(Landroid/content/Context;Lcom/tpln/view/doublescrolllist/DoubleScrollListEntity;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;)V", "isShowLog", "", "mLeftAdapter", "Lcom/tpln/view/doublescrolllist/DoubleScrollLeftAdapter;", "getMLeftAdapter$annotations", "()V", "getMLeftAdapter", "()Lcom/tpln/view/doublescrolllist/DoubleScrollLeftAdapter;", "mLeftAdapter$delegate", "Lkotlin/Lazy;", "mLeftRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "mRightAdapter", "Lcom/tpln/view/doublescrolllist/DoubleScrollRightAdapter;", "getMRightAdapter", "()Lcom/tpln/view/doublescrolllist/DoubleScrollRightAdapter;", "mRightAdapter$delegate", "mRightRecyclerView", "dismiss", "getLayoutId", "getRightList", "", "initView", "binding", "initWidthHeight", "log", "content", "Lkotlin/Function0;", "", "setLogEnable", "isOpen", "updateLeftPosition", "position", "updateRightPosition", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public class DoubleScrollListDialog<T, M> extends BaseDialog<DialogDoubleScrollListRootBinding> {
   private final Function3<Integer, Integer, DoubleScrollListItemEntity<M>, Unit> callback;
   private final Function3<Integer, Integer, DoubleScrollListItemEntity<M>, Unit> cancel;
   private final DoubleScrollListEntity<T, M> data;
   private boolean isShowLog;
   private final Lazy mLeftAdapter$delegate;
   private RecyclerView mLeftRecyclerView;
   private final Lazy mRightAdapter$delegate;
   private RecyclerView mRightRecyclerView;

   public DoubleScrollListDialog(Context var1, DoubleScrollListEntity<T, M> var2, Function3<? super Integer, ? super Integer, ? super DoubleScrollListItemEntity<M>, Unit> var3, Function3<? super Integer, ? super Integer, ? super DoubleScrollListItemEntity<M>, Unit> var4) {
      Intrinsics.checkNotNullParameter(var1, "context");
      Intrinsics.checkNotNullParameter(var3, "callback");
      super(var1, R.style.dialog_animation_style_bottom_to_top);
      this.data = var2;
      this.callback = var3;
      this.cancel = var4;
      this.mLeftAdapter$delegate = LazyKt.lazy((Function0)(new Function0<DoubleScrollLeftAdapter<T>>(var1, this) {
         final Context $context;
         final DoubleScrollListDialog<T, M> this$0;

         {
            this.$context = var1;
            this.this$0 = var2;
         }

         public final DoubleScrollLeftAdapter<T> invoke() {
            Context var3 = this.$context;
            DoubleScrollListEntity var1 = this.this$0.data;
            List var4;
            if (var1 != null) {
               List var2 = var1.getMLeftList();
               var4 = var2;
               if (var2 != null) {
                  return new DoubleScrollLeftAdapter(var3, var4, (Function2)(new Function2<Integer, T, Unit>(this.this$0) {
                     final DoubleScrollListDialog<T, M> this$0;

                     {
                        this.this$0 = var1;
                     }

                     public final void invoke(int var1, T var2) {
                        this.this$0.getMLeftAdapter().changePosition(var1);
                        this.this$0.log((Function0)(new Function0<String>(var2) {
                           final T $item;

                           {
                              this.$item = var1;
                           }

                           public final String invoke() {
                              StringBuilder var1 = new StringBuilder();
                              var1.append("左侧点击数据 = ");
                              var1.append(JsonUtil.INSTANCE.toJson(this.$item));
                              return var1.toString();
                           }
                        }));
                        this.this$0.getMRightAdapter().setData(this.this$0.getRightList());
                     }
                  }));
               }
            }

            var4 = (List)(new ArrayList());
            return new DoubleScrollLeftAdapter(var3, var4, (Function2)(new Function2<Integer, T, Unit>(this.this$0) {
               final DoubleScrollListDialog<T, M> this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(int var1, T var2) {
                  this.this$0.getMLeftAdapter().changePosition(var1);
                  this.this$0.log((Function0)(new Function0<String>(var2) {
                     final T $item;

                     {
                        this.$item = var1;
                     }

                     public final String invoke() {
                        StringBuilder var1 = new StringBuilder();
                        var1.append("左侧点击数据 = ");
                        var1.append(JsonUtil.INSTANCE.toJson(this.$item));
                        return var1.toString();
                     }
                  }));
                  this.this$0.getMRightAdapter().setData(this.this$0.getRightList());
               }
            }));
         }
      }));
      this.mRightAdapter$delegate = LazyKt.lazy((Function0)(new Function0<DoubleScrollRightAdapter<M>>(var1, this) {
         final Context $context;
         final DoubleScrollListDialog<T, M> this$0;

         {
            this.$context = var1;
            this.this$0 = var2;
         }

         public final DoubleScrollRightAdapter<M> invoke() {
            return new DoubleScrollRightAdapter(this.$context, this.this$0.getRightList(), (Function2)(new Function2<Integer, M, Unit>(this.this$0) {
               final DoubleScrollListDialog<T, M> this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(int var1, M var2) {
                  this.this$0.getMRightAdapter().changePosition(var1);
                  this.this$0.log((Function0)(new Function0<String>(var2) {
                     final M $item;

                     {
                        this.$item = var1;
                     }

                     public final String invoke() {
                        StringBuilder var1 = new StringBuilder();
                        var1.append("右侧点击数据 = ");
                        var1.append(JsonUtil.INSTANCE.toJson(this.$item));
                        return var1.toString();
                     }
                  }));
                  int var3 = this.this$0.getMRightAdapter().getPosition();
                  Function3 var4 = this.this$0.callback;
                  var1 = this.this$0.getMLeftAdapter().getPosition();
                  DoubleScrollListItemEntity var6;
                  if (this.this$0.getMRightAdapter().getItemCount() > var3 && var3 >= 0) {
                     var6 = (DoubleScrollListItemEntity)this.this$0.getMRightAdapter().getItem(var3);
                  } else {
                     var6 = null;
                     DoubleScrollListItemEntity var5 = (DoubleScrollListItemEntity)null;
                  }

                  var4.invoke(var1, var3, var6);
                  this.this$0.dismiss();
               }
            }));
         }
      }));
   }

   // $FF: synthetic method
   public DoubleScrollListDialog(Context var1, DoubleScrollListEntity var2, Function3 var3, Function3 var4, int var5, DefaultConstructorMarker var6) {
      if ((var5 & 2) != 0) {
         var2 = null;
      }

      if ((var5 & 8) != 0) {
         var4 = null;
      }

      this(var1, var2, var3, var4);
   }

   private final DoubleScrollLeftAdapter<T> getMLeftAdapter() {
      return (DoubleScrollLeftAdapter)this.mLeftAdapter$delegate.getValue();
   }

   // $FF: synthetic method
   private static void getMLeftAdapter$annotations() {
   }

   private final DoubleScrollRightAdapter<M> getMRightAdapter() {
      return (DoubleScrollRightAdapter)this.mRightAdapter$delegate.getValue();
   }

   private final <M> List<M> getRightList() {
      DoubleScrollListEntity var2 = this.data;
      Object var4 = null;
      HashMap var6;
      if (var2 != null) {
         var6 = var2.getMRightList();
      } else {
         var6 = null;
      }

      DoubleScrollListEntity var5 = this.data;
      String var3 = (String)var4;
      if (var5 != null) {
         List var10 = var5.getMLeftList();
         var3 = (String)var4;
         if (var10 != null) {
            Iterator var11 = ((Iterable)var10).iterator();

            Object var9;
            do {
               if (!var11.hasNext()) {
                  var9 = null;
                  break;
               }

               var9 = var11.next();
            } while(!((DoubleScrollListItemEntity)var9).isSelecting());

            DoubleScrollListItemEntity var12 = (DoubleScrollListItemEntity)var9;
            var3 = (String)var4;
            if (var12 != null) {
               var3 = var12.getShowContent();
            }
         }
      }

      boolean var1 = true;
      if (var6 == null || !((Map)var6).containsKey(var3)) {
         var1 = false;
      }

      List var8;
      if (var1) {
         Object var7 = ((Map)var6).get(var3);
         Objects.requireNonNull(var7, "null cannot be cast to non-null type kotlin.collections.MutableList<M of com.tpln.view.doublescrolllist.DoubleScrollListDialog.getRightList>");
         var8 = TypeIntrinsics.asMutableList(var7);
      } else {
         var8 = (List)(new ArrayList());
      }

      return var8;
   }

   private final void log(Function0<String> var1) {
      if (this.isShowLog) {
         L.dl("DoubleScrollListDialog", (String)var1.invoke());
      }

   }

   public void dismiss() {
      super.dismiss();
      int var1 = this.getMRightAdapter().getPosition();
      Function3 var4 = this.cancel;
      if (var4 != null) {
         int var2 = this.getMLeftAdapter().getPosition();
         DoubleScrollListItemEntity var3;
         if (this.getMRightAdapter().getItemCount() > var1 && var1 >= 0) {
            var3 = (DoubleScrollListItemEntity)this.getMRightAdapter().getItem(var1);
         } else {
            var3 = null;
            DoubleScrollListItemEntity var5 = (DoubleScrollListItemEntity)null;
         }

         var4.invoke(var2, var1, var3);
      }

   }

   public int getLayoutId() {
      return R.layout.dialog_double_scroll_list_root;
   }

   public void initView(DialogDoubleScrollListRootBinding var1) {
      Intrinsics.checkNotNullParameter(var1, "binding");
      RecyclerView var5 = var1.rvDialogDoubleScrollListRootLeft;
      Intrinsics.checkNotNullExpressionValue(var5, "binding.rvDialogDoubleScrollListRootLeft");
      this.mLeftRecyclerView = var5;
      RecyclerView var7 = var1.rvDialogDoubleScrollListRootRight;
      Intrinsics.checkNotNullExpressionValue(var7, "binding.rvDialogDoubleScrollListRootRight");
      this.mRightRecyclerView = var7;
      if (this.data != null) {
         RecyclerView var6 = this.mLeftRecyclerView;
         var5 = null;
         var7 = var6;
         if (var6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLeftRecyclerView");
            var7 = null;
         }

         var7.setLayoutManager((RecyclerView.LayoutManager)(new LinearLayoutManager(var7.getContext())));
         var7.setAdapter((RecyclerView.Adapter)this.getMLeftAdapter());
         int var2 = this.getMLeftAdapter().getPosition() - 2;
         byte var3 = 0;
         if (var2 < 0) {
            var2 = 0;
         }

         var7.scrollToPosition(((Number)var2).intValue());
         var7 = this.mRightRecyclerView;
         if (var7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRightRecyclerView");
            var7 = var5;
         }

         var7.setLayoutManager((RecyclerView.LayoutManager)(new LinearLayoutManager(var7.getContext())));
         var7.setAdapter((RecyclerView.Adapter)this.getMRightAdapter());
         int var4 = this.getMRightAdapter().getPosition() - 2;
         var2 = var3;
         if (var4 >= 0) {
            var2 = var4;
         }

         var7.scrollToPosition(((Number)var2).intValue());
      }

   }

   public void initWidthHeight() {
      DialogKt.setWidthHeight((BaseDialog)this, 1.0F, 0.45F);
      Window var1 = this.getWindow();
      WindowManager.LayoutParams var3;
      if (var1 != null) {
         var3 = var1.getAttributes();
      } else {
         var3 = null;
      }

      if (var3 != null) {
         var3.gravity = 80;
      }

      Window var2 = this.getWindow();
      if (var2 != null) {
         var2.setAttributes(var3);
      }

   }

   public void setLogEnable(boolean var1) {
      this.isShowLog = var1;
   }

   public void updateLeftPosition(int var1) {
      this.getMLeftAdapter().changePosition(var1);
   }

   public void updateRightPosition(int var1) {
      this.getMRightAdapter().changePosition(var1);
   }
}
