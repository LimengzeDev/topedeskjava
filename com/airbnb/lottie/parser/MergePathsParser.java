package com.airbnb.lottie.parser;

import com.airbnb.lottie.model.content.MergePaths;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

class MergePathsParser {
   private static final JsonReader.Options NAMES = JsonReader.Options.of("nm", "mm", "hd");

   private MergePathsParser() {
   }

   static MergePaths parse(JsonReader var0) throws IOException {
      String var4 = null;
      MergePaths.MergePathsMode var3 = null;
      boolean var2 = false;

      while(var0.hasNext()) {
         int var1 = var0.selectName(NAMES);
         if (var1 != 0) {
            if (var1 != 1) {
               if (var1 != 2) {
                  var0.skipName();
                  var0.skipValue();
               } else {
                  var2 = var0.nextBoolean();
               }
            } else {
               var3 = MergePaths.MergePathsMode.forId(var0.nextInt());
            }
         } else {
            var4 = var0.nextString();
         }
      }

      return new MergePaths(var4, var3, var2);
   }
}
