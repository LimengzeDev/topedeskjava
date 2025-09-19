package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.content.Repeater;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

class RepeaterParser {
   private static final JsonReader.Options NAMES = JsonReader.Options.of("nm", "c", "o", "tr", "hd");

   private RepeaterParser() {
   }

   static Repeater parse(JsonReader var0, LottieComposition var1) throws IOException {
      String var7 = null;
      AnimatableFloatValue var6 = null;
      AnimatableFloatValue var4 = var6;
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
                     var5 = AnimatableTransformParser.parse(var0, var1);
                  }
               } else {
                  var4 = AnimatableValueParser.parseFloat(var0, var1, false);
               }
            } else {
               var6 = AnimatableValueParser.parseFloat(var0, var1, false);
            }
         } else {
            var7 = var0.nextString();
         }
      }

      return new Repeater(var7, var6, var4, (AnimatableTransform)var5, var3);
   }
}
