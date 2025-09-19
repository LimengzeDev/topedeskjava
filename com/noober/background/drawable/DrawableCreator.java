package com.noober.background.drawable;

import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.drawable.GradientDrawable.Orientation;
import android.os.Build.VERSION;
import android.view.View;
import android.widget.TextView;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;

public class DrawableCreator {
   public static void setDrawable(Drawable var0, View var1, DrawablePosition var2) {
      if (var1 instanceof TextView) {
         if (var0 != null) {
            if (var2 == DrawableCreator.DrawablePosition.Left) {
               var0.setBounds(0, 0, var0.getMinimumWidth(), var0.getMinimumHeight());
               ((TextView)var1).setCompoundDrawables(var0, (Drawable)null, (Drawable)null, (Drawable)null);
            } else if (var2 == DrawableCreator.DrawablePosition.Top) {
               var0.setBounds(0, 0, var0.getMinimumWidth(), var0.getMinimumHeight());
               ((TextView)var1).setCompoundDrawables((Drawable)null, var0, (Drawable)null, (Drawable)null);
            } else if (var2 == DrawableCreator.DrawablePosition.Right) {
               var0.setBounds(0, 0, var0.getMinimumWidth(), var0.getMinimumHeight());
               ((TextView)var1).setCompoundDrawables((Drawable)null, (Drawable)null, var0, (Drawable)null);
            } else if (var2 == DrawableCreator.DrawablePosition.Bottom) {
               var0.setBounds(0, 0, var0.getMinimumWidth(), var0.getMinimumHeight());
               ((TextView)var1).setCompoundDrawables((Drawable)null, (Drawable)null, (Drawable)null, var0);
            } else if (VERSION.SDK_INT >= 16) {
               var1.setBackground(var0);
            } else {
               var1.setBackgroundDrawable(var0);
            }
         } else {
            TextView var4 = (TextView)var1;
            Drawable[] var3 = var4.getCompoundDrawables();
            if (var2 == DrawableCreator.DrawablePosition.Left) {
               var3[0] = null;
            } else if (var2 == DrawableCreator.DrawablePosition.Top) {
               var3[1] = null;
            } else if (var2 == DrawableCreator.DrawablePosition.Right) {
               var3[2] = null;
            } else if (var2 == DrawableCreator.DrawablePosition.Bottom) {
               var3[3] = null;
            }

            var4.setCompoundDrawables(var3[0], var3[1], var3[2], var3[3]);
         }
      } else if (VERSION.SDK_INT >= 16) {
         var1.setBackground(var0);
      } else {
         var1.setBackgroundDrawable(var0);
      }

   }

   public static class Builder {
      private GradientDrawable baseGradientDrawable;
      private StateListDrawable baseStateListDrawable;
      private Drawable checkableDrawable;
      private Integer checkableSolidColor;
      private Integer checkableStrokeColor;
      private Integer checkableTextColor;
      private Drawable checkedDrawable;
      private Integer checkedSolidColor;
      private Integer checkedStrokeColor;
      private Integer checkedTextColor;
      private Float cornersBottomLeftRadius;
      private Float cornersBottomRightRadius;
      private Float cornersRadius;
      private Float cornersTopLeftRadius;
      private Float cornersTopRightRadius;
      private Drawable enabledDrawable;
      private Integer enabledSolidColor;
      private Integer enabledStrokeColor;
      private Integer enabledTextColor;
      private Drawable focusedActivated;
      private Drawable focusedDrawable;
      private Drawable focusedHovered;
      private Integer focusedSolidColor;
      private Integer focusedStrokeColor;
      private Integer focusedTextColor;
      private Gradient gradient;
      private int gradientAngle;
      private Integer gradientCenterColor;
      private Float gradientCenterX;
      private Float gradientCenterY;
      private Integer gradientEndColor;
      private Float gradientRadius;
      private Integer gradientStartColor;
      private boolean hasSelectDrawable;
      private boolean hasSetPadding;
      private Rect padding;
      private Drawable pressedDrawable;
      private Integer pressedSolidColor;
      private Integer pressedStrokeColor;
      private Integer pressedTextColor;
      private Integer rippleColor;
      private boolean rippleEnable;
      private Drawable selectedDrawable;
      private Integer selectedSolidColor;
      private Integer selectedStrokeColor;
      private Integer selectedTextColor;
      private Shape shape;
      private Float sizeHeight;
      private Float sizeWidth;
      private Integer solidColor;
      private Integer strokeColor;
      private float strokeDashGap;
      private float strokeDashWidth;
      private Float strokeWidth;
      private int textColorCount;
      private Drawable unCheckableDrawable;
      private Integer unCheckableSolidColor;
      private Integer unCheckableStrokeColor;
      private Integer unCheckableTextColor;
      private Drawable unCheckedDrawable;
      private Integer unCheckedSolidColor;
      private Integer unCheckedStrokeColor;
      private Integer unCheckedTextColor;
      private Drawable unEnabledDrawable;
      private Integer unEnabledSolidColor;
      private Integer unEnabledStrokeColor;
      private Integer unEnabledTextColor;
      private Drawable unFocusedActivated;
      private Drawable unFocusedDrawable;
      private Drawable unFocusedHovered;
      private Integer unFocusedSolidColor;
      private Integer unFocusedStrokeColor;
      private Integer unFocusedTextColor;
      private Drawable unPressedDrawable;
      private Integer unPressedSolidColor;
      private Integer unPressedStrokeColor;
      private Integer unPressedTextColor;
      private Drawable unSelectedDrawable;
      private Integer unSelectedSolidColor;
      private Integer unSelectedStrokeColor;
      private Integer unSelectedTextColor;
      private boolean useLevel;

