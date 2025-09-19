package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableColorValue;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.content.ShapeStroke;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.value.Keyframe;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

class ShapeStrokeParser {
   private static final JsonReader.Options DASH_PATTERN_NAMES = JsonReader.Options.of("n", "v");
   private static final JsonReader.Options NAMES = JsonReader.Options.of("nm", "c", "w", "o", "lc", "lj", "ml", "hd", "d");

   private ShapeStrokeParser() {
   }

   static ShapeStroke parse(JsonReader var0, LottieComposition var1) throws IOException {
      ArrayList var14 = new ArrayList();
      String var11 = null;
      AnimatableFloatValue var6 = null;
      AnimatableColorValue var10 = null;
      AnimatableFloatValue var9 = null;
      ShapeStroke.LineCapType var8 = null;
      ShapeStroke.LineJoinType var7 = null;
      float var2 = 0.0F;
      boolean var4 = false;
      AnimatableIntegerValue var5 = null;

      while(true) {
         while(var0.hasNext()) {
            switch (var0.selectName(NAMES)) {
               case 0:
                  var11 = var0.nextString();
                  break;
               case 1:
                  var10 = AnimatableValueParser.parseColor(var0, var1);
                  break;
               case 2:
                  var9 = AnimatableValueParser.parseFloat(var0, var1);
                  break;
               case 3:
                  var5 = AnimatableValueParser.parseInteger(var0, var1);
                  break;
               case 4:
                  var8 = ShapeStroke.LineCapType.values()[var0.nextInt() - 1];
                  break;
               case 5:
                  var7 = ShapeStroke.LineJoinType.values()[var0.nextInt() - 1];
                  break;
               case 6:
                  var2 = (float)var0.nextDouble();
                  break;
               case 7:
                  var4 = var0.nextBoolean();
                  break;
               case 8:
                  var0.beginArray();
                  AnimatableFloatValue var12 = var6;

                  while(var0.hasNext()) {
                     var0.beginObject();
                     var6 = null;

                     while(var0.hasNext()) {
                        int var3 = var0.selectName(DASH_PATTERN_NAMES);
                        if (var3 != 0) {
                           if (var3 != 1) {
                              var0.skipName();
                              var0.skipValue();
                           } else {
                              var6 = AnimatableValueParser.parseFloat(var0, var1);
                           }
                        } else {
                           var13 = var0.nextString();
                        }
                     }

                     byte var16;
                     label76: {
                        var0.endObject();
                        var13.hashCode();
                        switch (var13) {
                           case "d":
                              var16 = 0;
                              break label76;
                           case "g":
                              var16 = 1;
                              break label76;
                           case "o":
                              var16 = 2;
                              break label76;
                        }

                        var16 = -1;
                     }

                     switch (var16) {
                        case 0:
                        case 1:
                           var1.setHasDashPattern(true);
                           var14.add(var6);
                           break;
                        case 2:
                           var12 = var6;
                     }
                  }

                  var0.endArray();
                  var6 = var12;
                  if (var14.size() == 1) {
                     var14.add((AnimatableFloatValue)var14.get(0));
                     var6 = var12;
                  }
                  break;
               default:
                  var0.skipValue();
            }
         }

         AnimatableIntegerValue var15 = var5;
         if (var5 == null) {
            var15 = new AnimatableIntegerValue(Collections.singletonList(new Keyframe(100)));
         }

         return new ShapeStroke(var11, var6, var14, var10, var15, var9, var8, var7, var2, var4);
      }
   }
}
