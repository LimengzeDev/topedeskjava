package com.tpln.view.widget.circleprogressbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.Paint.Align;
import android.graphics.Paint.Cap;
import android.graphics.Shader.TileMode;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import com.tpln.core.utils.ScreenUtils;
import com.tpln.view.R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Field;

public class CircleProgressBar extends ProgressBar {
   private static final String COLOR_FFD3D3D5 = "#ffe3e3e5";
   private static final String COLOR_FFF2A670 = "#fff2a670";
   private static final int DEFAULT_LINE_COUNT = 45;
   private static final float DEFAULT_LINE_WIDTH = 4.0F;
   private static final String DEFAULT_PATTERN = "%d%%";
   private static final float DEFAULT_PROGRESS_STROKE_WIDTH = 1.0F;
   private static final float DEFAULT_PROGRESS_TEXT_SIZE = 11.0F;
   private static final float DEFAULT_START_DEGREE = -90.0F;
   private static final int LINE = 0;
   private static final int LINEAR = 0;
   private static final int RADIAL = 1;
   private static final int SOLID = 1;
   private static final int SOLID_LINE = 2;
   private static final int SWEEP = 2;
   private int mBackgroundColor;
   private final Paint mBackgroundPaint;
   private Paint.Cap mCap;
   private float mCenterX;
   private float mCenterY;
   private boolean mDrawProgressText;
   private int mLineCount;
   private float mLineWidth;
   private int mProgressBackgroundColor;
   private final Paint mProgressBackgroundPaint;
   private int mProgressEndColor;
   private final Paint mProgressPaint;
   private final RectF mProgressRectF;
   private int mProgressStartColor;
   private float mProgressStrokeWidth;
   private int mProgressTextColor;
   private String mProgressTextFormatPattern;
   private final Paint mProgressTextPaint;
   private final Rect mProgressTextRect;
   private float mProgressTextSize;
   private float mRadius;
   private int mShader;
   private int mStyle;

   public CircleProgressBar(Context var1) {
      this(var1, (AttributeSet)null);
   }

   public CircleProgressBar(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.mProgressRectF = new RectF();
      this.mProgressTextRect = new Rect();
      this.mProgressPaint = new Paint(1);
      this.mProgressBackgroundPaint = new Paint(1);
      this.mBackgroundPaint = new Paint(1);
      this.mProgressTextPaint = new Paint(1);
      this.adjustIndeterminate();
      this.initFromAttributes(var1, var2);
      this.initPaint();
   }

   private void adjustIndeterminate() {
      try {
         Field var1 = ProgressBar.class.getDeclaredField("mOnlyIndeterminate");
         var1.setAccessible(true);
         var1.set(this, false);
         var1 = ProgressBar.class.getDeclaredField("mIndeterminate");
         var1.setAccessible(true);
         var1.set(this, false);
         var1 = ProgressBar.class.getDeclaredField("mCurrentDrawable");
         var1.setAccessible(true);
         var1.set(this, (Object)null);
      } catch (NoSuchFieldException var2) {
         var2.printStackTrace();
      } catch (IllegalAccessException var3) {
         var3.printStackTrace();
      }

   }

   private void drawBackground(Canvas var1) {
      if (this.mBackgroundColor != 0) {
         float var2 = this.mCenterX;
         var1.drawCircle(var2, var2, this.mRadius, this.mBackgroundPaint);
      }

   }

   private void drawLineProgress(Canvas var1) {
      float var4 = (float)(6.283185307179586 / (double)this.mLineCount);
      float var5 = this.mRadius;
      float var6 = var5 - this.mLineWidth;
      int var12 = (int)((float)this.getProgress() / (float)this.getMax() * (float)this.mLineCount);

      for(int var11 = 0; var11 < this.mLineCount; ++var11) {
         float var7 = (float)var11;
         float var8 = this.mCenterX;
         double var2 = (double)(var7 * var4);
         var7 = var8 + (float)Math.sin(var2) * var6;
         var8 = this.mCenterX - (float)Math.cos(var2) * var6;
         float var9 = this.mCenterX + (float)Math.sin(var2) * var5;
         float var10 = this.mCenterX - (float)Math.cos(var2) * var5;
         if (var11 < var12) {
            var1.drawLine(var7, var8, var9, var10, this.mProgressPaint);
         } else {
            var1.drawLine(var7, var8, var9, var10, this.mProgressBackgroundPaint);
         }
      }

   }