      public Builder() {
         this.shape = DrawableCreator.Shape.Rectangle;
         this.gradientAngle = -1;
         this.gradient = DrawableCreator.Gradient.Linear;
         this.useLevel = false;
         this.padding = new Rect();
         this.hasSetPadding = false;
         this.strokeDashWidth = 0.0F;
         this.strokeDashGap = 0.0F;
         this.rippleEnable = false;
         this.hasSelectDrawable = false;
         this.baseGradientDrawable = null;
         this.baseStateListDrawable = null;
      }

      private ColorStateList getColorStateList() {
         int var1 = this.textColorCount;
         int[][] var4 = new int[var1][];
         int[] var5 = new int[var1];
         Integer var6 = this.checkableTextColor;
         int var2;
         if (var6 != null) {
            var4[0] = new int[]{16842911};
            var5[0] = var6;
            var2 = 1;
         } else {
            var2 = 0;
         }

         var6 = this.unCheckableTextColor;
         var1 = var2;
         if (var6 != null) {
            var4[var2] = new int[]{-16842911};
            var5[var2] = var6;
            var1 = var2 + 1;
         }

         var6 = this.checkedTextColor;
         var2 = var1;
         if (var6 != null) {
            var4[var1] = new int[]{16842912};
            var5[var1] = var6;
            var2 = var1 + 1;
         }

         var6 = this.unCheckedTextColor;
         var1 = var2;
         if (var6 != null) {
            var4[var2] = new int[]{-16842912};
            var5[var2] = var6;
            var1 = var2 + 1;
         }

         var6 = this.enabledTextColor;
         int var3 = var1;
         if (var6 != null) {
            var4[var1] = new int[]{16842910};
            var5[var1] = var6;
            var3 = var1 + 1;
         }

         var6 = this.unEnabledTextColor;
         var2 = var3;
         if (var6 != null) {
            var4[var3] = new int[]{-16842910};
            var5[var3] = var6;
            var2 = var3 + 1;
         }

         var6 = this.selectedTextColor;
         var1 = var2;
         if (var6 != null) {
            var4[var2] = new int[]{16842913};
            var5[var2] = var6;
            var1 = var2 + 1;
         }

         var6 = this.unSelectedTextColor;
         var3 = var1;
         if (var6 != null) {
            var4[var1] = new int[]{-16842913};
            var5[var1] = var6;
            var3 = var1 + 1;
         }

         var6 = this.pressedTextColor;
         var2 = var3;
         if (var6 != null) {
            var4[var3] = new int[]{16842919};
            var5[var3] = var6;
            var2 = var3 + 1;
         }

         var6 = this.unPressedTextColor;
         var1 = var2;
         if (var6 != null) {
            var4[var2] = new int[]{-16842919};
            var5[var2] = var6;
            var1 = var2 + 1;
         }

         var6 = this.focusedTextColor;
         var2 = var1;
         if (var6 != null) {
            var4[var1] = new int[]{16842908};
            var5[var1] = var6;
            var2 = var1 + 1;
         }

         var6 = this.unFocusedTextColor;
         if (var6 != null) {
            var4[var2] = new int[]{-16842908};
            var5[var2] = var6;
         }

         return new ColorStateList(var4, var5);
      }

