package com.opensource.svgaplayer.entities;

import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Path.Direction;
import com.opensource.svgaplayer.proto.ShapeEntity;
import com.opensource.svgaplayer.proto.Transform;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

@Metadata(
   d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u0002-.B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\"\u001a\u00020#J\u0010\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0002J\u0010\u0010$\u001a\u00020%2\u0006\u0010\u0002\u001a\u00020(H\u0002J\u0010\u0010)\u001a\u00020#2\u0006\u0010\u0002\u001a\u00020\u0005H\u0002J\u0010\u0010)\u001a\u00020#2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u0010*\u001a\u00020#2\u0006\u0010\u0002\u001a\u00020\u0005H\u0002J\u0010\u0010*\u001a\u00020#2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u0010+\u001a\u00020#2\u0006\u0010\u0002\u001a\u00020\u0005H\u0002J\u0010\u0010+\u001a\u00020#2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u0010,\u001a\u00020#2\u0006\u0010\u0002\u001a\u00020\u0005H\u0002J\u0010\u0010,\u001a\u00020#2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002R:\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0001\u0018\u00010\b2\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0001\u0018\u00010\b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0007\u001a\u0004\u0018\u00010\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\"\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0007\u001a\u0004\u0018\u00010\u001a@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001e\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0007\u001a\u00020\u001e@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u0006/"},
   d2 = {"Lcom/opensource/svgaplayer/entities/SVGAVideoShapeEntity;", "", "obj", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;)V", "Lcom/opensource/svgaplayer/proto/ShapeEntity;", "(Lcom/opensource/svgaplayer/proto/ShapeEntity;)V", "<set-?>", "", "", "args", "getArgs", "()Ljava/util/Map;", "isKeep", "", "()Z", "shapePath", "Landroid/graphics/Path;", "getShapePath", "()Landroid/graphics/Path;", "setShapePath", "(Landroid/graphics/Path;)V", "Lcom/opensource/svgaplayer/entities/SVGAVideoShapeEntity$Styles;", "styles", "getStyles", "()Lcom/opensource/svgaplayer/entities/SVGAVideoShapeEntity$Styles;", "Landroid/graphics/Matrix;", "transform", "getTransform", "()Landroid/graphics/Matrix;", "Lcom/opensource/svgaplayer/entities/SVGAVideoShapeEntity$Type;", "type", "getType", "()Lcom/opensource/svgaplayer/entities/SVGAVideoShapeEntity$Type;", "buildPath", "", "checkValueRange", "", "color", "Lcom/opensource/svgaplayer/proto/ShapeEntity$ShapeStyle$RGBAColor;", "Lorg/json/JSONArray;", "parseArgs", "parseStyles", "parseTransform", "parseType", "Styles", "Type", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class SVGAVideoShapeEntity {
   private Map<String, ? extends Object> args;
   private Path shapePath;
   private Styles styles;
   private Matrix transform;
   private Type type;

   public SVGAVideoShapeEntity(ShapeEntity var1) {
      Intrinsics.checkNotNullParameter(var1, "obj");
      super();
      this.type = SVGAVideoShapeEntity.Type.shape;
      this.parseType(var1);
      this.parseArgs(var1);
      this.parseStyles(var1);
      this.parseTransform(var1);
   }

   public SVGAVideoShapeEntity(JSONObject var1) {
      Intrinsics.checkNotNullParameter(var1, "obj");
      super();
      this.type = SVGAVideoShapeEntity.Type.shape;
      this.parseType(var1);
      this.parseArgs(var1);
      this.parseStyles(var1);
      this.parseTransform(var1);
   }

   private final float checkValueRange(ShapeEntity.ShapeStyle.RGBAColor var1) {
      Float var6 = var1.a;
      float var4 = 0.0F;
      float var3;
      if (var6 == null) {
         var3 = 0.0F;
      } else {
         var3 = var6;
      }

      float var5 = 1.0F;
      float var2 = var5;
      if (var3 <= 1.0F) {
         var6 = var1.r;
         if (var6 == null) {
            var3 = 0.0F;
         } else {
            var3 = var6;
         }

         var2 = var5;
         if (var3 <= 1.0F) {
            var6 = var1.g;
            if (var6 == null) {
               var3 = 0.0F;
            } else {
               var3 = var6;
            }

            var2 = var5;
            if (var3 <= 1.0F) {
               Float var7 = var1.b;
               if (var7 == null) {
                  var3 = var4;
               } else {
                  var3 = var7;
               }

               var2 = var5;
               if (var3 <= 1.0F) {
                  var2 = 255.0F;
               }
            }
         }
      }

      return var2;
   }

   private final float checkValueRange(JSONArray var1) {
      float var2;
      if (var1.optDouble(3) <= 1.0 && var1.optDouble(0) <= 1.0 && var1.optDouble(1) <= 1.0 && var1.optDouble(2) <= 1.0) {
         var2 = 255.0F;
      } else {
         var2 = 1.0F;
      }

      return var2;
   }

   private final void parseArgs(ShapeEntity var1) {
      HashMap var4 = new HashMap();
      ShapeEntity.ShapeArgs var5 = var1.shape;
      if (var5 != null) {
         String var9 = var5.d;
         if (var9 != null) {
            Intrinsics.checkNotNullExpressionValue(var9, "d");
            var4.put("d", var9);
         }
      }

      ShapeEntity.EllipseArgs var10 = var1.ellipse;
      float var3 = 0.0F;
      float var2;
      Float var11;
      if (var10 != null) {
         Float var6 = var10.x;
         if (var6 == null) {
            var2 = 0.0F;
         } else {
            Intrinsics.checkNotNullExpressionValue(var6, "it.x ?: 0.0f");
            var2 = var6;
         }

         var4.put("x", var2);
         var6 = var10.y;
         if (var6 == null) {
            var2 = 0.0F;
         } else {
            Intrinsics.checkNotNullExpressionValue(var6, "it.y ?: 0.0f");
            var2 = var6;
         }

         var4.put("y", var2);
         var6 = var10.radiusX;
         if (var6 == null) {
            var2 = 0.0F;
         } else {
            Intrinsics.checkNotNullExpressionValue(var6, "it.radiusX ?: 0.0f");
            var2 = var6;
         }

         var4.put("radiusX", var2);
         var11 = var10.radiusY;
         if (var11 == null) {
            var2 = 0.0F;
         } else {
            Intrinsics.checkNotNullExpressionValue(var11, "it.radiusY ?: 0.0f");
            var2 = var11;
         }

         var4.put("radiusY", var2);
      }

      ShapeEntity.RectArgs var7 = var1.rect;
      if (var7 != null) {
         var11 = var7.x;
         if (var11 == null) {
            var2 = 0.0F;
         } else {
            Intrinsics.checkNotNullExpressionValue(var11, "it.x ?: 0.0f");
            var2 = var11;
         }

         var4.put("x", var2);
         var11 = var7.y;
         if (var11 == null) {
            var2 = 0.0F;
         } else {
            Intrinsics.checkNotNullExpressionValue(var11, "it.y ?: 0.0f");
            var2 = var11;
         }

         var4.put("y", var2);
         var11 = var7.width;
         if (var11 == null) {
            var2 = 0.0F;
         } else {
            Intrinsics.checkNotNullExpressionValue(var11, "it.width ?: 0.0f");
            var2 = var11;
         }

         var4.put("width", var2);
         var11 = var7.height;
         if (var11 == null) {
            var2 = 0.0F;
         } else {
            Intrinsics.checkNotNullExpressionValue(var11, "it.height ?: 0.0f");
            var2 = var11;
         }

         var4.put("height", var2);
         Float var8 = var7.cornerRadius;
         if (var8 == null) {
            var2 = var3;
         } else {
            Intrinsics.checkNotNullExpressionValue(var8, "it.cornerRadius ?: 0.0f");
            var2 = var8;
         }

         var4.put("cornerRadius", var2);
      }

      this.args = (Map)var4;
   }

   private final void parseArgs(JSONObject var1) {
      HashMap var2 = new HashMap();
      var1 = var1.optJSONObject("args");
      if (var1 != null) {
         Iterator var5 = var1.keys();
         Intrinsics.checkNotNullExpressionValue(var5, "values.keys()");

         while(var5.hasNext()) {
            String var3 = (String)var5.next();
            Object var4 = var1.get(var3);
            if (var4 != null) {
               Intrinsics.checkNotNullExpressionValue(var4, "get(key)");
               var2.put(var3, var4);
            }
         }

         this.args = (Map)var2;
      }

   }

   private final void parseStyles(ShapeEntity var1) {
      ShapeEntity.ShapeStyle var8 = var1.styles;
      if (var8 != null) {
         Styles var11 = new Styles();
         ShapeEntity.ShapeStyle.RGBAColor var9 = var8.fill;
         float var3 = 0.0F;
         float var2;
         float var4;
         int var5;
         int var6;
         int var7;
         Float var10;
         Float var13;
         if (var9 != null) {
            Intrinsics.checkNotNullExpressionValue(var9, "fill");
            var4 = this.checkValueRange(var9);
            var10 = var9.a;
            if (var10 != null) {
               var2 = var10;
            } else {
               var2 = 0.0F;
            }

            var7 = (int)(var2 * var4);
            var10 = var9.r;
            if (var10 != null) {
               var2 = var10;
            } else {
               var2 = 0.0F;
            }

            var5 = (int)(var2 * var4);
            var10 = var9.g;
            if (var10 != null) {
               var2 = var10;
            } else {
               var2 = 0.0F;
            }

            var6 = (int)(var2 * var4);
            var13 = var9.b;
            if (var13 != null) {
               var2 = var13;
            } else {
               var2 = 0.0F;
            }

            var11.setFill$view_release(Color.argb(var7, var5, var6, (int)(var2 * var4)));
         }

         var9 = var8.stroke;
         if (var9 != null) {
            Intrinsics.checkNotNullExpressionValue(var9, "stroke");
            var4 = this.checkValueRange(var9);
            var10 = var9.a;
            if (var10 != null) {
               var2 = var10;
            } else {
               var2 = 0.0F;
            }

            var5 = (int)(var2 * var4);
            var10 = var9.r;
            if (var10 != null) {
               var2 = var10;
            } else {
               var2 = 0.0F;
            }

            var6 = (int)(var2 * var4);
            var10 = var9.g;
            if (var10 != null) {
               var2 = var10;
            } else {
               var2 = 0.0F;
            }

            var7 = (int)(var2 * var4);
            var13 = var9.b;
            if (var13 != null) {
               var2 = var13;
            } else {
               var2 = 0.0F;
            }

            var11.setStroke$view_release(Color.argb(var5, var6, var7, (int)(var2 * var4)));
         }

         var13 = var8.strokeWidth;
         if (var13 == null) {
            var2 = 0.0F;
         } else {
            Intrinsics.checkNotNullExpressionValue(var13, "it.strokeWidth ?: 0.0f");
            var2 = var13;
         }

         var11.setStrokeWidth$view_release(var2);
         ShapeEntity.ShapeStyle.LineCap var14 = var8.lineCap;
         if (var14 != null) {
            Intrinsics.checkNotNullExpressionValue(var14, "lineCap");
            var5 = SVGAVideoShapeEntity.WhenMappings.$EnumSwitchMapping$1[var14.ordinal()];
            if (var5 != 1) {
               if (var5 != 2) {
                  if (var5 == 3) {
                     var11.setLineCap$view_release("square");
                  }
               } else {
                  var11.setLineCap$view_release("round");
               }
            } else {
               var11.setLineCap$view_release("butt");
            }
         }

         ShapeEntity.ShapeStyle.LineJoin var15 = var8.lineJoin;
         if (var15 != null) {
            Intrinsics.checkNotNullExpressionValue(var15, "lineJoin");
            var5 = SVGAVideoShapeEntity.WhenMappings.$EnumSwitchMapping$2[var15.ordinal()];
            if (var5 != 1) {
               if (var5 != 2) {
                  if (var5 == 3) {
                     var11.setLineJoin$view_release("round");
                  }
               } else {
                  var11.setLineJoin$view_release("miter");
               }
            } else {
               var11.setLineJoin$view_release("bevel");
            }
         }

         var13 = var8.miterLimit;
         var2 = var3;
         if (var13 != null) {
            var2 = var13;
         }

         var11.setMiterLimit$view_release((int)var2);
         var11.setLineDash$view_release(new float[3]);
         var13 = var8.lineDashI;
         if (var13 != null) {
            Intrinsics.checkNotNullExpressionValue(var13, "lineDashI");
            var2 = ((Number)var13).floatValue();
            var11.getLineDash()[0] = var2;
         }

         var13 = var8.lineDashII;
         if (var13 != null) {
            Intrinsics.checkNotNullExpressionValue(var13, "lineDashII");
            var2 = ((Number)var13).floatValue();
            var11.getLineDash()[1] = var2;
         }

         Float var12 = var8.lineDashIII;
         if (var12 != null) {
            Intrinsics.checkNotNullExpressionValue(var12, "lineDashIII");
            var2 = ((Number)var12).floatValue();
            var11.getLineDash()[2] = var2;
         }

         this.styles = var11;
      }

   }

   private final void parseStyles(JSONObject var1) {
      JSONObject var9 = var1.optJSONObject("styles");
      if (var9 != null) {
         Styles var11 = new Styles();
         JSONArray var10 = var9.optJSONArray("fill");
         int var7 = 0;
         double var2;
         double var4;
         float var6;
         if (var10 != null) {
            Intrinsics.checkNotNullExpressionValue(var10, "optJSONArray(\"fill\")");
            if (var10.length() == 4) {
               var6 = this.checkValueRange(var10);
               var4 = var10.optDouble(3);
               var2 = (double)var6;
               var11.setFill$view_release(Color.argb((int)(var4 * var2), (int)(var10.optDouble(0) * var2), (int)(var10.optDouble(1) * var2), (int)(var10.optDouble(2) * var2)));
            }
         }

         var10 = var9.optJSONArray("stroke");
         if (var10 != null) {
            Intrinsics.checkNotNullExpressionValue(var10, "optJSONArray(\"stroke\")");
            if (var10.length() == 4) {
               var6 = this.checkValueRange(var10);
               var2 = var10.optDouble(3);
               var4 = (double)var6;
               var11.setStroke$view_release(Color.argb((int)(var2 * var4), (int)(var10.optDouble(0) * var4), (int)(var10.optDouble(1) * var4), (int)(var10.optDouble(2) * var4)));
            }
         }

         var11.setStrokeWidth$view_release((float)var9.optDouble("strokeWidth", 0.0));
         String var13 = var9.optString("lineCap", "butt");
         Intrinsics.checkNotNullExpressionValue(var13, "it.optString(\"lineCap\", \"butt\")");
         var11.setLineCap$view_release(var13);
         var13 = var9.optString("lineJoin", "miter");
         Intrinsics.checkNotNullExpressionValue(var13, "it.optString(\"lineJoin\", \"miter\")");
         var11.setLineJoin$view_release(var13);
         var11.setMiterLimit$view_release(var9.optInt("miterLimit", 0));
         JSONArray var12 = var9.optJSONArray("lineDash");
         if (var12 != null) {
            Intrinsics.checkNotNullExpressionValue(var12, "optJSONArray(\"lineDash\")");
            var11.setLineDash$view_release(new float[var12.length()]);

            for(int var8 = var12.length(); var7 < var8; ++var7) {
               var11.getLineDash()[var7] = (float)var12.optDouble(var7, 0.0);
            }
         }

         this.styles = var11;
      }

   }

   private final void parseTransform(ShapeEntity var1) {
      Transform var8 = var1.transform;
      if (var8 != null) {
         Matrix var10 = new Matrix();
         Float var9 = var8.a;
         float var2;
         if (var9 == null) {
            var2 = 1.0F;
         } else {
            Intrinsics.checkNotNullExpressionValue(var9, "it.a ?: 1.0f");
            var2 = var9;
         }

         var9 = var8.b;
         float var3;
         if (var9 == null) {
            var3 = 0.0F;
         } else {
            Intrinsics.checkNotNullExpressionValue(var9, "it.b ?: 0.0f");
            var3 = var9;
         }

         var9 = var8.c;
         float var4;
         if (var9 == null) {
            var4 = 0.0F;
         } else {
            Intrinsics.checkNotNullExpressionValue(var9, "it.c ?: 0.0f");
            var4 = var9;
         }

         var9 = var8.d;
         float var5;
         if (var9 == null) {
            var5 = 1.0F;
         } else {
            Intrinsics.checkNotNullExpressionValue(var9, "it.d ?: 1.0f");
            var5 = var9;
         }

         var9 = var8.tx;
         float var6;
         if (var9 == null) {
            var6 = 0.0F;
         } else {
            Intrinsics.checkNotNullExpressionValue(var9, "it.tx ?: 0.0f");
            var6 = var9;
         }

         Float var11 = var8.ty;
         float var7;
         if (var11 == null) {
            var7 = 0.0F;
         } else {
            Intrinsics.checkNotNullExpressionValue(var11, "it.ty ?: 0.0f");
            var7 = var11;
         }

         var10.setValues(new float[]{var2, var4, var6, var3, var5, var7, 0.0F, 0.0F, 1.0F});
         this.transform = var10;
      }

   }

   private final void parseTransform(JSONObject var1) {
      JSONObject var14 = var1.optJSONObject("transform");
      if (var14 != null) {
         Matrix var15 = new Matrix();
         double var10 = var14.optDouble("a", 1.0);
         double var12 = var14.optDouble("b", 0.0);
         double var4 = var14.optDouble("c", 0.0);
         double var6 = var14.optDouble("d", 1.0);
         double var8 = var14.optDouble("tx", 0.0);
         double var2 = var14.optDouble("ty", 0.0);
         var15.setValues(new float[]{(float)var10, (float)var4, (float)var8, (float)var12, (float)var6, (float)var2, 0.0F, 0.0F, 1.0F});
         this.transform = var15;
      }

   }

   private final void parseType(ShapeEntity var1) {
      ShapeEntity.ShapeType var3 = var1.type;
      if (var3 != null) {
         int var2 = SVGAVideoShapeEntity.WhenMappings.$EnumSwitchMapping$0[var3.ordinal()];
         Type var4;
         if (var2 != 1) {
            if (var2 != 2) {
               if (var2 != 3) {
                  if (var2 != 4) {
                     throw new NoWhenBranchMatchedException();
                  }

                  var4 = SVGAVideoShapeEntity.Type.keep;
               } else {
                  var4 = SVGAVideoShapeEntity.Type.ellipse;
               }
            } else {
               var4 = SVGAVideoShapeEntity.Type.rect;
            }
         } else {
            var4 = SVGAVideoShapeEntity.Type.shape;
         }

         this.type = var4;
      }

   }

   private final void parseType(JSONObject var1) {
      String var2 = var1.optString("type");
      if (var2 != null) {
         if (StringsKt.equals(var2, "shape", true)) {
            this.type = SVGAVideoShapeEntity.Type.shape;
         } else if (StringsKt.equals(var2, "rect", true)) {
            this.type = SVGAVideoShapeEntity.Type.rect;
         } else if (StringsKt.equals(var2, "ellipse", true)) {
            this.type = SVGAVideoShapeEntity.Type.ellipse;
         } else if (StringsKt.equals(var2, "keep", true)) {
            this.type = SVGAVideoShapeEntity.Type.keep;
         }
      }

   }

   public final void buildPath() {
      if (this.shapePath == null) {
         SVGAVideoShapeEntityKt.getSharedPath().reset();
         Type var8 = this.type;
         Type var6 = SVGAVideoShapeEntity.Type.shape;
         Number var10 = null;
         Number var11 = null;
         String var7 = null;
         Map var12;
         Object var13;
         if (var8 == var6) {
            var12 = this.args;
            if (var12 != null) {
               var13 = var12.get("d");
            } else {
               var13 = null;
            }

            if (var13 instanceof String) {
               var7 = (String)var13;
            }

            if (var7 != null) {
               (new SVGAPathEntity(var7)).buildPath(SVGAVideoShapeEntityKt.getSharedPath());
            }
         } else {
            float var1;
            float var2;
            float var3;
            float var4;
            Map var9;
            Map var14;
            Object var15;
            Map var16;
            Object var17;
            Number var18;
            Number var19;
            Object var20;
            Number var21;
            if (this.type == SVGAVideoShapeEntity.Type.ellipse) {
               var12 = this.args;
               if (var12 != null) {
                  var13 = var12.get("x");
               } else {
                  var13 = null;
               }

               if (var13 instanceof Number) {
                  var18 = (Number)var13;
               } else {
                  var18 = null;
               }

               if (var18 == null) {
                  return;
               }

               var14 = this.args;
               if (var14 != null) {
                  var15 = var14.get("y");
               } else {
                  var15 = null;
               }

               if (var15 instanceof Number) {
                  var19 = (Number)var15;
               } else {
                  var19 = null;
               }

               if (var19 == null) {
                  return;
               }

               var16 = this.args;
               if (var16 != null) {
                  var17 = var16.get("radiusX");
               } else {
                  var17 = null;
               }

               if (var17 instanceof Number) {
                  var21 = (Number)var17;
               } else {
                  var21 = null;
               }

               if (var21 == null) {
                  return;
               }

               var9 = this.args;
               if (var9 != null) {
                  var20 = var9.get("radiusY");
               } else {
                  var20 = null;
               }

               if (var20 instanceof Number) {
                  var10 = (Number)var20;
               }

               if (var10 == null) {
                  return;
               }

               var2 = var18.floatValue();
               var1 = var19.floatValue();
               var3 = var21.floatValue();
               var4 = var10.floatValue();
               SVGAVideoShapeEntityKt.getSharedPath().addOval(new RectF(var2 - var3, var1 - var4, var2 + var3, var1 + var4), Direction.CW);
            } else if (this.type == SVGAVideoShapeEntity.Type.rect) {
               var12 = this.args;
               if (var12 != null) {
                  var13 = var12.get("x");
               } else {
                  var13 = null;
               }

               if (var13 instanceof Number) {
                  var18 = (Number)var13;
               } else {
                  var18 = null;
               }

               if (var18 == null) {
                  return;
               }

               var14 = this.args;
               if (var14 != null) {
                  var15 = var14.get("y");
               } else {
                  var15 = null;
               }

               if (var15 instanceof Number) {
                  var19 = (Number)var15;
               } else {
                  var19 = null;
               }

               if (var19 == null) {
                  return;
               }

               var16 = this.args;
               if (var16 != null) {
                  var17 = var16.get("width");
               } else {
                  var17 = null;
               }

               if (var17 instanceof Number) {
                  var21 = (Number)var17;
               } else {
                  var21 = null;
               }

               if (var21 == null) {
                  return;
               }

               var9 = this.args;
               if (var9 != null) {
                  var20 = var9.get("height");
               } else {
                  var20 = null;
               }

               Number var24;
               if (var20 instanceof Number) {
                  var24 = (Number)var20;
               } else {
                  var24 = null;
               }

               if (var24 == null) {
                  return;
               }

               Map var22 = this.args;
               Object var23;
               if (var22 != null) {
                  var23 = var22.get("cornerRadius");
               } else {
                  var23 = null;
               }

               if (var23 instanceof Number) {
                  var11 = (Number)var23;
               }

               if (var11 == null) {
                  return;
               }

               float var5 = var18.floatValue();
               var4 = var19.floatValue();
               var3 = var21.floatValue();
               var2 = var24.floatValue();
               var1 = var11.floatValue();
               SVGAVideoShapeEntityKt.getSharedPath().addRoundRect(new RectF(var5, var4, var3 + var5, var2 + var4), var1, var1, Direction.CW);
            }
         }

         Path var25 = new Path();
         this.shapePath = var25;
         var25.set(SVGAVideoShapeEntityKt.getSharedPath());
      }
   }

   public final Map<String, Object> getArgs() {
      return this.args;
   }

   public final Path getShapePath() {
      return this.shapePath;
   }

   public final Styles getStyles() {
      return this.styles;
   }

   public final Matrix getTransform() {
      return this.transform;
   }

   public final Type getType() {
      return this.type;
   }

   public final boolean isKeep() {
      boolean var1;
      if (this.type == SVGAVideoShapeEntity.Type.keep) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final void setShapePath(Path var1) {
      this.shapePath = var1;
   }

   @Metadata(
      d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R$\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR$\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\n@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0010@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\n@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000fR$\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR$\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR$\u0010 \u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\u001f@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006%"},
      d2 = {"Lcom/opensource/svgaplayer/entities/SVGAVideoShapeEntity$Styles;", "", "()V", "<set-?>", "", "fill", "getFill", "()I", "setFill$view_release", "(I)V", "", "lineCap", "getLineCap", "()Ljava/lang/String;", "setLineCap$view_release", "(Ljava/lang/String;)V", "", "lineDash", "getLineDash", "()[F", "setLineDash$view_release", "([F)V", "lineJoin", "getLineJoin", "setLineJoin$view_release", "miterLimit", "getMiterLimit", "setMiterLimit$view_release", "stroke", "getStroke", "setStroke$view_release", "", "strokeWidth", "getStrokeWidth", "()F", "setStrokeWidth$view_release", "(F)V", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Styles {
      private int fill;
      private String lineCap = "butt";
      private float[] lineDash = new float[0];
      private String lineJoin = "miter";
      private int miterLimit;
      private int stroke;
      private float strokeWidth;

      public final int getFill() {
         return this.fill;
      }

      public final String getLineCap() {
         return this.lineCap;
      }

      public final float[] getLineDash() {
         return this.lineDash;
      }

      public final String getLineJoin() {
         return this.lineJoin;
      }

      public final int getMiterLimit() {
         return this.miterLimit;
      }

      public final int getStroke() {
         return this.stroke;
      }

      public final float getStrokeWidth() {
         return this.strokeWidth;
      }

      public final void setFill$view_release(int var1) {
         this.fill = var1;
      }

      public final void setLineCap$view_release(String var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.lineCap = var1;
      }

      public final void setLineDash$view_release(float[] var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.lineDash = var1;
      }

      public final void setLineJoin$view_release(String var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.lineJoin = var1;
      }

      public final void setMiterLimit$view_release(int var1) {
         this.miterLimit = var1;
      }

      public final void setStroke$view_release(int var1) {
         this.stroke = var1;
      }

      public final void setStrokeWidth$view_release(float var1) {
         this.strokeWidth = var1;
      }
   }

   @Metadata(
      d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"},
      d2 = {"Lcom/opensource/svgaplayer/entities/SVGAVideoShapeEntity$Type;", "", "(Ljava/lang/String;I)V", "shape", "rect", "ellipse", "keep", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static enum Type {
      private static final Type[] $VALUES = $values();
      ellipse,
      keep,
      rect,
      shape;

      // $FF: synthetic method
      private static final Type[] $values() {
         return new Type[]{shape, rect, ellipse, keep};
      }
   }

   // $FF: synthetic class
   @Metadata(
      k = 3,
      mv = {1, 6, 0},
      xi = 48
   )
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;
      public static final int[] $EnumSwitchMapping$1;
      public static final int[] $EnumSwitchMapping$2;

      static {
         int[] var0 = new int[ShapeEntity.ShapeType.values().length];
         var0[ShapeEntity.ShapeType.SHAPE.ordinal()] = 1;
         var0[ShapeEntity.ShapeType.RECT.ordinal()] = 2;
         var0[ShapeEntity.ShapeType.ELLIPSE.ordinal()] = 3;
         var0[ShapeEntity.ShapeType.KEEP.ordinal()] = 4;
         $EnumSwitchMapping$0 = var0;
         var0 = new int[ShapeEntity.ShapeStyle.LineCap.values().length];
         var0[ShapeEntity.ShapeStyle.LineCap.LineCap_BUTT.ordinal()] = 1;
         var0[ShapeEntity.ShapeStyle.LineCap.LineCap_ROUND.ordinal()] = 2;
         var0[ShapeEntity.ShapeStyle.LineCap.LineCap_SQUARE.ordinal()] = 3;
         $EnumSwitchMapping$1 = var0;
         var0 = new int[ShapeEntity.ShapeStyle.LineJoin.values().length];
         var0[ShapeEntity.ShapeStyle.LineJoin.LineJoin_BEVEL.ordinal()] = 1;
         var0[ShapeEntity.ShapeStyle.LineJoin.LineJoin_MITER.ordinal()] = 2;
         var0[ShapeEntity.ShapeStyle.LineJoin.LineJoin_ROUND.ordinal()] = 3;
         $EnumSwitchMapping$2 = var0;
      }
   }
}
