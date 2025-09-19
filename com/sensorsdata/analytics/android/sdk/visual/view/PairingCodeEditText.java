package com.sensorsdata.analytics.android.sdk.visual.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Paint.Align;
import android.graphics.Paint.Style;
import android.os.Build.VERSION;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.WindowManager;
import android.view.View.MeasureSpec;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import java.util.Timer;
import java.util.TimerTask;

class PairingCodeEditText extends EditText implements IPairingCodeInterface, TextWatcher {
   private static final int DEFAULT_CURSOR_DURATION = 400;
   private boolean isCursorShowing;
   private float mBottomLineHeight;
   private int mBottomNormalColor;
   private Paint mBottomNormalPaint;
   private int mBottomSelectedColor;
   private Paint mBottomSelectedPaint;
   private int mCurrentPosition;
   private int mCursorColor;
   private int mCursorDuration;
   private Paint mCursorPaint;
   private Timer mCursorTimer;
   private TimerTask mCursorTimerTask;
   private int mCursorWidth;
   private int mEachRectLength;
   private int mFigures;
   private Paint mNormalBackgroundPaint;
   private int mPairingCodeMargin;
   private int mSelectedBackgroundColor;
   private Paint mSelectedBackgroundPaint;
   private IPairingCodeInterface.OnPairingCodeChangedListener onCodeChangedListener;

   public PairingCodeEditText(Context var1) {
      this(var1, (AttributeSet)null);
   }

