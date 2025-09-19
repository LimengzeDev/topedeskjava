package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.content.ContentModel;
import com.airbnb.lottie.model.content.ShapeGroup;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;

class ShapeGroupParser {
   private static final JsonReader.Options NAMES = JsonReader.Options.of("nm", "hd", "it");

   private ShapeGroupParser() {
   }

   static ShapeGroup parse(JsonReader var0, LottieComposition var1) throws IOException {
      ArrayList var5 = new ArrayList();
      String var4 = null;
      boolean var3 = false;

      while(true) {
         while(true) {
            while(true) {
               while(var0.hasNext()) {
                  int var2 = var0.selectName(NAMES);
                  if (var2 != 0) {
                     if (var2 != 1) {
                        if (var2 != 2) {
                           var0.skipValue();
                        } else {
                           var0.beginArray();

                           while(var0.hasNext()) {
                              ContentModel var6 = ContentModelParser.parse(var0, var1);
                              if (var6 != null) {
                                 var5.add(var6);
                              }
                           }

                           var0.endArray();
                        }
                     } else {
                        var3 = var0.nextBoolean();
                     }
                  } else {
                     var4 = var0.nextString();
                  }
               }

               return new ShapeGroup(var4, var5, var3);
            }
         }
      }
   }
}
