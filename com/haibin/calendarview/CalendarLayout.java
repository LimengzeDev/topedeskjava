package com.haibin.calendarview;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.View.MeasureSpec;
import android.view.animation.LinearInterpolator;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.view.R.id;
import com.tpln.view.R.styleable;

public class CalendarLayout extends LinearLayout {
   private static final int ACTIVE_POINTER = 1;
   private static final int CALENDAR_SHOW_MODE_BOTH_MONTH_WEEK_VIEW = 0;
   private static final int CALENDAR_SHOW_MODE_ONLY_MONTH_VIEW = 2;
   private static final int CALENDAR_SHOW_MODE_ONLY_WEEK_VIEW = 1;
   private static final int GESTURE_MODE_DEFAULT = 0;
   private static final int GESTURE_MODE_DISABLED = 2;
   private static final int INVALID_POINTER = -1;
   private static final int STATUS_EXPAND = 0;
   private static final int STATUS_SHRINK = 1;
   private float downY;
   private boolean isAnimating = false;
   private boolean isRet = true;
   private boolean isWeekView;
   private int mActivePointerId;
   private int mCalendarShowMode;
   CalendarView mCalendarView;
   ViewGroup mContentView;
   private int mContentViewId;
   private int mContentViewTranslateY;
   private int mDefaultStatus;
   private CalendarViewDelegate mDelegate;
   private int mGestureMode;
   private int mItemHeight;
   private float mLastX;
   private float mLastY;
   private int mMaximumVelocity;
   MonthViewPager mMonthView;
   private VelocityTracker mVelocityTracker;
   private int mViewPagerTranslateY = 0;
   WeekBar mWeekBar;
   WeekViewPager mWeekPager;
   YearViewPager mYearView;

   public CalendarLayout(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.setOrientation(1);
      TypedArray var4 = var1.obtainStyledAttributes(var2, styleable.CalendarLayout);
      this.mContentViewId = var4.getResourceId(styleable.CalendarLayout_calendar_content_view_id, 0);
      this.mDefaultStatus = var4.getInt(styleable.CalendarLayout_default_status, 0);
      this.mCalendarShowMode = var4.getInt(styleable.CalendarLayout_calendar_show_mode, 0);
      this.mGestureMode = var4.getInt(styleable.CalendarLayout_gesture_mode, 0);
      var4.recycle();
      this.mVelocityTracker = VelocityTracker.obtain();
      ViewConfiguration var3 = ViewConfiguration.get(var1);
      var3.getScaledTouchSlop();
      this.mMaximumVelocity = var3.getScaledMaximumFlingVelocity();
   }

   private int getCalendarViewHeight() {
      int var1;
      int var2;
      if (this.mMonthView.getVisibility() == 0) {
         var1 = this.mDelegate.getWeekBarHeight();
         var2 = this.mMonthView.getHeight();
      } else {
         var1 = this.mDelegate.getWeekBarHeight();
         var2 = this.mDelegate.getCalendarItemHeight();
      }

      return var1 + var2;
   }

   private int getPointerIndex(MotionEvent var1, int var2) {
      var2 = var1.findPointerIndex(var2);
      if (var2 == -1) {
         this.mActivePointerId = -1;
      }

      return var2;
   }

   private void hideWeek(boolean var1) {
      if (var1) {
         this.onShowMonthView();
      }

      this.mWeekPager.setVisibility(8);
      this.mMonthView.setVisibility(0);
   }

   private void initCalendarPosition(Calendar var1) {
      this.updateSelectPosition(CalendarUtil.getMonthViewStartDiff(var1, this.mDelegate.getWeekStart()) + var1.getDay() - 1);
   }

   private void onShowMonthView() {
      if (this.mMonthView.getVisibility() != 0) {
         CalendarViewDelegate var1 = this.mDelegate;
         if (var1 != null && var1.mViewChangeListener != null && this.isWeekView) {
            this.mDelegate.mViewChangeListener.onViewChange(true);
         }

      }
   }

