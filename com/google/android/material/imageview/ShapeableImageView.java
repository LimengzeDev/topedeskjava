package com.google.android.material.imageview;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Paint.Style;
import android.graphics.Path.Direction;
import android.graphics.PorterDuff.Mode;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.material.R;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.ShapeAppearancePathProvider;
import com.google.android.material.shape.Shapeable;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;

public class ShapeableImageView extends AppCompatImageView implements Shapeable {
   private static final int DEF_STYLE_RES;
   private static final int UNDEFINED_PADDING = Integer.MIN_VALUE;
   private final Paint borderPaint;
   private int bottomContentPadding;
   private final Paint clearPaint;
   private final RectF destination;
   private int endContentPadding;
   private boolean hasAdjustedPaddingAfterLayoutDirectionResolved;
   private int leftContentPadding;
   private Path maskPath;
   private final RectF maskRect;
   private final Path path;
   private final ShapeAppearancePathProvider pathProvider;
   private int rightContentPadding;
   private MaterialShapeDrawable shadowDrawable;
   private ShapeAppearanceModel shapeAppearanceModel;
   private int startContentPadding;
   private ColorStateList strokeColor;
   private float strokeWidth;
   private int topContentPadding;

   static {
      DEF_STYLE_RES = R.style.Widget_MaterialComponents_ShapeableImageView;
   }

   public ShapeableImageView(Context var1) {
      this(var1, (AttributeSet)null, 0);
   }

