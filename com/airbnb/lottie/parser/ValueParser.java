package com.airbnb.lottie.parser;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

interface ValueParser<V> {
   V parse(JsonReader var1, float var2) throws IOException;
}