   private void onShowWeekView() {
      if (this.mWeekPager.getVisibility() != 0) {
         CalendarViewDelegate var1 = this.mDelegate;
         if (var1 != null && var1.mViewChangeListener != null && !this.isWeekView) {
            this.mDelegate.mViewChangeListener.onViewChange(false);
         }

      }
   }

   private void showWeek() {
      this.onShowWeekView();
      WeekViewPager var1 = this.mWeekPager;
      if (var1 != null && var1.getAdapter() != null) {
         this.mWeekPager.getAdapter().notifyDataSetChanged();
         this.mWeekPager.setVisibility(0);
      }

      this.mMonthView.setVisibility(8);
   }

   private void translationViewPager() {
      float var1 = this.mContentView.getTranslationY() * 1.0F / (float)this.mContentViewTranslateY;
      this.mMonthView.setTranslationY((float)this.mViewPagerTranslateY * var1);
   }

   public boolean dispatchTouchEvent(MotionEvent var1) {
      if (this.isAnimating) {
         return super.dispatchTouchEvent(var1);
      } else if (this.mGestureMode == 2) {
         return super.dispatchTouchEvent(var1);
      } else {
         if (this.mYearView != null) {
            CalendarView var4 = this.mCalendarView;
            if (var4 != null && var4.getVisibility() != 8) {
               ViewGroup var5 = this.mContentView;
               if (var5 != null && var5.getVisibility() == 0) {
                  int var3 = this.mCalendarShowMode;
                  if (var3 != 2 && var3 != 1) {
                     if (this.mYearView.getVisibility() != 0 && !this.mDelegate.isShowYearSelectedLayout) {
                        var3 = var1.getAction();
                        float var2 = var1.getY();
                        if (var3 == 2 && var2 - this.mLastY > 0.0F && this.mContentView.getTranslationY() == (float)(-this.mContentViewTranslateY) && this.isScrollTop()) {
                           this.requestDisallowInterceptTouchEvent(false);
                           return super.dispatchTouchEvent(var1);
                        }

                        return super.dispatchTouchEvent(var1);
                     }

                     return super.dispatchTouchEvent(var1);
                  }

                  return super.dispatchTouchEvent(var1);
               }
            }
         }

         return super.dispatchTouchEvent(var1);
      }
   }

   public boolean expand() {
      return this.expand(240);
   }

