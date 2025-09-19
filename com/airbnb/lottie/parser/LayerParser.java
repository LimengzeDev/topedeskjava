package com.airbnb.lottie.parser;

import android.graphics.Color;
import android.graphics.Rect;
import android.view.animation.Interpolator;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableTextFrame;
import com.airbnb.lottie.model.animatable.AnimatableTextProperties;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.content.BlurEffect;
import com.airbnb.lottie.model.content.ContentModel;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.Keyframe;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

public class LayerParser {
   private static final JsonReader.Options EFFECTS_NAMES = JsonReader.Options.of("ty", "nm");
   private static final JsonReader.Options NAMES = JsonReader.Options.of("nm", "ind", "refId", "ty", "parent", "sw", "sh", "sc", "ks", "tt", "masksProperties", "shapes", "t", "ef", "sr", "st", "w", "h", "ip", "op", "tm", "cl", "hd");
   private static final JsonReader.Options TEXT_NAMES = JsonReader.Options.of("d", "a");

   private LayerParser() {
   }

   public static Layer parse(LottieComposition var0) {
      Rect var1 = var0.getBounds();
      return new Layer(Collections.emptyList(), var0, "__container", -1L, Layer.LayerType.PRE_COMP, -1L, (String)null, Collections.emptyList(), new AnimatableTransform(), 0, 0, 0, 0.0F, 0.0F, var1.width(), var1.height(), (AnimatableTextFrame)null, (AnimatableTextProperties)null, Collections.emptyList(), Layer.MatteType.NONE, (AnimatableFloatValue)null, false, (BlurEffect)null, (DropShadowEffect)null);
   }

