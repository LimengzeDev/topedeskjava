package com.github.gzuliyujiang.basepicker;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.Paint.Style;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Bundle;
import android.os.Build.VERSION;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

public abstract class BottomDialog extends Dialog implements DialogInterface.OnShowListener, DialogInterface.OnDismissListener {
   public static final int MATCH_PARENT = -1;
   public static final int WRAP_CONTENT = -2;
   protected Activity activity;
   protected View contentView;
   protected View maskView;

   public BottomDialog(Activity var1) {
      super(var1);
      this.init(var1);
   }

   public BottomDialog(Activity var1, int var2) {
      super(var1, var2);
      this.init(var1);
   }

   private void addMaskView() {
      try {
         this.setDimAmount(0.0F);
         WindowManager.LayoutParams var2 = new WindowManager.LayoutParams();
         var2.width = -1;
         Point var3 = new Point();
         this.activity.getWindowManager().getDefaultDisplay().getRealSize(var3);
         int var1 = this.activity.getResources().getIdentifier("navigation_bar_height", "dimen", "android");
         var2.height = var3.y - this.activity.getResources().getDimensionPixelSize(var1);
         var2.gravity = 48;
         if (VERSION.SDK_INT >= 28) {
            var2.layoutInDisplayCutoutMode = 1;
         }

         var2.systemUiVisibility = 1280;
         if (VERSION.SDK_INT >= 21) {
            var2.flags = Integer.MIN_VALUE;
         }

         var2.type = 1000;
         var2.format = -3;
         var2.token = this.activity.getWindow().getDecorView().getWindowToken();
         View var6 = new View(this.activity);
         this.maskView = var6;
         var6.setBackgroundColor(2130706432);
         this.maskView.setFitsSystemWindows(false);
         var6 = this.maskView;
         View.OnKeyListener var4 = new View.OnKeyListener(this) {
            final BottomDialog this$0;

            {
               this.this$0 = var1;
            }

            public boolean onKey(View var1, int var2, KeyEvent var3) {
               if (var2 == 4) {
                  this.this$0.dismiss();
                  return true;
               } else {
                  return false;
               }
            }
         };
         var6.setOnKeyListener(var4);
         this.activity.getWindowManager().addView(this.maskView, var2);
         PickerLog.print("dialog add mask view");
      } catch (Exception var5) {
         PickerLog.print(var5);
      }

   }

   private void init(Activity var1) {
      this.activity = var1;
      this.onInit(var1);
      PickerLog.print("dialog onInit");
      this.setOwnerActivity(var1);
      this.setCanceledOnTouchOutside(false);
      this.setCancelable(false);
      super.setOnShowListener(this);
      super.setOnDismissListener(this);
      Window var2 = super.getWindow();
      if (var2 != null) {
         var2.requestFeature(1);
         var2.setBackgroundDrawable(new ColorDrawable(0));
         var2.setLayout(var1.getResources().getDisplayMetrics().widthPixels, -2);
         var2.setGravity(17);
         var2.getDecorView().setPadding(0, 0, 0, 0);
      }

      if (VERSION.SDK_INT >= 21) {
         super.create();
      } else {
         this.readyView();
      }

   }

   private void readyView() {
      View var1 = this.createContentView(this.activity);
      this.contentView = var1;
      var1.setFocusable(true);
      this.contentView.setFocusableInTouchMode(true);
      this.setContentView(this.contentView);
      if (this.enableMaskView()) {
         this.addMaskView();
      }

      this.setCancelable(true);
      this.setCanceledOnTouchOutside(true);
      this.setWidth(this.activity.getResources().getDisplayMetrics().widthPixels);
      this.setGravity(80);
      this.initView(this.contentView);
   }

   private void removeMaskView() {
      if (this.maskView != null) {
         try {
            this.activity.getWindowManager().removeViewImmediate(this.maskView);
            PickerLog.print("dialog remove mask view");
         } catch (Exception var2) {
            PickerLog.print(var2);
         }

      }
   }

   protected abstract View createContentView(Activity var1);

   public void dismiss() {
      if (this.isShowing()) {
         try {
            super.dismiss();
            PickerLog.print("dialog dismiss");
         } catch (Exception var2) {
            PickerLog.print(var2);
         }

      }
   }

   protected boolean enableMaskView() {
      return true;
   }