   public boolean expand(int var1) {
      if (!this.isAnimating && this.mCalendarShowMode != 1 && this.mContentView != null) {
         if (this.mMonthView.getVisibility() != 0) {
            this.mWeekPager.setVisibility(8);
            this.onShowMonthView();
            this.isWeekView = false;
            this.mMonthView.setVisibility(0);
         }

         ViewGroup var2 = this.mContentView;
         ObjectAnimator var3 = ObjectAnimator.ofFloat(var2, "translationY", new float[]{var2.getTranslationY(), 0.0F});
         var3.setDuration((long)var1);
         var3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            final CalendarLayout this$0;

            {
               this.this$0 = var1;
            }

            public void onAnimationUpdate(ValueAnimator var1) {
               float var2 = (Float)var1.getAnimatedValue() * 1.0F / (float)this.this$0.mContentViewTranslateY;
               this.this$0.mMonthView.setTranslationY((float)this.this$0.mViewPagerTranslateY * var2);
               this.this$0.isAnimating = true;
            }
         });
         var3.addListener(new AnimatorListenerAdapter(this) {
            final CalendarLayout this$0;

            {
               this.this$0 = var1;
            }

            public void onAnimationEnd(Animator var1) {
               super.onAnimationEnd(var1);
               this.this$0.isAnimating = false;
               if (this.this$0.mGestureMode == 2) {
                  this.this$0.requestLayout();
               }

               this.this$0.hideWeek(true);
               if (this.this$0.mDelegate.mViewChangeListener != null && this.this$0.isWeekView) {
                  this.this$0.mDelegate.mViewChangeListener.onViewChange(true);
               }

               this.this$0.isWeekView = false;
            }
         });
         var3.start();
         return true;
      } else {
         return false;
      }
   }

   public void hideCalendarView() {
      CalendarView var1 = this.mCalendarView;
      if (var1 != null) {
         var1.setVisibility(8);
         if (!this.isExpand()) {
            this.expand(0);
         }

         this.requestLayout();
      }
   }

   final void hideContentView() {
      ViewGroup var1 = this.mContentView;
      if (var1 != null) {
         var1.animate().translationY((float)(this.getHeight() - this.mMonthView.getHeight())).setDuration(220L).setInterpolator(new LinearInterpolator()).setListener(new AnimatorListenerAdapter(this) {
            final CalendarLayout this$0;

            {
               this.this$0 = var1;
            }

            public void onAnimationEnd(Animator var1) {
               super.onAnimationEnd(var1);
               this.this$0.mContentView.setVisibility(4);
               this.this$0.mContentView.clearAnimation();
            }
         });
      }
   }

   final void initStatus() {
      if ((this.mDefaultStatus == 1 || this.mCalendarShowMode == 1) && this.mCalendarShowMode != 2) {
         if (this.mContentView == null) {
            this.mWeekPager.setVisibility(0);
            this.mMonthView.setVisibility(8);
            return;
         }

         this.post(new Runnable(this) {
            final CalendarLayout this$0;

            {
               this.this$0 = var1;
            }

            public void run() {
               ValueAnimator var1 = ValueAnimator.ofFloat(new float[]{this.this$0.mContentView.getTranslationY(), (float)(-this.this$0.mContentViewTranslateY)});
               var1.setDuration(0L);
               var1.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                  final <undefinedtype> this$1;

                  {
                     this.this$1 = var1;
                  }

                  public void onAnimationUpdate(ValueAnimator var1) {
                     float var2 = (Float)var1.getAnimatedValue() * 1.0F / (float)this.this$1.this$0.mContentViewTranslateY;
                     this.this$1.this$0.mMonthView.setTranslationY((float)this.this$1.this$0.mViewPagerTranslateY * var2);
                     this.this$1.this$0.isAnimating = true;
                  }
               });
               var1.addListener(new AnimatorListenerAdapter(this) {
                  final <undefinedtype> this$1;

                  {
                     this.this$1 = var1;
                  }

                  public void onAnimationEnd(Animator var1) {
                     super.onAnimationEnd(var1);
                     this.this$1.this$0.isAnimating = false;
                     this.this$1.this$0.isWeekView = true;
                     this.this$1.this$0.showWeek();
                     if (this.this$1.this$0.mDelegate != null && this.this$1.this$0.mDelegate.mViewChangeListener != null) {
                        this.this$1.this$0.mDelegate.mViewChangeListener.onViewChange(false);
                     }

                  }
               });
               var1.start();
            }
         });
      } else {
         if (this.mDelegate.mViewChangeListener == null) {
            return;
         }

         this.post(new Runnable(this) {
            final CalendarLayout this$0;

            {
               this.this$0 = var1;
            }

            public void run() {
               this.this$0.mDelegate.mViewChangeListener.onViewChange(true);
            }
         });
      }

   }

   public final boolean isExpand() {
      boolean var1;
      if (this.mMonthView.getVisibility() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   protected boolean isScrollTop() {
      ViewGroup var6 = this.mContentView;
      if (var6 instanceof CalendarScrollView) {
         return ((CalendarScrollView)var6).isScrollToTop();
      } else {
         boolean var5 = var6 instanceof RecyclerView;
         boolean var2 = true;
         boolean var1 = true;
         boolean var4 = true;
         boolean var3 = false;
         if (var5) {
            if (((RecyclerView)var6).computeVerticalScrollOffset() == 0) {
               var1 = var4;
            } else {
               var1 = false;
            }

            return var1;
         } else if (var6 instanceof AbsListView) {
            AbsListView var7 = (AbsListView)var6;
            var1 = var3;
            if (var7.getFirstVisiblePosition() == 0) {
               if (var7.getChildAt(0).getTop() == 0) {
                  var1 = var2;
               } else {
                  var1 = false;
               }
            }

            return var1;
         } else {
            if (var6.getScrollY() != 0) {
               var1 = false;
            }

            return var1;
         }
      }
   }

   protected void onFinishInflate() {
      super.onFinishInflate();
      this.mMonthView = (MonthViewPager)this.findViewById(id.vp_month);
      this.mWeekPager = (WeekViewPager)this.findViewById(id.vp_week);
      if (this.getChildCount() > 0) {
         this.mCalendarView = (CalendarView)this.getChildAt(0);
      }

      this.mContentView = (ViewGroup)this.findViewById(this.mContentViewId);
      this.mYearView = (YearViewPager)this.findViewById(id.selectLayout);
   }

   public boolean onInterceptTouchEvent(MotionEvent var1) {
      if (this.isAnimating) {
         return true;
      } else if (this.mGestureMode == 2) {
         return false;
      } else {
         if (this.mYearView != null) {
            CalendarView var8 = this.mCalendarView;
            if (var8 != null && var8.getVisibility() != 8) {
               ViewGroup var9 = this.mContentView;
               if (var9 != null && var9.getVisibility() == 0) {
                  int var6 = this.mCalendarShowMode;
                  if (var6 != 2 && var6 != 1) {
                     if (this.mYearView.getVisibility() != 0 && !this.mDelegate.isShowYearSelectedLayout) {
                        var6 = var1.getAction();
                        float var3 = var1.getY();
                        float var2 = var1.getX();
                        if (var6 != 0) {
                           if (var6 == 2) {
                              float var4 = var3 - this.mLastY;
                              float var5 = this.mLastX;
                              float var10;
                              var6 = (var10 = var4 - 0.0F) == 0.0F ? 0 : (var10 < 0.0F ? -1 : 1);
                              if (var6 < 0 && this.mContentView.getTranslationY() == (float)(-this.mContentViewTranslateY)) {
                                 return false;
                              }

                              float var11;
                              int var7 = (var11 = var4 - 0.0F) == 0.0F ? 0 : (var11 < 0.0F ? -1 : 1);
                              if (var7 > 0 && this.mContentView.getTranslationY() == (float)(-this.mContentViewTranslateY) && var3 >= (float)(this.mDelegate.getCalendarItemHeight() + this.mDelegate.getWeekBarHeight()) && !this.isScrollTop()) {
                                 return false;
                              }

                              if (var7 > 0 && this.mContentView.getTranslationY() == 0.0F && var3 >= (float)CalendarUtil.dipToPx(this.getContext(), 98.0F)) {
                                 return false;
                              }

                              if (Math.abs(var4) > Math.abs(var2 - var5) && (var7 > 0 && this.mContentView.getTranslationY() <= 0.0F || var6 < 0 && this.mContentView.getTranslationY() >= (float)(-this.mContentViewTranslateY))) {
                                 this.mLastY = var3;
                                 return true;
                              }
                           }
                        } else {
                           this.mActivePointerId = var1.getPointerId(var1.getActionIndex());
                           this.downY = var3;
                           this.mLastY = var3;
                           this.mLastX = var2;
                        }

                        return super.onInterceptTouchEvent(var1);
                     }

                     return super.onInterceptTouchEvent(var1);
                  }

                  return false;
               }
            }
         }

         return super.onInterceptTouchEvent(var1);
      }
   }

   protected void onMeasure(int var1, int var2) {
      if (this.isRet) {
         super.onMeasure(var1, var2);
      } else {
         int var4 = this.mDelegate.mIndexCalendar.getYear();
         int var3 = this.mDelegate.mIndexCalendar.getMonth();
         int var7 = CalendarUtil.dipToPx(this.getContext(), 1.0F) + this.mDelegate.getWeekBarHeight();
         int var5 = CalendarUtil.getMonthViewHeight(var4, var3, this.mDelegate.getCalendarItemHeight(), this.mDelegate.getWeekStart(), this.mDelegate.getMonthViewShowMode()) + var7;
         int var6 = MeasureSpec.getSize(var2);
         ViewGroup var8;
         if (this.mDelegate.isFullScreenCalendar()) {
            super.onMeasure(var1, var2);
            var2 = MeasureSpec.makeMeasureSpec(var6 - var7 - this.mDelegate.getCalendarItemHeight(), 1073741824);
            this.mContentView.measure(var1, var2);
            var8 = this.mContentView;
            var8.layout(var8.getLeft(), this.mContentView.getTop(), this.mContentView.getRight(), this.mContentView.getBottom());
         } else {
            if (var5 >= var6 && this.mMonthView.getHeight() > 0) {
               var3 = MeasureSpec.makeMeasureSpec(var5 + var7 + this.mDelegate.getWeekBarHeight(), 1073741824);
               var4 = var5;
            } else {
               var4 = var6;
               var3 = var2;
               if (var5 < var6) {
                  var4 = var6;
                  var3 = var2;
                  if (this.mMonthView.getHeight() > 0) {
                     var3 = MeasureSpec.makeMeasureSpec(var6, 1073741824);
                     var4 = var6;
                  }
               }
            }

            if (this.mCalendarShowMode != 2 && this.mCalendarView.getVisibility() != 8) {
               if (this.mGestureMode == 2 && !this.isAnimating) {
                  if (this.isExpand()) {
                     var2 = var5;
                  } else {
                     var4 -= var7;
                     var2 = this.mItemHeight;
                  }
               } else {
                  var4 -= var7;
                  var2 = this.mItemHeight;
               }
            } else if (this.mCalendarView.getVisibility() == 8) {
               var2 = 0;
            } else {
               var2 = this.mCalendarView.getHeight();
            }

            super.onMeasure(var1, var3);
            var2 = MeasureSpec.makeMeasureSpec(var4 - var2, 1073741824);
            this.mContentView.measure(var1, var2);
            var8 = this.mContentView;
            var8.layout(var8.getLeft(), this.mContentView.getTop(), this.mContentView.getRight(), this.mContentView.getBottom());
         }
      }
   }

   protected void onRestoreInstanceState(Parcelable var1) {
      Bundle var3 = (Bundle)var1;
      Parcelable var2 = var3.getParcelable("super");
      if (var3.getBoolean("isExpand")) {
         this.post(new Runnable(this) {
            final CalendarLayout this$0;

            {
               this.this$0 = var1;
            }

            public void run() {
               this.this$0.expand(0);
            }
         });
      } else {
         this.post(new Runnable(this) {
            final CalendarLayout this$0;

            {
               this.this$0 = var1;
            }

            public void run() {
               this.this$0.shrink(0);
            }
         });
      }

      super.onRestoreInstanceState(var2);
   }

   protected Parcelable onSaveInstanceState() {
      Bundle var1 = new Bundle();
      var1.putParcelable("super", super.onSaveInstanceState());
      var1.putBoolean("isExpand", this.isExpand());
      return var1;
   }

   public boolean onTouchEvent(MotionEvent var1) {
      if (this.mGestureMode != 2) {
         int var5 = this.mCalendarShowMode;
         if (var5 != 2 && var5 != 1) {
            CalendarViewDelegate var6 = this.mDelegate;
            if (var6 == null) {
               return false;
            }

            if (var6.isShowYearSelectedLayout) {
               return false;
            }

            if (this.mContentView != null) {
               CalendarView var7 = this.mCalendarView;
               if (var7 != null && var7.getVisibility() != 8) {
                  var5 = var1.getAction();
                  float var2 = var1.getY();
                  this.mVelocityTracker.addMovement(var1);
                  if (var5 == 0) {
                     this.mActivePointerId = var1.getPointerId(var1.getActionIndex());
                     this.downY = var2;
                     this.mLastY = var2;
                     return true;
                  }

                  if (var5 != 1) {
                     if (var5 != 2) {
                        if (var5 != 3) {
                           if (var5 == 5) {
                              var5 = var1.getPointerId(var1.getActionIndex());
                              this.mActivePointerId = var5;
                              if (var5 == 0) {
                                 this.mLastY = var1.getY(var5);
                              }

                              return super.onTouchEvent(var1);
                           }

                           if (var5 != 6) {
                              return super.onTouchEvent(var1);
                           }
                        }

                        var5 = this.getPointerIndex(var1, this.mActivePointerId);
                        if (this.mActivePointerId != -1) {
                           this.mLastY = var1.getY(var5);
                        }
                     } else {
                        this.getPointerIndex(var1, this.mActivePointerId);
                        if (this.mActivePointerId == -1) {
                           this.mLastY = var2;
                           this.mActivePointerId = 1;
                        }

                        float var4 = var2 - this.mLastY;
                        float var10;
                        var5 = (var10 = var4 - 0.0F) == 0.0F ? 0 : (var10 < 0.0F ? -1 : 1);
                        if (var5 < 0 && this.mContentView.getTranslationY() == (float)(-this.mContentViewTranslateY)) {
                           this.mLastY = var2;
                           var1.setAction(0);
                           this.dispatchTouchEvent(var1);
                           this.mWeekPager.setVisibility(0);
                           this.mMonthView.setVisibility(4);
                           if (!this.isWeekView && this.mDelegate.mViewChangeListener != null) {
                              this.mDelegate.mViewChangeListener.onViewChange(false);
                           }

                           this.isWeekView = true;
                           return true;
                        }

                        this.hideWeek(false);
                        if (var4 > 0.0F && this.mContentView.getTranslationY() + var4 >= 0.0F) {
                           this.mContentView.setTranslationY(0.0F);
                           this.translationViewPager();
                           this.mLastY = var2;
                           return super.onTouchEvent(var1);
                        }

                        if (var5 < 0) {
                           float var3 = this.mContentView.getTranslationY();
                           var5 = this.mContentViewTranslateY;
                           if (var3 + var4 <= (float)(-var5)) {
                              this.mContentView.setTranslationY((float)(-var5));
                              this.translationViewPager();
                              this.mLastY = var2;
                              return super.onTouchEvent(var1);
                           }
                        }

                        ViewGroup var8 = this.mContentView;
                        var8.setTranslationY(var8.getTranslationY() + var4);
                        this.translationViewPager();
                        this.mLastY = var2;
                     }
                  } else {
                     VelocityTracker var9 = this.mVelocityTracker;
                     var9.computeCurrentVelocity(1000, (float)this.mMaximumVelocity);
                     var2 = var9.getYVelocity();
                     if (this.mContentView.getTranslationY() != 0.0F && this.mContentView.getTranslationY() != (float)this.mContentViewTranslateY) {
                        if (Math.abs(var2) >= 800.0F) {
                           if (var2 < 0.0F) {
                              this.shrink();
                           } else {
                              this.expand();
                           }

                           return super.onTouchEvent(var1);
                        }

                        if (var1.getY() - this.downY > 0.0F) {
                           this.expand();
                        } else {
                           this.shrink();
                        }
                     } else {
                        this.expand();
                     }
                  }

                  return super.onTouchEvent(var1);
               }
            }
         }
      }

      return false;
   }

   public void setModeBothMonthWeekView() {
      this.mCalendarShowMode = 0;
      this.requestLayout();
   }

   public void setModeOnlyMonthView() {
      this.mCalendarShowMode = 2;
      this.requestLayout();
   }

   public void setModeOnlyWeekView() {
      this.mCalendarShowMode = 1;
      this.requestLayout();
   }

   final void setup(CalendarViewDelegate var1) {
      this.mDelegate = var1;
      this.mItemHeight = var1.getCalendarItemHeight();
      Calendar var2;
      if (var1.mSelectedCalendar.isAvailable()) {
         var2 = var1.mSelectedCalendar;
      } else {
         var2 = var1.createCurrentDate();
      }

      this.initCalendarPosition(var2);
      this.updateContentViewTranslateY();
   }

   public void showCalendarView() {
      this.mCalendarView.setVisibility(0);
      this.requestLayout();
   }

   final void showContentView() {
      ViewGroup var1 = this.mContentView;
      if (var1 != null) {
         var1.setTranslationY((float)(this.getHeight() - this.mMonthView.getHeight()));
         this.mContentView.setVisibility(0);
         this.mContentView.animate().translationY(0.0F).setDuration(180L).setInterpolator(new LinearInterpolator()).setListener(new AnimatorListenerAdapter(this) {
            final CalendarLayout this$0;

            {
               this.this$0 = var1;
            }

            public void onAnimationEnd(Animator var1) {
               super.onAnimationEnd(var1);
            }
         });
      }
   }

   public boolean shrink() {
      return this.shrink(240);
   }

   public boolean shrink(int var1) {
      if (this.mGestureMode == 2) {
         this.requestLayout();
      }

      boolean var6 = this.isAnimating;
      boolean var5 = false;
      boolean var4 = var5;
      if (!var6) {
         ViewGroup var7 = this.mContentView;
         if (var7 == null) {
            var4 = var5;
         } else {
            float var3 = var7.getTranslationY();
            float var2 = (float)(-this.mContentViewTranslateY);
            var4 = true;
            ValueAnimator var8 = ValueAnimator.ofFloat(new float[]{var3, var2});
            var8.setDuration((long)var1);
            var8.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
               final CalendarLayout this$0;

               {
                  this.this$0 = var1;
               }

               public void onAnimationUpdate(ValueAnimator var1) {
                  float var2 = (Float)var1.getAnimatedValue() * 1.0F / (float)this.this$0.mContentViewTranslateY;
                  this.this$0.mMonthView.setTranslationY((float)this.this$0.mViewPagerTranslateY * var2);
                  this.this$0.isAnimating = true;
               }
            });
            var8.addListener(new AnimatorListenerAdapter(this) {
               final CalendarLayout this$0;

               {
                  this.this$0 = var1;
               }

               public void onAnimationEnd(Animator var1) {
                  super.onAnimationEnd(var1);
                  this.this$0.isAnimating = false;
                  this.this$0.showWeek();
                  this.this$0.isWeekView = true;
               }
            });
            var8.start();
         }
      }

      return var4;
   }

   final void updateCalendarItemHeight() {
      this.mItemHeight = this.mDelegate.getCalendarItemHeight();
      if (this.mContentView != null) {
         Calendar var1 = this.mDelegate.mIndexCalendar;
         this.updateSelectWeek(CalendarUtil.getWeekFromDayInMonth(var1, this.mDelegate.getWeekStart()));
         if (this.mDelegate.getMonthViewShowMode() == 0) {
            this.mContentViewTranslateY = this.mItemHeight * 5;
         } else {
            this.mContentViewTranslateY = CalendarUtil.getMonthViewHeight(var1.getYear(), var1.getMonth(), this.mItemHeight, this.mDelegate.getWeekStart()) - this.mItemHeight;
         }

         this.translationViewPager();
         this.mWeekPager.getVisibility();
      }
   }

   void updateContentViewTranslateY() {
      Calendar var1 = this.mDelegate.mIndexCalendar;
      if (this.mDelegate.getMonthViewShowMode() == 0) {
         this.mContentViewTranslateY = this.mItemHeight * 5;
      } else {
         this.mContentViewTranslateY = CalendarUtil.getMonthViewHeight(var1.getYear(), var1.getMonth(), this.mItemHeight, this.mDelegate.getWeekStart()) - this.mItemHeight;
      }

      this.mWeekPager.getVisibility();
   }

   final void updateSelectPosition(int var1) {
      this.mViewPagerTranslateY = ((var1 + 7) / 7 - 1) * this.mItemHeight;
   }

   final void updateSelectWeek(int var1) {
      this.mViewPagerTranslateY = (var1 - 1) * this.mItemHeight;
   }

   public interface CalendarScrollView {
      boolean isScrollToTop();
   }
}
