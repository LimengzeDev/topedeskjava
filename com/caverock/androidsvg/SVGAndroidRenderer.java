package com.caverock.androidsvg;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathEffect;
import android.graphics.PathMeasure;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.Bitmap.Config;
import android.graphics.Paint.Cap;
import android.graphics.Paint.Join;
import android.graphics.Paint.Style;
import android.graphics.Path.FillType;
import android.graphics.Shader.TileMode;
import android.os.Build.VERSION;
import android.util.Base64;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.Stack;

public class SVGAndroidRenderer {
   private static int[] $SWITCH_TABLE$com$caverock$androidsvg$PreserveAspectRatio$Alignment;
   private static int[] $SWITCH_TABLE$com$caverock$androidsvg$SVG$Style$FillRule;
   private static int[] $SWITCH_TABLE$com$caverock$androidsvg$SVG$Style$LineCaps;
   private static int[] $SWITCH_TABLE$com$caverock$androidsvg$SVG$Style$LineJoin;
   private static final float BEZIER_ARC_FACTOR = 0.5522848F;
   private static final String DEFAULT_FONT_FAMILY = "sans-serif";
   private static final int LUMINANCE_FACTOR_SHIFT = 15;
   private static final int LUMINANCE_TO_ALPHA_BLUE = 2362;
   private static final int LUMINANCE_TO_ALPHA_GREEN = 23442;
   private static final int LUMINANCE_TO_ALPHA_RED = 6963;
   private static final String TAG = "SVGAndroidRenderer";
   private Stack<Bitmap> bitmapStack;
   private Canvas canvas;
   private Stack<Canvas> canvasStack;
   private SVG.Box canvasViewPort;
   private boolean directRenderingMode;
   private SVG document;
   private float dpi;
   private Stack<Matrix> matrixStack;
   private Stack<SVG.SvgContainer> parentStack;
   private RendererState state;
   private Stack<RendererState> stateStack;

   // $FF: synthetic method
   static int[] $SWITCH_TABLE$com$caverock$androidsvg$PreserveAspectRatio$Alignment() {
      int[] var0 = $SWITCH_TABLE$com$caverock$androidsvg$PreserveAspectRatio$Alignment;
      if (var0 != null) {
         return var0;
      } else {
         var0 = new int[PreserveAspectRatio.Alignment.values().length];

         try {
            var0[PreserveAspectRatio.Alignment.None.ordinal()] = 1;
         } catch (NoSuchFieldError var11) {
         }

         try {
            var0[PreserveAspectRatio.Alignment.XMaxYMax.ordinal()] = 10;
         } catch (NoSuchFieldError var10) {
         }

         try {
            var0[PreserveAspectRatio.Alignment.XMaxYMid.ordinal()] = 7;
         } catch (NoSuchFieldError var9) {
         }

         try {
            var0[PreserveAspectRatio.Alignment.XMaxYMin.ordinal()] = 4;
         } catch (NoSuchFieldError var8) {
         }

         try {
            var0[PreserveAspectRatio.Alignment.XMidYMax.ordinal()] = 9;
         } catch (NoSuchFieldError var7) {
         }

         try {
            var0[PreserveAspectRatio.Alignment.XMidYMid.ordinal()] = 6;
         } catch (NoSuchFieldError var6) {
         }

         try {
            var0[PreserveAspectRatio.Alignment.XMidYMin.ordinal()] = 3;
         } catch (NoSuchFieldError var5) {
         }

         try {
            var0[PreserveAspectRatio.Alignment.XMinYMax.ordinal()] = 8;
         } catch (NoSuchFieldError var4) {
         }

         try {
            var0[PreserveAspectRatio.Alignment.XMinYMid.ordinal()] = 5;
         } catch (NoSuchFieldError var3) {
         }

         try {
            var0[PreserveAspectRatio.Alignment.XMinYMin.ordinal()] = 2;
         } catch (NoSuchFieldError var2) {
         }

         $SWITCH_TABLE$com$caverock$androidsvg$PreserveAspectRatio$Alignment = var0;
         return var0;
      }
   }

   // $FF: synthetic method
   static int[] $SWITCH_TABLE$com$caverock$androidsvg$SVG$Style$FillRule() {
      int[] var0 = $SWITCH_TABLE$com$caverock$androidsvg$SVG$Style$FillRule;
      if (var0 != null) {
         return var0;
      } else {
         var0 = new int[SVG.Style.FillRule.values().length];

         try {
            var0[SVG.Style.FillRule.EvenOdd.ordinal()] = 2;
         } catch (NoSuchFieldError var3) {
         }

         try {
            var0[SVG.Style.FillRule.NonZero.ordinal()] = 1;
         } catch (NoSuchFieldError var2) {
         }

         $SWITCH_TABLE$com$caverock$androidsvg$SVG$Style$FillRule = var0;
         return var0;
      }
   }

   // $FF: synthetic method
   static int[] $SWITCH_TABLE$com$caverock$androidsvg$SVG$Style$LineCaps() {
      int[] var0 = $SWITCH_TABLE$com$caverock$androidsvg$SVG$Style$LineCaps;
      if (var0 != null) {
         return var0;
      } else {
         var0 = new int[SVG.Style.LineCaps.values().length];

         try {
            var0[SVG.Style.LineCaps.Butt.ordinal()] = 1;
         } catch (NoSuchFieldError var4) {
         }

         try {
            var0[SVG.Style.LineCaps.Round.ordinal()] = 2;
         } catch (NoSuchFieldError var3) {
         }

         try {
            var0[SVG.Style.LineCaps.Square.ordinal()] = 3;
         } catch (NoSuchFieldError var2) {
         }

         $SWITCH_TABLE$com$caverock$androidsvg$SVG$Style$LineCaps = var0;
         return var0;
      }
   }

   // $FF: synthetic method
   static int[] $SWITCH_TABLE$com$caverock$androidsvg$SVG$Style$LineJoin() {
      int[] var0 = $SWITCH_TABLE$com$caverock$androidsvg$SVG$Style$LineJoin;
      if (var0 != null) {
         return var0;
      } else {
         var0 = new int[SVG.Style.LineJoin.values().length];

         try {
            var0[SVG.Style.LineJoin.Bevel.ordinal()] = 3;
         } catch (NoSuchFieldError var4) {
         }

         try {
            var0[SVG.Style.LineJoin.Miter.ordinal()] = 1;
         } catch (NoSuchFieldError var3) {
         }

         try {
            var0[SVG.Style.LineJoin.Round.ordinal()] = 2;
         } catch (NoSuchFieldError var2) {
         }

         $SWITCH_TABLE$com$caverock$androidsvg$SVG$Style$LineJoin = var0;
         return var0;
      }
   }

   protected SVGAndroidRenderer(Canvas var1, SVG.Box var2, float var3) {
      this.canvas = var1;
      this.dpi = var3;
      this.canvasViewPort = var2;
   }

   private void addObjectToClip(SVG.GraphicsElement var1, Path var2, Matrix var3) {
      this.updateStyleForElement(this.state, var1);
      if (this.display()) {
         if (this.visible()) {
            if (var1.transform != null) {
               var3.preConcat(var1.transform);
            }

            Path var4;
            if (var1 instanceof SVG.Rect) {
               var4 = this.makePathAndBoundingBox((SVG.Rect)var1);
            } else if (var1 instanceof SVG.Circle) {
               var4 = this.makePathAndBoundingBox((SVG.Circle)var1);
            } else if (var1 instanceof SVG.Ellipse) {
               var4 = this.makePathAndBoundingBox((SVG.Ellipse)var1);
            } else {
               if (!(var1 instanceof SVG.PolyLine)) {
                  return;
               }

               var4 = this.makePathAndBoundingBox((SVG.PolyLine)var1);
            }

            this.checkForClipPath(var1);
            var2.setFillType(var4.getFillType());
            var2.addPath(var4, var3);
         }
      }
   }

   private void addObjectToClip(SVG.Path var1, Path var2, Matrix var3) {
      this.updateStyleForElement(this.state, var1);
      if (this.display()) {
         if (this.visible()) {
            if (var1.transform != null) {
               var3.preConcat(var1.transform);
            }

            Path var4 = (new PathConverter(this, var1.d)).getPath();
            if (var1.boundingBox == null) {
               var1.boundingBox = this.calculatePathBounds(var4);
            }

            this.checkForClipPath(var1);
            var2.setFillType(this.getClipRuleFromState());
            var2.addPath(var4, var3);
         }
      }
   }

   private void addObjectToClip(SVG.SvgObject var1, boolean var2, Path var3, Matrix var4) {
      if (this.display()) {
         this.clipStatePush();
         if (var1 instanceof SVG.Use) {
            if (var2) {
               this.addObjectToClip((SVG.Use)var1, var3, var4);
            } else {
               error("<use> elements inside a <clipPath> cannot reference another <use>");
            }
         } else if (var1 instanceof SVG.Path) {
            this.addObjectToClip((SVG.Path)var1, var3, var4);
         } else if (var1 instanceof SVG.Text) {
            this.addObjectToClip((SVG.Text)var1, var3, var4);
         } else if (var1 instanceof SVG.GraphicsElement) {
            this.addObjectToClip((SVG.GraphicsElement)var1, var3, var4);
         } else {
            error("Invalid %s element found in clipPath definition", var1.getClass().getSimpleName());
         }

         this.clipStatePop();
      }
   }

   private void addObjectToClip(SVG.Text var1, Path var2, Matrix var3) {
      this.updateStyleForElement(this.state, var1);
      if (this.display()) {
         if (var1.transform != null) {
            var3.preConcat(var1.transform);
         }

         List var10 = var1.x;
         float var8 = 0.0F;
         float var4;
         if (var10 != null && var1.x.size() != 0) {
            var4 = ((SVG.Length)var1.x.get(0)).floatValueX(this);
         } else {
            var4 = 0.0F;
         }

         float var5;
         if (var1.y != null && var1.y.size() != 0) {
            var5 = ((SVG.Length)var1.y.get(0)).floatValueY(this);
         } else {
            var5 = 0.0F;
         }

         float var6;
         if (var1.dx != null && var1.dx.size() != 0) {
            var6 = ((SVG.Length)var1.dx.get(0)).floatValueX(this);
         } else {
            var6 = 0.0F;
         }

         float var7 = var8;
         if (var1.dy != null) {
            if (var1.dy.size() == 0) {
               var7 = var8;
            } else {
               var7 = ((SVG.Length)var1.dy.get(0)).floatValueY(this);
            }
         }

         var8 = var4;
         if (this.state.style.textAnchor != SVG.Style.TextAnchor.Start) {
            float var9 = this.calculateTextWidth(var1);
            var8 = var9;
            if (this.state.style.textAnchor == SVG.Style.TextAnchor.Middle) {
               var8 = var9 / 2.0F;
            }

            var8 = var4 - var8;
         }

         if (var1.boundingBox == null) {
            TextBoundsCalculator var11 = new TextBoundsCalculator(this, var8, var5);
            this.enumerateTextSpans(var1, var11);
            var1.boundingBox = new SVG.Box(var11.bbox.left, var11.bbox.top, var11.bbox.width(), var11.bbox.height());
         }

         this.checkForClipPath(var1);
         Path var12 = new Path();
         this.enumerateTextSpans(var1, new PlainTextToPath(this, var8 + var6, var5 + var7, var12));
         var2.setFillType(this.getClipRuleFromState());
         var2.addPath(var12, var3);
      }
   }

   private void addObjectToClip(SVG.Use var1, Path var2, Matrix var3) {
      this.updateStyleForElement(this.state, var1);
      if (this.display()) {
         if (this.visible()) {
            if (var1.transform != null) {
               var3.preConcat(var1.transform);
            }

            SVG.SvgObject var4 = var1.document.resolveIRI(var1.href);
            if (var4 == null) {
               error("Use reference '%s' not found", var1.href);
            } else {
               this.checkForClipPath(var1);
               this.addObjectToClip(var4, false, var2, var3);
            }
         }
      }
   }

   private static void arcTo(float var0, float var1, float var2, float var3, float var4, boolean var5, boolean var6, float var7, float var8, SVG.PathInterface var9) {
      if (var0 != var7 || var1 != var8) {
         if (var2 != 0.0F && var3 != 0.0F) {
            float var38 = Math.abs(var2);
            float var39 = Math.abs(var3);
            double var10 = (double)((float)Math.toRadians((double)var4 % 360.0));
            double var16 = Math.cos(var10);
            double var18 = Math.sin(var10);
            double var12 = (double)(var0 - var7) / 2.0;
            var10 = (double)(var1 - var8) / 2.0;
            double var20 = var16 * var12 + var18 * var10;
            double var22 = -var18 * var12 + var10 * var16;
            var12 = (double)(var38 * var38);
            var10 = (double)(var39 * var39);
            double var24 = var20 * var20;
            double var26 = var22 * var22;
            double var28 = var24 / var12 + var26 / var10;
            double var14 = 1.0;
            var3 = var38;
            var2 = var39;
            if (var28 > 1.0) {
               var3 = var38 * (float)Math.sqrt(var28);
               var2 = var39 * (float)Math.sqrt(var28);
               var12 = (double)(var3 * var3);
               var10 = (double)(var2 * var2);
            }

            int var40;
            if (var5 == var6) {
               var40 = -1;
            } else {
               var40 = 1;
            }

            var28 = (double)var40;
            var26 = var12 * var26;
            var24 = var10 * var24;
            var12 = (var12 * var10 - var26 - var24) / (var26 + var24);
            var10 = var12;
            if (var12 < 0.0) {
               var10 = 0.0;
            }

            var12 = var28 * Math.sqrt(var10);
            double var34 = (double)var3;
            var10 = (double)var2;
            var24 = var34 * var22 / var10 * var12;
            double var30 = var12 * -(var10 * var20 / var34);
            var26 = (double)(var0 + var7) / 2.0;
            var28 = (double)(var1 + var8) / 2.0;
            var12 = (var20 - var24) / var34;
            double var32 = (var22 - var30) / var10;
            var20 = (-var20 - var24) / var34;
            var22 = (-var22 - var30) / var10;
            double var36 = var12 * var12 + var32 * var32;
            var34 = Math.sqrt(var36);
            if (var32 < 0.0) {
               var10 = -1.0;
            } else {
               var10 = 1.0;
            }

            var34 = Math.toDegrees(var10 * Math.acos(var12 / var34));
            var36 = Math.sqrt(var36 * (var20 * var20 + var22 * var22));
            var10 = var14;
            if (var12 * var22 - var32 * var20 < 0.0) {
               var10 = -1.0;
            }

            var12 = Math.toDegrees(var10 * Math.acos((var12 * var20 + var32 * var22) / var36));
            if (!var6 && var12 > 0.0) {
               var10 = var12 - 360.0;
            } else {
               var10 = var12;
               if (var6) {
                  var10 = var12;
                  if (var12 < 0.0) {
                     var10 = var12 + 360.0;
                  }
               }
            }

            float[] var41 = arcToBeziers(var34 % 360.0, var10 % 360.0);
            Matrix var42 = new Matrix();
            var42.postScale(var3, var2);
            var42.postRotate(var4);
            var42.postTranslate((float)(var26 + (var16 * var24 - var18 * var30)), (float)(var28 + var18 * var24 + var16 * var30));
            var42.mapPoints(var41);
            var41[var41.length - 2] = var7;
            var41[var41.length - 1] = var8;

            for(var40 = 0; var40 < var41.length; var40 += 6) {
               var9.cubicTo(var41[var40], var41[var40 + 1], var41[var40 + 2], var41[var40 + 3], var41[var40 + 4], var41[var40 + 5]);
            }

         } else {
            var9.lineTo(var7, var8);
         }
      }
   }

