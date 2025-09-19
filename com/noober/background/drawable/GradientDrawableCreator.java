package com.noober.background.drawable;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.GradientDrawable.Orientation;
import android.os.Build.VERSION;
import com.noober.background.R;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;

public class GradientDrawableCreator implements ICreateDrawable {
   private int gradientState = -1;
   private TypedArray typedArray;

   GradientDrawableCreator(TypedArray var1) {
      this.typedArray = var1;
   }

   GradientDrawableCreator(TypedArray var1, int var2) {
      this.typedArray = var1;
      this.gradientState = var2;
   }

   private boolean hasSetRadius(float[] var1) {
      int var3 = var1.length;
      boolean var5 = false;
      int var2 = 0;

      boolean var4;
      while(true) {
         var4 = var5;
         if (var2 >= var3) {
            break;
         }

         if (var1[var2] != 0.0F) {
            var4 = true;
            break;
         }

         ++var2;
      }

      return var4;
   }

   public GradientDrawable create() throws XmlPullParserException {
      GradientDrawable var30 = new GradientDrawable();
      float[] var29 = new float[8];
      Rect var31 = new Rect();
      int var27 = 0;
      float var6 = 0.0F;
      float var5 = 0.0F;
      int var26 = 0;
      float var4 = -1.0F;
      float var3 = 0.0F;
      int var19 = 0;
      float var2 = 0.0F;
      float var8 = 0.0F;
      float var7 = 0.0F;
      int var23 = 0;
      int var22 = 0;
      int var21 = 0;
      int var18 = 0;

      int var14;
      int var15;
      int var17;
      int var20;
      for(var20 = 0; var27 < this.typedArray.getIndexCount(); var20 = var17) {
         float var1;
         int var16;
         label1440: {
            float var9;
            float var10;
            float var11;
            float var12;
            float var13;
            int var24;
            int var25;
            label1439: {
               int var28 = this.typedArray.getIndex(var27);
               if (var28 == R.styleable.background_bl_shape) {
                  var30.setShape(this.typedArray.getInt(var28, 0));
               } else {
                  if (var28 == R.styleable.background_bl_solid_color) {
                     var26 = this.typedArray.getColor(var28, 0);
                     var1 = var7;
                     var14 = var23;
                     var15 = var22;
                     var16 = var21;
                     var17 = var20;
                     break label1440;
                  }

                  if (var28 == R.styleable.background_bl_corners_radius) {
                     var30.setCornerRadius(this.typedArray.getDimension(var28, 0.0F));
                  } else {
                     if (var28 != R.styleable.background_bl_corners_bottomLeftRadius) {
                        if (var28 == R.styleable.background_bl_corners_bottomRightRadius) {
                           var29[4] = this.typedArray.getDimension(var28, 0.0F);
                           var29[5] = this.typedArray.getDimension(var28, 0.0F);
                           var9 = var6;
                           var10 = var5;
                           var11 = var4;
                           var12 = var3;
                           var24 = var19;
                           var13 = var2;
                           var1 = var7;
                           var14 = var23;
                           var15 = var22;
                           var16 = var21;
                           var25 = var18;
                           var17 = var20;
                           break label1439;
                        }

                        if (var28 == R.styleable.background_bl_corners_topLeftRadius) {
                           var29[0] = this.typedArray.getDimension(var28, 0.0F);
                           var29[1] = this.typedArray.getDimension(var28, 0.0F);
                           var9 = var6;
                           var10 = var5;
                           var11 = var4;
                           var12 = var3;
                           var24 = var19;
                           var13 = var2;
                           var1 = var7;
                           var14 = var23;
                           var15 = var22;
                           var16 = var21;
                           var25 = var18;
                           var17 = var20;
                           break label1439;
                        }

                        if (var28 == R.styleable.background_bl_corners_topRightRadius) {
                           var29[2] = this.typedArray.getDimension(var28, 0.0F);
                           var29[3] = this.typedArray.getDimension(var28, 0.0F);
                           var9 = var6;
                           var10 = var5;
                           var11 = var4;
                           var12 = var3;
                           var24 = var19;
                           var13 = var2;
                           var1 = var7;
                           var14 = var23;
                           var15 = var22;
                           var16 = var21;
                           var25 = var18;
                           var17 = var20;
                           break label1439;
                        }

                        if (var28 == R.styleable.background_bl_corners_leftRadius) {
                           var29[0] = this.typedArray.getDimension(var28, 0.0F);
                           var29[1] = this.typedArray.getDimension(var28, 0.0F);
                           var29[6] = this.typedArray.getDimension(var28, 0.0F);
                           var29[7] = this.typedArray.getDimension(var28, 0.0F);
                           var9 = var6;
                           var10 = var5;
                           var11 = var4;
                           var12 = var3;
                           var24 = var19;
                           var13 = var2;
                           var1 = var7;
                           var14 = var23;
                           var15 = var22;
                           var16 = var21;
                           var25 = var18;
                           var17 = var20;
                           break label1439;
                        }

                        if (var28 == R.styleable.background_bl_corners_topRadius) {
                           var29[0] = this.typedArray.getDimension(var28, 0.0F);
                           var29[1] = this.typedArray.getDimension(var28, 0.0F);
                           var29[2] = this.typedArray.getDimension(var28, 0.0F);
                           var29[3] = this.typedArray.getDimension(var28, 0.0F);
                           var9 = var6;
                           var10 = var5;
                           var11 = var4;
                           var12 = var3;
                           var24 = var19;
                           var13 = var2;
                           var1 = var7;
                           var14 = var23;
                           var15 = var22;
                           var16 = var21;
                           var25 = var18;
                           var17 = var20;
                           break label1439;
                        }

                        if (var28 == R.styleable.background_bl_corners_rightRadius) {
                           var29[2] = this.typedArray.getDimension(var28, 0.0F);
                           var29[3] = this.typedArray.getDimension(var28, 0.0F);
                           var29[4] = this.typedArray.getDimension(var28, 0.0F);
                           var29[5] = this.typedArray.getDimension(var28, 0.0F);
                           var9 = var6;
                           var10 = var5;
                           var11 = var4;
                           var12 = var3;
                           var24 = var19;
                           var13 = var2;
                           var1 = var7;
                           var14 = var23;
                           var15 = var22;
                           var16 = var21;
                           var25 = var18;
                           var17 = var20;
                           break label1439;
                        }

                        if (var28 == R.styleable.background_bl_corners_bottomRadius) {
                           var29[4] = this.typedArray.getDimension(var28, 0.0F);
                           var29[5] = this.typedArray.getDimension(var28, 0.0F);
                           var29[6] = this.typedArray.getDimension(var28, 0.0F);
                           var29[7] = this.typedArray.getDimension(var28, 0.0F);
                           var9 = var6;
                           var10 = var5;
                           var11 = var4;
                           var12 = var3;
                           var24 = var19;
                           var13 = var2;
                           var1 = var7;
                           var14 = var23;
                           var15 = var22;
                           var16 = var21;
                           var25 = var18;
                           var17 = var20;
                           break label1439;
                        }

                        if (var28 != R.styleable.background_bl_gradient_angle && var28 != R.styleable.background_bl_checkable_gradient_angle && var28 != R.styleable.background_bl_unCheckable_gradient_angle && var28 != R.styleable.background_bl_checked_gradient_angle && var28 != R.styleable.background_bl_unChecked_gradient_angle && var28 != R.styleable.background_bl_enabled_gradient_angle && var28 != R.styleable.background_bl_unEnabled_gradient_angle && var28 != R.styleable.background_bl_selected_gradient_angle && var28 != R.styleable.background_bl_unSelected_gradient_angle && var28 != R.styleable.background_bl_pressed_gradient_angle && var28 != R.styleable.background_bl_unPressed_gradient_angle && var28 != R.styleable.background_bl_focused_gradient_angle && var28 != R.styleable.background_bl_unFocused_gradient_angle) {
                           if (var28 != R.styleable.background_bl_gradient_centerX && var28 != R.styleable.background_bl_checkable_gradient_centerX && var28 != R.styleable.background_bl_unCheckable_gradient_centerX && var28 != R.styleable.background_bl_checked_gradient_centerX && var28 != R.styleable.background_bl_unChecked_gradient_centerX && var28 != R.styleable.background_bl_enabled_gradient_centerX && var28 != R.styleable.background_bl_unEnabled_gradient_centerX && var28 != R.styleable.background_bl_selected_gradient_centerX && var28 != R.styleable.background_bl_unSelected_gradient_centerX && var28 != R.styleable.background_bl_pressed_gradient_centerX && var28 != R.styleable.background_bl_unPressed_gradient_centerX && var28 != R.styleable.background_bl_focused_gradient_centerX && var28 != R.styleable.background_bl_unFocused_gradient_centerX) {
                              if (var28 != R.styleable.background_bl_gradient_centerY && var28 != R.styleable.background_bl_checkable_gradient_centerY && var28 != R.styleable.background_bl_unCheckable_gradient_centerY && var28 != R.styleable.background_bl_checked_gradient_centerY && var28 != R.styleable.background_bl_unChecked_gradient_centerY && var28 != R.styleable.background_bl_enabled_gradient_centerY && var28 != R.styleable.background_bl_unEnabled_gradient_centerY && var28 != R.styleable.background_bl_selected_gradient_centerY && var28 != R.styleable.background_bl_unSelected_gradient_centerY && var28 != R.styleable.background_bl_pressed_gradient_centerY && var28 != R.styleable.background_bl_unPressed_gradient_centerY && var28 != R.styleable.background_bl_focused_gradient_centerY && var28 != R.styleable.background_bl_unFocused_gradient_centerY) {
                                 if (var28 != R.styleable.background_bl_gradient_centerColor && var28 != R.styleable.background_bl_checkable_gradient_centerColor && var28 != R.styleable.background_bl_unCheckable_gradient_centerColor && var28 != R.styleable.background_bl_checked_gradient_centerColor && var28 != R.styleable.background_bl_unChecked_gradient_centerColor && var28 != R.styleable.background_bl_enabled_gradient_centerColor && var28 != R.styleable.background_bl_unEnabled_gradient_centerColor && var28 != R.styleable.background_bl_selected_gradient_centerColor && var28 != R.styleable.background_bl_unSelected_gradient_centerColor && var28 != R.styleable.background_bl_pressed_gradient_centerColor && var28 != R.styleable.background_bl_unPressed_gradient_centerColor && var28 != R.styleable.background_bl_focused_gradient_centerColor && var28 != R.styleable.background_bl_unFocused_gradient_centerColor) {
                                    if (var28 != R.styleable.background_bl_gradient_endColor && var28 != R.styleable.background_bl_checkable_gradient_endColor && var28 != R.styleable.background_bl_unCheckable_gradient_endColor && var28 != R.styleable.background_bl_checked_gradient_endColor && var28 != R.styleable.background_bl_unChecked_gradient_endColor && var28 != R.styleable.background_bl_enabled_gradient_endColor && var28 != R.styleable.background_bl_unEnabled_gradient_endColor && var28 != R.styleable.background_bl_selected_gradient_endColor && var28 != R.styleable.background_bl_unSelected_gradient_endColor && var28 != R.styleable.background_bl_pressed_gradient_endColor && var28 != R.styleable.background_bl_unPressed_gradient_endColor && var28 != R.styleable.background_bl_focused_gradient_endColor && var28 != R.styleable.background_bl_unFocused_gradient_endColor) {
                                       if (var28 != R.styleable.background_bl_gradient_startColor && var28 != R.styleable.background_bl_checkable_gradient_startColor && var28 != R.styleable.background_bl_unCheckable_gradient_startColor && var28 != R.styleable.background_bl_checked_gradient_startColor && var28 != R.styleable.background_bl_unChecked_gradient_startColor && var28 != R.styleable.background_bl_enabled_gradient_startColor && var28 != R.styleable.background_bl_unEnabled_gradient_startColor && var28 != R.styleable.background_bl_selected_gradient_startColor && var28 != R.styleable.background_bl_unSelected_gradient_startColor && var28 != R.styleable.background_bl_pressed_gradient_startColor && var28 != R.styleable.background_bl_unPressed_gradient_startColor && var28 != R.styleable.background_bl_focused_gradient_startColor && var28 != R.styleable.background_bl_unFocused_gradient_startColor) {
                                          if (var28 != R.styleable.background_bl_gradient_gradientRadius && var28 != R.styleable.background_bl_checkable_gradient_gradientRadius && var28 != R.styleable.background_bl_unCheckable_gradient_gradientRadius && var28 != R.styleable.background_bl_checked_gradient_gradientRadius && var28 != R.styleable.background_bl_unChecked_gradient_gradientRadius && var28 != R.styleable.background_bl_enabled_gradient_gradientRadius && var28 != R.styleable.background_bl_unEnabled_gradient_gradientRadius && var28 != R.styleable.background_bl_selected_gradient_gradientRadius && var28 != R.styleable.background_bl_unSelected_gradient_gradientRadius && var28 != R.styleable.background_bl_pressed_gradient_gradientRadius && var28 != R.styleable.background_bl_unPressed_gradient_gradientRadius && var28 != R.styleable.background_bl_focused_gradient_gradientRadius && var28 != R.styleable.background_bl_unFocused_gradient_gradientRadius) {
                                             if (var28 != R.styleable.background_bl_gradient_type && var28 != R.styleable.background_bl_checkable_gradient_type && var28 != R.styleable.background_bl_unCheckable_gradient_type && var28 != R.styleable.background_bl_checked_gradient_type && var28 != R.styleable.background_bl_unChecked_gradient_type && var28 != R.styleable.background_bl_enabled_gradient_type && var28 != R.styleable.background_bl_unEnabled_gradient_type && var28 != R.styleable.background_bl_selected_gradient_type && var28 != R.styleable.background_bl_unSelected_gradient_type && var28 != R.styleable.background_bl_pressed_gradient_type && var28 != R.styleable.background_bl_unPressed_gradient_type && var28 != R.styleable.background_bl_focused_gradient_type && var28 != R.styleable.background_bl_unFocused_gradient_type) {
                                                if (var28 != R.styleable.background_bl_gradient_useLevel && var28 != R.styleable.background_bl_checkable_gradient_useLevel && var28 != R.styleable.background_bl_unCheckable_gradient_useLevel && var28 != R.styleable.background_bl_checked_gradient_useLevel && var28 != R.styleable.background_bl_unChecked_gradient_useLevel && var28 != R.styleable.background_bl_enabled_gradient_useLevel && var28 != R.styleable.background_bl_unEnabled_gradient_useLevel && var28 != R.styleable.background_bl_selected_gradient_useLevel && var28 != R.styleable.background_bl_unSelected_gradient_useLevel && var28 != R.styleable.background_bl_pressed_gradient_useLevel && var28 != R.styleable.background_bl_unPressed_gradient_useLevel && var28 != R.styleable.background_bl_focused_gradient_useLevel && var28 != R.styleable.background_bl_unFocused_gradient_useLevel) {
                                                   if (var28 == R.styleable.background_bl_padding_left) {
                                                      var31.left = (int)this.typedArray.getDimension(var28, 0.0F);
                                                      var9 = var6;
                                                      var10 = var5;
                                                      var11 = var4;
                                                      var12 = var3;
                                                      var24 = var19;
                                                      var13 = var2;
                                                      var1 = var7;
                                                      var14 = var23;
                                                      var15 = var22;
                                                      var16 = var21;
                                                      var25 = var18;
                                                      var17 = var20;
                                                   } else if (var28 == R.styleable.background_bl_padding_top) {
                                                      var31.top = (int)this.typedArray.getDimension(var28, 0.0F);
                                                      var9 = var6;
                                                      var10 = var5;
                                                      var11 = var4;
                                                      var12 = var3;
                                                      var24 = var19;
                                                      var13 = var2;
                                                      var1 = var7;
                                                      var14 = var23;
                                                      var15 = var22;
                                                      var16 = var21;
                                                      var25 = var18;
                                                      var17 = var20;
                                                   } else if (var28 == R.styleable.background_bl_padding_right) {
                                                      var31.right = (int)this.typedArray.getDimension(var28, 0.0F);
                                                      var9 = var6;
                                                      var10 = var5;
                                                      var11 = var4;
                                                      var12 = var3;
                                                      var24 = var19;
                                                      var13 = var2;
                                                      var1 = var7;
                                                      var14 = var23;
                                                      var15 = var22;
                                                      var16 = var21;
                                                      var25 = var18;
                                                      var17 = var20;
                                                   } else if (var28 == R.styleable.background_bl_padding_bottom) {
                                                      var31.bottom = (int)this.typedArray.getDimension(var28, 0.0F);
                                                      var9 = var6;
                                                      var10 = var5;
                                                      var11 = var4;
                                                      var12 = var3;
                                                      var24 = var19;
                                                      var13 = var2;
                                                      var1 = var7;
                                                      var14 = var23;
                                                      var15 = var22;
                                                      var16 = var21;
                                                      var25 = var18;
                                                      var17 = var20;
                                                   } else if (var28 == R.styleable.background_bl_size_width) {
                                                      var9 = this.typedArray.getDimension(var28, 0.0F);
                                                      var10 = var5;
                                                      var11 = var4;
                                                      var12 = var3;
                                                      var24 = var19;
                                                      var13 = var2;
                                                      var1 = var7;
                                                      var14 = var23;
                                                      var15 = var22;
                                                      var16 = var21;
                                                      var25 = var18;
                                                      var17 = var20;
                                                   } else if (var28 == R.styleable.background_bl_size_height) {
                                                      var10 = this.typedArray.getDimension(var28, 0.0F);
                                                      var9 = var6;
                                                      var11 = var4;
                                                      var12 = var3;
                                                      var24 = var19;
                                                      var13 = var2;
                                                      var1 = var7;
                                                      var14 = var23;
                                                      var15 = var22;
                                                      var16 = var21;
                                                      var25 = var18;
                                                      var17 = var20;
                                                   } else if (var28 == R.styleable.background_bl_stroke_width) {
                                                      var11 = this.typedArray.getDimension(var28, 0.0F);
                                                      var9 = var6;
                                                      var10 = var5;
                                                      var12 = var3;
                                                      var24 = var19;
                                                      var13 = var2;
                                                      var1 = var7;
                                                      var14 = var23;
                                                      var15 = var22;
                                                      var16 = var21;
                                                      var25 = var18;
                                                      var17 = var20;
                                                   } else if (var28 == R.styleable.background_bl_stroke_color) {
                                                      var24 = this.typedArray.getColor(var28, 0);
                                                      var9 = var6;
                                                      var10 = var5;
                                                      var11 = var4;
                                                      var12 = var3;
                                                      var13 = var2;
                                                      var1 = var7;
                                                      var14 = var23;
                                                      var15 = var22;
                                                      var16 = var21;
                                                      var25 = var18;
                                                      var17 = var20;
                                                   } else if (var28 == R.styleable.background_bl_stroke_dashWidth) {
                                                      var12 = this.typedArray.getDimension(var28, 0.0F);
                                                      var9 = var6;
                                                      var10 = var5;
                                                      var11 = var4;
                                                      var24 = var19;
                                                      var13 = var2;
                                                      var1 = var7;
                                                      var14 = var23;
                                                      var15 = var22;
                                                      var16 = var21;
                                                      var25 = var18;
                                                      var17 = var20;
                                                   } else {
                                                      var9 = var6;
                                                      var10 = var5;
                                                      var11 = var4;
                                                      var12 = var3;
                                                      var24 = var19;
                                                      var13 = var2;
                                                      var1 = var7;
                                                      var14 = var23;
                                                      var15 = var22;
                                                      var16 = var21;
                                                      var25 = var18;
                                                      var17 = var20;
                                                      if (var28 == R.styleable.background_bl_stroke_dashGap) {
                                                         var13 = this.typedArray.getDimension(var28, 0.0F);
                                                         var9 = var6;
                                                         var10 = var5;
                                                         var11 = var4;
                                                         var12 = var3;
                                                         var24 = var19;
                                                         var1 = var7;
                                                         var14 = var23;
                                                         var15 = var22;
                                                         var16 = var21;
                                                         var25 = var18;
                                                         var17 = var20;
                                                      }
                                                   }
                                                } else {
                                                   var14 = this.gradientState;
                                                   if (var14 == -1) {
                                                      var30.setUseLevel(this.typedArray.getBoolean(var28, false));
                                                      var9 = var6;
                                                      var10 = var5;
                                                      var11 = var4;
                                                      var12 = var3;
                                                      var24 = var19;
                                                      var13 = var2;
                                                      var1 = var7;
                                                      var14 = var23;
                                                      var15 = var22;
                                                      var16 = var21;
                                                      var25 = var18;
                                                      var17 = var20;
                                                   } else if (var14 == 16842911 && var28 == R.styleable.background_bl_checkable_gradient_useLevel) {
                                                      var30.setUseLevel(this.typedArray.getBoolean(var28, false));
                                                      var9 = var6;
                                                      var10 = var5;
                                                      var11 = var4;
                                                      var12 = var3;
                                                      var24 = var19;
                                                      var13 = var2;
                                                      var1 = var7;
                                                      var14 = var23;
                                                      var15 = var22;
                                                      var16 = var21;
                                                      var25 = var18;
                                                      var17 = var20;
                                                   } else if (this.gradientState == -16842911 && var28 == R.styleable.background_bl_unCheckable_gradient_useLevel) {
                                                      var30.setUseLevel(this.typedArray.getBoolean(var28, false));
                                                      var9 = var6;
                                                      var10 = var5;
                                                      var11 = var4;
                                                      var12 = var3;
                                                      var24 = var19;
                                                      var13 = var2;
                                                      var1 = var7;
                                                      var14 = var23;
                                                      var15 = var22;
                                                      var16 = var21;
                                                      var25 = var18;
                                                      var17 = var20;
                                                   } else if (this.gradientState == 16842912 && var28 == R.styleable.background_bl_checked_gradient_useLevel) {
                                                      var30.setUseLevel(this.typedArray.getBoolean(var28, false));
                                                      var9 = var6;
                                                      var10 = var5;
                                                      var11 = var4;
                                                      var12 = var3;
                                                      var24 = var19;
                                                      var13 = var2;
                                                      var1 = var7;
                                                      var14 = var23;
                                                      var15 = var22;
                                                      var16 = var21;
                                                      var25 = var18;
                                                      var17 = var20;
                                                   } else if (this.gradientState == -16842912 && var28 == R.styleable.background_bl_unChecked_gradient_useLevel) {
                                                      var30.setUseLevel(this.typedArray.getBoolean(var28, false));
                                                      var9 = var6;
                                                      var10 = var5;
                                                      var11 = var4;
                                                      var12 = var3;
                                                      var24 = var19;
                                                      var13 = var2;
                                                      var1 = var7;
                                                      var14 = var23;
                                                      var15 = var22;
                                                      var16 = var21;
                                                      var25 = var18;
                                                      var17 = var20;
                                                   } else if (this.gradientState == 16842910 && var28 == R.styleable.background_bl_enabled_gradient_useLevel) {
                                                      var30.setUseLevel(this.typedArray.getBoolean(var28, false));
                                                      var9 = var6;
                                                      var10 = var5;
                                                      var11 = var4;
                                                      var12 = var3;
                                                      var24 = var19;
                                                      var13 = var2;
                                                      var1 = var7;
                                                      var14 = var23;
                                                      var15 = var22;
                                                      var16 = var21;
                                                      var25 = var18;
                                                      var17 = var20;
                                                   } else if (this.gradientState == -16842910 && var28 == R.styleable.background_bl_unEnabled_gradient_useLevel) {
                                                      var30.setUseLevel(this.typedArray.getBoolean(var28, false));
                                                      var9 = var6;
                                                      var10 = var5;
                                                      var11 = var4;
                                                      var12 = var3;
                                                      var24 = var19;
                                                      var13 = var2;
                                                      var1 = var7;
                                                      var14 = var23;
                                                      var15 = var22;
                                                      var16 = var21;
                                                      var25 = var18;
                                                      var17 = var20;
                                                   } else if (this.gradientState == 16842913 && var28 == R.styleable.background_bl_selected_gradient_useLevel) {
                                                      var30.setUseLevel(this.typedArray.getBoolean(var28, false));
                                                      var9 = var6;
                                                      var10 = var5;
                                                      var11 = var4;
                                                      var12 = var3;
                                                      var24 = var19;
                                                      var13 = var2;
                                                      var1 = var7;
                                                      var14 = var23;
                                                      var15 = var22;
                                                      var16 = var21;
                                                      var25 = var18;
                                                      var17 = var20;
                                                   } else if (this.gradientState == -16842913 && var28 == R.styleable.background_bl_unSelected_gradient_useLevel) {
                                                      var30.setUseLevel(this.typedArray.getBoolean(var28, false));
                                                      var9 = var6;
                                                      var10 = var5;
                                                      var11 = var4;
                                                      var12 = var3;
                                                      var24 = var19;
                                                      var13 = var2;
                                                      var1 = var7;
                                                      var14 = var23;
                                                      var15 = var22;
                                                      var16 = var21;
                                                      var25 = var18;
                                                      var17 = var20;
                                                   } else if (this.gradientState == 16842919 && var28 == R.styleable.background_bl_pressed_gradient_useLevel) {
                                                      var30.setUseLevel(this.typedArray.getBoolean(var28, false));
                                                      var9 = var6;
                                                      var10 = var5;
                                                      var11 = var4;
                                                      var12 = var3;
                                                      var24 = var19;
                                                      var13 = var2;
                                                      var1 = var7;
                                                      var14 = var23;
                                                      var15 = var22;
                                                      var16 = var21;
                                                      var25 = var18;
                                                      var17 = var20;
                                                   } else if (this.gradientState == -16842919 && var28 == R.styleable.background_bl_unPressed_gradient_useLevel) {
                                                      var30.setUseLevel(this.typedArray.getBoolean(var28, false));
                                                      var9 = var6;
                                                      var10 = var5;
                                                      var11 = var4;
                                                      var12 = var3;
                                                      var24 = var19;
                                                      var13 = var2;
                                                      var1 = var7;
                                                      var14 = var23;
                                                      var15 = var22;
                                                      var16 = var21;
                                                      var25 = var18;
                                                      var17 = var20;
                                                   } else if (this.gradientState == 16842908 && var28 == R.styleable.background_bl_focused_gradient_useLevel) {
                                                      var30.setUseLevel(this.typedArray.getBoolean(var28, false));
                                                      var9 = var6;
                                                      var10 = var5;
                                                      var11 = var4;
                                                      var12 = var3;
                                                      var24 = var19;
                                                      var13 = var2;
                                                      var1 = var7;
                                                      var14 = var23;
                                                      var15 = var22;
                                                      var16 = var21;
                                                      var25 = var18;
                                                      var17 = var20;
                                                   } else {
                                                      var9 = var6;
                                                      var10 = var5;
                                                      var11 = var4;
                                                      var12 = var3;
                                                      var24 = var19;
                                                      var13 = var2;
                                                      var1 = var7;
                                                      var14 = var23;
                                                      var15 = var22;
                                                      var16 = var21;
                                                      var25 = var18;
                                                      var17 = var20;
                                                      if (this.gradientState == -16842908) {
                                                         var9 = var6;
                                                         var10 = var5;
                                                         var11 = var4;
                                                         var12 = var3;
                                                         var24 = var19;
                                                         var13 = var2;
                                                         var1 = var7;
                                                         var14 = var23;
                                                         var15 = var22;
                                                         var16 = var21;
                                                         var25 = var18;
                                                         var17 = var20;
                                                         if (var28 == R.styleable.background_bl_unFocused_gradient_useLevel) {
                                                            var30.setUseLevel(this.typedArray.getBoolean(var28, false));
                                                            var9 = var6;
                                                            var10 = var5;
                                                            var11 = var4;
                                                            var12 = var3;
                                                            var24 = var19;
                                                            var13 = var2;
                                                            var1 = var7;
                                                            var14 = var23;
                                                            var15 = var22;
                                                            var16 = var21;
                                                            var25 = var18;
                                                            var17 = var20;
                                                         }
                                                      }
                                                   }
                                                }
                                             } else {
                                                var14 = this.gradientState;
                                                if (var14 == -1) {
                                                   var14 = this.typedArray.getInt(var28, 0);
                                                } else if (var14 == 16842911 && var28 == R.styleable.background_bl_checkable_gradient_type) {
                                                   var14 = this.typedArray.getInt(var28, 0);
                                                } else if (this.gradientState == -16842911 && var28 == R.styleable.background_bl_unCheckable_gradient_type) {
                                                   var14 = this.typedArray.getInt(var28, 0);
                                                } else if (this.gradientState == 16842912 && var28 == R.styleable.background_bl_checked_gradient_type) {
                                                   var14 = this.typedArray.getInt(var28, 0);
                                                } else if (this.gradientState == -16842912 && var28 == R.styleable.background_bl_unChecked_gradient_type) {
                                                   var14 = this.typedArray.getInt(var28, 0);
                                                } else if (this.gradientState == 16842910 && var28 == R.styleable.background_bl_enabled_gradient_type) {
                                                   var14 = this.typedArray.getInt(var28, 0);
                                                } else if (this.gradientState == -16842910 && var28 == R.styleable.background_bl_unEnabled_gradient_type) {
                                                   var14 = this.typedArray.getInt(var28, 0);
                                                } else if (this.gradientState == 16842913 && var28 == R.styleable.background_bl_selected_gradient_type) {
                                                   var14 = this.typedArray.getInt(var28, 0);
                                                } else if (this.gradientState == -16842913 && var28 == R.styleable.background_bl_unSelected_gradient_type) {
                                                   var14 = this.typedArray.getInt(var28, 0);
                                                } else if (this.gradientState == 16842919 && var28 == R.styleable.background_bl_pressed_gradient_type) {
                                                   var14 = this.typedArray.getInt(var28, 0);
                                                } else if (this.gradientState == -16842919 && var28 == R.styleable.background_bl_unPressed_gradient_type) {
                                                   var14 = this.typedArray.getInt(var28, 0);
                                                } else if (this.gradientState == 16842908 && var28 == R.styleable.background_bl_focused_gradient_type) {
                                                   var14 = this.typedArray.getInt(var28, 0);
                                                } else {
                                                   var14 = var18;
                                                   if (this.gradientState == -16842908) {
                                                      var14 = var18;
                                                      if (var28 == R.styleable.background_bl_unFocused_gradient_type) {
                                                         var14 = this.typedArray.getInt(var28, 0);
                                                      }
                                                   }
                                                }

                                                var30.setGradientType(var14);
                                                var25 = var14;
                                                var9 = var6;
                                                var10 = var5;
                                                var11 = var4;
                                                var12 = var3;
                                                var24 = var19;
                                                var13 = var2;
                                                var1 = var7;
                                                var14 = var23;
                                                var15 = var22;
                                                var16 = var21;
                                                var17 = var20;
                                             }
                                          } else {
                                             var14 = this.gradientState;
                                             if (var14 == -1) {
                                                var30.setGradientRadius(this.typedArray.getDimension(var28, 0.0F));
                                                var9 = var6;
                                                var10 = var5;
                                                var11 = var4;
                                                var12 = var3;
                                                var24 = var19;
                                                var13 = var2;
                                                var1 = var7;
                                                var14 = var23;
                                                var15 = var22;
                                                var16 = var21;
                                                var25 = var18;
                                                var17 = var20;
                                             } else if (var14 == 16842911 && var28 == R.styleable.background_bl_checkable_gradient_gradientRadius) {
                                                var30.setGradientRadius(this.typedArray.getDimension(var28, 0.0F));
                                                var9 = var6;
                                                var10 = var5;
                                                var11 = var4;
                                                var12 = var3;
                                                var24 = var19;
                                                var13 = var2;
                                                var1 = var7;
                                                var14 = var23;
                                                var15 = var22;
                                                var16 = var21;
                                                var25 = var18;
                                                var17 = var20;
                                             } else if (this.gradientState == -16842911 && var28 == R.styleable.background_bl_unCheckable_gradient_gradientRadius) {
                                                var30.setGradientRadius(this.typedArray.getDimension(var28, 0.0F));
                                                var9 = var6;
                                                var10 = var5;
                                                var11 = var4;
                                                var12 = var3;
                                                var24 = var19;
                                                var13 = var2;
                                                var1 = var7;
                                                var14 = var23;
                                                var15 = var22;
                                                var16 = var21;
                                                var25 = var18;
                                                var17 = var20;
                                             } else if (this.gradientState == 16842912 && var28 == R.styleable.background_bl_checked_gradient_gradientRadius) {
                                                var30.setGradientRadius(this.typedArray.getDimension(var28, 0.0F));
                                                var9 = var6;
                                                var10 = var5;
                                                var11 = var4;
                                                var12 = var3;
                                                var24 = var19;
                                                var13 = var2;
                                                var1 = var7;
                                                var14 = var23;
                                                var15 = var22;
                                                var16 = var21;
                                                var25 = var18;
                                                var17 = var20;
                                             } else if (this.gradientState == -16842912 && var28 == R.styleable.background_bl_unChecked_gradient_gradientRadius) {
                                                var30.setGradientRadius(this.typedArray.getDimension(var28, 0.0F));
                                                var9 = var6;
                                                var10 = var5;
                                                var11 = var4;
                                                var12 = var3;
                                                var24 = var19;
                                                var13 = var2;
                                                var1 = var7;
                                                var14 = var23;
                                                var15 = var22;
                                                var16 = var21;
                                                var25 = var18;
                                                var17 = var20;
                                             } else if (this.gradientState == 16842910 && var28 == R.styleable.background_bl_enabled_gradient_gradientRadius) {
                                                var30.setGradientRadius(this.typedArray.getDimension(var28, 0.0F));
                                                var9 = var6;
                                                var10 = var5;
                                                var11 = var4;
                                                var12 = var3;
                                                var24 = var19;
                                                var13 = var2;
                                                var1 = var7;
                                                var14 = var23;
                                                var15 = var22;
                                                var16 = var21;
                                                var25 = var18;
                                                var17 = var20;
                                             } else if (this.gradientState == -16842910 && var28 == R.styleable.background_bl_unEnabled_gradient_gradientRadius) {
                                                var30.setGradientRadius(this.typedArray.getDimension(var28, 0.0F));
                                                var9 = var6;
                                                var10 = var5;
                                                var11 = var4;
                                                var12 = var3;
                                                var24 = var19;
                                                var13 = var2;
                                                var1 = var7;
                                                var14 = var23;
                                                var15 = var22;
                                                var16 = var21;
                                                var25 = var18;
                                                var17 = var20;
                                             } else if (this.gradientState == 16842913 && var28 == R.styleable.background_bl_selected_gradient_gradientRadius) {
                                                var30.setGradientRadius(this.typedArray.getDimension(var28, 0.0F));
                                                var9 = var6;
                                                var10 = var5;
                                                var11 = var4;
                                                var12 = var3;
                                                var24 = var19;
                                                var13 = var2;
                                                var1 = var7;
                                                var14 = var23;
                                                var15 = var22;
                                                var16 = var21;
                                                var25 = var18;
                                                var17 = var20;
                                             } else if (this.gradientState == -16842913 && var28 == R.styleable.background_bl_unSelected_gradient_gradientRadius) {
                                                var30.setGradientRadius(this.typedArray.getDimension(var28, 0.0F));
                                                var9 = var6;
                                                var10 = var5;
                                                var11 = var4;
                                                var12 = var3;
                                                var24 = var19;
                                                var13 = var2;
                                                var1 = var7;
                                                var14 = var23;
                                                var15 = var22;
                                                var16 = var21;
                                                var25 = var18;
                                                var17 = var20;
                                             } else if (this.gradientState == 16842919 && var28 == R.styleable.background_bl_pressed_gradient_gradientRadius) {
                                                var30.setGradientRadius(this.typedArray.getDimension(var28, 0.0F));
                                                var9 = var6;
                                                var10 = var5;
                                                var11 = var4;
                                                var12 = var3;
                                                var24 = var19;
                                                var13 = var2;
                                                var1 = var7;
                                                var14 = var23;
                                                var15 = var22;
                                                var16 = var21;
                                                var25 = var18;
                                                var17 = var20;
                                             } else if (this.gradientState == -16842919 && var28 == R.styleable.background_bl_unPressed_gradient_gradientRadius) {
                                                var30.setGradientRadius(this.typedArray.getDimension(var28, 0.0F));
                                                var9 = var6;
                                                var10 = var5;
                                                var11 = var4;
                                                var12 = var3;
                                                var24 = var19;
                                                var13 = var2;
                                                var1 = var7;
                                                var14 = var23;
                                                var15 = var22;
                                                var16 = var21;
                                                var25 = var18;
                                                var17 = var20;
                                             } else if (this.gradientState == 16842908 && var28 == R.styleable.background_bl_focused_gradient_gradientRadius) {
                                                var30.setGradientRadius(this.typedArray.getDimension(var28, 0.0F));
                                                var9 = var6;
                                                var10 = var5;
                                                var11 = var4;
                                                var12 = var3;
                                                var24 = var19;
                                                var13 = var2;
                                                var1 = var7;
                                                var14 = var23;
                                                var15 = var22;
                                                var16 = var21;
                                                var25 = var18;
                                                var17 = var20;
                                             } else {
                                                var9 = var6;
                                                var10 = var5;
                                                var11 = var4;
                                                var12 = var3;
                                                var24 = var19;
                                                var13 = var2;
                                                var1 = var7;
                                                var14 = var23;
                                                var15 = var22;
                                                var16 = var21;
                                                var25 = var18;
                                                var17 = var20;
                                                if (this.gradientState == -16842908) {
                                                   var9 = var6;
                                                   var10 = var5;
                                                   var11 = var4;
                                                   var12 = var3;
                                                   var24 = var19;
                                                   var13 = var2;
                                                   var1 = var7;
                                                   var14 = var23;
                                                   var15 = var22;
                                                   var16 = var21;
                                                   var25 = var18;
                                                   var17 = var20;
                                                   if (var28 == R.styleable.background_bl_unFocused_gradient_gradientRadius) {
                                                      var30.setGradientRadius(this.typedArray.getDimension(var28, 0.0F));
                                                      var9 = var6;
                                                      var10 = var5;
                                                      var11 = var4;
                                                      var12 = var3;
                                                      var24 = var19;
                                                      var13 = var2;
                                                      var1 = var7;
                                                      var14 = var23;
                                                      var15 = var22;
                                                      var16 = var21;
                                                      var25 = var18;
                                                      var17 = var20;
                                                   }
                                                }
                                             }
                                          }
                                       } else {
                                          var14 = this.gradientState;
                                          if (var14 == -1) {
                                             var15 = this.typedArray.getColor(var28, 0);
                                             var9 = var6;
                                             var10 = var5;
                                             var11 = var4;
                                             var12 = var3;
                                             var24 = var19;
                                             var13 = var2;
                                             var1 = var7;
                                             var14 = var23;
                                             var16 = var21;
                                             var25 = var18;
                                             var17 = var20;
                                          } else if (var14 == 16842911 && var28 == R.styleable.background_bl_checkable_gradient_startColor) {
                                             var15 = this.typedArray.getColor(var28, 0);
                                             var9 = var6;
                                             var10 = var5;
                                             var11 = var4;
                                             var12 = var3;
                                             var24 = var19;
                                             var13 = var2;
                                             var1 = var7;
                                             var14 = var23;
                                             var16 = var21;
                                             var25 = var18;
                                             var17 = var20;
                                          } else if (this.gradientState == -16842911 && var28 == R.styleable.background_bl_unCheckable_gradient_startColor) {
                                             var15 = this.typedArray.getColor(var28, 0);
                                             var9 = var6;
                                             var10 = var5;
                                             var11 = var4;
                                             var12 = var3;
                                             var24 = var19;
                                             var13 = var2;
                                             var1 = var7;
                                             var14 = var23;
                                             var16 = var21;
                                             var25 = var18;
                                             var17 = var20;
                                          } else if (this.gradientState == 16842912 && var28 == R.styleable.background_bl_checked_gradient_startColor) {
                                             var15 = this.typedArray.getColor(var28, 0);
                                             var9 = var6;
                                             var10 = var5;
                                             var11 = var4;
                                             var12 = var3;
                                             var24 = var19;
                                             var13 = var2;
                                             var1 = var7;
                                             var14 = var23;
                                             var16 = var21;
                                             var25 = var18;
                                             var17 = var20;
                                          } else if (this.gradientState == -16842912 && var28 == R.styleable.background_bl_unChecked_gradient_startColor) {
                                             var15 = this.typedArray.getColor(var28, 0);
                                             var9 = var6;
                                             var10 = var5;
                                             var11 = var4;
                                             var12 = var3;
                                             var24 = var19;
                                             var13 = var2;
                                             var1 = var7;
                                             var14 = var23;
                                             var16 = var21;
                                             var25 = var18;
                                             var17 = var20;
                                          } else if (this.gradientState == 16842910 && var28 == R.styleable.background_bl_enabled_gradient_startColor) {
                                             var15 = this.typedArray.getColor(var28, 0);
                                             var9 = var6;
                                             var10 = var5;
                                             var11 = var4;
                                             var12 = var3;
                                             var24 = var19;
                                             var13 = var2;
                                             var1 = var7;
                                             var14 = var23;
                                             var16 = var21;
                                             var25 = var18;
                                             var17 = var20;
                                          } else if (this.gradientState == -16842910 && var28 == R.styleable.background_bl_unEnabled_gradient_startColor) {
                                             var15 = this.typedArray.getColor(var28, 0);
                                             var9 = var6;
                                             var10 = var5;
                                             var11 = var4;
                                             var12 = var3;
                                             var24 = var19;
                                             var13 = var2;
                                             var1 = var7;
                                             var14 = var23;
                                             var16 = var21;
                                             var25 = var18;
                                             var17 = var20;
                                          } else if (this.gradientState == 16842913 && var28 == R.styleable.background_bl_selected_gradient_startColor) {
                                             var15 = this.typedArray.getColor(var28, 0);
                                             var9 = var6;
                                             var10 = var5;
                                             var11 = var4;
                                             var12 = var3;
                                             var24 = var19;
                                             var13 = var2;
                                             var1 = var7;
                                             var14 = var23;
                                             var16 = var21;
                                             var25 = var18;
                                             var17 = var20;
                                          } else if (this.gradientState == -16842913 && var28 == R.styleable.background_bl_unSelected_gradient_startColor) {
                                             var15 = this.typedArray.getColor(var28, 0);
                                             var9 = var6;
                                             var10 = var5;
                                             var11 = var4;
                                             var12 = var3;
                                             var24 = var19;
                                             var13 = var2;
                                             var1 = var7;
                                             var14 = var23;
                                             var16 = var21;
                                             var25 = var18;
                                             var17 = var20;
                                          } else if (this.gradientState == 16842919 && var28 == R.styleable.background_bl_pressed_gradient_startColor) {
                                             var15 = this.typedArray.getColor(var28, 0);
                                             var9 = var6;
                                             var10 = var5;
                                             var11 = var4;
                                             var12 = var3;
                                             var24 = var19;
                                             var13 = var2;
                                             var1 = var7;
                                             var14 = var23;
                                             var16 = var21;
                                             var25 = var18;
                                             var17 = var20;
                                          } else if (this.gradientState == -16842919 && var28 == R.styleable.background_bl_unPressed_gradient_startColor) {
                                             var15 = this.typedArray.getColor(var28, 0);
                                             var9 = var6;
                                             var10 = var5;
                                             var11 = var4;
                                             var12 = var3;
                                             var24 = var19;
                                             var13 = var2;
                                             var1 = var7;
                                             var14 = var23;
                                             var16 = var21;
                                             var25 = var18;
                                             var17 = var20;
                                          } else if (this.gradientState == 16842908 && var28 == R.styleable.background_bl_focused_gradient_startColor) {
                                             var15 = this.typedArray.getColor(var28, 0);
                                             var9 = var6;
                                             var10 = var5;
                                             var11 = var4;
                                             var12 = var3;
                                             var24 = var19;
                                             var13 = var2;
                                             var1 = var7;
                                             var14 = var23;
                                             var16 = var21;
                                             var25 = var18;
                                             var17 = var20;
                                          } else {
                                             var9 = var6;
                                             var10 = var5;
                                             var11 = var4;
                                             var12 = var3;
                                             var24 = var19;
                                             var13 = var2;
                                             var1 = var7;
                                             var14 = var23;
                                             var15 = var22;
                                             var16 = var21;
                                             var25 = var18;
                                             var17 = var20;
                                             if (this.gradientState == -16842908) {
                                                var9 = var6;
                                                var10 = var5;
                                                var11 = var4;
                                                var12 = var3;
                                                var24 = var19;
                                                var13 = var2;
                                                var1 = var7;
                                                var14 = var23;
                                                var15 = var22;
                                                var16 = var21;
                                                var25 = var18;
                                                var17 = var20;
                                                if (var28 == R.styleable.background_bl_unFocused_gradient_startColor) {
                                                   var15 = this.typedArray.getColor(var28, 0);
                                                   var9 = var6;
                                                   var10 = var5;
                                                   var11 = var4;
                                                   var12 = var3;
                                                   var24 = var19;
                                                   var13 = var2;
                                                   var1 = var7;
                                                   var14 = var23;
                                                   var16 = var21;
                                                   var25 = var18;
                                                   var17 = var20;
                                                }
                                             }
                                          }
                                       }
                                    } else {
                                       var14 = this.gradientState;
                                       if (var14 == -1) {
                                          var16 = this.typedArray.getColor(var28, 0);
                                          var9 = var6;
                                          var10 = var5;
                                          var11 = var4;
                                          var12 = var3;
                                          var24 = var19;
                                          var13 = var2;
                                          var1 = var7;
                                          var14 = var23;
                                          var15 = var22;
                                          var25 = var18;
                                          var17 = var20;
                                       } else if (var14 == 16842911 && var28 == R.styleable.background_bl_checkable_gradient_endColor) {
                                          var16 = this.typedArray.getColor(var28, 0);
                                          var9 = var6;
                                          var10 = var5;
                                          var11 = var4;
                                          var12 = var3;
                                          var24 = var19;
                                          var13 = var2;
                                          var1 = var7;
                                          var14 = var23;
                                          var15 = var22;
                                          var25 = var18;
                                          var17 = var20;
                                       } else if (this.gradientState == -16842911 && var28 == R.styleable.background_bl_unCheckable_gradient_endColor) {
                                          var16 = this.typedArray.getColor(var28, 0);
                                          var9 = var6;
                                          var10 = var5;
                                          var11 = var4;
                                          var12 = var3;
                                          var24 = var19;
                                          var13 = var2;
                                          var1 = var7;
                                          var14 = var23;
                                          var15 = var22;
                                          var25 = var18;
                                          var17 = var20;
                                       } else if (this.gradientState == 16842912 && var28 == R.styleable.background_bl_checked_gradient_endColor) {
                                          var16 = this.typedArray.getColor(var28, 0);
                                          var9 = var6;
                                          var10 = var5;
                                          var11 = var4;
                                          var12 = var3;
                                          var24 = var19;
                                          var13 = var2;
                                          var1 = var7;
                                          var14 = var23;
                                          var15 = var22;
                                          var25 = var18;
                                          var17 = var20;
                                       } else if (this.gradientState == -16842912 && var28 == R.styleable.background_bl_unChecked_gradient_endColor) {
                                          var16 = this.typedArray.getColor(var28, 0);
                                          var9 = var6;
                                          var10 = var5;
                                          var11 = var4;
                                          var12 = var3;
                                          var24 = var19;
                                          var13 = var2;
                                          var1 = var7;
                                          var14 = var23;
                                          var15 = var22;
                                          var25 = var18;
                                          var17 = var20;
                                       } else if (this.gradientState == 16842910 && var28 == R.styleable.background_bl_enabled_gradient_endColor) {
                                          var16 = this.typedArray.getColor(var28, 0);
                                          var9 = var6;
                                          var10 = var5;
                                          var11 = var4;
                                          var12 = var3;
                                          var24 = var19;
                                          var13 = var2;
                                          var1 = var7;
                                          var14 = var23;
                                          var15 = var22;
                                          var25 = var18;
                                          var17 = var20;
                                       } else if (this.gradientState == -16842910 && var28 == R.styleable.background_bl_unEnabled_gradient_endColor) {
                                          var16 = this.typedArray.getColor(var28, 0);
                                          var9 = var6;
                                          var10 = var5;
                                          var11 = var4;
                                          var12 = var3;
                                          var24 = var19;
                                          var13 = var2;
                                          var1 = var7;
                                          var14 = var23;
                                          var15 = var22;
                                          var25 = var18;
                                          var17 = var20;
                                       } else if (this.gradientState == 16842913 && var28 == R.styleable.background_bl_selected_gradient_endColor) {
                                          var16 = this.typedArray.getColor(var28, 0);
                                          var9 = var6;
                                          var10 = var5;
                                          var11 = var4;
                                          var12 = var3;
                                          var24 = var19;
                                          var13 = var2;
                                          var1 = var7;
                                          var14 = var23;
                                          var15 = var22;
                                          var25 = var18;
                                          var17 = var20;
                                       } else if (this.gradientState == -16842913 && var28 == R.styleable.background_bl_unSelected_gradient_endColor) {
                                          var16 = this.typedArray.getColor(var28, 0);
                                          var9 = var6;
                                          var10 = var5;
                                          var11 = var4;
                                          var12 = var3;
                                          var24 = var19;
                                          var13 = var2;
                                          var1 = var7;
                                          var14 = var23;
                                          var15 = var22;
                                          var25 = var18;
                                          var17 = var20;
                                       } else if (this.gradientState == 16842919 && var28 == R.styleable.background_bl_pressed_gradient_endColor) {
                                          var16 = this.typedArray.getColor(var28, 0);
                                          var9 = var6;
                                          var10 = var5;
                                          var11 = var4;
                                          var12 = var3;
                                          var24 = var19;
                                          var13 = var2;
                                          var1 = var7;
                                          var14 = var23;
                                          var15 = var22;
                                          var25 = var18;
                                          var17 = var20;
                                       } else if (this.gradientState == -16842919 && var28 == R.styleable.background_bl_unPressed_gradient_endColor) {
                                          var16 = this.typedArray.getColor(var28, 0);
                                          var9 = var6;
                                          var10 = var5;
                                          var11 = var4;
                                          var12 = var3;
                                          var24 = var19;
                                          var13 = var2;
                                          var1 = var7;
                                          var14 = var23;
                                          var15 = var22;
                                          var25 = var18;
                                          var17 = var20;
                                       } else if (this.gradientState == 16842908 && var28 == R.styleable.background_bl_focused_gradient_endColor) {
                                          var16 = this.typedArray.getColor(var28, 0);
                                          var9 = var6;
                                          var10 = var5;
                                          var11 = var4;
                                          var12 = var3;
                                          var24 = var19;
                                          var13 = var2;
                                          var1 = var7;
                                          var14 = var23;
                                          var15 = var22;
                                          var25 = var18;
                                          var17 = var20;
                                       } else {
                                          var9 = var6;
                                          var10 = var5;
                                          var11 = var4;
                                          var12 = var3;
                                          var24 = var19;
                                          var13 = var2;
                                          var1 = var7;
                                          var14 = var23;
                                          var15 = var22;
                                          var16 = var21;
                                          var25 = var18;
                                          var17 = var20;
                                          if (this.gradientState == -16842908) {
                                             var9 = var6;
                                             var10 = var5;
                                             var11 = var4;
                                             var12 = var3;
                                             var24 = var19;
                                             var13 = var2;
                                             var1 = var7;
                                             var14 = var23;
                                             var15 = var22;
                                             var16 = var21;
                                             var25 = var18;
                                             var17 = var20;
                                             if (var28 == R.styleable.background_bl_unFocused_gradient_endColor) {
                                                var16 = this.typedArray.getColor(var28, 0);
                                                var9 = var6;
                                                var10 = var5;
                                                var11 = var4;
                                                var12 = var3;
                                                var24 = var19;
                                                var13 = var2;
                                                var1 = var7;
                                                var14 = var23;
                                                var15 = var22;
                                                var25 = var18;
                                                var17 = var20;
                                             }
                                          }
                                       }
                                    }
                                 } else {
                                    var14 = this.gradientState;
                                    if (var14 == -1) {
                                       var14 = this.typedArray.getColor(var28, 0);
                                       var9 = var6;
                                       var10 = var5;
                                       var11 = var4;
                                       var12 = var3;
                                       var24 = var19;
                                       var13 = var2;
                                       var1 = var7;
                                       var15 = var22;
                                       var16 = var21;
                                       var25 = var18;
                                       var17 = var20;
                                    } else if (var14 == 16842911 && var28 == R.styleable.background_bl_checkable_gradient_centerColor) {
                                       var14 = this.typedArray.getColor(var28, 0);
                                       var9 = var6;
                                       var10 = var5;
                                       var11 = var4;
                                       var12 = var3;
                                       var24 = var19;
                                       var13 = var2;
                                       var1 = var7;
                                       var15 = var22;
                                       var16 = var21;
                                       var25 = var18;
                                       var17 = var20;
                                    } else if (this.gradientState == -16842911 && var28 == R.styleable.background_bl_unCheckable_gradient_centerColor) {
                                       var14 = this.typedArray.getColor(var28, 0);
                                       var9 = var6;
                                       var10 = var5;
                                       var11 = var4;
                                       var12 = var3;
                                       var24 = var19;
                                       var13 = var2;
                                       var1 = var7;
                                       var15 = var22;
                                       var16 = var21;
                                       var25 = var18;
                                       var17 = var20;
                                    } else if (this.gradientState == 16842912 && var28 == R.styleable.background_bl_checked_gradient_centerColor) {
                                       var14 = this.typedArray.getColor(var28, 0);
                                       var9 = var6;
                                       var10 = var5;
                                       var11 = var4;
                                       var12 = var3;
                                       var24 = var19;
                                       var13 = var2;
                                       var1 = var7;
                                       var15 = var22;
                                       var16 = var21;
                                       var25 = var18;
                                       var17 = var20;
                                    } else if (this.gradientState == -16842912 && var28 == R.styleable.background_bl_unChecked_gradient_centerColor) {
                                       var14 = this.typedArray.getColor(var28, 0);
                                       var9 = var6;
                                       var10 = var5;
                                       var11 = var4;
                                       var12 = var3;
                                       var24 = var19;
                                       var13 = var2;
                                       var1 = var7;
                                       var15 = var22;
                                       var16 = var21;
                                       var25 = var18;
                                       var17 = var20;
                                    } else if (this.gradientState == 16842910 && var28 == R.styleable.background_bl_enabled_gradient_centerColor) {
                                       var14 = this.typedArray.getColor(var28, 0);
                                       var9 = var6;
                                       var10 = var5;
                                       var11 = var4;
                                       var12 = var3;
                                       var24 = var19;
                                       var13 = var2;
                                       var1 = var7;
                                       var15 = var22;
                                       var16 = var21;
                                       var25 = var18;
                                       var17 = var20;
                                    } else if (this.gradientState == -16842910 && var28 == R.styleable.background_bl_unEnabled_gradient_centerColor) {
                                       var14 = this.typedArray.getColor(var28, 0);
                                       var9 = var6;
                                       var10 = var5;
                                       var11 = var4;
                                       var12 = var3;
                                       var24 = var19;
                                       var13 = var2;
                                       var1 = var7;
                                       var15 = var22;
                                       var16 = var21;
                                       var25 = var18;
                                       var17 = var20;
                                    } else if (this.gradientState == 16842913 && var28 == R.styleable.background_bl_selected_gradient_centerColor) {
                                       var14 = this.typedArray.getColor(var28, 0);
                                       var9 = var6;
                                       var10 = var5;
                                       var11 = var4;
                                       var12 = var3;
                                       var24 = var19;
                                       var13 = var2;
                                       var1 = var7;
                                       var15 = var22;
                                       var16 = var21;
                                       var25 = var18;
                                       var17 = var20;
                                    } else if (this.gradientState == -16842913 && var28 == R.styleable.background_bl_unSelected_gradient_centerColor) {
                                       var14 = this.typedArray.getColor(var28, 0);
                                       var9 = var6;
                                       var10 = var5;
                                       var11 = var4;
                                       var12 = var3;
                                       var24 = var19;
                                       var13 = var2;
                                       var1 = var7;
                                       var15 = var22;
                                       var16 = var21;
                                       var25 = var18;
                                       var17 = var20;
                                    } else if (this.gradientState == 16842919 && var28 == R.styleable.background_bl_pressed_gradient_centerColor) {
                                       var14 = this.typedArray.getColor(var28, 0);
                                       var9 = var6;
                                       var10 = var5;
                                       var11 = var4;
                                       var12 = var3;
                                       var24 = var19;
                                       var13 = var2;
                                       var1 = var7;
                                       var15 = var22;
                                       var16 = var21;
                                       var25 = var18;
                                       var17 = var20;
                                    } else if (this.gradientState == -16842919 && var28 == R.styleable.background_bl_unPressed_gradient_centerColor) {
                                       var14 = this.typedArray.getColor(var28, 0);
                                       var9 = var6;
                                       var10 = var5;
                                       var11 = var4;
                                       var12 = var3;
                                       var24 = var19;
                                       var13 = var2;
                                       var1 = var7;
                                       var15 = var22;
                                       var16 = var21;
                                       var25 = var18;
                                       var17 = var20;
                                    } else if (this.gradientState == 16842908 && var28 == R.styleable.background_bl_focused_gradient_centerColor) {
                                       var14 = this.typedArray.getColor(var28, 0);
                                       var9 = var6;
                                       var10 = var5;
                                       var11 = var4;
                                       var12 = var3;
                                       var24 = var19;
                                       var13 = var2;
                                       var1 = var7;
                                       var15 = var22;
                                       var16 = var21;
                                       var25 = var18;
                                       var17 = var20;
                                    } else {
                                       var9 = var6;
                                       var10 = var5;
                                       var11 = var4;
                                       var12 = var3;
                                       var24 = var19;
                                       var13 = var2;
                                       var1 = var7;
                                       var14 = var23;
                                       var15 = var22;
                                       var16 = var21;
                                       var25 = var18;
                                       var17 = var20;
                                       if (this.gradientState == -16842908) {
                                          var9 = var6;
                                          var10 = var5;
                                          var11 = var4;
                                          var12 = var3;
                                          var24 = var19;
                                          var13 = var2;
                                          var1 = var7;
                                          var14 = var23;
                                          var15 = var22;
                                          var16 = var21;
                                          var25 = var18;
                                          var17 = var20;
                                          if (var28 == R.styleable.background_bl_unFocused_gradient_centerColor) {
                                             var14 = this.typedArray.getColor(var28, 0);
                                             var9 = var6;
                                             var10 = var5;
                                             var11 = var4;
                                             var12 = var3;
                                             var24 = var19;
                                             var13 = var2;
                                             var1 = var7;
                                             var15 = var22;
                                             var16 = var21;
                                             var25 = var18;
                                             var17 = var20;
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 var14 = this.gradientState;
                                 if (var14 == -1) {
                                    var1 = this.typedArray.getFloat(var28, -1.0F);
                                    var9 = var6;
                                    var10 = var5;
                                    var11 = var4;
                                    var12 = var3;
                                    var24 = var19;
                                    var13 = var2;
                                    var14 = var23;
                                    var15 = var22;
                                    var16 = var21;
                                    var25 = var18;
                                    var17 = var20;
                                 } else if (var14 == 16842911 && var28 == R.styleable.background_bl_checkable_gradient_centerY) {
                                    var1 = this.typedArray.getFloat(var28, -1.0F);
                                    var9 = var6;
                                    var10 = var5;
                                    var11 = var4;
                                    var12 = var3;
                                    var24 = var19;
                                    var13 = var2;
                                    var14 = var23;
                                    var15 = var22;
                                    var16 = var21;
                                    var25 = var18;
                                    var17 = var20;
                                 } else if (this.gradientState == -16842911 && var28 == R.styleable.background_bl_unCheckable_gradient_centerY) {
                                    var1 = this.typedArray.getFloat(var28, -1.0F);
                                    var9 = var6;
                                    var10 = var5;
                                    var11 = var4;
                                    var12 = var3;
                                    var24 = var19;
                                    var13 = var2;
                                    var14 = var23;
                                    var15 = var22;
                                    var16 = var21;
                                    var25 = var18;
                                    var17 = var20;
                                 } else if (this.gradientState == 16842912 && var28 == R.styleable.background_bl_checked_gradient_centerY) {
                                    var1 = this.typedArray.getFloat(var28, -1.0F);
                                    var9 = var6;
                                    var10 = var5;
                                    var11 = var4;
                                    var12 = var3;
                                    var24 = var19;
                                    var13 = var2;
                                    var14 = var23;
                                    var15 = var22;
                                    var16 = var21;
                                    var25 = var18;
                                    var17 = var20;
                                 } else if (this.gradientState == -16842912 && var28 == R.styleable.background_bl_unChecked_gradient_centerY) {
                                    var1 = this.typedArray.getFloat(var28, -1.0F);
                                    var9 = var6;
                                    var10 = var5;
                                    var11 = var4;
                                    var12 = var3;
                                    var24 = var19;
                                    var13 = var2;
                                    var14 = var23;
                                    var15 = var22;
                                    var16 = var21;
                                    var25 = var18;
                                    var17 = var20;
                                 } else if (this.gradientState == 16842910 && var28 == R.styleable.background_bl_enabled_gradient_centerY) {
                                    var1 = this.typedArray.getFloat(var28, -1.0F);
                                    var9 = var6;
                                    var10 = var5;
                                    var11 = var4;
                                    var12 = var3;
                                    var24 = var19;
                                    var13 = var2;
                                    var14 = var23;
                                    var15 = var22;
                                    var16 = var21;
                                    var25 = var18;
                                    var17 = var20;
                                 } else if (this.gradientState == -16842910 && var28 == R.styleable.background_bl_unEnabled_gradient_centerY) {
                                    var1 = this.typedArray.getFloat(var28, -1.0F);
                                    var9 = var6;
                                    var10 = var5;
                                    var11 = var4;
                                    var12 = var3;
                                    var24 = var19;
                                    var13 = var2;
                                    var14 = var23;
                                    var15 = var22;
                                    var16 = var21;
                                    var25 = var18;
                                    var17 = var20;
                                 } else if (this.gradientState == 16842913 && var28 == R.styleable.background_bl_selected_gradient_centerY) {
                                    var1 = this.typedArray.getFloat(var28, -1.0F);
                                    var9 = var6;
                                    var10 = var5;
                                    var11 = var4;
                                    var12 = var3;
                                    var24 = var19;
                                    var13 = var2;
                                    var14 = var23;
                                    var15 = var22;
                                    var16 = var21;
                                    var25 = var18;
                                    var17 = var20;
                                 } else if (this.gradientState == -16842913 && var28 == R.styleable.background_bl_unSelected_gradient_centerY) {
                                    var1 = this.typedArray.getFloat(var28, -1.0F);
                                    var9 = var6;
                                    var10 = var5;
                                    var11 = var4;
                                    var12 = var3;
                                    var24 = var19;
                                    var13 = var2;
                                    var14 = var23;
                                    var15 = var22;
                                    var16 = var21;
                                    var25 = var18;
                                    var17 = var20;
                                 } else if (this.gradientState == 16842919 && var28 == R.styleable.background_bl_pressed_gradient_centerY) {
                                    var1 = this.typedArray.getFloat(var28, -1.0F);
                                    var9 = var6;
                                    var10 = var5;
                                    var11 = var4;
                                    var12 = var3;
                                    var24 = var19;
                                    var13 = var2;
                                    var14 = var23;
                                    var15 = var22;
                                    var16 = var21;
                                    var25 = var18;
                                    var17 = var20;
                                 } else if (this.gradientState == -16842919 && var28 == R.styleable.background_bl_unPressed_gradient_centerY) {
                                    var1 = this.typedArray.getFloat(var28, -1.0F);
                                    var9 = var6;
                                    var10 = var5;
                                    var11 = var4;
                                    var12 = var3;
                                    var24 = var19;
                                    var13 = var2;
                                    var14 = var23;
                                    var15 = var22;
                                    var16 = var21;
                                    var25 = var18;
                                    var17 = var20;
                                 } else if (this.gradientState == 16842908 && var28 == R.styleable.background_bl_focused_gradient_centerY) {
                                    var1 = this.typedArray.getFloat(var28, -1.0F);
                                    var9 = var6;
                                    var10 = var5;
                                    var11 = var4;
                                    var12 = var3;
                                    var24 = var19;
                                    var13 = var2;
                                    var14 = var23;
                                    var15 = var22;
                                    var16 = var21;
                                    var25 = var18;
                                    var17 = var20;
                                 } else {
                                    var9 = var6;
                                    var10 = var5;
                                    var11 = var4;
                                    var12 = var3;
                                    var24 = var19;
                                    var13 = var2;
                                    var1 = var7;
                                    var14 = var23;
                                    var15 = var22;
                                    var16 = var21;
                                    var25 = var18;
                                    var17 = var20;
                                    if (this.gradientState == -16842908) {
                                       var9 = var6;
                                       var10 = var5;
                                       var11 = var4;
                                       var12 = var3;
                                       var24 = var19;
                                       var13 = var2;
                                       var1 = var7;
                                       var14 = var23;
                                       var15 = var22;
                                       var16 = var21;
                                       var25 = var18;
                                       var17 = var20;
                                       if (var28 == R.styleable.background_bl_unFocused_gradient_centerY) {
                                          var1 = this.typedArray.getFloat(var28, -1.0F);
                                          var9 = var6;
                                          var10 = var5;
                                          var11 = var4;
                                          var12 = var3;
                                          var24 = var19;
                                          var13 = var2;
                                          var14 = var23;
                                          var15 = var22;
                                          var16 = var21;
                                          var25 = var18;
                                          var17 = var20;
                                       }
                                    }
                                 }
                              }
                              break label1439;
                           }

                           var14 = this.gradientState;
                           if (var14 == -1) {
                              var1 = this.typedArray.getFloat(var28, -1.0F);
                           } else if (var14 == 16842911 && var28 == R.styleable.background_bl_checkable_gradient_centerX) {
                              var1 = this.typedArray.getFloat(var28, -1.0F);
                           } else if (this.gradientState == -16842911 && var28 == R.styleable.background_bl_unCheckable_gradient_centerX) {
                              var1 = this.typedArray.getFloat(var28, -1.0F);
                           } else if (this.gradientState == 16842912 && var28 == R.styleable.background_bl_checked_gradient_centerX) {
                              var1 = this.typedArray.getFloat(var28, -1.0F);
                           } else if (this.gradientState == -16842912 && var28 == R.styleable.background_bl_unChecked_gradient_centerX) {
                              var1 = this.typedArray.getFloat(var28, -1.0F);
                           } else if (this.gradientState == 16842910 && var28 == R.styleable.background_bl_enabled_gradient_centerX) {
                              var1 = this.typedArray.getFloat(var28, -1.0F);
                           } else if (this.gradientState == -16842910 && var28 == R.styleable.background_bl_unEnabled_gradient_centerX) {
                              var1 = this.typedArray.getFloat(var28, -1.0F);
                           } else if (this.gradientState == 16842913 && var28 == R.styleable.background_bl_selected_gradient_centerX) {
                              var1 = this.typedArray.getFloat(var28, -1.0F);
                           } else if (this.gradientState == -16842913 && var28 == R.styleable.background_bl_unSelected_gradient_centerX) {
                              var1 = this.typedArray.getFloat(var28, -1.0F);
                           } else if (this.gradientState == 16842919 && var28 == R.styleable.background_bl_pressed_gradient_centerX) {
                              var1 = this.typedArray.getFloat(var28, -1.0F);
                           } else if (this.gradientState == -16842919 && var28 == R.styleable.background_bl_unPressed_gradient_centerX) {
                              var1 = this.typedArray.getFloat(var28, -1.0F);
                           } else if (this.gradientState == 16842908 && var28 == R.styleable.background_bl_focused_gradient_centerX) {
                              var1 = this.typedArray.getFloat(var28, -1.0F);
                           } else {
                              var9 = var6;
                              var10 = var5;
                              var11 = var4;
                              var12 = var3;
                              var24 = var19;
                              var13 = var2;
                              var1 = var7;
                              var14 = var23;
                              var15 = var22;
                              var16 = var21;
                              var25 = var18;
                              var17 = var20;
                              if (this.gradientState != -16842908) {
                                 break label1439;
                              }

                              var9 = var6;
                              var10 = var5;
                              var11 = var4;
                              var12 = var3;
                              var24 = var19;
                              var13 = var2;
                              var1 = var7;
                              var14 = var23;
                              var15 = var22;
                              var16 = var21;
                              var25 = var18;
                              var17 = var20;
                              if (var28 != R.styleable.background_bl_unFocused_gradient_centerX) {
                                 break label1439;
                              }

                              var1 = this.typedArray.getFloat(var28, -1.0F);
                           }

                           var8 = var1;
                           var1 = var7;
                           var14 = var23;
                           var15 = var22;
                           var16 = var21;
                           var17 = var20;
                           break label1440;
                        }

                        var14 = this.gradientState;
                        if (var14 == -1) {
                           var17 = this.typedArray.getInteger(var28, 0);
                           var9 = var6;
                           var10 = var5;
                           var11 = var4;
                           var12 = var3;
                           var24 = var19;
                           var13 = var2;
                           var1 = var7;
                           var14 = var23;
                           var15 = var22;
                           var16 = var21;
                           var25 = var18;
                        } else if (var14 == 16842911 && var28 == R.styleable.background_bl_checkable_gradient_angle) {
                           var17 = this.typedArray.getInteger(var28, 0);
                           var9 = var6;
                           var10 = var5;
                           var11 = var4;
                           var12 = var3;
                           var24 = var19;
                           var13 = var2;
                           var1 = var7;
                           var14 = var23;
                           var15 = var22;
                           var16 = var21;
                           var25 = var18;
                        } else if (this.gradientState == -16842911 && var28 == R.styleable.background_bl_unCheckable_gradient_angle) {
                           var17 = this.typedArray.getInteger(var28, 0);
                           var9 = var6;
                           var10 = var5;
                           var11 = var4;
                           var12 = var3;
                           var24 = var19;
                           var13 = var2;
                           var1 = var7;
                           var14 = var23;
                           var15 = var22;
                           var16 = var21;
                           var25 = var18;
                        } else if (this.gradientState == 16842912 && var28 == R.styleable.background_bl_checked_gradient_angle) {
                           var17 = this.typedArray.getInteger(var28, 0);
                           var9 = var6;
                           var10 = var5;
                           var11 = var4;
                           var12 = var3;
                           var24 = var19;
                           var13 = var2;
                           var1 = var7;
                           var14 = var23;
                           var15 = var22;
                           var16 = var21;
                           var25 = var18;
                        } else if (this.gradientState == -16842912 && var28 == R.styleable.background_bl_unChecked_gradient_angle) {
                           var17 = this.typedArray.getInteger(var28, 0);
                           var9 = var6;
                           var10 = var5;
                           var11 = var4;
                           var12 = var3;
                           var24 = var19;
                           var13 = var2;
                           var1 = var7;
                           var14 = var23;
                           var15 = var22;
                           var16 = var21;
                           var25 = var18;
                        } else if (this.gradientState == 16842910 && var28 == R.styleable.background_bl_enabled_gradient_angle) {
                           var17 = this.typedArray.getInteger(var28, 0);
                           var9 = var6;
                           var10 = var5;
                           var11 = var4;
                           var12 = var3;
                           var24 = var19;
                           var13 = var2;
                           var1 = var7;
                           var14 = var23;
                           var15 = var22;
                           var16 = var21;
                           var25 = var18;
                        } else if (this.gradientState == -16842910 && var28 == R.styleable.background_bl_unEnabled_gradient_angle) {
                           var17 = this.typedArray.getInteger(var28, 0);
                           var9 = var6;
                           var10 = var5;
                           var11 = var4;
                           var12 = var3;
                           var24 = var19;
                           var13 = var2;
                           var1 = var7;
                           var14 = var23;
                           var15 = var22;
                           var16 = var21;
                           var25 = var18;
                        } else if (this.gradientState == 16842913 && var28 == R.styleable.background_bl_selected_gradient_angle) {
                           var17 = this.typedArray.getInteger(var28, 0);
                           var9 = var6;
                           var10 = var5;
                           var11 = var4;
                           var12 = var3;
                           var24 = var19;
                           var13 = var2;
                           var1 = var7;
                           var14 = var23;
                           var15 = var22;
                           var16 = var21;
                           var25 = var18;
                        } else if (this.gradientState == -16842913 && var28 == R.styleable.background_bl_unSelected_gradient_angle) {
                           var17 = this.typedArray.getInteger(var28, 0);
                           var9 = var6;
                           var10 = var5;
                           var11 = var4;
                           var12 = var3;
                           var24 = var19;
                           var13 = var2;
                           var1 = var7;
                           var14 = var23;
                           var15 = var22;
                           var16 = var21;
                           var25 = var18;
                        } else if (this.gradientState == 16842919 && var28 == R.styleable.background_bl_pressed_gradient_angle) {
                           var17 = this.typedArray.getInteger(var28, 0);
                           var9 = var6;
                           var10 = var5;
                           var11 = var4;
                           var12 = var3;
                           var24 = var19;
                           var13 = var2;
                           var1 = var7;
                           var14 = var23;
                           var15 = var22;
                           var16 = var21;
                           var25 = var18;
                        } else if (this.gradientState == -16842919 && var28 == R.styleable.background_bl_unPressed_gradient_angle) {
                           var17 = this.typedArray.getInteger(var28, 0);
                           var9 = var6;
                           var10 = var5;
                           var11 = var4;
                           var12 = var3;
                           var24 = var19;
                           var13 = var2;
                           var1 = var7;
                           var14 = var23;
                           var15 = var22;
                           var16 = var21;
                           var25 = var18;
                        } else if (this.gradientState == 16842908 && var28 == R.styleable.background_bl_focused_gradient_angle) {
                           var17 = this.typedArray.getInteger(var28, 0);
                           var9 = var6;
                           var10 = var5;
                           var11 = var4;
                           var12 = var3;
                           var24 = var19;
                           var13 = var2;
                           var1 = var7;
                           var14 = var23;
                           var15 = var22;
                           var16 = var21;
                           var25 = var18;
                        } else {
                           var9 = var6;
                           var10 = var5;
                           var11 = var4;
                           var12 = var3;
                           var24 = var19;
                           var13 = var2;
                           var1 = var7;
                           var14 = var23;
                           var15 = var22;
                           var16 = var21;
                           var25 = var18;
                           var17 = var20;
                           if (this.gradientState == -16842908) {
                              var9 = var6;
                              var10 = var5;
                              var11 = var4;
                              var12 = var3;
                              var24 = var19;
                              var13 = var2;
                              var1 = var7;
                              var14 = var23;
                              var15 = var22;
                              var16 = var21;
                              var25 = var18;
                              var17 = var20;
                              if (var28 == R.styleable.background_bl_unFocused_gradient_angle) {
                                 var17 = this.typedArray.getInteger(var28, 0);
                                 var25 = var18;
                                 var16 = var21;
                                 var15 = var22;
                                 var14 = var23;
                                 var1 = var7;
                                 var13 = var2;
                                 var24 = var19;
                                 var12 = var3;
                                 var11 = var4;
                                 var10 = var5;
                                 var9 = var6;
                              }
                           }
                        }
                        break label1439;
                     }

                     var29[6] = this.typedArray.getDimension(var28, 0.0F);
                     var29[7] = this.typedArray.getDimension(var28, 0.0F);
                  }
               }

               var9 = var6;
               var10 = var5;
               var11 = var4;
               var12 = var3;
               var24 = var19;
               var13 = var2;
               var1 = var7;
               var14 = var23;
               var15 = var22;
               var16 = var21;
               var25 = var18;
               var17 = var20;
            }

            var18 = var25;
            var2 = var13;
            var19 = var24;
            var3 = var12;
            var4 = var11;
            var5 = var10;
            var6 = var9;
         }

         ++var27;
         var7 = var1;
         var23 = var14;
         var22 = var15;
         var21 = var16;
      }

      if (this.hasSetRadius(var29)) {
         var30.setCornerRadii(var29);
      }

      if (this.typedArray.hasValue(R.styleable.background_bl_size_width) && this.typedArray.hasValue(R.styleable.background_bl_size_height)) {
         var30.setSize((int)var6, (int)var5);
      }

      ArrayList var34;
      Iterator var44;
      if (VERSION.SDK_INT >= 21) {
         var34 = new ArrayList();
         ArrayList var32 = new ArrayList();
         if (this.typedArray.hasValue(R.styleable.background_bl_pressed_solid_color)) {
            var34.add(16842919);
            var32.add(this.typedArray.getColor(R.styleable.background_bl_pressed_solid_color, 0));
         }

         if (this.typedArray.hasValue(R.styleable.background_bl_unPressed_solid_color)) {
            var34.add(-16842919);
            var32.add(this.typedArray.getColor(R.styleable.background_bl_unPressed_solid_color, 0));
         }

         if (this.typedArray.hasValue(R.styleable.background_bl_checkable_solid_color)) {
            var34.add(16842911);
            var32.add(this.typedArray.getColor(R.styleable.background_bl_checkable_solid_color, 0));
         }

         if (this.typedArray.hasValue(R.styleable.background_bl_unCheckable_solid_color)) {
            var34.add(-16842911);
            var32.add(this.typedArray.getColor(R.styleable.background_bl_unCheckable_solid_color, 0));
         }

         if (this.typedArray.hasValue(R.styleable.background_bl_checked_solid_color)) {
            var34.add(16842912);
            var32.add(this.typedArray.getColor(R.styleable.background_bl_checked_solid_color, 0));
         }

         if (this.typedArray.hasValue(R.styleable.background_bl_unChecked_solid_color)) {
            var34.add(-16842912);
            var32.add(this.typedArray.getColor(R.styleable.background_bl_unChecked_solid_color, 0));
         }

         if (this.typedArray.hasValue(R.styleable.background_bl_enabled_solid_color)) {
            var34.add(16842910);
            var32.add(this.typedArray.getColor(R.styleable.background_bl_enabled_solid_color, 0));
         }

         if (this.typedArray.hasValue(R.styleable.background_bl_unEnabled_solid_color)) {
            var34.add(-16842910);
            var32.add(this.typedArray.getColor(R.styleable.background_bl_unEnabled_solid_color, 0));
         }

         if (this.typedArray.hasValue(R.styleable.background_bl_selected_solid_color)) {
            var34.add(16842913);
            var32.add(this.typedArray.getColor(R.styleable.background_bl_selected_solid_color, 0));
         }

         if (this.typedArray.hasValue(R.styleable.background_bl_unSelected_solid_color)) {
            var34.add(-16842913);
            var32.add(this.typedArray.getColor(R.styleable.background_bl_unSelected_solid_color, 0));
         }

         if (this.typedArray.hasValue(R.styleable.background_bl_focused_solid_color)) {
            var34.add(16842908);
            var32.add(this.typedArray.getColor(R.styleable.background_bl_focused_solid_color, 0));
         }

         if (this.typedArray.hasValue(R.styleable.background_bl_unFocused_solid_color)) {
            var34.add(-16842908);
            var32.add(this.typedArray.getColor(R.styleable.background_bl_unFocused_solid_color, 0));
         }

         if (var34.size() > 0) {
            var15 = var34.size();
            var14 = var15;
            if (this.typedArray.hasValue(R.styleable.background_bl_solid_color)) {
               var14 = var15 + 1;
            }

            int[][] var37 = new int[var14][];
            int[] var33 = new int[var14];
            var44 = var34.iterator();

            for(var14 = 0; var44.hasNext(); ++var14) {
               var37[var14] = new int[]{(Integer)var44.next()};
               var33[var14] = (Integer)var32.get(var14);
            }

            if (this.typedArray.hasValue(R.styleable.background_bl_solid_color)) {
               var37[var14] = new int[0];
               var33[var14] = var26;
            }

            var30.setColor(new ColorStateList(var37, var33));
         } else if (this.typedArray.hasValue(R.styleable.background_bl_solid_color)) {
            var30.setColor(var26);
         }
      } else if (this.typedArray.hasValue(R.styleable.background_bl_solid_color)) {
         var30.setColor(var26);
      }

      if (this.typedArray.hasValue(R.styleable.background_bl_stroke_width)) {
         if (VERSION.SDK_INT >= 21) {
            var34 = new ArrayList();
            ArrayList var38 = new ArrayList();
            if (this.typedArray.hasValue(R.styleable.background_bl_pressed_stroke_color) && this.typedArray.hasValue(R.styleable.background_bl_unPressed_stroke_color)) {
               var34.add(16842919);
               var34.add(-16842919);
               var38.add(this.typedArray.getColor(R.styleable.background_bl_pressed_stroke_color, 0));
               var38.add(this.typedArray.getColor(R.styleable.background_bl_unPressed_stroke_color, 0));
            }

            if (this.typedArray.hasValue(R.styleable.background_bl_checkable_stroke_color) && this.typedArray.hasValue(R.styleable.background_bl_unCheckable_stroke_color)) {
               var34.add(16842911);
               var34.add(-16842911);
               var38.add(this.typedArray.getColor(R.styleable.background_bl_checkable_stroke_color, 0));
               var38.add(this.typedArray.getColor(R.styleable.background_bl_unCheckable_stroke_color, 0));
            }

            if (this.typedArray.hasValue(R.styleable.background_bl_checked_stroke_color) && this.typedArray.hasValue(R.styleable.background_bl_unChecked_stroke_color)) {
               var34.add(16842912);
               var34.add(-16842912);
               var38.add(this.typedArray.getColor(R.styleable.background_bl_checked_stroke_color, 0));
               var38.add(this.typedArray.getColor(R.styleable.background_bl_unChecked_stroke_color, 0));
            }

            if (this.typedArray.hasValue(R.styleable.background_bl_enabled_stroke_color) && this.typedArray.hasValue(R.styleable.background_bl_unEnabled_stroke_color)) {
               var34.add(16842910);
               var34.add(-16842910);
               var38.add(this.typedArray.getColor(R.styleable.background_bl_enabled_stroke_color, 0));
               var38.add(this.typedArray.getColor(R.styleable.background_bl_unEnabled_stroke_color, 0));
            }

            if (this.typedArray.hasValue(R.styleable.background_bl_selected_stroke_color) && this.typedArray.hasValue(R.styleable.background_bl_unSelected_stroke_color)) {
               var34.add(16842913);
               var34.add(-16842913);
               var38.add(this.typedArray.getColor(R.styleable.background_bl_selected_stroke_color, 0));
               var38.add(this.typedArray.getColor(R.styleable.background_bl_unSelected_stroke_color, 0));
            }

            if (this.typedArray.hasValue(R.styleable.background_bl_focused_stroke_color) && this.typedArray.hasValue(R.styleable.background_bl_unFocused_stroke_color)) {
               var34.add(16842908);
               var34.add(-16842908);
               var38.add(this.typedArray.getColor(R.styleable.background_bl_focused_stroke_color, 0));
               var38.add(this.typedArray.getColor(R.styleable.background_bl_unFocused_stroke_color, 0));
            }

            if (var34.size() > 0) {
               int[][] var43 = new int[var34.size()][];
               int[] var42 = new int[var34.size()];
               var44 = var34.iterator();

               for(var14 = 0; var44.hasNext(); ++var14) {
                  var43[var14] = new int[]{(Integer)var44.next()};
                  var42[var14] = (Integer)var38.get(var14);
               }

               ColorStateList var39 = new ColorStateList(var43, var42);
               var30.setStroke((int)var4, var39, var3, var2);
            } else if (this.typedArray.hasValue(R.styleable.background_bl_stroke_color)) {
               var30.setStroke((int)var4, var19, var3, var2);
            }
         } else if (this.typedArray.hasValue(R.styleable.background_bl_stroke_color)) {
            var30.setStroke((int)var4, var19, var3, var2);
         }
      }

      if (this.typedArray.hasValue(R.styleable.background_bl_gradient_centerX) && this.typedArray.hasValue(R.styleable.background_bl_gradient_centerY) || this.typedArray.hasValue(R.styleable.background_bl_checkable_gradient_centerX) && this.typedArray.hasValue(R.styleable.background_bl_unCheckable_gradient_centerY) || this.typedArray.hasValue(R.styleable.background_bl_checked_gradient_centerX) && this.typedArray.hasValue(R.styleable.background_bl_unChecked_gradient_centerY) || this.typedArray.hasValue(R.styleable.background_bl_enabled_gradient_centerX) && this.typedArray.hasValue(R.styleable.background_bl_unEnabled_gradient_centerY) || this.typedArray.hasValue(R.styleable.background_bl_selected_gradient_centerX) && this.typedArray.hasValue(R.styleable.background_bl_unSelected_gradient_centerY) || this.typedArray.hasValue(R.styleable.background_bl_pressed_gradient_centerX) && this.typedArray.hasValue(R.styleable.background_bl_unPressed_gradient_centerY) || this.typedArray.hasValue(R.styleable.background_bl_focused_gradient_centerX) && this.typedArray.hasValue(R.styleable.background_bl_unFocused_gradient_centerY)) {
         var30.setGradientCenter(var8, var7);
      }

      if (this.typedArray.hasValue(R.styleable.background_bl_gradient_startColor) && this.typedArray.hasValue(R.styleable.background_bl_gradient_endColor) || this.typedArray.hasValue(R.styleable.background_bl_checkable_gradient_startColor) && this.typedArray.hasValue(R.styleable.background_bl_unCheckable_gradient_endColor) || this.typedArray.hasValue(R.styleable.background_bl_checked_gradient_startColor) && this.typedArray.hasValue(R.styleable.background_bl_unChecked_gradient_endColor) || this.typedArray.hasValue(R.styleable.background_bl_enabled_gradient_startColor) && this.typedArray.hasValue(R.styleable.background_bl_unEnabled_gradient_endColor) || this.typedArray.hasValue(R.styleable.background_bl_selected_gradient_startColor) && this.typedArray.hasValue(R.styleable.background_bl_unSelected_gradient_endColor) || this.typedArray.hasValue(R.styleable.background_bl_pressed_gradient_startColor) && this.typedArray.hasValue(R.styleable.background_bl_unPressed_gradient_endColor) || this.typedArray.hasValue(R.styleable.background_bl_focused_gradient_startColor) && this.typedArray.hasValue(R.styleable.background_bl_unFocused_gradient_endColor) && VERSION.SDK_INT >= 16) {
         int[] var40;
         if (this.typedArray.hasValue(R.styleable.background_bl_gradient_centerColor)) {
            var40 = new int[]{var22, var23, var21};
         } else {
            var40 = new int[]{var22, var21};
         }

         var30.setColors(var40);
      }

      if (var18 == 0 && VERSION.SDK_INT >= 16 && (this.typedArray.hasValue(R.styleable.background_bl_gradient_angle) || this.typedArray.hasValue(R.styleable.background_bl_checkable_gradient_angle) || this.typedArray.hasValue(R.styleable.background_bl_checked_gradient_angle) || this.typedArray.hasValue(R.styleable.background_bl_enabled_gradient_angle) || this.typedArray.hasValue(R.styleable.background_bl_selected_gradient_angle) || this.typedArray.hasValue(R.styleable.background_bl_pressed_gradient_angle) || this.typedArray.hasValue(R.styleable.background_bl_focused_gradient_angle) || this.typedArray.hasValue(R.styleable.background_bl_unCheckable_gradient_angle) || this.typedArray.hasValue(R.styleable.background_bl_unChecked_gradient_angle) || this.typedArray.hasValue(R.styleable.background_bl_unEnabled_gradient_angle) || this.typedArray.hasValue(R.styleable.background_bl_unSelected_gradient_angle) || this.typedArray.hasValue(R.styleable.background_bl_unPressed_gradient_angle) || this.typedArray.hasValue(R.styleable.background_bl_unFocused_gradient_angle))) {
         var14 = var20 % 360;
         if (var14 % 45 != 0) {
            StringBuilder var46 = new StringBuilder();
            var46.append(this.typedArray.getPositionDescription());
            var46.append("<gradient> tag requires 'angle' attribute to be a multiple of 45");
            throw new XmlPullParserException(var46.toString());
         }

         GradientDrawable.Orientation var41 = Orientation.LEFT_RIGHT;
         if (var14 != 0) {
            if (var14 != 45) {
               if (var14 != 90) {
                  if (var14 != 135) {
                     if (var14 != 180) {
                        if (var14 != 225) {
                           if (var14 != 270) {
                              if (var14 == 315) {
                                 var41 = Orientation.TL_BR;
                              }
                           } else {
                              var41 = Orientation.TOP_BOTTOM;
                           }
                        } else {
                           var41 = Orientation.TR_BL;
                        }
                     } else {
                        var41 = Orientation.RIGHT_LEFT;
                     }
                  } else {
                     var41 = Orientation.BR_TL;
                  }
               } else {
                  var41 = Orientation.BOTTOM_TOP;
               }
            } else {
               var41 = Orientation.BL_TR;
            }
         } else {
            var41 = Orientation.LEFT_RIGHT;
         }

         var30.setOrientation(var41);
      }

      if (this.typedArray.hasValue(R.styleable.background_bl_padding_left) && this.typedArray.hasValue(R.styleable.background_bl_padding_top) && this.typedArray.hasValue(R.styleable.background_bl_padding_right) && this.typedArray.hasValue(R.styleable.background_bl_padding_bottom)) {
         if (VERSION.SDK_INT >= 29) {
            var30.setPadding(var31.left, var31.top, var31.right, var31.bottom);
         } else {
            try {
               Field var45 = var30.getClass().getDeclaredField("mPadding");
               var45.setAccessible(true);
               var45.set(var30, var31);
            } catch (NoSuchFieldException var35) {
               var35.printStackTrace();
            } catch (IllegalAccessException var36) {
               var36.printStackTrace();
            }
         }
      }

      return var30;
   }
}