      private GradientDrawable getGradientDrawable() {
         GradientDrawable var2 = this.baseGradientDrawable;
         GradientDrawable var3 = var2;
         if (var2 == null) {
            var3 = new GradientDrawable();
         }

         var3.setShape(this.shape.value);
         Float var9 = this.cornersRadius;
         if (var9 != null) {
            var3.setCornerRadius(var9);
         }

         if (this.cornersBottomLeftRadius != null && this.cornersBottomRightRadius != null) {
            var9 = this.cornersTopLeftRadius;
            if (var9 != null && this.cornersTopRightRadius != null) {
               var3.setCornerRadii(new float[]{var9, this.cornersTopLeftRadius, this.cornersTopRightRadius, this.cornersTopRightRadius, this.cornersBottomRightRadius, this.cornersBottomRightRadius, this.cornersBottomLeftRadius, this.cornersBottomLeftRadius});
            }
         }

         int var1;
         if (this.gradient == DrawableCreator.Gradient.Linear) {
            var1 = this.gradientAngle;
            if (var1 != -1) {
               var1 %= 360;
               this.gradientAngle = var1;
               if (var1 % 45 == 0) {
                  GradientDrawable.Orientation var10 = Orientation.LEFT_RIGHT;
                  var1 = this.gradientAngle;
                  if (var1 != 0) {
                     if (var1 != 45) {
                        if (var1 != 90) {
                           if (var1 != 135) {
                              if (var1 != 180) {
                                 if (var1 != 225) {
                                    if (var1 != 270) {
                                       if (var1 == 315) {
                                          var10 = Orientation.TL_BR;
                                       }
                                    } else {
                                       var10 = Orientation.TOP_BOTTOM;
                                    }
                                 } else {
                                    var10 = Orientation.TR_BL;
                                 }
                              } else {
                                 var10 = Orientation.RIGHT_LEFT;
                              }
                           } else {
                              var10 = Orientation.BR_TL;
                           }
                        } else {
                           var10 = Orientation.BOTTOM_TOP;
                        }
                     } else {
                        var10 = Orientation.BL_TR;
                     }
                  } else {
                     var10 = Orientation.LEFT_RIGHT;
                  }

                  if (VERSION.SDK_INT >= 16) {
                     var3.setOrientation(var10);
                  }
               }
            }
         }

         var9 = this.gradientCenterX;
         if (var9 != null && this.gradientCenterY != null) {
            var3.setGradientCenter(var9, this.gradientCenterY);
         }

         Integer var4 = this.gradientStartColor;
         if (var4 != null && this.gradientEndColor != null) {
            int[] var15;
            if (this.gradientCenterColor != null) {
               var15 = new int[]{var4, this.gradientCenterColor, this.gradientEndColor};
            } else {
               var15 = new int[]{var4, this.gradientEndColor};
            }

            if (VERSION.SDK_INT >= 16) {
               var3.setColors(var15);
            }
         }

         var9 = this.gradientRadius;
         if (var9 != null) {
            var3.setGradientRadius(var9);
         }

         var3.setGradientType(this.gradient.value);
         var3.setUseLevel(this.useLevel);
         if (this.hasSetPadding) {
            if (VERSION.SDK_INT >= 29) {
               var3.setPadding(this.padding.left, this.padding.top, this.padding.right, this.padding.bottom);
            } else {
               try {
                  Field var16 = var3.getClass().getDeclaredField("mPadding");
                  var16.setAccessible(true);
                  var16.set(var3, this.padding);
               } catch (NoSuchFieldException var7) {
                  var7.printStackTrace();
               } catch (IllegalAccessException var8) {
                  var8.printStackTrace();
               }
            }
         }

         var9 = this.sizeWidth;
         if (var9 != null && this.sizeHeight != null) {
            var3.setSize(var9.intValue(), this.sizeHeight.intValue());
         }

         var9 = this.strokeWidth;
         ArrayList var6;
         Iterator var14;
         int[][] var17;
         if (var9 != null && var9 > 0.0F) {
            if (VERSION.SDK_INT >= 21) {
               var6 = new ArrayList();
               ArrayList var11 = new ArrayList();
               if (this.pressedStrokeColor != null && this.unPressedStrokeColor != null) {
                  var6.add(16842919);
                  var6.add(-16842919);
                  var11.add(this.pressedStrokeColor);
                  var11.add(this.unPressedStrokeColor);
               }

               if (this.checkableStrokeColor != null && this.unCheckableStrokeColor != null) {
                  var6.add(16842911);
                  var6.add(-16842911);
                  var11.add(this.checkableStrokeColor);
                  var11.add(this.unCheckableStrokeColor);
               }

               if (this.checkedStrokeColor != null && this.unCheckedStrokeColor != null) {
                  var6.add(16842912);
                  var6.add(-16842912);
                  var11.add(this.checkedStrokeColor);
                  var11.add(this.unCheckedStrokeColor);
               }

               if (this.enabledStrokeColor != null && this.unEnabledStrokeColor != null) {
                  var6.add(16842910);
                  var6.add(-16842910);
                  var11.add(this.enabledStrokeColor);
                  var11.add(this.unEnabledStrokeColor);
               }

               if (this.selectedStrokeColor != null && this.unSelectedStrokeColor != null) {
                  var6.add(16842913);
                  var6.add(-16842913);
                  var11.add(this.selectedStrokeColor);
                  var11.add(this.unSelectedStrokeColor);
               }

               if (this.focusedStrokeColor != null && this.unFocusedStrokeColor != null) {
                  var6.add(16842908);
                  var6.add(-16842908);
                  var11.add(this.focusedStrokeColor);
                  var11.add(this.unFocusedStrokeColor);
               }

               if (var6.size() > 0) {
                  var17 = new int[var6.size()][];
                  int[] var5 = new int[var6.size()];
                  var14 = var6.iterator();

                  for(var1 = 0; var14.hasNext(); ++var1) {
                     var17[var1] = new int[]{(Integer)var14.next()};
                     var5[var1] = (Integer)var11.get(var1);
                  }

                  ColorStateList var18 = new ColorStateList(var17, var5);
                  var3.setStroke(this.strokeWidth.intValue(), var18, this.strokeDashWidth, this.strokeDashGap);
               } else if (this.strokeColor != null) {
                  var3.setStroke(this.strokeWidth.intValue(), this.strokeColor, this.strokeDashWidth, this.strokeDashGap);
               }
            } else if (this.strokeColor != null) {
               var3.setStroke(this.strokeWidth.intValue(), this.strokeColor, this.strokeDashWidth, this.strokeDashGap);
            }
         }

         Integer var19;
         if (VERSION.SDK_INT >= 21) {
            var6 = new ArrayList();
            ArrayList var13 = new ArrayList();
            if (this.pressedSolidColor != null && this.unPressedSolidColor != null) {
               var6.add(16842919);
               var6.add(-16842919);
               var13.add(this.pressedSolidColor);
               var13.add(this.unPressedSolidColor);
            }

            if (this.checkableSolidColor != null && this.unCheckableSolidColor != null) {
               var6.add(16842911);
               var6.add(-16842911);
               var13.add(this.checkableSolidColor);
               var13.add(this.unCheckableSolidColor);
            }

            if (this.checkedSolidColor != null && this.unCheckedSolidColor != null) {
               var6.add(16842912);
               var6.add(-16842912);
               var13.add(this.checkedSolidColor);
               var13.add(this.unCheckedSolidColor);
            }

            if (this.enabledSolidColor != null && this.unEnabledSolidColor != null) {
               var6.add(16842910);
               var6.add(-16842910);
               var13.add(this.enabledSolidColor);
               var13.add(this.unEnabledSolidColor);
            }

            if (this.selectedSolidColor != null && this.unSelectedSolidColor != null) {
               var6.add(16842913);
               var6.add(-16842913);
               var13.add(this.selectedSolidColor);
               var13.add(this.unSelectedSolidColor);
            }

            if (this.focusedSolidColor != null && this.unFocusedSolidColor != null) {
               var6.add(16842908);
               var6.add(-16842908);
               var13.add(this.focusedSolidColor);
               var13.add(this.unFocusedSolidColor);
            }

            if (var6.size() > 0) {
               var17 = new int[var6.size()][];
               int[] var12 = new int[var6.size()];
               var14 = var6.iterator();

               for(var1 = 0; var14.hasNext(); ++var1) {
                  var17[var1] = new int[]{(Integer)var14.next()};
                  var12[var1] = (Integer)var13.get(var1);
               }

               var3.setColor(new ColorStateList(var17, var12));
            } else {
               var19 = this.solidColor;
               if (var19 != null) {
                  var3.setColor(var19);
               }
            }
         } else {
            var19 = this.solidColor;
            if (var19 != null) {
               var3.setColor(var19);
            }
         }

         return var3;
      }

