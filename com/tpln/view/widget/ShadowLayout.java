package com.tpln.view.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Bitmap.Config;
import android.graphics.Paint.Style;
import android.graphics.Path.Direction;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.tpln.view.R;

public class ShadowLayout extends FrameLayout {
   private int bottomPadding;
   private boolean bottomShow;
   private int clickAbleFalseColor;
   private Drawable clickAbleFalseDrawable;
   private View firstView;
   private boolean isClickable;
   private boolean isShowShadow;
   private boolean isSym;
   private Drawable layoutBackground;
   private Drawable layoutBackground_true;
   private int leftPadding;
   private boolean leftShow;
   private int mBackGroundColor;
   private int mBackGroundColor_true;
   private float mCornerRadius;
   private float mCornerRadius_leftBottom;
   private float mCornerRadius_leftTop;
   private float mCornerRadius_rightBottom;
   private float mCornerRadius_rightTop;
   private float mDx;
   private float mDy;
   private int mShadowColor;
   private float mShadowLimit;
   private Paint paint;
   private Paint paint_stroke;
   private RectF rectf;
   private int rightPadding;
   private boolean rightShow;
   private int selectorType;
   private Paint shadowPaint;
   private int stroke_color;
   private int stroke_color_true;
   private float stroke_with;
   private int topPadding;
   private boolean topShow;

   public ShadowLayout(Context var1) {
      this(var1, (AttributeSet)null);
   }

