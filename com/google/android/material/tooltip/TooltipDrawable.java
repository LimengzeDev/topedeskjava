package com.google.android.material.tooltip;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Paint.Align;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.graphics.ColorUtils;
import com.google.android.material.R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.internal.TextDrawableHelper;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.resources.TextAppearance;
import com.google.android.material.shape.EdgeTreatment;
import com.google.android.material.shape.MarkerEdgeTreatment;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.OffsetEdgeTreatment;

public class TooltipDrawable extends MaterialShapeDrawable implements TextDrawableHelper.TextDrawableDelegate {
   private static final int DEFAULT_STYLE;
   private static final int DEFAULT_THEME_ATTR;
   private int arrowSize;
   private final View.OnLayoutChangeListener attachedViewLayoutChangeListener;
   private final Context context;
   private final Rect displayFrame;
   private final Paint.FontMetrics fontMetrics = new Paint.FontMetrics();
   private float labelOpacity;
   private int layoutMargin;
   private int locationOnScreenX;
   private int minHeight;
   private int minWidth;
   private int padding;
   private CharSequence text;
   private final TextDrawableHelper textDrawableHelper;
   private final float tooltipPivotX;
   private float tooltipPivotY;
   private float tooltipScaleX;
   private float tooltipScaleY;

   static {
      DEFAULT_STYLE = R.style.Widget_MaterialComponents_Tooltip;
      DEFAULT_THEME_ATTR = R.attr.tooltipStyle;
   }

   private TooltipDrawable(Context var1, AttributeSet var2, int var3, int var4) {
      super(var1, var2, var3, var4);
      TextDrawableHelper var5 = new TextDrawableHelper(this);
      this.textDrawableHelper = var5;
      this.attachedViewLayoutChangeListener = new View.OnLayoutChangeListener(this) {
         final TooltipDrawable this$0;

         {
            this.this$0 = var1;
         }

         public void onLayoutChange(View var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
            this.this$0.updateLocationOnScreen(var1);
         }
      };
      this.displayFrame = new Rect();
      this.tooltipScaleX = 1.0F;
      this.tooltipScaleY = 1.0F;
      this.tooltipPivotX = 0.5F;
      this.tooltipPivotY = 0.5F;
      this.labelOpacity = 1.0F;
      this.context = var1;
      var5.getTextPaint().density = var1.getResources().getDisplayMetrics().density;
      var5.getTextPaint().setTextAlign(Align.CENTER);
   }

   private float calculatePointerOffset() {
      float var1;
      int var2;
      if (this.displayFrame.right - this.getBounds().right - this.locationOnScreenX - this.layoutMargin < 0) {
         var2 = this.displayFrame.right - this.getBounds().right - this.locationOnScreenX - this.layoutMargin;
      } else {
         if (this.displayFrame.left - this.getBounds().left - this.locationOnScreenX + this.layoutMargin <= 0) {
            var1 = 0.0F;
            return var1;
         }

         var2 = this.displayFrame.left - this.getBounds().left - this.locationOnScreenX + this.layoutMargin;
      }

      var1 = (float)var2;
      return var1;
   }

   private float calculateTextCenterFromBaseline() {
      this.textDrawableHelper.getTextPaint().getFontMetrics(this.fontMetrics);
      return (this.fontMetrics.descent + this.fontMetrics.ascent) / 2.0F;
   }

   private float calculateTextOriginAndAlignment(Rect var1) {
      return (float)var1.centerY() - this.calculateTextCenterFromBaseline();
   }

   public static TooltipDrawable create(Context var0) {
      return createFromAttributes(var0, (AttributeSet)null, DEFAULT_THEME_ATTR, DEFAULT_STYLE);
   }

   public static TooltipDrawable createFromAttributes(Context var0, AttributeSet var1) {
      return createFromAttributes(var0, var1, DEFAULT_THEME_ATTR, DEFAULT_STYLE);
   }

   public static TooltipDrawable createFromAttributes(Context var0, AttributeSet var1, int var2, int var3) {
      TooltipDrawable var4 = new TooltipDrawable(var0, var1, var2, var3);
      var4.loadFromAttributes(var1, var2, var3);
      return var4;
   }

   private EdgeTreatment createMarkerEdge() {
      float var1 = -this.calculatePointerOffset();
      float var2 = (float)((double)this.getBounds().width() - (double)this.arrowSize * Math.sqrt(2.0)) / 2.0F;
      var1 = Math.min(Math.max(var1, -var2), var2);
      return new OffsetEdgeTreatment(new MarkerEdgeTreatment((float)this.arrowSize), var1);
   }

   private void drawText(Canvas var1) {
      if (this.text != null) {
         Rect var4 = this.getBounds();
         int var2 = (int)this.calculateTextOriginAndAlignment(var4);
         if (this.textDrawableHelper.getTextAppearance() != null) {
            this.textDrawableHelper.getTextPaint().drawableState = this.getState();
            this.textDrawableHelper.updateTextPaintDrawState(this.context);
            this.textDrawableHelper.getTextPaint().setAlpha((int)(this.labelOpacity * 255.0F));
         }

         CharSequence var3 = this.text;
         var1.drawText(var3, 0, var3.length(), (float)var4.centerX(), (float)var2, this.textDrawableHelper.getTextPaint());
      }
   }

   private float getTextWidth() {
      CharSequence var1 = this.text;
      return var1 == null ? 0.0F : this.textDrawableHelper.getTextWidth(var1.toString());
   }