   private void drawProgress(Canvas var1) {
      int var2 = this.mStyle;
      if (var2 != 1) {
         if (var2 != 2) {
            this.drawLineProgress(var1);
         } else {
            this.drawSolidLineProgress(var1);
         }
      } else {
         this.drawSolidProgress(var1);
      }

   }

   private void drawProgressText(Canvas var1) {
      if (this.mDrawProgressText) {
         String var2 = String.format(this.mProgressTextFormatPattern, 7 - this.getProgress() / 10);
         this.mProgressTextPaint.setTextSize(this.mProgressTextSize);
         this.mProgressTextPaint.setColor(this.mProgressTextColor);
         this.mProgressTextPaint.getTextBounds(var2, 0, var2.length(), this.mProgressTextRect);
         var1.drawText(var2, this.mCenterX, this.mCenterY + (float)(this.mProgressTextRect.height() / 2), this.mProgressTextPaint);
      }
   }

   private void drawSolidLineProgress(Canvas var1) {
      var1.drawArc(this.mProgressRectF, -90.0F, 360.0F, false, this.mProgressBackgroundPaint);
      var1.drawArc(this.mProgressRectF, -90.0F, (float)this.getProgress() * 360.0F / (float)this.getMax(), false, this.mProgressPaint);
   }

   private void drawSolidProgress(Canvas var1) {
      var1.drawArc(this.mProgressRectF, -90.0F, 360.0F, false, this.mProgressBackgroundPaint);
      var1.drawArc(this.mProgressRectF, -90.0F, (float)this.getProgress() * 360.0F / (float)this.getMax(), true, this.mProgressPaint);
   }

   private void initFromAttributes(Context var1, AttributeSet var2) {
      TypedArray var4 = var1.obtainStyledAttributes(var2, R.styleable.CircleProgressBar);
      this.mBackgroundColor = var4.getColor(R.styleable.CircleProgressBar_background_color, 0);
      this.mDrawProgressText = var4.getBoolean(R.styleable.CircleProgressBar_draw_progress_text, true);
      this.mLineCount = var4.getInt(R.styleable.CircleProgressBar_line_count, 45);
      String var3;
      if (var4.hasValue(R.styleable.CircleProgressBar_progress_text_format_pattern)) {
         var3 = var4.getString(R.styleable.CircleProgressBar_progress_text_format_pattern);
      } else {
         var3 = "%d%%";
      }

      this.mProgressTextFormatPattern = var3;
      this.mStyle = var4.getInt(R.styleable.CircleProgressBar_style, 0);
      this.mShader = var4.getInt(R.styleable.CircleProgressBar_progress_shader, 0);
      Paint.Cap var5;
      if (var4.hasValue(R.styleable.CircleProgressBar_progress_stroke_cap)) {
         var5 = Cap.values()[var4.getInt(R.styleable.CircleProgressBar_progress_stroke_cap, 0)];
      } else {
         var5 = Cap.BUTT;
      }

      this.mCap = var5;
      this.mLineWidth = (float)var4.getDimensionPixelSize(R.styleable.CircleProgressBar_line_width, ScreenUtils.dp2px(4.0F));
      this.mProgressTextSize = (float)var4.getDimensionPixelSize(R.styleable.CircleProgressBar_cprogress_text_size, ScreenUtils.dp2px(11.0F));
      this.mProgressStrokeWidth = (float)var4.getDimensionPixelSize(R.styleable.CircleProgressBar_progress_stroke_width, ScreenUtils.dp2px(1.0F));
      this.mProgressStartColor = var4.getColor(R.styleable.CircleProgressBar_progress_start_color, Color.parseColor("#fff2a670"));
      this.mProgressEndColor = var4.getColor(R.styleable.CircleProgressBar_progress_end_color, Color.parseColor("#fff2a670"));
      this.mProgressTextColor = var4.getColor(R.styleable.CircleProgressBar_cprogress_text_color, Color.parseColor("#fff2a670"));
      this.mProgressBackgroundColor = var4.getColor(R.styleable.CircleProgressBar_progress_background_color, Color.parseColor("#ffe3e3e5"));
      var4.recycle();
   }

