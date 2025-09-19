package com.airbnb.lottie.parser;

import android.graphics.PointF;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatablePathValue;
import com.airbnb.lottie.model.animatable.AnimatableSplitDimensionPathValue;
import com.airbnb.lottie.model.animatable.AnimatableValue;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.Keyframe;
import java.io.IOException;
import java.util.ArrayList;

public class AnimatablePathValueParser {
   private static final JsonReader.Options NAMES = JsonReader.Options.of("k", "x", "y");

   private AnimatablePathValueParser() {
   }

   public static AnimatablePathValue parse(JsonReader var0, LottieComposition var1) throws IOException {
      ArrayList var2 = new ArrayList();
      if (var0.peek() == JsonReader.Token.BEGIN_ARRAY) {
         var0.beginArray();

         while(var0.hasNext()) {
            var2.add(PathKeyframeParser.parse(var0, var1));
         }

         var0.endArray();
         KeyframesParser.setEndFrames(var2);
      } else {
         var2.add(new Keyframe(JsonUtils.jsonToPoint(var0, Utils.dpScale())));
      }

      return new AnimatablePathValue(var2);
   }

   static AnimatableValue<PointF, PointF> parseSplitPath(JsonReader var0, LottieComposition var1) throws IOException {
      var0.beginObject();
      AnimatablePathValue var6 = null;
      AnimatableFloatValue var5 = null;
      AnimatableFloatValue var4 = null;
      boolean var2 = false;

      while(true) {
         while(true) {
            while(var0.peek() != JsonReader.Token.END_OBJECT) {
               int var3 = var0.selectName(NAMES);
               if (var3 != 0) {
                  if (var3 != 1) {
                     if (var3 != 2) {
                        var0.skipName();
                        var0.skipValue();
                        continue;
                     }

                     if (var0.peek() != JsonReader.Token.STRING) {
                        var4 = AnimatableValueParser.parseFloat(var0, var1);
                        continue;
                     }

                     var0.skipValue();
                  } else {
                     if (var0.peek() != JsonReader.Token.STRING) {
                        var5 = AnimatableValueParser.parseFloat(var0, var1);
                        continue;
                     }

                     var0.skipValue();
                  }

                  var2 = true;
               } else {
                  var6 = parse(var0, var1);
               }
            }

            var0.endObject();
            if (var2) {
               var1.addWarning("Lottie doesn't support expressions.");
            }

            if (var6 != null) {
               return var6;
            }

            return new AnimatableSplitDimensionPathValue(var5, var4);
         }
      }
   }
}
