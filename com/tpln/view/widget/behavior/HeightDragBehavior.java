package com.tpln.view.widget.behavior;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.tpln.view.R;
import java.lang.ref.WeakReference;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

@Metadata(
   d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 32\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00013B\u0007\b\u0016¢\u0006\u0002\u0010\u0003B\u0017\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020\u0019H\u0016J \u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u00022\u0006\u0010$\u001a\u00020%H\u0016J \u0010&\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\fH\u0016J \u0010(\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u00022\u0006\u0010$\u001a\u00020%H\u0016J\u000e\u0010)\u001a\u00020\u00192\u0006\u0010*\u001a\u00020\fJ\u000e\u0010+\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010,\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\fJ\u000e\u0010-\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\fJ\u000e\u0010.\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\fJ+\u0010/\u001a\u00020\u00192#\u0010\u0014\u001a\u001f\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(0\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0015J\u0010\u00101\u001a\u00020\u00192\u0006\u00102\u001a\u00020\fH\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010\u0014\u001a\u001f\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00064"},
   d2 = {"Lcom/tpln/view/widget/behavior/HeightDragBehavior;", "Landroidx/coordinatorlayout/widget/CoordinatorLayout$Behavior;", "Landroid/view/View;", "()V", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "canDrag", "", "defaultHeight", "", "dragControlHeight", "dragControlMarginHorizontal", "heightTouchDown", "minHeight", "parentRef", "Ljava/lang/ref/WeakReference;", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "slideCallback", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "slideOff", "", "viewRef", "yTouchDown", "", "onAttachedToLayoutParams", "params", "Landroidx/coordinatorlayout/widget/CoordinatorLayout$LayoutParams;", "onDetachedFromLayoutParams", "onInterceptTouchEvent", "parent", "child", "event", "Landroid/view/MotionEvent;", "onLayoutChild", "layoutDirection", "onTouchEvent", "setCurrentHeight", "height", "setDefaultHeight", "setDragControlHeight", "setDragControlMarginHorizontal", "setMinHeight", "setSlideCallback", "slideOffset", "updateViewHeight", "viewHeight", "Companion", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class HeightDragBehavior extends CoordinatorLayout.Behavior<View> {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private boolean canDrag;
   private int defaultHeight;
   private int dragControlHeight;
   private int dragControlMarginHorizontal;
   private int heightTouchDown;
   private int minHeight;
   private WeakReference<CoordinatorLayout> parentRef;
   private Function1<? super Integer, Unit> slideCallback;
   private WeakReference<View> viewRef;
   private float yTouchDown;

   public HeightDragBehavior() {
      this.dragControlHeight = 50;
      this.defaultHeight = -1;
   }

   public HeightDragBehavior(Context var1, AttributeSet var2) {
      Intrinsics.checkNotNullParameter(var1, "context");
      Intrinsics.checkNotNullParameter(var2, "attrs");
      super(var1, var2);
      this.dragControlHeight = 50;
      this.defaultHeight = -1;
      TypedArray var3 = var1.obtainStyledAttributes(var2, R.styleable.HeightDragBehavior);
      Intrinsics.checkNotNullExpressionValue(var3, "context.obtainStyledAttr…eable.HeightDragBehavior)");
      this.dragControlHeight = (int)var3.getDimension(R.styleable.HeightDragBehavior_dragControlHeight, 50.0F);
      this.dragControlMarginHorizontal = (int)var3.getDimension(R.styleable.HeightDragBehavior_dragControlMarginHorizontal, 0.0F);
      if (var3.hasValue(R.styleable.HeightDragBehavior_defaultHeight)) {
         this.defaultHeight = (int)var3.getDimension(R.styleable.HeightDragBehavior_defaultHeight, 0.0F);
      }

      this.minHeight = (int)var3.getDimension(R.styleable.HeightDragBehavior_minHeight, 0.0F);
      var3.recycle();
   }

   private final void updateViewHeight(int var1) {
      WeakReference var2 = this.parentRef;
      if (var2 != null) {
         CoordinatorLayout var5 = (CoordinatorLayout)var2.get();
         if (var5 != null) {
            WeakReference var3 = this.viewRef;
            if (var3 != null) {
               View var4 = (View)var3.get();
               if (var4 != null) {
                  ViewGroup.LayoutParams var7 = var4.getLayoutParams();
                  Objects.requireNonNull(var7, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
                  CoordinatorLayout.LayoutParams var8 = (CoordinatorLayout.LayoutParams)var7;
                  var8.gravity = 80;
                  var8.height = RangesKt.coerceIn(var1, this.minHeight, var5.getHeight());
                  var4.setLayoutParams((ViewGroup.LayoutParams)var8);
                  Function1 var6 = this.slideCallback;
                  if (var6 != null) {
                     var6.invoke(var8.height - this.minHeight);
                  }
               }
            }
         }
      }

   }

   public void onAttachedToLayoutParams(CoordinatorLayout.LayoutParams var1) {
      Intrinsics.checkNotNullParameter(var1, "params");
      super.onAttachedToLayoutParams(var1);
      this.viewRef = null;
      this.parentRef = null;
   }

   public void onDetachedFromLayoutParams() {
      super.onDetachedFromLayoutParams();
      this.viewRef = null;
      this.parentRef = null;
   }

   public boolean onInterceptTouchEvent(CoordinatorLayout var1, View var2, MotionEvent var3) {
      Intrinsics.checkNotNullParameter(var1, "parent");
      Intrinsics.checkNotNullParameter(var2, "child");
      Intrinsics.checkNotNullParameter(var3, "event");
      int var4 = var3.getAction();
      boolean var5 = true;
      if (var4 == 0) {
         if (var3.getY() > var2.getY() && var3.getY() < var2.getY() + (float)this.dragControlHeight && var3.getX() > var2.getX() + (float)this.dragControlMarginHorizontal && var3.getX() < var2.getX() + (float)var2.getWidth() - (float)this.dragControlMarginHorizontal) {
            this.canDrag = true;
            this.yTouchDown = var3.getY();
            this.heightTouchDown = var2.getHeight();
            return false;
         }

         this.canDrag = false;
      }

      if (var3.getAction() == 3 || var3.getAction() == 1) {
         this.canDrag = false;
      }

      if (!this.canDrag) {
         var5 = super.onInterceptTouchEvent(var1, var2, var3);
      }

      return var5;
   }

   public boolean onLayoutChild(CoordinatorLayout var1, View var2, int var3) {
      Intrinsics.checkNotNullParameter(var1, "parent");
      Intrinsics.checkNotNullParameter(var2, "child");
      boolean var4 = super.onLayoutChild(var1, var2, var3);
      if (this.parentRef == null) {
         this.parentRef = new WeakReference(var1);
      }

      if (this.viewRef == null) {
         this.viewRef = new WeakReference(var2);
         if (this.defaultHeight < 0) {
            this.defaultHeight = var1.getHeight() / 2;
         }

         this.updateViewHeight(this.defaultHeight);
      }

      return var4;
   }

   public boolean onTouchEvent(CoordinatorLayout var1, View var2, MotionEvent var3) {
      Intrinsics.checkNotNullParameter(var1, "parent");
      Intrinsics.checkNotNullParameter(var2, "child");
      Intrinsics.checkNotNullParameter(var3, "event");
      if (var3.getAction() == 0) {
         if (var3.getY() > var2.getY() && var3.getY() < var2.getY() + (float)this.dragControlHeight && var3.getX() > var2.getX() + (float)this.dragControlMarginHorizontal && var3.getX() < var2.getX() + (float)var2.getWidth() - (float)this.dragControlMarginHorizontal) {
            this.canDrag = true;
            this.yTouchDown = var3.getY();
            this.heightTouchDown = var2.getHeight();
            return true;
         }

         this.canDrag = false;
      }

      if (this.canDrag && var3.getAction() == 2) {
         this.updateViewHeight((int)((float)this.heightTouchDown - (var3.getY() - this.yTouchDown)));
      }

      if (var3.getAction() == 3 || var3.getAction() == 1) {
         this.canDrag = false;
      }

      return super.onTouchEvent(var1, var2, var3);
   }

   public final void setCurrentHeight(int var1) {
      this.updateViewHeight(var1);
   }

   public final void setDefaultHeight(int var1) {
      this.defaultHeight = var1;
   }

   public final void setDragControlHeight(int var1) {
      this.dragControlHeight = var1;
   }

   public final void setDragControlMarginHorizontal(int var1) {
      this.dragControlMarginHorizontal = var1;
   }

   public final void setMinHeight(int var1) {
      int var2;
      WeakReference var3;
      label18: {
         var3 = this.parentRef;
         if (var3 != null) {
            CoordinatorLayout var4 = (CoordinatorLayout)var3.get();
            if (var4 != null) {
               var2 = var4.getHeight();
               break label18;
            }
         }

         var2 = 0;
      }

      this.minHeight = RangesKt.coerceAtMost(var1, var2);
      var3 = this.viewRef;
      if (var3 != null) {
         View var5 = (View)var3.get();
         if (var5 != null) {
            this.updateViewHeight(var5.getHeight());
         }
      }

   }

   public final void setSlideCallback(Function1<? super Integer, Unit> var1) {
      this.slideCallback = var1;
   }

   @Metadata(
      d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"},
      d2 = {"Lcom/tpln/view/widget/behavior/HeightDragBehavior$Companion;", "", "()V", "from", "Lcom/tpln/view/widget/behavior/HeightDragBehavior;", "view", "Landroid/view/View;", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      public final HeightDragBehavior from(View var1) {
         Intrinsics.checkNotNullParameter(var1, "view");
         ViewGroup.LayoutParams var2 = var1.getLayoutParams();
         if (var2 instanceof CoordinatorLayout.LayoutParams) {
            CoordinatorLayout.Behavior var3 = ((CoordinatorLayout.LayoutParams)var2).getBehavior();
            if (var3 instanceof HeightDragBehavior) {
               return (HeightDragBehavior)var3;
            } else {
               throw new IllegalArgumentException("The view is not associated with HeightDragBehavior".toString());
            }
         } else {
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout".toString());
         }
      }
   }
}
