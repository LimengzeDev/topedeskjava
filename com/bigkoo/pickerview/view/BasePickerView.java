package com.bigkoo.pickerview.view;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import com.bigkoo.pickerview.configure.PickerOptions;
import com.bigkoo.pickerview.listener.OnDismissListener;
import com.bigkoo.pickerview.utils.PickerViewAnimateUtil;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.view.R.id;
import com.tpln.view.R.layout;
import com.tpln.view.R.style;

public class BasePickerView {
   protected int animGravity = 80;
   protected View clickView;
   protected ViewGroup contentContainer;
   private Context context;
   private ViewGroup dialogView;
   private boolean dismissing;
   private Animation inAnim;
   private boolean isAnim = true;
   private boolean isShowing;
   private Dialog mDialog;
   protected PickerOptions mPickerOptions;
   private final View.OnTouchListener onCancelableTouchListener = new View.OnTouchListener(this) {
      final BasePickerView this$0;

      {
         this.this$0 = var1;
      }

      public boolean onTouch(View var1, MotionEvent var2) {
         if (var2.getAction() == 0) {
            this.this$0.dismiss();
         }

         return false;
      }
   };
   private OnDismissListener onDismissListener;
   private View.OnKeyListener onKeyBackListener = new View.OnKeyListener(this) {
      final BasePickerView this$0;

      {
         this.this$0 = var1;
      }

      public boolean onKey(View var1, int var2, KeyEvent var3) {
         if (var2 == 4 && var3.getAction() == 0 && this.this$0.isShowing()) {
            this.this$0.dismiss();
            return true;
         } else {
            return false;
         }
      }
   };
   private Animation outAnim;
   private ViewGroup rootView;

   public BasePickerView(Context var1) {
      this.context = var1;
   }

   private void dismissDialog() {
      Dialog var1 = this.mDialog;
      if (var1 != null) {
         var1.dismiss();
      }

   }

   private Animation getInAnimation() {
      int var1 = PickerViewAnimateUtil.getAnimationResource(this.animGravity, true);
      return AnimationUtils.loadAnimation(this.context, var1);
   }

   private Animation getOutAnimation() {
      int var1 = PickerViewAnimateUtil.getAnimationResource(this.animGravity, false);
      return AnimationUtils.loadAnimation(this.context, var1);
   }

   private void onAttached(View var1) {
      this.mPickerOptions.decorView.addView(var1);
      if (this.isAnim) {
         this.contentContainer.startAnimation(this.inAnim);
      }

   }

   private void showDialog() {
      Dialog var1 = this.mDialog;
      if (var1 != null) {
         var1.show();
      }

   }

   public void createDialog() {
      if (this.dialogView != null) {
         Dialog var1 = new Dialog(this.context, style.custom_dialog2);
         this.mDialog = var1;
         var1.setCancelable(this.mPickerOptions.cancelable);
         this.mDialog.setContentView(this.dialogView);
         Window var2 = this.mDialog.getWindow();
         if (var2 != null) {
            var2.setWindowAnimations(style.picker_view_scale_anim);
            var2.setGravity(17);
         }

         this.mDialog.setOnDismissListener(new DialogInterface.OnDismissListener(this) {
            final BasePickerView this$0;

            {
               this.this$0 = var1;
            }

            public void onDismiss(DialogInterface var1) {
               if (this.this$0.onDismissListener != null) {
                  this.this$0.onDismissListener.onDismiss(this.this$0);
               }

            }
         });
      }

   }

   public void dismiss() {
      if (this.isDialog()) {
         this.dismissDialog();
      } else {
         if (this.dismissing) {
            return;
         }

         if (this.isAnim) {
            this.outAnim.setAnimationListener(new Animation.AnimationListener(this) {
               final BasePickerView this$0;

               {
                  this.this$0 = var1;
               }

               public void onAnimationEnd(Animation var1) {
                  this.this$0.dismissImmediately();
               }

               public void onAnimationRepeat(Animation var1) {
               }

               public void onAnimationStart(Animation var1) {
               }
            });
            this.contentContainer.startAnimation(this.outAnim);
         } else {
            this.dismissImmediately();
         }

         this.dismissing = true;
      }

   }

