package com.arthenica.ffmpegkit;

import com.arthenica.smartexception.java.Exceptions;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class MediaInformationJsonParser {
   public static final String KEY_CHAPTERS = "chapters";
   public static final String KEY_STREAMS = "streams";

   public static MediaInformation from(String var0) {
      try {
         MediaInformation var2 = fromWithError(var0);
         return var2;
      } catch (JSONException var1) {
         android.util.Log.e("ffmpeg-kit", String.format("MediaInformation parsing failed.%s", Exceptions.getStackTraceString(var1)));
         return null;
      }
   }

   public static MediaInformation fromWithError(String var0) throws JSONException {
      JSONObject var3 = new JSONObject(var0);
      JSONArray var5 = var3.optJSONArray("streams");
      JSONArray var7 = var3.optJSONArray("chapters");
      ArrayList var4 = new ArrayList();
      byte var2 = 0;

      int var1;
      JSONObject var6;
      for(var1 = 0; var5 != null && var1 < var5.length(); ++var1) {
         var6 = var5.optJSONObject(var1);
         if (var6 != null) {
            var4.add(new StreamInformation(var6));
         }
      }

      ArrayList var8 = new ArrayList();

      for(var1 = var2; var7 != null && var1 < var7.length(); ++var1) {
         var6 = var7.optJSONObject(var1);
         if (var6 != null) {
            var8.add(new Chapter(var6));
         }
      }

      return new MediaInformation(var3, var4, var8);
   }
}