      private StateListDrawable getStateListDrawable() {
         StateListDrawable var1 = this.baseStateListDrawable;
         StateListDrawable var2 = var1;
         Drawable var3;
         if (this.checkableDrawable != null) {
            var2 = this.getStateListDrawable(var1);
            var3 = this.checkableDrawable;
            var2.addState(new int[]{16842911}, var3);
         }

         var1 = var2;
         Drawable var4;
         if (this.unCheckableDrawable != null) {
            var1 = this.getStateListDrawable(var2);
            var4 = this.unCheckableDrawable;
            var1.addState(new int[]{-16842911}, var4);
         }

         var2 = var1;
         if (this.checkedDrawable != null) {
            var2 = this.getStateListDrawable(var1);
            var3 = this.checkedDrawable;
            var2.addState(new int[]{16842912}, var3);
         }

         var1 = var2;
         if (this.unCheckedDrawable != null) {
            var1 = this.getStateListDrawable(var2);
            var4 = this.unCheckedDrawable;
            var1.addState(new int[]{-16842912}, var4);
         }

         var2 = var1;
         if (this.enabledDrawable != null) {
            var2 = this.getStateListDrawable(var1);
            var3 = this.enabledDrawable;
            var2.addState(new int[]{16842910}, var3);
         }

         var1 = var2;
         if (this.unEnabledDrawable != null) {
            var1 = this.getStateListDrawable(var2);
            var4 = this.unEnabledDrawable;
            var1.addState(new int[]{-16842910}, var4);
         }

         var2 = var1;
         if (this.selectedDrawable != null) {
            var2 = this.getStateListDrawable(var1);
            var3 = this.selectedDrawable;
            var2.addState(new int[]{16842913}, var3);
         }

         var1 = var2;
         if (this.unSelectedDrawable != null) {
            var1 = this.getStateListDrawable(var2);
            var4 = this.unSelectedDrawable;
            var1.addState(new int[]{-16842913}, var4);
         }

         var2 = var1;
         if (this.pressedDrawable != null) {
            var2 = this.getStateListDrawable(var1);
            var3 = this.pressedDrawable;
            var2.addState(new int[]{16842919}, var3);
         }

         var1 = var2;
         if (this.unPressedDrawable != null) {
            var1 = this.getStateListDrawable(var2);
            var4 = this.unPressedDrawable;
            var1.addState(new int[]{-16842919}, var4);
         }

         var2 = var1;
         if (this.focusedDrawable != null) {
            var2 = this.getStateListDrawable(var1);
            var3 = this.focusedDrawable;
            var2.addState(new int[]{16842908}, var3);
         }

         var1 = var2;
         if (this.unFocusedDrawable != null) {
            var1 = this.getStateListDrawable(var2);
            var4 = this.unFocusedDrawable;
            var1.addState(new int[]{-16842908}, var4);
         }

         var2 = var1;
         if (this.focusedHovered != null) {
            var2 = this.getStateListDrawable(var1);
            var3 = this.focusedHovered;
            var2.addState(new int[]{16843623}, var3);
         }

         var1 = var2;
         if (this.unFocusedHovered != null) {
            var1 = this.getStateListDrawable(var2);
            var4 = this.unFocusedHovered;
            var1.addState(new int[]{-16843623}, var4);
         }

         var2 = var1;
         if (this.focusedActivated != null) {
            var2 = this.getStateListDrawable(var1);
            var3 = this.focusedActivated;
            var2.addState(new int[]{16843518}, var3);
         }

         var1 = var2;
         if (this.unFocusedActivated != null) {
            var1 = this.getStateListDrawable(var2);
            var4 = this.unFocusedActivated;
            var1.addState(new int[]{-16843518}, var4);
         }

         return var1;
      }

