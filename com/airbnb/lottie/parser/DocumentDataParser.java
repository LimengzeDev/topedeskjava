package com.airbnb.lottie.parser;

import com.airbnb.lottie.model.DocumentData;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

public class DocumentDataParser implements ValueParser<DocumentData> {
   public static final DocumentDataParser INSTANCE = new DocumentDataParser();
   private static final JsonReader.Options NAMES = JsonReader.Options.of("t", "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", "of");

   private DocumentDataParser() {
   }

   public DocumentData parse(JsonReader var1, float var2) throws IOException {
      DocumentData.Justification var11 = DocumentData.Justification.CENTER;
      var1.beginObject();
      String var13 = null;
      String var12 = null;
      float var5 = 0.0F;
      int var8 = 0;
      float var4 = 0.0F;
      float var3 = 0.0F;
      int var7 = 0;
      int var6 = 0;
      var2 = 0.0F;
      boolean var10 = true;

      while(true) {
         while(var1.hasNext()) {
            switch (var1.selectName(NAMES)) {
               case 0:
                  var13 = var1.nextString();
                  break;
               case 1:
                  var12 = var1.nextString();
                  break;
               case 2:
                  var5 = (float)var1.nextDouble();
                  break;
               case 3:
                  int var9 = var1.nextInt();
                  if (var9 <= DocumentData.Justification.CENTER.ordinal() && var9 >= 0) {
                     var11 = DocumentData.Justification.values()[var9];
                     break;
                  }

                  var11 = DocumentData.Justification.CENTER;
                  break;
               case 4:
                  var8 = var1.nextInt();
                  break;
               case 5:
                  var4 = (float)var1.nextDouble();
                  break;
               case 6:
                  var3 = (float)var1.nextDouble();
                  break;
               case 7:
                  var7 = JsonUtils.jsonToColor(var1);
                  break;
               case 8:
                  var6 = JsonUtils.jsonToColor(var1);
                  break;
               case 9:
                  var2 = (float)var1.nextDouble();
                  break;
               case 10:
                  var10 = var1.nextBoolean();
                  break;
               default:
                  var1.skipName();
                  var1.skipValue();
            }
         }

         var1.endObject();
         return new DocumentData(var13, var12, var5, var11, var8, var4, var3, var7, var6, var2, var10);
      }
   }
}
