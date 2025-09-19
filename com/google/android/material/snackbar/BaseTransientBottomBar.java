package com.google.android.material.snackbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

public abstract class BaseTransientBottomBar<B extends BaseTransientBottomBar<B>> {
   static final int ANIMATION_DURATION = 250;
   static final int ANIMATION_FADE_DURATION = 180;
   private static final int ANIMATION_FADE_IN_DURATION = 150;
   private static final int ANIMATION_FADE_OUT_DURATION = 75;
   public static final int ANIMATION_MODE_FADE = 1;
   public static final int ANIMATION_MODE_SLIDE = 0;
   private static final float ANIMATION_SCALE_FROM_VALUE = 0.8F;
   public static final int LENGTH_INDEFINITE = -2;
   public static final int LENGTH_LONG = 0;
   public static final int LENGTH_SHORT = -1;
   static final int MSG_DISMISS = 1;
   static final int MSG_SHOW = 0;
   private static final int[] SNACKBAR_STYLE_ATTR;
   private static final String TAG;
   private static final boolean USE_OFFSET_API;
   static final Handler handler;
   private final AccessibilityManager accessibilityManager;
   private View anchorView;
   private final ViewTreeObserver.OnGlobalLayoutListener anchorViewLayoutListener;
   private boolean anchorViewLayoutListenerEnabled;
   private Behavior behavior;
   private final Runnable bottomMarginGestureInsetRunnable;
   private List<BaseCallback<B>> callbacks;
   private final com.google.android.material.snackbar.ContentViewCallback contentViewCallback;
   private final Context context;
   private int duration;
   private int extraBottomMarginAnchorView;
   private int extraBottomMarginGestureInset;
   private int extraBottomMarginWindowInset;
   private int extraLeftMarginWindowInset;
   private int extraRightMarginWindowInset;
   private boolean gestureInsetBottomIgnored;
   SnackbarManager.Callback managerCallback;
   private Rect originalMargins;
   private final ViewGroup targetParent;
   protected final SnackbarBaseLayout view;

   static {
      boolean var0;
      if (VERSION.SDK_INT >= 16 && VERSION.SDK_INT <= 19) {
         var0 = true;
      } else {
         var0 = false;
      }

      USE_OFFSET_API = var0;
      SNACKBAR_STYLE_ATTR = new int[]{R.attr.snackbarStyle};
      TAG = "BaseTransientBottomBar";
      handler = new Handler(Looper.getMainLooper(), new Handler.Callback() {
         public boolean handleMessage(Message var1) {
            int var2 = var1.what;
            if (var2 != 0) {
               if (var2 != 1) {
                  return false;
               } else {
                  ((BaseTransientBottomBar)var1.obj).hideView(var1.arg1);
                  return true;
               }
            } else {
               ((BaseTransientBottomBar)var1.obj).showView();
               return true;
            }
         }
      });
   }

