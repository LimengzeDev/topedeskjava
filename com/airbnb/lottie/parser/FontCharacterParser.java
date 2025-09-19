package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.FontCharacter;
import com.airbnb.lottie.model.content.ShapeGroup;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;

class FontCharacterParser {
   private static final JsonReader.Options DATA_NAMES = JsonReader.Options.of("shapes");
   private static final JsonReader.Options NAMES = JsonReader.Options.of("ch", "size", "w", "style", "fFamily", "data");

   private FontCharacterParser() {
   }

   static FontCharacter parse(JsonReader var0, LottieComposition var1) throws IOException {
      ArrayList var10 = new ArrayList();
      var0.beginObject();
      String var9 = null;
      String var8 = null;
      double var5 = 0.0;
      double var3 = 0.0;
      char var2 = 0;

      while(true) {
         while(true) {
            while(true) {
               while(true) {
                  while(true) {
                     while(true) {
                        while(var0.hasNext()) {
                           int var7 = var0.selectName(NAMES);
                           if (var7 != 0) {
                              if (var7 != 1) {
                                 if (var7 != 2) {
                                    if (var7 != 3) {
                                       if (var7 != 4) {
                                          if (var7 != 5) {
                                             var0.skipName();
                                             var0.skipValue();
                                          } else {
                                             var0.beginObject();

                                             while(true) {
                                                while(var0.hasNext()) {
                                                   if (var0.selectName(DATA_NAMES) != 0) {
                                                      var0.skipName();
                                                      var0.skipValue();
                                                   } else {
                                                      var0.beginArray();

                                                      while(var0.hasNext()) {
                                                         var10.add((ShapeGroup)ContentModelParser.parse(var0, var1));
                                                      }

                                                      var0.endArray();
                                                   }
                                                }

                                                var0.endObject();
                                                break;
                                             }
                                          }
                                       } else {
                                          var8 = var0.nextString();
                                       }
                                    } else {
                                       var9 = var0.nextString();
                                    }
                                 } else {
                                    var3 = var0.nextDouble();
                                 }
                              } else {
                                 var5 = var0.nextDouble();
                              }
                           } else {
                              var2 = var0.nextString().charAt(0);
                           }
                        }

                        var0.endObject();
                        return new FontCharacter(var10, var2, var5, var3, var9, var8);
                     }
                  }
               }
            }
         }
      }
   }
}
