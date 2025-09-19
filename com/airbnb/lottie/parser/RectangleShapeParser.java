package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableValue;
import com.airbnb.lottie.model.content.RectangleShape;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

class RectangleShapeParser {
   private static final JsonReader.Options NAMES = JsonReader.Options.of("nm", "p", "s", "r", "hd");

   private RectangleShapeParser() {
   }

   static RectangleShape parse(JsonReader var0, LottieComposition var1) throws IOException {
      String var7 = null;
      AnimatableValue var6 = null;
      Object var4 = var6;
      Object var5 = var6;
      boolean var3 = false;

      while(var0.hasNext()) {
         int var2 = var0.selectName(NAMES);
         if (var2 != 0) {
            if (var2 != 1) {
               if (var2 != 2) {
                  if (var2 != 3) {
                     if (var2 != 4) {
                        var0.skipValue();
                     } else {
                        var3 = var0.nextBoolean();
                     }
                  } else {
                     var5 = AnimatableValueParser.parseFloat(var0, var1);
                  }
               } else {
                  var4 = AnimatableValueParser.parsePoint(var0, var1);
               }
            } else {
               var6 = AnimatablePathValueParser.parseSplitPath(var0, var1);
            }
         } else {
            var7 = var0.nextString();
         }
      }

      return new RectangleShape(var7, var6, (AnimatableValue)var4, (AnimatableFloatValue)var5, var3);
   }
}