   protected BaseTransientBottomBar(Context var1, ViewGroup var2, View var3, com.google.android.material.snackbar.ContentViewCallback var4) {
      this.anchorViewLayoutListenerEnabled = false;
      this.anchorViewLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener(this) {
         final BaseTransientBottomBar this$0;

         {
            this.this$0 = var1;
         }

         public void onGlobalLayout() {
            if (this.this$0.anchorViewLayoutListenerEnabled) {
               BaseTransientBottomBar var1 = this.this$0;
               var1.extraBottomMarginAnchorView = var1.calculateBottomMarginForAnchorView();
               this.this$0.updateMargins();
            }
         }
      };
      this.bottomMarginGestureInsetRunnable = new Runnable(this) {
         final BaseTransientBottomBar this$0;

         {
            this.this$0 = var1;
         }

         public void run() {
            if (this.this$0.view != null && this.this$0.context != null) {
               int var1 = this.this$0.getScreenHeight() - this.this$0.getViewAbsoluteBottom() + (int)this.this$0.view.getTranslationY();
               if (var1 >= this.this$0.extraBottomMarginGestureInset) {
                  return;
               }

               ViewGroup.LayoutParams var2 = this.this$0.view.getLayoutParams();
               if (!(var2 instanceof ViewGroup.MarginLayoutParams)) {
                  Log.w(BaseTransientBottomBar.TAG, "Unable to apply gesture inset because layout params are not MarginLayoutParams");
                  return;
               }

               ViewGroup.MarginLayoutParams var3 = (ViewGroup.MarginLayoutParams)var2;
               var3.bottomMargin += this.this$0.extraBottomMarginGestureInset - var1;
               this.this$0.view.requestLayout();
            }

         }
      };
      this.managerCallback = new SnackbarManager.Callback(this) {
         final BaseTransientBottomBar this$0;

         {
            this.this$0 = var1;
         }

         public void dismiss(int var1) {
            BaseTransientBottomBar.handler.sendMessage(BaseTransientBottomBar.handler.obtainMessage(1, var1, 0, this.this$0));
         }

         public void show() {
            BaseTransientBottomBar.handler.sendMessage(BaseTransientBottomBar.handler.obtainMessage(0, this.this$0));
         }
      };
      if (var2 != null) {
         if (var3 != null) {
            if (var4 != null) {
               this.targetParent = var2;
               this.contentViewCallback = var4;
               this.context = var1;
               ThemeEnforcement.checkAppCompatTheme(var1);
               SnackbarBaseLayout var5 = (SnackbarBaseLayout)LayoutInflater.from(var1).inflate(this.getSnackbarBaseLayoutResId(), var2, false);
               this.view = var5;
               if (var3 instanceof SnackbarContentLayout) {
                  ((SnackbarContentLayout)var3).updateActionTextColorAlphaIfNeeded(var5.getActionTextColorAlpha());
               }

               var5.addView(var3);
               ViewGroup.LayoutParams var6 = var5.getLayoutParams();
               if (var6 instanceof ViewGroup.MarginLayoutParams) {
                  ViewGroup.MarginLayoutParams var7 = (ViewGroup.MarginLayoutParams)var6;
                  this.originalMargins = new Rect(var7.leftMargin, var7.topMargin, var7.rightMargin, var7.bottomMargin);
               }

               ViewCompat.setAccessibilityLiveRegion(var5, 1);
               ViewCompat.setImportantForAccessibility(var5, 1);
               ViewCompat.setFitsSystemWindows(var5, true);
               ViewCompat.setOnApplyWindowInsetsListener(var5, new OnApplyWindowInsetsListener(this) {
                  final BaseTransientBottomBar this$0;

                  {
                     this.this$0 = var1;
                  }

                  public WindowInsetsCompat onApplyWindowInsets(View var1, WindowInsetsCompat var2) {
                     this.this$0.extraBottomMarginWindowInset = var2.getSystemWindowInsetBottom();
                     this.this$0.extraLeftMarginWindowInset = var2.getSystemWindowInsetLeft();
                     this.this$0.extraRightMarginWindowInset = var2.getSystemWindowInsetRight();
                     this.this$0.updateMargins();
                     return var2;
                  }
               });
               ViewCompat.setAccessibilityDelegate(var5, new AccessibilityDelegateCompat(this) {
                  final BaseTransientBottomBar this$0;

                  {
                     this.this$0 = var1;
                  }

                  public void onInitializeAccessibilityNodeInfo(View var1, AccessibilityNodeInfoCompat var2) {
                     super.onInitializeAccessibilityNodeInfo(var1, var2);
                     var2.addAction(1048576);
                     var2.setDismissable(true);
                  }

                  public boolean performAccessibilityAction(View var1, int var2, Bundle var3) {
                     if (var2 == 1048576) {
                        this.this$0.dismiss();
                        return true;
                     } else {
                        return super.performAccessibilityAction(var1, var2, var3);
                     }
                  }
               });
               this.accessibilityManager = (AccessibilityManager)var1.getSystemService("accessibility");
            } else {
               throw new IllegalArgumentException("Transient bottom bar must have non-null callback");
            }
         } else {
            throw new IllegalArgumentException("Transient bottom bar must have non-null content");
         }
      } else {
         throw new IllegalArgumentException("Transient bottom bar must have non-null parent");
      }
   }

   protected BaseTransientBottomBar(ViewGroup var1, View var2, com.google.android.material.snackbar.ContentViewCallback var3) {
      this(var1.getContext(), var1, var2, var3);
   }

   private void animateViewOut(int var1) {
      if (this.view.getAnimationMode() == 1) {
         this.startFadeOutAnimation(var1);
      } else {
         this.startSlideOutAnimation(var1);
      }

   }

