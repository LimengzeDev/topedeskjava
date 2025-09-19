package com.android.volley;

public class Response<T> {
   public final Cache.Entry cacheEntry;
   public final VolleyError error;
   public boolean intermediate = false;
   public final T result;

   private Response(VolleyError var1) {
      this.result = null;
      this.cacheEntry = null;
      this.error = var1;
   }

   private Response(T var1, Cache.Entry var2) {
      this.result = var1;
      this.cacheEntry = var2;
      this.error = null;
   }

   public static <T> Response<T> error(VolleyError var0) {
      return new Response(var0);
   }

   public static <T> Response<T> success(T var0, Cache.Entry var1) {
      return new Response(var0, var1);
   }

   public boolean isSuccess() {
      boolean var1;
      if (this.error == null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public interface ErrorListener {
      void onErrorResponse(VolleyError var1);
   }

   public interface Listener<T> {
      void onResponse(T var1);
   }
}
