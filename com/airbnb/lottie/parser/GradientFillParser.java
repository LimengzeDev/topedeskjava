package com.airbnb.lottie.parser;

import android.graphics.Path;
import android.graphics.Path.FillType;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableGradientColorValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.animatable.AnimatablePointValue;
import com.airbnb.lottie.model.content.GradientFill;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.value.Keyframe;
import java.io.IOException;
import java.util.Collections;

class GradientFillParser {
   private static final JsonReader.Options GRADIENT_NAMES = JsonReader.Options.of("p", "k");
   private static final JsonReader.Options NAMES = JsonReader.Options.of("nm", "g", "o", "t", "s", "e", "r", "hd");

   private GradientFillParser() {
   }

   static GradientFill parse(JsonReader var0, LottieComposition var1) throws IOException {
      Path.FillType var11 = FillType.WINDING;
      Object var13 = null;
      String var10 = null;
      GradientType var12 = null;
      Object var7 = var12;
      boolean var4 = false;
      Object var8 = var12;
      Object var9 = var12;
      AnimatableIntegerValue var5 = (AnimatableIntegerValue)var13;

      while(true) {
         while(var0.hasNext()) {
            switch (var0.selectName(NAMES)) {
               case 0:
                  var10 = var0.nextString();
                  break;
               case 1:
                  int var2 = -1;
                  var0.beginObject();

                  while(var0.hasNext()) {
                     int var3 = var0.selectName(GRADIENT_NAMES);
                     if (var3 != 0) {
                        if (var3 != 1) {
                           var0.skipName();
                           var0.skipValue();
                        } else {
                           var9 = AnimatableValueParser.parseGradientColor(var0, var1, var2);
                        }
                     } else {
                        var2 = var0.nextInt();
                     }
                  }

                  var0.endObject();
                  break;
               case 2:
                  var5 = AnimatableValueParser.parseInteger(var0, var1);
                  break;
               case 3:
                  GradientType var14;
                  if (var0.nextInt() == 1) {
                     var14 = GradientType.LINEAR;
                  } else {
                     var14 = GradientType.RADIAL;
                  }

                  var12 = var14;
                  break;
               case 4:
                  var8 = AnimatableValueParser.parsePoint(var0, var1);
                  break;
               case 5:
                  var7 = AnimatableValueParser.parsePoint(var0, var1);
                  break;
               case 6:
                  Path.FillType var6;
                  if (var0.nextInt() == 1) {
                     var6 = FillType.WINDING;
                  } else {
                     var6 = FillType.EVEN_ODD;
                  }

                  var11 = var6;
                  break;
               case 7:
                  var4 = var0.nextBoolean();
                  break;
               default:
                  var0.skipName();
                  var0.skipValue();
            }
         }

         if (var5 == null) {
            var5 = new AnimatableIntegerValue(Collections.singletonList(new Keyframe(100)));
         }

         return new GradientFill(var10, var12, var11, (AnimatableGradientColorValue)var9, var5, (AnimatablePointValue)var8, (AnimatablePointValue)var7, (AnimatableFloatValue)null, (AnimatableFloatValue)null, var4);
      }
   }
}
