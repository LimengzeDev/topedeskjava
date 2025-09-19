package com.opensource.svgaplayer.drawer;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathEffect;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.Xfermode;
import android.graphics.Bitmap.Config;
import android.graphics.Paint.Align;
import android.graphics.Paint.Cap;
import android.graphics.Paint.Join;
import android.graphics.Paint.Style;
import android.graphics.PorterDuff.Mode;
import android.graphics.Shader.TileMode;
import android.media.SoundPool;
import android.os.Build.VERSION;
import android.text.BoringLayout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.StaticLayout.Builder;
import android.text.TextUtils.TruncateAt;
import android.widget.ImageView;
import com.opensource.svgaplayer.IClickAreaListener;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.SVGAVideoEntity;
import com.opensource.svgaplayer.entities.SVGAAudioEntity;
import com.opensource.svgaplayer.entities.SVGAPathEntity;
import com.opensource.svgaplayer.entities.SVGAVideoShapeEntity;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u000267B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J$\u0010\u0019\u001a\u00020\u001a2\n\u0010\u001b\u001a\u00060\u001cR\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002J \u0010!\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\"\u001a\u00020#H\u0016J\u001c\u0010$\u001a\u00020\u001a2\n\u0010\u001b\u001a\u00060\u001cR\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u001c\u0010%\u001a\u00020\u001a2\n\u0010\u001b\u001a\u00060\u001cR\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J$\u0010&\u001a\u00020\u001a2\n\u0010\u001b\u001a\u00060\u001cR\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002J,\u0010'\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020\u000e2\n\u0010\u001b\u001a\u00060\u001cR\u00020\u00012\u0006\u0010)\u001a\u00020*H\u0002J\"\u0010+\u001a\u00020\t2\u0006\u0010,\u001a\u00020 2\u0010\u0010-\u001a\f\u0012\b\u0012\u00060\u001cR\u00020\u00010.H\u0002J\"\u0010/\u001a\u00020\t2\u0006\u0010,\u001a\u00020 2\u0010\u0010-\u001a\f\u0012\b\u0012\u00060\u001cR\u00020\u00010.H\u0002J\u0010\u00100\u001a\u0002012\u0006\u00102\u001a\u00020*H\u0002J\u0010\u00103\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0010\u00104\u001a\u00020*2\u0006\u00105\u001a\u00020*H\u0002R\u0018\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\nR*\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fj\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e`\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\nR\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00068"},
   d2 = {"Lcom/opensource/svgaplayer/drawer/SVGACanvasDrawer;", "Lcom/opensource/svgaplayer/drawer/SGVADrawer;", "videoItem", "Lcom/opensource/svgaplayer/SVGAVideoEntity;", "dynamicItem", "Lcom/opensource/svgaplayer/SVGADynamicEntity;", "(Lcom/opensource/svgaplayer/SVGAVideoEntity;Lcom/opensource/svgaplayer/SVGADynamicEntity;)V", "beginIndexList", "", "", "[Ljava/lang/Boolean;", "drawTextCache", "Ljava/util/HashMap;", "", "Landroid/graphics/Bitmap;", "Lkotlin/collections/HashMap;", "getDynamicItem", "()Lcom/opensource/svgaplayer/SVGADynamicEntity;", "endIndexList", "matrixScaleTempValues", "", "pathCache", "Lcom/opensource/svgaplayer/drawer/SVGACanvasDrawer$PathCache;", "sharedValues", "Lcom/opensource/svgaplayer/drawer/SVGACanvasDrawer$ShareValues;", "drawDynamic", "", "sprite", "Lcom/opensource/svgaplayer/drawer/SGVADrawer$SVGADrawerSprite;", "canvas", "Landroid/graphics/Canvas;", "frameIndex", "", "drawFrame", "scaleType", "Landroid/widget/ImageView$ScaleType;", "drawImage", "drawShape", "drawSprite", "drawTextOnBitmap", "drawingBitmap", "frameMatrix", "Landroid/graphics/Matrix;", "isMatteBegin", "spriteIndex", "sprites", "", "isMatteEnd", "matrixScale", "", "matrix", "playAudio", "shareFrameMatrix", "transform", "PathCache", "ShareValues", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class SVGACanvasDrawer extends SGVADrawer {
   private Boolean[] beginIndexList;
   private final HashMap<String, Bitmap> drawTextCache;
   private final SVGADynamicEntity dynamicItem;
   private Boolean[] endIndexList;
   private final float[] matrixScaleTempValues;
   private final PathCache pathCache;
   private final ShareValues sharedValues;

   public SVGACanvasDrawer(SVGAVideoEntity var1, SVGADynamicEntity var2) {
      Intrinsics.checkNotNullParameter(var1, "videoItem");
      Intrinsics.checkNotNullParameter(var2, "dynamicItem");
      super(var1);
      this.dynamicItem = var2;
      this.sharedValues = new ShareValues();
      this.drawTextCache = new HashMap();
      this.pathCache = new PathCache();
      this.matrixScaleTempValues = new float[16];
   }

   private final void drawDynamic(SGVADrawer.SVGADrawerSprite var1, Canvas var2, int var3) {
      String var5 = var1.getImageKey();
      if (var5 != null) {
         Function2 var6 = (Function2)this.dynamicItem.getDynamicDrawer$view_release().get(var5);
         Matrix var4;
         if (var6 != null) {
            var4 = this.shareFrameMatrix(var1.getFrameEntity().getTransform());
            var2.save();
            var2.concat(var4);
            var6.invoke(var2, var3);
            var2.restore();
         }

         Function4 var7 = (Function4)this.dynamicItem.getDynamicDrawerSized$view_release().get(var5);
         if (var7 != null) {
            var4 = this.shareFrameMatrix(var1.getFrameEntity().getTransform());
            var2.save();
            var2.concat(var4);
            var7.invoke(var2, var3, (int)var1.getFrameEntity().getLayout().getWidth(), (int)var1.getFrameEntity().getLayout().getHeight());
            var2.restore();
         }

      }
   }

   private final void drawImage(SGVADrawer.SVGADrawerSprite var1, Canvas var2) {
      String var5 = var1.getImageKey();
      if (var5 != null) {
         if (!Intrinsics.areEqual(this.dynamicItem.getDynamicHidden$view_release().get(var5), true)) {
            String var4;
            if (StringsKt.endsWith$default(var5, ".matte", false, 2, (Object)null)) {
               var4 = var5.substring(0, var5.length() - 6);
               Intrinsics.checkNotNullExpressionValue(var4, "this as java.lang.String…ing(startIndex, endIndex)");
            } else {
               var4 = var5;
            }

            Bitmap var6 = (Bitmap)this.dynamicItem.getDynamicImage$view_release().get(var4);
            Bitmap var3 = var6;
            if (var6 == null) {
               Bitmap var9 = (Bitmap)this.getVideoItem().getImageMap$view_release().get(var4);
               var3 = var9;
               if (var9 == null) {
                  return;
               }
            }

            Matrix var10 = this.shareFrameMatrix(var1.getFrameEntity().getTransform());
            Paint var7 = this.sharedValues.sharedPaint();
            var7.setAntiAlias(this.getVideoItem().getAntiAlias());
            var7.setFilterBitmap(this.getVideoItem().getAntiAlias());
            var7.setAlpha((int)(var1.getFrameEntity().getAlpha() * (double)255));
            if (var1.getFrameEntity().getMaskPath() != null) {
               SVGAPathEntity var8 = var1.getFrameEntity().getMaskPath();
               if (var8 == null) {
                  return;
               }

               var2.save();
               Path var11 = this.sharedValues.sharedPath();
               var8.buildPath(var11);
               var11.transform(var10);
               var2.clipPath(var11);
               var10.preScale((float)(var1.getFrameEntity().getLayout().getWidth() / (double)var3.getWidth()), (float)(var1.getFrameEntity().getLayout().getHeight() / (double)var3.getHeight()));
               if (!var3.isRecycled()) {
                  var2.drawBitmap(var3, var10, var7);
               }

               var2.restore();
            } else {
               var10.preScale((float)(var1.getFrameEntity().getLayout().getWidth() / (double)var3.getWidth()), (float)(var1.getFrameEntity().getLayout().getHeight() / (double)var3.getHeight()));
               if (!var3.isRecycled()) {
                  var2.drawBitmap(var3, var10, var7);
               }
            }

            IClickAreaListener var13 = (IClickAreaListener)this.dynamicItem.getDynamicIClickArea$view_release().get(var5);
            if (var13 != null) {
               float[] var12 = new float[]{0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F};
               var10.getValues(var12);
               var13.onResponseArea(var5, (int)var12[2], (int)var12[5], (int)((float)var3.getWidth() * var12[0] + var12[2]), (int)((float)var3.getHeight() * var12[4] + var12[5]));
            }

            this.drawTextOnBitmap(var2, var3, var1, var10);
         }
      }
   }

   private final void drawShape(SGVADrawer.SVGADrawerSprite var1, Canvas var2) {
      Matrix var12 = this.shareFrameMatrix(var1.getFrameEntity().getTransform());
      Iterator var14 = ((Iterable)var1.getFrameEntity().getShapes()).iterator();

      while(true) {
         double var3;
         Path var13;
         Paint var15;
         SVGAVideoShapeEntity var16;
         SVGAVideoShapeEntity.Styles var22;
         do {
            do {
               do {
                  if (!var14.hasNext()) {
                     return;
                  }

                  var16 = (SVGAVideoShapeEntity)var14.next();
                  var16.buildPath();
               } while(var16.getShapePath() == null);

               var15 = this.sharedValues.sharedPaint();
               var15.reset();
               var15.setAntiAlias(this.getVideoItem().getAntiAlias());
               double var5 = var1.getFrameEntity().getAlpha();
               var3 = (double)255;
               var15.setAlpha((int)(var5 * var3));
               var13 = this.sharedValues.sharedPath();
               var13.reset();
               var13.addPath(this.pathCache.buildPath(var16));
               Matrix var17 = this.sharedValues.sharedMatrix2();
               var17.reset();
               Matrix var18 = var16.getTransform();
               if (var18 != null) {
                  var17.postConcat(var18);
               }

               var17.postConcat(var12);
               var13.transform(var17);
               var22 = var16.getStyles();
               if (var22 != null) {
                  int var11 = var22.getFill();
                  if (var11 != 0) {
                     var15.setStyle(Style.FILL);
                     var15.setColor(var11);
                     var15.setAlpha(Math.min(255, Math.max(0, (int)(var1.getFrameEntity().getAlpha() * var3))));
                     if (var1.getFrameEntity().getMaskPath() != null) {
                        var2.save();
                     }

                     SVGAPathEntity var24 = var1.getFrameEntity().getMaskPath();
                     if (var24 != null) {
                        Path var23 = this.sharedValues.sharedPath2();
                        var24.buildPath(var23);
                        var23.transform(var12);
                        var2.clipPath(var23);
                     }

                     var2.drawPath(var13, var15);
                     if (var1.getFrameEntity().getMaskPath() != null) {
                        var2.restore();
                     }
                  }
               }

               var22 = var16.getStyles();
            } while(var22 == null);
         } while(!(var22.getStrokeWidth() > 0.0F));

         var15.setStyle(Style.STROKE);
         var22 = var16.getStyles();
         if (var22 != null) {
            var15.setColor(var22.getStroke());
            var15.setAlpha(Math.min(255, Math.max(0, (int)(var1.getFrameEntity().getAlpha() * var3))));
         }

         float var9 = this.matrixScale(var12);
         var22 = var16.getStyles();
         if (var22 != null) {
            var15.setStrokeWidth(var22.getStrokeWidth() * var9);
         }

         var22 = var16.getStyles();
         String var25;
         if (var22 != null) {
            var25 = var22.getLineCap();
            if (var25 != null) {
               if (StringsKt.equals(var25, "butt", true)) {
                  var15.setStrokeCap(Cap.BUTT);
               } else if (StringsKt.equals(var25, "round", true)) {
                  var15.setStrokeCap(Cap.ROUND);
               } else if (StringsKt.equals(var25, "square", true)) {
                  var15.setStrokeCap(Cap.SQUARE);
               }
            }
         }

         var22 = var16.getStyles();
         if (var22 != null) {
            var25 = var22.getLineJoin();
            if (var25 != null) {
               if (StringsKt.equals(var25, "miter", true)) {
                  var15.setStrokeJoin(Join.MITER);
               } else if (StringsKt.equals(var25, "round", true)) {
                  var15.setStrokeJoin(Join.ROUND);
               } else if (StringsKt.equals(var25, "bevel", true)) {
                  var15.setStrokeJoin(Join.BEVEL);
               }
            }
         }

         var22 = var16.getStyles();
         if (var22 != null) {
            var15.setStrokeMiter((float)var22.getMiterLimit() * var9);
         }

         SVGAVideoShapeEntity.Styles var19 = var16.getStyles();
         if (var19 != null) {
            float[] var20 = var19.getLineDash();
            if (var20 != null && var20.length == 3 && (var20[0] > 0.0F || var20[1] > 0.0F)) {
               float var8 = var20[0];
               float var7 = 1.0F;
               if (!(var8 < 1.0F)) {
                  var7 = var20[0];
               }

               float var10 = var20[1];
               var8 = 0.1F;
               if (!(var10 < 0.1F)) {
                  var8 = var20[1];
               }

               var10 = var20[2];
               var15.setPathEffect((PathEffect)(new DashPathEffect(new float[]{var7 * var9, var8 * var9}, var10 * var9)));
            }
         }

         if (var1.getFrameEntity().getMaskPath() != null) {
            var2.save();
         }

         SVGAPathEntity var26 = var1.getFrameEntity().getMaskPath();
         if (var26 != null) {
            Path var21 = this.sharedValues.sharedPath2();
            var26.buildPath(var21);
            var21.transform(var12);
            var2.clipPath(var21);
         }

         var2.drawPath(var13, var15);
         if (var1.getFrameEntity().getMaskPath() != null) {
            var2.restore();
         }
      }
   }

   private final void drawSprite(SGVADrawer.SVGADrawerSprite var1, Canvas var2, int var3) {
      this.drawImage(var1, var2);
      this.drawShape(var1, var2);
      this.drawDynamic(var1, var2, var3);
   }

   private final void drawTextOnBitmap(Canvas var1, Bitmap var2, SGVADrawer.SVGADrawerSprite var3, Matrix var4) {
      if (this.dynamicItem.isTextDirty$view_release()) {
         this.drawTextCache.clear();
         this.dynamicItem.setTextDirty$view_release(false);
      }

      String var12 = var3.getImageKey();
      if (var12 != null) {
         Bitmap var11 = null;
         String var14 = (String)this.dynamicItem.getDynamicText$view_release().get(var12);
         Bitmap var10 = var11;
         Canvas var20;
         if (var14 != null) {
            TextPaint var13 = (TextPaint)this.dynamicItem.getDynamicTextPaint$view_release().get(var12);
            var10 = var11;
            if (var13 != null) {
               var10 = (Bitmap)this.drawTextCache.get(var12);
               if (var10 == null) {
                  var11 = Bitmap.createBitmap(var2.getWidth(), var2.getHeight(), Config.ARGB_8888);
                  Rect var15 = new Rect(0, 0, var2.getWidth(), var2.getHeight());
                  var10 = var11;
                  if (var11 != null) {
                     var20 = new Canvas(var11);
                     var13.setAntiAlias(true);
                     var13.setStyle(Style.FILL);
                     var13.setTextAlign(Align.CENTER);
                     Paint.FontMetrics var16 = var13.getFontMetrics();
                     float var6 = var16.top;
                     float var8 = var16.bottom;
                     float var5 = (float)var15.centerY();
                     float var7 = (float)2;
                     var6 /= var7;
                     var7 = var8 / var7;
                     var20.drawText(var14, (float)var15.centerX(), var5 - var6 - var7, (Paint)var13);
                     var10 = (Bitmap)this.drawTextCache.put(var12, var11);
                     var10 = var11;
                  }
               }
            }
         }

         BoringLayout var23 = (BoringLayout)this.dynamicItem.getDynamicBoringLayoutText$view_release().get(var12);
         if (var23 != null) {
            var10 = (Bitmap)this.drawTextCache.get(var12);
            if (var10 == null) {
               var23.getPaint().setAntiAlias(true);
               var11 = Bitmap.createBitmap(var2.getWidth(), var2.getHeight(), Config.ARGB_8888);
               var10 = var11;
               if (var11 != null) {
                  var20 = new Canvas(var11);
                  var20.translate(0.0F, (float)((var2.getHeight() - var23.getHeight()) / 2));
                  var23.draw(var20);
                  var10 = (Bitmap)this.drawTextCache.put(var12, var11);
                  var10 = var11;
               }
            }
         }

         StaticLayout var21 = (StaticLayout)this.dynamicItem.getDynamicStaticLayoutText$view_release().get(var12);
         if (var21 != null) {
            var10 = (Bitmap)this.drawTextCache.get(var12);
            if (var10 == null) {
               var21.getPaint().setAntiAlias(true);
               StaticLayout var26;
               if (VERSION.SDK_INT >= 23) {
                  int var9;
                  try {
                     Field var25 = StaticLayout.class.getDeclaredField("mMaximumVisibleLineCount");
                     var25.setAccessible(true);
                     var9 = var25.getInt(var21);
                  } catch (Exception var17) {
                     var9 = Integer.MAX_VALUE;
                  }

                  var26 = Builder.obtain(var21.getText(), 0, var21.getText().length(), var21.getPaint(), var2.getWidth()).setAlignment(var21.getAlignment()).setMaxLines(var9).setEllipsize(TruncateAt.END).build();
               } else {
                  var26 = new StaticLayout(var21.getText(), 0, var21.getText().length(), var21.getPaint(), var2.getWidth(), var21.getAlignment(), var21.getSpacingMultiplier(), var21.getSpacingAdd(), false);
               }

               Intrinsics.checkNotNullExpressionValue(var26, "if (Build.VERSION.SDK_IN… false)\n                }");
               var11 = Bitmap.createBitmap(var2.getWidth(), var2.getHeight(), Config.ARGB_8888);
               if (var11 != null) {
                  Canvas var24 = new Canvas(var11);
                  var24.translate(0.0F, (float)((var2.getHeight() - var26.getHeight()) / 2));
                  var26.draw(var24);
                  var10 = (Bitmap)this.drawTextCache.put(var12, var11);
               }

               var10 = var11;
            }
         }

         if (var10 != null) {
            Paint var22 = this.sharedValues.sharedPaint();
            var22.setAntiAlias(this.getVideoItem().getAntiAlias());
            var22.setAlpha((int)(var3.getFrameEntity().getAlpha() * (double)255));
            if (var3.getFrameEntity().getMaskPath() != null) {
               SVGAPathEntity var19 = var3.getFrameEntity().getMaskPath();
               if (var19 != null) {
                  var1.save();
                  var1.concat(var4);
                  var1.clipRect(0, 0, var2.getWidth(), var2.getHeight());
                  var22.setShader((Shader)(new BitmapShader(var10, TileMode.REPEAT, TileMode.REPEAT)));
                  Path var18 = this.sharedValues.sharedPath();
                  var19.buildPath(var18);
                  var1.drawPath(var18, var22);
                  var1.restore();
               }
            } else {
               var22.setFilterBitmap(this.getVideoItem().getAntiAlias());
               var1.drawBitmap(var10, var4, var22);
            }
         }

      }
   }

   private final boolean isMatteBegin(int var1, List<SGVADrawer.SVGADrawerSprite> var2) {
      Boolean[] var6 = this.beginIndexList;
      boolean var5 = false;
      if (var6 == null) {
         int var4 = ((Collection)var2).size();
         var6 = new Boolean[var4];

         int var3;
         for(var3 = 0; var3 < var4; ++var3) {
            var6[var3] = false;
         }

         Iterator var7 = ((Iterable)var2).iterator();

         for(var3 = 0; var7.hasNext(); ++var3) {
            Object var8 = var7.next();
            if (var3 < 0) {
               CollectionsKt.throwIndexOverflow();
            }

            SGVADrawer.SVGADrawerSprite var13 = (SGVADrawer.SVGADrawerSprite)var8;
            String var9 = var13.getImageKey();
            if (var9 == null || !StringsKt.endsWith$default(var9, ".matte", false, 2, (Object)null)) {
               var9 = var13.getMatteKey();
               if (var9 != null && var9.length() > 0) {
                  SGVADrawer.SVGADrawerSprite var10 = (SGVADrawer.SVGADrawerSprite)var2.get(var3 - 1);
                  if (var10 != null) {
                     CharSequence var14 = (CharSequence)var10.getMatteKey();
                     boolean var12;
                     if (var14 != null && var14.length() != 0) {
                        var12 = false;
                     } else {
                        var12 = true;
                     }

                     if (var12) {
                        var6[var3] = true;
                     } else if (!Intrinsics.areEqual(var10.getMatteKey(), var13.getMatteKey())) {
                        var6[var3] = true;
                     }
                  }
               }
            }
         }

         this.beginIndexList = var6;
      }

      Boolean[] var11 = this.beginIndexList;
      if (var11 != null) {
         var5 = var11[var1];
      }

      return var5;
   }

   private final boolean isMatteEnd(int var1, List<SGVADrawer.SVGADrawerSprite> var2) {
      Boolean[] var7 = this.endIndexList;
      boolean var6 = false;
      if (var7 == null) {
         Collection var9 = (Collection)var2;
         int var4 = var9.size();
         Boolean[] var8 = new Boolean[var4];

         int var3;
         for(var3 = 0; var3 < var4; ++var3) {
            var8[var3] = false;
         }

         Iterator var15 = ((Iterable)var2).iterator();

         int var5;
         for(var3 = 0; var15.hasNext(); var3 = var5) {
            Object var10 = var15.next();
            var5 = var3 + 1;
            if (var3 < 0) {
               CollectionsKt.throwIndexOverflow();
            }

            SGVADrawer.SVGADrawerSprite var16 = (SGVADrawer.SVGADrawerSprite)var10;
            String var11 = var16.getImageKey();
            if (var11 == null || !StringsKt.endsWith$default(var11, ".matte", false, 2, (Object)null)) {
               var11 = var16.getMatteKey();
               if (var11 != null && var11.length() > 0) {
                  if (var3 == var9.size() - 1) {
                     var8[var3] = true;
                  } else {
                     SGVADrawer.SVGADrawerSprite var17 = (SGVADrawer.SVGADrawerSprite)var2.get(var5);
                     if (var17 != null) {
                        CharSequence var12 = (CharSequence)var17.getMatteKey();
                        boolean var14;
                        if (var12 != null && var12.length() != 0) {
                           var14 = false;
                        } else {
                           var14 = true;
                        }

                        if (var14) {
                           var8[var3] = true;
                        } else if (!Intrinsics.areEqual(var17.getMatteKey(), var16.getMatteKey())) {
                           var8[var3] = true;
                        }
                     }
                  }
               }
            }
         }

         this.endIndexList = var8;
      }

      Boolean[] var13 = this.endIndexList;
      if (var13 != null) {
         var6 = var13[var1];
      }

      return var6;
   }

   private final float matrixScale(Matrix var1) {
      var1.getValues(this.matrixScaleTempValues);
      float[] var19 = this.matrixScaleTempValues;
      boolean var18 = false;
      boolean var17;
      if (var19[0] == 0.0F) {
         var17 = true;
      } else {
         var17 = false;
      }

      if (var17) {
         return 0.0F;
      } else {
         double var6 = (double)var19[0];
         double var8 = (double)var19[3];
         double var10 = (double)var19[1];
         double var2 = (double)var19[4];
         var17 = var18;
         if (var6 * var2 == var8 * var10) {
            var17 = true;
         }

         if (var17) {
            return 0.0F;
         } else {
            double var4 = Math.sqrt(var6 * var6 + var8 * var8);
            var6 /= var4;
            var8 /= var4;
            double var14 = var6 * var10 + var8 * var2;
            double var12 = var10 - var6 * var14;
            var14 = var2 - var14 * var8;
            var10 = Math.sqrt(var12 * var12 + var14 * var14);
            var12 /= var10;
            var2 = var4;
            if (var6 * (var14 / var10) < var8 * var12) {
               var2 = -var4;
            }

            float var16;
            if (this.getScaleInfo().getRatioX()) {
               var16 = (float)var2;
            } else {
               var16 = (float)var10;
            }

            return Math.abs(var16);
         }
      }
   }

   private final void playAudio(int var1) {
      Iterator var4 = ((Iterable)this.getVideoItem().getAudioList$view_release()).iterator();

      while(var4.hasNext()) {
         SVGAAudioEntity var3 = (SVGAAudioEntity)var4.next();
         SoundPool var5;
         if (var3.getStartFrame() == var1) {
            var5 = this.getVideoItem().getSoundPool$view_release();
            if (var5 != null) {
               Integer var6 = var3.getSoundID();
               if (var6 != null) {
                  var3.setPlayID(var5.play(((Number)var6).intValue(), 1.0F, 1.0F, 1, 0, 1.0F));
               }
            }
         }

         if (var3.getEndFrame() <= var1) {
            Integer var7 = var3.getPlayID();
            if (var7 != null) {
               int var2 = ((Number)var7).intValue();
               var5 = this.getVideoItem().getSoundPool$view_release();
               if (var5 != null) {
                  var5.stop(var2);
               }
            }

            var3.setPlayID((Integer)null);
         }
      }

   }

   private final Matrix shareFrameMatrix(Matrix var1) {
      Matrix var2 = this.sharedValues.sharedMatrix();
      var2.postScale(this.getScaleInfo().getScaleFx(), this.getScaleInfo().getScaleFy());
      var2.postTranslate(this.getScaleInfo().getTranFx(), this.getScaleInfo().getTranFy());
      var2.preConcat(var1);
      return var2;
   }

   public void drawFrame(Canvas var1, int var2, ImageView.ScaleType var3) {
      Intrinsics.checkNotNullParameter(var1, "canvas");
      Intrinsics.checkNotNullParameter(var3, "scaleType");
      super.drawFrame(var1, var2, var3);
      this.playAudio(var2);
      this.pathCache.onSizeChanged(var1);
      List var12 = this.requestFrameSprites$view_release(var2);
      if (((Collection)var12).size() > 0) {
         Map var8 = (Map)(new LinkedHashMap());
         this.beginIndexList = null;
         this.endIndexList = null;
         String var9 = ((SGVADrawer.SVGADrawerSprite)var12.get(0)).getImageKey();
         boolean var7;
         if (var9 != null) {
            var7 = StringsKt.endsWith$default(var9, ".matte", false, 2, (Object)null);
         } else {
            var7 = false;
         }

         Iterator var13 = ((Iterable)var12).iterator();
         int var6 = -1;
         int var4 = 0;

         while(true) {
            int var5;
            while(true) {
               if (!var13.hasNext()) {
                  this.releaseFrameSprites$view_release(var12);
                  return;
               }

               Object var10 = var13.next();
               var5 = var4 + 1;
               if (var4 < 0) {
                  CollectionsKt.throwIndexOverflow();
               }

               SGVADrawer.SVGADrawerSprite var11 = (SGVADrawer.SVGADrawerSprite)var10;
               String var14 = var11.getImageKey();
               if (var14 != null) {
                  if (!var7 || VERSION.SDK_INT < 21) {
                     this.drawSprite(var11, var1, var2);
                     break;
                  }

                  if (StringsKt.endsWith$default(var14, ".matte", false, 2, (Object)null)) {
                     var8.put(var14, var11);
                     break;
                  }
               }

               if (this.isMatteBegin(var4, var12)) {
                  if (VERSION.SDK_INT >= 21) {
                     var6 = var1.saveLayer(0.0F, 0.0F, (float)var1.getWidth(), (float)var1.getHeight(), (Paint)null);
                  } else {
                     var1.save();
                  }
               }

               this.drawSprite(var11, var1, var2);
               if (this.isMatteEnd(var4, var12)) {
                  SGVADrawer.SVGADrawerSprite var15 = (SGVADrawer.SVGADrawerSprite)var8.get(var11.getMatteKey());
                  if (var15 != null) {
                     this.drawSprite(var15, this.sharedValues.shareMatteCanvas(var1.getWidth(), var1.getHeight()), var2);
                     var1.drawBitmap(this.sharedValues.sharedMatteBitmap(), 0.0F, 0.0F, this.sharedValues.shareMattePaint());
                     if (var6 != -1) {
                        var1.restoreToCount(var6);
                     } else {
                        var1.restore();
                     }
                  }
               }

               var4 = var5;
            }

            var4 = var5;
         }
      }
   }

   public final SVGADynamicEntity getDynamicItem() {
      return this.dynamicItem;
   }

   @Metadata(
      d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0005J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010R*\u0010\u0003\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"},
      d2 = {"Lcom/opensource/svgaplayer/drawer/SVGACanvasDrawer$PathCache;", "", "()V", "cache", "Ljava/util/HashMap;", "Lcom/opensource/svgaplayer/entities/SVGAVideoShapeEntity;", "Landroid/graphics/Path;", "Lkotlin/collections/HashMap;", "canvasHeight", "", "canvasWidth", "buildPath", "shape", "onSizeChanged", "", "canvas", "Landroid/graphics/Canvas;", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class PathCache {
      private final HashMap<SVGAVideoShapeEntity, Path> cache = new HashMap();
      private int canvasHeight;
      private int canvasWidth;

      public final Path buildPath(SVGAVideoShapeEntity var1) {
         Intrinsics.checkNotNullParameter(var1, "shape");
         if (!this.cache.containsKey(var1)) {
            Path var3 = new Path();
            Path var2 = var1.getShapePath();
            if (var2 != null) {
               var3.set(var2);
            }

            ((Map)this.cache).put(var1, var3);
         }

         Object var4 = this.cache.get(var1);
         Intrinsics.checkNotNull(var4);
         return (Path)var4;
      }

      public final void onSizeChanged(Canvas var1) {
         Intrinsics.checkNotNullParameter(var1, "canvas");
         if (this.canvasWidth != var1.getWidth() || this.canvasHeight != var1.getHeight()) {
            this.cache.clear();
         }

         this.canvasWidth = var1.getWidth();
         this.canvasHeight = var1.getHeight();
      }
   }

   @Metadata(
      d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011J\u0006\u0010\u0005\u001a\u00020\u0006J\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\bJ\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\u0006J\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u000eR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"},
      d2 = {"Lcom/opensource/svgaplayer/drawer/SVGACanvasDrawer$ShareValues;", "", "()V", "shareMatteCanvas", "Landroid/graphics/Canvas;", "shareMattePaint", "Landroid/graphics/Paint;", "sharedMatrix", "Landroid/graphics/Matrix;", "sharedMatrix2", "sharedMatteBitmap", "Landroid/graphics/Bitmap;", "sharedPaint", "sharedPath", "Landroid/graphics/Path;", "sharedPath2", "width", "", "height", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class ShareValues {
      private Canvas shareMatteCanvas;
      private final Paint shareMattePaint = new Paint();
      private final Matrix sharedMatrix = new Matrix();
      private final Matrix sharedMatrix2 = new Matrix();
      private Bitmap sharedMatteBitmap;
      private final Paint sharedPaint = new Paint();
      private final Path sharedPath = new Path();
      private final Path sharedPath2 = new Path();

      public final Canvas shareMatteCanvas(int var1, int var2) {
         if (this.shareMatteCanvas == null) {
            this.sharedMatteBitmap = Bitmap.createBitmap(var1, var2, Config.ALPHA_8);
         }

         Bitmap var3 = this.sharedMatteBitmap;
         Intrinsics.checkNotNull(var3);
         return new Canvas(var3);
      }

      public final Paint shareMattePaint() {
         this.shareMattePaint.setXfermode((Xfermode)(new PorterDuffXfermode(Mode.DST_IN)));
         return this.shareMattePaint;
      }

      public final Matrix sharedMatrix() {
         this.sharedMatrix.reset();
         return this.sharedMatrix;
      }

      public final Matrix sharedMatrix2() {
         this.sharedMatrix2.reset();
         return this.sharedMatrix2;
      }

      public final Bitmap sharedMatteBitmap() {
         Bitmap var1 = this.sharedMatteBitmap;
         Objects.requireNonNull(var1, "null cannot be cast to non-null type android.graphics.Bitmap");
         return var1;
      }

      public final Paint sharedPaint() {
         this.sharedPaint.reset();
         return this.sharedPaint;
      }

      public final Path sharedPath() {
         this.sharedPath.reset();
         return this.sharedPath;
      }

      public final Path sharedPath2() {
         this.sharedPath2.reset();
         return this.sharedPath2;
      }
   }
}
