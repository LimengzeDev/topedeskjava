package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.content.BlurEffect;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

class BlurEffectParser {
   private static final JsonReader.Options BLUR_EFFECT_NAMES = JsonReader.Options.of("ef");
   private static final JsonReader.Options INNER_BLUR_EFFECT_NAMES = JsonReader.Options.of("ty", "v");

   private static BlurEffect maybeParseInnerEffect(JsonReader var0, LottieComposition var1) throws IOException {
      var0.beginObject();
      BlurEffect var5 = null;

      label26:
      while(true) {
         boolean var2 = false;
         BlurEffect var4 = var5;

         while(var0.hasNext()) {
            int var3 = var0.selectName(INNER_BLUR_EFFECT_NAMES);
            if (var3 != 0) {
               if (var3 != 1) {
                  var0.skipName();
                  var0.skipValue();
               } else if (var2) {
                  var4 = new BlurEffect(AnimatableValueParser.parseFloat(var0, var1));
               } else {
                  var0.skipValue();
               }
            } else {
               var5 = var4;
               if (var0.nextInt() != 0) {
                  continue label26;
               }

               var2 = true;
            }
         }

         var0.endObject();
         return var4;
      }
   }

   static BlurEffect parse(JsonReader var0, LottieComposition var1) throws IOException {
      BlurEffect var2 = null;

      while(true) {
         while(var0.hasNext()) {
            if (var0.selectName(BLUR_EFFECT_NAMES) != 0) {
               var0.skipName();
               var0.skipValue();
            } else {
               var0.beginArray();

               while(var0.hasNext()) {
                  BlurEffect var3 = maybeParseInnerEffect(var0, var1);
                  if (var3 != null) {
                     var2 = var3;
                  }
               }

               var0.endArray();
            }
         }

         return var2;
      }
   }
}
