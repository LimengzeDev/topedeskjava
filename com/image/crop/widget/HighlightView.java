package com.image.crop.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Paint.Style;
import android.graphics.Path.Direction;
import android.graphics.Region.Op;
import android.os.Build.VERSION;
import android.util.TypedValue;
import android.view.View;
import com.tpln.view.R.attr;
import com.tpln.view.R.styleable;

class HighlightView {
   private static final int DEFAULT_HIGHLIGHT_COLOR = -13388315;
   public static final int GROW_BOTTOM_EDGE = 16;
   public static final int GROW_LEFT_EDGE = 2;
   public static final int GROW_NONE = 1;
   public static final int GROW_RIGHT_EDGE = 4;
   public static final int GROW_TOP_EDGE = 8;
   private static final float HANDLE_RADIUS_DP = 12.0F;
   public static final int MOVE = 32;
   private static final float OUTLINE_DP = 2.0F;
   RectF cropRect;
   Rect drawRect;
   private HandleMode handleMode;
   private final Paint handlePaint = new Paint();
   private float handleRadius;
   private int highlightColor;
   private RectF imageRect;
   private float initialAspectRatio;
   private boolean isFocused;
   private boolean maintainAspectRatio;
   Matrix matrix;
   private ModifyMode modifyMode;
   private final Paint outlinePaint = new Paint();
   private float outlineWidth;
   private final Paint outsidePaint = new Paint();
   private boolean showCircle;
   private boolean showThirds;
   private View viewContext;

   public HighlightView(View var1) {
      this.modifyMode = HighlightView.ModifyMode.None;
      this.handleMode = HighlightView.HandleMode.Changing;
      this.viewContext = var1;
      this.initStyles(var1.getContext());
   }

   private Rect computeLayout() {
      RectF var1 = new RectF(this.cropRect.left, this.cropRect.top, this.cropRect.right, this.cropRect.bottom);
      this.matrix.mapRect(var1);
      return new Rect(Math.round(var1.left), Math.round(var1.top), Math.round(var1.right), Math.round(var1.bottom));
   }

   private float dpToPx(float var1) {
      return var1 * this.viewContext.getResources().getDisplayMetrics().density;
   }

   private void drawCircle(Canvas var1) {
      this.outlinePaint.setStrokeWidth(1.0F);
      var1.drawOval(new RectF(this.drawRect), this.outlinePaint);
   }

   private void drawHandles(Canvas var1) {
      int var5 = this.drawRect.left;
      int var7 = (this.drawRect.right - this.drawRect.left) / 2;
      int var6 = this.drawRect.top;
      int var4 = (this.drawRect.bottom - this.drawRect.top) / 2;
      float var3 = (float)this.drawRect.left;
      float var2 = (float)(var6 + var4);
      var1.drawCircle(var3, var2, this.handleRadius, this.handlePaint);
      var3 = (float)(var5 + var7);
      var1.drawCircle(var3, (float)this.drawRect.top, this.handleRadius, this.handlePaint);
      var1.drawCircle((float)this.drawRect.right, var2, this.handleRadius, this.handlePaint);
      var1.drawCircle(var3, (float)this.drawRect.bottom, this.handleRadius, this.handlePaint);
   }

   private void drawOutsideFallback(Canvas var1) {
      var1.drawRect(0.0F, 0.0F, (float)var1.getWidth(), (float)this.drawRect.top, this.outsidePaint);
      var1.drawRect(0.0F, (float)this.drawRect.bottom, (float)var1.getWidth(), (float)var1.getHeight(), this.outsidePaint);
      var1.drawRect(0.0F, (float)this.drawRect.top, (float)this.drawRect.left, (float)this.drawRect.bottom, this.outsidePaint);
      var1.drawRect((float)this.drawRect.right, (float)this.drawRect.top, (float)var1.getWidth(), (float)this.drawRect.bottom, this.outsidePaint);
   }

   private void drawThirds(Canvas var1) {
      this.outlinePaint.setStrokeWidth(1.0F);
      float var4 = (float)((this.drawRect.right - this.drawRect.left) / 3);
      float var2 = (float)((this.drawRect.bottom - this.drawRect.top) / 3);
      var1.drawLine((float)this.drawRect.left + var4, (float)this.drawRect.top, (float)this.drawRect.left + var4, (float)this.drawRect.bottom, this.outlinePaint);
      float var3 = (float)this.drawRect.left;
      var4 *= 2.0F;
      var1.drawLine(var3 + var4, (float)this.drawRect.top, (float)this.drawRect.left + var4, (float)this.drawRect.bottom, this.outlinePaint);
      var1.drawLine((float)this.drawRect.left, (float)this.drawRect.top + var2, (float)this.drawRect.right, (float)this.drawRect.top + var2, this.outlinePaint);
      var4 = (float)this.drawRect.left;
      var3 = (float)this.drawRect.top;
      var2 *= 2.0F;
      var1.drawLine(var4, var3 + var2, (float)this.drawRect.right, (float)this.drawRect.top + var2, this.outlinePaint);
   }