   public final Activity getActivity() {
      return this.activity;
   }

   public final View getContentView() {
      return this.contentView;
   }

   protected void initData() {
      PickerLog.print("dialog initData");
   }

   protected void initView(View var1) {
      PickerLog.print("dialog initView");
   }

   public void onAttachedToWindow() {
      PickerLog.print("dialog attached to window");
      super.onAttachedToWindow();
      this.initData();
   }

   protected final void onCreate(Bundle var1) {
      super.onCreate(var1);
      PickerLog.print("dialog onCreate");
      if (this.contentView == null) {
         this.readyView();
      }

   }

   public void onDetachedFromWindow() {
      super.onDetachedFromWindow();
      PickerLog.print("dialog detached from window");
   }

   public void onDismiss(DialogInterface var1) {
      PickerLog.print("dialog onDismiss");
      this.removeMaskView();
   }

   protected void onInit(Context var1) {
   }

   public void onShow(DialogInterface var1) {
      PickerLog.print("dialog onShow");
   }

   public final void setAnimationStyle(int var1) {
      this.getWindow().setWindowAnimations(var1);
   }

   public final void setBackground(Drawable var1) {
      View var2 = this.contentView;
      if (var2 != null) {
         var2.setBackground(var1);
      }
   }

   public final void setBackgroundColor(int var1) {
      View var2 = this.contentView;
      if (var2 != null) {
         var2.setBackgroundColor(var1);
      }
   }

   public final void setBackgroundColor(boolean var1, int var2) {
      View var4 = this.contentView;
      if (var4 != null) {
         if (!var1) {
            var4.setBackgroundColor(var2);
         } else {
            float var3 = var4.getResources().getDisplayMetrics().density * 25.0F;
            ShapeDrawable var6 = new ShapeDrawable(new RoundRectShape(new float[]{var3, var3, var3, var3, 0.0F, 0.0F, 0.0F, 0.0F}, (RectF)null, (float[])null));
            Paint var5 = var6.getPaint();
            var5.setAntiAlias(true);
            var5.setColor(var2);
            var5.setStyle(Style.FILL);
            this.contentView.setBackground(var6);
         }
      }
   }

   public final void setBackgroundResource(int var1) {
      View var2 = this.contentView;
      if (var2 != null) {
         var2.setBackgroundResource(var1);
      }
   }

   public final void setDimAmount(float var1) {
      this.getWindow().setDimAmount(var1);
   }

   public final void setGravity(int var1) {
      this.getWindow().setGravity(var1);
   }

   public final void setHeight(int var1) {
      this.getWindow().setLayout(this.getWindow().getAttributes().width, var1);
   }

   public final void setLayout(int var1, int var2) {
      this.getWindow().setLayout(var1, var2);
   }

   public void setOnDismissListener(DialogInterface.OnDismissListener var1) {
      if (var1 != null) {
         super.setOnDismissListener(new DialogInterface.OnDismissListener(this, this, var1) {
            final BottomDialog this$0;
            final DialogInterface.OnDismissListener val$current;
            final DialogInterface.OnDismissListener val$listener;

            {
               this.this$0 = var1;
               this.val$current = var2;
               this.val$listener = var3;
            }

            public void onDismiss(DialogInterface var1) {
               this.val$current.onDismiss(var1);
               this.val$listener.onDismiss(var1);
            }
         });
      }
   }

   public void setOnShowListener(DialogInterface.OnShowListener var1) {
      if (var1 != null) {
         super.setOnShowListener(new DialogInterface.OnShowListener(this, this, var1) {
            final BottomDialog this$0;
            final DialogInterface.OnShowListener val$current;
            final DialogInterface.OnShowListener val$listener;

            {
               this.this$0 = var1;
               this.val$current = var2;
               this.val$listener = var3;
            }

            public void onShow(DialogInterface var1) {
               this.val$current.onShow(var1);
               this.val$listener.onShow(var1);
            }
         });
      }
   }

   public final void setWidth(int var1) {
      this.getWindow().setLayout(var1, this.getWindow().getAttributes().height);
   }

   public void show() {
      if (!this.isShowing()) {
         try {
            super.show();
            PickerLog.print("dialog show");
         } catch (Exception var2) {
            PickerLog.print(var2);
         }

      }
   }
}
