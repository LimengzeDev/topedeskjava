package com.android.volley;

public interface ResponseDelivery {
   void postError(Request<?> var1, VolleyError var2);

   void postResponse(Request<?> var1, Response<?> var2);

   void postResponse(Request<?> var1, Response<?> var2, Runnable var3);
}
