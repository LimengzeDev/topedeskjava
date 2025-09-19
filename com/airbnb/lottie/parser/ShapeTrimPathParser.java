package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

class ShapeTrimPathParser {
   private static final JsonReader.Options NAMES = JsonReader.Options.of("s", "e", "o", "nm", "m", "hd");

   private ShapeTrimPathParser() {
   }

   static ShapeTrimPath parse(JsonReader var0, LottieComposition var1) throws IOException {
      String var8 = null;
      ShapeTrimPath.Type var7 = null;
      Object var4 = var7;
      Object var5 = var7;
      Object var6 = var7;
      boolean var3 = false;

      while(var0.hasNext()) {
         int var2 = var0.selectName(NAMES);
         if (var2 != 0) {
            if (var2 != 1) {
               if (var2 != 2) {
                  if (var2 != 3) {
                     if (var2 != 4) {
                        if (var2 != 5) {
                           var0.skipValue();
                        } else {
                           var3 = var0.nextBoolean();
                        }
                     } else {
                        var7 = ShapeTrimPath.Type.forId(var0.nextInt());
                     }
                  } else {
                     var8 = var0.nextString();
                  }
               } else {
                  var6 = AnimatableValueParser.parseFloat(var0, var1, false);
               }
            } else {
               var5 = AnimatableValueParser.parseFloat(var0, var1, false);
            }
         } else {
            var4 = AnimatableValueParser.parseFloat(var0, var1, false);
         }
      }

      return new ShapeTrimPath(var8, var7, (AnimatableFloatValue)var4, (AnimatableFloatValue)var5, (AnimatableFloatValue)var6, var3);
   }
}