   private void initStyles(Context var1) {
      TypedValue var2 = new TypedValue();
      var1.getTheme().resolveAttribute(attr.cropImageStyle, var2, true);
      TypedArray var5 = var1.obtainStyledAttributes(var2.resourceId, styleable.CropImageView);

      try {
         this.showThirds = var5.getBoolean(styleable.CropImageView_showThirds, false);
         this.showCircle = var5.getBoolean(styleable.CropImageView_showCircle, false);
         this.highlightColor = var5.getColor(styleable.CropImageView_highlightColor, -13388315);
         this.handleMode = HighlightView.HandleMode.values()[var5.getInt(styleable.CropImageView_showHandles, 0)];
      } finally {
         var5.recycle();
      }

   }

   private boolean isClipPathSupported(Canvas var1) {
      if (VERSION.SDK_INT == 17) {
         return false;
      } else {
         return VERSION.SDK_INT >= 14 && VERSION.SDK_INT <= 15 ? var1.isHardwareAccelerated() ^ true : true;
      }
   }

   protected void draw(Canvas var1) {
      var1.save();
      Path var2 = new Path();
      this.outlinePaint.setStrokeWidth(this.outlineWidth);
      if (!this.hasFocus()) {
         this.outlinePaint.setColor(-16777216);
         var1.drawRect(this.drawRect, this.outlinePaint);
      } else {
         Rect var3 = new Rect();
         this.viewContext.getDrawingRect(var3);
         var2.addRect(new RectF(this.drawRect), Direction.CW);
         this.outlinePaint.setColor(this.highlightColor);
         if (this.isClipPathSupported(var1)) {
            var1.clipPath(var2, Op.DIFFERENCE);
            var1.drawRect(var3, this.outsidePaint);
         } else {
            this.drawOutsideFallback(var1);
         }

         var1.restore();
         var1.drawPath(var2, this.outlinePaint);
         if (this.showThirds) {
            this.drawThirds(var1);
         }

         if (this.showCircle) {
            this.drawCircle(var1);
         }

         if (this.handleMode == HighlightView.HandleMode.Always || this.handleMode == HighlightView.HandleMode.Changing && this.modifyMode == HighlightView.ModifyMode.Grow) {
            this.drawHandles(var1);
         }
      }

   }

   public int getHit(float var1, float var2) {
      Rect var8 = this.computeLayout();
      float var3 = (float)var8.top;
      boolean var4 = false;
      boolean var7;
      if (var2 >= var3 - 20.0F && var2 < (float)var8.bottom + 20.0F) {
         var7 = true;
      } else {
         var7 = false;
      }

      boolean var6 = var4;
      if (var1 >= (float)var8.left - 20.0F) {
         var6 = var4;
         if (var1 < (float)var8.right + 20.0F) {
            var6 = true;
         }
      }

      int var5;
      if (Math.abs((float)var8.left - var1) < 20.0F && var7) {
         var5 = 3;
      } else {
         var5 = 1;
      }

      int var9 = var5;
      if (Math.abs((float)var8.right - var1) < 20.0F) {
         var9 = var5;
         if (var7) {
            var9 = var5 | 4;
         }
      }

      var5 = var9;
      if (Math.abs((float)var8.top - var2) < 20.0F) {
         var5 = var9;
         if (var6) {
            var5 = var9 | 8;
         }
      }

      var9 = var5;
      if (Math.abs((float)var8.bottom - var2) < 20.0F) {
         var9 = var5;
         if (var6) {
            var9 = var5 | 16;
         }
      }

      var5 = var9;
      if (var9 == 1) {
         var5 = var9;
         if (var8.contains((int)var1, (int)var2)) {
            var5 = 32;
         }
      }

      return var5;
   }

   public Rect getScaledCropRect(float var1) {
      return new Rect((int)(this.cropRect.left * var1), (int)(this.cropRect.top * var1), (int)(this.cropRect.right * var1), (int)(this.cropRect.bottom * var1));
   }

