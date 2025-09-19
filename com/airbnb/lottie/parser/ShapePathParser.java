package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableShapeValue;
import com.airbnb.lottie.model.content.ShapePath;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

class ShapePathParser {
   static JsonReader.Options NAMES = JsonReader.Options.of("nm", "ind", "ks", "hd");

   private ShapePathParser() {
   }

   static ShapePath parse(JsonReader var0, LottieComposition var1) throws IOException {
      int var2 = 0;
      String var6 = null;
      AnimatableShapeValue var5 = null;
      boolean var4 = false;

      while(var0.hasNext()) {
         int var3 = var0.selectName(NAMES);
         if (var3 != 0) {
            if (var3 != 1) {
               if (var3 != 2) {
                  if (var3 != 3) {
                     var0.skipValue();
                  } else {
                     var4 = var0.nextBoolean();
                  }
               } else {
                  var5 = AnimatableValueParser.parseShapeData(var0, var1);
               }
            } else {
               var2 = var0.nextInt();
            }
         } else {
            var6 = var0.nextString();
         }
      }

      return new ShapePath(var6, var2, var5, var4);
   }
}