   public ShadowLayout(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public ShadowLayout(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.clickAbleFalseColor = -1;
      this.mBackGroundColor_true = -1;
      this.rectf = new RectF();
      this.selectorType = 1;
      this.isShowShadow = true;
      this.initView(var1, var2);
   }

   public static int convertToColorInt(String var0) throws IllegalArgumentException {
      String var1 = var0;
      if (!var0.startsWith("#")) {
         StringBuilder var2 = new StringBuilder();
         var2.append("#");
         var2.append(var0);
         var1 = var2.toString();
      }

      return Color.parseColor(var1);
   }

   private Bitmap createShadowBitmap(int var1, int var2, float var3, float var4, float var5, float var6, int var7, int var8) {
      var5 /= 4.0F;
      var6 /= 4.0F;
      int var9 = var1 / 4;
      var2 /= 4;
      var3 /= 4.0F;
      var4 /= 4.0F;
      var1 = var2;
      if (var2 <= 0) {
         var1 = 1;
      }

      Bitmap var10 = Bitmap.createBitmap(var9, var1, Config.ARGB_4444);
      Canvas var11 = new Canvas(var10);
      RectF var14 = new RectF(var4, var4, (float)var9 - var4, (float)var1 - var4);
      if (this.isSym) {
         if (var6 > 0.0F) {
            var14.top += var6;
            var14.bottom -= var6;
         } else if (var6 < 0.0F) {
            var14.top += Math.abs(var6);
            var14.bottom -= Math.abs(var6);
         }

         if (var5 > 0.0F) {
            var14.left += var5;
            var14.right -= var5;
         } else if (var5 < 0.0F) {
            var14.left += Math.abs(var5);
            var14.right -= Math.abs(var5);
         }
      } else {
         var14.top -= var6;
         var14.bottom -= var6;
         var14.right -= var5;
         var14.left -= var5;
      }

      this.shadowPaint.setColor(var8);
      if (!this.isInEditMode()) {
         this.shadowPaint.setShadowLayer(var4, var5, var6, var7);
      }

      if (this.mCornerRadius_leftBottom == -1.0F && this.mCornerRadius_leftTop == -1.0F && this.mCornerRadius_rightTop == -1.0F && this.mCornerRadius_rightBottom == -1.0F) {
         var11.drawRoundRect(var14, var3, var3, this.shadowPaint);
      } else {
         this.rectf.left = (float)this.leftPadding;
         this.rectf.top = (float)this.topPadding;
         this.rectf.right = (float)(this.getWidth() - this.rightPadding);
         this.rectf.bottom = (float)(this.getHeight() - this.bottomPadding);
         this.shadowPaint.setAntiAlias(true);
         var3 = this.mCornerRadius_leftTop;
         if (var3 == -1.0F) {
            var1 = (int)this.mCornerRadius / 4;
         } else {
            var1 = (int)var3 / 4;
         }

         var3 = this.mCornerRadius_leftBottom;
         if (var3 == -1.0F) {
            var2 = (int)this.mCornerRadius / 4;
         } else {
            var2 = (int)var3 / 4;
         }

         var3 = this.mCornerRadius_rightTop;
         if (var3 == -1.0F) {
            var7 = (int)this.mCornerRadius / 4;
         } else {
            var7 = (int)var3 / 4;
         }

         var3 = this.mCornerRadius_rightBottom;
         if (var3 == -1.0F) {
            var8 = (int)this.mCornerRadius / 4;
         } else {
            var8 = (int)var3 / 4;
         }

         var4 = (float)var1;
         var6 = (float)var7;
         var5 = (float)var8;
         var3 = (float)var2;
         Path var12 = new Path();
         Path.Direction var13 = Direction.CW;
         var12.addRoundRect(var14, new float[]{var4, var4, var6, var6, var5, var5, var3, var3}, var13);
         var11.drawPath(var12, this.shadowPaint);
      }

      return var10;
   }

   private void initAttributes(AttributeSet var1) {
      TypedArray var606 = this.getContext().obtainStyledAttributes(var1, R.styleable.ShadowLayout);
      if (var606 != null) {
         Throwable var10000;
         label5525: {
            boolean var4;
            boolean var10001;
            label5520: {
               label5519: {
                  try {
                     if (!var606.getBoolean(R.styleable.ShadowLayout_hl_shadowHidden, false)) {
                        break label5519;
                     }
                  } catch (Throwable var605) {
                     var10000 = var605;
                     var10001 = false;
                     break label5525;
                  }

                  var4 = false;
                  break label5520;
               }

               var4 = true;
            }

            label5512: {
               label5511: {
                  try {
                     this.isShowShadow = var4;
                     if (!var606.getBoolean(R.styleable.ShadowLayout_hl_shadowHiddenLeft, false)) {
                        break label5511;
                     }
                  } catch (Throwable var604) {
                     var10000 = var604;
                     var10001 = false;
                     break label5525;
                  }

                  var4 = false;
                  break label5512;
               }

               var4 = true;
            }

            label5504: {
               label5503: {
                  try {
                     this.leftShow = var4;
                     if (!var606.getBoolean(R.styleable.ShadowLayout_hl_shadowHiddenRight, false)) {
                        break label5503;
                     }
                  } catch (Throwable var603) {
                     var10000 = var603;
                     var10001 = false;
                     break label5525;
                  }

                  var4 = false;
                  break label5504;
               }

               var4 = true;
            }

            label5496: {
               label5495: {
                  try {
                     this.rightShow = var4;
                     if (!var606.getBoolean(R.styleable.ShadowLayout_hl_shadowHiddenBottom, false)) {
                        break label5495;
                     }
                  } catch (Throwable var602) {
                     var10000 = var602;
                     var10001 = false;
                     break label5525;
                  }

                  var4 = false;
                  break label5496;
               }

               var4 = true;
            }

            label5488: {
               label5487: {
                  try {
                     this.bottomShow = var4;
                     if (!var606.getBoolean(R.styleable.ShadowLayout_hl_shadowHiddenTop, false)) {
                        break label5487;
                     }
                  } catch (Throwable var601) {
                     var10000 = var601;
                     var10001 = false;
                     break label5525;
                  }

                  var4 = false;
                  break label5488;
               }

               var4 = true;
            }

            float var2;
            try {
               this.topShow = var4;
               this.mCornerRadius = var606.getDimension(R.styleable.ShadowLayout_hl_cornerRadius, this.getResources().getDimension(R.dimen.dp_0));
               this.mCornerRadius_leftTop = var606.getDimension(R.styleable.ShadowLayout_hl_cornerRadius_leftTop, -1.0F);
               this.mCornerRadius_leftBottom = var606.getDimension(R.styleable.ShadowLayout_hl_cornerRadius_leftBottom, -1.0F);
               this.mCornerRadius_rightTop = var606.getDimension(R.styleable.ShadowLayout_hl_cornerRadius_rightTop, -1.0F);
               this.mCornerRadius_rightBottom = var606.getDimension(R.styleable.ShadowLayout_hl_cornerRadius_rightBottom, -1.0F);
               var2 = var606.getDimension(R.styleable.ShadowLayout_hl_shadowLimit, 0.0F);
               this.mShadowLimit = var2;
            } catch (Throwable var600) {
               var10000 = var600;
               var10001 = false;
               break label5525;
            }

            if (var2 == 0.0F) {
               try {
                  this.isShowShadow = false;
               } catch (Throwable var599) {
                  var10000 = var599;
                  var10001 = false;
                  break label5525;
               }
            }

            Drawable var5;
            try {
               this.mDx = var606.getDimension(R.styleable.ShadowLayout_hl_shadowOffsetX, 0.0F);
               this.mDy = var606.getDimension(R.styleable.ShadowLayout_hl_shadowOffsetY, 0.0F);
               this.mShadowColor = var606.getColor(R.styleable.ShadowLayout_hl_shadowColor, this.getResources().getColor(R.color.default_shadow_color));
               this.selectorType = var606.getInt(R.styleable.ShadowLayout_hl_shapeMode, 1);
               this.isSym = var606.getBoolean(R.styleable.ShadowLayout_hl_shadowSymmetry, true);
               this.mBackGroundColor = this.getResources().getColor(R.color.default_shadowback_color);
               var5 = var606.getDrawable(R.styleable.ShadowLayout_hl_layoutBackground);
            } catch (Throwable var598) {
               var10000 = var598;
               var10001 = false;
               break label5525;
            }

            if (var5 != null) {
               label5529: {
                  try {
                     if (var5 instanceof ColorDrawable) {
                        this.mBackGroundColor = ((ColorDrawable)var5).getColor();
                        break label5529;
                     }
                  } catch (Throwable var597) {
                     var10000 = var597;
                     var10001 = false;
                     break label5525;
                  }

                  try {
                     this.layoutBackground = var5;
                  } catch (Throwable var596) {
                     var10000 = var596;
                     var10001 = false;
                     break label5525;
                  }
               }
            }

            try {
               var5 = var606.getDrawable(R.styleable.ShadowLayout_hl_layoutBackground_true);
            } catch (Throwable var595) {
               var10000 = var595;
               var10001 = false;
               break label5525;
            }

            if (var5 != null) {
               label5530: {
                  try {
                     if (var5 instanceof ColorDrawable) {
                        this.mBackGroundColor_true = ((ColorDrawable)var5).getColor();
                        break label5530;
                     }
                  } catch (Throwable var594) {
                     var10000 = var594;
                     var10001 = false;
                     break label5525;
                  }

                  try {
                     this.layoutBackground_true = var5;
                  } catch (Throwable var593) {
                     var10000 = var593;
                     var10001 = false;
                     break label5525;
                  }
               }
            }

            UnsupportedOperationException var607;
            label5527: {
               try {
                  if (this.mBackGroundColor_true != -1 && this.layoutBackground != null) {
                     break label5527;
                  }
               } catch (Throwable var592) {
                  var10000 = var592;
                  var10001 = false;
                  break label5525;
               }

               label5531: {
                  label5433:
                  try {
                     if (this.layoutBackground == null && this.layoutBackground_true != null) {
                        break label5433;
                     }
                     break label5531;
                  } catch (Throwable var591) {
                     var10000 = var591;
                     var10001 = false;
                     break label5525;
                  }

                  try {
                     var607 = new UnsupportedOperationException("使用了ShadowLayout_hl_layoutBackground_true属性，必须先设置ShadowLayout_hl_layoutBackground属性。且设置图片时，必须保持都为图片");
                     throw var607;
                  } catch (Throwable var583) {
                     var10000 = var583;
                     var10001 = false;
                     break label5525;
                  }
               }

               label5425: {
                  int var3;
                  try {
                     this.stroke_color = var606.getColor(R.styleable.ShadowLayout_hl_strokeColor, -1);
                     var3 = var606.getColor(R.styleable.ShadowLayout_hl_strokeColor_true, -1);
                     this.stroke_color_true = var3;
                     if (this.stroke_color != -1) {
                        break label5425;
                     }
                  } catch (Throwable var590) {
                     var10000 = var590;
                     var10001 = false;
                     break label5525;
                  }

                  if (var3 != -1) {
                     try {
                        var607 = new UnsupportedOperationException("使用了ShadowLayout_hl_strokeColor_true属性，必须先设置ShadowLayout_hl_strokeColor属性");
                        throw var607;
                     } catch (Throwable var584) {
                        var10000 = var584;
                        var10001 = false;
                        break label5525;
                     }
                  }
               }

               try {
                  var2 = var606.getDimension(R.styleable.ShadowLayout_hl_strokeWith, (float)this.dip2px(1.0F));
                  this.stroke_with = var2;
                  if (var2 > (float)this.dip2px(7.0F)) {
                     this.stroke_with = (float)this.dip2px(5.0F);
                  }
               } catch (Throwable var589) {
                  var10000 = var589;
                  var10001 = false;
                  break label5525;
               }

               try {
                  var5 = var606.getDrawable(R.styleable.ShadowLayout_hl_layoutBackgroundClickableFalse);
               } catch (Throwable var588) {
                  var10000 = var588;
                  var10001 = false;
                  break label5525;
               }

               if (var5 != null) {
                  label5410: {
                     try {
                        if (var5 instanceof ColorDrawable) {
                           this.clickAbleFalseColor = ((ColorDrawable)var5).getColor();
                           break label5410;
                        }
                     } catch (Throwable var587) {
                        var10000 = var587;
                        var10001 = false;
                        break label5525;
                     }

                     try {
                        this.clickAbleFalseDrawable = var5;
                     } catch (Throwable var586) {
                        var10000 = var586;
                        var10001 = false;
                        break label5525;
                     }
                  }
               }

               try {
                  this.isClickable = true;
                  this.setClickable(true);
               } catch (Throwable var585) {
                  var10000 = var585;
                  var10001 = false;
                  break label5525;
               }

               var606.recycle();
               return;
            }

            label5394:
            try {
               var607 = new UnsupportedOperationException("使用了ShadowLayout_hl_layoutBackground_true属性，必须先设置ShadowLayout_hl_layoutBackground属性。且设置颜色时，必须保持都为颜色");
               throw var607;
            } catch (Throwable var582) {
               var10000 = var582;
               var10001 = false;
               break label5394;
            }
         }

         Throwable var608 = var10000;
         var606.recycle();
         throw var608;
      }
   }

   private void initView(Context var1, AttributeSet var2) {
      this.initAttributes(var2);
      Paint var4 = new Paint();
      this.shadowPaint = var4;
      var4.setAntiAlias(true);
      this.shadowPaint.setStyle(Style.FILL);
      var4 = new Paint();
      this.paint_stroke = var4;
      var4.setAntiAlias(true);
      this.paint_stroke.setStyle(Style.STROKE);
      this.paint_stroke.setStrokeWidth(this.stroke_with);
      int var3 = this.stroke_color;
      if (var3 != -1) {
         this.paint_stroke.setColor(var3);
      }

      var4 = new Paint(1);
      this.paint = var4;
      var4.setStyle(Style.FILL);
      this.paint.setColor(this.mBackGroundColor);
      this.setPading();
   }

   private void setBackgroundCompat(int var1, int var2) {
      if (this.isShowShadow) {
         this.isAddAlpha(this.mShadowColor);
         BitmapDrawable var3 = new BitmapDrawable(this.createShadowBitmap(var1, var2, this.mCornerRadius, this.mShadowLimit, this.mDx, this.mDy, this.mShadowColor, 0));
         if (VERSION.SDK_INT <= 16) {
            this.setBackgroundDrawable(var3);
         } else {
            this.setBackground(var3);
         }
      } else if (this.getChildAt(0) == null) {
         Drawable var4 = this.layoutBackground;
         if (var4 != null) {
            this.firstView = this;
            if (this.isClickable) {
               this.setmBackGround(var4);
            } else {
               this.changeSwitchClickable();
            }
         } else {
            this.setBackgroundColor(Color.parseColor("#00000000"));
         }
      } else {
         this.setBackgroundColor(Color.parseColor("#00000000"));
      }

   }

   private void setSpaceCorner(Canvas var1, int var2) {
      float var4 = this.mCornerRadius_leftTop;
      float var3 = var4;
      if (var4 == -1.0F) {
         var3 = this.mCornerRadius;
      }

      int var5 = (int)var3;
      var2 /= 2;
      int var6 = var5;
      if (var5 > var2) {
         var6 = var2;
      }

      var4 = this.mCornerRadius_rightTop;
      var3 = var4;
      if (var4 == -1.0F) {
         var3 = this.mCornerRadius;
      }

      var5 = (int)var3;
      int var7 = var5;
      if (var5 > var2) {
         var7 = var2;
      }

      var4 = this.mCornerRadius_rightBottom;
      var3 = var4;
      if (var4 == -1.0F) {
         var3 = this.mCornerRadius;
      }

      var5 = (int)var3;
      int var8 = var5;
      if (var5 > var2) {
         var8 = var2;
      }

      var3 = this.mCornerRadius_leftBottom;
      if (var3 == -1.0F) {
         var5 = (int)this.mCornerRadius;
      } else {
         var5 = (int)var3;
      }

      if (var5 <= var2) {
         var2 = var5;
      }

      float[] var10 = new float[8];
      var3 = (float)var6;
      var10[0] = var3;
      var10[1] = var3;
      var3 = (float)var7;
      var10[2] = var3;
      var10[3] = var3;
      var3 = (float)var8;
      var10[4] = var3;
      var10[5] = var3;
      var3 = (float)var2;
      var10[6] = var3;
      var10[7] = var3;
      ShapeDrawable var9;
      if (this.stroke_color != -1) {
         var9 = new ShapeDrawable(new RoundRectShape(var10, (RectF)null, (float[])null));
         var9.getPaint().setColor(this.paint.getColor());
         var9.setBounds(this.leftPadding, this.topPadding, this.getWidth() - this.rightPadding, this.getHeight() - this.bottomPadding);
         var9.draw(var1);
         var9 = new ShapeDrawable(new RoundRectShape(var10, (RectF)null, (float[])null));
         var9.getPaint().setColor(this.paint_stroke.getColor());
         var9.getPaint().setStyle(Style.STROKE);
         var9.getPaint().setStrokeWidth(this.stroke_with);
         var4 = (float)this.leftPadding;
         var3 = this.stroke_with;
         var9.setBounds((int)(var4 + var3 / 2.0F), (int)((float)this.topPadding + var3 / 2.0F), (int)((float)(this.getWidth() - this.rightPadding) - this.stroke_with / 2.0F), (int)((float)(this.getHeight() - this.bottomPadding) - this.stroke_with / 2.0F));
         var9.draw(var1);
      } else {
         var9 = new ShapeDrawable(new RoundRectShape(var10, (RectF)null, (float[])null));
         var9.getPaint().setColor(this.paint.getColor());
         var9.setBounds(this.leftPadding, this.topPadding, this.getWidth() - this.rightPadding, this.getHeight() - this.bottomPadding);
         var9.draw(var1);
      }

   }

   public void changeSwitchClickable() {
      if (this.selectorType == 1) {
         View var1 = this.firstView;
         if (var1 != null) {
            if (!this.isClickable) {
               if (this.clickAbleFalseColor != -1) {
                  if (this.layoutBackground != null) {
                     var1.getBackground().setAlpha(0);
                  }

                  this.paint.setColor(this.clickAbleFalseColor);
                  this.postInvalidate();
               } else {
                  Drawable var3 = this.clickAbleFalseDrawable;
                  if (var3 != null) {
                     this.setmBackGround(var3);
                     this.paint.setColor(Color.parseColor("#00000000"));
                     this.postInvalidate();
                  }
               }
            } else {
               Drawable var2 = this.layoutBackground;
               if (var2 != null) {
                  this.setmBackGround(var2);
               } else if (var1.getBackground() != null) {
                  this.firstView.getBackground().setAlpha(0);
               }

               this.paint.setColor(this.mBackGroundColor);
               this.postInvalidate();
            }
         }
      }

   }

   public int dip2px(float var1) {
      return (int)(var1 * this.getContext().getResources().getDisplayMetrics().density + 0.5F);
   }

   public float getmCornerRadius() {
      return this.mCornerRadius;
   }

   public float getmShadowLimit() {
      return this.mShadowLimit;
   }

   public void isAddAlpha(int var1) {
      if (Color.alpha(var1) == 255) {
         String var3 = Integer.toHexString(Color.red(var1));
         String var4 = Integer.toHexString(Color.green(var1));
         String var5 = Integer.toHexString(Color.blue(var1));
         String var2 = var3;
         if (var3.length() == 1) {
            StringBuilder var6 = new StringBuilder();
            var6.append("0");
            var6.append(var3);
            var2 = var6.toString();
         }

         var3 = var4;
         if (var4.length() == 1) {
            StringBuilder var7 = new StringBuilder();
            var7.append("0");
            var7.append(var4);
            var3 = var7.toString();
         }

         var4 = var5;
         if (var5.length() == 1) {
            StringBuilder var8 = new StringBuilder();
            var8.append("0");
            var8.append(var5);
            var4 = var8.toString();
         }

         StringBuilder var9 = new StringBuilder();
         var9.append("#2a");
         var9.append(var2);
         var9.append(var3);
         var9.append(var4);
         this.mShadowColor = convertToColorInt(var9.toString());
      }

   }

   protected void onDraw(Canvas var1) {
      super.onDraw(var1);
      this.rectf.left = (float)this.leftPadding;
      this.rectf.top = (float)this.topPadding;
      this.rectf.right = (float)(this.getWidth() - this.rightPadding);
      this.rectf.bottom = (float)(this.getHeight() - this.bottomPadding);
      int var4 = (int)(this.rectf.bottom - this.rectf.top);
      if (this.getChildAt(0) != null) {
         if (this.mCornerRadius_leftTop == -1.0F && this.mCornerRadius_leftBottom == -1.0F && this.mCornerRadius_rightTop == -1.0F && this.mCornerRadius_rightBottom == -1.0F) {
            float var3 = this.mCornerRadius;
            float var2 = (float)(var4 / 2);
            if (var3 > var2) {
               var1.drawRoundRect(this.rectf, var2, var2, this.paint);
               if (this.stroke_color != -1) {
                  var1.drawRoundRect(new RectF(this.rectf.left + this.stroke_with / 2.0F, this.rectf.top + this.stroke_with / 2.0F, this.rectf.right - this.stroke_with / 2.0F, this.rectf.bottom - this.stroke_with / 2.0F), var2, var2, this.paint_stroke);
               }
            } else {
               var1.drawRoundRect(this.rectf, var3, var3, this.paint);
               if (this.stroke_color != -1) {
                  RectF var5 = new RectF(this.rectf.left + this.stroke_with / 2.0F, this.rectf.top + this.stroke_with / 2.0F, this.rectf.right - this.stroke_with / 2.0F, this.rectf.bottom - this.stroke_with / 2.0F);
                  var2 = this.mCornerRadius;
                  var1.drawRoundRect(var5, var2, var2, this.paint_stroke);
               }
            }
         } else {
            this.setSpaceCorner(var1, var4);
         }
      }

   }

   protected void onFinishInflate() {
      super.onFinishInflate();
      View var1 = this.getChildAt(0);
      this.firstView = var1;
      if (var1 != null) {
         Drawable var2 = this.layoutBackground;
         if (var2 != null) {
            if (this.isClickable) {
               this.setmBackGround(var2);
            } else {
               this.changeSwitchClickable();
            }
         }
      }

   }

   protected void onSizeChanged(int var1, int var2, int var3, int var4) {
      super.onSizeChanged(var1, var2, var3, var4);
      if (var1 > 4 && var2 > 4) {
         this.setBackgroundCompat(var1, var2);
      }

   }

   public boolean onTouchEvent(MotionEvent var1) {
      if ((this.mBackGroundColor_true != -1 || this.stroke_color_true != -1 || this.layoutBackground_true != null) && this.isClickable) {
         int var2 = var1.getAction();
         Drawable var3;
         if (var2 != 0) {
            if (var2 == 1 || var2 == 3) {
               if (this.selectorType == 1) {
                  this.paint.setColor(this.mBackGroundColor);
                  var2 = this.stroke_color;
                  if (var2 != -1) {
                     this.paint_stroke.setColor(var2);
                  }

                  var3 = this.layoutBackground;
                  if (var3 != null) {
                     this.setmBackGround(var3);
                  }

                  this.postInvalidate();
               } else {
                  this.setSelected(this.isSelected() ^ true);
               }
            }
         } else if (this.selectorType == 1) {
            var2 = this.mBackGroundColor_true;
            if (var2 != -1) {
               this.paint.setColor(var2);
            }

            var2 = this.stroke_color_true;
            if (var2 != -1) {
               this.paint_stroke.setColor(var2);
            }

            var3 = this.layoutBackground_true;
            if (var3 != null) {
               this.setmBackGround(var3);
            }

            this.postInvalidate();
         }
      }

      return super.onTouchEvent(var1);
   }

   public void setBottomShow(boolean var1) {
      this.bottomShow = var1;
      this.setPading();
   }

   public void setClickable(boolean var1) {
      super.setClickable(var1);
      this.isClickable = var1;
      this.changeSwitchClickable();
   }

   public void setLeftShow(boolean var1) {
      this.leftShow = var1;
      this.setPading();
   }

   public void setMDx(float var1) {
      float var2 = Math.abs(var1);
      float var3 = this.mShadowLimit;
      if (var2 > var3) {
         if (var1 > 0.0F) {
            this.mDx = var3;
         } else {
            this.mDx = -var3;
         }
      } else {
         this.mDx = var1;
      }

      this.setPading();
   }

   public void setMDy(float var1) {
      float var3 = Math.abs(var1);
      float var2 = this.mShadowLimit;
      if (var3 > var2) {
         if (var1 > 0.0F) {
            this.mDy = var2;
         } else {
            this.mDy = -var2;
         }
      } else {
         this.mDy = var1;
      }

      this.setPading();
   }

   public void setPading() {
      if (this.isShowShadow) {
         float var1 = this.mShadowLimit;
         if (var1 > 0.0F) {
            if (this.isSym) {
               int var4 = (int)(var1 + Math.abs(this.mDx));
               int var3 = (int)(this.mShadowLimit + Math.abs(this.mDy));
               if (this.leftShow) {
                  this.leftPadding = var4;
               } else {
                  this.leftPadding = 0;
               }

               if (this.topShow) {
                  this.topPadding = var3;
               } else {
                  this.topPadding = 0;
               }

               if (this.rightShow) {
                  this.rightPadding = var4;
               } else {
                  this.rightPadding = 0;
               }

               if (this.bottomShow) {
                  this.bottomPadding = var3;
               } else {
                  this.bottomPadding = 0;
               }
            } else {
               float var2 = Math.abs(this.mDy);
               var1 = this.mShadowLimit;
               if (var2 > var1) {
                  if (this.mDy > 0.0F) {
                     this.mDy = var1;
                  } else {
                     this.mDy = 0.0F - var1;
                  }
               }

               var1 = Math.abs(this.mDx);
               var2 = this.mShadowLimit;
               if (var1 > var2) {
                  if (this.mDx > 0.0F) {
                     this.mDx = var2;
                  } else {
                     this.mDx = 0.0F - var2;
                  }
               }

               if (this.topShow) {
                  this.topPadding = (int)(var2 - this.mDy);
               } else {
                  this.topPadding = 0;
               }

               if (this.bottomShow) {
                  this.bottomPadding = (int)(this.mDy + var2);
               } else {
                  this.bottomPadding = 0;
               }

               if (this.rightShow) {
                  this.rightPadding = (int)(var2 - this.mDx);
               } else {
                  this.rightPadding = 0;
               }

               if (this.leftShow) {
                  this.leftPadding = (int)(var2 + this.mDx);
               } else {
                  this.leftPadding = 0;
               }
            }

            this.setPadding(this.leftPadding, this.topPadding, this.rightPadding, this.bottomPadding);
         }
      }

   }

   public void setRightShow(boolean var1) {
      this.rightShow = var1;
      this.setPading();
   }

   public void setSelected(boolean var1) {
      super.setSelected(var1);
      if (this.selectorType == 2) {
         int var2;
         Drawable var3;
         if (var1) {
            var2 = this.mBackGroundColor_true;
            if (var2 != -1) {
               this.paint.setColor(var2);
            }

            var2 = this.stroke_color_true;
            if (var2 != -1) {
               this.paint_stroke.setColor(var2);
            }

            var3 = this.layoutBackground_true;
            if (var3 != null) {
               this.setmBackGround(var3);
            }
         } else {
            this.paint.setColor(this.mBackGroundColor);
            var2 = this.stroke_color;
            if (var2 != -1) {
               this.paint_stroke.setColor(var2);
            }

            var3 = this.layoutBackground;
            if (var3 != null) {
               this.setmBackGround(var3);
            }
         }

         this.postInvalidate();
      }

   }

   public void setTopShow(boolean var1) {
      this.topShow = var1;
      this.setPading();
   }

   public void setmBackGround(Drawable var1) {
      View var8 = this.firstView;
      if (var8 != null && var1 != null) {
         float var3 = this.mCornerRadius_leftTop;
         if (var3 == -1.0F && this.mCornerRadius_leftBottom == -1.0F && this.mCornerRadius_rightTop == -1.0F && this.mCornerRadius_rightBottom == -1.0F) {
            GlideRoundUtils.setRoundCorner(var8, var1, this.mCornerRadius);
         } else {
            float var2 = var3;
            if (var3 == -1.0F) {
               var2 = this.mCornerRadius;
            }

            int var7 = (int)var2;
            var3 = this.mCornerRadius_leftBottom;
            var2 = var3;
            if (var3 == -1.0F) {
               var2 = this.mCornerRadius;
            }

            int var5 = (int)var2;
            var3 = this.mCornerRadius_rightTop;
            var2 = var3;
            if (var3 == -1.0F) {
               var2 = this.mCornerRadius;
            }

            int var6 = (int)var2;
            var2 = this.mCornerRadius_rightBottom;
            int var4;
            if (var2 == -1.0F) {
               var4 = (int)this.mCornerRadius;
            } else {
               var4 = (int)var2;
            }

            GlideRoundUtils.setCorners(var8, var1, (float)var7, (float)var5, (float)var6, (float)var4);
         }
      }

   }

   public void setmCornerRadius(int var1) {
      this.mCornerRadius = (float)var1;
      if (this.getWidth() != 0 && this.getHeight() != 0) {
         this.setBackgroundCompat(this.getWidth(), this.getHeight());
      }

   }

   public void setmShadowColor(int var1) {
      this.mShadowColor = var1;
      if (this.getWidth() != 0 && this.getHeight() != 0) {
         this.setBackgroundCompat(this.getWidth(), this.getHeight());
      }

   }

   public void setmShadowLimit(int var1) {
      this.mShadowLimit = (float)var1;
      this.setPading();
   }
}
