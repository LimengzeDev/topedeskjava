package com.tpln.view.widget.okgo;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.util.List;
import java.util.Map;

public class GsonUtil {
   private static Gson gson = (new GsonBuilder()).create();

   private GsonUtil() {
   }

   public static String GsonString(Object var0) {
      Gson var1 = gson;
      String var2;
      if (var1 != null) {
         var2 = var1.toJson(var0);
      } else {
         var2 = null;
      }

      return var2;
   }

   public static <T> T GsonToBean(String var0, Class<T> var1) {
      Gson var2 = gson;
      Object var3;
      if (var2 != null) {
         var3 = var2.fromJson(var0, var1);
      } else {
         var3 = null;
      }

      return var3;
   }

   public static <T> List<T> GsonToList(String var0, Class<T> var1) {
      Gson var3 = gson;
      List var2;
      if (var3 != null) {
         var2 = (List)var3.fromJson(var0, (new TypeToken<List<T>>() {
         }).getType());
      } else {
         var2 = null;
      }

      return var2;
   }

   public static <T> List<Map<String, T>> GsonToListMaps(String var0) {
      Gson var1 = gson;
      List var2;
      if (var1 != null) {
         var2 = (List)var1.fromJson(var0, (new TypeToken<List<Map<String, T>>>() {
         }).getType());
      } else {
         var2 = null;
      }

      return var2;
   }

   public static <T> Map<String, T> GsonToMaps(String var0) {
      Gson var1 = gson;
      Map var2;
      if (var1 != null) {
         var2 = (Map)var1.fromJson(var0, (new TypeToken<Map<String, T>>() {
         }).getType());
      } else {
         var2 = null;
      }

      return var2;
   }

   public static String bean2String(Object var0) {
      Gson var1 = gson;
      String var2;
      if (var1 != null) {
         var2 = var1.toJson(var0);
      } else {
         var2 = null;
      }

      return var2;
   }

   public static Gson getGson() {
      return gson;
   }
}