   private static float[] arcToBeziers(double var0, double var2) {
      int var14 = (int)Math.ceil(Math.abs(var2) / 90.0);
      var0 = Math.toRadians(var0);
      float var12 = (float)(Math.toRadians(var2) / (double)var14);
      var2 = (double)var12;
      double var4 = var2 / 2.0;
      var4 = Math.sin(var4) * 1.3333333333333333 / (Math.cos(var4) + 1.0);
      float[] var17 = new float[var14 * 6];
      int var13 = 0;

      int var16;
      for(int var15 = 0; var13 < var14; var15 = var16 + 1) {
         double var8 = (double)((float)var13 * var12) + var0;
         double var6 = Math.cos(var8);
         double var10 = Math.sin(var8);
         var16 = var15 + 1;
         var17[var15] = (float)(var6 - var4 * var10);
         var15 = var16 + 1;
         var17[var16] = (float)(var10 + var6 * var4);
         var8 += var2;
         var6 = Math.cos(var8);
         var8 = Math.sin(var8);
         var16 = var15 + 1;
         var17[var15] = (float)(var4 * var8 + var6);
         var15 = var16 + 1;
         var17[var16] = (float)(var8 - var4 * var6);
         var16 = var15 + 1;
         var17[var15] = (float)var6;
         var17[var16] = (float)var8;
         ++var13;
      }

      return var17;
   }

   private List<MarkerVector> calculateMarkerPositions(SVG.Line var1) {
      float var2;
      if (var1.x1 != null) {
         var2 = var1.x1.floatValueX(this);
      } else {
         var2 = 0.0F;
      }

      float var3;
      if (var1.y1 != null) {
         var3 = var1.y1.floatValueY(this);
      } else {
         var3 = 0.0F;
      }

      float var4;
      if (var1.x2 != null) {
         var4 = var1.x2.floatValueX(this);
      } else {
         var4 = 0.0F;
      }

      float var5;
      if (var1.y2 != null) {
         var5 = var1.y2.floatValueY(this);
      } else {
         var5 = 0.0F;
      }

      ArrayList var8 = new ArrayList(2);
      float var6 = var4 - var2;
      float var7 = var5 - var3;
      var8.add(new MarkerVector(this, var2, var3, var6, var7));
      var8.add(new MarkerVector(this, var4, var5, var6, var7));
      return var8;
   }

   private List<MarkerVector> calculateMarkerPositions(SVG.PolyLine var1) {
      int var5 = var1.points.length;
      int var4 = 2;
      if (var5 < 2) {
         return null;
      } else {
         ArrayList var7 = new ArrayList();
         MarkerVector var6 = new MarkerVector(this, var1.points[0], var1.points[1], 0.0F, 0.0F);
         float var3 = 0.0F;

         float var2;
         for(var2 = 0.0F; var4 < var5; var4 += 2) {
            var3 = var1.points[var4];
            var2 = var1.points[var4 + 1];
            var6.add(var3, var2);
            var7.add(var6);
            var6 = new MarkerVector(this, var3, var2, var3 - var6.x, var2 - var6.y);
         }

         if (var1 instanceof SVG.Polygon) {
            if (var3 != var1.points[0] && var2 != var1.points[1]) {
               var2 = var1.points[0];
               var3 = var1.points[1];
               var6.add(var2, var3);
               var7.add(var6);
               MarkerVector var8 = new MarkerVector(this, var2, var3, var2 - var6.x, var3 - var6.y);
               var8.add((MarkerVector)var7.get(0));
               var7.add(var8);
               var7.set(0, var8);
            }
         } else {
            var7.add(var6);
         }

         return var7;
      }
   }

   private SVG.Box calculatePathBounds(Path var1) {
      RectF var2 = new RectF();
      var1.computeBounds(var2, true);
      return new SVG.Box(var2.left, var2.top, var2.width(), var2.height());
   }

   private float calculateTextWidth(SVG.TextContainer var1) {
      TextWidthCalculator var2 = new TextWidthCalculator(this, (TextWidthCalculator)null);
      this.enumerateTextSpans(var1, var2);
      return var2.x;
   }

   private Matrix calculateViewBoxTransform(SVG.Box var1, SVG.Box var2, PreserveAspectRatio var3) {
      Matrix var10 = new Matrix();
      if (var3 != null && var3.getAlignment() != null) {
         float var4 = var1.width / var2.width;
         float var5 = var1.height / var2.height;
         float var6 = -var2.minX;
         float var7 = -var2.minY;
         if (var3.equals(PreserveAspectRatio.STRETCH)) {
            var10.preTranslate(var1.minX, var1.minY);
            var10.preScale(var4, var5);
            var10.preTranslate(var6, var7);
            return var10;
         }

         if (var3.getScale() == PreserveAspectRatio.Scale.Slice) {
            var4 = Math.max(var4, var5);
         } else {
            var4 = Math.min(var4, var5);
         }

         float var8;
         label47: {
            label46: {
               label45: {
                  var5 = var1.width / var4;
                  var8 = var1.height / var4;
                  int var9 = $SWITCH_TABLE$com$caverock$androidsvg$PreserveAspectRatio$Alignment()[var3.getAlignment().ordinal()];
                  if (var9 != 3) {
                     if (var9 == 4) {
                        break label45;
                     }

                     if (var9 != 6) {
                        if (var9 == 7) {
                           break label45;
                        }

                        if (var9 != 9) {
                           if (var9 != 10) {
                              var5 = var6;
                              break label47;
                           }
                           break label45;
                        }
                     }
                  }

                  var5 = (var2.width - var5) / 2.0F;
                  break label46;
               }

               var5 = var2.width - var5;
            }

            var5 = var6 - var5;
         }

         label32: {
            switch ($SWITCH_TABLE$com$caverock$androidsvg$PreserveAspectRatio$Alignment()[var3.getAlignment().ordinal()]) {
               case 5:
               case 6:
               case 7:
                  var6 = (var2.height - var8) / 2.0F;
                  break;
               case 8:
               case 9:
               case 10:
                  var6 = var2.height - var8;
                  break;
               default:
                  var6 = var7;
                  break label32;
            }

            var6 = var7 - var6;
         }

         var10.preTranslate(var1.minX, var1.minY);
         var10.preScale(var4, var4);
         var10.preTranslate(var5, var6);
      }

      return var10;
   }

   private void checkForClipPath(SVG.SvgElement var1) {
      this.checkForClipPath(var1, var1.boundingBox);
   }

   private void checkForClipPath(SVG.SvgElement var1, SVG.Box var2) {
      if (this.state.style.clipPath != null) {
         SVG.SvgObject var4 = var1.document.resolveIRI(this.state.style.clipPath);
         if (var4 == null) {
            error("ClipPath reference '%s' not found", this.state.style.clipPath);
         } else {
            SVG.ClipPath var8 = (SVG.ClipPath)var4;
            if (var8.children.isEmpty()) {
               this.canvas.clipRect(0, 0, 0, 0);
            } else {
               boolean var3;
               if (var8.clipPathUnitsAreUser != null && !var8.clipPathUnitsAreUser) {
                  var3 = false;
               } else {
                  var3 = true;
               }

               if (var1 instanceof SVG.Group && !var3) {
                  warn("<clipPath clipPathUnits=\"objectBoundingBox\"> is not supported when referenced from container elements (like %s)", var1.getClass().getSimpleName());
               } else {
                  this.clipStatePush();
                  if (!var3) {
                     Matrix var5 = new Matrix();
                     var5.preTranslate(var2.minX, var2.minY);
                     var5.preScale(var2.width, var2.height);
                     this.canvas.concat(var5);
                  }

                  if (var8.transform != null) {
                     this.canvas.concat(var8.transform);
                  }

                  this.state = this.findInheritFromAncestorState(var8);
                  this.checkForClipPath(var8);
                  Path var6 = new Path();
                  Iterator var7 = var8.children.iterator();

                  while(var7.hasNext()) {
                     this.addObjectToClip((SVG.SvgObject)var7.next(), true, var6, new Matrix());
                  }

                  this.canvas.clipPath(var6);
                  this.clipStatePop();
               }
            }
         }
      }
   }

   private void checkForGradiantsAndPatterns(SVG.SvgElement var1) {
      if (this.state.style.fill instanceof SVG.PaintReference) {
         this.decodePaintReference(true, var1.boundingBox, (SVG.PaintReference)this.state.style.fill);
      }

      if (this.state.style.stroke instanceof SVG.PaintReference) {
         this.decodePaintReference(false, var1.boundingBox, (SVG.PaintReference)this.state.style.stroke);
      }

   }

   private Bitmap checkForImageDataURL(String var1) {
      if (!var1.startsWith("data:")) {
         return null;
      } else if (var1.length() < 14) {
         return null;
      } else {
         int var2 = var1.indexOf(44);
         if (var2 != -1 && var2 >= 12) {
            if (!";base64".equals(var1.substring(var2 - 7, var2))) {
               return null;
            } else {
               byte[] var3 = Base64.decode(var1.substring(var2 + 1), 0);
               return BitmapFactory.decodeByteArray(var3, 0, var3.length);
            }
         } else {
            return null;
         }
      }
   }

   private Typeface checkGenericFont(String var1, Integer var2, SVG.Style.FontStyle var3) {
      SVG.Style.FontStyle var6 = SVG.Style.FontStyle.Italic;
      byte var4 = 1;
      boolean var5;
      if (var3 == var6) {
         var5 = true;
      } else {
         var5 = false;
      }

      if (var2 > 500) {
         if (var5) {
            var4 = 3;
         }
      } else if (var5) {
         var4 = 2;
      } else {
         var4 = 0;
      }

      Typeface var7;
      if (var1.equals("serif")) {
         var7 = Typeface.create(Typeface.SERIF, var4);
      } else if (var1.equals("sans-serif")) {
         var7 = Typeface.create(Typeface.SANS_SERIF, var4);
      } else if (var1.equals("monospace")) {
         var7 = Typeface.create(Typeface.MONOSPACE, var4);
      } else if (var1.equals("cursive")) {
         var7 = Typeface.create(Typeface.SANS_SERIF, var4);
      } else if (var1.equals("fantasy")) {
         var7 = Typeface.create(Typeface.SANS_SERIF, var4);
      } else {
         var7 = null;
      }

      return var7;
   }

   private void checkXMLSpaceAttribute(SVG.SvgObject var1) {
      if (var1 instanceof SVG.SvgElementBase) {
         SVG.SvgElementBase var2 = (SVG.SvgElementBase)var1;
         if (var2.spacePreserve != null) {
            this.state.spacePreserve = var2.spacePreserve;
         }

      }
   }

   private int clamp255(float var1) {
      int var3 = (int)(var1 * 256.0F);
      int var2;
      if (var3 < 0) {
         var2 = 0;
      } else {
         var2 = var3;
         if (var3 > 255) {
            var2 = 255;
         }
      }

      return var2;
   }

   private void clipStatePop() {
      this.canvas.restore();
      this.state = (RendererState)this.stateStack.pop();
   }

   private void clipStatePush() {
      this.canvas.save(1);
      this.stateStack.push(this.state);
      this.state = (RendererState)this.state.clone();
   }

   private static void debug(String var0, Object... var1) {
   }

   private void decodePaintReference(boolean var1, SVG.Box var2, SVG.PaintReference var3) {
      SVG.SvgObject var4 = this.document.resolveIRI(var3.href);
      if (var4 == null) {
         String var5;
         if (var1) {
            var5 = "Fill";
         } else {
            var5 = "Stroke";
         }

         error("%s reference '%s' not found", var5, var3.href);
         if (var3.fallback != null) {
            this.setPaintColour(this.state, var1, var3.fallback);
         } else if (var1) {
            this.state.hasFill = false;
         } else {
            this.state.hasStroke = false;
         }

      } else {
         if (var4 instanceof SVG.SvgLinearGradient) {
            this.makeLinearGradiant(var1, var2, (SVG.SvgLinearGradient)var4);
         }

         if (var4 instanceof SVG.SvgRadialGradient) {
            this.makeRadialGradiant(var1, var2, (SVG.SvgRadialGradient)var4);
         }

         if (var4 instanceof SVG.SolidColor) {
            this.setSolidColor(var1, (SVG.SolidColor)var4);
         }

      }
   }

   private boolean display() {
      return this.state.style.display != null ? this.state.style.display : true;
   }

   private void doFilledPath(SVG.SvgElement var1, Path var2) {
      if (this.state.style.fill instanceof SVG.PaintReference) {
         SVG.SvgObject var3 = this.document.resolveIRI(((SVG.PaintReference)this.state.style.fill).href);
         if (var3 instanceof SVG.Pattern) {
            this.fillWithPattern(var1, var2, (SVG.Pattern)var3);
            return;
         }
      }

      this.canvas.drawPath(var2, this.state.fillPaint);
   }

   private void doStroke(Path var1) {
      if (this.state.style.vectorEffect == SVG.Style.VectorEffect.NonScalingStroke) {
         Matrix var2 = this.canvas.getMatrix();
         Path var3 = new Path();
         var1.transform(var2, var3);
         this.canvas.setMatrix(new Matrix());
         Shader var4 = this.state.strokePaint.getShader();
         Matrix var6 = new Matrix();
         if (var4 != null) {
            var4.getLocalMatrix(var6);
            Matrix var5 = new Matrix(var6);
            var5.postConcat(var2);
            var4.setLocalMatrix(var5);
         }

         this.canvas.drawPath(var3, this.state.strokePaint);
         this.canvas.setMatrix(var2);
         if (var4 != null) {
            var4.setLocalMatrix(var6);
         }
      } else {
         this.canvas.drawPath(var1, this.state.strokePaint);
      }

   }

   private void duplicateCanvas() {
      try {
         Bitmap var2 = Bitmap.createBitmap(this.canvas.getWidth(), this.canvas.getHeight(), Config.ARGB_8888);
         this.bitmapStack.push(var2);
         Canvas var1 = new Canvas(var2);
         var1.setMatrix(this.canvas.getMatrix());
         this.canvas = var1;
      } catch (OutOfMemoryError var3) {
         error("Not enough memory to create temporary bitmaps for mask processing");
         throw var3;
      }
   }

   private void enumerateTextSpans(SVG.TextContainer var1, TextProcessor var2) {
      if (this.display()) {
         Iterator var4 = var1.children.iterator();

         for(boolean var3 = true; var4.hasNext(); var3 = false) {
            SVG.SvgObject var5 = (SVG.SvgObject)var4.next();
            if (var5 instanceof SVG.TextSequence) {
               var2.processText(this.textXMLSpaceTransform(((SVG.TextSequence)var5).text, var3, var4.hasNext() ^ true));
            } else {
               this.processTextChild(var5, var2);
            }
         }

      }
   }

   private static void error(String var0, Object... var1) {
      Log.e("SVGAndroidRenderer", String.format(var0, var1));
   }

   private void extractRawText(SVG.TextContainer var1, StringBuilder var2) {
      Iterator var5 = var1.children.iterator();

      for(boolean var3 = true; var5.hasNext(); var3 = false) {
         SVG.SvgObject var4 = (SVG.SvgObject)var5.next();
         if (var4 instanceof SVG.TextContainer) {
            this.extractRawText((SVG.TextContainer)var4, var2);
         } else if (var4 instanceof SVG.TextSequence) {
            var2.append(this.textXMLSpaceTransform(((SVG.TextSequence)var4).text, var3, var5.hasNext() ^ true));
         }
      }

   }

