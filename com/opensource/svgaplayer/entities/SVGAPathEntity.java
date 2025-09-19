package com.opensource.svgaplayer.entities;

import android.graphics.Path;
import com.opensource.svgaplayer.utils.SVGAPoint;
import java.util.StringTokenizer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0006J \u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"},
   d2 = {"Lcom/opensource/svgaplayer/entities/SVGAPathEntity;", "", "originValue", "", "(Ljava/lang/String;)V", "cachedPath", "Landroid/graphics/Path;", "replacedValue", "buildPath", "", "toPath", "operate", "finalPath", "method", "args", "Ljava/util/StringTokenizer;", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class SVGAPathEntity {
   private Path cachedPath;
   private final String replacedValue;

   public SVGAPathEntity(String var1) {
      Intrinsics.checkNotNullParameter(var1, "originValue");
      super();
      String var2 = var1;
      if (StringsKt.contains$default((CharSequence)var1, (CharSequence)",", false, 2, (Object)null)) {
         var2 = StringsKt.replace$default(var1, ",", " ", false, 4, (Object)null);
      }

      this.replacedValue = var2;
   }

   private final void operate(Path var1, String var2, StringTokenizer var3) {
      float var8 = 0.0F;
      float var7 = 0.0F;
      float var6 = 0.0F;
      float var5 = 0.0F;
      float var4 = 0.0F;
      float var19 = 0.0F;
      int var20 = 0;

      float var14;
      float var15;
      float var16;
      float var17;
      float var18;
      while(true) {
         var14 = var8;
         var18 = var7;
         var16 = var6;
         var15 = var5;
         var17 = var4;
         float var13 = var8;
         float var10 = var7;
         float var9 = var6;
         float var11 = var5;
         float var12 = var4;

         label165: {
            label164: {
               label173: {
                  boolean var10001;
                  try {
                     if (!var3.hasMoreTokens()) {
                        break;
                     }
                  } catch (Exception var32) {
                     var10001 = false;
                     break label173;
                  }

                  var13 = var8;
                  var10 = var7;
                  var9 = var6;
                  var11 = var5;
                  var12 = var4;

                  String var22;
                  try {
                     var22 = var3.nextToken();
                  } catch (Exception var31) {
                     var10001 = false;
                     break label173;
                  }

                  var13 = var8;
                  var10 = var7;
                  var9 = var6;
                  var11 = var5;
                  var12 = var4;

                  try {
                     Intrinsics.checkNotNullExpressionValue(var22, "s");
                  } catch (Exception var30) {
                     var10001 = false;
                     break label173;
                  }

                  var13 = var8;
                  var10 = var7;
                  var9 = var6;
                  var11 = var5;
                  var12 = var4;

                  boolean var21;
                  label150: {
                     label149: {
                        try {
                           if (((CharSequence)var22).length() == 0) {
                              break label149;
                           }
                        } catch (Exception var29) {
                           var10001 = false;
                           break label173;
                        }

                        var21 = false;
                        break label150;
                     }

                     var21 = true;
                  }

                  if (var21) {
                     continue;
                  }

                  var14 = var8;
                  if (var20 == 0) {
                     var13 = var8;
                     var10 = var7;
                     var9 = var6;
                     var11 = var5;
                     var12 = var4;

                     try {
                        var14 = Float.parseFloat(var22);
                     } catch (Exception var28) {
                        var10001 = false;
                        break label173;
                     }
                  }

                  var15 = var7;
                  if (var20 == 1) {
                     var13 = var14;
                     var10 = var7;
                     var9 = var6;
                     var11 = var5;
                     var12 = var4;

                     try {
                        var15 = Float.parseFloat(var22);
                     } catch (Exception var27) {
                        var10001 = false;
                        break label173;
                     }
                  }

                  var16 = var6;
                  if (var20 == 2) {
                     var13 = var14;
                     var10 = var15;
                     var9 = var6;
                     var11 = var5;
                     var12 = var4;

                     try {
                        var16 = Float.parseFloat(var22);
                     } catch (Exception var26) {
                        var10001 = false;
                        break label173;
                     }
                  }

                  var17 = var5;
                  if (var20 == 3) {
                     var13 = var14;
                     var10 = var15;
                     var9 = var16;
                     var11 = var5;
                     var12 = var4;

                     try {
                        var17 = Float.parseFloat(var22);
                     } catch (Exception var25) {
                        var10001 = false;
                        break label173;
                     }
                  }

                  var18 = var4;
                  if (var20 == 4) {
                     var13 = var14;
                     var10 = var15;
                     var9 = var16;
                     var11 = var17;
                     var12 = var4;

                     try {
                        var18 = Float.parseFloat(var22);
                     } catch (Exception var24) {
                        var10001 = false;
                        break label173;
                     }
                  }

                  var9 = var19;
                  if (var20 != 5) {
                     break label165;
                  }

                  var13 = var14;
                  var10 = var15;
                  var9 = var16;
                  var11 = var17;
                  var12 = var18;

                  try {
                     var4 = Float.parseFloat(var22);
                     break label164;
                  } catch (Exception var23) {
                     var10001 = false;
                  }
               }

               var14 = var13;
               var18 = var10;
               var16 = var9;
               var15 = var11;
               var17 = var12;
               break;
            }

            var9 = var4;
         }

         ++var20;
         var8 = var14;
         var7 = var15;
         var6 = var16;
         var5 = var17;
         var4 = var18;
         var19 = var9;
      }

      SVGAPoint var34 = new SVGAPoint(0.0F, 0.0F, 0.0F);
      SVGAPoint var33;
      if (Intrinsics.areEqual(var2, "M")) {
         var1.moveTo(var14, var18);
         var33 = new SVGAPoint(var14, var18, 0.0F);
      } else {
         var33 = var34;
         if (Intrinsics.areEqual(var2, "m")) {
            var1.rMoveTo(var14, var18);
            var33 = new SVGAPoint(var34.getX() + var14, var34.getY() + var18, 0.0F);
         }
      }

      if (Intrinsics.areEqual(var2, "L")) {
         var1.lineTo(var14, var18);
      } else if (Intrinsics.areEqual(var2, "l")) {
         var1.rLineTo(var14, var18);
      }

      if (Intrinsics.areEqual(var2, "C")) {
         var1.cubicTo(var14, var18, var16, var15, var17, var19);
      } else if (Intrinsics.areEqual(var2, "c")) {
         var1.rCubicTo(var14, var18, var16, var15, var17, var19);
      }

      if (Intrinsics.areEqual(var2, "Q")) {
         var1.quadTo(var14, var18, var16, var15);
      } else if (Intrinsics.areEqual(var2, "q")) {
         var1.rQuadTo(var14, var18, var16, var15);
      }

      if (Intrinsics.areEqual(var2, "H")) {
         var1.lineTo(var14, var33.getY());
      } else if (Intrinsics.areEqual(var2, "h")) {
         var1.rLineTo(var14, 0.0F);
      }

      if (Intrinsics.areEqual(var2, "V")) {
         var1.lineTo(var33.getX(), var14);
      } else if (Intrinsics.areEqual(var2, "v")) {
         var1.rLineTo(0.0F, var14);
      }

      if (Intrinsics.areEqual(var2, "Z")) {
         var1.close();
      } else if (Intrinsics.areEqual(var2, "z")) {
         var1.close();
      }

   }

   public final void buildPath(Path var1) {
      Intrinsics.checkNotNullParameter(var1, "toPath");
      Path var3 = this.cachedPath;
      if (var3 != null) {
         var1.set(var3);
      } else {
         Path var5 = new Path();
         StringTokenizer var6 = new StringTokenizer(this.replacedValue, "MLHVCSQRAZmlhvcsqraz", true);
         String var7 = "";

         while(true) {
            while(true) {
               boolean var2;
               String var4;
               do {
                  if (!var6.hasMoreTokens()) {
                     this.cachedPath = var5;
                     var1.set(var5);
                     return;
                  }

                  var4 = var6.nextToken();
                  Intrinsics.checkNotNullExpressionValue(var4, "segment");
                  if (((CharSequence)var4).length() == 0) {
                     var2 = true;
                  } else {
                     var2 = false;
                  }
               } while(var2);

               if (SVGAPathEntityKt.access$getVALID_METHODS$p().contains(var4)) {
                  if (Intrinsics.areEqual(var4, "Z") || Intrinsics.areEqual(var4, "z")) {
                     this.operate(var5, var4, new StringTokenizer("", ""));
                  }

                  var7 = var4;
               } else {
                  this.operate(var5, var7, new StringTokenizer(var4, " "));
               }
            }
         }
      }
   }
}
