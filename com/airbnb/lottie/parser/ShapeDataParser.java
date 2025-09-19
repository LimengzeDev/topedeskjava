package com.airbnb.lottie.parser;

import android.graphics.PointF;
import com.airbnb.lottie.model.CubicCurveData;
import com.airbnb.lottie.model.content.ShapeData;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.MiscUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ShapeDataParser implements ValueParser<ShapeData> {
   public static final ShapeDataParser INSTANCE = new ShapeDataParser();
   private static final JsonReader.Options NAMES = JsonReader.Options.of("c", "v", "i", "o");

   private ShapeDataParser() {
   }

   public ShapeData parse(JsonReader var1, float var2) throws IOException {
      if (var1.peek() == JsonReader.Token.BEGIN_ARRAY) {
         var1.beginArray();
      }

      var1.beginObject();
      List var9 = null;
      List var8 = null;
      List var7 = null;
      boolean var6 = false;

      int var3;
      while(var1.hasNext()) {
         var3 = var1.selectName(NAMES);
         if (var3 != 0) {
            if (var3 != 1) {
               if (var3 != 2) {
                  if (var3 != 3) {
                     var1.skipName();
                     var1.skipValue();
                  } else {
                     var7 = JsonUtils.jsonToPoints(var1, var2);
                  }
               } else {
                  var8 = JsonUtils.jsonToPoints(var1, var2);
               }
            } else {
               var9 = JsonUtils.jsonToPoints(var1, var2);
            }
         } else {
            var6 = var1.nextBoolean();
         }
      }

      var1.endObject();
      if (var1.peek() == JsonReader.Token.END_ARRAY) {
         var1.endArray();
      }

      if (var9 != null && var8 != null && var7 != null) {
         if (var9.isEmpty()) {
            return new ShapeData(new PointF(), false, Collections.emptyList());
         } else {
            int var4 = var9.size();
            PointF var10 = (PointF)var9.get(0);
            ArrayList var15 = new ArrayList(var4);

            PointF var11;
            for(var3 = 1; var3 < var4; ++var3) {
               PointF var13 = (PointF)var9.get(var3);
               int var5 = var3 - 1;
               PointF var12 = (PointF)var9.get(var5);
               PointF var14 = (PointF)var7.get(var5);
               var11 = (PointF)var8.get(var3);
               var15.add(new CubicCurveData(MiscUtils.addPoints(var12, var14), MiscUtils.addPoints(var13, var11), var13));
            }

            if (var6) {
               var11 = (PointF)var9.get(0);
               var3 = var4 - 1;
               PointF var18 = (PointF)var9.get(var3);
               PointF var16 = (PointF)var7.get(var3);
               PointF var17 = (PointF)var8.get(0);
               var15.add(new CubicCurveData(MiscUtils.addPoints(var18, var16), MiscUtils.addPoints(var11, var17), var11));
            }

            return new ShapeData(var10, var6, var15);
         }
      } else {
         throw new IllegalArgumentException("Shape data was missing information.");
      }
   }
}