   private void fillInChainedGradientFields(SVG.GradientElement var1, String var2) {
      SVG.SvgObject var3 = var1.document.resolveIRI(var2);
      if (var3 == null) {
         warn("Gradient reference '%s' not found", var2);
      } else if (!(var3 instanceof SVG.GradientElement)) {
         error("Gradient href attributes must point to other gradient elements");
      } else if (var3 == var1) {
         error("Circular reference in gradient href attribute '%s'", var2);
      } else {
         SVG.GradientElement var5 = (SVG.GradientElement)var3;
         if (var1.gradientUnitsAreUser == null) {
            var1.gradientUnitsAreUser = var5.gradientUnitsAreUser;
         }

         if (var1.gradientTransform == null) {
            var1.gradientTransform = var5.gradientTransform;
         }

         if (var1.spreadMethod == null) {
            var1.spreadMethod = var5.spreadMethod;
         }

         if (var1.children.isEmpty()) {
            var1.children = var5.children;
         }

         try {
            if (var1 instanceof SVG.SvgLinearGradient) {
               this.fillInChainedGradientFields((SVG.SvgLinearGradient)var1, (SVG.SvgLinearGradient)var3);
            } else {
               this.fillInChainedGradientFields((SVG.SvgRadialGradient)var1, (SVG.SvgRadialGradient)var3);
            }
         } catch (ClassCastException var4) {
         }

         if (var5.href != null) {
            this.fillInChainedGradientFields(var1, var5.href);
         }

      }
   }

   private void fillInChainedGradientFields(SVG.SvgLinearGradient var1, SVG.SvgLinearGradient var2) {
      if (var1.x1 == null) {
         var1.x1 = var2.x1;
      }

      if (var1.y1 == null) {
         var1.y1 = var2.y1;
      }

      if (var1.x2 == null) {
         var1.x2 = var2.x2;
      }

      if (var1.y2 == null) {
         var1.y2 = var2.y2;
      }

   }

   private void fillInChainedGradientFields(SVG.SvgRadialGradient var1, SVG.SvgRadialGradient var2) {
      if (var1.cx == null) {
         var1.cx = var2.cx;
      }

      if (var1.cy == null) {
         var1.cy = var2.cy;
      }

      if (var1.r == null) {
         var1.r = var2.r;
      }

      if (var1.fx == null) {
         var1.fx = var2.fx;
      }

      if (var1.fy == null) {
         var1.fy = var2.fy;
      }

   }

   private void fillInChainedPatternFields(SVG.Pattern var1, String var2) {
      SVG.SvgObject var3 = var1.document.resolveIRI(var2);
      if (var3 == null) {
         warn("Pattern reference '%s' not found", var2);
      } else if (!(var3 instanceof SVG.Pattern)) {
         error("Pattern href attributes must point to other pattern elements");
      } else if (var3 == var1) {
         error("Circular reference in pattern href attribute '%s'", var2);
      } else {
         SVG.Pattern var4 = (SVG.Pattern)var3;
         if (var1.patternUnitsAreUser == null) {
            var1.patternUnitsAreUser = var4.patternUnitsAreUser;
         }

         if (var1.patternContentUnitsAreUser == null) {
            var1.patternContentUnitsAreUser = var4.patternContentUnitsAreUser;
         }

         if (var1.patternTransform == null) {
            var1.patternTransform = var4.patternTransform;
         }

         if (var1.x == null) {
            var1.x = var4.x;
         }

         if (var1.y == null) {
            var1.y = var4.y;
         }

         if (var1.width == null) {
            var1.width = var4.width;
         }

         if (var1.height == null) {
            var1.height = var4.height;
         }

         if (var1.children.isEmpty()) {
            var1.children = var4.children;
         }

         if (var1.viewBox == null) {
            var1.viewBox = var4.viewBox;
         }

         if (var1.preserveAspectRatio == null) {
            var1.preserveAspectRatio = var4.preserveAspectRatio;
         }

         if (var4.href != null) {
            this.fillInChainedPatternFields(var1, var4.href);
         }

      }
   }

   private void fillWithPattern(SVG.SvgElement var1, Path var2, SVG.Pattern var3) {
      boolean var12;
      if (var3.patternUnitsAreUser != null && var3.patternUnitsAreUser) {
         var12 = true;
      } else {
         var12 = false;
      }

      if (var3.href != null) {
         this.fillInChainedPatternFields(var3, var3.href);
      }

      float var4;
      float var5;
      float var6;
      float var7;
      float var8;
      float var9;
      float var10;
      float var11;
      if (var12) {
         if (var3.x != null) {
            var4 = var3.x.floatValueX(this);
         } else {
            var4 = 0.0F;
         }

         if (var3.y != null) {
            var5 = var3.y.floatValueY(this);
         } else {
            var5 = 0.0F;
         }

         if (var3.width != null) {
            var6 = var3.width.floatValueX(this);
         } else {
            var6 = 0.0F;
         }

         if (var3.height != null) {
            var8 = var3.height.floatValueY(this);
            var7 = var4;
            var4 = var8;
         } else {
            var8 = 0.0F;
            var7 = var4;
            var4 = var8;
         }
      } else {
         if (var3.x != null) {
            var6 = var3.x.floatValue(this, 1.0F);
         } else {
            var6 = 0.0F;
         }

         if (var3.y != null) {
            var4 = var3.y.floatValue(this, 1.0F);
         } else {
            var4 = 0.0F;
         }

         if (var3.width != null) {
            var5 = var3.width.floatValue(this, 1.0F);
         } else {
            var5 = 0.0F;
         }

         if (var3.height != null) {
            var7 = var3.height.floatValue(this, 1.0F);
         } else {
            var7 = 0.0F;
         }

         var8 = var1.boundingBox.minX;
         var8 += var6 * var1.boundingBox.width;
         var11 = var1.boundingBox.minY;
         var10 = var1.boundingBox.height;
         var9 = var1.boundingBox.width;
         var6 = var7 * var1.boundingBox.height;
         var7 = var4 * var10 + var11;
         var5 *= var9;
         var4 = var6;
         var6 = var5;
         var5 = var7;
         var7 = var8;
      }

      if (var6 != 0.0F && var4 != 0.0F) {
         PreserveAspectRatio var15;
         if (var3.preserveAspectRatio != null) {
            var15 = var3.preserveAspectRatio;
         } else {
            var15 = PreserveAspectRatio.LETTERBOX;
         }

         this.statePush();
         this.canvas.clipPath(var2);
         RendererState var18 = new RendererState(this);
         this.updateStyle(var18, SVG.Style.getDefaultStyle());
         var18.style.overflow = false;
         this.state = this.findInheritFromAncestorState(var3, var18);
         SVG.Box var16 = var1.boundingBox;
         SVG.Box var19 = var16;
         if (var3.patternTransform != null) {
            this.canvas.concat(var3.patternTransform);
            Matrix var17 = new Matrix();
            var19 = var16;
            if (var3.patternTransform.invert(var17)) {
               float[] var20 = new float[]{var1.boundingBox.minX, var1.boundingBox.minY, var1.boundingBox.maxX(), var1.boundingBox.minY, var1.boundingBox.maxX(), var1.boundingBox.maxY(), var1.boundingBox.minX, var1.boundingBox.maxY()};
               var17.mapPoints(var20);
               RectF var22 = new RectF(var20[0], var20[1], var20[0], var20[1]);

               for(int var21 = 2; var21 <= 6; var21 += 2) {
                  if (var20[var21] < var22.left) {
                     var22.left = var20[var21];
                  }

                  if (var20[var21] > var22.right) {
                     var22.right = var20[var21];
                  }

                  int var13 = var21 + 1;
                  if (var20[var13] < var22.top) {
                     var22.top = var20[var13];
                  }

                  if (var20[var13] > var22.bottom) {
                     var22.bottom = var20[var13];
                  }
               }

               var19 = new SVG.Box(var22.left, var22.top, var22.right - var22.left, var22.bottom - var22.top);
            }
         }

         var9 = (float)Math.floor((double)((var19.minX - var7) / var6));
         var5 += (float)Math.floor((double)((var19.minY - var5) / var4)) * var4;
         var10 = var19.maxX();
         var11 = var19.maxY();

         for(var19 = new SVG.Box(0.0F, 0.0F, var6, var4); var5 < var11; var5 += var4) {
            for(var8 = var7 + var9 * var6; var8 < var10; var8 += var6) {
               var19.minX = var8;
               var19.minY = var5;
               this.statePush();
               if (!this.state.style.overflow) {
                  this.setClipRect(var19.minX, var19.minY, var19.width, var19.height);
               }

               if (var3.viewBox != null) {
                  this.canvas.concat(this.calculateViewBoxTransform(var19, var3.viewBox, var15));
               } else {
                  if (var3.patternContentUnitsAreUser != null && !var3.patternContentUnitsAreUser) {
                     var12 = false;
                  } else {
                     var12 = true;
                  }

                  this.canvas.translate(var8, var5);
                  if (!var12) {
                     this.canvas.scale(var1.boundingBox.width, var1.boundingBox.height);
                  }
               }

               boolean var14 = this.pushLayer();
               Iterator var23 = var3.children.iterator();

               while(var23.hasNext()) {
                  this.render((SVG.SvgObject)var23.next());
               }

               if (var14) {
                  this.popLayer(var3);
               }

               this.statePop();
            }
         }

         this.statePop();
      }
   }

   private RendererState findInheritFromAncestorState(SVG.SvgObject var1) {
      RendererState var2 = new RendererState(this);
      this.updateStyle(var2, SVG.Style.getDefaultStyle());
      return this.findInheritFromAncestorState(var1, var2);
   }

   private RendererState findInheritFromAncestorState(SVG.SvgObject var1, RendererState var2) {
      ArrayList var3 = new ArrayList();

      while(true) {
         if (var1 instanceof SVG.SvgElementBase) {
            var3.add(0, (SVG.SvgElementBase)var1);
         }

         if (var1.parent == null) {
            Iterator var4 = var3.iterator();

            while(var4.hasNext()) {
               this.updateStyleForElement(var2, (SVG.SvgElementBase)var4.next());
            }

            var2.viewBox = this.document.getRootElement().viewBox;
            if (var2.viewBox == null) {
               var2.viewBox = this.canvasViewPort;
            }

            var2.viewPort = this.canvasViewPort;
            var2.directRendering = this.state.directRendering;
            return var2;
         }

         var1 = (SVG.SvgObject)var1.parent;
      }
   }

   private SVG.Style.TextAnchor getAnchorPosition() {
      if (this.state.style.direction != SVG.Style.TextDirection.LTR && this.state.style.textAnchor != SVG.Style.TextAnchor.Middle) {
         SVG.Style.TextAnchor var1;
         if (this.state.style.textAnchor == SVG.Style.TextAnchor.Start) {
            var1 = SVG.Style.TextAnchor.End;
         } else {
            var1 = SVG.Style.TextAnchor.Start;
         }

         return var1;
      } else {
         return this.state.style.textAnchor;
      }
   }

   private Path.FillType getClipRuleFromState() {
      if (this.state.style.clipRule == null) {
         return FillType.WINDING;
      } else {
         return $SWITCH_TABLE$com$caverock$androidsvg$SVG$Style$FillRule()[this.state.style.clipRule.ordinal()] != 2 ? FillType.WINDING : FillType.EVEN_ODD;
      }
   }

   private Path.FillType getFillTypeFromState() {
      if (this.state.style.fillRule == null) {
         return FillType.WINDING;
      } else {
         return $SWITCH_TABLE$com$caverock$androidsvg$SVG$Style$FillRule()[this.state.style.fillRule.ordinal()] != 2 ? FillType.WINDING : FillType.EVEN_ODD;
      }
   }

   private static void info(String var0, Object... var1) {
      Log.i("SVGAndroidRenderer", String.format(var0, var1));
   }

   private boolean isSpecified(SVG.Style var1, long var2) {
      return (var1.specifiedFlags & var2) != 0L;
   }

   private void makeLinearGradiant(boolean var1, SVG.Box var2, SVG.SvgLinearGradient var3) {
      if (var3.href != null) {
         this.fillInChainedGradientFields((SVG.GradientElement)var3, (String)var3.href);
      }

      Boolean var12 = var3.gradientUnitsAreUser;
      int var10 = 0;
      boolean var9;
      if (var12 != null && var3.gradientUnitsAreUser) {
         var9 = true;
      } else {
         var9 = false;
      }

      RendererState var23 = this.state;
      Paint var24;
      if (var1) {
         var24 = var23.fillPaint;
      } else {
         var24 = var23.strokePaint;
      }

      float var7 = 0.0F;
      float var8 = 0.0F;
      float var4;
      float var5;
      float var6;
      if (var9) {
         SVG.Box var13 = this.getCurrentViewPortInUserUnits();
         if (var3.x1 != null) {
            var4 = var3.x1.floatValueX(this);
         } else {
            var4 = 0.0F;
         }

         if (var3.y1 != null) {
            var5 = var3.y1.floatValueY(this);
         } else {
            var5 = 0.0F;
         }

         if (var3.x2 != null) {
            var6 = var3.x2.floatValueX(this);
         } else {
            var6 = var13.width;
         }

         var7 = var8;
         if (var3.y2 != null) {
            var7 = var3.y2.floatValueY(this);
         }

         var8 = var6;
         var6 = var5;
         var5 = var4;
         var4 = var8;
      } else {
         if (var3.x1 != null) {
            var4 = var3.x1.floatValue(this, 1.0F);
         } else {
            var4 = 0.0F;
         }

         if (var3.y1 != null) {
            var5 = var3.y1.floatValue(this, 1.0F);
         } else {
            var5 = 0.0F;
         }

         if (var3.x2 != null) {
            var6 = var3.x2.floatValue(this, 1.0F);
         } else {
            var6 = 1.0F;
         }

         if (var3.y2 != null) {
            var7 = var3.y2.floatValue(this, 1.0F);
         }

         var8 = var4;
         var4 = var6;
         var6 = var5;
         var5 = var8;
      }

      this.statePush();
      this.state = this.findInheritFromAncestorState(var3);
      Matrix var14 = new Matrix();
      if (!var9) {
         var14.preTranslate(var2.minX, var2.minY);
         var14.preScale(var2.width, var2.height);
      }

      if (var3.gradientTransform != null) {
         var14.preConcat(var3.gradientTransform);
      }

      int var11 = var3.children.size();
      if (var11 == 0) {
         this.statePop();
         if (var1) {
            this.state.hasFill = false;
         } else {
            this.state.hasStroke = false;
         }

      } else {
         int[] var16 = new int[var11];
         float[] var15 = new float[var11];
         var8 = -1.0F;
         Iterator var17 = var3.children.iterator();
         int var22 = var10;

         while(var17.hasNext()) {
            SVG.Stop var18 = (SVG.Stop)((SVG.SvgObject)var17.next());
            if (var22 != 0 && !(var18.offset >= var8)) {
               var15[var22] = var8;
            } else {
               var15[var22] = var18.offset;
               var8 = var18.offset;
            }

            this.statePush();
            this.updateStyleForElement(this.state, var18);
            SVG.Colour var25 = (SVG.Colour)this.state.style.stopColor;
            SVG.Colour var19 = var25;
            if (var25 == null) {
               var19 = SVG.Colour.BLACK;
            }

            var10 = this.clamp255(this.state.style.stopOpacity);
            var16[var22] = var19.colour | var10 << 24;
            ++var22;
            this.statePop();
         }

         if ((var5 != var4 || var6 != var7) && var11 != 1) {
            Shader.TileMode var26 = TileMode.CLAMP;
            Shader.TileMode var20 = var26;
            if (var3.spreadMethod != null) {
               if (var3.spreadMethod == SVG.GradientSpread.reflect) {
                  var20 = TileMode.MIRROR;
               } else {
                  var20 = var26;
                  if (var3.spreadMethod == SVG.GradientSpread.repeat) {
                     var20 = TileMode.REPEAT;
                  }
               }
            }

            this.statePop();
            LinearGradient var21 = new LinearGradient(var5, var6, var4, var7, var16, var15, var20);
            var21.setLocalMatrix(var14);
            var24.setShader(var21);
         } else {
            this.statePop();
            var24.setColor(var16[var11 - 1]);
         }
      }
   }