   public void dismissImmediately() {
      this.mPickerOptions.decorView.post(new Runnable(this) {
         final BasePickerView this$0;

         {
            this.this$0 = var1;
         }

         public void run() {
            this.this$0.mPickerOptions.decorView.removeView(this.this$0.rootView);
            this.this$0.isShowing = false;
            this.this$0.dismissing = false;
            if (this.this$0.onDismissListener != null) {
               this.this$0.onDismissListener.onDismiss(this.this$0);
            }

         }
      });
   }

   public View findViewById(int var1) {
      return this.contentContainer.findViewById(var1);
   }

   public Dialog getDialog() {
      return this.mDialog;
   }

   public ViewGroup getDialogContainerLayout() {
      return this.contentContainer;
   }

   protected void initAnim() {
      this.inAnim = this.getInAnimation();
      this.outAnim = this.getOutAnimation();
   }

   protected void initEvents() {
   }

   protected void initViews() {
      FrameLayout.LayoutParams var1 = new FrameLayout.LayoutParams(-1, -2, 80);
      LayoutInflater var2 = LayoutInflater.from(this.context);
      ViewGroup var3;
      if (this.isDialog()) {
         var3 = (ViewGroup)var2.inflate(layout.layout_basepickerview, (ViewGroup)null, false);
         this.dialogView = var3;
         var3.setBackgroundColor(0);
         this.contentContainer = (ViewGroup)this.dialogView.findViewById(id.content_container);
         var1.leftMargin = 30;
         var1.rightMargin = 30;
         this.contentContainer.setLayoutParams(var1);
         this.createDialog();
         this.dialogView.setOnClickListener(new View.OnClickListener(this) {
            final BasePickerView this$0;

            {
               this.this$0 = var1;
            }

            public void onClick(View var1) {
               this.this$0.dismiss();
               SensorsDataAutoTrackHelper.trackViewOnClick(var1);
            }
         });
      } else {
         if (this.mPickerOptions.decorView == null) {
            this.mPickerOptions.decorView = (ViewGroup)((Activity)this.context).getWindow().getDecorView();
         }

         var3 = (ViewGroup)var2.inflate(layout.layout_basepickerview, this.mPickerOptions.decorView, false);
         this.rootView = var3;
         var3.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
         if (this.mPickerOptions.outSideColor != -1) {
            this.rootView.setBackgroundColor(this.mPickerOptions.outSideColor);
         }

         var3 = (ViewGroup)this.rootView.findViewById(id.content_container);
         this.contentContainer = var3;
         var3.setLayoutParams(var1);
      }

      this.setKeyBackCancelable(true);
   }

   public boolean isDialog() {
      return false;
   }

   public boolean isShowing() {
      boolean var2 = this.isDialog();
      boolean var1 = false;
      if (var2) {
         return false;
      } else {
         if (this.rootView.getParent() != null || this.isShowing) {
            var1 = true;
         }

         return var1;
      }
   }

   public void setDialogOutSideCancelable() {
      Dialog var1 = this.mDialog;
      if (var1 != null) {
         var1.setCancelable(this.mPickerOptions.cancelable);
      }

   }

   public void setKeyBackCancelable(boolean var1) {
      ViewGroup var2;
      if (this.isDialog()) {
         var2 = this.dialogView;
      } else {
         var2 = this.rootView;
      }

      var2.setFocusable(var1);
      var2.setFocusableInTouchMode(var1);
      if (var1) {
         var2.setOnKeyListener(this.onKeyBackListener);
      } else {
         var2.setOnKeyListener((View.OnKeyListener)null);
      }

   }

   public BasePickerView setOnDismissListener(OnDismissListener var1) {
      this.onDismissListener = var1;
      return this;
   }

   protected BasePickerView setOutSideCancelable(boolean var1) {
      ViewGroup var2 = this.rootView;
      if (var2 != null) {
         View var3 = var2.findViewById(id.outmost_container);
         if (var1) {
            var3.setOnTouchListener(this.onCancelableTouchListener);
         } else {
            var3.setOnTouchListener((View.OnTouchListener)null);
         }
      }

      return this;
   }

   public void show() {
      if (this.isDialog()) {
         this.showDialog();
      } else {
         if (this.isShowing()) {
            return;
         }

         this.isShowing = true;
         this.onAttached(this.rootView);
         this.rootView.requestFocus();
      }

   }

   public void show(View var1) {
      this.clickView = var1;
      this.show();
   }

   public void show(View var1, boolean var2) {
      this.clickView = var1;
      this.isAnim = var2;
      this.show();
   }

   public void show(boolean var1) {
      this.show((View)null, var1);
   }
}
