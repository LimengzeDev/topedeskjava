package com.android.volley;

public interface RetryPolicy {
   int getCurrentRetryCount();

   int getCurrentTimeout();

   void retry(VolleyError var1) throws VolleyError;
}
