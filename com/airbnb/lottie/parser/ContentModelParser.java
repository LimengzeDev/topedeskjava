package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.content.ContentModel;
import com.airbnb.lottie.model.content.MergePaths;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.Logger;
import java.io.IOException;

class ContentModelParser {
   private static final JsonReader.Options NAMES = JsonReader.Options.of("ty", "d");

   private ContentModelParser() {
   }

   static ContentModel parse(JsonReader var0, LottieComposition var1) throws IOException {
      var0.beginObject();
      byte var2 = 2;
      int var3 = 2;

      String var6;
      Object var7;
      while(true) {
         boolean var5 = var0.hasNext();
         var7 = null;
         if (var5) {
            int var4 = var0.selectName(NAMES);
            if (var4 != 0) {
               if (var4 != 1) {
                  var0.skipName();
                  var0.skipValue();
               } else {
                  var3 = var0.nextInt();
               }
               continue;
            }

            var6 = var0.nextString();
            break;
         }

         var6 = null;
         break;
      }

      if (var6 == null) {
         return null;
      } else {
         label98: {
            var6.hashCode();
            switch (var6) {
               case "el":
                  var2 = 0;
                  break label98;
               case "fl":
                  var2 = 1;
                  break label98;
               case "gf":
               case "gr":
                  var2 = 3;
                  break label98;
               case "gs":
                  var2 = 4;
                  break label98;
               case "mm":
                  var2 = 5;
                  break label98;
               case "rc":
                  var2 = 6;
                  break label98;
               case "rp":
                  var2 = 7;
                  break label98;
               case "sh":
                  var2 = 8;
                  break label98;
               case "sr":
                  var2 = 9;
                  break label98;
               case "st":
                  var2 = 10;
                  break label98;
               case "tm":
                  var2 = 11;
                  break label98;
               case "tr":
                  var2 = 12;
                  break label98;
            }

            var2 = -1;
         }

         Object var8;
         switch (var2) {
            case 0:
               var8 = CircleShapeParser.parse(var0, var1, var3);
               break;
            case 1:
               var8 = ShapeFillParser.parse(var0, var1);
               break;
            case 2:
               var8 = GradientFillParser.parse(var0, var1);
               break;
            case 3:
               var8 = ShapeGroupParser.parse(var0, var1);
               break;
            case 4:
               var8 = GradientStrokeParser.parse(var0, var1);
               break;
            case 5:
               MergePaths var10 = MergePathsParser.parse(var0);
               var1.addWarning("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
               var8 = var10;
               break;
            case 6:
               var8 = RectangleShapeParser.parse(var0, var1);
               break;
            case 7:
               var8 = RepeaterParser.parse(var0, var1);
               break;
            case 8:
               var8 = ShapePathParser.parse(var0, var1);
               break;
            case 9:
               var8 = PolystarShapeParser.parse(var0, var1);
               break;
            case 10:
               var8 = ShapeStrokeParser.parse(var0, var1);
               break;
            case 11:
               var8 = ShapeTrimPathParser.parse(var0, var1);
               break;
            case 12:
               var8 = AnimatableTransformParser.parse(var0, var1);
               break;
            default:
               StringBuilder var9 = new StringBuilder();
               var9.append("Unknown shape type ");
               var9.append(var6);
               Logger.warning(var9.toString());
               var8 = var7;
         }

         while(var0.hasNext()) {
            var0.skipValue();
         }

         var0.endObject();
         return (ContentModel)var8;
      }
   }
}
