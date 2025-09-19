package com.tpln.view.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Path;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.tpln.view.R;

public class CustomRoundAngleImageView extends AppCompatImageView {
   private int defaultRadius;
   float height;
   private int leftBottomRadius;
   private int leftTopRadius;
   private int radius;
   private int rightBottomRadius;
   private int rightTopRadius;
   float width;

   public CustomRoundAngleImageView(Context var1) {
      this(var1, (AttributeSet)null);
      this.init(var1, (AttributeSet)null);
   }

   public CustomRoundAngleImageView(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
      this.init(var1, var2);
   }

   public CustomRoundAngleImageView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.defaultRadius = 0;
      this.init(var1, var2);
   }

   private void init(Context var1, AttributeSet var2) {
      if (VERSION.SDK_INT < 18) {
         this.setLayerType(1, (Paint)null);
      }

      TypedArray var5 = var1.obtainStyledAttributes(var2, R.styleable.Custom_Round_Image_View);
      this.radius = var5.getDimensionPixelOffset(R.styleable.Custom_Round_Image_View_custom_radius, this.defaultRadius);
      this.leftTopRadius = var5.getDimensionPixelOffset(R.styleable.Custom_Round_Image_View_left_top_radius, this.defaultRadius);
      this.rightTopRadius = var5.getDimensionPixelOffset(R.styleable.Custom_Round_Image_View_right_top_radius, this.defaultRadius);
      this.rightBottomRadius = var5.getDimensionPixelOffset(R.styleable.Custom_Round_Image_View_right_bottom_radius, this.defaultRadius);
      int var4 = var5.getDimensionPixelOffset(R.styleable.Custom_Round_Image_View_left_bottom_radius, this.defaultRadius);
      this.leftBottomRadius = var4;
      int var3 = this.defaultRadius;
      if (var3 == this.leftTopRadius) {
         this.leftTopRadius = this.radius;
      }

      if (var3 == this.rightTopRadius) {
         this.rightTopRadius = this.radius;
      }

      if (var3 == this.rightBottomRadius) {
         this.rightBottomRadius = this.radius;
      }

      if (var3 == var4) {
         this.leftBottomRadius = this.radius;
      }

      var5.recycle();
   }

   protected void onDraw(Canvas var1) {
      int var4 = Math.max(this.leftTopRadius, this.leftBottomRadius);
      int var6 = Math.max(this.rightTopRadius, this.rightBottomRadius);
      int var7 = Math.max(this.leftTopRadius, this.rightTopRadius);
      int var5 = Math.max(this.leftBottomRadius, this.rightBottomRadius);
      if (this.width >= (float)(var4 + var6) && this.height > (float)(var7 + var5)) {
         Path var8 = new Path();
         var8.moveTo((float)this.leftTopRadius, 0.0F);
         var8.lineTo(this.width - (float)this.rightTopRadius, 0.0F);
         float var2 = this.width;
         var8.quadTo(var2, 0.0F, var2, (float)this.rightTopRadius);
         var8.lineTo(this.width, this.height - (float)this.rightBottomRadius);
         var2 = this.width;
         float var3 = this.height;
         var8.quadTo(var2, var3, var2 - (float)this.rightBottomRadius, var3);
         var8.lineTo((float)this.leftBottomRadius, this.height);
         var2 = this.height;
         var8.quadTo(0.0F, var2, 0.0F, var2 - (float)this.leftBottomRadius);
         var8.lineTo(0.0F, (float)this.leftTopRadius);
         var8.quadTo(0.0F, 0.0F, (float)this.leftTopRadius, 0.0F);
         var1.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
         var1.clipPath(var8);
      }

      super.onDraw(var1);
   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      super.onLayout(var1, var2, var3, var4, var5);
      this.width = (float)this.getWidth();
      this.height = (float)this.getHeight();
   }
}