   public PairingCodeEditText(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public PairingCodeEditText(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.mCurrentPosition = 0;
      this.mEachRectLength = 0;
      this.initAttrs();
      this.setBackgroundColor(this.getColor(17170445));
      this.initPaint();
      this.initCursorTimer();
      this.setFocusableInTouchMode(true);
      this.setSelection(this.getText().length());
      this.requestFocus();
      super.addTextChangedListener(this);
   }

   private int dp2px(int var1) {
      return (int)TypedValue.applyDimension(1, (float)var1, this.getResources().getDisplayMetrics());
   }

   private int getColor(int var1) {
      return this.getContext().getResources().getColor(var1);
   }

   static int getScreenWidth(Context var0) {
      DisplayMetrics var1 = new DisplayMetrics();
      WindowManager var2 = (WindowManager)var0.getSystemService("window");
      if (var2 != null) {
         var2.getDefaultDisplay().getMetrics(var1);
      }

      return var1.widthPixels;
   }

   private void initAttrs() {
      this.mFigures = 4;
      this.mPairingCodeMargin = this.dp2px(10);
      this.mBottomSelectedColor = Color.parseColor("#00c48e");
      this.mBottomNormalColor = this.getColor(17170432);
      this.mBottomLineHeight = (float)this.dp2px(2);
      this.mSelectedBackgroundColor = this.getColor(17170445);
      this.mCursorWidth = this.dp2px(1);
      this.mCursorColor = Color.parseColor("#00c48e");
      this.mCursorDuration = 400;
      if (VERSION.SDK_INT >= 17) {
         this.setLayoutDirection(0);
      }

   }

   private void initCursorTimer() {
      this.mCursorTimerTask = new TimerTask(this) {
         final PairingCodeEditText this$0;

         {
            this.this$0 = var1;
         }

         public void run() {
            PairingCodeEditText var1 = this.this$0;
            var1.isCursorShowing = var1.isCursorShowing ^ true;
            this.this$0.postInvalidate();
         }
      };
      this.mCursorTimer = new Timer();
   }

   private void initPaint() {
      Paint var1 = new Paint();
      this.mSelectedBackgroundPaint = var1;
      var1.setColor(this.mSelectedBackgroundColor);
      var1 = new Paint();
      this.mNormalBackgroundPaint = var1;
      var1.setColor(this.getColor(17170445));
      this.mBottomSelectedPaint = new Paint();
      this.mBottomNormalPaint = new Paint();
      this.mBottomSelectedPaint.setColor(this.mBottomSelectedColor);
      this.mBottomNormalPaint.setColor(this.mBottomNormalColor);
      this.mBottomSelectedPaint.setStrokeWidth(this.mBottomLineHeight);
      this.mBottomNormalPaint.setStrokeWidth(this.mBottomLineHeight);
      var1 = new Paint();
      this.mCursorPaint = var1;
      var1.setAntiAlias(true);
      this.mCursorPaint.setColor(this.mCursorColor);
      this.mCursorPaint.setStyle(Style.FILL_AND_STROKE);
      this.mCursorPaint.setStrokeWidth((float)this.mCursorWidth);
   }

   public void afterTextChanged(Editable var1) {
      this.mCurrentPosition = this.getText().length();
      this.postInvalidate();
      if (this.getText().length() == this.mFigures) {
         IPairingCodeInterface.OnPairingCodeChangedListener var2 = this.onCodeChangedListener;
         if (var2 != null) {
            var2.onInputCompleted(this.getText());
         }
      } else if (this.getText().length() > this.mFigures) {
         this.getText().delete(this.mFigures, this.getText().length());
      }

   }

   public void beforeTextChanged(CharSequence var1, int var2, int var3, int var4) {
      this.mCurrentPosition = this.getText().length();
      this.postInvalidate();
   }

   void clearText() {
      this.getText().delete(0, this.getText().length());
   }

   void hiddenKeyBord() {
      InputMethodManager var1 = (InputMethodManager)this.getContext().getSystemService("input_method");
      if (var1 != null) {
         var1.hideSoftInputFromWindow(this.getWindowToken(), 0);
      }

   }

   protected void onAttachedToWindow() {
      super.onAttachedToWindow();
      this.mCursorTimer.scheduleAtFixedRate(this.mCursorTimerTask, 0L, (long)this.mCursorDuration);
   }

   protected void onDetachedFromWindow() {
      super.onDetachedFromWindow();
      this.mCursorTimer.cancel();
   }

   protected void onDraw(Canvas var1) {
      this.mCurrentPosition = this.getText().length();
      int var8 = this.mEachRectLength - this.getPaddingLeft() - this.getPaddingRight();
      int var7 = this.getMeasuredHeight() - this.getPaddingTop() - this.getPaddingBottom();
      int var6 = 0;

      int var5;
      int var9;
      int var10;
      for(var5 = 0; var5 < this.mFigures; ++var5) {
         var1.save();
         var10 = var8 * var5 + this.mPairingCodeMargin * var5;
         var9 = var8 + var10;
         if (var5 == this.mCurrentPosition) {
            var1.drawRect((float)var10, 0.0F, (float)var9, (float)var7, this.mSelectedBackgroundPaint);
         } else {
            var1.drawRect((float)var10, 0.0F, (float)var9, (float)var7, this.mNormalBackgroundPaint);
         }

         var1.restore();
      }

      String var13 = this.getText().toString();

      float var2;
      for(var5 = 0; var5 < var13.length(); ++var5) {
         var1.save();
         var2 = (float)(var8 * var5 + this.mPairingCodeMargin * var5 + var8 / 2);
         TextPaint var12 = this.getPaint();
         var12.setTextAlign(Align.CENTER);
         var12.setColor(this.getCurrentTextColor());
         Paint.FontMetrics var14 = var12.getFontMetrics();
         float var4 = ((float)var7 - var14.bottom + var14.top) / 2.0F;
         float var3 = var14.top;
         var1.drawText(String.valueOf(var13.charAt(var5)), var2, var4 - var3, var12);
         var1.restore();
      }

      for(var5 = var6; var5 < this.mFigures; ++var5) {
         var1.save();
         var2 = (float)var7 - this.mBottomLineHeight / 2.0F;
         var6 = var8 * var5 + this.mPairingCodeMargin * var5;
         var9 = var8 + var6;
         if (var5 < this.mCurrentPosition) {
            var1.drawLine((float)var6, var2, (float)var9, var2, this.mBottomSelectedPaint);
         } else {
            var1.drawLine((float)var6, var2, (float)var9, var2, this.mBottomNormalPaint);
         }

         var1.restore();
      }

      boolean var11;
      if (VERSION.SDK_INT >= 16) {
         var11 = this.isCursorVisible();
      } else {
         var11 = true;
      }

      if (!this.isCursorShowing && var11 && this.mCurrentPosition < this.mFigures && this.hasFocus()) {
         var1.save();
         var10 = this.mCurrentPosition;
         var6 = this.mPairingCodeMargin;
         var5 = var8 / 2;
         var9 = var7 / 4;
         var2 = (float)(var10 * (var6 + var8) + var5);
         var1.drawLine(var2, (float)var9, var2, (float)(var7 - var9), this.mCursorPaint);
         var1.restore();
      }

   }

   protected void onMeasure(int var1, int var2) {
      int var3 = MeasureSpec.getMode(var1);
      var1 = MeasureSpec.getSize(var1);
      if (var3 != 1073741824) {
         var1 = getScreenWidth(this.getContext());
      }

      var3 = this.mPairingCodeMargin;
      int var4 = this.mFigures;
      this.mEachRectLength = (var1 - var3 * (var4 - 1)) / var4;
      var3 = MeasureSpec.getMode(var2);
      var2 = MeasureSpec.getSize(var2);
      if (var3 != 1073741824) {
         var2 = this.mEachRectLength;
      }

      this.setMeasuredDimension(var1, var2);
   }

   public void onTextChanged(CharSequence var1, int var2, int var3, int var4) {
      this.mCurrentPosition = this.getText().length();
      this.postInvalidate();
      IPairingCodeInterface.OnPairingCodeChangedListener var5 = this.onCodeChangedListener;
      if (var5 != null) {
         var5.onPairingCodeChanged(this.getText(), var2, var3, var4);
      }

   }

   public void setBottomLineHeight(int var1) {
      this.mBottomLineHeight = (float)var1;
      this.postInvalidate();
   }

   public void setBottomNormalColor(int var1) {
      this.mBottomSelectedColor = this.getColor(var1);
      this.postInvalidate();
   }

   public void setBottomSelectedColor(int var1) {
      this.mBottomSelectedColor = this.getColor(var1);
      this.postInvalidate();
   }

   public final void setCursorVisible(boolean var1) {
      super.setCursorVisible(var1);
   }

   public void setFigures(int var1) {
      this.mFigures = var1;
      this.postInvalidate();
   }

   public void setOnPairingCodeChangedListener(IPairingCodeInterface.OnPairingCodeChangedListener var1) {
      this.onCodeChangedListener = var1;
   }

   public void setPairingCodeMargin(int var1) {
      this.mPairingCodeMargin = var1;
      this.postInvalidate();
   }

   public void setSelectedBackgroundColor(int var1) {
      this.mSelectedBackgroundColor = this.getColor(var1);
      this.postInvalidate();
   }

   void showKeyBoard(Context var1) {
      InputMethodManager var2 = (InputMethodManager)var1.getSystemService("input_method");
      if (var2 != null) {
         var2.showSoftInput(this, 2);
      }

   }
}
