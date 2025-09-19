package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.animatable.AnimatableShapeValue;
import com.airbnb.lottie.model.content.Mask;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.Logger;
import java.io.IOException;

class MaskParser {
   private MaskParser() {
   }

   static Mask parse(JsonReader var0, LottieComposition var1) throws IOException {
      var0.beginObject();
      Mask.MaskMode var5 = null;
      AnimatableShapeValue var7 = null;
      AnimatableIntegerValue var6 = null;
      boolean var4 = false;

      while(true) {
         while(var0.hasNext()) {
            byte var3;
            String var8;
            byte var9;
            label55: {
               var8 = var0.nextName();
               var8.hashCode();
               int var2 = var8.hashCode();
               var3 = 3;
               switch (var2) {
                  case 111:
                     if (var8.equals("o")) {
                        var9 = 0;
                        break label55;
                     }
                     break;
                  case 3588:
                     if (var8.equals("pt")) {
                        var9 = 1;
                        break label55;
                     }
                     break;
                  case 104433:
                     if (var8.equals("inv")) {
                        var9 = 2;
                        break label55;
                     }
                     break;
                  case 3357091:
                     if (var8.equals("mode")) {
                        var9 = 3;
                        break label55;
                     }
               }

               var9 = -1;
            }

            switch (var9) {
               case 0:
                  var6 = AnimatableValueParser.parseInteger(var0, var1);
                  break;
               case 1:
                  var7 = AnimatableValueParser.parseShapeData(var0, var1);
                  break;
               case 2:
                  var4 = var0.nextBoolean();
                  break;
               case 3:
                  label71: {
                     var10.hashCode();
                     switch (var10) {
                        case "a":
                           var9 = 0;
                           break label71;
                        case "i":
                           var9 = 1;
                           break label71;
                        case "n":
                           var9 = 2;
                           break label71;
                        case "s":
                           var9 = var3;
                     }

                     var9 = -1;
                  }

                  switch (var9) {
                     case 0:
                        var5 = Mask.MaskMode.MASK_MODE_ADD;
                        continue;
                     case 1:
                        var1.addWarning("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                        var5 = Mask.MaskMode.MASK_MODE_INTERSECT;
                        continue;
                     case 2:
                        var5 = Mask.MaskMode.MASK_MODE_NONE;
                        continue;
                     case 3:
                        var5 = Mask.MaskMode.MASK_MODE_SUBTRACT;
                        continue;
                     default:
                        StringBuilder var11 = new StringBuilder();
                        var11.append("Unknown mask mode ");
                        var11.append(var8);
                        var11.append(". Defaulting to Add.");
                        Logger.warning(var11.toString());
                        var5 = Mask.MaskMode.MASK_MODE_ADD;
                        continue;
                  }
               default:
                  var0.skipValue();
            }
         }

         var0.endObject();
         return new Mask(var5, var7, var6, var4);
      }
   }
}
