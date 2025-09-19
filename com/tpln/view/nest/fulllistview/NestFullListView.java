package com.tpln.view.nest.fulllistview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.core.exts.UtilExtsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\"B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0011H\u0002J\u0010\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\u0016\u0010\u001c\u001a\u00020\u00192\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000eJ\u0016\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0011J\u0016\u0010\u001f\u001a\u00020\u00192\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0015J\b\u0010!\u001a\u00020\u0019H\u0002R\u0014\u0010\n\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"},
   d2 = {"Lcom/tpln/view/nest/fulllistview/NestFullListView;", "T", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "footerCount", "getFooterCount", "()I", "mAdapter", "Lcom/tpln/view/nest/fulllistview/NestFullListViewAdapter;", "mFooterViews", "", "Landroid/view/View;", "mInflater", "Landroid/view/LayoutInflater;", "mOnItemClickListener", "Lcom/tpln/view/nest/fulllistview/NestFullListView$OnItemClickListener;", "mVHCaches", "Lcom/tpln/view/nest/fulllistview/NestFullViewHolder;", "addFooterView", "", "footer", "init", "setAdapter", "setFooterView", "pos", "setOnItemClickListener", "listener", "updateUI", "OnItemClickListener", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class NestFullListView<T> extends LinearLayout {
   public Map<Integer, View> _$_findViewCache;
   private NestFullListViewAdapter<T> mAdapter;
   private List<View> mFooterViews;
   private LayoutInflater mInflater;
   private OnItemClickListener<T> mOnItemClickListener;
   private List<NestFullViewHolder> mVHCaches;

   public NestFullListView(Context var1) {
      Intrinsics.checkNotNullParameter(var1, "context");
      this(var1, (AttributeSet)null, 0, 6, (DefaultConstructorMarker)null);
   }

   public NestFullListView(Context var1, AttributeSet var2) {
      Intrinsics.checkNotNullParameter(var1, "context");
      this(var1, var2, 0, 4, (DefaultConstructorMarker)null);
   }

   public NestFullListView(Context var1, AttributeSet var2, int var3) {
      Intrinsics.checkNotNullParameter(var1, "context");
      this._$_findViewCache = (Map)(new LinkedHashMap());
      super(var1, var2, var3);
      this.init(var1);
   }

   // $FF: synthetic method
   public NestFullListView(Context var1, AttributeSet var2, int var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 2) != 0) {
         var2 = null;
      }

      if ((var4 & 4) != 0) {
         var3 = 0;
      }

      this(var1, var2, var3);
   }

   private final void addFooterView(View var1) {
      if (this.mFooterViews == null) {
         this.mFooterViews = (List)(new ArrayList());
      }

      List var2 = this.mFooterViews;
      Intrinsics.checkNotNull(var2);
      var2.add(var1);
      this.addView(var1);
   }

   private final int getFooterCount() {
      List var2 = this.mFooterViews;
      int var1;
      if (var2 != null) {
         Intrinsics.checkNotNull(var2);
         var1 = var2.size();
      } else {
         var1 = 0;
      }

      return var1;
   }

   private final void init(Context var1) {
      this.mInflater = LayoutInflater.from(var1);
      this.mVHCaches = (List)(new ArrayList());
   }

   private final void updateUI() {
      NestFullListViewAdapter var1 = this.mAdapter;
      if (var1 != null) {
         Unit var2 = (Unit)UtilExtsKt.todo(var1, (Function0)(new Function0<Unit>(this) {
            final NestFullListView<T> this$0;

            // $FF: synthetic method
            public static void $r8$lambda$EpuHIwlA1Byf_2I09sTkuGRFr_E/* $FF was: $r8$lambda$EpuHIwlA1Byf-2I09sTkuGRFr_E*/(NestFullListView var0, int var1, View var2) {
               invoke$lambda-1$lambda-0(var0, var1, var2);
            }

            {
               this.this$0 = var1;
            }

            private static final void invoke$lambda_1$lambda_0/* $FF was: invoke$lambda-1$lambda-0*/(NestFullListView var0, int var1, View var2) {
               Intrinsics.checkNotNullParameter(var0, "this$0");
               if (var0.mOnItemClickListener != null && var0.mAdapter != null) {
                  OnItemClickListener var3 = var0.mOnItemClickListener;
                  Intrinsics.checkNotNull(var3);
                  var3.onItemClick(var0, var2, var1);
               }

               SensorsDataAutoTrackHelper.trackViewOnClick(var2);
            }

            public final Unit invoke() {
               NestFullListViewAdapter var6 = this.this$0.mAdapter;
               NestFullListView var5 = null;
               Unit var4 = var5;
               if (var6 != null) {
                  List var10 = var6.getDatas();
                  var4 = var5;
                  if (var10 != null) {
                     var5 = this.this$0;
                     if (!(((Collection)var10).isEmpty() ^ true)) {
                        var5.removeViews(0, var5.getChildCount() - var5.getFooterCount());
                     } else {
                        List var8;
                        if (var10.size() <= var5.getChildCount() - var5.getFooterCount()) {
                           var5.removeViews(var10.size(), var5.getChildCount() - var10.size() - var5.getFooterCount());

                           while(true) {
                              var8 = var5.mVHCaches;
                              Intrinsics.checkNotNull(var8);
                              if (var8.size() <= var10.size()) {
                                 break;
                              }

                              List var7 = var5.mVHCaches;
                              Intrinsics.checkNotNull(var7);
                              var8 = var5.mVHCaches;
                              Intrinsics.checkNotNull(var8);
                              var7.remove(var8.size() - 1);
                           }
                        }

                        int var3 = var10.size();

                        for(int var1 = 0; var1 < var3; ++var1) {
                           var8 = var5.mVHCaches;
                           Intrinsics.checkNotNull(var8);
                           NestFullViewHolder var9;
                           if (var8.size() - 1 >= var1) {
                              var8 = var5.mVHCaches;
                              Intrinsics.checkNotNull(var8);
                              var9 = (NestFullViewHolder)var8.get(var1);
                           } else {
                              LayoutInflater var12 = var5.mInflater;
                              View var13;
                              if (var12 != null) {
                                 NestFullListViewAdapter var11 = var5.mAdapter;
                                 int var2;
                                 if (var11 != null) {
                                    var2 = var11.getItemLayoutId();
                                 } else {
                                    var2 = 0;
                                 }

                                 var13 = var12.inflate(var2, (ViewGroup)var5, false);
                              } else {
                                 var13 = null;
                              }

                              Context var14 = var5.getContext();
                              Intrinsics.checkNotNullExpressionValue(var14, "context");
                              Intrinsics.checkNotNull(var13);
                              var9 = new NestFullViewHolder(var14, var13);
                              var10 = var5.mVHCaches;
                              Intrinsics.checkNotNull(var10);
                              var10.add(var9);
                           }

                           var6 = var5.mAdapter;
                           if (var6 != null) {
                              var6.onBind(var1, var9);
                           }

                           if (var9.getConvertView().getParent() == null) {
                              var5.addView(var9.getConvertView(), var5.getChildCount() - var5.getFooterCount());
                           }

                           var9.getConvertView().setOnClickListener(new NestFullListView$updateUI$1$$ExternalSyntheticLambda0(var5, var1));
                        }
                     }

                     var4 = Unit.INSTANCE;
                  }
               }

               return var4;
            }
         }), (Function0)(new Function0<Unit>(this) {
            final NestFullListView<T> this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke() {
               NestFullListView var1 = this.this$0;
               var1.removeViews(0, var1.getChildCount() - this.this$0.getFooterCount());
            }
         }));
      }

   }

   public void _$_clearFindViewByIdCache() {
      this._$_findViewCache.clear();
   }

   public View _$_findCachedViewById(int var1) {
      Map var4 = this._$_findViewCache;
      View var3 = (View)var4.get(var1);
      View var2 = var3;
      if (var3 == null) {
         var2 = this.findViewById(var1);
         if (var2 != null) {
            var4.put(var1, var2);
         } else {
            var2 = null;
         }
      }

      return var2;
   }

   public final void setAdapter(NestFullListViewAdapter<T> var1) {
      this.mAdapter = var1;
      this.updateUI();
   }

   public final void setFooterView(int var1, View var2) {
      Intrinsics.checkNotNullParameter(var2, "footer");
      List var3 = this.mFooterViews;
      if (var3 != null) {
         Intrinsics.checkNotNull(var3);
         if (var3.size() > var1) {
            var3 = this.mFooterViews;
            Intrinsics.checkNotNull(var3);
            var3.set(var1, var2);
            var1 += this.getChildCount() - this.getFooterCount();
            this.removeViewAt(var1);
            this.addView(var2, var1);
            return;
         }
      }

      this.addFooterView(var2);
   }

   public final void setOnItemClickListener(OnItemClickListener<T> var1) {
      this.mOnItemClickListener = var1;
   }

   @Metadata(
      d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002J*\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH&¨\u0006\u000b"},
      d2 = {"Lcom/tpln/view/nest/fulllistview/NestFullListView$OnItemClickListener;", "T", "", "onItemClick", "", "parent", "Lcom/tpln/view/nest/fulllistview/NestFullListView;", "view", "Landroid/view/View;", "position", "", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public interface OnItemClickListener<T> {
      void onItemClick(NestFullListView<T> var1, View var2, int var3);
   }
}
