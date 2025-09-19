package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableColorValue;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

public class DropShadowEffectParser {
   private static final JsonReader.Options DROP_SHADOW_EFFECT_NAMES = JsonReader.Options.of("ef");
   private static final JsonReader.Options INNER_EFFECT_NAMES = JsonReader.Options.of("nm", "v");
   private AnimatableColorValue color;
   private AnimatableFloatValue direction;
   private AnimatableFloatValue distance;
   private AnimatableFloatValue opacity;
   private AnimatableFloatValue radius;

   private void maybeParseInnerEffect(JsonReader var1, LottieComposition var2) throws IOException {
      var1.beginObject();

      while(true) {
         while(true) {
            while(var1.hasNext()) {
               int var4 = var1.selectName(INNER_EFFECT_NAMES);
               if (var4 != 0) {
                  byte var3 = 1;
                  if (var4 != 1) {
                     var1.skipName();
                     var1.skipValue();
                  } else {
                     label53: {
                        var5.hashCode();
                        switch (var5) {
                           case "Distance":
                              var3 = 0;
                              break label53;
                           case "Opacity":
                           case "Direction":
                              var3 = 2;
                              break label53;
                           case "Shadow Color":
                              var3 = 3;
                              break label53;
                           case "Softness":
                              var3 = 4;
                              break label53;
                        }

                        var3 = -1;
                     }

                     switch (var3) {
                        case 0:
                           this.distance = AnimatableValueParser.parseFloat(var1, var2);
                           break;
                        case 1:
                           this.opacity = AnimatableValueParser.parseFloat(var1, var2, false);
                           break;
                        case 2:
                           this.direction = AnimatableValueParser.parseFloat(var1, var2, false);
                           break;
                        case 3:
                           this.color = AnimatableValueParser.parseColor(var1, var2);
                           break;
                        case 4:
                           this.radius = AnimatableValueParser.parseFloat(var1, var2);
                           break;
                        default:
                           var1.skipValue();
                     }
                  }
               } else {
                  var5 = var1.nextString();
               }
            }

            var1.endObject();
            return;
         }
      }
   }

   DropShadowEffect parse(JsonReader var1, LottieComposition var2) throws IOException {
      while(var1.hasNext()) {
         if (var1.selectName(DROP_SHADOW_EFFECT_NAMES) != 0) {
            var1.skipName();
            var1.skipValue();
         } else {
            var1.beginArray();

            while(var1.hasNext()) {
               this.maybeParseInnerEffect(var1, var2);
            }

            var1.endArray();
         }
      }

      AnimatableColorValue var7 = this.color;
      if (var7 != null) {
         AnimatableFloatValue var5 = this.opacity;
         if (var5 != null) {
            AnimatableFloatValue var3 = this.direction;
            if (var3 != null) {
               AnimatableFloatValue var4 = this.distance;
               if (var4 != null) {
                  AnimatableFloatValue var6 = this.radius;
                  if (var6 != null) {
                     return new DropShadowEffect(var7, var5, var3, var4, var6);
                  }
               }
            }
         }
      }

      return null;
   }
}