      public Drawable build() {
         boolean var1 = this.hasSelectDrawable;
         Object var2 = null;
         StateListDrawable var3;
         if (var1) {
            var3 = this.getStateListDrawable();
         } else {
            var2 = this.getGradientDrawable();
            var3 = null;
         }

         if (this.rippleEnable && this.rippleColor != null) {
            if (VERSION.SDK_INT >= 21) {
               if (var3 != null) {
                  var2 = var3;
               }

               return new RippleDrawable(ColorStateList.valueOf(this.rippleColor), (Drawable)var2, (Drawable)var2);
            } else {
               var3 = new StateListDrawable();
               GradientDrawable var5 = this.getGradientDrawable();
               var5.setColor(this.rippleColor);
               var3.addState(new int[]{-16842919}, (Drawable)var2);
               var3.addState(new int[]{16842919}, var5);
               return var3;
            }
         } else {
            Object var4 = var2;
            if (var2 == null) {
               var4 = var3;
            }

            return (Drawable)var4;
         }
      }

      public ColorStateList buildTextColor() {
         return this.textColorCount > 0 ? this.getColorStateList() : null;
      }

      StateListDrawable getStateListDrawable(StateListDrawable var1) {
         StateListDrawable var2 = var1;
         if (var1 == null) {
            var2 = new StateListDrawable();
         }

         return var2;
      }

