package com.google.android.material.snackbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.View.MeasureSpec;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.R;

public class Snackbar extends BaseTransientBottomBar<Snackbar> {
   private static final int[] SNACKBAR_BUTTON_STYLE_ATTR;
   private static final int[] SNACKBAR_CONTENT_STYLE_ATTRS;
   private final AccessibilityManager accessibilityManager;
   private BaseTransientBottomBar.BaseCallback<Snackbar> callback;
   private boolean hasAction;

   static {
      SNACKBAR_BUTTON_STYLE_ATTR = new int[]{R.attr.snackbarButtonStyle};
      SNACKBAR_CONTENT_STYLE_ATTRS = new int[]{R.attr.snackbarButtonStyle, R.attr.snackbarTextViewStyle};
   }

   private Snackbar(Context var1, ViewGroup var2, View var3, com.google.android.material.snackbar.ContentViewCallback var4) {
      super(var1, var2, var3, var4);
      this.accessibilityManager = (AccessibilityManager)var2.getContext().getSystemService("accessibility");
   }

   private static ViewGroup findSuitableParent(View var0) {
      ViewGroup var3 = null;
      View var2 = var0;

      ViewGroup var1;
      do {
         if (var2 instanceof CoordinatorLayout) {
            return (ViewGroup)var2;
         }

         var1 = var3;
         if (var2 instanceof FrameLayout) {
            if (var2.getId() == 16908290) {
               return (ViewGroup)var2;
            }

            var1 = (ViewGroup)var2;
         }

         var0 = var2;
         if (var2 != null) {
            ViewParent var4 = var2.getParent();
            if (var4 instanceof View) {
               var0 = (View)var4;
            } else {
               var0 = null;
            }
         }

         var3 = var1;
         var2 = var0;
      } while(var0 != null);

      return var1;
   }

   @Deprecated
   protected static boolean hasSnackbarButtonStyleAttr(Context var0) {
      TypedArray var3 = var0.obtainStyledAttributes(SNACKBAR_BUTTON_STYLE_ATTR);
      boolean var2 = false;
      int var1 = var3.getResourceId(0, -1);
      var3.recycle();
      if (var1 != -1) {
         var2 = true;
      }

      return var2;
   }

   private static boolean hasSnackbarContentStyleAttrs(Context var0) {
      TypedArray var5 = var0.obtainStyledAttributes(SNACKBAR_CONTENT_STYLE_ATTRS);
      boolean var4 = false;
      int var2 = var5.getResourceId(0, -1);
      int var1 = var5.getResourceId(1, -1);
      var5.recycle();
      boolean var3 = var4;
      if (var2 != -1) {
         var3 = var4;
         if (var1 != -1) {
            var3 = true;
         }
      }

      return var3;
   }

   public static Snackbar make(Context var0, View var1, CharSequence var2, int var3) {
      return makeInternal(var0, var1, var2, var3);
   }

   public static Snackbar make(View var0, int var1, int var2) {
      return make(var0, var0.getResources().getText(var1), var2);
   }

   public static Snackbar make(View var0, CharSequence var1, int var2) {
      return makeInternal((Context)null, var0, var1, var2);
   }

   private static Snackbar makeInternal(Context var0, View var1, CharSequence var2, int var3) {
      ViewGroup var5 = findSuitableParent(var1);
      if (var5 != null) {
         Context var9 = var0;
         if (var0 == null) {
            var9 = var5.getContext();
         }

         LayoutInflater var6 = LayoutInflater.from(var9);
         int var4;
         if (hasSnackbarContentStyleAttrs(var9)) {
            var4 = R.layout.mtrl_layout_snackbar_include;
         } else {
            var4 = R.layout.design_layout_snackbar_include;
         }

         SnackbarContentLayout var7 = (SnackbarContentLayout)var6.inflate(var4, var5, false);
         Snackbar var8 = new Snackbar(var9, var5, var7, var7);
         var8.setText(var2);
         var8.setDuration(var3);
         return var8;
      } else {
         throw new IllegalArgumentException("No suitable parent found from the given view. Please provide a valid view.");
      }
   }

   public void dismiss() {
      super.dismiss();
   }

   public int getDuration() {
      int var2 = super.getDuration();
      if (var2 == -2) {
         return -2;
      } else if (VERSION.SDK_INT >= 29) {
         byte var3;
         if (this.hasAction) {
            var3 = 4;
         } else {
            var3 = 0;
         }

         return this.accessibilityManager.getRecommendedTimeoutMillis(var2, var3 | 1 | 2);
      } else {
         int var1 = var2;
         if (this.hasAction) {
            var1 = var2;
            if (this.accessibilityManager.isTouchExplorationEnabled()) {
               var1 = -2;
            }
         }

         return var1;
      }
   }