   void growBy(float var1, float var2) {
      float var4 = var1;
      float var3 = var2;
      if (this.maintainAspectRatio) {
         if (var1 != 0.0F) {
            var3 = var1 / this.initialAspectRatio;
            var4 = var1;
         } else {
            var4 = var1;
            var3 = var2;
            if (var2 != 0.0F) {
               var4 = this.initialAspectRatio * var2;
               var3 = var2;
            }
         }
      }

      RectF var5 = new RectF(this.cropRect);
      var1 = var4;
      var2 = var3;
      if (var4 > 0.0F) {
         var1 = var4;
         var2 = var3;
         if (var5.width() + var4 * 2.0F > this.imageRect.width()) {
            var4 = (this.imageRect.width() - var5.width()) / 2.0F;
            var1 = var4;
            var2 = var3;
            if (this.maintainAspectRatio) {
               var2 = var4 / this.initialAspectRatio;
               var1 = var4;
            }
         }
      }

      var4 = var1;
      var3 = var2;
      if (var2 > 0.0F) {
         var4 = var1;
         var3 = var2;
         if (var5.height() + var2 * 2.0F > this.imageRect.height()) {
            var2 = (this.imageRect.height() - var5.height()) / 2.0F;
            var4 = var1;
            var3 = var2;
            if (this.maintainAspectRatio) {
               var4 = this.initialAspectRatio * var2;
               var3 = var2;
            }
         }
      }

      var5.inset(-var4, -var3);
      var2 = var5.width();
      var1 = 25.0F;
      if (var2 < 25.0F) {
         var5.inset(-(25.0F - var5.width()) / 2.0F, 0.0F);
      }

      if (this.maintainAspectRatio) {
         var1 = 25.0F / this.initialAspectRatio;
      }

      if (var5.height() < var1) {
         var5.inset(0.0F, -(var1 - var5.height()) / 2.0F);
      }

      if (var5.left < this.imageRect.left) {
         var5.offset(this.imageRect.left - var5.left, 0.0F);
      } else if (var5.right > this.imageRect.right) {
         var5.offset(-(var5.right - this.imageRect.right), 0.0F);
      }

      if (var5.top < this.imageRect.top) {
         var5.offset(0.0F, this.imageRect.top - var5.top);
      } else if (var5.bottom > this.imageRect.bottom) {
         var5.offset(0.0F, -(var5.bottom - this.imageRect.bottom));
      }

      this.cropRect.set(var5);
      this.drawRect = this.computeLayout();
      this.viewContext.invalidate();
   }

   void handleMotion(int var1, float var2, float var3) {
      Rect var9 = this.computeLayout();
      if (var1 == 32) {
         this.moveBy(var2 * (this.cropRect.width() / (float)var9.width()), var3 * (this.cropRect.height() / (float)var9.height()));
      } else {
         if ((var1 & 6) == 0) {
            var2 = 0.0F;
         }

         if ((var1 & 24) == 0) {
            var3 = 0.0F;
         }

         float var4 = this.cropRect.width() / (float)var9.width();
         float var6 = this.cropRect.height() / (float)var9.height();
         byte var8 = -1;
         byte var7;
         if ((var1 & 2) != 0) {
            var7 = -1;
         } else {
            var7 = 1;
         }

         float var5 = (float)var7;
         byte var10;
         if ((var1 & 8) != 0) {
            var10 = var8;
         } else {
            var10 = 1;
         }

         this.growBy(var5 * var2 * var4, (float)var10 * var3 * var6);
      }

   }

   public boolean hasFocus() {
      return this.isFocused;
   }

   public void invalidate() {
      this.drawRect = this.computeLayout();
   }

   void moveBy(float var1, float var2) {
      Rect var3 = new Rect(this.drawRect);
      this.cropRect.offset(var1, var2);
      this.cropRect.offset(Math.max(0.0F, this.imageRect.left - this.cropRect.left), Math.max(0.0F, this.imageRect.top - this.cropRect.top));
      this.cropRect.offset(Math.min(0.0F, this.imageRect.right - this.cropRect.right), Math.min(0.0F, this.imageRect.bottom - this.cropRect.bottom));
      Rect var4 = this.computeLayout();
      this.drawRect = var4;
      var3.union(var4);
      var1 = this.handleRadius;
      var3.inset(-((int)var1), -((int)var1));
      this.viewContext.invalidate(var3);
   }

   public void setFocus(boolean var1) {
      this.isFocused = var1;
   }

   public void setMode(ModifyMode var1) {
      if (var1 != this.modifyMode) {
         this.modifyMode = var1;
         this.viewContext.invalidate();
      }

   }

   public void setup(Matrix var1, Rect var2, RectF var3, boolean var4) {
      this.matrix = new Matrix(var1);
      this.cropRect = var3;
      this.imageRect = new RectF(var2);
      this.maintainAspectRatio = var4;
      this.initialAspectRatio = this.cropRect.width() / this.cropRect.height();
      this.drawRect = this.computeLayout();
      this.outsidePaint.setARGB(125, 50, 50, 50);
      this.outlinePaint.setStyle(Style.STROKE);
      this.outlinePaint.setAntiAlias(true);
      this.outlineWidth = this.dpToPx(2.0F);
      this.handlePaint.setColor(this.highlightColor);
      this.handlePaint.setStyle(Style.FILL);
      this.handlePaint.setAntiAlias(true);
      this.handleRadius = this.dpToPx(12.0F);
      this.modifyMode = HighlightView.ModifyMode.None;
   }

   static enum HandleMode {
      private static final HandleMode[] $VALUES = $values();
      Always,
      Changing,
      Never;

      // $FF: synthetic method
      private static HandleMode[] $values() {
         return new HandleMode[]{Changing, Always, Never};
      }
   }

   static enum ModifyMode {
      private static final ModifyMode[] $VALUES = $values();
      Grow,
      Move,
      None;

      // $FF: synthetic method
      private static ModifyMode[] $values() {
         return new ModifyMode[]{None, Move, Grow};
      }
   }
}
