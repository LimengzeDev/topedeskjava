package com.google.android.material.bottomappbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.Paint.Style;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.R;
import com.google.android.material.animation.TransformationCallback;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.MaterialShapeUtils;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class BottomAppBar extends Toolbar implements CoordinatorLayout.AttachedBehavior {
   private static final long ANIMATION_DURATION = 300L;
   private static final int DEF_STYLE_RES;
   public static final int FAB_ALIGNMENT_MODE_CENTER = 0;
   public static final int FAB_ALIGNMENT_MODE_END = 1;
   public static final int FAB_ANIMATION_MODE_SCALE = 0;
   public static final int FAB_ANIMATION_MODE_SLIDE = 1;
   private static final int NO_MENU_RES_ID = 0;
   private int animatingModeChangeCounter;
   private ArrayList<AnimationListener> animationListeners;
   private Behavior behavior;
   private int bottomInset;
   private int fabAlignmentMode;
   AnimatorListenerAdapter fabAnimationListener;
   private int fabAnimationMode;
   private boolean fabAttached;
   private final int fabOffsetEndMode;
   TransformationCallback<FloatingActionButton> fabTransformationCallback;
   private boolean hideOnScroll;
   private int leftInset;
   private final MaterialShapeDrawable materialShapeDrawable;
   private boolean menuAnimatingWithFabAlignmentMode;
   private Animator menuAnimator;
   private Animator modeAnimator;
   private final boolean paddingBottomSystemWindowInsets;
   private final boolean paddingLeftSystemWindowInsets;
   private final boolean paddingRightSystemWindowInsets;
   private int pendingMenuResId;
   private int rightInset;

   static {
      DEF_STYLE_RES = R.style.Widget_MaterialComponents_BottomAppBar;
   }

   public BottomAppBar(Context var1) {
      this(var1, (AttributeSet)null, 0);
   }

   public BottomAppBar(Context var1, AttributeSet var2) {
      this(var1, var2, R.attr.bottomAppBarStyle);
   }

   public BottomAppBar(Context var1, AttributeSet var2, int var3) {
      int var7 = DEF_STYLE_RES;
      super(MaterialThemeOverlay.wrap(var1, var2, var3, var7), var2, var3);
      MaterialShapeDrawable var12 = new MaterialShapeDrawable();
      this.materialShapeDrawable = var12;
      this.animatingModeChangeCounter = 0;
      this.pendingMenuResId = 0;
      this.menuAnimatingWithFabAlignmentMode = false;
      this.fabAttached = true;
      this.fabAnimationListener = new AnimatorListenerAdapter(this) {
         final BottomAppBar this$0;

         {
            this.this$0 = var1;
         }

         public void onAnimationStart(Animator var1) {
            if (!this.this$0.menuAnimatingWithFabAlignmentMode) {
               BottomAppBar var2 = this.this$0;
               var2.maybeAnimateMenuView(var2.fabAlignmentMode, this.this$0.fabAttached);
            }

         }
      };
      this.fabTransformationCallback = new TransformationCallback<FloatingActionButton>(this) {
         final BottomAppBar this$0;

         {
            this.this$0 = var1;
         }

         public void onScaleChanged(FloatingActionButton var1) {
            MaterialShapeDrawable var3 = this.this$0.materialShapeDrawable;
            float var2;
            if (var1.getVisibility() == 0) {
               var2 = var1.getScaleY();
            } else {
               var2 = 0.0F;
            }

            var3.setInterpolation(var2);
         }

         public void onTranslationChanged(FloatingActionButton var1) {
            float var2 = var1.getTranslationX();
            if (this.this$0.getTopEdgeTreatment().getHorizontalOffset() != var2) {
               this.this$0.getTopEdgeTreatment().setHorizontalOffset(var2);
               this.this$0.materialShapeDrawable.invalidateSelf();
            }

            float var3 = -var1.getTranslationY();
            var2 = 0.0F;
            var3 = Math.max(0.0F, var3);
            if (this.this$0.getTopEdgeTreatment().getCradleVerticalOffset() != var3) {
               this.this$0.getTopEdgeTreatment().setCradleVerticalOffset(var3);
               this.this$0.materialShapeDrawable.invalidateSelf();
            }

            MaterialShapeDrawable var4 = this.this$0.materialShapeDrawable;
            if (var1.getVisibility() == 0) {
               var2 = var1.getScaleY();
            }

            var4.setInterpolation(var2);
         }
      };
      Context var10 = this.getContext();
      TypedArray var11 = ThemeEnforcement.obtainStyledAttributes(var10, var2, R.styleable.BottomAppBar, var3, var7);
      ColorStateList var9 = MaterialResources.getColorStateList(var10, var11, R.styleable.BottomAppBar_backgroundTint);
      int var8 = var11.getDimensionPixelSize(R.styleable.BottomAppBar_elevation, 0);
      float var5 = (float)var11.getDimensionPixelOffset(R.styleable.BottomAppBar_fabCradleMargin, 0);
      float var6 = (float)var11.getDimensionPixelOffset(R.styleable.BottomAppBar_fabCradleRoundedCornerRadius, 0);
      float var4 = (float)var11.getDimensionPixelOffset(R.styleable.BottomAppBar_fabCradleVerticalOffset, 0);
      this.fabAlignmentMode = var11.getInt(R.styleable.BottomAppBar_fabAlignmentMode, 0);
      this.fabAnimationMode = var11.getInt(R.styleable.BottomAppBar_fabAnimationMode, 0);
      this.hideOnScroll = var11.getBoolean(R.styleable.BottomAppBar_hideOnScroll, false);
      this.paddingBottomSystemWindowInsets = var11.getBoolean(R.styleable.BottomAppBar_paddingBottomSystemWindowInsets, false);
      this.paddingLeftSystemWindowInsets = var11.getBoolean(R.styleable.BottomAppBar_paddingLeftSystemWindowInsets, false);
      this.paddingRightSystemWindowInsets = var11.getBoolean(R.styleable.BottomAppBar_paddingRightSystemWindowInsets, false);
      var11.recycle();
      this.fabOffsetEndMode = this.getResources().getDimensionPixelOffset(R.dimen.mtrl_bottomappbar_fabOffsetEndMode);
      BottomAppBarTopEdgeTreatment var13 = new BottomAppBarTopEdgeTreatment(var5, var6, var4);
      var12.setShapeAppearanceModel(ShapeAppearanceModel.builder().setTopEdge(var13).build());
      var12.setShadowCompatibilityMode(2);
      var12.setPaintStyle(Style.FILL);
      var12.initializeElevationOverlay(var10);
      this.setElevation((float)var8);
      DrawableCompat.setTintList(var12, var9);
      ViewCompat.setBackground(this, var12);
      ViewUtils.doOnApplyWindowInsets(this, var2, var3, var7, new ViewUtils.OnApplyWindowInsetsListener(this) {
         final BottomAppBar this$0;

         {
            this.this$0 = var1;
         }

         public WindowInsetsCompat onApplyWindowInsets(View var1, WindowInsetsCompat var2, ViewUtils.RelativePadding var3) {
            if (this.this$0.paddingBottomSystemWindowInsets) {
               this.this$0.bottomInset = var2.getSystemWindowInsetBottom();
            }

            boolean var8 = this.this$0.paddingLeftSystemWindowInsets;
            boolean var6 = true;
            boolean var7 = false;
            boolean var4;
            boolean var5;
            if (var8) {
               if (this.this$0.leftInset != var2.getSystemWindowInsetLeft()) {
                  var4 = true;
               } else {
                  var4 = false;
               }

               this.this$0.leftInset = var2.getSystemWindowInsetLeft();
               var5 = var4;
            } else {
               var5 = false;
            }

            var4 = var7;
            if (this.this$0.paddingRightSystemWindowInsets) {
               if (this.this$0.rightInset != var2.getSystemWindowInsetRight()) {
                  var4 = var6;
               } else {
                  var4 = false;
               }

               this.this$0.rightInset = var2.getSystemWindowInsetRight();
            }

            if (var5 || var4) {
               this.this$0.cancelAnimations();
               this.this$0.setCutoutState();
               this.this$0.setActionMenuViewPosition();
            }

            return var2;
         }
      });
   }

   private void addFabAnimationListeners(FloatingActionButton var1) {
      var1.addOnHideAnimationListener(this.fabAnimationListener);
      var1.addOnShowAnimationListener(new AnimatorListenerAdapter(this) {
         final BottomAppBar this$0;

         {
            this.this$0 = var1;
         }

         public void onAnimationStart(Animator var1) {
            this.this$0.fabAnimationListener.onAnimationStart(var1);
            FloatingActionButton var2 = this.this$0.findDependentFab();
            if (var2 != null) {
               var2.setTranslationX(this.this$0.getFabTranslationX());
            }

         }
      });
      var1.addTransformationCallback(this.fabTransformationCallback);
   }

   private void cancelAnimations() {
      Animator var1 = this.menuAnimator;
      if (var1 != null) {
         var1.cancel();
      }

      var1 = this.modeAnimator;
      if (var1 != null) {
         var1.cancel();
      }

   }

   private void createFabTranslationXAnimation(int var1, List<Animator> var2) {
      ObjectAnimator var3 = ObjectAnimator.ofFloat(this.findDependentFab(), "translationX", new float[]{this.getFabTranslationX(var1)});
      var3.setDuration(300L);
      var2.add(var3);
   }

   private void createMenuViewTranslationAnimation(int var1, boolean var2, List<Animator> var3) {
      ActionMenuView var6 = this.getActionMenuView();
      if (var6 != null) {
         ObjectAnimator var5 = ObjectAnimator.ofFloat(var6, "alpha", new float[]{1.0F});
         if (Math.abs(var6.getTranslationX() - (float)this.getActionMenuViewTranslationX(var6, var1, var2)) > 1.0F) {
            ObjectAnimator var4 = ObjectAnimator.ofFloat(var6, "alpha", new float[]{0.0F});
            var4.addListener(new AnimatorListenerAdapter(this, var6, var1, var2) {
               public boolean cancelled;
               final BottomAppBar this$0;
               final ActionMenuView val$actionMenuView;
               final boolean val$targetAttached;
               final int val$targetMode;

               {
                  this.this$0 = var1;
                  this.val$actionMenuView = var2;
                  this.val$targetMode = var3;
                  this.val$targetAttached = var4;
               }

               public void onAnimationCancel(Animator var1) {
                  this.cancelled = true;
               }

               public void onAnimationEnd(Animator var1) {
                  if (!this.cancelled) {
                     boolean var2;
                     if (this.this$0.pendingMenuResId != 0) {
                        var2 = true;
                     } else {
                        var2 = false;
                     }

                     BottomAppBar var3 = this.this$0;
                     var3.replaceMenu(var3.pendingMenuResId);
                     this.this$0.translateActionMenuView(this.val$actionMenuView, this.val$targetMode, this.val$targetAttached, var2);
                  }

               }
            });
            AnimatorSet var7 = new AnimatorSet();
            var7.setDuration(150L);
            var7.playSequentially(new Animator[]{var4, var5});
            var3.add(var7);
         } else if (var6.getAlpha() < 1.0F) {
            var3.add(var5);
         }

      }
   }

   private void dispatchAnimationEnd() {
      int var1 = this.animatingModeChangeCounter - 1;
      this.animatingModeChangeCounter = var1;
      if (var1 == 0) {
         ArrayList var2 = this.animationListeners;
         if (var2 != null) {
            Iterator var3 = var2.iterator();

            while(var3.hasNext()) {
               ((AnimationListener)var3.next()).onAnimationEnd(this);
            }
         }
      }

   }

   private void dispatchAnimationStart() {
      int var1 = this.animatingModeChangeCounter++;
      if (var1 == 0) {
         ArrayList var2 = this.animationListeners;
         if (var2 != null) {
            Iterator var3 = var2.iterator();

            while(var3.hasNext()) {
               ((AnimationListener)var3.next()).onAnimationStart(this);
            }
         }
      }

   }

   private FloatingActionButton findDependentFab() {
      View var1 = this.findDependentView();
      FloatingActionButton var2;
      if (var1 instanceof FloatingActionButton) {
         var2 = (FloatingActionButton)var1;
      } else {
         var2 = null;
      }

      return var2;
   }

   private View findDependentView() {
      if (!(this.getParent() instanceof CoordinatorLayout)) {
         return null;
      } else {
         Iterator var1 = ((CoordinatorLayout)this.getParent()).getDependents(this).iterator();

         View var2;
         do {
            if (!var1.hasNext()) {
               return null;
            }

            var2 = (View)var1.next();
         } while(!(var2 instanceof FloatingActionButton) && !(var2 instanceof ExtendedFloatingActionButton));

         return var2;
      }
   }

   private ActionMenuView getActionMenuView() {
      for(int var1 = 0; var1 < this.getChildCount(); ++var1) {
         View var2 = this.getChildAt(var1);
         if (var2 instanceof ActionMenuView) {
            return (ActionMenuView)var2;
         }
      }

      return null;
   }

   private int getBottomInset() {
      return this.bottomInset;
   }

   private float getFabTranslationX() {
      return this.getFabTranslationX(this.fabAlignmentMode);
   }

   private float getFabTranslationX(int var1) {
      boolean var5 = ViewUtils.isLayoutRtl(this);
      byte var2 = 1;
      if (var1 == 1) {
         if (var5) {
            var1 = this.leftInset;
         } else {
            var1 = this.rightInset;
         }

         int var3 = this.fabOffsetEndMode;
         int var4 = this.getMeasuredWidth() / 2;
         if (var5) {
            var2 = -1;
         }

         return (float)((var4 - (var3 + var1)) * var2);
      } else {
         return 0.0F;
      }
   }

   private float getFabTranslationY() {
      return -this.getTopEdgeTreatment().getCradleVerticalOffset();
   }

   private int getLeftInset() {
      return this.leftInset;
   }

   private int getRightInset() {
      return this.rightInset;
   }

   private BottomAppBarTopEdgeTreatment getTopEdgeTreatment() {
      return (BottomAppBarTopEdgeTreatment)this.materialShapeDrawable.getShapeAppearanceModel().getTopEdge();
   }

   private boolean isFabVisibleOrWillBeShown() {
      FloatingActionButton var2 = this.findDependentFab();
      boolean var1;
      if (var2 != null && var2.isOrWillBeShown()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private void maybeAnimateMenuView(int var1, boolean var2) {
      if (!ViewCompat.isLaidOut(this)) {
         this.menuAnimatingWithFabAlignmentMode = false;
         this.replaceMenu(this.pendingMenuResId);
      } else {
         Animator var3 = this.menuAnimator;
         if (var3 != null) {
            var3.cancel();
         }

         ArrayList var5 = new ArrayList();
         if (!this.isFabVisibleOrWillBeShown()) {
            var1 = 0;
            var2 = false;
         }

         this.createMenuViewTranslationAnimation(var1, var2, var5);
         AnimatorSet var4 = new AnimatorSet();
         var4.playTogether(var5);
         this.menuAnimator = var4;
         var4.addListener(new AnimatorListenerAdapter(this) {
            final BottomAppBar this$0;

            {
               this.this$0 = var1;
            }

            public void onAnimationEnd(Animator var1) {
               this.this$0.dispatchAnimationEnd();
               this.this$0.menuAnimatingWithFabAlignmentMode = false;
               this.this$0.menuAnimator = null;
            }

            public void onAnimationStart(Animator var1) {
               this.this$0.dispatchAnimationStart();
            }
         });
         this.menuAnimator.start();
      }
   }

   private void maybeAnimateModeChange(int var1) {
      if (this.fabAlignmentMode != var1 && ViewCompat.isLaidOut(this)) {
         Animator var2 = this.modeAnimator;
         if (var2 != null) {
            var2.cancel();
         }

         ArrayList var3 = new ArrayList();
         if (this.fabAnimationMode == 1) {
            this.createFabTranslationXAnimation(var1, var3);
         } else {
            this.createFabDefaultXAnimation(var1, var3);
         }

         AnimatorSet var4 = new AnimatorSet();
         var4.playTogether(var3);
         this.modeAnimator = var4;
         var4.addListener(new AnimatorListenerAdapter(this) {
            final BottomAppBar this$0;

            {
               this.this$0 = var1;
            }

            public void onAnimationEnd(Animator var1) {
               this.this$0.dispatchAnimationEnd();
               this.this$0.modeAnimator = null;
            }

            public void onAnimationStart(Animator var1) {
               this.this$0.dispatchAnimationStart();
            }
         });
         this.modeAnimator.start();
      }

   }

   private void setActionMenuViewPosition() {
      ActionMenuView var1 = this.getActionMenuView();
      if (var1 != null && this.menuAnimator == null) {
         var1.setAlpha(1.0F);
         if (!this.isFabVisibleOrWillBeShown()) {
            this.translateActionMenuView(var1, 0, false);
         } else {
            this.translateActionMenuView(var1, this.fabAlignmentMode, this.fabAttached);
         }
      }

   }

   private void setCutoutState() {
      this.getTopEdgeTreatment().setHorizontalOffset(this.getFabTranslationX());
      View var3 = this.findDependentView();
      MaterialShapeDrawable var2 = this.materialShapeDrawable;
      float var1;
      if (this.fabAttached && this.isFabVisibleOrWillBeShown()) {
         var1 = 1.0F;
      } else {
         var1 = 0.0F;
      }

      var2.setInterpolation(var1);
      if (var3 != null) {
         var3.setTranslationY(this.getFabTranslationY());
         var3.setTranslationX(this.getFabTranslationX());
      }

   }

   private void translateActionMenuView(ActionMenuView var1, int var2, boolean var3) {
      this.translateActionMenuView(var1, var2, var3, false);
   }

   private void translateActionMenuView(ActionMenuView var1, int var2, boolean var3, boolean var4) {
      Runnable var5 = new Runnable(this, var1, var2, var3) {
         final BottomAppBar this$0;
         final ActionMenuView val$actionMenuView;
         final int val$fabAlignmentMode;
         final boolean val$fabAttached;

         {
            this.this$0 = var1;
            this.val$actionMenuView = var2;
            this.val$fabAlignmentMode = var3;
            this.val$fabAttached = var4;
         }

         public void run() {
            ActionMenuView var1 = this.val$actionMenuView;
            var1.setTranslationX((float)this.this$0.getActionMenuViewTranslationX(var1, this.val$fabAlignmentMode, this.val$fabAttached));
         }
      };
      if (var4) {
         var1.post(var5);
      } else {
         var5.run();
      }

   }

   void addAnimationListener(AnimationListener var1) {
      if (this.animationListeners == null) {
         this.animationListeners = new ArrayList();
      }

      this.animationListeners.add(var1);
   }

   protected void createFabDefaultXAnimation(int var1, List<Animator> var2) {
      FloatingActionButton var3 = this.findDependentFab();
      if (var3 != null && !var3.isOrWillBeHidden()) {
         this.dispatchAnimationStart();
         var3.hide(new FloatingActionButton.OnVisibilityChangedListener(this, var1) {
            final BottomAppBar this$0;
            final int val$targetMode;

            {
               this.this$0 = var1;
               this.val$targetMode = var2;
            }

            public void onHidden(FloatingActionButton var1) {
               var1.setTranslationX(this.this$0.getFabTranslationX(this.val$targetMode));
               var1.show(new FloatingActionButton.OnVisibilityChangedListener(this) {
                  final <undefinedtype> this$1;

                  {
                     this.this$1 = var1;
                  }

                  public void onShown(FloatingActionButton var1) {
                     this.this$1.this$0.dispatchAnimationEnd();
                  }
               });
            }
         });
      }

   }

   protected int getActionMenuViewTranslationX(ActionMenuView var1, int var2, boolean var3) {
      if (var2 == 1 && var3) {
         var3 = ViewUtils.isLayoutRtl(this);
         if (var3) {
            var2 = this.getMeasuredWidth();
         } else {
            var2 = 0;
         }

         int var5 = 0;

         int var4;
         for(var4 = var2; var5 < this.getChildCount(); var4 = var2) {
            View var7 = this.getChildAt(var5);
            boolean var6;
            if (var7.getLayoutParams() instanceof Toolbar.LayoutParams && (((Toolbar.LayoutParams)var7.getLayoutParams()).gravity & 8388615) == 8388611) {
               var6 = true;
            } else {
               var6 = false;
            }

            var2 = var4;
            if (var6) {
               if (var3) {
                  var2 = Math.min(var4, var7.getLeft());
               } else {
                  var2 = Math.max(var4, var7.getRight());
               }
            }

            ++var5;
         }

         if (var3) {
            var2 = var1.getRight();
         } else {
            var2 = var1.getLeft();
         }

         if (var3) {
            var5 = this.rightInset;
         } else {
            var5 = -this.leftInset;
         }

         return var4 - (var2 + var5);
      } else {
         return 0;
      }
   }

   public ColorStateList getBackgroundTint() {
      return this.materialShapeDrawable.getTintList();
   }

   public Behavior getBehavior() {
      if (this.behavior == null) {
         this.behavior = new Behavior();
      }

      return this.behavior;
   }

   public float getCradleVerticalOffset() {
      return this.getTopEdgeTreatment().getCradleVerticalOffset();
   }

   public int getFabAlignmentMode() {
      return this.fabAlignmentMode;
   }

   public int getFabAnimationMode() {
      return this.fabAnimationMode;
   }

   public float getFabCradleMargin() {
      return this.getTopEdgeTreatment().getFabCradleMargin();
   }

   public float getFabCradleRoundedCornerRadius() {
      return this.getTopEdgeTreatment().getFabCradleRoundedCornerRadius();
   }

   public boolean getHideOnScroll() {
      return this.hideOnScroll;
   }

   protected void onAttachedToWindow() {
      super.onAttachedToWindow();
      MaterialShapeUtils.setParentAbsoluteElevation(this, this.materialShapeDrawable);
      if (this.getParent() instanceof ViewGroup) {
         ((ViewGroup)this.getParent()).setClipChildren(false);
      }

   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      super.onLayout(var1, var2, var3, var4, var5);
      if (var1) {
         this.cancelAnimations();
         this.setCutoutState();
      }

      this.setActionMenuViewPosition();
   }

   protected void onRestoreInstanceState(Parcelable var1) {
      if (!(var1 instanceof SavedState)) {
         super.onRestoreInstanceState(var1);
      } else {
         SavedState var2 = (SavedState)var1;
         super.onRestoreInstanceState(var2.getSuperState());
         this.fabAlignmentMode = var2.fabAlignmentMode;
         this.fabAttached = var2.fabAttached;
      }
   }

   protected Parcelable onSaveInstanceState() {
      SavedState var1 = new SavedState(super.onSaveInstanceState());
      var1.fabAlignmentMode = this.fabAlignmentMode;
      var1.fabAttached = this.fabAttached;
      return var1;
   }

   public void performHide() {
      this.getBehavior().slideDown(this);
   }

   public void performShow() {
      this.getBehavior().slideUp(this);
   }

   void removeAnimationListener(AnimationListener var1) {
      ArrayList var2 = this.animationListeners;
      if (var2 != null) {
         var2.remove(var1);
      }
   }

   public void replaceMenu(int var1) {
      if (var1 != 0) {
         this.pendingMenuResId = 0;
         this.getMenu().clear();
         this.inflateMenu(var1);
      }

   }

   public void setBackgroundTint(ColorStateList var1) {
      DrawableCompat.setTintList(this.materialShapeDrawable, var1);
   }

   public void setCradleVerticalOffset(float var1) {
      if (var1 != this.getCradleVerticalOffset()) {
         this.getTopEdgeTreatment().setCradleVerticalOffset(var1);
         this.materialShapeDrawable.invalidateSelf();
         this.setCutoutState();
      }

   }

   public void setElevation(float var1) {
      this.materialShapeDrawable.setElevation(var1);
      int var3 = this.materialShapeDrawable.getShadowRadius();
      int var2 = this.materialShapeDrawable.getShadowOffsetY();
      this.getBehavior().setAdditionalHiddenOffsetY(this, var3 - var2);
   }

   public void setFabAlignmentMode(int var1) {
      this.setFabAlignmentModeAndReplaceMenu(var1, 0);
   }

   public void setFabAlignmentModeAndReplaceMenu(int var1, int var2) {
      this.pendingMenuResId = var2;
      this.menuAnimatingWithFabAlignmentMode = true;
      this.maybeAnimateMenuView(var1, this.fabAttached);
      this.maybeAnimateModeChange(var1);
      this.fabAlignmentMode = var1;
   }

   public void setFabAnimationMode(int var1) {
      this.fabAnimationMode = var1;
   }

   public void setFabCradleMargin(float var1) {
      if (var1 != this.getFabCradleMargin()) {
         this.getTopEdgeTreatment().setFabCradleMargin(var1);
         this.materialShapeDrawable.invalidateSelf();
      }

   }

   public void setFabCradleRoundedCornerRadius(float var1) {
      if (var1 != this.getFabCradleRoundedCornerRadius()) {
         this.getTopEdgeTreatment().setFabCradleRoundedCornerRadius(var1);
         this.materialShapeDrawable.invalidateSelf();
      }

   }

   boolean setFabDiameter(int var1) {
      float var2 = (float)var1;
      if (var2 != this.getTopEdgeTreatment().getFabDiameter()) {
         this.getTopEdgeTreatment().setFabDiameter(var2);
         this.materialShapeDrawable.invalidateSelf();
         return true;
      } else {
         return false;
      }
   }

   public void setHideOnScroll(boolean var1) {
      this.hideOnScroll = var1;
   }

   public void setSubtitle(CharSequence var1) {
   }

   public void setTitle(CharSequence var1) {
   }

   interface AnimationListener {
      void onAnimationEnd(BottomAppBar var1);

      void onAnimationStart(BottomAppBar var1);
   }

   public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {
      private final Rect fabContentRect = new Rect();
      private final View.OnLayoutChangeListener fabLayoutListener = new View.OnLayoutChangeListener(this) {
         final Behavior this$0;

         {
            this.this$0 = var1;
         }

         public void onLayoutChange(View var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
            BottomAppBar var11 = (BottomAppBar)this.this$0.viewRef.get();
            if (var11 != null && var1 instanceof FloatingActionButton) {
               FloatingActionButton var10 = (FloatingActionButton)var1;
               var10.getMeasuredContentRect(this.this$0.fabContentRect);
               var2 = this.this$0.fabContentRect.height();
               var11.setFabDiameter(var2);
               CoordinatorLayout.LayoutParams var12 = (CoordinatorLayout.LayoutParams)var1.getLayoutParams();
               if (this.this$0.originalBottomMargin == 0) {
                  var2 = (var10.getMeasuredHeight() - var2) / 2;
                  var3 = var11.getResources().getDimensionPixelOffset(R.dimen.mtrl_bottomappbar_fab_bottom_margin);
                  var12.bottomMargin = var11.getBottomInset() + (var3 - var2);
                  var12.leftMargin = var11.getLeftInset();
                  var12.rightMargin = var11.getRightInset();
                  if (ViewUtils.isLayoutRtl(var10)) {
                     var12.leftMargin += var11.fabOffsetEndMode;
                  } else {
                     var12.rightMargin += var11.fabOffsetEndMode;
                  }
               }

            } else {
               var1.removeOnLayoutChangeListener(this);
            }
         }
      };
      private int originalBottomMargin;
      private WeakReference<BottomAppBar> viewRef;

      public Behavior() {
      }

      public Behavior(Context var1, AttributeSet var2) {
         super(var1, var2);
      }

      public boolean onLayoutChild(CoordinatorLayout var1, BottomAppBar var2, int var3) {
         this.viewRef = new WeakReference(var2);
         View var4 = var2.findDependentView();
         if (var4 != null && !ViewCompat.isLaidOut(var4)) {
            CoordinatorLayout.LayoutParams var5 = (CoordinatorLayout.LayoutParams)var4.getLayoutParams();
            var5.anchorGravity = 49;
            this.originalBottomMargin = var5.bottomMargin;
            if (var4 instanceof FloatingActionButton) {
               FloatingActionButton var6 = (FloatingActionButton)var4;
               var6.addOnLayoutChangeListener(this.fabLayoutListener);
               var2.addFabAnimationListeners(var6);
            }

            var2.setCutoutState();
         }

         var1.onLayoutChild(var2, var3);
         return super.onLayoutChild(var1, var2, var3);
      }

      public boolean onStartNestedScroll(CoordinatorLayout var1, BottomAppBar var2, View var3, View var4, int var5, int var6) {
         boolean var7;
         if (var2.getHideOnScroll() && super.onStartNestedScroll(var1, var2, var3, var4, var5, var6)) {
            var7 = true;
         } else {
            var7 = false;
         }

         return var7;
      }
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface FabAlignmentMode {
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface FabAnimationMode {
   }

   static class SavedState extends AbsSavedState {
      public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() {
         public SavedState createFromParcel(Parcel var1) {
            return new SavedState(var1, (ClassLoader)null);
         }

         public SavedState createFromParcel(Parcel var1, ClassLoader var2) {
            return new SavedState(var1, var2);
         }

         public SavedState[] newArray(int var1) {
            return new SavedState[var1];
         }
      };
      int fabAlignmentMode;
      boolean fabAttached;

      public SavedState(Parcel var1, ClassLoader var2) {
         super(var1, var2);
         this.fabAlignmentMode = var1.readInt();
         boolean var3;
         if (var1.readInt() != 0) {
            var3 = true;
         } else {
            var3 = false;
         }

         this.fabAttached = var3;
      }

      public SavedState(Parcelable var1) {
         super(var1);
      }

      public void writeToParcel(Parcel var1, int var2) {
         super.writeToParcel(var1, var2);
         var1.writeInt(this.fabAlignmentMode);
         var1.writeInt(this.fabAttached);
      }
   }
}
