package com.airbnb.lottie.parser;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

public class FloatParser implements ValueParser<Float> {
   public static final FloatParser INSTANCE = new FloatParser();

   private FloatParser() {
   }

   public Float parse(JsonReader var1, float var2) throws IOException {
      return JsonUtils.valueFromObject(var1) * var2;
   }
}
