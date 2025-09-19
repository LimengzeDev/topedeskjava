package com.airbnb.lottie.parser;

import android.graphics.Path;
import android.graphics.Path.FillType;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableColorValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.content.ShapeFill;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.value.Keyframe;
import java.io.IOException;
import java.util.Collections;

class ShapeFillParser {
   private static final JsonReader.Options NAMES = JsonReader.Options.of("nm", "c", "o", "fillEnabled", "r", "hd");

   private ShapeFillParser() {
   }

   static ShapeFill parse(JsonReader var0, LottieComposition var1) throws IOException {
      AnimatableIntegerValue var6 = null;
      String var8 = null;
      AnimatableColorValue var7 = null;
      int var2 = 1;
      boolean var5 = false;
      boolean var4 = false;

      while(var0.hasNext()) {
         int var3 = var0.selectName(NAMES);
         if (var3 != 0) {
            if (var3 != 1) {
               if (var3 != 2) {
                  if (var3 != 3) {
                     if (var3 != 4) {
                        if (var3 != 5) {
                           var0.skipName();
                           var0.skipValue();
                        } else {
                           var4 = var0.nextBoolean();
                        }
                     } else {
                        var2 = var0.nextInt();
                     }
                  } else {
                     var5 = var0.nextBoolean();
                  }
               } else {
                  var6 = AnimatableValueParser.parseInteger(var0, var1);
               }
            } else {
               var7 = AnimatableValueParser.parseColor(var0, var1);
            }
         } else {
            var8 = var0.nextString();
         }
      }

      AnimatableIntegerValue var9;
      if (var6 == null) {
         var9 = new AnimatableIntegerValue(Collections.singletonList(new Keyframe(100)));
      } else {
         var9 = var6;
      }

      Path.FillType var10;
      if (var2 == 1) {
         var10 = FillType.WINDING;
      } else {
         var10 = FillType.EVEN_ODD;
      }

      return new ShapeFill(var8, var5, var10, var7, var9, var4);
   }
}