      public Builder setBaseGradientDrawable(GradientDrawable var1) {
         this.baseGradientDrawable = var1;
         return this;
      }

      public Builder setBaseStateListDrawable(StateListDrawable var1) {
         this.baseStateListDrawable = var1;
         return this;
      }

      public Builder setCheckableDrawable(Drawable var1) {
         this.hasSelectDrawable = true;
         this.checkableDrawable = var1;
         return this;
      }

      public Builder setCheckableSolidColor(int var1, int var2) {
         this.checkableSolidColor = var1;
         this.unCheckableSolidColor = var2;
         return this;
      }

      public Builder setCheckableStrokeColor(int var1, int var2) {
         this.checkableStrokeColor = var1;
         this.unCheckableStrokeColor = var2;
         return this;
      }

      public Builder setCheckableTextColor(int var1) {
         this.checkableTextColor = var1;
         ++this.textColorCount;
         return this;
      }

      public Builder setCheckedDrawable(Drawable var1) {
         this.hasSelectDrawable = true;
         this.checkedDrawable = var1;
         return this;
      }

      public Builder setCheckedSolidColor(int var1, int var2) {
         this.checkedSolidColor = var1;
         this.unCheckedSolidColor = var2;
         return this;
      }

      public Builder setCheckedStrokeColor(int var1, int var2) {
         this.checkedStrokeColor = var1;
         this.unCheckedStrokeColor = var2;
         return this;
      }

      public Builder setCheckedTextColor(int var1) {
         this.checkedTextColor = var1;
         ++this.textColorCount;
         return this;
      }

      public Builder setCornersRadius(float var1) {
         this.cornersRadius = var1;
         return this;
      }

      public Builder setCornersRadius(float var1, float var2, float var3, float var4) {
         this.cornersBottomLeftRadius = var1;
         this.cornersBottomRightRadius = var2;
         this.cornersTopLeftRadius = var3;
         this.cornersTopRightRadius = var4;
         return this;
      }

      public Builder setEnabledDrawable(Drawable var1) {
         this.hasSelectDrawable = true;
         this.enabledDrawable = var1;
         return this;
      }

      public Builder setEnabledSolidColor(int var1, int var2) {
         this.enabledSolidColor = var1;
         this.unEnabledSolidColor = var2;
         return this;
      }

      public Builder setEnabledStrokeColor(int var1, int var2) {
         this.enabledStrokeColor = var1;
         this.unEnabledStrokeColor = var2;
         return this;
      }

      public Builder setEnabledTextColor(int var1) {
         this.enabledTextColor = var1;
         ++this.textColorCount;
         return this;
      }

