package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.animation.keyframe.PathKeyframe;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.value.Keyframe;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

class KeyframesParser {
   static JsonReader.Options NAMES = JsonReader.Options.of("k");

   private KeyframesParser() {
   }

   static <T> List<Keyframe<T>> parse(JsonReader var0, LottieComposition var1, float var2, ValueParser<T> var3, boolean var4) throws IOException {
      ArrayList var5 = new ArrayList();
      if (var0.peek() == JsonReader.Token.STRING) {
         var1.addWarning("Lottie doesn't support expressions.");
         return var5;
      } else {
         var0.beginObject();

         while(true) {
            while(var0.hasNext()) {
               if (var0.selectName(NAMES) != 0) {
                  var0.skipValue();
               } else if (var0.peek() != JsonReader.Token.BEGIN_ARRAY) {
                  var5.add(KeyframeParser.parse(var0, var1, var2, var3, false, var4));
               } else {
                  var0.beginArray();
                  if (var0.peek() == JsonReader.Token.NUMBER) {
                     var5.add(KeyframeParser.parse(var0, var1, var2, var3, false, var4));
                  } else {
                     while(var0.hasNext()) {
                        var5.add(KeyframeParser.parse(var0, var1, var2, var3, true, var4));
                     }
                  }

                  var0.endArray();
               }
            }

            var0.endObject();
            setEndFrames(var5);
            return var5;
         }
      }
   }

   public static <T> void setEndFrames(List<? extends Keyframe<T>> var0) {
      int var3 = var0.size();
      int var1 = 0;

      while(true) {
         int var2 = var3 - 1;
         Keyframe var4;
         if (var1 >= var2) {
            var4 = (Keyframe)var0.get(var2);
            if ((var4.startValue == null || var4.endValue == null) && var0.size() > 1) {
               var0.remove(var4);
            }

            return;
         }

         Keyframe var5 = (Keyframe)var0.get(var1);
         var2 = var1 + 1;
         var4 = (Keyframe)var0.get(var2);
         var5.endFrame = var4.startFrame;
         var1 = var2;
         if (var5.endValue == null) {
            var1 = var2;
            if (var4.startValue != null) {
               var5.endValue = var4.startValue;
               var1 = var2;
               if (var5 instanceof PathKeyframe) {
                  ((PathKeyframe)var5).createPath();
                  var1 = var2;
               }
            }
         }
      }
   }
}