   private int calculateBottomMarginForAnchorView() {
      View var3 = this.anchorView;
      if (var3 == null) {
         return 0;
      } else {
         int[] var2 = new int[2];
         var3.getLocationOnScreen(var2);
         int var1 = var2[1];
         var2 = new int[2];
         this.targetParent.getLocationOnScreen(var2);
         return var2[1] + this.targetParent.getHeight() - var1;
      }
   }

   private ValueAnimator getAlphaAnimator(float... var1) {
      ValueAnimator var2 = ValueAnimator.ofFloat(var1);
      var2.setInterpolator(AnimationUtils.LINEAR_INTERPOLATOR);
      var2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
         final BaseTransientBottomBar this$0;

         {
            this.this$0 = var1;
         }

         public void onAnimationUpdate(ValueAnimator var1) {
            this.this$0.view.setAlpha((Float)var1.getAnimatedValue());
         }
      });
      return var2;
   }

   private ValueAnimator getScaleAnimator(float... var1) {
      ValueAnimator var2 = ValueAnimator.ofFloat(var1);
      var2.setInterpolator(AnimationUtils.LINEAR_OUT_SLOW_IN_INTERPOLATOR);
      var2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
         final BaseTransientBottomBar this$0;

         {
            this.this$0 = var1;
         }

         public void onAnimationUpdate(ValueAnimator var1) {
            float var2 = (Float)var1.getAnimatedValue();
            this.this$0.view.setScaleX(var2);
            this.this$0.view.setScaleY(var2);
         }
      });
      return var2;
   }

   private int getScreenHeight() {
      WindowManager var2 = (WindowManager)this.context.getSystemService("window");
      DisplayMetrics var1 = new DisplayMetrics();
      var2.getDefaultDisplay().getRealMetrics(var1);
      return var1.heightPixels;
   }

   private int getTranslationYBottom() {
      int var2 = this.view.getHeight();
      ViewGroup.LayoutParams var3 = this.view.getLayoutParams();
      int var1 = var2;
      if (var3 instanceof ViewGroup.MarginLayoutParams) {
         var1 = var2 + ((ViewGroup.MarginLayoutParams)var3).bottomMargin;
      }

      return var1;
   }

   private int getViewAbsoluteBottom() {
      int[] var1 = new int[2];
      this.view.getLocationOnScreen(var1);
      return var1[1] + this.view.getHeight();
   }

   private boolean isSwipeDismissable() {
      ViewGroup.LayoutParams var2 = this.view.getLayoutParams();
      boolean var1;
      if (var2 instanceof CoordinatorLayout.LayoutParams && ((CoordinatorLayout.LayoutParams)var2).getBehavior() instanceof SwipeDismissBehavior) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private void setUpBehavior(CoordinatorLayout.LayoutParams var1) {
      Behavior var3 = this.behavior;
      Object var2 = var3;
      if (var3 == null) {
         var2 = this.getNewBehavior();
      }

      if (var2 instanceof Behavior) {
         ((Behavior)var2).setBaseTransientBottomBar(this);
      }

      ((SwipeDismissBehavior)var2).setListener(new SwipeDismissBehavior.OnDismissListener(this) {
         final BaseTransientBottomBar this$0;

         {
            this.this$0 = var1;
         }

         public void onDismiss(View var1) {
            if (var1.getParent() != null) {
               var1.setVisibility(8);
            }

            this.this$0.dispatchDismiss(0);
         }

         public void onDragStateChanged(int var1) {
            if (var1 != 0) {
               if (var1 == 1 || var1 == 2) {
                  SnackbarManager.getInstance().pauseTimeout(this.this$0.managerCallback);
               }
            } else {
               SnackbarManager.getInstance().restoreTimeoutIfPaused(this.this$0.managerCallback);
            }

         }
      });
      var1.setBehavior((CoordinatorLayout.Behavior)var2);
      if (this.anchorView == null) {
         var1.insetEdge = 80;
      }

   }

   private boolean shouldUpdateGestureInset() {
      boolean var1;
      if (this.extraBottomMarginGestureInset > 0 && !this.gestureInsetBottomIgnored && this.isSwipeDismissable()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private void showViewImpl() {
      if (this.shouldAnimate()) {
         this.animateViewIn();
      } else {
         if (this.view.getParent() != null) {
            this.view.setVisibility(0);
         }

         this.onViewShown();
      }

   }

   private void startFadeInAnimation() {
      ValueAnimator var3 = this.getAlphaAnimator(0.0F, 1.0F);
      ValueAnimator var1 = this.getScaleAnimator(0.8F, 1.0F);
      AnimatorSet var2 = new AnimatorSet();
      var2.playTogether(new Animator[]{var3, var1});
      var2.setDuration(150L);
      var2.addListener(new AnimatorListenerAdapter(this) {
         final BaseTransientBottomBar this$0;

         {
            this.this$0 = var1;
         }

         public void onAnimationEnd(Animator var1) {
            this.this$0.onViewShown();
         }
      });
      var2.start();
   }

   private void startFadeOutAnimation(int var1) {
      ValueAnimator var2 = this.getAlphaAnimator(1.0F, 0.0F);
      var2.setDuration(75L);
      var2.addListener(new AnimatorListenerAdapter(this, var1) {
         final BaseTransientBottomBar this$0;
         final int val$event;

         {
            this.this$0 = var1;
            this.val$event = var2;
         }

         public void onAnimationEnd(Animator var1) {
            this.this$0.onViewHidden(this.val$event);
         }
      });
      var2.start();
   }

   private void startSlideInAnimation() {
      int var1 = this.getTranslationYBottom();
      if (USE_OFFSET_API) {
         ViewCompat.offsetTopAndBottom(this.view, var1);
      } else {
         this.view.setTranslationY((float)var1);
      }

      ValueAnimator var2 = new ValueAnimator();
      var2.setIntValues(new int[]{var1, 0});
      var2.setInterpolator(AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR);
      var2.setDuration(250L);
      var2.addListener(new AnimatorListenerAdapter(this) {
         final BaseTransientBottomBar this$0;

         {
            this.this$0 = var1;
         }

         public void onAnimationEnd(Animator var1) {
            this.this$0.onViewShown();
         }

         public void onAnimationStart(Animator var1) {
            this.this$0.contentViewCallback.animateContentIn(70, 180);
         }
      });
      var2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this, var1) {
         private int previousAnimatedIntValue;
         final BaseTransientBottomBar this$0;
         final int val$translationYBottom;

         {
            this.this$0 = var1;
            this.val$translationYBottom = var2;
            this.previousAnimatedIntValue = var2;
         }

         public void onAnimationUpdate(ValueAnimator var1) {
            int var2 = (Integer)var1.getAnimatedValue();
            if (BaseTransientBottomBar.USE_OFFSET_API) {
               ViewCompat.offsetTopAndBottom(this.this$0.view, var2 - this.previousAnimatedIntValue);
            } else {
               this.this$0.view.setTranslationY((float)var2);
            }

            this.previousAnimatedIntValue = var2;
         }
      });
      var2.start();
   }

   private void startSlideOutAnimation(int var1) {
      ValueAnimator var2 = new ValueAnimator();
      var2.setIntValues(new int[]{0, this.getTranslationYBottom()});
      var2.setInterpolator(AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR);
      var2.setDuration(250L);
      var2.addListener(new AnimatorListenerAdapter(this, var1) {
         final BaseTransientBottomBar this$0;
         final int val$event;

         {
            this.this$0 = var1;
            this.val$event = var2;
         }

         public void onAnimationEnd(Animator var1) {
            this.this$0.onViewHidden(this.val$event);
         }

         public void onAnimationStart(Animator var1) {
            this.this$0.contentViewCallback.animateContentOut(0, 180);
         }
      });
      var2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
         private int previousAnimatedIntValue;
         final BaseTransientBottomBar this$0;

         {
            this.this$0 = var1;
            this.previousAnimatedIntValue = 0;
         }

         public void onAnimationUpdate(ValueAnimator var1) {
            int var2 = (Integer)var1.getAnimatedValue();
            if (BaseTransientBottomBar.USE_OFFSET_API) {
               ViewCompat.offsetTopAndBottom(this.this$0.view, var2 - this.previousAnimatedIntValue);
            } else {
               this.this$0.view.setTranslationY((float)var2);
            }

            this.previousAnimatedIntValue = var2;
         }
      });
      var2.start();
   }

   private void updateMargins() {
      ViewGroup.LayoutParams var3 = this.view.getLayoutParams();
      if (var3 instanceof ViewGroup.MarginLayoutParams) {
         Rect var2 = this.originalMargins;
         if (var2 != null) {
            int var1;
            if (this.anchorView != null) {
               var1 = this.extraBottomMarginAnchorView;
            } else {
               var1 = this.extraBottomMarginWindowInset;
            }

            ViewGroup.MarginLayoutParams var4 = (ViewGroup.MarginLayoutParams)var3;
            var4.bottomMargin = var2.bottom + var1;
            var4.leftMargin = this.originalMargins.left + this.extraLeftMarginWindowInset;
            var4.rightMargin = this.originalMargins.right + this.extraRightMarginWindowInset;
            this.view.requestLayout();
            if (VERSION.SDK_INT >= 29 && this.shouldUpdateGestureInset()) {
               this.view.removeCallbacks(this.bottomMarginGestureInsetRunnable);
               this.view.post(this.bottomMarginGestureInsetRunnable);
            }

            return;
         }
      }

      Log.w(TAG, "Unable to update margins because layout params are not MarginLayoutParams");
   }

   public B addCallback(BaseCallback<B> var1) {
      if (var1 == null) {
         return this;
      } else {
         if (this.callbacks == null) {
            this.callbacks = new ArrayList();
         }

         this.callbacks.add(var1);
         return this;
      }
   }

   void animateViewIn() {
      this.view.post(new Runnable(this) {
         final BaseTransientBottomBar this$0;

         {
            this.this$0 = var1;
         }

         public void run() {
            if (this.this$0.view != null) {
               if (this.this$0.view.getParent() != null) {
                  this.this$0.view.setVisibility(0);
               }

               if (this.this$0.view.getAnimationMode() == 1) {
                  this.this$0.startFadeInAnimation();
               } else {
                  this.this$0.startSlideInAnimation();
               }

            }
         }
      });
   }

   public void dismiss() {
      this.dispatchDismiss(3);
   }

   protected void dispatchDismiss(int var1) {
      SnackbarManager.getInstance().dismiss(this.managerCallback, var1);
   }

   public View getAnchorView() {
      return this.anchorView;
   }

   public int getAnimationMode() {
      return this.view.getAnimationMode();
   }

   public Behavior getBehavior() {
      return this.behavior;
   }

   public Context getContext() {
      return this.context;
   }

   public int getDuration() {
      return this.duration;
   }

   protected SwipeDismissBehavior<? extends View> getNewBehavior() {
      return new Behavior();
   }

   protected int getSnackbarBaseLayoutResId() {
      int var1;
      if (this.hasSnackbarStyleAttr()) {
         var1 = R.layout.mtrl_layout_snackbar;
      } else {
         var1 = R.layout.design_layout_snackbar;
      }

      return var1;
   }

   public View getView() {
      return this.view;
   }

   protected boolean hasSnackbarStyleAttr() {
      TypedArray var3 = this.context.obtainStyledAttributes(SNACKBAR_STYLE_ATTR);
      boolean var2 = false;
      int var1 = var3.getResourceId(0, -1);
      var3.recycle();
      if (var1 != -1) {
         var2 = true;
      }

      return var2;
   }

   final void hideView(int var1) {
      if (this.shouldAnimate() && this.view.getVisibility() == 0) {
         this.animateViewOut(var1);
      } else {
         this.onViewHidden(var1);
      }

   }

   public boolean isAnchorViewLayoutListenerEnabled() {
      return this.anchorViewLayoutListenerEnabled;
   }

   public boolean isGestureInsetBottomIgnored() {
      return this.gestureInsetBottomIgnored;
   }

   public boolean isShown() {
      return SnackbarManager.getInstance().isCurrent(this.managerCallback);
   }

   public boolean isShownOrQueued() {
      return SnackbarManager.getInstance().isCurrentOrNext(this.managerCallback);
   }

   void onViewHidden(int var1) {
      SnackbarManager.getInstance().onDismissed(this.managerCallback);
      List var3 = this.callbacks;
      if (var3 != null) {
         for(int var2 = var3.size() - 1; var2 >= 0; --var2) {
            ((BaseCallback)this.callbacks.get(var2)).onDismissed(this, var1);
         }
      }

      ViewParent var4 = this.view.getParent();
      if (var4 instanceof ViewGroup) {
         ((ViewGroup)var4).removeView(this.view);
      }

   }

   void onViewShown() {
      SnackbarManager.getInstance().onShown(this.managerCallback);
      List var2 = this.callbacks;
      if (var2 != null) {
         for(int var1 = var2.size() - 1; var1 >= 0; --var1) {
            ((BaseCallback)this.callbacks.get(var1)).onShown(this);
         }
      }

   }

   public B removeCallback(BaseCallback<B> var1) {
      if (var1 == null) {
         return this;
      } else {
         List var2 = this.callbacks;
         if (var2 == null) {
            return this;
         } else {
            var2.remove(var1);
            return this;
         }
      }
   }

   public B setAnchorView(int var1) {
      View var2 = this.targetParent.findViewById(var1);
      if (var2 != null) {
         return this.setAnchorView(var2);
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Unable to find anchor view with id: ");
         var3.append(var1);
         throw new IllegalArgumentException(var3.toString());
      }
   }

   public B setAnchorView(View var1) {
      ViewUtils.removeOnGlobalLayoutListener(this.anchorView, this.anchorViewLayoutListener);
      this.anchorView = var1;
      ViewUtils.addOnGlobalLayoutListener(var1, this.anchorViewLayoutListener);
      return this;
   }

   public void setAnchorViewLayoutListenerEnabled(boolean var1) {
      this.anchorViewLayoutListenerEnabled = var1;
   }

   public B setAnimationMode(int var1) {
      this.view.setAnimationMode(var1);
      return this;
   }

   public B setBehavior(Behavior var1) {
      this.behavior = var1;
      return this;
   }

   public B setDuration(int var1) {
      this.duration = var1;
      return this;
   }

   public B setGestureInsetBottomIgnored(boolean var1) {
      this.gestureInsetBottomIgnored = var1;
      return this;
   }

   boolean shouldAnimate() {
      AccessibilityManager var2 = this.accessibilityManager;
      boolean var1 = true;
      if (var2 == null) {
         return true;
      } else {
         List var3 = var2.getEnabledAccessibilityServiceList(1);
         if (var3 == null || !var3.isEmpty()) {
            var1 = false;
         }

         return var1;
      }
   }

   public void show() {
      SnackbarManager.getInstance().show(this.getDuration(), this.managerCallback);
   }

   final void showView() {
      this.view.setOnAttachStateChangeListener(new OnAttachStateChangeListener(this) {
         final BaseTransientBottomBar this$0;

         {
            this.this$0 = var1;
         }

         public void onViewAttachedToWindow(View var1) {
            if (VERSION.SDK_INT >= 29) {
               WindowInsets var2 = this.this$0.view.getRootWindowInsets();
               if (var2 != null) {
                  this.this$0.extraBottomMarginGestureInset = var2.getMandatorySystemGestureInsets().bottom;
                  this.this$0.updateMargins();
               }
            }

         }

         public void onViewDetachedFromWindow(View var1) {
            if (this.this$0.isShownOrQueued()) {
               BaseTransientBottomBar.handler.post(new Runnable(this) {
                  final <undefinedtype> this$1;

                  {
                     this.this$1 = var1;
                  }

                  public void run() {
                     this.this$1.this$0.onViewHidden(3);
                  }
               });
            }

         }
      });
      if (this.view.getParent() == null) {
         ViewGroup.LayoutParams var1 = this.view.getLayoutParams();
         if (var1 instanceof CoordinatorLayout.LayoutParams) {
            this.setUpBehavior((CoordinatorLayout.LayoutParams)var1);
         }

         this.extraBottomMarginAnchorView = this.calculateBottomMarginForAnchorView();
         this.updateMargins();
         this.view.setVisibility(4);
         this.targetParent.addView(this.view);
      }

      if (ViewCompat.isLaidOut(this.view)) {
         this.showViewImpl();
      } else {
         this.view.setOnLayoutChangeListener(new OnLayoutChangeListener(this) {
            final BaseTransientBottomBar this$0;

            {
               this.this$0 = var1;
            }

            public void onLayoutChange(View var1, int var2, int var3, int var4, int var5) {
               this.this$0.view.setOnLayoutChangeListener((OnLayoutChangeListener)null);
               this.this$0.showViewImpl();
            }
         });
      }
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface AnimationMode {
   }

   public abstract static class BaseCallback<B> {
      public static final int DISMISS_EVENT_ACTION = 1;
      public static final int DISMISS_EVENT_CONSECUTIVE = 4;
      public static final int DISMISS_EVENT_MANUAL = 3;
      public static final int DISMISS_EVENT_SWIPE = 0;
      public static final int DISMISS_EVENT_TIMEOUT = 2;

      public void onDismissed(B var1, int var2) {
      }

      public void onShown(B var1) {
      }

      @Retention(RetentionPolicy.SOURCE)
      public @interface DismissEvent {
      }
   }

   public static class Behavior extends SwipeDismissBehavior<View> {
      private final BehaviorDelegate delegate = new BehaviorDelegate(this);

      private void setBaseTransientBottomBar(BaseTransientBottomBar<?> var1) {
         this.delegate.setBaseTransientBottomBar(var1);
      }

      public boolean canSwipeDismissView(View var1) {
         return this.delegate.canSwipeDismissView(var1);
      }

      public boolean onInterceptTouchEvent(CoordinatorLayout var1, View var2, MotionEvent var3) {
         this.delegate.onInterceptTouchEvent(var1, var2, var3);
         return super.onInterceptTouchEvent(var1, var2, var3);
      }
   }

   public static class BehaviorDelegate {
      private SnackbarManager.Callback managerCallback;

      public BehaviorDelegate(SwipeDismissBehavior<?> var1) {
         var1.setStartAlphaSwipeDistance(0.1F);
         var1.setEndAlphaSwipeDistance(0.6F);
         var1.setSwipeDirection(0);
      }

      public boolean canSwipeDismissView(View var1) {
         return var1 instanceof SnackbarBaseLayout;
      }

      public void onInterceptTouchEvent(CoordinatorLayout var1, View var2, MotionEvent var3) {
         int var4 = var3.getActionMasked();
         if (var4 != 0) {
            if (var4 == 1 || var4 == 3) {
               SnackbarManager.getInstance().restoreTimeoutIfPaused(this.managerCallback);
            }
         } else if (var1.isPointInChildBounds(var2, (int)var3.getX(), (int)var3.getY())) {
            SnackbarManager.getInstance().pauseTimeout(this.managerCallback);
         }

      }

      public void setBaseTransientBottomBar(BaseTransientBottomBar<?> var1) {
         this.managerCallback = var1.managerCallback;
      }
   }

   @Deprecated
   public interface ContentViewCallback extends com.google.android.material.snackbar.ContentViewCallback {
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface Duration {
   }

   protected interface OnAttachStateChangeListener {
      void onViewAttachedToWindow(View var1);

      void onViewDetachedFromWindow(View var1);
   }

   protected interface OnLayoutChangeListener {
      void onLayoutChange(View var1, int var2, int var3, int var4, int var5);
   }

   protected static class SnackbarBaseLayout extends FrameLayout {
      private static final View.OnTouchListener consumeAllTouchListener = new View.OnTouchListener() {
         public boolean onTouch(View var1, MotionEvent var2) {
            return true;
         }
      };
      private final float actionTextColorAlpha;
      private int animationMode;
      private final float backgroundOverlayColorAlpha;
      private ColorStateList backgroundTint;
      private PorterDuff.Mode backgroundTintMode;
      private OnAttachStateChangeListener onAttachStateChangeListener;
      private OnLayoutChangeListener onLayoutChangeListener;

      protected SnackbarBaseLayout(Context var1) {
         this(var1, (AttributeSet)null);
      }

      protected SnackbarBaseLayout(Context var1, AttributeSet var2) {
         super(MaterialThemeOverlay.wrap(var1, var2, 0, 0), var2);
         var1 = this.getContext();
         TypedArray var3 = var1.obtainStyledAttributes(var2, R.styleable.SnackbarLayout);
         if (var3.hasValue(R.styleable.SnackbarLayout_elevation)) {
            ViewCompat.setElevation(this, (float)var3.getDimensionPixelSize(R.styleable.SnackbarLayout_elevation, 0));
         }

         this.animationMode = var3.getInt(R.styleable.SnackbarLayout_animationMode, 0);
         this.backgroundOverlayColorAlpha = var3.getFloat(R.styleable.SnackbarLayout_backgroundOverlayColorAlpha, 1.0F);
         this.setBackgroundTintList(MaterialResources.getColorStateList(var1, var3, R.styleable.SnackbarLayout_backgroundTint));
         this.setBackgroundTintMode(ViewUtils.parseTintMode(var3.getInt(R.styleable.SnackbarLayout_backgroundTintMode, -1), Mode.SRC_IN));
         this.actionTextColorAlpha = var3.getFloat(R.styleable.SnackbarLayout_actionTextColorAlpha, 1.0F);
         var3.recycle();
         this.setOnTouchListener(consumeAllTouchListener);
         this.setFocusable(true);
         if (this.getBackground() == null) {
            ViewCompat.setBackground(this, this.createThemedBackground());
         }

      }

      private Drawable createThemedBackground() {
         float var1 = this.getResources().getDimension(R.dimen.mtrl_snackbar_background_corner_radius);
         GradientDrawable var2 = new GradientDrawable();
         var2.setShape(0);
         var2.setCornerRadius(var1);
         var2.setColor(MaterialColors.layer(this, R.attr.colorSurface, R.attr.colorOnSurface, this.getBackgroundOverlayColorAlpha()));
         if (this.backgroundTint != null) {
            Drawable var3 = DrawableCompat.wrap(var2);
            DrawableCompat.setTintList(var3, this.backgroundTint);
            return var3;
         } else {
            return DrawableCompat.wrap(var2);
         }
      }

      float getActionTextColorAlpha() {
         return this.actionTextColorAlpha;
      }

      int getAnimationMode() {
         return this.animationMode;
      }

      float getBackgroundOverlayColorAlpha() {
         return this.backgroundOverlayColorAlpha;
      }

      protected void onAttachedToWindow() {
         super.onAttachedToWindow();
         OnAttachStateChangeListener var1 = this.onAttachStateChangeListener;
         if (var1 != null) {
            var1.onViewAttachedToWindow(this);
         }

         ViewCompat.requestApplyInsets(this);
      }

      protected void onDetachedFromWindow() {
         super.onDetachedFromWindow();
         OnAttachStateChangeListener var1 = this.onAttachStateChangeListener;
         if (var1 != null) {
            var1.onViewDetachedFromWindow(this);
         }

      }

      protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
         super.onLayout(var1, var2, var3, var4, var5);
         OnLayoutChangeListener var6 = this.onLayoutChangeListener;
         if (var6 != null) {
            var6.onLayoutChange(this, var2, var3, var4, var5);
         }

      }

      void setAnimationMode(int var1) {
         this.animationMode = var1;
      }

      public void setBackground(Drawable var1) {
         this.setBackgroundDrawable(var1);
      }

      public void setBackgroundDrawable(Drawable var1) {
         Drawable var2 = var1;
         if (var1 != null) {
            var2 = var1;
            if (this.backgroundTint != null) {
               var2 = DrawableCompat.wrap(var1.mutate());
               DrawableCompat.setTintList(var2, this.backgroundTint);
               DrawableCompat.setTintMode(var2, this.backgroundTintMode);
            }
         }

         super.setBackgroundDrawable(var2);
      }

      public void setBackgroundTintList(ColorStateList var1) {
         this.backgroundTint = var1;
         if (this.getBackground() != null) {
            Drawable var2 = DrawableCompat.wrap(this.getBackground().mutate());
            DrawableCompat.setTintList(var2, var1);
            DrawableCompat.setTintMode(var2, this.backgroundTintMode);
            if (var2 != this.getBackground()) {
               super.setBackgroundDrawable(var2);
            }
         }

      }

      public void setBackgroundTintMode(PorterDuff.Mode var1) {
         this.backgroundTintMode = var1;
         if (this.getBackground() != null) {
            Drawable var2 = DrawableCompat.wrap(this.getBackground().mutate());
            DrawableCompat.setTintMode(var2, var1);
            if (var2 != this.getBackground()) {
               super.setBackgroundDrawable(var2);
            }
         }

      }

      void setOnAttachStateChangeListener(OnAttachStateChangeListener var1) {
         this.onAttachStateChangeListener = var1;
      }

      public void setOnClickListener(View.OnClickListener var1) {
         View.OnTouchListener var2;
         if (var1 != null) {
            var2 = null;
         } else {
            var2 = consumeAllTouchListener;
         }

         this.setOnTouchListener(var2);
         super.setOnClickListener(var1);
      }

      void setOnLayoutChangeListener(OnLayoutChangeListener var1) {
         this.onLayoutChangeListener = var1;
      }
   }
}
