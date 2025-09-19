package com.android.volley;

public abstract class RequestTask<T> implements Runnable {
   final Request<T> mRequest;

   public RequestTask(Request<T> var1) {
      this.mRequest = var1;
   }

   public int compareTo(RequestTask<?> var1) {
      return this.mRequest.compareTo(var1.mRequest);
   }
}