   public ShapeableImageView(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public ShapeableImageView(Context var1, AttributeSet var2, int var3) {
      int var4 = DEF_STYLE_RES;
      super(MaterialThemeOverlay.wrap(var1, var2, var3, var4), var2, var3);
      this.pathProvider = ShapeAppearancePathProvider.getInstance();
      this.path = new Path();
      this.hasAdjustedPaddingAfterLayoutDirectionResolved = false;
      var1 = this.getContext();
      Paint var6 = new Paint();
      this.clearPaint = var6;
      var6.setAntiAlias(true);
      var6.setColor(-1);
      var6.setXfermode(new PorterDuffXfermode(Mode.DST_OUT));
      this.destination = new RectF();
      this.maskRect = new RectF();
      this.maskPath = new Path();
      TypedArray var7 = var1.obtainStyledAttributes(var2, R.styleable.ShapeableImageView, var3, var4);
      this.strokeColor = MaterialResources.getColorStateList(var1, var7, R.styleable.ShapeableImageView_strokeColor);
      this.strokeWidth = (float)var7.getDimensionPixelSize(R.styleable.ShapeableImageView_strokeWidth, 0);
      int var5 = var7.getDimensionPixelSize(R.styleable.ShapeableImageView_contentPadding, 0);
      this.leftContentPadding = var5;
      this.topContentPadding = var5;
      this.rightContentPadding = var5;
      this.bottomContentPadding = var5;
      this.leftContentPadding = var7.getDimensionPixelSize(R.styleable.ShapeableImageView_contentPaddingLeft, var5);
      this.topContentPadding = var7.getDimensionPixelSize(R.styleable.ShapeableImageView_contentPaddingTop, var5);
      this.rightContentPadding = var7.getDimensionPixelSize(R.styleable.ShapeableImageView_contentPaddingRight, var5);
      this.bottomContentPadding = var7.getDimensionPixelSize(R.styleable.ShapeableImageView_contentPaddingBottom, var5);
      this.startContentPadding = var7.getDimensionPixelSize(R.styleable.ShapeableImageView_contentPaddingStart, Integer.MIN_VALUE);
      this.endContentPadding = var7.getDimensionPixelSize(R.styleable.ShapeableImageView_contentPaddingEnd, Integer.MIN_VALUE);
      var7.recycle();
      var6 = new Paint();
      this.borderPaint = var6;
      var6.setStyle(Style.STROKE);
      var6.setAntiAlias(true);
      this.shapeAppearanceModel = ShapeAppearanceModel.builder(var1, var2, var3, var4).build();
      if (VERSION.SDK_INT >= 21) {
         this.setOutlineProvider(new OutlineProvider(this));
      }

   }

   private void drawStroke(Canvas var1) {
      if (this.strokeColor != null) {
         this.borderPaint.setStrokeWidth(this.strokeWidth);
         int var2 = this.strokeColor.getColorForState(this.getDrawableState(), this.strokeColor.getDefaultColor());
         if (this.strokeWidth > 0.0F && var2 != 0) {
            this.borderPaint.setColor(var2);
            var1.drawPath(this.path, this.borderPaint);
         }

      }
   }

   private boolean isContentPaddingRelative() {
      boolean var1;
      if (this.startContentPadding == Integer.MIN_VALUE && this.endContentPadding == Integer.MIN_VALUE) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private boolean isRtl() {
      int var1 = VERSION.SDK_INT;
      boolean var2 = true;
      if (var1 < 17 || this.getLayoutDirection() != 1) {
         var2 = false;
      }

      return var2;
   }

   private void updateShapeMask(int var1, int var2) {
      this.destination.set((float)this.getPaddingLeft(), (float)this.getPaddingTop(), (float)(var1 - this.getPaddingRight()), (float)(var2 - this.getPaddingBottom()));
      this.pathProvider.calculatePath(this.shapeAppearanceModel, 1.0F, this.destination, this.path);
      this.maskPath.rewind();
      this.maskPath.addPath(this.path);
      this.maskRect.set(0.0F, 0.0F, (float)var1, (float)var2);
      this.maskPath.addRect(this.maskRect, Direction.CCW);
   }

   public int getContentPaddingBottom() {
      return this.bottomContentPadding;
   }

   public final int getContentPaddingEnd() {
      int var1 = this.endContentPadding;
      if (var1 != Integer.MIN_VALUE) {
         return var1;
      } else {
         if (this.isRtl()) {
            var1 = this.leftContentPadding;
         } else {
            var1 = this.rightContentPadding;
         }

         return var1;
      }
   }

   public int getContentPaddingLeft() {
      if (this.isContentPaddingRelative()) {
         int var1;
         if (this.isRtl()) {
            var1 = this.endContentPadding;
            if (var1 != Integer.MIN_VALUE) {
               return var1;
            }
         }

         if (!this.isRtl()) {
            var1 = this.startContentPadding;
            if (var1 != Integer.MIN_VALUE) {
               return var1;
            }
         }
      }

      return this.leftContentPadding;
   }

   public int getContentPaddingRight() {
      if (this.isContentPaddingRelative()) {
         int var1;
         if (this.isRtl()) {
            var1 = this.startContentPadding;
            if (var1 != Integer.MIN_VALUE) {
               return var1;
            }
         }

         if (!this.isRtl()) {
            var1 = this.endContentPadding;
            if (var1 != Integer.MIN_VALUE) {
               return var1;
            }
         }
      }

      return this.rightContentPadding;
   }

   public final int getContentPaddingStart() {
      int var1 = this.startContentPadding;
      if (var1 != Integer.MIN_VALUE) {
         return var1;
      } else {
         if (this.isRtl()) {
            var1 = this.rightContentPadding;
         } else {
            var1 = this.leftContentPadding;
         }

         return var1;
      }
   }

   public int getContentPaddingTop() {
      return this.topContentPadding;
   }

   public int getPaddingBottom() {
      return super.getPaddingBottom() - this.getContentPaddingBottom();
   }

   public int getPaddingEnd() {
      return super.getPaddingEnd() - this.getContentPaddingEnd();
   }

   public int getPaddingLeft() {
      return super.getPaddingLeft() - this.getContentPaddingLeft();
   }

   public int getPaddingRight() {
      return super.getPaddingRight() - this.getContentPaddingRight();
   }

   public int getPaddingStart() {
      return super.getPaddingStart() - this.getContentPaddingStart();
   }

   public int getPaddingTop() {
      return super.getPaddingTop() - this.getContentPaddingTop();
   }

   public ShapeAppearanceModel getShapeAppearanceModel() {
      return this.shapeAppearanceModel;
   }

   public ColorStateList getStrokeColor() {
      return this.strokeColor;
   }

   public float getStrokeWidth() {
      return this.strokeWidth;
   }

   protected void onAttachedToWindow() {
      super.onAttachedToWindow();
      this.setLayerType(2, (Paint)null);
   }

   protected void onDetachedFromWindow() {
      this.setLayerType(0, (Paint)null);
      super.onDetachedFromWindow();
   }

   protected void onDraw(Canvas var1) {
      super.onDraw(var1);
      var1.drawPath(this.maskPath, this.clearPaint);
      this.drawStroke(var1);
   }

   protected void onMeasure(int var1, int var2) {
      super.onMeasure(var1, var2);
      if (!this.hasAdjustedPaddingAfterLayoutDirectionResolved) {
         if (VERSION.SDK_INT <= 19 || this.isLayoutDirectionResolved()) {
            this.hasAdjustedPaddingAfterLayoutDirectionResolved = true;
            if (VERSION.SDK_INT < 21 || !this.isPaddingRelative() && !this.isContentPaddingRelative()) {
               this.setPadding(super.getPaddingLeft(), super.getPaddingTop(), super.getPaddingRight(), super.getPaddingBottom());
            } else {
               this.setPaddingRelative(super.getPaddingStart(), super.getPaddingTop(), super.getPaddingEnd(), super.getPaddingBottom());
            }
         }
      }
   }

   protected void onSizeChanged(int var1, int var2, int var3, int var4) {
      super.onSizeChanged(var1, var2, var3, var4);
      this.updateShapeMask(var1, var2);
   }

   public void setContentPadding(int var1, int var2, int var3, int var4) {
      this.startContentPadding = Integer.MIN_VALUE;
      this.endContentPadding = Integer.MIN_VALUE;
      super.setPadding(super.getPaddingLeft() - this.leftContentPadding + var1, super.getPaddingTop() - this.topContentPadding + var2, super.getPaddingRight() - this.rightContentPadding + var3, super.getPaddingBottom() - this.bottomContentPadding + var4);
      this.leftContentPadding = var1;
      this.topContentPadding = var2;
      this.rightContentPadding = var3;
      this.bottomContentPadding = var4;
   }

   public void setContentPaddingRelative(int var1, int var2, int var3, int var4) {
      super.setPaddingRelative(super.getPaddingStart() - this.getContentPaddingStart() + var1, super.getPaddingTop() - this.topContentPadding + var2, super.getPaddingEnd() - this.getContentPaddingEnd() + var3, super.getPaddingBottom() - this.bottomContentPadding + var4);
      int var5;
      if (this.isRtl()) {
         var5 = var3;
      } else {
         var5 = var1;
      }

      this.leftContentPadding = var5;
      this.topContentPadding = var2;
      if (!this.isRtl()) {
         var1 = var3;
      }

      this.rightContentPadding = var1;
      this.bottomContentPadding = var4;
   }

   public void setPadding(int var1, int var2, int var3, int var4) {
      super.setPadding(var1 + this.getContentPaddingLeft(), var2 + this.getContentPaddingTop(), var3 + this.getContentPaddingRight(), var4 + this.getContentPaddingBottom());
   }

   public void setPaddingRelative(int var1, int var2, int var3, int var4) {
      super.setPaddingRelative(var1 + this.getContentPaddingStart(), var2 + this.getContentPaddingTop(), var3 + this.getContentPaddingEnd(), var4 + this.getContentPaddingBottom());
   }

   public void setShapeAppearanceModel(ShapeAppearanceModel var1) {
      this.shapeAppearanceModel = var1;
      MaterialShapeDrawable var2 = this.shadowDrawable;
      if (var2 != null) {
         var2.setShapeAppearanceModel(var1);
      }

      this.updateShapeMask(this.getWidth(), this.getHeight());
      this.invalidate();
      if (VERSION.SDK_INT >= 21) {
         this.invalidateOutline();
      }

   }

   public void setStrokeColor(ColorStateList var1) {
      this.strokeColor = var1;
      this.invalidate();
   }

   public void setStrokeColorResource(int var1) {
      this.setStrokeColor(AppCompatResources.getColorStateList(this.getContext(), var1));
   }

   public void setStrokeWidth(float var1) {
      if (this.strokeWidth != var1) {
         this.strokeWidth = var1;
         this.invalidate();
      }

   }

   public void setStrokeWidthResource(int var1) {
      this.setStrokeWidth((float)this.getResources().getDimensionPixelSize(var1));
   }

   class OutlineProvider extends ViewOutlineProvider {
      private final Rect rect;
      final ShapeableImageView this$0;

      OutlineProvider(ShapeableImageView var1) {
         this.this$0 = var1;
         this.rect = new Rect();
      }

      public void getOutline(View var1, Outline var2) {
         if (this.this$0.shapeAppearanceModel != null) {
            if (this.this$0.shadowDrawable == null) {
               this.this$0.shadowDrawable = new MaterialShapeDrawable(this.this$0.shapeAppearanceModel);
            }

            this.this$0.destination.round(this.rect);
            this.this$0.shadowDrawable.setBounds(this.rect);
            this.this$0.shadowDrawable.getOutline(var2);
         }
      }
   }
}
