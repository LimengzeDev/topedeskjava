package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableValue;
import com.airbnb.lottie.model.content.PolystarShape;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

class PolystarShapeParser {
   private static final JsonReader.Options NAMES = JsonReader.Options.of("nm", "sy", "pt", "p", "r", "or", "os", "ir", "is", "hd");

   private PolystarShapeParser() {
   }

   static PolystarShape parse(JsonReader var0, LottieComposition var1) throws IOException {
      String var11 = null;
      PolystarShape.Type var10 = null;
      Object var3 = var10;
      Object var4 = var10;
      Object var5 = var10;
      Object var6 = var10;
      Object var7 = var10;
      Object var8 = var10;
      Object var9 = var10;
      boolean var2 = false;

      while(var0.hasNext()) {
         switch (var0.selectName(NAMES)) {
            case 0:
               var11 = var0.nextString();
               break;
            case 1:
               var10 = PolystarShape.Type.forValue(var0.nextInt());
               break;
            case 2:
               var3 = AnimatableValueParser.parseFloat(var0, var1, false);
               break;
            case 3:
               var4 = AnimatablePathValueParser.parseSplitPath(var0, var1);
               break;
            case 4:
               var5 = AnimatableValueParser.parseFloat(var0, var1, false);
               break;
            case 5:
               var7 = AnimatableValueParser.parseFloat(var0, var1);
               break;
            case 6:
               var9 = AnimatableValueParser.parseFloat(var0, var1, false);
               break;
            case 7:
               var6 = AnimatableValueParser.parseFloat(var0, var1);
               break;
            case 8:
               var8 = AnimatableValueParser.parseFloat(var0, var1, false);
               break;
            case 9:
               var2 = var0.nextBoolean();
               break;
            default:
               var0.skipName();
               var0.skipValue();
         }
      }

      return new PolystarShape(var11, var10, (AnimatableFloatValue)var3, (AnimatableValue)var4, (AnimatableFloatValue)var5, (AnimatableFloatValue)var6, (AnimatableFloatValue)var7, (AnimatableFloatValue)var8, (AnimatableFloatValue)var9, var2);
   }
}
