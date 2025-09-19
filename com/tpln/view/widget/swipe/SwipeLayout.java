package com.tpln.view.widget.swipe;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.View.MeasureSpec;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import com.tpln.view.R;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b<\u0018\u0000 r2\u00020\u0001:\bqrstuvwxB%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000e\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\u001fJ\u0010\u00108\u001a\u0002062\u0006\u00109\u001a\u00020:H\u0002J\u0010\u0010;\u001a\u00020\f2\u0006\u0010<\u001a\u00020=H\u0014J\u0006\u0010>\u001a\u000206J\u0012\u0010?\u001a\u0002062\b\b\u0002\u0010@\u001a\u00020\fH\u0002J\u0010\u0010A\u001a\u0002062\b\b\u0002\u0010@\u001a\u00020\fJ\u0010\u0010B\u001a\u0002062\b\b\u0002\u0010@\u001a\u00020\fJ\u0010\u0010C\u001a\u0002062\b\b\u0002\u0010@\u001a\u00020\fJ\u0010\u0010D\u001a\u0002062\b\b\u0002\u0010@\u001a\u00020\fJ\u0010\u0010E\u001a\u0002062\b\b\u0002\u0010@\u001a\u00020\fJ\b\u0010F\u001a\u000206H\u0016J\u0010\u0010G\u001a\u0002062\u0006\u00109\u001a\u00020:H\u0002J\u0010\u0010H\u001a\u0002062\u0006\u0010I\u001a\u00020\nH\u0002J\u0010\u0010J\u001a\u0002062\u0006\u0010I\u001a\u00020\nH\u0002J\u0018\u0010K\u001a\u0002062\u0006\u0010I\u001a\u00020\n2\u0006\u0010L\u001a\u00020#H\u0002J\b\u0010M\u001a\u00020=H\u0014J\u0012\u0010N\u001a\u00020=2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u0010N\u001a\u00020=2\u0006\u0010<\u001a\u00020=H\u0014J\u0010\u0010O\u001a\u00020\u00072\u0006\u0010P\u001a\u00020\u0007H\u0002J\u0006\u0010Q\u001a\u00020\fJ\b\u0010R\u001a\u00020\fH\u0002J\u0006\u0010S\u001a\u00020\fJ\u0006\u0010T\u001a\u00020\fJ\u0006\u0010U\u001a\u00020\fJ\u0018\u0010V\u001a\u00020\f2\u0006\u0010W\u001a\u00020\u00072\u0006\u0010X\u001a\u00020\u0007H\u0002J\u0018\u0010Y\u001a\u00020\f2\u0006\u0010W\u001a\u00020\u00072\u0006\u0010X\u001a\u00020\u0007H\u0002J\b\u0010Z\u001a\u000206H\u0014J\u0010\u0010[\u001a\u00020\f2\u0006\u00109\u001a\u00020:H\u0016J0\u0010\\\u001a\u0002062\u0006\u0010]\u001a\u00020\f2\u0006\u0010^\u001a\u00020\u00072\u0006\u0010_\u001a\u00020\u00072\u0006\u0010`\u001a\u00020\u00072\u0006\u0010a\u001a\u00020\u0007H\u0015J\u0018\u0010b\u001a\u0002062\u0006\u0010c\u001a\u00020\u00072\u0006\u0010d\u001a\u00020\u0007H\u0015J\u0010\u0010e\u001a\u00020\f2\u0006\u00109\u001a\u00020:H\u0017J\u0012\u0010f\u001a\u0002062\b\b\u0002\u0010@\u001a\u00020\fH\u0002J\u0010\u0010g\u001a\u0002062\b\b\u0002\u0010@\u001a\u00020\fJ\u0010\u0010h\u001a\u0002062\b\b\u0002\u0010@\u001a\u00020\fJ\b\u0010i\u001a\u000206H\u0002J\u0010\u0010j\u001a\u0002062\b\b\u0002\u0010@\u001a\u00020\fJ\u0010\u0010k\u001a\u0002062\b\b\u0002\u0010@\u001a\u00020\fJ\u0010\u0010l\u001a\u0002062\u0006\u00109\u001a\u00020:H\u0002J\u000e\u0010m\u001a\u0002062\u0006\u00107\u001a\u00020\u001fJ\b\u0010n\u001a\u000206H\u0002J\u0010\u0010o\u001a\u0002062\u0006\u0010p\u001a\u00020\u0007H\u0002R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\n \u0019*\u0004\u0018\u00010\u00180\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u001f0\u001ej\b\u0012\u0004\u0012\u00020\u001f` X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\n0\u001ej\b\u0012\u0004\u0012\u00020\n` X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\"\u001a\u00020#X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u000e\u0010(\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010+\u001a\u00020\f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b,\u0010\u000eR$\u0010.\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u000e\u00103\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006y"},
   d2 = {"Lcom/tpln/view/widget/swipe/SwipeLayout;", "Landroid/view/ViewGroup;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "activeMenu", "Landroid/view/View;", "autoClose", "", "getAutoClose", "()Z", "setAutoClose", "(Z)V", "autoClosePending", "contentView", "designer", "Lcom/tpln/view/widget/swipe/SwipeLayout$Designer;", "downX", "downY", "dragger", "Landroidx/customview/widget/ViewDragHelper;", "kotlin.jvm.PlatformType", "initDesigner", "isDragging", "leftMenu", "listeners", "Ljava/util/ArrayList;", "Lcom/tpln/view/widget/swipe/SwipeLayout$Listener;", "Lkotlin/collections/ArrayList;", "matchParentChildren", "onScreen", "", "getOnScreen$view_release", "()F", "setOnScreen$view_release", "(F)V", "openState", "preview", "rightMenu", "swipeEnable", "getSwipeEnable$view_release", "value", "swipeFlags", "getSwipeFlags", "()I", "setSwipeFlags", "(I)V", "touchSlop", "velocity", "addListener", "", "listener", "checkCanDrag", "ev", "Landroid/view/MotionEvent;", "checkLayoutParams", "p", "Landroid/view/ViewGroup$LayoutParams;", "clearListeners", "closeActiveMenu", "animate", "closeEndMenu", "closeLeftMenu", "closeMenu", "closeRightMenu", "closeStartMenu", "computeScroll", "detectAlwaysInTapRegion", "dispatchOnMenuClosed", "menuView", "dispatchOnMenuOpened", "dispatchOnSwipe", "offset", "generateDefaultLayoutParams", "generateLayoutParams", "getAbsoluteDirection", "direction", "isEndMenuOpened", "isLayoutRTL", "isLeftMenuOpened", "isRightMenuOpened", "isStartMenuOpened", "isTouchContent", "x", "y", "isTouchMenu", "onDetachedFromWindow", "onInterceptTouchEvent", "onLayout", "changed", "left", "top", "right", "bottom", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "onTouchEvent", "openActiveMenu", "openEndMenu", "openLeftMenu", "openPreview", "openRightMenu", "openStartMenu", "processTouchEvent", "removeListener", "setContentViewOffset", "updateMenuState", "activeState", "ClassicDesigner", "Companion", "Designer", "LayoutParams", "Listener", "OverlayDesigner", "ParallaxDesigner", "ViewDragCallback", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class SwipeLayout extends ViewGroup {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final int END = 4098;
   private static final int FLAG_IS_CLOSING = 4;
   private static final int FLAG_IS_OPENED = 1;
   private static final int FLAG_IS_OPENING = 2;
   public static final int LEFT = 1;
   private static final int PREVIEW_END = 4;
   private static final int PREVIEW_LEFT = 1;
   private static final int PREVIEW_NONE = 0;
   private static final int PREVIEW_RIGHT = 2;
   private static final int PREVIEW_START = 3;
   public static final int RELATIVE_LAYOUT_DIRECTION = 4096;
   public static final int RIGHT = 2;
   public static final int START = 4097;
   public static final int STATE_DRAGGING = 1;
   public static final int STATE_IDLE = 0;
   public static final int STATE_SETTLING = 2;
   private static final ThreadLocal<Map<String, Constructor<Designer>>> designerConstructors = new ThreadLocal();
   public Map<Integer, View> _$_findViewCache;
   private View activeMenu;
   private boolean autoClose;
   private boolean autoClosePending;
   private View contentView;
   private final Designer designer;
   private int downX;
   private int downY;
   private final ViewDragHelper dragger;
   private boolean initDesigner;
   private boolean isDragging;
   private View leftMenu;
   private final ArrayList<Listener> listeners;
   private final ArrayList<View> matchParentChildren;
   private float onScreen;
   private int openState;
   private int preview;
   private View rightMenu;
   private int swipeFlags;
   private final int touchSlop;
   private final int velocity;

   public SwipeLayout(Context var1) {
      Intrinsics.checkNotNullParameter(var1, "context");
      this(var1, (AttributeSet)null, 0, 6, (DefaultConstructorMarker)null);
   }

   public SwipeLayout(Context var1, AttributeSet var2) {
      Intrinsics.checkNotNullParameter(var1, "context");
      this(var1, var2, 0, 4, (DefaultConstructorMarker)null);
   }

   public SwipeLayout(Context var1, AttributeSet var2, int var3) {
      Intrinsics.checkNotNullParameter(var1, "context");
      this._$_findViewCache = (Map)(new LinkedHashMap());
      super(var1, var2, var3);
      this.matchParentChildren = new ArrayList(1);
      this.touchSlop = ViewConfiguration.get(var1).getScaledTouchSlop();
      this.velocity = ViewConfiguration.get(var1).getScaledMinimumFlingVelocity();
      this.dragger = ViewDragHelper.create((ViewGroup)this, (ViewDragHelper.Callback)(new ViewDragCallback(this)));
      this.listeners = new ArrayList();
      this.swipeFlags = 3;
      Designer var4;
      if (var2 != null) {
         TypedArray var5 = var1.obtainStyledAttributes(var2, R.styleable.SwipeLayout);
         Intrinsics.checkNotNullExpressionValue(var5, "context.obtainStyledAttr… R.styleable.SwipeLayout)");
         this.preview = var5.getInt(R.styleable.SwipeLayout_preview, this.preview);
         this.autoClose = var5.getBoolean(R.styleable.SwipeLayout_autoClose, this.autoClose);
         var4 = SwipeLayout.Designer.Companion.parseDesigner(var1, var5.getString(R.styleable.SwipeLayout_designer));
         var5.recycle();
      } else {
         var4 = null;
      }

      Designer var6 = var4;
      if (var4 == null) {
         var6 = (Designer)(new ClassicDesigner());
      }

      this.designer = var6;
   }

   // $FF: synthetic method
   public SwipeLayout(Context var1, AttributeSet var2, int var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 2) != 0) {
         var2 = null;
      }

      if ((var4 & 4) != 0) {
         var3 = 0;
      }

      this(var1, var2, var3);
   }

   private final void checkCanDrag(MotionEvent var1) {
      if (!this.isDragging) {
         int var3 = (int)var1.getX() - this.downX;
         int var4 = (int)var1.getY() - this.downY;
         int var2 = -this.touchSlop;
         boolean var9 = true;
         boolean var8 = true;
         boolean var7 = true;
         boolean var11;
         if (var3 < var2 && Math.abs(var3) > Math.abs(var4)) {
            var11 = true;
         } else {
            var11 = false;
         }

         boolean var12;
         if (var3 > this.touchSlop && var3 > Math.abs(var4)) {
            var12 = true;
         } else {
            var12 = false;
         }

         int var5 = this.getAbsoluteDirection(this.swipeFlags);
         boolean var13;
         if ((var5 & 1) != 0) {
            var13 = true;
         } else {
            var13 = false;
         }

         boolean var14;
         if ((var5 & 2) != 0) {
            var14 = true;
         } else {
            var14 = false;
         }

         int var6 = this.openState;
         if ((var6 & 1) != 1 && (var6 & 2) != 2) {
            View var10;
            if (var12 && var14) {
               var10 = this.leftMenu;
               this.activeMenu = var10;
               if (var10 == null) {
                  var7 = false;
               }

               this.isDragging = var7;
            } else if (var11 && var13) {
               var10 = this.rightMenu;
               this.activeMenu = var10;
               if (var10 != null) {
                  var7 = var9;
               } else {
                  var7 = false;
               }

               this.isDragging = var7;
            }
         } else if (this.isTouchContent(this.downX, this.downY)) {
            this.isDragging = true;
         } else if (this.isTouchMenu(this.downX, this.downY)) {
            var7 = var8;
            if (!var11) {
               if (var12) {
                  var7 = var8;
               } else {
                  var7 = false;
               }
            }

            this.isDragging = var7;
         }

         if (this.isDragging) {
            var1 = MotionEvent.obtain(var1);
            var1.setAction(0);
            this.dragger.processTouchEvent(var1);
         }

      }
   }

   private final void closeActiveMenu(boolean var1) {
      View var2 = this.activeMenu;
      if (var2 == null) {
         this.openState = 0;
      } else {
         View var3 = this.contentView;
         if (var3 != null) {
            if (var2 != null) {
               if (var1) {
                  this.openState |= 4;
                  this.dragger.smoothSlideViewTo(var3, this.getPaddingLeft(), var3.getTop());
               } else {
                  ViewCompat.offsetLeftAndRight(var3, -var3.getLeft() + this.getPaddingLeft());
                  this.dispatchOnSwipe(var2, 0.0F);
                  this.updateMenuState(0);
               }

               this.invalidate();
            }
         }
      }
   }

   // $FF: synthetic method
   static void closeActiveMenu$default(SwipeLayout var0, boolean var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = true;
      }

      var0.closeActiveMenu(var1);
   }

   // $FF: synthetic method
   public static void closeEndMenu$default(SwipeLayout var0, boolean var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = true;
      }

      var0.closeEndMenu(var1);
   }

   // $FF: synthetic method
   public static void closeLeftMenu$default(SwipeLayout var0, boolean var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = true;
      }

      var0.closeLeftMenu(var1);
   }

   // $FF: synthetic method
   public static void closeMenu$default(SwipeLayout var0, boolean var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = true;
      }

      var0.closeMenu(var1);
   }

   // $FF: synthetic method
   public static void closeRightMenu$default(SwipeLayout var0, boolean var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = true;
      }

      var0.closeRightMenu(var1);
   }

   // $FF: synthetic method
   public static void closeStartMenu$default(SwipeLayout var0, boolean var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = true;
      }

      var0.closeStartMenu(var1);
   }

   private final void detectAlwaysInTapRegion(MotionEvent var1) {
      int var2 = (int)(var1.getX() - (float)this.downX);
      int var3 = (int)(var1.getY() - (float)this.downY);
      int var4 = this.touchSlop;
      if (var2 * var2 + var3 * var3 > var4 * var4) {
         this.autoClosePending = false;
      }

   }

   private final void dispatchOnMenuClosed(View var1) {
      if ((this.openState & 1) == 1) {
         Iterator var2 = CollectionsKt.asReversedMutable((List)this.listeners).iterator();

         while(var2.hasNext()) {
            ((Listener)var2.next()).onMenuClosed(var1);
         }
      }

      this.openState = 0;
   }

   private final void dispatchOnMenuOpened(View var1) {
      if ((this.openState & 1) == 0) {
         Iterator var2 = CollectionsKt.asReversedMutable((List)this.listeners).iterator();

         while(var2.hasNext()) {
            ((Listener)var2.next()).onMenuOpened(var1);
         }
      }

      this.openState = 1;
   }

   private final void dispatchOnSwipe(View var1, float var2) {
      this.onScreen = var2;
      Iterator var3 = CollectionsKt.asReversedMutable((List)this.listeners).iterator();

      while(var3.hasNext()) {
         ((Listener)var3.next()).onSwipe(var1, var2);
      }

   }

   private final int getAbsoluteDirection(int var1) {
      int var2 = var1;
      if ((var1 & 4096) > 0) {
         label22: {
            label21: {
               if ((var1 & 4097) == 4097) {
                  var1 &= -4098;
                  var2 = var1;
                  if (this.isLayoutRTL()) {
                     break label21;
                  }
               } else {
                  var2 = var1;
                  if ((var1 & 4098) != 4098) {
                     break label22;
                  }

                  var2 = var1 & -4099;
                  var1 = var2;
                  if (!this.isLayoutRTL()) {
                     break label21;
                  }
               }

               var2 |= 1;
               break label22;
            }

            var2 = var1 | 2;
         }

         var2 &= -4097;
      }

      return var2;
   }

   private final boolean isLayoutRTL() {
      int var1 = ViewCompat.getLayoutDirection((View)this);
      boolean var2 = true;
      if (var1 != 1) {
         var2 = false;
      }

      return var2;
   }

   private final boolean isTouchContent(int var1, int var2) {
      View var3 = this.contentView;
      return var3 == null ? false : Intrinsics.areEqual((Object)var3, (Object)this.dragger.findTopChildUnder(var1, var2));
   }

   private final boolean isTouchMenu(int var1, int var2) {
      View var3 = this.activeMenu;
      return var3 == null ? false : Intrinsics.areEqual((Object)var3, (Object)this.dragger.findTopChildUnder(var1, var2));
   }

   private final void openActiveMenu(boolean var1) {
      View var5 = this.activeMenu;
      if (var5 == null) {
         this.openState = 0;
      } else {
         View var4 = this.contentView;
         if (var4 != null) {
            if (var5 != null) {
               int var2;
               int var3;
               if (Intrinsics.areEqual((Object)var5, (Object)this.leftMenu)) {
                  var2 = var5.getWidth();
                  var3 = this.getPaddingLeft();
               } else {
                  var2 = -var5.getWidth();
                  var3 = this.getPaddingLeft();
               }

               var2 += var3;
               if (var1) {
                  this.openState |= 2;
                  this.dragger.smoothSlideViewTo(var4, var2, var4.getTop());
                  this.invalidate();
               } else {
                  ViewCompat.offsetLeftAndRight(var4, var2 - var4.getLeft());
                  this.dispatchOnSwipe(var5, 1.0F);
                  this.updateMenuState(0);
                  this.requestLayout();
               }

            }
         }
      }
   }

   // $FF: synthetic method
   static void openActiveMenu$default(SwipeLayout var0, boolean var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = true;
      }

      var0.openActiveMenu(var1);
   }

   // $FF: synthetic method
   public static void openEndMenu$default(SwipeLayout var0, boolean var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = true;
      }

      var0.openEndMenu(var1);
   }

   // $FF: synthetic method
   public static void openLeftMenu$default(SwipeLayout var0, boolean var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = true;
      }

      var0.openLeftMenu(var1);
   }

   private final void openPreview() {
      int var1 = this.preview;
      View var2;
      if (var1 != 1) {
         if (var1 != 2) {
            if (var1 != 3) {
               if (var1 != 4) {
                  var2 = null;
               } else if (this.isLayoutRTL()) {
                  var2 = this.leftMenu;
               } else {
                  var2 = this.rightMenu;
               }
            } else if (this.isLayoutRTL()) {
               var2 = this.rightMenu;
            } else {
               var2 = this.leftMenu;
            }
         } else {
            var2 = this.rightMenu;
         }
      } else {
         var2 = this.leftMenu;
      }

      this.activeMenu = var2;
      this.openActiveMenu(false);
   }

   // $FF: synthetic method
   public static void openRightMenu$default(SwipeLayout var0, boolean var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = true;
      }

      var0.openRightMenu(var1);
   }

   // $FF: synthetic method
   public static void openStartMenu$default(SwipeLayout var0, boolean var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = true;
      }

      var0.openStartMenu(var1);
   }

   private final void processTouchEvent(MotionEvent var1) {
      int var2 = var1.getActionMasked();
      if (var2 != 0) {
         if (var2 != 1) {
            if (var2 == 2) {
               boolean var3 = this.isDragging;
               this.checkCanDrag(var1);
               if (this.isDragging) {
                  this.dragger.processTouchEvent(var1);
               }

               if (!var3 && this.isDragging) {
                  this.requestDisallowInterceptTouchEvent(true);
                  MotionEvent var4 = MotionEvent.obtain(var1);
                  var4.setAction(3);
                  super.onTouchEvent(var4);
               }

               this.detectAlwaysInTapRegion(var1);
               return;
            }

            if (var2 != 3) {
               if (this.isDragging) {
                  this.dragger.processTouchEvent(var1);
               }

               return;
            }
         }

         if (this.isDragging) {
            this.dragger.processTouchEvent(var1);
            this.isDragging = false;
            this.requestDisallowInterceptTouchEvent(false);
         }

         if (this.autoClosePending) {
            closeActiveMenu$default(this, false, 1, (Object)null);
         }

         this.autoClosePending = false;
      } else {
         this.downX = (int)var1.getX();
         var2 = (int)var1.getY();
         this.downY = var2;
         if (this.autoClose || this.isTouchContent(this.downX, var2)) {
            this.autoClosePending = true;
         }
      }

   }

   private final void setContentViewOffset() {
      View var3 = this.contentView;
      if (var3 != null) {
         View var4 = this.activeMenu;
         if (var4 != null) {
            float var1;
            if (Intrinsics.areEqual((Object)var4, (Object)this.leftMenu)) {
               var1 = (float)(var3.getLeft() - this.getPaddingLeft()) / (float)var4.getWidth();
               this.designer.onLayout(var4, this.getPaddingLeft(), this.getPaddingTop(), var3.getLeft(), this.getBottom() - this.getPaddingBottom());
            } else {
               var1 = (float)(this.getRight() - this.getLeft() - this.getPaddingRight() - var3.getRight()) / (float)var4.getWidth();
               this.designer.onLayout(var4, var3.getRight(), this.getPaddingTop(), this.getRight() - this.getLeft() - this.getPaddingRight(), this.getBottom() - this.getPaddingBottom());
            }

            boolean var2;
            if (this.onScreen == var1) {
               var2 = true;
            } else {
               var2 = false;
            }

            if (!var2) {
               this.dispatchOnSwipe(var4, var1);
            }

         }
      }
   }

   private final void updateMenuState(int var1) {
      View var3 = this.activeMenu;
      if (var3 != null) {
         Iterator var2 = CollectionsKt.asReversedMutable((List)this.listeners).iterator();

         while(var2.hasNext()) {
            ((Listener)var2.next()).onSwipeStateChanged(var3, var1);
         }

         if (var1 == 0) {
            boolean var4;
            if (this.onScreen == 1.0F) {
               var4 = true;
            } else {
               var4 = false;
            }

            if (var4) {
               this.dispatchOnMenuOpened(var3);
            } else {
               this.dispatchOnMenuClosed(var3);
            }
         }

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

   public final void addListener(Listener var1) {
      Intrinsics.checkNotNullParameter(var1, "listener");
      this.listeners.add(var1);
   }

   protected boolean checkLayoutParams(ViewGroup.LayoutParams var1) {
      Intrinsics.checkNotNullParameter(var1, "p");
      boolean var2;
      if (var1 instanceof LayoutParams && super.checkLayoutParams(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public final void clearListeners() {
      this.listeners.clear();
   }

   public final void closeEndMenu(boolean var1) {
      if (this.isLayoutRTL()) {
         this.closeLeftMenu(var1);
      } else {
         this.closeRightMenu(var1);
      }

   }

   public final void closeLeftMenu(boolean var1) {
      View var2 = this.activeMenu;
      if (var2 != null) {
         if (Intrinsics.areEqual((Object)var2, (Object)this.leftMenu)) {
            this.closeActiveMenu(var1);
         }

      }
   }

   public final void closeMenu(boolean var1) {
      this.closeActiveMenu(var1);
   }

   public final void closeRightMenu(boolean var1) {
      View var2 = this.activeMenu;
      if (var2 != null) {
         if (Intrinsics.areEqual((Object)var2, (Object)this.rightMenu)) {
            this.closeActiveMenu(var1);
         }

      }
   }

   public final void closeStartMenu(boolean var1) {
      if (this.isLayoutRTL()) {
         this.closeRightMenu(var1);
      } else {
         this.closeLeftMenu(var1);
      }

   }

   public void computeScroll() {
      if (this.dragger.continueSettling(true)) {
         ViewCompat.postInvalidateOnAnimation((View)this);
      }

   }

   protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
      return (ViewGroup.LayoutParams)(new LayoutParams(-1, -1));
   }

   public ViewGroup.LayoutParams generateLayoutParams(AttributeSet var1) {
      Context var2 = this.getContext();
      Intrinsics.checkNotNullExpressionValue(var2, "context");
      return (ViewGroup.LayoutParams)(new LayoutParams(var2, var1));
   }

   protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams var1) {
      Intrinsics.checkNotNullParameter(var1, "p");
      if (!(var1 instanceof LayoutParams)) {
         var1 = (ViewGroup.LayoutParams)(new LayoutParams(var1));
      } else {
         var1 = (ViewGroup.LayoutParams)(new LayoutParams((LayoutParams)var1));
      }

      return var1;
   }

   public final boolean getAutoClose() {
      return this.autoClose;
   }

   public final float getOnScreen$view_release() {
      return this.onScreen;
   }

   public final boolean getSwipeEnable$view_release() {
      boolean var1;
      if ((this.swipeFlags & 3) != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final int getSwipeFlags() {
      return this.swipeFlags;
   }

   public final boolean isEndMenuOpened() {
      boolean var1;
      if (this.isLayoutRTL()) {
         var1 = this.isLeftMenuOpened();
      } else {
         var1 = this.isRightMenuOpened();
      }

      return var1;
   }

   public final boolean isLeftMenuOpened() {
      View var3 = this.activeMenu;
      boolean var2 = false;
      if (var3 == null) {
         return false;
      } else {
         boolean var1 = var2;
         if (Intrinsics.areEqual((Object)var3, (Object)this.leftMenu)) {
            var1 = var2;
            if ((this.openState & 1) == 1) {
               var1 = true;
            }
         }

         return var1;
      }
   }

   public final boolean isRightMenuOpened() {
      View var3 = this.activeMenu;
      boolean var2 = false;
      if (var3 == null) {
         return false;
      } else {
         boolean var1 = var2;
         if (Intrinsics.areEqual((Object)var3, (Object)this.rightMenu)) {
            var1 = var2;
            if ((this.openState & 1) == 1) {
               var1 = true;
            }
         }

         return var1;
      }
   }

   public final boolean isStartMenuOpened() {
      boolean var1;
      if (this.isLayoutRTL()) {
         var1 = this.isRightMenuOpened();
      } else {
         var1 = this.isLeftMenuOpened();
      }

      return var1;
   }

   protected void onDetachedFromWindow() {
      if ((this.openState & 4) == 4) {
         this.dragger.abort();
         View var1 = this.contentView;
         if (var1 != null) {
            this.onScreen = 0.0F;
            ViewCompat.offsetLeftAndRight(var1, this.getPaddingLeft() - var1.getLeft());
         }
      }

      super.onDetachedFromWindow();
   }

   public boolean onInterceptTouchEvent(MotionEvent var1) {
      Intrinsics.checkNotNullParameter(var1, "ev");
      this.processTouchEvent(var1);
      return this.isDragging;
   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      if (this.isInEditMode()) {
         this.openPreview();
      }

      int var6 = this.getPaddingLeft();
      int var8 = var4 - var2 - this.getPaddingRight();
      int var7 = this.getPaddingTop();
      var5 = var5 - var3 - this.getPaddingBottom();
      var4 = 0;

      View var12;
      for(int var9 = this.getChildCount(); var4 < var9; ++var4) {
         var12 = this.getChildAt(var4);
         if (var12.getVisibility() != 8) {
            int var11 = var12.getMeasuredWidth();
            int var10 = var12.getMeasuredHeight();
            ViewGroup.LayoutParams var13 = var12.getLayoutParams();
            Objects.requireNonNull(var13, "null cannot be cast to non-null type com.tpln.view.widget.swipe.SwipeLayout.LayoutParams");
            LayoutParams var14 = (LayoutParams)var13;
            var2 = ViewCompat.getLayoutDirection((View)this);
            var2 = GravityCompat.getAbsoluteGravity(var14.getGravity(), var2);
            var3 = var14.getGravity() & 112;
            var2 &= 7;
            if (var2 != 3) {
               if (var2 != 5) {
                  var2 = var6;
               } else {
                  var2 = var8 + var11;
               }
            } else {
               var2 = var6 - var11;
            }

            if (var3 != 16) {
               if (var3 != 80) {
                  var3 = var7;
               } else {
                  var3 = var5 - var10;
               }
            } else {
               var3 = (var5 - var7 - var10) / 2 + var7;
            }

            var12.layout(var2, var3, var11 + var2, var10 + var3);
         }
      }

      var12 = this.contentView;
      if (var12 != null) {
         View var15 = this.activeMenu;
         if (var15 != null) {
            var2 = (int)((float)var15.getWidth() * this.onScreen);
            if (!Intrinsics.areEqual((Object)var15, (Object)this.leftMenu)) {
               var2 = -var2;
            }

            ViewCompat.offsetLeftAndRight(var12, var2);
         }

         var15 = this.leftMenu;
         if (var15 != null) {
            this.designer.onLayout(var15, var6, var7, var12.getLeft(), var5);
         }

         var15 = this.rightMenu;
         if (var15 != null) {
            this.designer.onLayout(var15, var12.getRight(), var7, var8, var5);
         }
      }

   }

   protected void onMeasure(int var1, int var2) {
      int var11 = this.getChildCount();
      boolean var4;
      if (MeasureSpec.getMode(var1) == 1073741824 && MeasureSpec.getMode(var2) == 1073741824) {
         var4 = false;
      } else {
         var4 = true;
      }

      this.matchParentChildren.clear();
      int var10 = 0;
      int var6 = 0;
      int var5 = 0;

      int var3;
      int var7;
      int var8;
      int var9;
      View var12;
      ViewGroup.LayoutParams var13;
      for(var3 = 0; var10 < var11; var3 = var7) {
         var12 = this.getChildAt(var10);
         var13 = var12.getLayoutParams();
         Objects.requireNonNull(var13, "null cannot be cast to non-null type com.tpln.view.widget.swipe.SwipeLayout.LayoutParams");
         LayoutParams var16 = (LayoutParams)var13;
         if (var16.getGravity() == 0) {
            this.contentView = var12;
         }

         var7 = GravityCompat.getAbsoluteGravity(var16.getGravity(), ViewCompat.getLayoutDirection(var12)) & 7;
         if (var7 != 3) {
            if (var7 == 5) {
               this.rightMenu = var12;
            }
         } else {
            this.leftMenu = var12;
         }

         var9 = var6;
         var8 = var5;
         var7 = var3;
         if (var12.getVisibility() != 8) {
            this.measureChild(var12, var1, var2);
            var6 = RangesKt.coerceAtLeast(var6, var12.getMeasuredWidth());
            var5 = RangesKt.coerceAtLeast(var5, var12.getMeasuredHeight());
            var3 = ViewGroup.combineMeasuredStates(var3, var12.getMeasuredState());
            var9 = var6;
            var8 = var5;
            var7 = var3;
            if (var4) {
               label81: {
                  if (var16.width != -1) {
                     var9 = var6;
                     var8 = var5;
                     var7 = var3;
                     if (var16.height != -1) {
                        break label81;
                     }
                  }

                  this.matchParentChildren.add(var12);
                  var7 = var3;
                  var8 = var5;
                  var9 = var6;
               }
            }
         }

         ++var10;
         var6 = var9;
         var5 = var8;
      }

      if (!this.initDesigner) {
         this.designer.onInit(this, this.leftMenu, this.rightMenu);
         this.initDesigner = true;
      }

      var9 = this.getPaddingLeft();
      var8 = this.getPaddingRight();
      int var14 = this.getPaddingTop();
      var7 = this.getPaddingBottom();
      this.setMeasuredDimension(ViewGroup.resolveSizeAndState(var6 + var9 + var8, var1, var3), ViewGroup.resolveSizeAndState(var5 + var14 + var7, var2, var3 << 16));
      var6 = this.matchParentChildren.size();
      if (var6 > 1) {
         for(var3 = 0; var3 < var6; ++var3) {
            Object var15 = this.matchParentChildren.get(var3);
            Intrinsics.checkNotNullExpressionValue(var15, "matchParentChildren[i]");
            var12 = (View)var15;
            var13 = var12.getLayoutParams();
            if (var13.width == -1) {
               var14 = MeasureSpec.makeMeasureSpec(RangesKt.coerceAtLeast(0, this.getMeasuredWidth() - this.getPaddingLeft() - this.getPaddingRight()), 1073741824);
            } else {
               var14 = ViewGroup.getChildMeasureSpec(var1, this.getPaddingLeft() + this.getPaddingRight(), var13.width);
            }

            if (var13.height == -1) {
               var5 = MeasureSpec.makeMeasureSpec(RangesKt.coerceAtLeast(0, this.getMeasuredHeight() - this.getPaddingTop() - this.getPaddingBottom()), 1073741824);
            } else {
               var5 = ViewGroup.getChildMeasureSpec(var2, this.getPaddingTop() + this.getPaddingBottom(), var13.height);
            }

            var12.measure(var14, var5);
         }
      }

   }

   public boolean onTouchEvent(MotionEvent var1) {
      Intrinsics.checkNotNullParameter(var1, "ev");
      this.processTouchEvent(var1);
      return true;
   }

   public final void openEndMenu(boolean var1) {
      if (this.isLayoutRTL()) {
         this.openLeftMenu(var1);
      } else {
         this.openRightMenu(var1);
      }

   }

   public final void openLeftMenu(boolean var1) {
      this.autoClosePending = false;
      this.activeMenu = this.leftMenu;
      this.openActiveMenu(var1);
   }

   public final void openRightMenu(boolean var1) {
      this.autoClosePending = false;
      this.activeMenu = this.rightMenu;
      this.openActiveMenu(var1);
   }

   public final void openStartMenu(boolean var1) {
      if (this.isLayoutRTL()) {
         this.openRightMenu(var1);
      } else {
         this.openLeftMenu(var1);
      }

   }

   public final void removeListener(Listener var1) {
      Intrinsics.checkNotNullParameter(var1, "listener");
      this.listeners.remove(var1);
   }

   public final void setAutoClose(boolean var1) {
      this.autoClose = var1;
   }

   public final void setOnScreen$view_release(float var1) {
      this.onScreen = var1;
   }

   public final void setSwipeFlags(int var1) {
      int var2 = this.getAbsoluteDirection(var1);
      if ((var2 & 3) == 0) {
         closeActiveMenu$default(this, false, 1, (Object)null);
      } else if ((var2 & 1) == 0) {
         closeRightMenu$default(this, false, 1, (Object)null);
      } else if ((var2 & 2) == 0) {
         closeLeftMenu$default(this, false, 1, (Object)null);
      }

      this.swipeFlags = var1;
   }

   @Metadata(
      d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J$\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0016J0\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rH\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"},
      d2 = {"Lcom/tpln/view/widget/swipe/SwipeLayout$ClassicDesigner;", "Lcom/tpln/view/widget/swipe/SwipeLayout$Designer;", "()V", "leftMenu", "Landroid/view/View;", "onInit", "", "parent", "Lcom/tpln/view/widget/swipe/SwipeLayout;", "rightMenu", "onLayout", "menuView", "left", "", "top", "right", "bottom", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class ClassicDesigner implements Designer {
      private View leftMenu;

      public void onInit(SwipeLayout var1, View var2, View var3) {
         Intrinsics.checkNotNullParameter(var1, "parent");
         this.leftMenu = var2;
         if (var2 != null) {
            var2.setVisibility(4);
         }

         if (var3 != null) {
            var3.setVisibility(4);
         }

      }

      public void onLayout(View var1, int var2, int var3, int var4, int var5) {
         Intrinsics.checkNotNullParameter(var1, "menuView");
         byte var6;
         if (var4 - var2 > 0) {
            var6 = 0;
         } else {
            var6 = 4;
         }

         var1.setVisibility(var6);
         if (Intrinsics.areEqual((Object)var1, (Object)this.leftMenu)) {
            var1.layout(var4 - var1.getWidth(), var1.getTop(), var4, var1.getBottom());
         } else {
            var1.layout(var2, var1.getTop(), var1.getWidth() + var2, var1.getBottom());
         }

      }
   }

   @Metadata(
      d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R&\u0010\u0014\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"},
      d2 = {"Lcom/tpln/view/widget/swipe/SwipeLayout$Companion;", "", "()V", "END", "", "FLAG_IS_CLOSING", "FLAG_IS_OPENED", "FLAG_IS_OPENING", "LEFT", "PREVIEW_END", "PREVIEW_LEFT", "PREVIEW_NONE", "PREVIEW_RIGHT", "PREVIEW_START", "RELATIVE_LAYOUT_DIRECTION", "RIGHT", "START", "STATE_DRAGGING", "STATE_IDLE", "STATE_SETTLING", "designerConstructors", "Ljava/lang/ThreadLocal;", "", "", "Ljava/lang/reflect/Constructor;", "Lcom/tpln/view/widget/swipe/SwipeLayout$Designer;", "view_release"},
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
   }

   @Metadata(
      d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010J$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H&J0\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\fH&¨\u0006\u0011"},
      d2 = {"Lcom/tpln/view/widget/swipe/SwipeLayout$Designer;", "", "onInit", "", "parent", "Lcom/tpln/view/widget/swipe/SwipeLayout;", "leftMenu", "Landroid/view/View;", "rightMenu", "onLayout", "menuView", "left", "", "top", "right", "bottom", "Companion", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public interface Designer {
      Companion Companion = SwipeLayout.Designer.Companion.$$INSTANCE;

      void onInit(SwipeLayout var1, View var2, View var3);

      void onLayout(View var1, int var2, int var3, int var4, int var5);

      @Metadata(
         d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b¨\u0006\t"},
         d2 = {"Lcom/tpln/view/widget/swipe/SwipeLayout$Designer$Companion;", "", "()V", "parseDesigner", "Lcom/tpln/view/widget/swipe/SwipeLayout$Designer;", "context", "Landroid/content/Context;", "name", "", "view_release"},
         k = 1,
         mv = {1, 6, 0},
         xi = 48
      )
      public static final class Companion {
         static final Companion $$INSTANCE = new Companion();

         private Companion() {
         }

         public final Designer parseDesigner(Context var1, String var2) {
            Intrinsics.checkNotNullParameter(var1, "context");
            CharSequence var4 = (CharSequence)var2;
            boolean var3;
            if (var4 != null && var4.length() != 0) {
               var3 = false;
            } else {
               var3 = true;
            }

            if (var3) {
               return null;
            } else {
               String var18 = var2;
               if (StringsKt.startsWith$default(var2, ".", false, 2, (Object)null)) {
                  StringBuilder var19 = new StringBuilder();
                  var19.append(var1.getPackageName());
                  var19.append(var2);
                  var18 = var19.toString();
               }

               Exception var10000;
               label63: {
                  Map var5;
                  boolean var10001;
                  try {
                     var5 = (Map)SwipeLayout.designerConstructors.get();
                  } catch (Exception var9) {
                     var10000 = var9;
                     var10001 = false;
                     break label63;
                  }

                  Map var14 = var5;
                  if (var5 == null) {
                     try {
                        LinkedHashMap var16 = new LinkedHashMap();
                        var14 = (Map)var16;
                     } catch (Exception var8) {
                        var10000 = var8;
                        var10001 = false;
                        break label63;
                     }
                  }

                  Class var11;
                  try {
                     if ((Constructor)var14.get(var18) != null) {
                        return null;
                     }

                     var11 = Class.forName(var18, false, var1.getClassLoader());
                  } catch (Exception var10) {
                     var10000 = var10;
                     var10001 = false;
                     break label63;
                  }

                  if (var11 != null) {
                     try {
                        Constructor var12 = var11.getConstructor();
                        var12.setAccessible(true);
                        var14.put(var18, var12);
                        return (Designer)var12.newInstance();
                     } catch (Exception var6) {
                        var10000 = var6;
                        var10001 = false;
                     }
                  } else {
                     try {
                        NullPointerException var15 = new NullPointerException("null cannot be cast to non-null type java.lang.Class<com.tpln.view.widget.swipe.SwipeLayout.Designer>");
                        throw var15;
                     } catch (Exception var7) {
                        var10000 = var7;
                        var10001 = false;
                     }
                  }
               }

               Exception var17 = var10000;
               StringBuilder var13 = new StringBuilder();
               var13.append("Could not inflate Designer subclass ");
               var13.append(var18);
               throw new RuntimeException(var13.toString(), (Throwable)var17);
            }
         }
      }
   }

   @Metadata(
      d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006B\u0017\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0002\u0010\nB\u001f\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0002\u0010\fB\u000f\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u0000¢\u0006\u0002\u0010\u000eB\u000f\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u0001¢\u0006\u0002\u0010\u000fR\u001a\u0010\u000b\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0014"},
      d2 = {"Lcom/tpln/view/widget/swipe/SwipeLayout$LayoutParams;", "Landroid/view/ViewGroup$LayoutParams;", "c", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "width", "", "height", "(II)V", "gravity", "(III)V", "source", "(Lcom/tpln/view/widget/swipe/SwipeLayout$LayoutParams;)V", "(Landroid/view/ViewGroup$LayoutParams;)V", "getGravity", "()I", "setGravity", "(I)V", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class LayoutParams extends ViewGroup.LayoutParams {
      private int gravity;

      public LayoutParams(int var1, int var2) {
         super(var1, var2);
      }

      public LayoutParams(int var1, int var2, int var3) {
         this(var1, var2);
         this.gravity = var3;
      }

      public LayoutParams(Context var1, AttributeSet var2) {
         Intrinsics.checkNotNullParameter(var1, "c");
         super(var1, var2);
         TypedArray var3 = var1.obtainStyledAttributes(var2, new int[]{16842931});
         Intrinsics.checkNotNullExpressionValue(var3, "c.obtainStyledAttributes…d.R.attr.layout_gravity))");
         this.gravity = var3.getInt(0, 0);
         var3.recycle();
      }

      public LayoutParams(ViewGroup.LayoutParams var1) {
         Intrinsics.checkNotNullParameter(var1, "source");
         super(var1);
      }

      public LayoutParams(LayoutParams var1) {
         Intrinsics.checkNotNullParameter(var1, "source");
         super((ViewGroup.LayoutParams)var1);
         this.gravity = var1.gravity;
      }

      public final int getGravity() {
         return this.gravity;
      }

      public final void setGravity(int var1) {
         this.gravity = var1;
      }
   }

   @Metadata(
      d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"},
      d2 = {"Lcom/tpln/view/widget/swipe/SwipeLayout$Listener;", "", "onMenuClosed", "", "menuView", "Landroid/view/View;", "onMenuOpened", "onSwipe", "swipeOffset", "", "onSwipeStateChanged", "newState", "", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public interface Listener {
      void onMenuClosed(View var1);

      void onMenuOpened(View var1);

      void onSwipe(View var1, float var2);

      void onSwipeStateChanged(View var1, int var2);

      @Metadata(
         k = 3,
         mv = {1, 6, 0},
         xi = 48
      )
      public static final class DefaultImpls {
         public static void onMenuClosed(Listener var0, View var1) {
            Intrinsics.checkNotNullParameter(var1, "menuView");
         }

         public static void onMenuOpened(Listener var0, View var1) {
            Intrinsics.checkNotNullParameter(var1, "menuView");
         }

         public static void onSwipe(Listener var0, View var1, float var2) {
            Intrinsics.checkNotNullParameter(var1, "menuView");
         }

         public static void onSwipeStateChanged(Listener var0, View var1, int var2) {
            Intrinsics.checkNotNullParameter(var1, "menuView");
         }
      }
   }

   @Metadata(
      d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J$\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0016J0\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rH\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"},
      d2 = {"Lcom/tpln/view/widget/swipe/SwipeLayout$OverlayDesigner;", "Lcom/tpln/view/widget/swipe/SwipeLayout$Designer;", "()V", "leftMenu", "Landroid/view/View;", "onInit", "", "parent", "Lcom/tpln/view/widget/swipe/SwipeLayout;", "rightMenu", "onLayout", "menuView", "left", "", "top", "right", "bottom", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class OverlayDesigner implements Designer {
      private View leftMenu;

      public void onInit(SwipeLayout var1, View var2, View var3) {
         Intrinsics.checkNotNullParameter(var1, "parent");
         this.leftMenu = var2;
         if (var2 != null) {
            var2.setVisibility(4);
         }

         if (var3 != null) {
            var3.setVisibility(4);
         }

      }

      public void onLayout(View var1, int var2, int var3, int var4, int var5) {
         Intrinsics.checkNotNullParameter(var1, "menuView");
         var5 = var4 - var2;
         byte var6;
         if (var5 > 0) {
            var6 = 0;
         } else {
            var6 = 4;
         }

         var1.setVisibility(var6);
         if (Intrinsics.areEqual((Object)var1, (Object)this.leftMenu)) {
            if (var5 == 0) {
               var1.layout(var2 - var1.getWidth(), var1.getTop(), var2, var1.getBottom());
            } else {
               var1.layout(var2, var1.getTop(), var1.getWidth() + var2, var1.getBottom());
            }
         } else if (var5 == 0) {
            var1.layout(var4, var1.getTop(), var1.getWidth() + var4, var1.getBottom());
         } else {
            var1.layout(var4 - var1.getWidth(), var1.getTop(), var4, var1.getBottom());
         }

      }
   }

   @Metadata(
      d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002J \u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002J$\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004H\u0016J0\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\nH\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"},
      d2 = {"Lcom/tpln/view/widget/swipe/SwipeLayout$ParallaxDesigner;", "Lcom/tpln/view/widget/swipe/SwipeLayout$Designer;", "()V", "leftMenu", "Landroid/view/View;", "layoutLeftMenu", "", "menuView", "Landroid/view/ViewGroup;", "left", "", "right", "layoutRightMenu", "onInit", "parent", "Lcom/tpln/view/widget/swipe/SwipeLayout;", "rightMenu", "onLayout", "top", "bottom", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class ParallaxDesigner implements Designer {
      private View leftMenu;

      private final void layoutLeftMenu(ViewGroup var1, int var2, int var3) {
         float var4 = (float)(var3 - var2) / (float)var1.getWidth();
         View var6 = var1.getChildAt(0);
         var2 = var1.getWidth();
         var6.layout(var2 - var6.getWidth(), var6.getTop(), var2, var6.getBottom());
         var3 = var1.getChildCount();

         View var7;
         for(var2 = 1; var2 < var3; var6 = var7) {
            var7 = var1.getChildAt(var2);
            int var5 = (int)((float)var6.getRight() - (float)var6.getWidth() * var4);
            var7.layout(var5 - var7.getWidth(), var7.getTop(), var5, var7.getBottom());
            ++var2;
         }

      }

      private final void layoutRightMenu(ViewGroup var1, int var2, int var3) {
         float var4 = (float)(var3 - var2) / (float)var1.getWidth();
         View var5 = var1.getChildAt(var1.getChildCount() - 1);
         var2 = var1.getWidth() - (int)((float)var5.getWidth() * var4);
         var5.layout(var2, var5.getTop(), var5.getWidth() + var2, var5.getBottom());

         View var6;
         for(var2 = var1.getChildCount() - 2; -1 < var2; var5 = var6) {
            var6 = var1.getChildAt(var2);
            var3 = (int)((float)var5.getLeft() - (float)var6.getWidth() * var4);
            var6.layout(var3, var6.getTop(), var6.getWidth() + var3, var6.getBottom());
            --var2;
         }

      }

      public void onInit(SwipeLayout var1, View var2, View var3) {
         Intrinsics.checkNotNullParameter(var1, "parent");
         this.leftMenu = var2;
         if (var2 != null) {
            var2.setVisibility(4);
         }

         if (var3 != null) {
            var3.setVisibility(4);
         }

      }

      public void onLayout(View var1, int var2, int var3, int var4, int var5) {
         Intrinsics.checkNotNullParameter(var1, "menuView");
         var5 = var4 - var2;
         byte var7;
         if (var5 > 0) {
            var7 = 0;
         } else {
            var7 = 4;
         }

         var1.setVisibility(var7);
         ViewGroup var6;
         if (Intrinsics.areEqual((Object)var1, (Object)this.leftMenu)) {
            if (var5 == 0) {
               var1.layout(var2 - var1.getWidth(), var1.getTop(), var2, var1.getBottom());
            } else {
               var1.layout(var4 - var1.getWidth(), var1.getTop(), var4, var1.getBottom());
               if (var1 instanceof ViewGroup) {
                  var6 = (ViewGroup)var1;
                  if (var6.getChildCount() > 1) {
                     this.layoutLeftMenu(var6, var2, var4);
                  }
               }
            }
         } else if (var5 == 0) {
            var1.layout(var4, var1.getTop(), var1.getWidth() + var4, var1.getBottom());
         } else {
            var1.layout(var4 - var1.getWidth(), var1.getTop(), var4, var1.getBottom());
            if (var1 instanceof ViewGroup) {
               var6 = (ViewGroup)var1;
               if (var6.getChildCount() > 0) {
                  this.layoutRightMenu(var6, var2, var4);
               }
            }
         }

      }
   }

   @Metadata(
      d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0016J \u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0004H\u0016J0\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0016J \u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0004H\u0016¨\u0006\u0018"},
      d2 = {"Lcom/tpln/view/widget/swipe/SwipeLayout$ViewDragCallback;", "Landroidx/customview/widget/ViewDragHelper$Callback;", "(Lcom/tpln/view/widget/swipe/SwipeLayout;)V", "clampViewPositionHorizontal", "", "child", "Landroid/view/View;", "left", "dx", "clampViewPositionVertical", "top", "dy", "onViewDragStateChanged", "", "state", "onViewPositionChanged", "onViewReleased", "releasedChild", "xvel", "", "yvel", "tryCaptureView", "", "pointerId", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   private final class ViewDragCallback extends ViewDragHelper.Callback {
      final SwipeLayout this$0;

      public ViewDragCallback(SwipeLayout var1) {
         this.this$0 = var1;
      }

      public int clampViewPositionHorizontal(View var1, int var2, int var3) {
         Intrinsics.checkNotNullParameter(var1, "child");
         View var4 = this.this$0.contentView;
         if (var4 == null) {
            return var1.getLeft();
         } else {
            View var5 = this.this$0.activeMenu;
            if (var5 == null) {
               return var1.getLeft();
            } else if (Intrinsics.areEqual((Object)var1, (Object)var4)) {
               if (Intrinsics.areEqual((Object)var5, (Object)this.this$0.leftMenu)) {
                  var2 = RangesKt.coerceIn(var2, this.this$0.getPaddingLeft(), var5.getWidth() + this.this$0.getPaddingLeft());
               } else {
                  var2 = RangesKt.coerceIn(var2, this.this$0.getPaddingLeft() - var5.getWidth(), this.this$0.getPaddingLeft());
               }

               return var2;
            } else {
               if (Intrinsics.areEqual((Object)var1, (Object)this.this$0.leftMenu)) {
                  ViewCompat.offsetLeftAndRight(var4, RangesKt.coerceIn(var4.getLeft() + var3, this.this$0.getPaddingLeft(), var1.getWidth() + this.this$0.getPaddingLeft()) - var4.getLeft());
               } else if (Intrinsics.areEqual((Object)var1, (Object)this.this$0.rightMenu)) {
                  ViewCompat.offsetLeftAndRight(var4, RangesKt.coerceIn(var4.getLeft() + var3, this.this$0.getPaddingLeft() - var1.getWidth(), this.this$0.getPaddingLeft()) - var4.getLeft());
               }

               return var1.getLeft();
            }
         }
      }

      public int clampViewPositionVertical(View var1, int var2, int var3) {
         Intrinsics.checkNotNullParameter(var1, "child");
         return var1.getTop();
      }

      public void onViewDragStateChanged(int var1) {
         this.this$0.updateMenuState(var1);
      }

      public void onViewPositionChanged(View var1, int var2, int var3, int var4, int var5) {
         Intrinsics.checkNotNullParameter(var1, "child");
         this.this$0.setContentViewOffset();
      }

      public void onViewReleased(View var1, float var2, float var3) {
         Intrinsics.checkNotNullParameter(var1, "releasedChild");
         var1 = this.this$0.activeMenu;
         if (var1 != null) {
            if (Intrinsics.areEqual((Object)var1, (Object)this.this$0.leftMenu)) {
               if (var2 > (float)this.this$0.velocity) {
                  SwipeLayout.openActiveMenu$default(this.this$0, false, 1, (Object)null);
               } else if (var2 < (float)(-this.this$0.velocity)) {
                  SwipeLayout.closeActiveMenu$default(this.this$0, false, 1, (Object)null);
               } else if (this.this$0.getOnScreen$view_release() > 0.5F) {
                  SwipeLayout.openActiveMenu$default(this.this$0, false, 1, (Object)null);
               } else {
                  SwipeLayout.closeActiveMenu$default(this.this$0, false, 1, (Object)null);
               }
            } else if (var2 < (float)(-this.this$0.velocity)) {
               SwipeLayout.openActiveMenu$default(this.this$0, false, 1, (Object)null);
            } else if (var2 > (float)this.this$0.velocity) {
               SwipeLayout.closeActiveMenu$default(this.this$0, false, 1, (Object)null);
            } else if (this.this$0.getOnScreen$view_release() > 0.5F) {
               SwipeLayout.openActiveMenu$default(this.this$0, false, 1, (Object)null);
            } else {
               SwipeLayout.closeActiveMenu$default(this.this$0, false, 1, (Object)null);
            }

         }
      }

      public boolean tryCaptureView(View var1, int var2) {
         Intrinsics.checkNotNullParameter(var1, "child");
         boolean var3;
         if (!this.this$0.getSwipeEnable$view_release() || !Intrinsics.areEqual((Object)var1, (Object)this.this$0.contentView) && !Intrinsics.areEqual((Object)var1, (Object)this.this$0.leftMenu) && !Intrinsics.areEqual((Object)var1, (Object)this.this$0.rightMenu)) {
            var3 = false;
         } else {
            var3 = true;
         }

         return var3;
      }
   }
}
