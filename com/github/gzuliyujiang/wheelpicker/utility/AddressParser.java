package com.github.gzuliyujiang.wheelpicker.utility;

import com.github.gzuliyujiang.basepicker.PickerLog;
import com.github.gzuliyujiang.wheelpicker.entity.CityEntity;
import com.github.gzuliyujiang.wheelpicker.entity.CountyEntity;
import com.github.gzuliyujiang.wheelpicker.entity.ProvinceEntity;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class AddressParser {
   private static void parseCity(ProvinceEntity var0, JSONArray var1) {
      if (var1 != null && var1.length() != 0) {
         int var2 = 0;

         for(int var3 = var1.length(); var2 < var3; ++var2) {
            CityEntity var4 = new CityEntity();
            JSONObject var5 = var1.optJSONObject(var2);
            var4.setCode(var5.optString("code"));
            var4.setName(var5.optString("name"));
            var4.setCountyList(new ArrayList());
            var0.getCityList().add(var4);
            parseCounty(var4, var5.optJSONArray("areaList"));
         }
      }

   }

   private static void parseCounty(CityEntity var0, JSONArray var1) {
      if (var1 != null && var1.length() != 0) {
         int var2 = 0;

         for(int var3 = var1.length(); var2 < var3; ++var2) {
            CountyEntity var4 = new CountyEntity();
            JSONObject var5 = var1.optJSONObject(var2);
            var4.setCode(var5.optString("code"));
            var4.setName(var5.optString("name"));
            var0.getCountyList().add(var4);
         }
      }

   }

   public static List<ProvinceEntity> parseData(String var0) {
      try {
         JSONArray var1 = new JSONArray(var0);
         List var3 = parseProvince(var1);
         return var3;
      } catch (JSONException var2) {
         PickerLog.print(var2);
         return new ArrayList();
      }
   }

   private static List<ProvinceEntity> parseProvince(JSONArray var0) {
      ArrayList var5 = new ArrayList();
      int var2 = var0.length();

      for(int var1 = 0; var1 < var2; ++var1) {
         ProvinceEntity var3 = new ProvinceEntity();
         JSONObject var4 = var0.optJSONObject(var1);
         var3.setCode(var4.optString("code"));
         var3.setName(var4.optString("name"));
         var3.setCityList(new ArrayList());
         parseCity(var3, var4.optJSONArray("cityList"));
         var5.add(var3);
      }

      return var5;
   }
}
