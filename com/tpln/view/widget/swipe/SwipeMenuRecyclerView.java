package com.tpln.view.widget.swipe;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import com.tpln.view.widget.xrecyclerview.XRecyclerView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\rH\u0002J\u0006\u0010\u0015\u001a\u00020\u0013J\u0010\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\rH\u0002J\u000e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0002J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020\u001cH\u0002J\u001a\u0010 \u001a\u0004\u0018\u00010\u001c2\u0006\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\rH\u0002J\u0010\u0010#\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\rH\u0002J\u0010\u0010$\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\rH\u0002J \u0010%\u001a\u00020\u00132\u0006\u0010!\u001a\u00020&2\u0006\u0010\"\u001a\u00020&2\u0006\u0010\u0014\u001a\u00020\rH\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"},
   d2 = {"Lcom/tpln/view/widget/swipe/SwipeMenuRecyclerView;", "Lcom/tpln/view/widget/xrecyclerview/XRecyclerView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "cancelUp", "", "initMotionX", "", "initMotionY", "pastSlopPointerId", "", "pointersDown", "rect", "Landroid/graphics/Rect;", "touchSlop", "clearMotionHistory", "", "pointerId", "closeMenus", "dispatchTouchEvent", "ev", "Landroid/view/MotionEvent;", "ensureMotionHistorySizeForId", "findOpenItems", "", "Landroid/view/View;", "findSwipeLayout", "Lcom/tpln/view/widget/swipe/SwipeLayout;", "view", "getTouchItem", "x", "y", "isPointerDown", "isValidPointerForActionMove", "saveInitialMotion", "", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public class SwipeMenuRecyclerView extends XRecyclerView {
   public Map<Integer, View> _$_findViewCache;
   private boolean cancelUp;
   private float[] initMotionX;
   private float[] initMotionY;
   private int pastSlopPointerId;
   private int pointersDown;
   private final Rect rect;
   private final int touchSlop;

   public SwipeMenuRecyclerView(Context var1) {
      Intrinsics.checkNotNullParameter(var1, "context");
      this(var1, (AttributeSet)null, 2, (DefaultConstructorMarker)null);
   }

   public SwipeMenuRecyclerView(Context var1, AttributeSet var2) {
      Intrinsics.checkNotNullParameter(var1, "context");
      this._$_findViewCache = (Map)(new LinkedHashMap());
      super(var1, var2);
      this.rect = new Rect();
      this.touchSlop = ViewConfiguration.get(var1).getScaledTouchSlop();
      this.initMotionX = new float[1];
      this.initMotionY = new float[1];
      this.pastSlopPointerId = -1;
   }

   // $FF: synthetic method
   public SwipeMenuRecyclerView(Context var1, AttributeSet var2, int var3, DefaultConstructorMarker var4) {
      if ((var3 & 2) != 0) {
         var2 = null;
      }

      this(var1, var2);
   }

   private final void clearMotionHistory() {
      float[] var2 = this.initMotionX;
      boolean var1;
      if (var2.length == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (!var1) {
         ArraysKt.fill$default(var2, 0.0F, 0, 0, 6, (Object)null);
         ArraysKt.fill$default(this.initMotionY, 0.0F, 0, 0, 6, (Object)null);
         this.pointersDown = 0;
      }
   }

   private final void clearMotionHistory(int var1) {
      boolean var2;
      if (this.initMotionX.length == 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (!var2 && this.isPointerDown(var1)) {
         this.initMotionX[var1] = 0.0F;
         this.initMotionY[var1] = 0.0F;
         this.pointersDown &= ~(1 << var1);
      }

   }

   private final void ensureMotionHistorySizeForId(int var1) {
      float[] var4 = this.initMotionX;
      if (var4.length <= var1) {
         ++var1;
         float[] var3 = new float[var1];
         float[] var2 = new float[var1];
         this.initMotionX = ArraysKt.copyInto$default(var4, var3, 0, 0, 0, 14, (Object)null);
         this.initMotionY = ArraysKt.copyInto$default(this.initMotionY, var2, 0, 0, 0, 14, (Object)null);
      }

   }

   private final List<View> findOpenItems() {
      ArrayList var5 = new ArrayList();
      int var2 = this.getChildCount();

      for(int var1 = 0; var1 < var2; ++var1) {
         View var3 = this.getChildAt(var1);
         Intrinsics.checkNotNullExpressionValue(var3, "child");
         SwipeLayout var4 = this.findSwipeLayout(var3);
         if (var4 != null && var4.getOnScreen$view_release() > 0.0F) {
            var5.add(var3);
         }
      }

      return (List)var5;
   }

   private final SwipeLayout findSwipeLayout(View var1) {
      if (var1 instanceof SwipeLayout) {
         return (SwipeLayout)var1;
      } else {
         if (var1 instanceof ViewGroup) {
            ViewGroup var2 = (ViewGroup)var1;
            if (var2.getChildCount() > 0) {
               var1 = var2.getChildAt(0);
               Intrinsics.checkNotNullExpressionValue(var1, "view.getChildAt(i)");
               return this.findSwipeLayout(var1);
            }
         }

         return null;
      }
   }

   private final View getTouchItem(int var1, int var2) {
      int var4 = this.getChildCount();

      for(int var3 = 0; var3 < var4; ++var3) {
         View var5 = this.getChildAt(var3);
         if (var5.getVisibility() == 0) {
            var5.getHitRect(this.rect);
            if (this.rect.contains(var1, var2)) {
               return var5;
            }
         }
      }

      return null;
   }

   private final boolean isPointerDown(int var1) {
      int var2 = this.pointersDown;
      boolean var3 = true;
      if ((1 << var1 & var2) == 0) {
         var3 = false;
      }

      return var3;
   }

   private final boolean isValidPointerForActionMove(int var1) {
      return this.isPointerDown(var1);
   }

   private final void saveInitialMotion(float var1, float var2, int var3) {
      this.ensureMotionHistorySizeForId(var3);
      this.initMotionX[var3] = var1;
      this.initMotionY[var3] = var2;
      this.pointersDown |= 1 << var3;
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

   public final void closeMenus() {
      Iterator var1 = this.findOpenItems().iterator();

      while(var1.hasNext()) {
         SwipeLayout var2 = this.findSwipeLayout((View)var1.next());
         if (var2 != null) {
            var2.closeMenu(true);
         }
      }

   }

   public boolean dispatchTouchEvent(MotionEvent var1) {
      Intrinsics.checkNotNullParameter(var1, "ev");
      int var6 = var1.getActionMasked();
      if (var6 != 0) {
         if (var6 != 1) {
            if (var6 == 2) {
               boolean var13;
               if (this.initMotionX.length == 0) {
                  var13 = true;
               } else {
                  var13 = false;
               }

               if (var13 ^ true) {
                  int var7 = var1.getPointerCount();

                  for(var6 = 0; var6 < var7; ++var6) {
                     int var8 = var1.getPointerId(var6);
                     if (this.isValidPointerForActionMove(var8)) {
                        float var3 = var1.getX(var6);
                        float var2 = var1.getY(var6);
                        float var5 = var3 - this.initMotionX[var8];
                        float var4 = var2 - this.initMotionY[var8];
                        int var9 = this.touchSlop;
                        if (var5 * var5 + var4 * var4 > (float)(var9 * var9)) {
                           this.cancelUp = false;
                        }

                        var9 = this.pastSlopPointerId;
                        if (var9 == -1) {
                           View var10 = this.getTouchItem((int)var3, (int)var2);
                           SwipeLayout var14;
                           if (var10 != null) {
                              var14 = this.findSwipeLayout(var10);
                           } else {
                              var14 = null;
                           }

                           if (var14 != null && var14.getSwipeEnable$view_release() && Math.abs(var5) > (float)this.touchSlop && Math.abs(var5) > Math.abs(var4)) {
                              this.pastSlopPointerId = var8;
                           }
                        } else if (var9 != -1 && var9 != var8) {
                           var1.setAction(3);
                        }
                     }
                  }
               }

               return super.dispatchTouchEvent(var1);
            }

            if (var6 != 3) {
               if (var6 != 5) {
                  if (var6 == 6) {
                     this.clearMotionHistory(var1.getPointerId(var1.getActionIndex()));
                     return super.dispatchTouchEvent(var1);
                  }
               } else {
                  this.saveInitialMotion(var1.getX(var1.getActionIndex()), var1.getY(var1.getActionIndex()), var1.getPointerId(var1.getActionIndex()));
                  if (((Collection)this.findOpenItems()).isEmpty() ^ true) {
                     return false;
                  }
               }

               return super.dispatchTouchEvent(var1);
            }
         }

         this.clearMotionHistory();
         if (this.cancelUp) {
            var1.setAction(3);
            this.cancelUp = false;
         }
      } else {
         this.pastSlopPointerId = -1;
         var6 = var1.getPointerId(0);
         this.saveInitialMotion(var1.getX(), var1.getY(), var6);
         View var11 = this.getTouchItem((int)var1.getX(), (int)var1.getY());
         Iterator var15 = this.findOpenItems().iterator();

         while(var15.hasNext()) {
            View var12 = (View)var15.next();
            if (!Intrinsics.areEqual((Object)var12, (Object)var11)) {
               SwipeLayout var16 = this.findSwipeLayout(var12);
               if (var16 != null) {
                  var16.closeMenu(true);
               }

               this.cancelUp = true;
            }
         }
      }

      return super.dispatchTouchEvent(var1);
   }
}