      public Builder setFocusedActivated(Drawable var1) {
         this.hasSelectDrawable = true;
         this.focusedActivated = var1;
         return this;
      }

      public Builder setFocusedDrawable(Drawable var1) {
         this.hasSelectDrawable = true;
         this.focusedDrawable = var1;
         return this;
      }

      public Builder setFocusedHovered(Drawable var1) {
         this.hasSelectDrawable = true;
         this.focusedHovered = var1;
         return this;
      }

      public Builder setFocusedSolidColor(int var1, int var2) {
         this.focusedSolidColor = var1;
         this.unFocusedSolidColor = var2;
         return this;
      }

      public Builder setFocusedStrokeColor(int var1, int var2) {
         this.focusedStrokeColor = var1;
         this.unFocusedStrokeColor = var2;
         return this;
      }

      public Builder setFocusedTextColor(int var1) {
         this.focusedTextColor = var1;
         ++this.textColorCount;
         return this;
      }

      public Builder setGradient(Gradient var1) {
         this.gradient = var1;
         return this;
      }

      public Builder setGradientAngle(int var1) {
         this.gradientAngle = var1;
         return this;
      }

      public Builder setGradientCenterXY(float var1, float var2) {
         this.gradientCenterX = var1;
         this.gradientCenterY = var2;
         return this;
      }

      public Builder setGradientColor(int var1, int var2) {
         this.gradientStartColor = var1;
         this.gradientEndColor = var2;
         return this;
      }

      public Builder setGradientColor(int var1, int var2, int var3) {
         this.gradientStartColor = var1;
         this.gradientCenterColor = var2;
         this.gradientEndColor = var3;
         return this;
      }

      public Builder setGradientRadius(float var1) {
         this.gradientRadius = var1;
         return this;
      }

      public Builder setPadding(float var1, float var2, float var3, float var4) {
         this.hasSetPadding = true;
         this.padding.left = (int)var1;
         this.padding.top = (int)var2;
         this.padding.right = (int)var3;
         this.padding.bottom = (int)var4;
         return this;
      }

      public Builder setPressedDrawable(Drawable var1) {
         this.hasSelectDrawable = true;
         this.pressedDrawable = var1;
         return this;
      }

      public Builder setPressedSolidColor(int var1, int var2) {
         this.pressedSolidColor = var1;
         this.unPressedSolidColor = var2;
         return this;
      }

      public Builder setPressedStrokeColor(int var1, int var2) {
         this.pressedStrokeColor = var1;
         this.unPressedStrokeColor = var2;
         return this;
      }

      public Builder setPressedTextColor(int var1) {
         this.pressedTextColor = var1;
         ++this.textColorCount;
         return this;
      }

      public Builder setRipple(boolean var1, int var2) {
         this.rippleEnable = var1;
         this.rippleColor = var2;
         return this;
      }

      public Builder setSelectedDrawable(Drawable var1) {
         this.hasSelectDrawable = true;
         this.selectedDrawable = var1;
         return this;
      }

      public Builder setSelectedSolidColor(int var1, int var2) {
         this.selectedSolidColor = var1;
         this.unSelectedSolidColor = var2;
         return this;
      }

      public Builder setSelectedStrokeColor(int var1, int var2) {
         this.selectedStrokeColor = var1;
         this.unSelectedStrokeColor = var2;
         return this;
      }

      public Builder setSelectedTextColor(int var1) {
         this.selectedTextColor = var1;
         ++this.textColorCount;
         return this;
      }

      public Builder setShape(Shape var1) {
         this.shape = var1;
         return this;
      }

      public Builder setSizeHeight(float var1) {
         this.sizeHeight = var1;
         return this;
      }

      public Builder setSizeWidth(float var1) {
         this.sizeWidth = var1;
         return this;
      }

      public Builder setSolidColor(int var1) {
         this.solidColor = var1;
         return this;
      }

      public Builder setStrokeColor(int var1) {
         this.strokeColor = var1;
         return this;
      }

      public Builder setStrokeDashGap(float var1) {
         this.strokeDashGap = var1;
         return this;
      }

      public Builder setStrokeDashWidth(float var1) {
         this.strokeDashWidth = var1;
         return this;
      }

