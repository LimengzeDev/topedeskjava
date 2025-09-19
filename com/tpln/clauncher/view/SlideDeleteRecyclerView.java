package com.tpln.clauncher.view;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0012\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u0010\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0018H\u0002J\u0010\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0018H\u0016J\u0010\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0018H\u0017R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"},
   d2 = {"Lcom/tpln/clauncher/view/SlideDeleteRecyclerView;", "Landroidx/recyclerview/widget/RecyclerView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mGestureDetector", "Landroid/view/GestureDetector;", "mItem", "Landroid/view/ViewGroup;", "mLastX", "", "mLastY", "mScrollMode", "mScroller", "Landroid/widget/Scroller;", "computeScroll", "", "dispatchTouchEvent", "", "ev", "Landroid/view/MotionEvent;", "getSelectItem", "e", "onInterceptTouchEvent", "onTouchEvent", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class SlideDeleteRecyclerView extends RecyclerView {
   private GestureDetector mGestureDetector;
   private ViewGroup mItem;
   private float mLastX;
   private float mLastY;
   private int mScrollMode;
   private Scroller mScroller;

   public SlideDeleteRecyclerView(Context var1) {
      Intrinsics.checkNotNullParameter(var1, "context");
      this(var1, (AttributeSet)null, 0, 6, (DefaultConstructorMarker)null);
   }

   public SlideDeleteRecyclerView(Context var1, AttributeSet var2) {
      Intrinsics.checkNotNullParameter(var1, "context");
      this(var1, var2, 0, 4, (DefaultConstructorMarker)null);
   }

   public SlideDeleteRecyclerView(Context var1, AttributeSet var2, int var3) {
      Intrinsics.checkNotNullParameter(var1, "context");
      super(var1, var2, var3);
      this.mScroller = new Scroller(var1);
      this.mGestureDetector = new GestureDetector(var1, (GestureDetector.OnGestureListener)(new GestureDetector.SimpleOnGestureListener(this) {
         final SlideDeleteRecyclerView this$0;

         {
            this.this$0 = var1;
         }

         public boolean onDoubleTap(MotionEvent var1) {
            Intrinsics.checkNotNullParameter(var1, "e");
            return false;
         }

         public boolean onDown(MotionEvent var1) {
            return super.onDown(var1);
         }

         public boolean onSingleTapUp(MotionEvent var1) {
            ViewGroup var3 = this.this$0.mItem;
            if (var3 != null) {
               SlideDeleteRecyclerView var2 = this.this$0;
               if (var3.getScrollX() != 0) {
                  var2.mScroller.startScroll(var3.getScrollX(), 0, -var3.getScrollX(), 0);
               }

               var2.invalidate();
            }

            return super.onSingleTapUp(var1);
         }
      }));
   }

   // $FF: synthetic method
   public SlideDeleteRecyclerView(Context var1, AttributeSet var2, int var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 2) != 0) {
         var2 = null;
      }

      if ((var4 & 4) != 0) {
         var3 = 0;
      }

      this(var1, var2, var3);
   }

   private final void getSelectItem(MotionEvent var1) {
      Rect var8 = new Rect();
      this.mItem = null;
      ViewGroup var9 = (ViewGroup)this;
      int var5 = var9.getChildCount();
      if (var5 > 0) {
         int var2 = 0;

         while(true) {
            int var3 = var2 + 1;
            View var7 = var9.getChildAt(var2);
            Intrinsics.checkNotNullExpressionValue(var7, "getChildAt(index)");
            if (var7.getVisibility() != 8) {
               var7.getHitRect(var8);
               if (var8.contains((int)var1.getX(), (int)var1.getY())) {
                  ViewGroup var11;
                  if (var7 instanceof ViewGroup) {
                     var11 = (ViewGroup)var7;
                  } else {
                     var11 = null;
                  }

                  if (var11 != null) {
                     var2 = var11.getChildCount();
                  } else {
                     var2 = 0;
                  }

                  if (var2 > 1) {
                     var8.bottom = var8.top;
                     if (var11 != null) {
                        int var6 = var11.getChildCount();
                        if (var6 > 0) {
                           var2 = 0;

                           while(true) {
                              int var4 = var2 + 1;
                              View var10 = var11.getChildAt(var2);
                              Intrinsics.checkNotNullExpressionValue(var10, "getChildAt(index)");
                              var8.bottom += var10.getHeight();
                              if (var8.contains((int)var1.getX(), (int)var1.getY())) {
                                 if (var10 instanceof ViewGroup) {
                                    var11 = (ViewGroup)var10;
                                 } else {
                                    var11 = null;
                                 }

                                 if (var11 != null) {
                                    var7 = var11.getChildAt(0);
                                 } else {
                                    var7 = null;
                                 }

                                 if (var7 instanceof ViewGroup) {
                                    var11 = (ViewGroup)var7;
                                 } else {
                                    var11 = null;
                                 }

                                 this.mItem = var11;
                                 break;
                              }

                              if (var4 >= var6) {
                                 break;
                              }

                              var2 = var4;
                           }
                        }
                     }
                  } else {
                     if (var11 != null) {
                        var7 = var11.getChildAt(0);
                     } else {
                        var7 = null;
                     }

                     if (var7 instanceof ViewGroup) {
                        var11 = (ViewGroup)var7;
                     } else {
                        var11 = null;
                     }

                     this.mItem = var11;
                     if (var11 instanceof FrameLayout) {
                        if (var11 != null) {
                           var7 = var11.getChildAt(0);
                        } else {
                           var7 = null;
                        }

                        if (var7 instanceof ViewGroup) {
                           var11 = (ViewGroup)var7;
                        } else {
                           var11 = null;
                        }

                        this.mItem = var11;
                     }
                  }
               }
            }

            if (var3 >= var5) {
               break;
            }

            var2 = var3;
         }
      }

   }

   public void computeScroll() {
      if (this.mScroller.computeScrollOffset()) {
         ViewGroup var1 = this.mItem;
         if (var1 != null) {
            var1.scrollTo(this.mScroller.getCurrX(), this.mScroller.getCurrY());
         }

         this.postInvalidate();
      }

   }

   public boolean dispatchTouchEvent(MotionEvent var1) {
      this.mGestureDetector.onTouchEvent(var1);
      return super.dispatchTouchEvent(var1);
   }

   public boolean onInterceptTouchEvent(MotionEvent var1) {
      Intrinsics.checkNotNullParameter(var1, "e");
      if (var1.getAction() == 0) {
         this.getSelectItem(var1);
         this.mLastX = var1.getX();
         this.mLastY = var1.getY();
         this.mScrollMode = 0;
      }

      return super.onInterceptTouchEvent(var1);
   }

   public boolean onTouchEvent(MotionEvent var1) {
      Intrinsics.checkNotNullParameter(var1, "e");
      int var4 = var1.getAction();
      if (var4 != 0) {
         if (var4 == 2) {
            if (this.mScrollMode == 0) {
               float var2 = Math.abs(var1.getX() - this.mLastX);
               float var3 = Math.abs(var1.getY() - this.mLastY);
               boolean var6;
               if (var2 == var3) {
                  var6 = true;
               } else {
                  var6 = false;
               }

               if (var6) {
                  if (var2 == 0.0F) {
                     var6 = true;
                  } else {
                     var6 = false;
                  }

                  if (var6) {
                     return super.onTouchEvent(var1);
                  }
               }

               byte var7;
               if (var2 > var3) {
                  var7 = -1;
               } else {
                  var7 = 0;
               }

               this.mScrollMode = var7;
            }

            if (this.mScrollMode < 0) {
               ViewGroup var5 = this.mItem;
               if (var5 != null) {
                  var4 = var5.getChildAt(var5.getChildCount() - 1).getWidth();
                  if (var1.getX() - this.mLastX < 0.0F) {
                     if (var5.getScrollX() == 0) {
                        this.mScroller.startScroll(0, 0, var4, 0);
                     }
                  } else if (var1.getX() - this.mLastX > 0.0F && var5.getScrollX() != 0) {
                     this.mScroller.startScroll(var5.getScrollX(), 0, -var5.getScrollX(), 0);
                  }

                  this.invalidate();
               }

               this.mLastX = var1.getX();
               return true;
            }
         }

         return super.onTouchEvent(var1);
      } else {
         return true;
      }
   }
}