   public static Layer parse(JsonReader var0, LottieComposition var1) throws IOException {
      Layer.MatteType var24 = Layer.MatteType.NONE;
      ArrayList var33 = new ArrayList();
      ArrayList var30 = new ArrayList();
      var0.beginObject();
      Float var31 = 1.0F;
      Float var32 = 0.0F;
      ArrayList var29 = null;
      String var27 = null;
      AnimatableFloatValue var20 = var27;
      long var13 = -1L;
      float var5 = 0.0F;
      int var10 = 0;
      int var9 = 0;
      int var8 = 0;
      float var4 = 1.0F;
      float var3 = 0.0F;
      int var7 = 0;
      int var6 = 0;
      boolean var12 = false;
      float var2 = 0.0F;
      long var15 = 0L;
      String var26 = var27;
      String var28 = "UNSET";
      DropShadowEffect var23 = var27;
      BlurEffect var22 = var27;
      Layer.MatteType var21 = var24;
      AnimatableTextProperties var25 = var27;
      AnimatableTextFrame var38 = var27;
      AnimatableTransform var18 = var27;
      String var19 = var27;
      Layer.LayerType var17 = var29;
      var27 = var28;

      while(true) {
         label148:
         while(var0.hasNext()) {
            int var11;
            switch (var0.selectName(NAMES)) {
               case 0:
                  var27 = var0.nextString();
                  break;
               case 1:
                  var15 = (long)var0.nextInt();
                  break;
               case 2:
                  var19 = var0.nextString();
                  break;
               case 3:
                  var11 = var0.nextInt();
                  if (var11 < Layer.LayerType.UNKNOWN.ordinal()) {
                     var17 = Layer.LayerType.values()[var11];
                  } else {
                     var17 = Layer.LayerType.UNKNOWN;
                  }
                  break;
               case 4:
                  var13 = (long)var0.nextInt();
                  break;
               case 5:
                  var10 = (int)((float)var0.nextInt() * Utils.dpScale());
                  break;
               case 6:
                  var9 = (int)((float)var0.nextInt() * Utils.dpScale());
                  break;
               case 7:
                  var8 = Color.parseColor(var0.nextString());
                  break;
               case 8:
                  var18 = AnimatableTransformParser.parse(var0, var1);
                  break;
               case 9:
                  var11 = var0.nextInt();
                  if (var11 >= Layer.MatteType.values().length) {
                     StringBuilder var41 = new StringBuilder();
                     var41.append("Unsupported matte type: ");
                     var41.append(var11);
                     var1.addWarning(var41.toString());
                  } else {
                     var21 = Layer.MatteType.values()[var11];
                     var11 = null.$SwitchMap$com$airbnb$lottie$model$layer$Layer$MatteType[var21.ordinal()];
                     if (var11 != 1) {
                        if (var11 == 2) {
                           var1.addWarning("Unsupported matte type: Luma Inverted");
                        }
                     } else {
                        var1.addWarning("Unsupported matte type: Luma");
                     }

                     var1.incrementMatteOrMaskCount(1);
                  }
                  break;
               case 10:
                  var0.beginArray();

                  while(var0.hasNext()) {
                     var33.add(MaskParser.parse(var0, var1));
                  }

                  var1.incrementMatteOrMaskCount(var33.size());
                  var0.endArray();
                  break;
               case 11:
                  var0.beginArray();

                  while(var0.hasNext()) {
                     ContentModel var40 = ContentModelParser.parse(var0, var1);
                     if (var40 != null) {
                        var30.add(var40);
                     }
                  }

                  var0.endArray();
                  break;
               case 12:
                  var0.beginObject();

                  while(true) {
                     while(true) {
                        while(var0.hasNext()) {
                           var11 = var0.selectName(TEXT_NAMES);
                           if (var11 != 0) {
                              if (var11 != 1) {
                                 var0.skipName();
                                 var0.skipValue();
                              } else {
                                 var0.beginArray();
                                 if (var0.hasNext()) {
                                    var25 = AnimatableTextPropertiesParser.parse(var0, var1);
                                 }

                                 while(var0.hasNext()) {
                                    var0.skipValue();
                                 }

                                 var0.endArray();
                              }
                           } else {
                              var38 = AnimatableValueParser.parseDocumentData(var0, var1);
                           }
                        }

                        var0.endObject();
                        continue label148;
                     }
                  }
               case 13:
                  var0.beginArray();
                  var29 = new ArrayList();
                  DropShadowEffect var39 = var23;

                  DropShadowEffect var35;
                  BlurEffect var37;
                  for(var37 = var22; var0.hasNext(); var39 = var35) {
                     var0.beginObject();
                     var35 = var39;

                     while(var0.hasNext()) {
                        var11 = var0.selectName(EFFECTS_NAMES);
                        if (var11 != 0) {
                           if (var11 != 1) {
                              var0.skipName();
                              var0.skipValue();
                           } else {
                              var29.add(var0.nextString());
                           }
                        } else {
                           var11 = var0.nextInt();
                           if (var11 == 29) {
                              var37 = BlurEffectParser.parse(var0, var1);
                           } else if (var11 == 25) {
                              var35 = (new DropShadowEffectParser()).parse(var0, var1);
                           }
                        }
                     }

                     var0.endObject();
                  }

                  var0.endArray();
                  StringBuilder var36 = new StringBuilder();
                  var36.append("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: ");
                  var36.append(var29);
                  var1.addWarning(var36.toString());
                  var22 = var37;
                  var23 = var39;
                  break;
               case 14:
                  var4 = (float)var0.nextDouble();
                  break;
               case 15:
                  var3 = (float)var0.nextDouble();
                  break;
               case 16:
                  var7 = (int)((float)var0.nextInt() * Utils.dpScale());
                  break;
               case 17:
                  var6 = (int)((float)var0.nextInt() * Utils.dpScale());
                  break;
               case 18:
                  var5 = (float)var0.nextDouble();
                  break;
               case 19:
                  var2 = (float)var0.nextDouble();
                  break;
               case 20:
                  var20 = AnimatableValueParser.parseFloat(var0, var1, false);
                  break;
               case 21:
                  var26 = var0.nextString();
                  break;
               case 22:
                  var12 = var0.nextBoolean();
                  break;
               default:
                  var0.skipName();
                  var0.skipValue();
            }
         }

         var0.endObject();
         ArrayList var34 = new ArrayList();
         if (var5 > 0.0F) {
            var34.add(new Keyframe(var1, var32, var32, (Interpolator)null, 0.0F, var5));
         }

         if (!(var2 > 0.0F)) {
            var2 = var1.getEndFrame();
         }

         var34.add(new Keyframe(var1, var31, var31, (Interpolator)null, var5, var2));
         var34.add(new Keyframe(var1, var32, var32, (Interpolator)null, var2, Float.MAX_VALUE));
         if (var27.endsWith(".ai") || "ai".equals(var26)) {
            var1.addWarning("Convert your Illustrator layers to shape layers.");
         }

         return new Layer(var30, var1, var27, var15, var17, var13, var19, var33, var18, var10, var9, var8, var4, var3, var7, var6, var38, var25, var34, var21, var20, var12, var22, var23);
      }
   }
}