   private void loadFromAttributes(AttributeSet var1, int var2, int var3) {
      Class var4 = TooltipDrawable.class;
      TypedArray var5 = ThemeEnforcement.obtainStyledAttributes(this.context, var1, R.styleable.Tooltip, var2, var3);
      this.arrowSize = this.context.getResources().getDimensionPixelSize(R.dimen.mtrl_tooltip_arrowSize);
      this.setShapeAppearanceModel(this.getShapeAppearanceModel().toBuilder().setBottomEdge(this.createMarkerEdge()).build());
      this.setText(var5.getText(R.styleable.Tooltip_android_text));
      this.setTextAppearance(MaterialResources.getTextAppearance(this.context, var5, R.styleable.Tooltip_android_textAppearance));
      var2 = MaterialColors.getColor(this.context, R.attr.colorOnBackground, var4.getCanonicalName());
      var2 = MaterialColors.layer(ColorUtils.setAlphaComponent(MaterialColors.getColor(this.context, 16842801, var4.getCanonicalName()), 229), ColorUtils.setAlphaComponent(var2, 153));
      this.setFillColor(ColorStateList.valueOf(var5.getColor(R.styleable.Tooltip_backgroundTint, var2)));
      this.setStrokeColor(ColorStateList.valueOf(MaterialColors.getColor(this.context, R.attr.colorSurface, var4.getCanonicalName())));
      this.padding = var5.getDimensionPixelSize(R.styleable.Tooltip_android_padding, 0);
      this.minWidth = var5.getDimensionPixelSize(R.styleable.Tooltip_android_minWidth, 0);
      this.minHeight = var5.getDimensionPixelSize(R.styleable.Tooltip_android_minHeight, 0);
      this.layoutMargin = var5.getDimensionPixelSize(R.styleable.Tooltip_android_layout_margin, 0);
      var5.recycle();
   }

   private void updateLocationOnScreen(View var1) {
      int[] var2 = new int[2];
      var1.getLocationOnScreen(var2);
      this.locationOnScreenX = var2[0];
      var1.getWindowVisibleDisplayFrame(this.displayFrame);
   }

   public void detachView(View var1) {
      if (var1 != null) {
         var1.removeOnLayoutChangeListener(this.attachedViewLayoutChangeListener);
      }
   }

   public void draw(Canvas var1) {
      var1.save();
      float var2 = this.calculatePointerOffset();
      float var3 = (float)(-((double)this.arrowSize * Math.sqrt(2.0) - (double)this.arrowSize));
      var1.scale(this.tooltipScaleX, this.tooltipScaleY, (float)this.getBounds().left + (float)this.getBounds().width() * 0.5F, (float)this.getBounds().top + (float)this.getBounds().height() * this.tooltipPivotY);
      var1.translate(var2, var3);
      super.draw(var1);
      this.drawText(var1);
      var1.restore();
   }

   public int getIntrinsicHeight() {
      return (int)Math.max(this.textDrawableHelper.getTextPaint().getTextSize(), (float)this.minHeight);
   }

   public int getIntrinsicWidth() {
      return (int)Math.max((float)(this.padding * 2) + this.getTextWidth(), (float)this.minWidth);
   }

   public int getLayoutMargin() {
      return this.layoutMargin;
   }

   public int getMinHeight() {
      return this.minHeight;
   }

   public int getMinWidth() {
      return this.minWidth;
   }

   public CharSequence getText() {
      return this.text;
   }

   public TextAppearance getTextAppearance() {
      return this.textDrawableHelper.getTextAppearance();
   }

   public int getTextPadding() {
      return this.padding;
   }

   protected void onBoundsChange(Rect var1) {
      super.onBoundsChange(var1);
      this.setShapeAppearanceModel(this.getShapeAppearanceModel().toBuilder().setBottomEdge(this.createMarkerEdge()).build());
   }

   public boolean onStateChange(int[] var1) {
      return super.onStateChange(var1);
   }

   public void onTextSizeChange() {
      this.invalidateSelf();
   }

   public void setLayoutMargin(int var1) {
      this.layoutMargin = var1;
      this.invalidateSelf();
   }

   public void setMinHeight(int var1) {
      this.minHeight = var1;
      this.invalidateSelf();
   }

   public void setMinWidth(int var1) {
      this.minWidth = var1;
      this.invalidateSelf();
   }

   public void setRelativeToView(View var1) {
      if (var1 != null) {
         this.updateLocationOnScreen(var1);
         var1.addOnLayoutChangeListener(this.attachedViewLayoutChangeListener);
      }
   }

   public void setRevealFraction(float var1) {
      this.tooltipPivotY = 1.2F;
      this.tooltipScaleX = var1;
      this.tooltipScaleY = var1;
      this.labelOpacity = AnimationUtils.lerp(0.0F, 1.0F, 0.19F, 1.0F, var1);
      this.invalidateSelf();
   }

   public void setText(CharSequence var1) {
      if (!TextUtils.equals(this.text, var1)) {
         this.text = var1;
         this.textDrawableHelper.setTextWidthDirty(true);
         this.invalidateSelf();
      }

   }

   public void setTextAppearance(TextAppearance var1) {
      this.textDrawableHelper.setTextAppearance(var1, this.context);
   }

   public void setTextAppearanceResource(int var1) {
      this.setTextAppearance(new TextAppearance(this.context, var1));
   }

   public void setTextPadding(int var1) {
      this.padding = var1;
      this.invalidateSelf();
   }

   public void setTextResource(int var1) {
      this.setText(this.context.getResources().getString(var1));
   }
}