   private Path makePathAndBoundingBox(SVG.Circle var1) {
      SVG.Length var12 = var1.cx;
      float var3 = 0.0F;
      float var2;
      if (var12 != null) {
         var2 = var1.cx.floatValueX(this);
      } else {
         var2 = 0.0F;
      }

      if (var1.cy != null) {
         var3 = var1.cy.floatValueY(this);
      }

      float var8 = var1.r.floatValue(this);
      float var5 = var2 - var8;
      float var4 = var3 - var8;
      float var7 = var2 + var8;
      float var6 = var3 + var8;
      float var9;
      if (var1.boundingBox == null) {
         var9 = 2.0F * var8;
         var1.boundingBox = new SVG.Box(var5, var4, var9, var9);
      }

      float var10 = 0.5522848F * var8;
      Path var13 = new Path();
      var13.moveTo(var2, var4);
      float var11 = var2 + var10;
      var9 = var3 - var10;
      var13.cubicTo(var11, var4, var7, var9, var7, var3);
      var8 = var3 + var10;
      var13.cubicTo(var7, var8, var11, var6, var2, var6);
      var7 = var2 - var10;
      var13.cubicTo(var7, var6, var5, var8, var5, var3);
      var13.cubicTo(var5, var9, var7, var4, var2, var4);
      var13.close();
      return var13;
   }

   private Path makePathAndBoundingBox(SVG.Ellipse var1) {
      SVG.Length var12 = var1.cx;
      float var3 = 0.0F;
      float var2;
      if (var12 != null) {
         var2 = var1.cx.floatValueX(this);
      } else {
         var2 = 0.0F;
      }

      if (var1.cy != null) {
         var3 = var1.cy.floatValueY(this);
      }

      float var9 = var1.rx.floatValueX(this);
      float var8 = var1.ry.floatValueY(this);
      float var4 = var2 - var9;
      float var5 = var3 - var8;
      float var7 = var2 + var9;
      float var6 = var3 + var8;
      if (var1.boundingBox == null) {
         var1.boundingBox = new SVG.Box(var4, var5, var9 * 2.0F, 2.0F * var8);
      }

      var9 *= 0.5522848F;
      float var11 = 0.5522848F * var8;
      Path var13 = new Path();
      var13.moveTo(var2, var5);
      float var10 = var2 + var9;
      var8 = var3 - var11;
      var13.cubicTo(var10, var5, var7, var8, var7, var3);
      var11 += var3;
      var13.cubicTo(var7, var11, var10, var6, var2, var6);
      var7 = var2 - var9;
      var13.cubicTo(var7, var6, var4, var11, var4, var3);
      var13.cubicTo(var4, var8, var7, var5, var2, var5);
      var13.close();
      return var13;
   }

   private Path makePathAndBoundingBox(SVG.Line var1) {
      SVG.Length var6 = var1.x1;
      float var5 = 0.0F;
      float var2;
      if (var6 == null) {
         var2 = 0.0F;
      } else {
         var2 = var1.x1.floatValueX(this);
      }

      float var3;
      if (var1.y1 == null) {
         var3 = 0.0F;
      } else {
         var3 = var1.y1.floatValueY(this);
      }

      float var4;
      if (var1.x2 == null) {
         var4 = 0.0F;
      } else {
         var4 = var1.x2.floatValueX(this);
      }

      if (var1.y2 != null) {
         var5 = var1.y2.floatValueY(this);
      }

      if (var1.boundingBox == null) {
         var1.boundingBox = new SVG.Box(Math.min(var2, var3), Math.min(var3, var5), Math.abs(var4 - var2), Math.abs(var5 - var3));
      }

      Path var7 = new Path();
      var7.moveTo(var2, var3);
      var7.lineTo(var4, var5);
      return var7;
   }

   private Path makePathAndBoundingBox(SVG.PolyLine var1) {
      Path var3 = new Path();
      var3.moveTo(var1.points[0], var1.points[1]);

      for(int var2 = 2; var2 < var1.points.length; var2 += 2) {
         var3.lineTo(var1.points[var2], var1.points[var2 + 1]);
      }

      if (var1 instanceof SVG.Polygon) {
         var3.close();
      }

      if (var1.boundingBox == null) {
         var1.boundingBox = this.calculatePathBounds(var3);
      }

      var3.setFillType(this.getClipRuleFromState());
      return var3;
   }

   private Path makePathAndBoundingBox(SVG.Rect var1) {
      float var2;
      float var3;
      if (var1.rx == null && var1.ry == null) {
         var2 = 0.0F;
         var3 = 0.0F;
      } else {
         label50: {
            if (var1.rx == null) {
               var2 = var1.ry.floatValueY(this);
            } else {
               if (var1.ry != null) {
                  var2 = var1.rx.floatValueX(this);
                  var3 = var1.ry.floatValueY(this);
                  break label50;
               }

               var2 = var1.rx.floatValueX(this);
            }

            var3 = var2;
         }
      }

      float var5 = Math.min(var2, var1.width.floatValueX(this) / 2.0F);
      float var4 = Math.min(var3, var1.height.floatValueY(this) / 2.0F);
      if (var1.x != null) {
         var2 = var1.x.floatValueX(this);
      } else {
         var2 = 0.0F;
      }

      if (var1.y != null) {
         var3 = var1.y.floatValueY(this);
      } else {
         var3 = 0.0F;
      }

      float var6 = var1.width.floatValueX(this);
      float var7 = var1.height.floatValueY(this);
      if (var1.boundingBox == null) {
         var1.boundingBox = new SVG.Box(var2, var3, var6, var7);
      }

      var6 += var2;
      var7 += var3;
      Path var14 = new Path();
      if (var5 != 0.0F && var4 != 0.0F) {
         float var13 = var5 * 0.5522848F;
         float var11 = 0.5522848F * var4;
         float var8 = var3 + var4;
         var14.moveTo(var2, var8);
         float var12 = var8 - var11;
         float var9 = var2 + var5;
         float var10 = var9 - var13;
         var14.cubicTo(var2, var12, var10, var3, var9, var3);
         var5 = var6 - var5;
         var14.lineTo(var5, var3);
         var13 += var5;
         var14.cubicTo(var13, var3, var6, var12, var6, var8);
         var3 = var7 - var4;
         var14.lineTo(var6, var3);
         var4 = var3 + var11;
         var14.cubicTo(var6, var4, var13, var7, var5, var7);
         var14.lineTo(var9, var7);
         var14.cubicTo(var10, var7, var2, var4, var2, var3);
         var14.lineTo(var2, var8);
      } else {
         var14.moveTo(var2, var3);
         var14.lineTo(var6, var3);
         var14.lineTo(var6, var7);
         var14.lineTo(var2, var7);
         var14.lineTo(var2, var3);
      }

      var14.close();
      return var14;
   }

   private void makeRadialGradiant(boolean var1, SVG.Box var2, SVG.SvgRadialGradient var3) {
      if (var3.href != null) {
         this.fillInChainedGradientFields((SVG.GradientElement)var3, (String)var3.href);
      }

      Boolean var11 = var3.gradientUnitsAreUser;
      int var9 = 0;
      boolean var8;
      if (var11 != null && var3.gradientUnitsAreUser) {
         var8 = true;
      } else {
         var8 = false;
      }

      RendererState var22 = this.state;
      Paint var23;
      if (var1) {
         var23 = var22.fillPaint;
      } else {
         var23 = var22.strokePaint;
      }

      float var4;
      float var5;
      float var6;
      float var7;
      if (var8) {
         SVG.Length var12 = new SVG.Length(50.0F, SVG.Unit.percent);
         if (var3.cx != null) {
            var4 = var3.cx.floatValueX(this);
         } else {
            var4 = var12.floatValueX(this);
         }

         if (var3.cy != null) {
            var5 = var3.cy.floatValueY(this);
         } else {
            var5 = var12.floatValueY(this);
         }

         if (var3.r != null) {
            var12 = var3.r;
         }

         var7 = var12.floatValue(this);
         var6 = var5;
         var5 = var4;
         var4 = var7;
      } else {
         if (var3.cx != null) {
            var5 = var3.cx.floatValue(this, 1.0F);
         } else {
            var5 = 0.5F;
         }

         if (var3.cy != null) {
            var4 = var3.cy.floatValue(this, 1.0F);
         } else {
            var4 = 0.5F;
         }

         if (var3.r != null) {
            var6 = var3.r.floatValue(this, 1.0F);
         } else {
            var6 = 0.5F;
         }

         var7 = var6;
         var6 = var4;
         var4 = var7;
      }

      this.statePush();
      this.state = this.findInheritFromAncestorState(var3);
      Matrix var13 = new Matrix();
      if (!var8) {
         var13.preTranslate(var2.minX, var2.minY);
         var13.preScale(var2.width, var2.height);
      }

      if (var3.gradientTransform != null) {
         var13.preConcat(var3.gradientTransform);
      }

      int var10 = var3.children.size();
      if (var10 == 0) {
         this.statePop();
         if (var1) {
            this.state.hasFill = false;
         } else {
            this.state.hasStroke = false;
         }

      } else {
         int[] var15 = new int[var10];
         float[] var14 = new float[var10];
         var7 = -1.0F;
         Iterator var16 = var3.children.iterator();
         int var21 = var9;

         while(var16.hasNext()) {
            SVG.Stop var17 = (SVG.Stop)((SVG.SvgObject)var16.next());
            if (var21 != 0 && !(var17.offset >= var7)) {
               var14[var21] = var7;
            } else {
               var14[var21] = var17.offset;
               var7 = var17.offset;
            }

            this.statePush();
            this.updateStyleForElement(this.state, var17);
            SVG.Colour var24 = (SVG.Colour)this.state.style.stopColor;
            SVG.Colour var18 = var24;
            if (var24 == null) {
               var18 = SVG.Colour.BLACK;
            }

            var9 = this.clamp255(this.state.style.stopOpacity);
            var15[var21] = var18.colour | var9 << 24;
            ++var21;
            this.statePop();
         }

         if (var4 != 0.0F && var10 != 1) {
            Shader.TileMode var25 = TileMode.CLAMP;
            Shader.TileMode var19 = var25;
            if (var3.spreadMethod != null) {
               if (var3.spreadMethod == SVG.GradientSpread.reflect) {
                  var19 = TileMode.MIRROR;
               } else {
                  var19 = var25;
                  if (var3.spreadMethod == SVG.GradientSpread.repeat) {
                     var19 = TileMode.REPEAT;
                  }
               }
            }

            this.statePop();
            RadialGradient var20 = new RadialGradient(var5, var6, var4, var15, var14, var19);
            var20.setLocalMatrix(var13);
            var23.setShader(var20);
         } else {
            this.statePop();
            var23.setColor(var15[var10 - 1]);
         }
      }
   }

   private void parentPop() {
      this.parentStack.pop();
      this.matrixStack.pop();
   }

   private void parentPush(SVG.SvgContainer var1) {
      this.parentStack.push(var1);
      this.matrixStack.push(this.canvas.getMatrix());
   }

   private void popLayer(SVG.SvgElement var1) {
      if (this.state.style.mask != null && this.state.directRendering) {
         SVG.SvgObject var2 = this.document.resolveIRI(this.state.style.mask);
         this.duplicateCanvas();
         this.renderMask((SVG.Mask)var2, var1);
         Bitmap var4 = this.processMaskBitmaps();
         Canvas var3 = (Canvas)this.canvasStack.pop();
         this.canvas = var3;
         var3.save();
         this.canvas.setMatrix(new Matrix());
         this.canvas.drawBitmap(var4, 0.0F, 0.0F, this.state.fillPaint);
         var4.recycle();
         this.canvas.restore();
      }

      this.statePop();
   }

   private Bitmap processMaskBitmaps() {
      Bitmap var8 = (Bitmap)this.bitmapStack.pop();
      Bitmap var9 = (Bitmap)this.bitmapStack.pop();
      int var3 = var8.getWidth();
      int var4 = var8.getHeight();
      int[] var7 = new int[var3];
      int[] var10 = new int[var3];

      for(int var1 = 0; var1 < var4; ++var1) {
         var8.getPixels(var7, 0, var3, 0, var1, var3, 1);
         var9.getPixels(var10, 0, var3, 0, var1, var3, 1);

         for(int var2 = 0; var2 < var3; ++var2) {
            int var5 = var7[var2];
            int var6 = var5 >> 24 & 255;
            if (var6 == 0) {
               var10[var2] = 0;
            } else {
               var5 = ((var5 >> 16 & 255) * 6963 + (var5 >> 8 & 255) * 23442 + (var5 & 255) * 2362) * var6 / 8355840;
               var6 = var10[var2];
               var10[var2] = var6 & 16777215 | (var6 >> 24 & 255) * var5 / 255 << 24;
            }
         }

         var9.setPixels(var10, 0, var3, 0, var1, var3, 1);
      }

      var8.recycle();
      return var9;
   }

   private void processTextChild(SVG.SvgObject var1, TextProcessor var2) {
      if (var2.doTextContainer((SVG.TextContainer)var1)) {
         if (var1 instanceof SVG.TextPath) {
            this.statePush();
            this.renderTextPath((SVG.TextPath)var1);
            this.statePop();
         } else if (var1 instanceof SVG.TSpan) {
            debug("TSpan render");
            this.statePush();
            SVG.TSpan var10 = (SVG.TSpan)var1;
            this.updateStyleForElement(this.state, var10);
            if (this.display()) {
               boolean var8 = var2 instanceof PlainTextDrawer;
               float var5 = 0.0F;
               float var7 = 0.0F;
               float var3;
               float var4;
               float var6;
               if (var8) {
                  if (var10.x != null && var10.x.size() != 0) {
                     var5 = ((SVG.Length)var10.x.get(0)).floatValueX(this);
                  } else {
                     var5 = ((PlainTextDrawer)var2).x;
                  }

                  if (var10.y != null && var10.y.size() != 0) {
                     var3 = ((SVG.Length)var10.y.get(0)).floatValueY(this);
                  } else {
                     var3 = ((PlainTextDrawer)var2).y;
                  }

                  if (var10.dx != null && var10.dx.size() != 0) {
                     var4 = ((SVG.Length)var10.dx.get(0)).floatValueX(this);
                  } else {
                     var4 = 0.0F;
                  }

                  var6 = var7;
                  if (var10.dy != null) {
                     if (var10.dy.size() == 0) {
                        var6 = var7;
                     } else {
                        var6 = ((SVG.Length)var10.dy.get(0)).floatValueY(this);
                     }
                  }
               } else {
                  var6 = 0.0F;
                  var3 = 0.0F;
                  var4 = 0.0F;
               }

               this.checkForGradiantsAndPatterns((SVG.SvgElement)var10.getTextRoot());
               if (var8) {
                  PlainTextDrawer var9 = (PlainTextDrawer)var2;
                  var9.x = var5 + var4;
                  var9.y = var3 + var6;
               }

               var8 = this.pushLayer();
               this.enumerateTextSpans(var10, var2);
               if (var8) {
                  this.popLayer(var10);
               }
            }

            this.statePop();
         } else if (var1 instanceof SVG.TRef) {
            this.statePush();
            SVG.TRef var11 = (SVG.TRef)var1;
            this.updateStyleForElement(this.state, var11);
            if (this.display()) {
               this.checkForGradiantsAndPatterns((SVG.SvgElement)var11.getTextRoot());
               var1 = var1.document.resolveIRI(var11.href);
               if (var1 != null && var1 instanceof SVG.TextContainer) {
                  StringBuilder var12 = new StringBuilder();
                  this.extractRawText((SVG.TextContainer)var1, var12);
                  if (var12.length() > 0) {
                     var2.processText(var12.toString());
                  }
               } else {
                  error("Tref reference '%s' not found", var11.href);
               }
            }

            this.statePop();
         }

      }
   }