   private void initPaint() {
      this.mProgressTextPaint.setTextAlign(Align.CENTER);
      this.mProgressTextPaint.setTextSize(this.mProgressTextSize);
      Paint var2 = this.mProgressPaint;
      Paint.Style var1;
      if (this.mStyle == 1) {
         var1 = android.graphics.Paint.Style.FILL;
      } else {
         var1 = android.graphics.Paint.Style.STROKE;
      }

      var2.setStyle(var1);
      this.mProgressPaint.setStrokeWidth(this.mProgressStrokeWidth);
      this.mProgressPaint.setColor(this.mProgressStartColor);
      this.mProgressPaint.setStrokeCap(this.mCap);
      var2 = this.mProgressBackgroundPaint;
      if (this.mStyle == 1) {
         var1 = android.graphics.Paint.Style.FILL;
      } else {
         var1 = android.graphics.Paint.Style.STROKE;
      }

      var2.setStyle(var1);
      this.mProgressBackgroundPaint.setStrokeWidth(this.mProgressStrokeWidth);
      this.mProgressBackgroundPaint.setColor(this.mProgressBackgroundColor);
      this.mProgressBackgroundPaint.setStrokeCap(this.mCap);
      this.mBackgroundPaint.setStyle(android.graphics.Paint.Style.FILL);
      this.mBackgroundPaint.setColor(this.mBackgroundColor);
   }

   private void updateProgressShader() {
      int var4 = this.mProgressStartColor;
      int var5 = this.mProgressEndColor;
      Object var6 = null;
      if (var4 != var5) {
         var4 = this.mShader;
         if (var4 == 0) {
            var6 = new LinearGradient(this.mProgressRectF.left, this.mProgressRectF.top, this.mProgressRectF.left, this.mProgressRectF.bottom, this.mProgressStartColor, this.mProgressEndColor, TileMode.CLAMP);
         } else if (var4 != 1) {
            if (var4 == 2) {
               float var3 = (float)((double)this.mProgressStrokeWidth / Math.PI * 2.0 / (double)this.mRadius);
               double var1;
               if (this.mCap == Cap.BUTT && this.mStyle == 2) {
                  var1 = 0.0;
               } else {
                  var1 = Math.toDegrees((double)var3);
               }

               var3 = (float)(-90.0 - var1);
               var6 = new SweepGradient(this.mCenterX, this.mCenterY, new int[]{this.mProgressStartColor, this.mProgressEndColor}, new float[]{0.0F, 1.0F});
               Matrix var7 = new Matrix();
               var7.postRotate(var3, this.mCenterX, this.mCenterY);
               ((Shader)var6).setLocalMatrix(var7);
            }
         } else {
            var6 = new RadialGradient(this.mCenterX, this.mCenterY, this.mRadius, this.mProgressStartColor, this.mProgressEndColor, TileMode.CLAMP);
         }

         this.mProgressPaint.setShader((Shader)var6);
      } else {
         this.mProgressPaint.setShader((Shader)null);
         this.mProgressPaint.setColor(this.mProgressStartColor);
      }

   }

   public int getBackgroundColor() {
      return this.mBackgroundColor;
   }

   public Paint.Cap getCap() {
      return this.mCap;
   }

   public int getLineCount() {
      return this.mLineCount;
   }

   public float getLineWidth() {
      return this.mLineWidth;
   }

   public int getProgressBackgroundColor() {
      return this.mProgressBackgroundColor;
   }

   public int getProgressEndColor() {
      return this.mProgressEndColor;
   }

   public int getProgressStartColor() {
      return this.mProgressStartColor;
   }

   public float getProgressStrokeWidth() {
      return this.mProgressStrokeWidth;
   }

