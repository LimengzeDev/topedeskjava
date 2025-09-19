package com.tpln.view.widget.floatingview;

import android.content.Context;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.customview.widget.ViewDragHelper;
import com.tpln.view.R;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u0012\u001a\u00020\u000bH\u0016J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016J\b\u0010\u0018\u001a\u00020\u000bH\u0014J\u0012\u0010\u0019\u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\u0012\u0010\u001c\u001a\u00020\r2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001bH\u0016J\u0016\u0010\u001e\u001a\u00020\u000b2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016R\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "},
   d2 = {"Lcom/tpln/view/widget/floatingview/FloatingView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "block", "Lkotlin/Function0;", "", "isAutoScroll", "", "mFloatView", "Landroid/view/View;", "mViewDragHelper", "Landroidx/customview/widget/ViewDragHelper;", "computeScroll", "getDistanceBetween2Points", "", "p0", "Landroid/graphics/PointF;", "p1", "onFinishInflate", "onInterceptTouchEvent", "ev", "Landroid/view/MotionEvent;", "onTouchEvent", "event", "setCallback", "onClick", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class FloatingView extends FrameLayout {
   public Map<Integer, View> _$_findViewCache;
   private Function0<Unit> block;
   private boolean isAutoScroll;
   private View mFloatView;
   private ViewDragHelper mViewDragHelper;

   public FloatingView(Context var1) {
      Intrinsics.checkNotNullParameter(var1, "context");
      this(var1, (AttributeSet)null, 0, 6, (DefaultConstructorMarker)null);
   }

   public FloatingView(Context var1, AttributeSet var2) {
      Intrinsics.checkNotNullParameter(var1, "context");
      this(var1, var2, 0, 4, (DefaultConstructorMarker)null);
   }

   public FloatingView(Context var1, AttributeSet var2, int var3) {
      Intrinsics.checkNotNullParameter(var1, "context");
      this._$_findViewCache = (Map)(new LinkedHashMap());
      super(var1, var2, var3);
      this.mViewDragHelper = ViewDragHelper.create((ViewGroup)this, 0.3F, (ViewDragHelper.Callback)(new ViewDragHelper.Callback(this) {
         private long mDownTime;
         private int mDownX;
         private int mDownY;
         final FloatingView this$0;

         // $FF: synthetic method
         public static void $r8$lambda$7eEon2ftEgfQXVHeFXJE6b9qweE(FloatingView var0, int var1) {
            onViewReleased$lambda-0(var0, var1);
         }

         // $FF: synthetic method
         public static void $r8$lambda$IUpfW8acr2s_a8DbXr7l_tCEBVM/* $FF was: $r8$lambda$IUpfW8acr2s-a8DbXr7l-tCEBVM*/(int var0, int var1, Runnable var2, Runnable var3) {
            onViewReleased$lambda-2(var0, var1, var2, var3);
         }

         // $FF: synthetic method
         public static void $r8$lambda$SGID6pJRN4FbYWIyPdX2CLlX_UU/* $FF was: $r8$lambda$SGID6pJRN4FbYWIyPdX2CLlX-UU*/(FloatingView var0, View var1, int var2) {
            onViewReleased$lambda-1(var0, var1, var2);
         }

         {
            this.this$0 = var1;
         }

         private static final void onViewReleased$lambda_0/* $FF was: onViewReleased$lambda-0*/(FloatingView var0, int var1) {
            Intrinsics.checkNotNullParameter(var0, "this$0");
            if (var0.isAutoScroll) {
               ViewDragHelper var2 = var0.mViewDragHelper;
               Intrinsics.checkNotNull(var2);
               var2.settleCapturedViewAt(var0.getPaddingStart(), var1);
            }

         }

         private static final void onViewReleased$lambda_1/* $FF was: onViewReleased$lambda-1*/(FloatingView var0, View var1, int var2) {
            Intrinsics.checkNotNullParameter(var0, "this$0");
            Intrinsics.checkNotNullParameter(var1, "$releasedChild");
            if (var0.isAutoScroll) {
               int var3 = var0.getMeasuredWidth();
               int var5 = var0.getPaddingEnd();
               int var4 = var1.getWidth();
               ViewDragHelper var6 = var0.mViewDragHelper;
               Intrinsics.checkNotNull(var6);
               var6.settleCapturedViewAt(var3 - var5 - var4, var2);
            }

         }

         private static final void onViewReleased$lambda_2/* $FF was: onViewReleased$lambda-2*/(int var0, int var1, Runnable var2, Runnable var3) {
            Intrinsics.checkNotNullParameter(var2, "$scrollToLeft");
            Intrinsics.checkNotNullParameter(var3, "$scrollToRight");
            if (var0 < var1) {
               var2.run();
            } else {
               var3.run();
            }

         }

         public int clampViewPositionHorizontal(View var1, int var2, int var3) {
            Intrinsics.checkNotNullParameter(var1, "child");
            var3 = this.this$0.getPaddingStart();
            int var4 = this.this$0.getMeasuredWidth() - this.this$0.getPaddingEnd() - var1.getWidth();
            if (var2 < var3) {
               return var3;
            } else {
               var3 = var2;
               if (var2 > var4) {
                  var3 = var4;
               }

               return var3;
            }
         }

         public int clampViewPositionVertical(View var1, int var2, int var3) {
            Intrinsics.checkNotNullParameter(var1, "child");
            var3 = this.this$0.getPaddingTop();
            int var4 = this.this$0.getMeasuredHeight() - this.this$0.getPaddingBottom() - var1.getHeight();
            if (var2 < var3) {
               return var3;
            } else {
               var3 = var2;
               if (var2 > var4) {
                  var3 = var4;
               }

               return var3;
            }
         }

         public int getViewHorizontalDragRange(View var1) {
            Intrinsics.checkNotNullParameter(var1, "child");
            return this.this$0.getMeasuredWidth() - this.this$0.getPaddingStart() - this.this$0.getPaddingEnd() - var1.getWidth();
         }

         public int getViewVerticalDragRange(View var1) {
            Intrinsics.checkNotNullParameter(var1, "child");
            return this.this$0.getMeasuredHeight() - this.this$0.getPaddingTop() - this.this$0.getPaddingBottom() - var1.getHeight();
         }

         public void onViewCaptured(View var1, int var2) {
            Intrinsics.checkNotNullParameter(var1, "capturedChild");
            super.onViewCaptured(var1, var2);
            this.mDownX = var1.getLeft();
            this.mDownY = var1.getTop();
            this.mDownTime = System.currentTimeMillis();
         }

         public void onViewReleased(View var1, float var2, float var3) {
            Intrinsics.checkNotNullParameter(var1, "releasedChild");
            super.onViewReleased(var1, var2, var3);
            int var7 = this.this$0.getMeasuredWidth();
            int var6 = var7 / 2;
            int var4 = var1.getLeft();
            int var5 = var1.getTop();
            FloatingView$1$$ExternalSyntheticLambda1 var13 = new FloatingView$1$$ExternalSyntheticLambda1(this.this$0, var5);
            FloatingView$1$$ExternalSyntheticLambda2 var14 = new FloatingView$1$$ExternalSyntheticLambda2(this.this$0, var1, var5);
            FloatingView$1$$ExternalSyntheticLambda0 var16 = new FloatingView$1$$ExternalSyntheticLambda0(var4, var6, var13, var14);
            int var8 = var7 / 3;
            var6 = var4 - this.mDownX;
            var7 = this.mDownY;
            long var11 = System.currentTimeMillis();
            long var9 = this.mDownTime;
            var3 = this.this$0.getDistanceBetween2Points(new PointF((float)this.mDownX, (float)this.mDownY), new PointF((float)var4, (float)var5));
            ViewDragHelper var15 = this.this$0.mViewDragHelper;
            Intrinsics.checkNotNull(var15);
            if (var3 < (float)var15.getTouchSlop() && var11 - var9 < 300L) {
               Function0 var17 = this.this$0.block;
               if (var17 != null) {
                  var17.invoke();
               }

               var16.run();
            } else {
               if (Math.abs(var6) > Math.abs(var5 - var7)) {
                  label26: {
                     if (Math.abs(var6) < var8) {
                        var2 = Math.abs(var2);
                        var15 = this.this$0.mViewDragHelper;
                        Intrinsics.checkNotNull(var15);
                        if (var2 > Math.abs(var15.getMinVelocity())) {
                           if (var6 > 0) {
                              var14.run();
                           } else {
                              var13.run();
                           }
                           break label26;
                        }
                     }

                     var16.run();
                  }
               } else {
                  var16.run();
               }

               this.this$0.invalidate();
            }
         }

         public boolean tryCaptureView(View var1, int var2) {
            Intrinsics.checkNotNullParameter(var1, "child");
            return Intrinsics.areEqual((Object)var1, (Object)this.this$0.mFloatView);
         }
      }));
   }

   // $FF: synthetic method
   public FloatingView(Context var1, AttributeSet var2, int var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 2) != 0) {
         var2 = null;
      }

      if ((var4 & 4) != 0) {
         var3 = 0;
      }

      this(var1, var2, var3);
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

   public void computeScroll() {
      super.computeScroll();
      ViewDragHelper var3 = this.mViewDragHelper;
      boolean var2 = false;
      boolean var1 = var2;
      if (var3 != null) {
         var1 = var2;
         if (var3.continueSettling(true)) {
            var1 = true;
         }
      }

      if (var1) {
         this.invalidate();
      }

   }

   public final float getDistanceBetween2Points(PointF var1, PointF var2) {
      Intrinsics.checkNotNullParameter(var1, "p0");
      Intrinsics.checkNotNullParameter(var2, "p1");
      return (float)Math.sqrt(Math.pow((double)(var1.y - var2.y), 2.0) + Math.pow((double)(var1.x - var2.x), 2.0));
   }

   protected void onFinishInflate() {
      super.onFinishInflate();
      View var1 = this.findViewById(R.id.float_view);
      this.mFloatView = var1;
      Objects.requireNonNull(var1, "必须要有一个可拽托按钮");
   }

   public boolean onInterceptTouchEvent(MotionEvent var1) {
      ViewDragHelper var6 = this.mViewDragHelper;
      boolean var5 = false;
      ViewDragHelper var8 = null;
      ViewDragHelper var7 = null;
      View var9;
      if (var6 != null) {
         int var2;
         if (var1 != null) {
            var2 = (int)var1.getX();
         } else {
            var2 = 0;
         }

         int var3;
         if (var1 != null) {
            var3 = (int)var1.getY();
         } else {
            var3 = 0;
         }

         var9 = var6.findTopChildUnder(var2, var3);
      } else {
         var9 = null;
      }

      boolean var4;
      Boolean var10;
      if (var9 == null) {
         var4 = var5;
         if (var1 != null) {
            var8 = this.mViewDragHelper;
            var10 = var7;
            if (var8 != null) {
               var10 = var8.shouldInterceptTouchEvent(var1);
            }

            var4 = var5;
            if (var10 != null) {
               var4 = var10;
            }
         }
      } else {
         if (var1 != null) {
            var7 = this.mViewDragHelper;
            var10 = var8;
            if (var7 != null) {
               var10 = var7.shouldInterceptTouchEvent(var1);
            }

            if (var10 != null) {
               var4 = var10;
               return var4;
            }
         }

         var4 = true;
      }

      return var4;
   }

   public boolean onTouchEvent(MotionEvent var1) {
      ViewDragHelper var5 = this.mViewDragHelper;
      View var6;
      if (var5 != null) {
         int var2;
         if (var1 != null) {
            var2 = (int)var1.getX();
         } else {
            var2 = 0;
         }

         int var3;
         if (var1 != null) {
            var3 = (int)var1.getY();
         } else {
            var3 = 0;
         }

         var6 = var5.findTopChildUnder(var2, var3);
      } else {
         var6 = null;
      }

      boolean var4;
      if (var6 == null) {
         this.requestDisallowInterceptTouchEvent(false);
         var4 = super.onTouchEvent(var1);
      } else {
         if (var1 != null) {
            var5 = this.mViewDragHelper;
            if (var5 != null) {
               var5.processTouchEvent(var1);
            }
         }

         var4 = true;
      }

      return var4;
   }

   public void setCallback(Function0<Unit> var1) {
      Intrinsics.checkNotNullParameter(var1, "onClick");
      this.block = var1;
   }
}
