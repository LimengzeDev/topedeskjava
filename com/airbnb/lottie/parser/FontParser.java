package com.airbnb.lottie.parser;

import com.airbnb.lottie.model.Font;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

class FontParser {
   private static final JsonReader.Options NAMES = JsonReader.Options.of("fFamily", "fName", "fStyle", "ascent");

   private FontParser() {
   }

   static Font parse(JsonReader var0) throws IOException {
      var0.beginObject();
      String var5 = null;
      String var4 = null;
      String var3 = null;
      float var1 = 0.0F;

      while(var0.hasNext()) {
         int var2 = var0.selectName(NAMES);
         if (var2 != 0) {
            if (var2 != 1) {
               if (var2 != 2) {
                  if (var2 != 3) {
                     var0.skipName();
                     var0.skipValue();
                  } else {
                     var1 = (float)var0.nextDouble();
                  }
               } else {
                  var3 = var0.nextString();
               }
            } else {
               var4 = var0.nextString();
            }
         } else {
            var5 = var0.nextString();
         }
      }

      var0.endObject();
      return new Font(var5, var4, var3, var1);
   }
}
