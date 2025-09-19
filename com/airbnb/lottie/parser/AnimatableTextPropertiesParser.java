package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableColorValue;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableTextProperties;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

public class AnimatableTextPropertiesParser {
   private static final JsonReader.Options ANIMATABLE_PROPERTIES_NAMES = JsonReader.Options.of("fc", "sc", "sw", "t");
   private static final JsonReader.Options PROPERTIES_NAMES = JsonReader.Options.of("a");

   private AnimatableTextPropertiesParser() {
   }

   public static AnimatableTextProperties parse(JsonReader var0, LottieComposition var1) throws IOException {
      var0.beginObject();
      AnimatableTextProperties var2 = null;

      while(var0.hasNext()) {
         if (var0.selectName(PROPERTIES_NAMES) != 0) {
            var0.skipName();
            var0.skipValue();
         } else {
            var2 = parseAnimatableTextProperties(var0, var1);
         }
      }

      var0.endObject();
      if (var2 == null) {
         return new AnimatableTextProperties((AnimatableColorValue)null, (AnimatableColorValue)null, (AnimatableFloatValue)null, (AnimatableFloatValue)null);
      } else {
         return var2;
      }
   }

   private static AnimatableTextProperties parseAnimatableTextProperties(JsonReader var0, LottieComposition var1) throws IOException {
      var0.beginObject();
      AnimatableColorValue var6 = null;
      AnimatableColorValue var5 = null;
      AnimatableFloatValue var4 = null;
      AnimatableFloatValue var3 = var4;

      while(var0.hasNext()) {
         int var2 = var0.selectName(ANIMATABLE_PROPERTIES_NAMES);
         if (var2 != 0) {
            if (var2 != 1) {
               if (var2 != 2) {
                  if (var2 != 3) {
                     var0.skipName();
                     var0.skipValue();
                  } else {
                     var3 = AnimatableValueParser.parseFloat(var0, var1);
                  }
               } else {
                  var4 = AnimatableValueParser.parseFloat(var0, var1);
               }
            } else {
               var5 = AnimatableValueParser.parseColor(var0, var1);
            }
         } else {
            var6 = AnimatableValueParser.parseColor(var0, var1);
         }
      }

      var0.endObject();
      return new AnimatableTextProperties(var6, var5, var4, var3);
   }
}