   private boolean pushLayer() {
      if (!this.requiresCompositing()) {
         return false;
      } else {
         this.canvas.saveLayerAlpha((RectF)null, this.clamp255(this.state.style.opacity), 4);
         this.stateStack.push(this.state);
         RendererState var1 = (RendererState)this.state.clone();
         this.state = var1;
         if (var1.style.mask != null && this.state.directRendering) {
            SVG.SvgObject var2 = this.document.resolveIRI(this.state.style.mask);
            if (var2 != null && var2 instanceof SVG.Mask) {
               this.canvasStack.push(this.canvas);
               this.duplicateCanvas();
            } else {
               error("Mask reference '%s' not found", this.state.style.mask);
               this.state.style.mask = null;
            }
         }

         return true;
      }
   }

   private void render(SVG.Circle var1) {
      debug("Circle render");
      if (var1.r != null && !var1.r.isZero()) {
         this.updateStyleForElement(this.state, var1);
         if (!this.display()) {
            return;
         }

         if (!this.visible()) {
            return;
         }

         if (var1.transform != null) {
            this.canvas.concat(var1.transform);
         }

         Path var3 = this.makePathAndBoundingBox(var1);
         this.updateParentBoundingBox(var1);
         this.checkForGradiantsAndPatterns(var1);
         this.checkForClipPath(var1);
         boolean var2 = this.pushLayer();
         if (this.state.hasFill) {
            this.doFilledPath(var1, var3);
         }

         if (this.state.hasStroke) {
            this.doStroke(var3);
         }

         if (var2) {
            this.popLayer(var1);
         }
      }

   }

   private void render(SVG.Ellipse var1) {
      debug("Ellipse render");
      if (var1.rx != null && var1.ry != null && !var1.rx.isZero() && !var1.ry.isZero()) {
         this.updateStyleForElement(this.state, var1);
         if (!this.display()) {
            return;
         }

         if (!this.visible()) {
            return;
         }

         if (var1.transform != null) {
            this.canvas.concat(var1.transform);
         }

         Path var3 = this.makePathAndBoundingBox(var1);
         this.updateParentBoundingBox(var1);
         this.checkForGradiantsAndPatterns(var1);
         this.checkForClipPath(var1);
         boolean var2 = this.pushLayer();
         if (this.state.hasFill) {
            this.doFilledPath(var1, var3);
         }

         if (this.state.hasStroke) {
            this.doStroke(var3);
         }

         if (var2) {
            this.popLayer(var1);
         }
      }

   }

   private void render(SVG.Group var1) {
      debug("Group render");
      this.updateStyleForElement(this.state, var1);
      if (this.display()) {
         if (var1.transform != null) {
            this.canvas.concat(var1.transform);
         }

         this.checkForClipPath(var1);
         boolean var2 = this.pushLayer();
         this.renderChildren(var1, true);
         if (var2) {
            this.popLayer(var1);
         }

         this.updateParentBoundingBox(var1);
      }
   }

   private void render(SVG.Image var1) {
      debug("Image render");
      if (var1.width != null && !var1.width.isZero() && var1.height != null && !var1.height.isZero()) {
         if (var1.href == null) {
            return;
         }

         PreserveAspectRatio var7;
         if (var1.preserveAspectRatio != null) {
            var7 = var1.preserveAspectRatio;
         } else {
            var7 = PreserveAspectRatio.LETTERBOX;
         }

         Bitmap var9 = this.checkForImageDataURL(var1.href);
         Bitmap var8 = var9;
         if (var9 == null) {
            SVGExternalFileResolver var10 = this.document.getFileResolver();
            if (var10 == null) {
               return;
            }

            var8 = var10.resolveImage(var1.href);
         }

         if (var8 == null) {
            error("Could not locate image '%s'", var1.href);
            return;
         }

         this.updateStyleForElement(this.state, var1);
         if (!this.display()) {
            return;
         }

         if (!this.visible()) {
            return;
         }

         if (var1.transform != null) {
            this.canvas.concat(var1.transform);
         }

         float var2;
         if (var1.x != null) {
            var2 = var1.x.floatValueX(this);
         } else {
            var2 = 0.0F;
         }

         float var3;
         if (var1.y != null) {
            var3 = var1.y.floatValueY(this);
         } else {
            var3 = 0.0F;
         }

         float var5 = var1.width.floatValueX(this);
         float var4 = var1.height.floatValueX(this);
         this.state.viewPort = new SVG.Box(var2, var3, var5, var4);
         if (!this.state.style.overflow) {
            this.setClipRect(this.state.viewPort.minX, this.state.viewPort.minY, this.state.viewPort.width, this.state.viewPort.height);
         }

         var1.boundingBox = new SVG.Box(0.0F, 0.0F, (float)var8.getWidth(), (float)var8.getHeight());
         this.canvas.concat(this.calculateViewBoxTransform(this.state.viewPort, var1.boundingBox, var7));
         this.updateParentBoundingBox(var1);
         this.checkForClipPath(var1);
         boolean var6 = this.pushLayer();
         this.viewportFill();
         this.canvas.drawBitmap(var8, 0.0F, 0.0F, this.state.fillPaint);
         if (var6) {
            this.popLayer(var1);
         }
      }

   }

   private void render(SVG.Line var1) {
      debug("Line render");
      this.updateStyleForElement(this.state, var1);
      if (this.display()) {
         if (this.visible()) {
            if (this.state.hasStroke) {
               if (var1.transform != null) {
                  this.canvas.concat(var1.transform);
               }

               Path var3 = this.makePathAndBoundingBox(var1);
               this.updateParentBoundingBox(var1);
               this.checkForGradiantsAndPatterns(var1);
               this.checkForClipPath(var1);
               boolean var2 = this.pushLayer();
               this.doStroke(var3);
               this.renderMarkers(var1);
               if (var2) {
                  this.popLayer(var1);
               }

            }
         }
      }
   }

   private void render(SVG.Path var1) {
      debug("Path render");
      this.updateStyleForElement(this.state, var1);
      if (this.display()) {
         if (this.visible()) {
            if (this.state.hasStroke || this.state.hasFill) {
               if (var1.transform != null) {
                  this.canvas.concat(var1.transform);
               }

               Path var3 = (new PathConverter(this, var1.d)).getPath();
               if (var1.boundingBox == null) {
                  var1.boundingBox = this.calculatePathBounds(var3);
               }

               this.updateParentBoundingBox(var1);
               this.checkForGradiantsAndPatterns(var1);
               this.checkForClipPath(var1);
               boolean var2 = this.pushLayer();
               if (this.state.hasFill) {
                  var3.setFillType(this.getFillTypeFromState());
                  this.doFilledPath(var1, var3);
               }

               if (this.state.hasStroke) {
                  this.doStroke(var3);
               }

               this.renderMarkers(var1);
               if (var2) {
                  this.popLayer(var1);
               }

            }
         }
      }
   }

   private void render(SVG.PolyLine var1) {
      debug("PolyLine render");
      this.updateStyleForElement(this.state, var1);
      if (this.display()) {
         if (this.visible()) {
            if (this.state.hasStroke || this.state.hasFill) {
               if (var1.transform != null) {
                  this.canvas.concat(var1.transform);
               }

               if (var1.points.length >= 2) {
                  Path var3 = this.makePathAndBoundingBox(var1);
                  this.updateParentBoundingBox(var1);
                  this.checkForGradiantsAndPatterns(var1);
                  this.checkForClipPath(var1);
                  boolean var2 = this.pushLayer();
                  if (this.state.hasFill) {
                     this.doFilledPath(var1, var3);
                  }

                  if (this.state.hasStroke) {
                     this.doStroke(var3);
                  }

                  this.renderMarkers(var1);
                  if (var2) {
                     this.popLayer(var1);
                  }

               }
            }
         }
      }
   }

   private void render(SVG.Polygon var1) {
      debug("Polygon render");
      this.updateStyleForElement(this.state, var1);
      if (this.display()) {
         if (this.visible()) {
            if (this.state.hasStroke || this.state.hasFill) {
               if (var1.transform != null) {
                  this.canvas.concat(var1.transform);
               }

               if (var1.points.length >= 2) {
                  Path var3 = this.makePathAndBoundingBox((SVG.PolyLine)var1);
                  this.updateParentBoundingBox(var1);
                  this.checkForGradiantsAndPatterns(var1);
                  this.checkForClipPath(var1);
                  boolean var2 = this.pushLayer();
                  if (this.state.hasFill) {
                     this.doFilledPath(var1, var3);
                  }

                  if (this.state.hasStroke) {
                     this.doStroke(var3);
                  }

                  this.renderMarkers(var1);
                  if (var2) {
                     this.popLayer(var1);
                  }

               }
            }
         }
      }
   }

   private void render(SVG.Rect var1) {
      debug("Rect render");
      if (var1.width != null && var1.height != null && !var1.width.isZero() && !var1.height.isZero()) {
         this.updateStyleForElement(this.state, var1);
         if (!this.display()) {
            return;
         }

         if (!this.visible()) {
            return;
         }

         if (var1.transform != null) {
            this.canvas.concat(var1.transform);
         }

         Path var3 = this.makePathAndBoundingBox(var1);
         this.updateParentBoundingBox(var1);
         this.checkForGradiantsAndPatterns(var1);
         this.checkForClipPath(var1);
         boolean var2 = this.pushLayer();
         if (this.state.hasFill) {
            this.doFilledPath(var1, var3);
         }

         if (this.state.hasStroke) {
            this.doStroke(var3);
         }

         if (var2) {
            this.popLayer(var1);
         }
      }

   }

   private void render(SVG.Svg var1) {
      this.render(var1, var1.width, var1.height);
   }

   private void render(SVG.Svg var1, SVG.Length var2, SVG.Length var3) {
      this.render(var1, var2, var3, var1.viewBox, var1.preserveAspectRatio);
   }

   private void render(SVG.Svg var1, SVG.Length var2, SVG.Length var3, SVG.Box var4, PreserveAspectRatio var5) {
      debug("Svg render");
      if ((var2 == null || !var2.isZero()) && (var3 == null || !var3.isZero())) {
         PreserveAspectRatio var11 = var5;
         if (var5 == null) {
            if (var1.preserveAspectRatio != null) {
               var11 = var1.preserveAspectRatio;
            } else {
               var11 = PreserveAspectRatio.LETTERBOX;
            }
         }

         this.updateStyleForElement(this.state, var1);
         if (this.display()) {
            SVG.SvgContainer var12 = var1.parent;
            float var8 = 0.0F;
            float var7 = 0.0F;
            float var6;
            if (var12 != null) {
               if (var1.x != null) {
                  var6 = var1.x.floatValueX(this);
               } else {
                  var6 = 0.0F;
               }

               if (var1.y != null) {
                  var7 = var1.y.floatValueY(this);
               }

               var8 = var6;
               var6 = var7;
               var7 = var8;
            } else {
               var6 = 0.0F;
               var7 = var8;
            }

            SVG.Box var13 = this.getCurrentViewPortInUserUnits();
            if (var2 != null) {
               var8 = var2.floatValueX(this);
            } else {
               var8 = var13.width;
            }

            float var9;
            if (var3 != null) {
               var9 = var3.floatValueY(this);
            } else {
               var9 = var13.height;
            }

            this.state.viewPort = new SVG.Box(var7, var6, var8, var9);
            if (!this.state.style.overflow) {
               this.setClipRect(this.state.viewPort.minX, this.state.viewPort.minY, this.state.viewPort.width, this.state.viewPort.height);
            }

            this.checkForClipPath(var1, this.state.viewPort);
            if (var4 != null) {
               this.canvas.concat(this.calculateViewBoxTransform(this.state.viewPort, var4, var11));
               this.state.viewBox = var1.viewBox;
            } else {
               this.canvas.translate(var7, var6);
            }

            boolean var10 = this.pushLayer();
            this.viewportFill();
            this.renderChildren(var1, true);
            if (var10) {
               this.popLayer(var1);
            }

            this.updateParentBoundingBox(var1);
         }
      }
   }

   private void render(SVG.SvgObject var1) {
      if (!(var1 instanceof SVG.NotDirectlyRendered)) {
         this.statePush();
         this.checkXMLSpaceAttribute(var1);
         if (var1 instanceof SVG.Svg) {
            this.render((SVG.Svg)var1);
         } else if (var1 instanceof SVG.Use) {
            this.render((SVG.Use)var1);
         } else if (var1 instanceof SVG.Switch) {
            this.render((SVG.Switch)var1);
         } else if (var1 instanceof SVG.Group) {
            this.render((SVG.Group)var1);
         } else if (var1 instanceof SVG.Image) {
            this.render((SVG.Image)var1);
         } else if (var1 instanceof SVG.Path) {
            this.render((SVG.Path)var1);
         } else if (var1 instanceof SVG.Rect) {
            this.render((SVG.Rect)var1);
         } else if (var1 instanceof SVG.Circle) {
            this.render((SVG.Circle)var1);
         } else if (var1 instanceof SVG.Ellipse) {
            this.render((SVG.Ellipse)var1);
         } else if (var1 instanceof SVG.Line) {
            this.render((SVG.Line)var1);
         } else if (var1 instanceof SVG.Polygon) {
            this.render((SVG.Polygon)var1);
         } else if (var1 instanceof SVG.PolyLine) {
            this.render((SVG.PolyLine)var1);
         } else if (var1 instanceof SVG.Text) {
            this.render((SVG.Text)var1);
         }

         this.statePop();
      }
   }

   private void render(SVG.Switch var1) {
      debug("Switch render");
      this.updateStyleForElement(this.state, var1);
      if (this.display()) {
         if (var1.transform != null) {
            this.canvas.concat(var1.transform);
         }

         this.checkForClipPath(var1);
         boolean var2 = this.pushLayer();
         this.renderSwitchChild(var1);
         if (var2) {
            this.popLayer(var1);
         }

         this.updateParentBoundingBox(var1);
      }
   }

   private void render(SVG.Symbol var1, SVG.Length var2, SVG.Length var3) {
      debug("Symbol render");
      if ((var2 == null || !var2.isZero()) && (var3 == null || !var3.isZero())) {
         PreserveAspectRatio var7;
         if (var1.preserveAspectRatio != null) {
            var7 = var1.preserveAspectRatio;
         } else {
            var7 = PreserveAspectRatio.LETTERBOX;
         }

         this.updateStyleForElement(this.state, var1);
         float var4;
         if (var2 != null) {
            var4 = var2.floatValueX(this);
         } else {
            var4 = this.state.viewPort.width;
         }

         float var5;
         if (var3 != null) {
            var5 = var3.floatValueX(this);
         } else {
            var5 = this.state.viewPort.height;
         }

         this.state.viewPort = new SVG.Box(0.0F, 0.0F, var4, var5);
         if (!this.state.style.overflow) {
            this.setClipRect(this.state.viewPort.minX, this.state.viewPort.minY, this.state.viewPort.width, this.state.viewPort.height);
         }

         if (var1.viewBox != null) {
            this.canvas.concat(this.calculateViewBoxTransform(this.state.viewPort, var1.viewBox, var7));
            this.state.viewBox = var1.viewBox;
         }

         boolean var6 = this.pushLayer();
         this.renderChildren(var1, true);
         if (var6) {
            this.popLayer(var1);
         }

         this.updateParentBoundingBox(var1);
      }
   }

