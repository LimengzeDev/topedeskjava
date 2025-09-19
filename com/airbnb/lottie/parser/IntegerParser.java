package com.airbnb.lottie.parser;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

public class IntegerParser implements ValueParser<Integer> {
   public static final IntegerParser INSTANCE = new IntegerParser();

   private IntegerParser() {
   }

   public Integer parse(JsonReader var1, float var2) throws IOException {
      return Math.round(JsonUtils.valueFromObject(var1) * var2);
   }
}