   public int getProgressTextColor() {
      return this.mProgressTextColor;
   }

   public String getProgressTextFormatPattern() {
      return this.mProgressTextFormatPattern;
   }

   public float getProgressTextSize() {
      return this.mProgressTextSize;
   }

   public int getShader() {
      return this.mShader;
   }

   public int getStyle() {
      return this.mStyle;
   }

   protected void onDraw(Canvas var1) {
      synchronized(this){}

      try {
         this.drawBackground(var1);
         this.drawProgress(var1);
         this.drawProgressText(var1);
      } finally {
         ;
      }

   }

   protected void onSizeChanged(int var1, int var2, int var3, int var4) {
      super.onSizeChanged(var1, var2, var3, var4);
      float var6 = (float)(var1 / 2);
      this.mCenterX = var6;
      float var5 = (float)(var2 / 2);
      this.mCenterY = var5;
      var5 = Math.min(var6, var5);
      this.mRadius = var5;
      this.mProgressRectF.top = this.mCenterY - var5;
      this.mProgressRectF.bottom = this.mCenterY + this.mRadius;
      this.mProgressRectF.left = this.mCenterX - this.mRadius;
      this.mProgressRectF.right = this.mCenterX + this.mRadius;
      this.updateProgressShader();
      RectF var7 = this.mProgressRectF;
      var5 = this.mProgressStrokeWidth;
      var7.inset(var5 / 2.0F, var5 / 2.0F);
   }

   public void setBackgroundColor(int var1) {
      this.mBackgroundColor = var1;
      this.mBackgroundPaint.setColor(var1);
      this.invalidate();
   }

   public void setCap(Paint.Cap var1) {
      this.mCap = var1;
      this.mProgressPaint.setStrokeCap(var1);
      this.mProgressBackgroundPaint.setStrokeCap(var1);
      this.invalidate();
   }

   public void setLineCount(int var1) {
      this.mLineCount = var1;
      this.invalidate();
   }

   public void setLineWidth(float var1) {
      this.mLineWidth = var1;
      this.invalidate();
   }

   public void setProgressBackgroundColor(int var1) {
      this.mProgressBackgroundColor = var1;
      this.mProgressBackgroundPaint.setColor(var1);
      this.invalidate();
   }

   public void setProgressEndColor(int var1) {
      this.mProgressEndColor = var1;
      this.updateProgressShader();
      this.invalidate();
   }

   public void setProgressStartColor(int var1) {
      this.mProgressStartColor = var1;
      this.updateProgressShader();
      this.invalidate();
   }

   public void setProgressStrokeWidth(float var1) {
      this.mProgressStrokeWidth = var1;
      this.mProgressRectF.inset(var1 / 2.0F, var1 / 2.0F);
      this.invalidate();
   }

   public void setProgressTextColor(int var1) {
      this.mProgressTextColor = var1;
      this.invalidate();
   }

   public void setProgressTextFormatPattern(String var1) {
      this.mProgressTextFormatPattern = var1;
      this.invalidate();
   }

   public void setProgressTextSize(float var1) {
      this.mProgressTextSize = var1;
      this.invalidate();
   }

   public void setShader(int var1) {
      this.mShader = var1;
      this.updateProgressShader();
      this.invalidate();
   }

   public void setStyle(int var1) {
      this.mStyle = var1;
      Paint var3 = this.mProgressPaint;
      Paint.Style var2;
      if (var1 == 1) {
         var2 = android.graphics.Paint.Style.FILL;
      } else {
         var2 = android.graphics.Paint.Style.STROKE;
      }

      var3.setStyle(var2);
      var3 = this.mProgressBackgroundPaint;
      if (this.mStyle == 1) {
         var2 = android.graphics.Paint.Style.FILL;
      } else {
         var2 = android.graphics.Paint.Style.STROKE;
      }

      var3.setStyle(var2);
      this.invalidate();
   }

   @Retention(RetentionPolicy.SOURCE)
   private @interface ShaderMode {
   }

   @Retention(RetentionPolicy.SOURCE)
   private @interface Style {
   }
}
