package com.tpln.view.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.MeasureSpec;
import com.tpln.view.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001)B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0014J0\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0007H\u0014J\u0018\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0007H\u0014J\u0006\u0010 \u001a\u00020\u0016J\u0006\u0010!\u001a\u00020\u0016J\u0006\u0010\"\u001a\u00020\u0016J%\u0010#\u001a\u00020\u00162\u000e\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0%2\u0006\u0010&\u001a\u00020'H\u0002¢\u0006\u0002\u0010(R\"\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006*"},
   d2 = {"Lcom/tpln/view/widget/FlowLayout;", "Landroid/view/ViewGroup;", "mContext", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mChildList", "", "Landroid/view/View;", "getMChildList", "()Ljava/util/List;", "setMChildList", "(Ljava/util/List;)V", "mLineSpacing", "mUsefulWidth", "generateLayoutParams", "Landroid/view/ViewGroup$LayoutParams;", "p", "onLayout", "", "changed", "", "l", "t", "r", "b", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "relayoutToAlign", "relayoutToCompress", "relayoutToCompressAndAlign", "sortToCompress", "childs", "", "spaces", "", "([Landroid/view/View;[I)V", "BlankView", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class FlowLayout extends ViewGroup {
   public Map<Integer, View> _$_findViewCache;
   private List<View> mChildList;
   private final Context mContext;
   private int mLineSpacing;
   private int mUsefulWidth;

   public FlowLayout(Context var1) {
      Intrinsics.checkNotNullParameter(var1, "mContext");
      this(var1, (AttributeSet)null, 0, 6, (DefaultConstructorMarker)null);
   }

   public FlowLayout(Context var1, AttributeSet var2) {
      Intrinsics.checkNotNullParameter(var1, "mContext");
      this(var1, var2, 0, 4, (DefaultConstructorMarker)null);
   }

   public FlowLayout(Context var1, AttributeSet var2, int var3) {
      Intrinsics.checkNotNullParameter(var1, "mContext");
      this._$_findViewCache = (Map)(new LinkedHashMap());
      super(var1, var2, var3);
      this.mContext = var1;
      this.mChildList = (List)(new ArrayList());
      TypedArray var4 = var1.obtainStyledAttributes(var2, R.styleable.FlowLayout);
      Intrinsics.checkNotNullExpressionValue(var4, "mContext.obtainStyledAtt…able.FlowLayout\n        )");
      this.mLineSpacing = var4.getDimensionPixelSize(R.styleable.FlowLayout_lineSpacing, 0);
      var4.recycle();
   }

   // $FF: synthetic method
   public FlowLayout(Context var1, AttributeSet var2, int var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 2) != 0) {
         var2 = null;
      }

      if ((var4 & 4) != 0) {
         var3 = 0;
      }

      this(var1, var2, var3);
   }

   private final void sortToCompress(View[] var1, int[] var2) {
      Intrinsics.checkNotNull(var1);
      int var3 = var1.length;
      int var6 = var3 + 1;
      int[][] var11 = new int[var6][];
      byte var7 = 0;

      int var4;
      for(var4 = 0; var4 < var6; ++var4) {
         var11[var4] = new int[this.mUsefulWidth + 1];
      }

      int var5;
      int var8;
      for(var4 = 0; var4 < var6; ++var4) {
         var8 = this.mUsefulWidth;

         for(var5 = 0; var5 < var8; ++var5) {
            ((int[][])var11)[var4][var5] = 0;
         }
      }

      boolean[] var10 = new boolean[var3];

      for(var4 = 0; var4 < var3; ++var4) {
         var10[var4] = false;
      }

      if (1 <= var3) {
         var4 = 1;

         while(true) {
            int var9 = var4 - 1;
            var5 = var2[var9];
            var8 = this.mUsefulWidth;
            if (var5 <= var8) {
               while(true) {
                  int[][] var13 = (int[][])var11;
                  int[] var12 = var13[var4];
                  if (var13[var9][var5] > var13[var9][var5 - var2[var9]] + var2[var9]) {
                     var6 = var13[var9][var5];
                  } else {
                     var6 = var13[var9][var5 - var2[var9]] + var2[var9];
                  }

                  var12[var5] = var6;
                  if (var5 == var8) {
                     break;
                  }

                  ++var5;
               }
            }

            if (var4 == var3) {
               break;
            }

            ++var4;
         }
      }

      var5 = this.mUsefulWidth;
      FlowLayout var15 = (FlowLayout)this;

      for(var4 = var3; var4 > 0; var5 = var6) {
         var8 = var4 - 1;
         if (var5 < var2[var8]) {
            break;
         }

         int[][] var16 = (int[][])var11;
         var6 = var5;
         if (var16[var4][var5] == var16[var8][var5 - var2[var8]] + var2[var8]) {
            var10[var8] = true;
            var6 = var5 - var2[var8];
         }

         --var4;
      }

      var4 = var3;

      for(var6 = 0; var6 < var3; var4 = var5) {
         var5 = var4;
         if (var10[var6]) {
            this.mChildList.add(var1[var6]);
            var5 = var4 - 1;
         }

         ++var6;
      }

      if (var4 != 0) {
         View[] var17 = new View[var4];
         int[] var14 = new int[var4];
         var4 = 0;

         for(var6 = var7; var6 < var3; var4 = var5) {
            var5 = var4;
            if (!var10[var6]) {
               var17[var4] = var1[var6];
               var14[var4] = var2[var6];
               var5 = var4 + 1;
            }

            ++var6;
         }

         this.sortToCompress(var17, var14);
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

   public ViewGroup.LayoutParams generateLayoutParams(AttributeSet var1) {
      Intrinsics.checkNotNullParameter(var1, "attrs");
      return (ViewGroup.LayoutParams)(new ViewGroup.MarginLayoutParams(this.getContext(), var1));
   }

   protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams var1) {
      Intrinsics.checkNotNullParameter(var1, "p");
      return (ViewGroup.LayoutParams)(new ViewGroup.MarginLayoutParams(var1));
   }

   public final List<View> getMChildList() {
      return this.mChildList;
   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      var3 = this.getPaddingLeft();
      var5 = this.getPaddingRight();
      int var8 = this.getPaddingTop();
      int var13 = var4 - var2;
      this.mUsefulWidth = var13 - var3 - var5;
      var2 = var5 + var3;
      int var14 = this.getChildCount();
      var5 = var3;
      int var7 = var2;
      int var10 = 0;

      int var6;
      for(var4 = 0; var10 < var14; var8 = var6) {
         View var18 = this.getChildAt(var10);
         if (var18.getVisibility() == 8) {
            var6 = var8;
         } else {
            ViewGroup.LayoutParams var19 = var18.getLayoutParams();
            Objects.requireNonNull(var19, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams var20 = (ViewGroup.MarginLayoutParams)var19;
            int var17 = var18.getMeasuredWidth();
            int var16 = var18.getMeasuredHeight();
            int var15 = var20.leftMargin + var17 + var20.rightMargin;
            int var12 = var20.topMargin + var16 + var20.bottomMargin;
            var6 = var8;
            int var11 = var7;
            int var9 = var4;
            if (var7 + var15 > var13) {
               var6 = var8 + var4 + this.mLineSpacing;
               var5 = var3;
               var11 = var2;
               var9 = 0;
            }

            var18.layout(var20.leftMargin + var5, var20.topMargin + var6, var20.leftMargin + var5 + var17, var20.topMargin + var6 + var16);
            var4 = var9;
            if (var12 > var9) {
               var4 = var12;
            }

            var7 = var11 + var15;
            var5 += var15;
         }

         ++var10;
      }

   }

   protected void onMeasure(int var1, int var2) {
      int var5 = this.getPaddingLeft();
      int var3 = this.getPaddingRight();
      int var4 = this.getPaddingTop();
      int var12 = this.getPaddingBottom();
      int var11 = MeasureSpec.getSize(var1);
      int var13 = MeasureSpec.getMode(var2);
      int var9 = MeasureSpec.getSize(var2);
      int var6 = var5 + var3;
      int var14 = this.getChildCount();
      var3 = var6;
      int var7 = 0;

      int var8;
      for(var5 = 0; var7 < var14; var3 = var8) {
         View var16 = this.getChildAt(var7);
         if (var16.getVisibility() == 8) {
            var8 = var3;
         } else {
            this.measureChildWithMargins(var16, var1, 0, var2, var4);
            ViewGroup.LayoutParams var17 = var16.getLayoutParams();
            Objects.requireNonNull(var17, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams var18 = (ViewGroup.MarginLayoutParams)var17;
            int var10 = var16.getMeasuredWidth();
            var8 = var16.getMeasuredHeight();
            int var15 = var18.leftMargin + var10 + var18.rightMargin;
            var10 = var18.topMargin + var8 + var18.bottomMargin;
            if (var3 + var15 > var11) {
               var3 = var4 + var5 + this.mLineSpacing;
               var5 = var6;
               var4 = 0;
            } else {
               var8 = var5;
               var5 = var3;
               var3 = var4;
               var4 = var8;
            }

            if (var10 > var4) {
               var4 = var10;
            }

            var8 = var5 + var15;
            var5 = var4;
            var4 = var3;
         }

         ++var7;
      }

      if (var13 == 1073741824) {
         var1 = var9;
      } else {
         var1 = var4 + var5 + var12;
      }

      this.setMeasuredDimension(var11, var1);
   }

   public final void relayoutToAlign() {
      int var3 = this.getChildCount();
      if (var3 != 0) {
         int var1 = 0;

         int var4;
         for(var4 = 0; var1 < var3; ++var1) {
            if (!(this.getChildAt(var1) instanceof BlankView)) {
               ++var4;
            }
         }

         View[] var11 = new View[var4];
         int[] var12 = new int[var4];
         var1 = 0;

         int var2;
         int var5;
         for(var2 = 0; var1 < var3; ++var1) {
            View var13 = this.getChildAt(var1);
            if (!(var13 instanceof BlankView)) {
               var11[var2] = var13;
               ViewGroup.LayoutParams var14 = var13.getLayoutParams();
               Objects.requireNonNull(var14, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
               ViewGroup.MarginLayoutParams var17 = (ViewGroup.MarginLayoutParams)var14;
               var5 = var13.getMeasuredWidth();
               var12[var2] = var17.leftMargin + var5 + var17.rightMargin;
               ++var2;
            }
         }

         this.removeAllViews();
         FlowLayout var15 = (FlowLayout)this;
         var1 = 0;
         var2 = 0;
         var5 = 0;

         while(true) {
            var3 = var2;
            if (var1 >= var4) {
               while(var3 < var4) {
                  this.addView(var11[var3]);
                  ++var3;
               }

               return;
            }

            var3 = var12[var1];
            int var9 = this.mUsefulWidth;
            int var6;
            int var7;
            if (var3 + var5 <= var9) {
               var3 = var5 + var12[var1];
               var7 = var2;
               var6 = var1;
            } else {
               int var8 = var1 - 1;
               int var10 = var8 - var2;
               var6 = var1;
               var7 = var2;
               var3 = var5;
               if (var10 > 0) {
                  for(ViewGroup.MarginLayoutParams var16 = new ViewGroup.MarginLayoutParams((var9 - var5) / var10, 0); var2 < var8; ++var2) {
                     this.addView(var11[var2]);
                     this.addView((View)(new BlankView(this, this.mContext)), (ViewGroup.LayoutParams)var16);
                  }

                  this.addView(var11[var8]);
                  var3 = 0;
                  var7 = var1;
                  var6 = var1 - 1;
               }
            }

            var1 = var6 + 1;
            var2 = var7;
            var5 = var3;
         }
      }
   }

   public final void relayoutToCompress() {
      int var4 = this.getChildCount();
      if (var4 != 0) {
         int var3 = 0;
         int var1 = 0;

         int var2;
         for(var2 = 0; var1 < var4; ++var1) {
            if (!(this.getChildAt(var1) instanceof BlankView)) {
               ++var2;
            }
         }

         View[] var5 = new View[var2];
         int[] var7 = new int[var2];
         var2 = 0;

         for(var1 = var3; var1 < var4; ++var1) {
            View var6 = this.getChildAt(var1);
            if (!(var6 instanceof BlankView)) {
               var5[var2] = var6;
               ViewGroup.LayoutParams var8 = var6.getLayoutParams();
               Objects.requireNonNull(var8, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
               ViewGroup.MarginLayoutParams var10 = (ViewGroup.MarginLayoutParams)var8;
               var3 = var6.getMeasuredWidth();
               var7[var2] = var10.leftMargin + var3 + var10.rightMargin;
               ++var2;
            }
         }

         this.sortToCompress(var5, var7);
         this.removeAllViews();
         Iterator var9 = this.mChildList.iterator();

         while(var9.hasNext()) {
            this.addView((View)var9.next());
         }

         this.mChildList.clear();
      }
   }

   public final void relayoutToCompressAndAlign() {
      this.relayoutToCompress();
      this.relayoutToAlign();
   }

   public final void setMChildList(List<View> var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.mChildList = var1;
   }

   @Metadata(
      d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0080\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"},
      d2 = {"Lcom/tpln/view/widget/FlowLayout$BlankView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "(Lcom/tpln/view/widget/FlowLayout;Landroid/content/Context;)V", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public final class BlankView extends View {
      public Map<Integer, View> _$_findViewCache;
      final FlowLayout this$0;

      public BlankView(FlowLayout var1, Context var2) {
         this.this$0 = var1;
         this._$_findViewCache = (Map)(new LinkedHashMap());
         super(var2);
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
   }
}
