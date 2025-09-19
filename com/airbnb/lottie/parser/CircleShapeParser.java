package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatablePointValue;
import com.airbnb.lottie.model.animatable.AnimatableValue;
import com.airbnb.lottie.model.content.CircleShape;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

class CircleShapeParser {
   private static final JsonReader.Options NAMES = JsonReader.Options.of("nm", "p", "s", "hd", "d");

   private CircleShapeParser() {
   }

   static CircleShape parse(JsonReader var0, LottieComposition var1, int var2) throws IOException {
      boolean var3;
      if (var2 == 3) {
         var3 = true;
      } else {
         var3 = false;
      }

      String var7 = null;
      AnimatableValue var6 = null;
      Object var5 = var6;
      boolean var4 = false;

      while(var0.hasNext()) {
         var2 = var0.selectName(NAMES);
         if (var2 != 0) {
            if (var2 != 1) {
               if (var2 != 2) {
                  if (var2 != 3) {
                     if (var2 != 4) {
                        var0.skipName();
                        var0.skipValue();
                     } else if (var0.nextInt() == 3) {
                        var3 = true;
                     } else {
                        var3 = false;
                     }
                  } else {
                     var4 = var0.nextBoolean();
                  }
               } else {
                  var5 = AnimatableValueParser.parsePoint(var0, var1);
               }
            } else {
               var6 = AnimatablePathValueParser.parseSplitPath(var0, var1);
            }
         } else {
            var7 = var0.nextString();
         }
      }

      return new CircleShape(var7, var6, (AnimatablePointValue)var5, var3, var4);
   }
}