   private void render(SVG.Text var1) {
      debug("Text render");
      this.updateStyleForElement(this.state, var1);
      if (this.display()) {
         if (var1.transform != null) {
            this.canvas.concat(var1.transform);
         }

         List var9 = var1.x;
         float var6 = 0.0F;
         float var2;
         if (var9 != null && var1.x.size() != 0) {
            var2 = ((SVG.Length)var1.x.get(0)).floatValueX(this);
         } else {
            var2 = 0.0F;
         }

         float var3;
         if (var1.y != null && var1.y.size() != 0) {
            var3 = ((SVG.Length)var1.y.get(0)).floatValueY(this);
         } else {
            var3 = 0.0F;
         }

         float var4;
         if (var1.dx != null && var1.dx.size() != 0) {
            var4 = ((SVG.Length)var1.dx.get(0)).floatValueX(this);
         } else {
            var4 = 0.0F;
         }

         float var5 = var6;
         if (var1.dy != null) {
            if (var1.dy.size() == 0) {
               var5 = var6;
            } else {
               var5 = ((SVG.Length)var1.dy.get(0)).floatValueY(this);
            }
         }

         SVG.Style.TextAnchor var10 = this.getAnchorPosition();
         var6 = var2;
         if (var10 != SVG.Style.TextAnchor.Start) {
            float var7 = this.calculateTextWidth(var1);
            var6 = var7;
            if (var10 == SVG.Style.TextAnchor.Middle) {
               var6 = var7 / 2.0F;
            }

            var6 = var2 - var6;
         }

         if (var1.boundingBox == null) {
            TextBoundsCalculator var11 = new TextBoundsCalculator(this, var6, var3);
            this.enumerateTextSpans(var1, var11);
            var1.boundingBox = new SVG.Box(var11.bbox.left, var11.bbox.top, var11.bbox.width(), var11.bbox.height());
         }

         this.updateParentBoundingBox(var1);
         this.checkForGradiantsAndPatterns(var1);
         this.checkForClipPath(var1);
         boolean var8 = this.pushLayer();
         this.enumerateTextSpans(var1, new PlainTextDrawer(this, var6 + var4, var3 + var5));
         if (var8) {
            this.popLayer(var1);
         }

      }
   }

   private void render(SVG.Use var1) {
      debug("Use render");
      if ((var1.width == null || !var1.width.isZero()) && (var1.height == null || !var1.height.isZero())) {
         this.updateStyleForElement(this.state, var1);
         if (this.display()) {
            SVG.SvgObject var7 = var1.document.resolveIRI(var1.href);
            if (var7 == null) {
               error("Use reference '%s' not found", var1.href);
            } else {
               if (var1.transform != null) {
                  this.canvas.concat(var1.transform);
               }

               Matrix var6 = new Matrix();
               SVG.Length var5 = var1.x;
               float var3 = 0.0F;
               float var2;
               if (var5 != null) {
                  var2 = var1.x.floatValueX(this);
               } else {
                  var2 = 0.0F;
               }

               if (var1.y != null) {
                  var3 = var1.y.floatValueY(this);
               }

               var6.preTranslate(var2, var3);
               this.canvas.concat(var6);
               this.checkForClipPath(var1);
               boolean var4 = this.pushLayer();
               this.parentPush(var1);
               SVG.Length var8;
               if (var7 instanceof SVG.Svg) {
                  this.statePush();
                  SVG.Svg var9 = (SVG.Svg)var7;
                  if (var1.width != null) {
                     var5 = var1.width;
                  } else {
                     var5 = var9.width;
                  }

                  if (var1.height != null) {
                     var8 = var1.height;
                  } else {
                     var8 = var9.height;
                  }

                  this.render(var9, var5, var8);
                  this.statePop();
               } else if (var7 instanceof SVG.Symbol) {
                  if (var1.width != null) {
                     var5 = var1.width;
                  } else {
                     var5 = new SVG.Length(100.0F, SVG.Unit.percent);
                  }

                  if (var1.height != null) {
                     var8 = var1.height;
                  } else {
                     var8 = new SVG.Length(100.0F, SVG.Unit.percent);
                  }

                  this.statePush();
                  this.render((SVG.Symbol)var7, var5, var8);
                  this.statePop();
               } else {
                  this.render(var7);
               }

               this.parentPop();
               if (var4) {
                  this.popLayer(var1);
               }

               this.updateParentBoundingBox(var1);
            }
         }
      }
   }

   private void renderChildren(SVG.SvgContainer var1, boolean var2) {
      if (var2) {
         this.parentPush(var1);
      }

      Iterator var3 = var1.getChildren().iterator();

      while(var3.hasNext()) {
         this.render((SVG.SvgObject)var3.next());
      }

      if (var2) {
         this.parentPop();
      }

   }

   private void renderMarker(SVG.Marker var1, MarkerVector var2) {
      float var3;
      float var9;
      label107: {
         this.statePush();
         Float var14 = var1.orient;
         var9 = 0.0F;
         if (var14 != null) {
            if (!Float.isNaN(var1.orient)) {
               var3 = var1.orient;
               break label107;
            }

            if (var2.dx != 0.0F || var2.dy != 0.0F) {
               var3 = (float)Math.toDegrees(Math.atan2((double)var2.dy, (double)var2.dx));
               break label107;
            }
         }

         var3 = 0.0F;
      }

      float var4;
      if (var1.markerUnitsAreUser) {
         var4 = 1.0F;
      } else {
         var4 = this.state.style.strokeWidth.floatValue(this.dpi);
      }

      this.state = this.findInheritFromAncestorState(var1);
      Matrix var17 = new Matrix();
      var17.preTranslate(var2.x, var2.y);
      var17.preRotate(var3);
      var17.preScale(var4, var4);
      float var7;
      if (var1.refX != null) {
         var7 = var1.refX.floatValueX(this);
      } else {
         var7 = 0.0F;
      }

      float var8;
      if (var1.refY != null) {
         var8 = var1.refY.floatValueY(this);
      } else {
         var8 = 0.0F;
      }

      SVG.Length var15 = var1.markerWidth;
      float var5 = 3.0F;
      if (var15 != null) {
         var4 = var1.markerWidth.floatValueX(this);
      } else {
         var4 = 3.0F;
      }

      if (var1.markerHeight != null) {
         var5 = var1.markerHeight.floatValueY(this);
      }

      if (var1.viewBox != null) {
         float var11 = var4 / var1.viewBox.width;
         float var10 = var5 / var1.viewBox.height;
         PreserveAspectRatio var16;
         if (var1.preserveAspectRatio != null) {
            var16 = var1.preserveAspectRatio;
         } else {
            var16 = PreserveAspectRatio.LETTERBOX;
         }

         var3 = var11;
         float var6 = var10;
         if (!var16.equals(PreserveAspectRatio.STRETCH)) {
            if (var16.getScale() == PreserveAspectRatio.Scale.Slice) {
               var3 = Math.max(var11, var10);
            } else {
               var3 = Math.min(var11, var10);
            }

            var6 = var3;
         }

         label93: {
            label92: {
               label91: {
                  var17.preTranslate(-var7 * var3, -var8 * var6);
                  this.canvas.concat(var17);
                  var7 = var1.viewBox.width * var3;
                  var8 = var1.viewBox.height * var6;
                  int var12 = $SWITCH_TABLE$com$caverock$androidsvg$PreserveAspectRatio$Alignment()[var16.getAlignment().ordinal()];
                  if (var12 != 3) {
                     if (var12 == 4) {
                        break label91;
                     }

                     if (var12 != 6) {
                        if (var12 == 7) {
                           break label91;
                        }

                        if (var12 != 9) {
                           if (var12 != 10) {
                              var7 = 0.0F;
                              break label93;
                           }
                           break label91;
                        }
                     }
                  }

                  var7 = (var4 - var7) / 2.0F;
                  break label92;
               }

               var7 = var4 - var7;
            }

            var7 = 0.0F - var7;
         }

         label78: {
            switch ($SWITCH_TABLE$com$caverock$androidsvg$PreserveAspectRatio$Alignment()[var16.getAlignment().ordinal()]) {
               case 5:
               case 6:
               case 7:
                  var8 = (var5 - var8) / 2.0F;
                  break;
               case 8:
               case 9:
               case 10:
                  var8 = var5 - var8;
                  break;
               default:
                  var8 = var9;
                  break label78;
            }

            var8 = 0.0F - var8;
         }

         if (!this.state.style.overflow) {
            this.setClipRect(var7, var8, var4, var5);
         }

         var17.reset();
         var17.preScale(var3, var6);
         this.canvas.concat(var17);
      } else {
         var17.preTranslate(-var7, -var8);
         this.canvas.concat(var17);
         if (!this.state.style.overflow) {
            this.setClipRect(0.0F, 0.0F, var4, var5);
         }
      }

      boolean var13 = this.pushLayer();
      this.renderChildren(var1, false);
      if (var13) {
         this.popLayer(var1);
      }

      this.statePop();
   }

   private void renderMarkers(SVG.GraphicsElement var1) {
      if (this.state.style.markerStart != null || this.state.style.markerMid != null || this.state.style.markerEnd != null) {
         SVG.Marker var10;
         label79: {
            if (this.state.style.markerStart != null) {
               SVG.SvgObject var4 = var1.document.resolveIRI(this.state.style.markerStart);
               if (var4 != null) {
                  var10 = (SVG.Marker)var4;
                  break label79;
               }

               error("Marker reference '%s' not found", this.state.style.markerStart);
            }

            var10 = null;
         }

         SVG.Marker var11;
         label73: {
            if (this.state.style.markerMid != null) {
               SVG.SvgObject var5 = var1.document.resolveIRI(this.state.style.markerMid);
               if (var5 != null) {
                  var11 = (SVG.Marker)var5;
                  break label73;
               }

               error("Marker reference '%s' not found", this.state.style.markerMid);
            }

            var11 = null;
         }

         SVG.Marker var12;
         label67: {
            if (this.state.style.markerEnd != null) {
               SVG.SvgObject var6 = var1.document.resolveIRI(this.state.style.markerEnd);
               if (var6 != null) {
                  var12 = (SVG.Marker)var6;
                  break label67;
               }

               error("Marker reference '%s' not found", this.state.style.markerEnd);
            }

            var12 = null;
         }

         List var9;
         if (var1 instanceof SVG.Path) {
            var9 = (new MarkerPositionCalculator(this, ((SVG.Path)var1).d)).getMarkers();
         } else if (var1 instanceof SVG.Line) {
            var9 = this.calculateMarkerPositions((SVG.Line)var1);
         } else {
            var9 = this.calculateMarkerPositions((SVG.PolyLine)var1);
         }

         if (var9 != null) {
            int var3 = var9.size();
            if (var3 != 0) {
               SVG.Style var7 = this.state.style;
               SVG.Style var8 = this.state.style;
               this.state.style.markerEnd = null;
               var8.markerMid = null;
               var7.markerStart = null;
               if (var10 != null) {
                  this.renderMarker(var10, (MarkerVector)var9.get(0));
               }

               if (var11 != null) {
                  for(int var2 = 1; var2 < var3 - 1; ++var2) {
                     this.renderMarker(var11, (MarkerVector)var9.get(var2));
                  }
               }

               if (var12 != null) {
                  this.renderMarker(var12, (MarkerVector)var9.get(var3 - 1));
               }

            }
         }
      }
   }

   private void renderMask(SVG.Mask var1, SVG.SvgElement var2) {
      debug("Mask render");
      Boolean var8 = var1.maskUnitsAreUser;
      boolean var7 = true;
      boolean var6;
      if (var8 != null && var1.maskUnitsAreUser) {
         var6 = true;
      } else {
         var6 = false;
      }

      float var3;
      float var4;
      float var5;
      if (var6) {
         if (var1.width != null) {
            var3 = var1.width.floatValueX(this);
         } else {
            var3 = var2.boundingBox.width;
         }

         if (var1.height != null) {
            var4 = var1.height.floatValueY(this);
         } else {
            var4 = var2.boundingBox.height;
         }

         if (var1.x != null) {
            var1.x.floatValueX(this);
         } else {
            var5 = var2.boundingBox.minX;
            var5 = var2.boundingBox.width;
         }

         if (var1.y != null) {
            var1.y.floatValueY(this);
         } else {
            var5 = var2.boundingBox.minY;
            var5 = var2.boundingBox.height;
         }
      } else {
         if (var1.x != null) {
            var1.x.floatValue(this, 1.0F);
         }

         if (var1.y != null) {
            var1.y.floatValue(this, 1.0F);
         }

         SVG.Length var9 = var1.width;
         var4 = 1.2F;
         if (var9 != null) {
            var3 = var1.width.floatValue(this, 1.0F);
         } else {
            var3 = 1.2F;
         }

         if (var1.height != null) {
            var4 = var1.height.floatValue(this, 1.0F);
         }

         var5 = var2.boundingBox.minX;
         var5 = var2.boundingBox.width;
         var5 = var2.boundingBox.minY;
         var5 = var2.boundingBox.height;
         var3 *= var2.boundingBox.width;
         var4 *= var2.boundingBox.height;
      }

      if (var3 != 0.0F && var4 != 0.0F) {
         this.statePush();
         RendererState var10 = this.findInheritFromAncestorState(var1);
         this.state = var10;
         var10.style.opacity = 1.0F;
         var6 = var7;
         if (var1.maskContentUnitsAreUser != null) {
            var6 = var7;
            if (!var1.maskContentUnitsAreUser) {
               var6 = false;
            }
         }

         if (!var6) {
            this.canvas.translate(var2.boundingBox.minX, var2.boundingBox.minY);
            this.canvas.scale(var2.boundingBox.width, var2.boundingBox.height);
         }

         this.renderChildren(var1, false);
         this.statePop();
      }

   }

   private void renderSwitchChild(SVG.Switch var1) {
      String var2 = Locale.getDefault().getLanguage();
      SVGExternalFileResolver var3 = this.document.getFileResolver();
      Iterator var7 = var1.getChildren().iterator();

      label80:
      while(var7.hasNext()) {
         SVG.SvgObject var4 = (SVG.SvgObject)var7.next();
         if (var4 instanceof SVG.SvgConditional) {
            SVG.SvgConditional var5 = (SVG.SvgConditional)var4;
            if (var5.getRequiredExtensions() == null) {
               Set var6 = var5.getSystemLanguage();
               if (var6 == null || !var6.isEmpty() && var6.contains(var2)) {
                  var6 = var5.getRequiredFeatures();
                  if (var6 == null || !var6.isEmpty() && SVGParser.supportedFeatures.containsAll(var6)) {
                     var6 = var5.getRequiredFormats();
                     if (var6 != null) {
                        if (var6.isEmpty() || var3 == null) {
                           continue;
                        }

                        Iterator var10 = var6.iterator();

                        while(var10.hasNext()) {
                           if (!var3.isFormatSupported((String)var10.next())) {
                              continue label80;
                           }
                        }
                     }

                     Set var8 = var5.getRequiredFonts();
                     if (var8 != null) {
                        if (var8.isEmpty() || var3 == null) {
                           continue;
                        }

                        Iterator var9 = var8.iterator();

                        while(var9.hasNext()) {
                           if (var3.resolveFont((String)var9.next(), this.state.style.fontWeight, String.valueOf(this.state.style.fontStyle)) == null) {
                              continue label80;
                           }
                        }
                     }

                     this.render(var4);
                     break;
                  }
               }
            }
         }
      }

   }

   private void renderTextPath(SVG.TextPath var1) {
      debug("TextPath render");
      this.updateStyleForElement(this.state, var1);
      if (this.display()) {
         if (this.visible()) {
            SVG.SvgObject var6 = var1.document.resolveIRI(var1.href);
            if (var6 == null) {
               error("TextPath reference '%s' not found", var1.href);
            } else {
               SVG.Path var7 = (SVG.Path)var6;
               Path var8 = (new PathConverter(this, var7.d)).getPath();
               if (var7.transform != null) {
                  var8.transform(var7.transform);
               }

               PathMeasure var9 = new PathMeasure(var8, false);
               float var2;
               if (var1.startOffset != null) {
                  var2 = var1.startOffset.floatValue(this, var9.getLength());
               } else {
                  var2 = 0.0F;
               }

               SVG.Style.TextAnchor var10 = this.getAnchorPosition();
               float var3 = var2;
               if (var10 != SVG.Style.TextAnchor.Start) {
                  float var4 = this.calculateTextWidth(var1);
                  var3 = var4;
                  if (var10 == SVG.Style.TextAnchor.Middle) {
                     var3 = var4 / 2.0F;
                  }

                  var3 = var2 - var3;
               }

               this.checkForGradiantsAndPatterns((SVG.SvgElement)var1.getTextRoot());
               boolean var5 = this.pushLayer();
               this.enumerateTextSpans(var1, new PathTextDrawer(this, var8, var3, 0.0F));
               if (var5) {
                  this.popLayer(var1);
               }

            }
         }
      }
   }

