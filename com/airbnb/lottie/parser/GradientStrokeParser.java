package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableGradientColorValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.animatable.AnimatablePointValue;
import com.airbnb.lottie.model.content.GradientStroke;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.content.ShapeStroke;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.value.Keyframe;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

class GradientStrokeParser {
   private static final JsonReader.Options DASH_PATTERN_NAMES = JsonReader.Options.of("n", "v");
   private static final JsonReader.Options GRADIENT_NAMES = JsonReader.Options.of("p", "k");
   private static final JsonReader.Options NAMES = JsonReader.Options.of("nm", "g", "o", "t", "s", "e", "w", "lc", "lj", "ml", "hd", "d");

   private GradientStrokeParser() {
   }

   static GradientStroke parse(JsonReader var0, LottieComposition var1) throws IOException {
      ArrayList var18 = new ArrayList();
      String var14 = null;
      GradientType var16 = null;
      AnimatableGradientColorValue var15 = null;
      AnimatablePointValue var13 = null;
      AnimatablePointValue var12 = null;
      AnimatableFloatValue var11 = null;
      ShapeStroke.LineCapType var10 = null;
      ShapeStroke.LineJoinType var9 = null;
      float var2 = 0.0F;
      AnimatableFloatValue var6 = null;
      boolean var5 = false;
      AnimatableIntegerValue var7 = null;

      while(true) {
         label75:
         while(var0.hasNext()) {
            int var3;
            switch (var0.selectName(NAMES)) {
               case 0:
                  var14 = var0.nextString();
                  break;
               case 1:
                  var3 = -1;
                  var0.beginObject();
                  AnimatableGradientColorValue var21 = var15;

                  while(var0.hasNext()) {
                     int var4 = var0.selectName(GRADIENT_NAMES);
                     if (var4 != 0) {
                        if (var4 != 1) {
                           var0.skipName();
                           var0.skipValue();
                        } else {
                           var21 = AnimatableValueParser.parseGradientColor(var0, var1, var3);
                        }
                     } else {
                        var3 = var0.nextInt();
                     }
                  }

                  var0.endObject();
                  var15 = var21;
                  break;
               case 2:
                  var7 = AnimatableValueParser.parseInteger(var0, var1);
                  break;
               case 3:
                  GradientType var20;
                  if (var0.nextInt() == 1) {
                     var20 = GradientType.LINEAR;
                  } else {
                     var20 = GradientType.RADIAL;
                  }

                  var16 = var20;
                  break;
               case 4:
                  var13 = AnimatableValueParser.parsePoint(var0, var1);
                  break;
               case 5:
                  var12 = AnimatableValueParser.parsePoint(var0, var1);
                  break;
               case 6:
                  var11 = AnimatableValueParser.parseFloat(var0, var1);
                  break;
               case 7:
                  var10 = ShapeStroke.LineCapType.values()[var0.nextInt() - 1];
                  break;
               case 8:
                  var9 = ShapeStroke.LineJoinType.values()[var0.nextInt() - 1];
                  break;
               case 9:
                  var2 = (float)var0.nextDouble();
                  break;
               case 10:
                  var5 = var0.nextBoolean();
                  break;
               case 11:
                  var0.beginArray();

                  while(true) {
                     while(var0.hasNext()) {
                        var0.beginObject();
                        String var17 = null;
                        AnimatableFloatValue var8 = null;

                        while(var0.hasNext()) {
                           var3 = var0.selectName(DASH_PATTERN_NAMES);
                           if (var3 != 0) {
                              if (var3 != 1) {
                                 var0.skipName();
                                 var0.skipValue();
                              } else {
                                 var8 = AnimatableValueParser.parseFloat(var0, var1);
                              }
                           } else {
                              var17 = var0.nextString();
                           }
                        }

                        var0.endObject();
                        if (var17.equals("o")) {
                           var6 = var8;
                        } else if (var17.equals("d") || var17.equals("g")) {
                           var1.setHasDashPattern(true);
                           var18.add(var8);
                        }
                     }

                     var0.endArray();
                     if (var18.size() == 1) {
                        var18.add((AnimatableFloatValue)var18.get(0));
                     }
                     continue label75;
                  }
               default:
                  var0.skipName();
                  var0.skipValue();
            }
         }

         AnimatableIntegerValue var19 = var7;
         if (var7 == null) {
            var19 = new AnimatableIntegerValue(Collections.singletonList(new Keyframe(100)));
         }

         return new GradientStroke(var14, var16, var15, var19, var13, var12, var11, var10, var9, var2, var18, var6, var5);
      }
   }
}
