package com.airbnb.lottie.parser;

import android.graphics.Rect;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieImageAsset;
import com.airbnb.lottie.model.Font;
import com.airbnb.lottie.model.FontCharacter;
import com.airbnb.lottie.model.Marker;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.Utils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LottieCompositionMoshiParser {
   static JsonReader.Options ASSETS_NAMES = JsonReader.Options.of("id", "layers", "w", "h", "p", "u");
   private static final JsonReader.Options FONT_NAMES = JsonReader.Options.of("list");
   private static final JsonReader.Options MARKER_NAMES = JsonReader.Options.of("cm", "tm", "dr");
   private static final JsonReader.Options NAMES = JsonReader.Options.of("w", "h", "ip", "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers");

   public static LottieComposition parse(JsonReader var0) throws IOException {
      float var4 = Utils.dpScale();
      LongSparseArray var10 = new LongSparseArray();
      ArrayList var13 = new ArrayList();
      HashMap var12 = new HashMap();
      HashMap var9 = new HashMap();
      HashMap var8 = new HashMap();
      ArrayList var7 = new ArrayList();
      SparseArrayCompat var14 = new SparseArrayCompat();
      LottieComposition var11 = new LottieComposition();
      var0.beginObject();
      int var6 = 0;
      float var3 = 0.0F;
      float var2 = 0.0F;
      float var1 = 0.0F;
      int var5 = 0;

      while(var0.hasNext()) {
         switch (var0.selectName(NAMES)) {
            case 0:
               var6 = var0.nextInt();
               break;
            case 1:
               var5 = var0.nextInt();
               break;
            case 2:
               var3 = (float)var0.nextDouble();
               break;
            case 3:
               var2 = (float)var0.nextDouble() - 0.01F;
               break;
            case 4:
               var1 = (float)var0.nextDouble();
               break;
            case 5:
               String[] var15 = var0.nextString().split("\\.");
               if (!Utils.isAtLeastVersion(Integer.parseInt(var15[0]), Integer.parseInt(var15[1]), Integer.parseInt(var15[2]), 4, 4, 0)) {
                  var11.addWarning("Lottie only supports bodymovin >= 4.4.0");
               }
               break;
            case 6:
               parseLayers(var0, var11, var13, var10);
               break;
            case 7:
               parseAssets(var0, var11, var12, var9);
               break;
            case 8:
               parseFonts(var0, var8);
               break;
            case 9:
               parseChars(var0, var11, var14);
               break;
            case 10:
               parseMarkers(var0, var7);
               break;
            default:
               var0.skipName();
               var0.skipValue();
         }
      }

      var11.init(new Rect(0, 0, (int)((float)var6 * var4), (int)((float)var5 * var4)), var3, var2, var1, var13, var10, var12, var9, var14, var8, var7);
      return var11;
   }

   private static void parseAssets(JsonReader var0, LottieComposition var1, Map<String, List<Layer>> var2, Map<String, LottieImageAsset> var3) throws IOException {
      var0.beginArray();

      label57:
      while(var0.hasNext()) {
         ArrayList var10 = new ArrayList();
         LongSparseArray var11 = new LongSparseArray();
         var0.beginObject();
         String var9 = null;
         String var8 = null;
         String var7 = var8;
         int var5 = 0;
         int var4 = 0;

         while(true) {
            while(true) {
               while(var0.hasNext()) {
                  int var6 = var0.selectName(ASSETS_NAMES);
                  if (var6 != 0) {
                     if (var6 != 1) {
                        if (var6 != 2) {
                           if (var6 != 3) {
                              if (var6 != 4) {
                                 if (var6 != 5) {
                                    var0.skipName();
                                    var0.skipValue();
                                 } else {
                                    var7 = var0.nextString();
                                 }
                              } else {
                                 var8 = var0.nextString();
                              }
                           } else {
                              var4 = var0.nextInt();
                           }
                        } else {
                           var5 = var0.nextInt();
                        }
                     } else {
                        var0.beginArray();

                        while(var0.hasNext()) {
                           Layer var12 = LayerParser.parse(var0, var1);
                           var11.put(var12.getId(), var12);
                           var10.add(var12);
                        }

                        var0.endArray();
                     }
                  } else {
                     var9 = var0.nextString();
                  }
               }

               var0.endObject();
               if (var8 != null) {
                  LottieImageAsset var13 = new LottieImageAsset(var5, var4, var9, var8, var7);
                  var3.put(var13.getId(), var13);
               } else {
                  var2.put(var9, var10);
               }
               continue label57;
            }
         }
      }

      var0.endArray();
   }

   private static void parseChars(JsonReader var0, LottieComposition var1, SparseArrayCompat<FontCharacter> var2) throws IOException {
      var0.beginArray();

      while(var0.hasNext()) {
         FontCharacter var3 = FontCharacterParser.parse(var0, var1);
         var2.put(var3.hashCode(), var3);
      }

      var0.endArray();
   }

   private static void parseFonts(JsonReader var0, Map<String, Font> var1) throws IOException {
      var0.beginObject();

      while(true) {
         while(var0.hasNext()) {
            if (var0.selectName(FONT_NAMES) != 0) {
               var0.skipName();
               var0.skipValue();
            } else {
               var0.beginArray();

               while(var0.hasNext()) {
                  Font var2 = FontParser.parse(var0);
                  var1.put(var2.getName(), var2);
               }

               var0.endArray();
            }
         }

         var0.endObject();
         return;
      }
   }

   private static void parseLayers(JsonReader var0, LottieComposition var1, List<Layer> var2, LongSparseArray<Layer> var3) throws IOException {
      var0.beginArray();
      int var5 = 0;

      while(var0.hasNext()) {
         Layer var6 = LayerParser.parse(var0, var1);
         int var4 = var5;
         if (var6.getLayerType() == Layer.LayerType.IMAGE) {
            var4 = var5 + 1;
         }

         var2.add(var6);
         var3.put(var6.getId(), var6);
         var5 = var4;
         if (var4 > 4) {
            StringBuilder var7 = new StringBuilder();
            var7.append("You have ");
            var7.append(var4);
            var7.append(" images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
            Logger.warning(var7.toString());
            var5 = var4;
         }
      }

      var0.endArray();
   }

   private static void parseMarkers(JsonReader var0, List<Marker> var1) throws IOException {
      var0.beginArray();

      while(var0.hasNext()) {
         String var5 = null;
         var0.beginObject();
         float var3 = 0.0F;
         float var2 = 0.0F;

         while(var0.hasNext()) {
            int var4 = var0.selectName(MARKER_NAMES);
            if (var4 != 0) {
               if (var4 != 1) {
                  if (var4 != 2) {
                     var0.skipName();
                     var0.skipValue();
                  } else {
                     var2 = (float)var0.nextDouble();
                  }
               } else {
                  var3 = (float)var0.nextDouble();
               }
            } else {
               var5 = var0.nextString();
            }
         }

         var0.endObject();
         var1.add(new Marker(var5, var3, var2));
      }

      var0.endArray();
   }
}