   private boolean requiresCompositing() {
      if (this.state.style.mask != null && !this.state.directRendering) {
         warn("Masks are not supported when using getPicture()");
      }

      return this.state.style.opacity < 1.0F || this.state.style.mask != null && this.state.directRendering;
   }

   private void resetState() {
      this.state = new RendererState(this);
      this.stateStack = new Stack();
      this.updateStyle(this.state, SVG.Style.getDefaultStyle());
      this.state.viewPort = this.canvasViewPort;
      this.state.spacePreserve = false;
      this.state.directRendering = this.directRenderingMode;
      this.stateStack.push((RendererState)this.state.clone());
      this.canvasStack = new Stack();
      this.bitmapStack = new Stack();
      this.matrixStack = new Stack();
      this.parentStack = new Stack();
   }

   private void setClipRect(float var1, float var2, float var3, float var4) {
      float var7 = var3 + var1;
      float var8 = var4 + var2;
      float var6 = var1;
      float var5 = var2;
      var4 = var7;
      var3 = var8;
      if (this.state.style.clip != null) {
         var6 = var1 + this.state.style.clip.left.floatValueX(this);
         var5 = var2 + this.state.style.clip.top.floatValueY(this);
         var4 = var7 - this.state.style.clip.right.floatValueX(this);
         var3 = var8 - this.state.style.clip.bottom.floatValueY(this);
      }

      this.canvas.clipRect(var6, var5, var4, var3);
   }

   private void setPaintColour(RendererState var1, boolean var2, SVG.SvgPaint var3) {
      SVG.Style var6 = var1.style;
      Float var7;
      if (var2) {
         var7 = var6.fillOpacity;
      } else {
         var7 = var6.strokeOpacity;
      }

      float var4 = var7;
      int var5;
      if (var3 instanceof SVG.Colour) {
         var5 = ((SVG.Colour)var3).colour;
      } else {
         if (!(var3 instanceof SVG.CurrentColor)) {
            return;
         }

         var5 = var1.style.color.colour;
      }

      var5 |= this.clamp255(var4) << 24;
      if (var2) {
         var1.fillPaint.setColor(var5);
      } else {
         var1.strokePaint.setColor(var5);
      }

   }

   private void setSolidColor(boolean var1, SVG.SolidColor var2) {
      boolean var4 = true;
      boolean var3 = true;
      RendererState var5;
      RendererState var6;
      if (var1) {
         if (this.isSpecified(var2.baseStyle, 2147483648L)) {
            this.state.style.fill = var2.baseStyle.solidColor;
            var5 = this.state;
            if (var2.baseStyle.solidColor == null) {
               var3 = false;
            }

            var5.hasFill = var3;
         }

         if (this.isSpecified(var2.baseStyle, 4294967296L)) {
            this.state.style.fillOpacity = var2.baseStyle.solidOpacity;
         }

         if (this.isSpecified(var2.baseStyle, 6442450944L)) {
            var6 = this.state;
            this.setPaintColour(var6, var1, var6.style.fill);
         }
      } else {
         if (this.isSpecified(var2.baseStyle, 2147483648L)) {
            this.state.style.stroke = var2.baseStyle.solidColor;
            var5 = this.state;
            if (var2.baseStyle.solidColor != null) {
               var3 = var4;
            } else {
               var3 = false;
            }

            var5.hasStroke = var3;
         }

         if (this.isSpecified(var2.baseStyle, 4294967296L)) {
            this.state.style.strokeOpacity = var2.baseStyle.solidOpacity;
         }

         if (this.isSpecified(var2.baseStyle, 6442450944L)) {
            var6 = this.state;
            this.setPaintColour(var6, var1, var6.style.stroke);
         }
      }

   }

   private void statePop() {
      this.canvas.restore();
      this.state = (RendererState)this.stateStack.pop();
   }

   private void statePush() {
      this.canvas.save();
      this.stateStack.push(this.state);
      this.state = (RendererState)this.state.clone();
   }

   private String textXMLSpaceTransform(String var1, boolean var2, boolean var3) {
      if (this.state.spacePreserve) {
         return var1.replaceAll("[\\n\\t]", " ");
      } else {
         String var4 = var1.replaceAll("\\n", "").replaceAll("\\t", " ");
         var1 = var4;
         if (var2) {
            var1 = var4.replaceAll("^\\s+", "");
         }

         var4 = var1;
         if (var3) {
            var4 = var1.replaceAll("\\s+$", "");
         }

         return var4.replaceAll("\\s{2,}", " ");
      }
   }

   private void updateParentBoundingBox(SVG.SvgElement var1) {
      if (var1.parent != null) {
         if (var1.boundingBox != null) {
            Matrix var6 = new Matrix();
            if (((Matrix)this.matrixStack.peek()).invert(var6)) {
               float[] var5 = new float[8];
               var5[0] = var1.boundingBox.minX;
               var5[1] = var1.boundingBox.minY;
               float var2 = var1.boundingBox.maxX();
               int var3 = 2;
               var5[2] = var2;
               var5[3] = var1.boundingBox.minY;
               var5[4] = var1.boundingBox.maxX();
               var5[5] = var1.boundingBox.maxY();
               var5[6] = var1.boundingBox.minX;
               var5[7] = var1.boundingBox.maxY();
               var6.preConcat(this.canvas.getMatrix());
               var6.mapPoints(var5);

               RectF var7;
               for(var7 = new RectF(var5[0], var5[1], var5[0], var5[1]); var3 <= 6; var3 += 2) {
                  if (var5[var3] < var7.left) {
                     var7.left = var5[var3];
                  }

                  if (var5[var3] > var7.right) {
                     var7.right = var5[var3];
                  }

                  int var4 = var3 + 1;
                  if (var5[var4] < var7.top) {
                     var7.top = var5[var4];
                  }

                  if (var5[var4] > var7.bottom) {
                     var7.bottom = var5[var4];
                  }
               }

               SVG.SvgElement var8 = (SVG.SvgElement)this.parentStack.peek();
               if (var8.boundingBox == null) {
                  var8.boundingBox = SVG.Box.fromLimits(var7.left, var7.top, var7.right, var7.bottom);
               } else {
                  var8.boundingBox.union(SVG.Box.fromLimits(var7.left, var7.top, var7.right, var7.bottom));
               }
            }

         }
      }
   }

   private void updateStyle(RendererState var1, SVG.Style var2) {
      if (this.isSpecified(var2, 4096L)) {
         var1.style.color = var2.color;
      }

      if (this.isSpecified(var2, 2048L)) {
         var1.style.opacity = var2.opacity;
      }

      boolean var9 = this.isSpecified(var2, 1L);
      boolean var10 = false;
      if (var9) {
         var1.style.fill = var2.fill;
         if (var2.fill != null) {
            var9 = true;
         } else {
            var9 = false;
         }

         var1.hasFill = var9;
      }

      if (this.isSpecified(var2, 4L)) {
         var1.style.fillOpacity = var2.fillOpacity;
      }

      if (this.isSpecified(var2, 6149L)) {
         this.setPaintColour(var1, true, var1.style.fill);
      }

      if (this.isSpecified(var2, 2L)) {
         var1.style.fillRule = var2.fillRule;
      }

      if (this.isSpecified(var2, 8L)) {
         var1.style.stroke = var2.stroke;
         if (var2.stroke != null) {
            var9 = true;
         } else {
            var9 = false;
         }

         var1.hasStroke = var9;
      }

      if (this.isSpecified(var2, 16L)) {
         var1.style.strokeOpacity = var2.strokeOpacity;
      }

      if (this.isSpecified(var2, 6168L)) {
         this.setPaintColour(var1, false, var1.style.stroke);
      }

      if (this.isSpecified(var2, 34359738368L)) {
         var1.style.vectorEffect = var2.vectorEffect;
      }

      if (this.isSpecified(var2, 32L)) {
         var1.style.strokeWidth = var2.strokeWidth;
         var1.strokePaint.setStrokeWidth(var1.style.strokeWidth.floatValue(this));
      }

      int var6;
      if (this.isSpecified(var2, 64L)) {
         var1.style.strokeLineCap = var2.strokeLineCap;
         var6 = $SWITCH_TABLE$com$caverock$androidsvg$SVG$Style$LineCaps()[var2.strokeLineCap.ordinal()];
         if (var6 != 1) {
            if (var6 != 2) {
               if (var6 == 3) {
                  var1.strokePaint.setStrokeCap(Cap.SQUARE);
               }
            } else {
               var1.strokePaint.setStrokeCap(Cap.ROUND);
            }
         } else {
            var1.strokePaint.setStrokeCap(Cap.BUTT);
         }
      }

      if (this.isSpecified(var2, 128L)) {
         var1.style.strokeLineJoin = var2.strokeLineJoin;
         var6 = $SWITCH_TABLE$com$caverock$androidsvg$SVG$Style$LineJoin()[var2.strokeLineJoin.ordinal()];
         if (var6 != 1) {
            if (var6 != 2) {
               if (var6 == 3) {
                  var1.strokePaint.setStrokeJoin(Join.BEVEL);
               }
            } else {
               var1.strokePaint.setStrokeJoin(Join.ROUND);
            }
         } else {
            var1.strokePaint.setStrokeJoin(Join.MITER);
         }
      }

      if (this.isSpecified(var2, 256L)) {
         var1.style.strokeMiterLimit = var2.strokeMiterLimit;
         var1.strokePaint.setStrokeMiter(var2.strokeMiterLimit);
      }

      if (this.isSpecified(var2, 512L)) {
         var1.style.strokeDashArray = var2.strokeDashArray;
      }

      if (this.isSpecified(var2, 1024L)) {
         var1.style.strokeDashOffset = var2.strokeDashOffset;
      }

      var9 = this.isSpecified(var2, 1536L);
      Iterator var13 = null;
      Typeface var12 = null;
      float var3;
      if (var9) {
         if (var1.style.strokeDashArray == null) {
            var1.strokePaint.setPathEffect((PathEffect)null);
         } else {
            int var8 = var1.style.strokeDashArray.length;
            if (var8 % 2 == 0) {
               var6 = var8;
            } else {
               var6 = var8 * 2;
            }

            float[] var11 = new float[var6];
            int var7 = 0;

            for(var3 = 0.0F; var7 < var6; ++var7) {
               var11[var7] = var1.style.strokeDashArray[var7 % var8].floatValue(this);
               var3 += var11[var7];
            }

            if (var3 == 0.0F) {
               var1.strokePaint.setPathEffect((PathEffect)null);
            } else {
               float var5 = var1.style.strokeDashOffset.floatValue(this);
               float var4 = var5;
               if (var5 < 0.0F) {
                  var4 = var5 % var3 + var3;
               }

               var1.strokePaint.setPathEffect(new DashPathEffect(var11, var4));
            }
         }
      }

      if (this.isSpecified(var2, 16384L)) {
         var3 = this.getCurrentFontSize();
         var1.style.fontSize = var2.fontSize;
         var1.fillPaint.setTextSize(var2.fontSize.floatValue(this, var3));
         var1.strokePaint.setTextSize(var2.fontSize.floatValue(this, var3));
      }

      if (this.isSpecified(var2, 8192L)) {
         var1.style.fontFamily = var2.fontFamily;
      }

      if (this.isSpecified(var2, 32768L)) {
         SVG.Style var15;
         if (var2.fontWeight == -1 && var1.style.fontWeight > 100) {
            var15 = var1.style;
            var15.fontWeight = var15.fontWeight - 100;
         } else if (var2.fontWeight == 1 && var1.style.fontWeight < 900) {
            var15 = var1.style;
            var15.fontWeight = var15.fontWeight + 100;
         } else {
            var1.style.fontWeight = var2.fontWeight;
         }
      }

      if (this.isSpecified(var2, 65536L)) {
         var1.style.fontStyle = var2.fontStyle;
      }

      if (this.isSpecified(var2, 106496L)) {
         Typeface var16 = var13;
         if (var1.style.fontFamily != null) {
            SVG var14 = this.document;
            var16 = var13;
            if (var14 != null) {
               label286: {
                  SVGExternalFileResolver var19 = var14.getFileResolver();
                  var13 = var1.style.fontFamily.iterator();

                  while(var13.hasNext()) {
                     String var17 = (String)var13.next();
                     var16 = this.checkGenericFont(var17, var1.style.fontWeight, var1.style.fontStyle);
                     if (var16 == null && var19 != null) {
                        var16 = var19.resolveFont(var17, var1.style.fontWeight, String.valueOf(var1.style.fontStyle));
                     }

                     var12 = var16;
                     if (var16 != null) {
                        break label286;
                     }
                  }

                  var16 = var12;
               }
            }
         }

         var12 = var16;
         if (var16 == null) {
            var12 = this.checkGenericFont("sans-serif", var1.style.fontWeight, var1.style.fontStyle);
         }

         var1.fillPaint.setTypeface(var12);
         var1.strokePaint.setTypeface(var12);
      }

      if (this.isSpecified(var2, 131072L)) {
         var1.style.textDecoration = var2.textDecoration;
         Paint var18 = var1.fillPaint;
         if (var2.textDecoration == SVG.Style.TextDecoration.LineThrough) {
            var9 = true;
         } else {
            var9 = false;
         }

         var18.setStrikeThruText(var9);
         var18 = var1.fillPaint;
         if (var2.textDecoration == SVG.Style.TextDecoration.Underline) {
            var9 = true;
         } else {
            var9 = false;
         }

         var18.setUnderlineText(var9);
         if (VERSION.SDK_INT >= 17) {
            var18 = var1.strokePaint;
            if (var2.textDecoration == SVG.Style.TextDecoration.LineThrough) {
               var9 = true;
            } else {
               var9 = false;
            }

            var18.setStrikeThruText(var9);
            var18 = var1.strokePaint;
            var9 = var10;
            if (var2.textDecoration == SVG.Style.TextDecoration.Underline) {
               var9 = true;
            }

            var18.setUnderlineText(var9);
         }
      }

      if (this.isSpecified(var2, 68719476736L)) {
         var1.style.direction = var2.direction;
      }

      if (this.isSpecified(var2, 262144L)) {
         var1.style.textAnchor = var2.textAnchor;
      }

      if (this.isSpecified(var2, 524288L)) {
         var1.style.overflow = var2.overflow;
      }

      if (this.isSpecified(var2, 2097152L)) {
         var1.style.markerStart = var2.markerStart;
      }

      if (this.isSpecified(var2, 4194304L)) {
         var1.style.markerMid = var2.markerMid;
      }

      if (this.isSpecified(var2, 8388608L)) {
         var1.style.markerEnd = var2.markerEnd;
      }

      if (this.isSpecified(var2, 16777216L)) {
         var1.style.display = var2.display;
      }

      if (this.isSpecified(var2, 33554432L)) {
         var1.style.visibility = var2.visibility;
      }

      if (this.isSpecified(var2, 1048576L)) {
         var1.style.clip = var2.clip;
      }

      if (this.isSpecified(var2, 268435456L)) {
         var1.style.clipPath = var2.clipPath;
      }

      if (this.isSpecified(var2, 536870912L)) {
         var1.style.clipRule = var2.clipRule;
      }

      if (this.isSpecified(var2, 1073741824L)) {
         var1.style.mask = var2.mask;
      }

      if (this.isSpecified(var2, 67108864L)) {
         var1.style.stopColor = var2.stopColor;
      }

      if (this.isSpecified(var2, 134217728L)) {
         var1.style.stopOpacity = var2.stopOpacity;
      }

      if (this.isSpecified(var2, 8589934592L)) {
         var1.style.viewportFill = var2.viewportFill;
      }

      if (this.isSpecified(var2, 17179869184L)) {
         var1.style.viewportFillOpacity = var2.viewportFillOpacity;
      }

   }