   public boolean isShown() {
      return super.isShown();
   }

   public Snackbar setAction(int var1, View.OnClickListener var2) {
      return this.setAction(this.getContext().getText(var1), var2);
   }

   public Snackbar setAction(CharSequence var1, View.OnClickListener var2) {
      Button var3 = ((SnackbarContentLayout)this.view.getChildAt(0)).getActionView();
      if (!TextUtils.isEmpty(var1) && var2 != null) {
         this.hasAction = true;
         var3.setVisibility(0);
         var3.setText(var1);
         var3.setOnClickListener(new View.OnClickListener(this, var2) {
            final Snackbar this$0;
            final View.OnClickListener val$listener;

            {
               this.this$0 = var1;
               this.val$listener = var2;
            }

            public void onClick(View var1) {
               this.val$listener.onClick(var1);
               this.this$0.dispatchDismiss(1);
            }
         });
      } else {
         var3.setVisibility(8);
         var3.setOnClickListener((View.OnClickListener)null);
         this.hasAction = false;
      }

      return this;
   }

   public Snackbar setActionTextColor(int var1) {
      ((SnackbarContentLayout)this.view.getChildAt(0)).getActionView().setTextColor(var1);
      return this;
   }

   public Snackbar setActionTextColor(ColorStateList var1) {
      ((SnackbarContentLayout)this.view.getChildAt(0)).getActionView().setTextColor(var1);
      return this;
   }

   public Snackbar setBackgroundTint(int var1) {
      return this.setBackgroundTintList(ColorStateList.valueOf(var1));
   }

   public Snackbar setBackgroundTintList(ColorStateList var1) {
      this.view.setBackgroundTintList(var1);
      return this;
   }

   public Snackbar setBackgroundTintMode(PorterDuff.Mode var1) {
      this.view.setBackgroundTintMode(var1);
      return this;
   }

   @Deprecated
   public Snackbar setCallback(Callback var1) {
      BaseTransientBottomBar.BaseCallback var2 = this.callback;
      if (var2 != null) {
         this.removeCallback(var2);
      }

      if (var1 != null) {
         this.addCallback(var1);
      }

      this.callback = var1;
      return this;
   }

   public Snackbar setMaxInlineActionWidth(int var1) {
      ((SnackbarContentLayout)this.view.getChildAt(0)).setMaxInlineActionWidth(var1);
      return this;
   }

   public Snackbar setText(int var1) {
      return this.setText(this.getContext().getText(var1));
   }

   public Snackbar setText(CharSequence var1) {
      ((SnackbarContentLayout)this.view.getChildAt(0)).getMessageView().setText(var1);
      return this;
   }

   public Snackbar setTextColor(int var1) {
      ((SnackbarContentLayout)this.view.getChildAt(0)).getMessageView().setTextColor(var1);
      return this;
   }

   public Snackbar setTextColor(ColorStateList var1) {
      ((SnackbarContentLayout)this.view.getChildAt(0)).getMessageView().setTextColor(var1);
      return this;
   }

   public void show() {
      super.show();
   }

   public static class Callback extends BaseTransientBottomBar.BaseCallback<Snackbar> {
      public static final int DISMISS_EVENT_ACTION = 1;
      public static final int DISMISS_EVENT_CONSECUTIVE = 4;
      public static final int DISMISS_EVENT_MANUAL = 3;
      public static final int DISMISS_EVENT_SWIPE = 0;
      public static final int DISMISS_EVENT_TIMEOUT = 2;

      public void onDismissed(Snackbar var1, int var2) {
      }

      public void onShown(Snackbar var1) {
      }
   }

   public static final class SnackbarLayout extends BaseTransientBottomBar.SnackbarBaseLayout {
      public SnackbarLayout(Context var1) {
         super(var1);
      }

      public SnackbarLayout(Context var1, AttributeSet var2) {
         super(var1, var2);
      }

      protected void onMeasure(int var1, int var2) {
         super.onMeasure(var1, var2);
         var2 = this.getChildCount();
         int var5 = this.getMeasuredWidth();
         int var4 = this.getPaddingLeft();
         int var3 = this.getPaddingRight();

         for(var1 = 0; var1 < var2; ++var1) {
            View var6 = this.getChildAt(var1);
            if (var6.getLayoutParams().width == -1) {
               var6.measure(MeasureSpec.makeMeasureSpec(var5 - var4 - var3, 1073741824), MeasureSpec.makeMeasureSpec(var6.getMeasuredHeight(), 1073741824));
            }
         }

      }
   }
}
