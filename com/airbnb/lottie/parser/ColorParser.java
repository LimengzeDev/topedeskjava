package com.airbnb.lottie.parser;

import android.graphics.Color;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

public class ColorParser implements ValueParser<Integer> {
   public static final ColorParser INSTANCE = new ColorParser();

   private ColorParser() {
   }

   public Integer parse(JsonReader var1, float var2) throws IOException {
      boolean var19;
      if (var1.peek() == JsonReader.Token.BEGIN_ARRAY) {
         var19 = true;
      } else {
         var19 = false;
      }

      if (var19) {
         var1.beginArray();
      }

      double var15 = var1.nextDouble();
      double var17 = var1.nextDouble();
      double var13 = var1.nextDouble();
      double var3;
      if (var1.peek() == JsonReader.Token.NUMBER) {
         var3 = var1.nextDouble();
      } else {
         var3 = 1.0;
      }

      if (var19) {
         var1.endArray();
      }

      double var7 = var15;
      double var5 = var17;
      double var11 = var13;
      double var9 = var3;
      if (var15 <= 1.0) {
         var7 = var15;
         var5 = var17;
         var11 = var13;
         var9 = var3;
         if (var17 <= 1.0) {
            var7 = var15;
            var5 = var17;
            var11 = var13;
            var9 = var3;
            if (var13 <= 1.0) {
               var15 *= 255.0;
               var17 *= 255.0;
               var13 *= 255.0;
               var7 = var15;
               var5 = var17;
               var11 = var13;
               var9 = var3;
               if (var3 <= 1.0) {
                  var9 = var3 * 255.0;
                  var11 = var13;
                  var5 = var17;
                  var7 = var15;
               }
            }
         }
      }

      return Color.argb((int)var9, (int)var7, (int)var5, (int)var11);
   }
}