   private void updateStyleForElement(RendererState var1, SVG.SvgElementBase var2) {
      boolean var3;
      if (var2.parent == null) {
         var3 = true;
      } else {
         var3 = false;
      }

      var1.style.resetNonInheritingProperties(var3);
      if (var2.baseStyle != null) {
         this.updateStyle(var1, var2.baseStyle);
      }

      if (this.document.hasCSSRules()) {
         Iterator var5 = this.document.getCSSRules().iterator();

         while(var5.hasNext()) {
            CSSParser.Rule var4 = (CSSParser.Rule)var5.next();
            if (CSSParser.ruleMatch(var4.selector, var2)) {
               this.updateStyle(var1, var4.style);
            }
         }
      }

      if (var2.style != null) {
         this.updateStyle(var1, var2.style);
      }

   }

   private void viewportFill() {
      int var1;
      if (this.state.style.viewportFill instanceof SVG.Colour) {
         var1 = ((SVG.Colour)this.state.style.viewportFill).colour;
      } else {
         if (!(this.state.style.viewportFill instanceof SVG.CurrentColor)) {
            return;
         }

         var1 = this.state.style.color.colour;
      }

      int var2 = var1;
      if (this.state.style.viewportFillOpacity != null) {
         var2 = var1 | this.clamp255(this.state.style.viewportFillOpacity) << 24;
      }

      this.canvas.drawColor(var2);
   }

   private boolean visible() {
      return this.state.style.visibility != null ? this.state.style.visibility : true;
   }

   private static void warn(String var0, Object... var1) {
      Log.w("SVGAndroidRenderer", String.format(var0, var1));
   }

   protected float getCurrentFontSize() {
      return this.state.fillPaint.getTextSize();
   }

   protected float getCurrentFontXHeight() {
      return this.state.fillPaint.getTextSize() / 2.0F;
   }

   protected SVG.Box getCurrentViewPortInUserUnits() {
      return this.state.viewBox != null ? this.state.viewBox : this.state.viewPort;
   }

   protected float getDPI() {
      return this.dpi;
   }

   protected void renderDocument(SVG var1, SVG.Box var2, PreserveAspectRatio var3, boolean var4) {
      this.document = var1;
      this.directRenderingMode = var4;
      SVG.Svg var7 = var1.getRootElement();
      if (var7 == null) {
         warn("Nothing to render. Document is empty.");
      } else {
         this.resetState();
         this.checkXMLSpaceAttribute(var7);
         SVG.Length var5 = var7.width;
         SVG.Length var6 = var7.height;
         if (var2 == null) {
            var2 = var7.viewBox;
         }

         if (var3 == null) {
            var3 = var7.preserveAspectRatio;
         }

         this.render(var7, var5, var6, var2, var3);
      }
   }

   private class MarkerPositionCalculator implements SVG.PathInterface {
      private boolean closepathReAdjustPending;
      private MarkerVector lastPos;
      private List<MarkerVector> markers;
      private boolean normalCubic;
      private boolean startArc;
      private float startX;
      private float startY;
      private int subpathStartIndex;
      final SVGAndroidRenderer this$0;

      public MarkerPositionCalculator(SVGAndroidRenderer var1, SVG.PathDefinition var2) {
         this.this$0 = var1;
         this.markers = new ArrayList();
         this.lastPos = null;
         this.startArc = false;
         this.normalCubic = true;
         this.subpathStartIndex = -1;
         var2.enumeratePath(this);
         if (this.closepathReAdjustPending) {
            this.lastPos.add((MarkerVector)this.markers.get(this.subpathStartIndex));
            this.markers.set(this.subpathStartIndex, this.lastPos);
            this.closepathReAdjustPending = false;
         }

         MarkerVector var3 = this.lastPos;
         if (var3 != null) {
            this.markers.add(var3);
         }

      }

      public void arcTo(float var1, float var2, float var3, boolean var4, boolean var5, float var6, float var7) {
         this.startArc = true;
         this.normalCubic = false;
         SVGAndroidRenderer.arcTo(this.lastPos.x, this.lastPos.y, var1, var2, var3, var4, var5, var6, var7, this);
         this.normalCubic = true;
         this.closepathReAdjustPending = false;
      }

      public void close() {
         this.markers.add(this.lastPos);
         this.lineTo(this.startX, this.startY);
         this.closepathReAdjustPending = true;
      }

      public void cubicTo(float var1, float var2, float var3, float var4, float var5, float var6) {
         if (this.normalCubic || this.startArc) {
            this.lastPos.add(var1, var2);
            this.markers.add(this.lastPos);
            this.startArc = false;
         }

         this.lastPos = this.this$0.new MarkerVector(this.this$0, var5, var6, var5 - var3, var6 - var4);
         this.closepathReAdjustPending = false;
      }

      public List<MarkerVector> getMarkers() {
         return this.markers;
      }

      public void lineTo(float var1, float var2) {
         this.lastPos.add(var1, var2);
         this.markers.add(this.lastPos);
         this.lastPos = this.this$0.new MarkerVector(this.this$0, var1, var2, var1 - this.lastPos.x, var2 - this.lastPos.y);
         this.closepathReAdjustPending = false;
      }

      public void moveTo(float var1, float var2) {
         if (this.closepathReAdjustPending) {
            this.lastPos.add((MarkerVector)this.markers.get(this.subpathStartIndex));
            this.markers.set(this.subpathStartIndex, this.lastPos);
            this.closepathReAdjustPending = false;
         }

         MarkerVector var3 = this.lastPos;
         if (var3 != null) {
            this.markers.add(var3);
         }

         this.startX = var1;
         this.startY = var2;
         this.lastPos = this.this$0.new MarkerVector(this.this$0, var1, var2, 0.0F, 0.0F);
         this.subpathStartIndex = this.markers.size();
      }

      public void quadTo(float var1, float var2, float var3, float var4) {
         this.lastPos.add(var1, var2);
         this.markers.add(this.lastPos);
         this.lastPos = this.this$0.new MarkerVector(this.this$0, var3, var4, var3 - var1, var4 - var2);
         this.closepathReAdjustPending = false;
      }
   }

   private class MarkerVector {
      public float dx;
      public float dy;
      final SVGAndroidRenderer this$0;
      public float x;
      public float y;

      public MarkerVector(SVGAndroidRenderer var1, float var2, float var3, float var4, float var5) {
         this.this$0 = var1;
         this.dx = 0.0F;
         this.dy = 0.0F;
         this.x = var2;
         this.y = var3;
         double var6 = Math.sqrt((double)(var4 * var4 + var5 * var5));
         if (var6 != 0.0) {
            this.dx = (float)((double)var4 / var6);
            this.dy = (float)((double)var5 / var6);
         }

      }

      public void add(float var1, float var2) {
         var1 -= this.x;
         var2 -= this.y;
         double var3 = Math.sqrt((double)(var1 * var1 + var2 * var2));
         if (var3 != 0.0) {
            this.dx += (float)((double)var1 / var3);
            this.dy += (float)((double)var2 / var3);
         }

      }

      public void add(MarkerVector var1) {
         this.dx += var1.dx;
         this.dy += var1.dy;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder("(");
         var1.append(this.x);
         var1.append(",");
         var1.append(this.y);
         var1.append(" ");
         var1.append(this.dx);
         var1.append(",");
         var1.append(this.dy);
         var1.append(")");
         return var1.toString();
      }
   }

   private class PathConverter implements SVG.PathInterface {
      float lastX;
      float lastY;
      Path path;
      final SVGAndroidRenderer this$0;

      public PathConverter(SVGAndroidRenderer var1, SVG.PathDefinition var2) {
         this.this$0 = var1;
         this.path = new Path();
         var2.enumeratePath(this);
      }

      public void arcTo(float var1, float var2, float var3, boolean var4, boolean var5, float var6, float var7) {
         SVGAndroidRenderer.arcTo(this.lastX, this.lastY, var1, var2, var3, var4, var5, var6, var7, this);
         this.lastX = var6;
         this.lastY = var7;
      }

      public void close() {
         this.path.close();
      }

      public void cubicTo(float var1, float var2, float var3, float var4, float var5, float var6) {
         this.path.cubicTo(var1, var2, var3, var4, var5, var6);
         this.lastX = var5;
         this.lastY = var6;
      }

      public Path getPath() {
         return this.path;
      }

      public void lineTo(float var1, float var2) {
         this.path.lineTo(var1, var2);
         this.lastX = var1;
         this.lastY = var2;
      }

      public void moveTo(float var1, float var2) {
         this.path.moveTo(var1, var2);
         this.lastX = var1;
         this.lastY = var2;
      }

      public void quadTo(float var1, float var2, float var3, float var4) {
         this.path.quadTo(var1, var2, var3, var4);
         this.lastX = var3;
         this.lastY = var4;
      }
   }

   private class PathTextDrawer extends PlainTextDrawer {
      private Path path;
      final SVGAndroidRenderer this$0;

      public PathTextDrawer(SVGAndroidRenderer var1, Path var2, float var3, float var4) {
         super(var1, var3, var4);
         this.this$0 = var1;
         this.path = var2;
      }

      public void processText(String var1) {
         if (this.this$0.visible()) {
            if (this.this$0.state.hasFill) {
               this.this$0.canvas.drawTextOnPath(var1, this.path, this.x, this.y, this.this$0.state.fillPaint);
            }

            if (this.this$0.state.hasStroke) {
               this.this$0.canvas.drawTextOnPath(var1, this.path, this.x, this.y, this.this$0.state.strokePaint);
            }
         }

         this.x += this.this$0.state.fillPaint.measureText(var1);
      }
   }

   private class PlainTextDrawer extends TextProcessor {
      final SVGAndroidRenderer this$0;
      public float x;
      public float y;

      public PlainTextDrawer(SVGAndroidRenderer var1, float var2, float var3) {
         super(var1, (TextProcessor)null);
         this.this$0 = var1;
         this.x = var2;
         this.y = var3;
      }

      public void processText(String var1) {
         SVGAndroidRenderer.debug("TextSequence render");
         if (this.this$0.visible()) {
            if (this.this$0.state.hasFill) {
               this.this$0.canvas.drawText(var1, this.x, this.y, this.this$0.state.fillPaint);
            }

            if (this.this$0.state.hasStroke) {
               this.this$0.canvas.drawText(var1, this.x, this.y, this.this$0.state.strokePaint);
            }
         }

         this.x += this.this$0.state.fillPaint.measureText(var1);
      }
   }

   private class PlainTextToPath extends TextProcessor {
      public Path textAsPath;
      final SVGAndroidRenderer this$0;
      public float x;
      public float y;

      public PlainTextToPath(SVGAndroidRenderer var1, float var2, float var3, Path var4) {
         super(var1, (TextProcessor)null);
         this.this$0 = var1;
         this.x = var2;
         this.y = var3;
         this.textAsPath = var4;
      }

      public boolean doTextContainer(SVG.TextContainer var1) {
         if (var1 instanceof SVG.TextPath) {
            SVGAndroidRenderer.warn("Using <textPath> elements in a clip path is not supported.");
            return false;
         } else {
            return true;
         }
      }

      public void processText(String var1) {
         if (this.this$0.visible()) {
            Path var2 = new Path();
            this.this$0.state.fillPaint.getTextPath(var1, 0, var1.length(), this.x, this.y, var2);
            this.textAsPath.addPath(var2);
         }

         this.x += this.this$0.state.fillPaint.measureText(var1);
      }
   }

   private class RendererState implements Cloneable {
      public boolean directRendering;
      public Paint fillPaint;
      public boolean hasFill;
      public boolean hasStroke;
      public boolean spacePreserve;
      public Paint strokePaint;
      public SVG.Style style;
      final SVGAndroidRenderer this$0;
      public SVG.Box viewBox;
      public SVG.Box viewPort;

      public RendererState(SVGAndroidRenderer var1) {
         this.this$0 = var1;
         Paint var2 = new Paint();
         this.fillPaint = var2;
         var2.setFlags(385);
         this.fillPaint.setStyle(Style.FILL);
         this.fillPaint.setTypeface(Typeface.DEFAULT);
         var2 = new Paint();
         this.strokePaint = var2;
         var2.setFlags(385);
         this.strokePaint.setStyle(Style.STROKE);
         this.strokePaint.setTypeface(Typeface.DEFAULT);
         this.style = SVG.Style.getDefaultStyle();
      }

      protected Object clone() {
         try {
            RendererState var1 = (RendererState)super.clone();
            var1.style = (SVG.Style)this.style.clone();
            Paint var2 = new Paint(this.fillPaint);
            var1.fillPaint = var2;
            var2 = new Paint(this.strokePaint);
            var1.strokePaint = var2;
            return var1;
         } catch (CloneNotSupportedException var3) {
            throw new InternalError(var3.toString());
         }
      }
   }

   private class TextBoundsCalculator extends TextProcessor {
      RectF bbox;
      final SVGAndroidRenderer this$0;
      float x;
      float y;

      public TextBoundsCalculator(SVGAndroidRenderer var1, float var2, float var3) {
         super(var1, (TextProcessor)null);
         this.this$0 = var1;
         this.bbox = new RectF();
         this.x = var2;
         this.y = var3;
      }

      public boolean doTextContainer(SVG.TextContainer var1) {
         if (var1 instanceof SVG.TextPath) {
            SVG.TextPath var2 = (SVG.TextPath)var1;
            SVG.SvgObject var3 = var1.document.resolveIRI(var2.href);
            if (var3 == null) {
               SVGAndroidRenderer.error("TextPath path reference '%s' not found", var2.href);
               return false;
            } else {
               SVG.Path var5 = (SVG.Path)var3;
               Path var4 = (this.this$0.new PathConverter(this.this$0, var5.d)).getPath();
               if (var5.transform != null) {
                  var4.transform(var5.transform);
               }

               RectF var6 = new RectF();
               var4.computeBounds(var6, true);
               this.bbox.union(var6);
               return false;
            }
         } else {
            return true;
         }
      }

      public void processText(String var1) {
         if (this.this$0.visible()) {
            Rect var2 = new Rect();
            this.this$0.state.fillPaint.getTextBounds(var1, 0, var1.length(), var2);
            RectF var3 = new RectF(var2);
            var3.offset(this.x, this.y);
            this.bbox.union(var3);
         }

         this.x += this.this$0.state.fillPaint.measureText(var1);
      }
   }

   private abstract class TextProcessor {
      final SVGAndroidRenderer this$0;

      private TextProcessor(SVGAndroidRenderer var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      TextProcessor(SVGAndroidRenderer var1, TextProcessor var2) {
         this(var1);
      }

      public boolean doTextContainer(SVG.TextContainer var1) {
         return true;
      }

      public abstract void processText(String var1);
   }

   private class TextWidthCalculator extends TextProcessor {
      final SVGAndroidRenderer this$0;
      public float x;

      private TextWidthCalculator(SVGAndroidRenderer var1) {
         super(var1, (TextProcessor)null);
         this.this$0 = var1;
         this.x = 0.0F;
      }

      // $FF: synthetic method
      TextWidthCalculator(SVGAndroidRenderer var1, TextWidthCalculator var2) {
         this(var1);
      }

      public void processText(String var1) {
         this.x += this.this$0.state.fillPaint.measureText(var1);
      }
   }
}
