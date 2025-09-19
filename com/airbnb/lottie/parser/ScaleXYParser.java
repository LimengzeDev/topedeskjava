package com.airbnb.lottie.parser;

import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.value.ScaleXY;
import java.io.IOException;

public class ScaleXYParser implements ValueParser<ScaleXY> {
   public static final ScaleXYParser INSTANCE = new ScaleXYParser();

   private ScaleXYParser() {
   }

   public ScaleXY parse(JsonReader var1, float var2) throws IOException {
      boolean var5;
      if (var1.peek() == JsonReader.Token.BEGIN_ARRAY) {
         var5 = true;
      } else {
         var5 = false;
      }

      if (var5) {
         var1.beginArray();
      }

      float var4 = (float)var1.nextDouble();
      float var3 = (float)var1.nextDouble();

      while(var1.hasNext()) {
         var1.skipValue();
      }

      if (var5) {
         var1.endArray();
      }

      return new ScaleXY(var4 / 100.0F * var2, var3 / 100.0F * var2);
   }
}