      public Builder setStrokeWidth(float var1) {
         this.strokeWidth = var1;
         return this;
      }

      public Builder setUnCheckableDrawable(Drawable var1) {
         this.hasSelectDrawable = true;
         this.unCheckableDrawable = var1;
         return this;
      }

      public Builder setUnCheckableTextColor(int var1) {
         this.unCheckableTextColor = var1;
         ++this.textColorCount;
         return this;
      }

      public Builder setUnCheckedDrawable(Drawable var1) {
         this.hasSelectDrawable = true;
         this.unCheckedDrawable = var1;
         return this;
      }

      public Builder setUnCheckedTextColor(int var1) {
         this.unCheckedTextColor = var1;
         ++this.textColorCount;
         return this;
      }

      public Builder setUnEnabledDrawable(Drawable var1) {
         this.hasSelectDrawable = true;
         this.unEnabledDrawable = var1;
         return this;
      }

      public Builder setUnEnabledTextColor(int var1) {
         this.unEnabledTextColor = var1;
         ++this.textColorCount;
         return this;
      }

      public Builder setUnFocusedActivated(Drawable var1) {
         this.hasSelectDrawable = true;
         this.unFocusedActivated = var1;
         return this;
      }

      public Builder setUnFocusedDrawable(Drawable var1) {
         this.hasSelectDrawable = true;
         this.hasSelectDrawable = true;
         this.unFocusedDrawable = var1;
         return this;
      }

      public Builder setUnFocusedHovered(Drawable var1) {
         this.hasSelectDrawable = true;
         this.unFocusedHovered = var1;
         return this;
      }

      public Builder setUnFocusedTextColor(int var1) {
         this.unFocusedTextColor = var1;
         ++this.textColorCount;
         return this;
      }

      public Builder setUnPressedDrawable(Drawable var1) {
         this.hasSelectDrawable = true;
         this.unPressedDrawable = var1;
         return this;
      }

      public Builder setUnPressedTextColor(int var1) {
         this.unPressedTextColor = var1;
         ++this.textColorCount;
         return this;
      }

      public Builder setUnSelectedDrawable(Drawable var1) {
         this.hasSelectDrawable = true;
         this.unSelectedDrawable = var1;
         return this;
      }

      public Builder setUnSelectedTextColor(int var1) {
         this.unSelectedTextColor = var1;
         ++this.textColorCount;
         return this;
      }

      public Builder setUseLevel(boolean var1) {
         this.useLevel = var1;
         return this;
      }
   }

   public static enum DrawablePosition {
      private static final DrawablePosition[] $VALUES;
      Bottom,
      Left,
      Right,
      Top;

      static {
         DrawablePosition var3 = new DrawablePosition("Left", 0);
         Left = var3;
         DrawablePosition var0 = new DrawablePosition("Right", 1);
         Right = var0;
         DrawablePosition var2 = new DrawablePosition("Top", 2);
         Top = var2;
         DrawablePosition var1 = new DrawablePosition("Bottom", 3);
         Bottom = var1;
         $VALUES = new DrawablePosition[]{var3, var0, var2, var1};
      }
   }

   public static enum Gradient {
      private static final Gradient[] $VALUES;
      Linear,
      Radial,
      Sweep;

      int value;

      static {
         Gradient var1 = new Gradient("Linear", 0, 0);
         Linear = var1;
         Gradient var0 = new Gradient("Radial", 1, 1);
         Radial = var0;
         Gradient var2 = new Gradient("Sweep", 2, 2);
         Sweep = var2;
         $VALUES = new Gradient[]{var1, var0, var2};
      }

      private Gradient(int var3) {
         this.value = var3;
      }
   }

   public static enum Shape {
      private static final Shape[] $VALUES;
      Line,
      Oval,
      Rectangle,
      Ring;

      int value;

      static {
         Shape var1 = new Shape("Rectangle", 0, 0);
         Rectangle = var1;
         Shape var0 = new Shape("Oval", 1, 1);
         Oval = var0;
         Shape var2 = new Shape("Line", 2, 2);
         Line = var2;
         Shape var3 = new Shape("Ring", 3, 3);
         Ring = var3;
         $VALUES = new Shape[]{var1, var0, var2, var3};
      }

      private Shape(int var3) {
         this.value = var3;
      }
   }
}
