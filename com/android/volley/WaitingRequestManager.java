package com.android.volley;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;

class WaitingRequestManager implements Request.NetworkRequestCompleteListener {
   private final CacheDispatcher mCacheDispatcher;
   private final BlockingQueue<Request<?>> mNetworkQueue;
   private final RequestQueue mRequestQueue;
   private final ResponseDelivery mResponseDelivery;
   private final Map<String, List<Request<?>>> mWaitingRequests = new HashMap();

   WaitingRequestManager(CacheDispatcher var1, BlockingQueue<Request<?>> var2, ResponseDelivery var3) {
      this.mRequestQueue = null;
      this.mResponseDelivery = var3;
      this.mCacheDispatcher = var1;
      this.mNetworkQueue = var2;
   }

   WaitingRequestManager(RequestQueue var1) {
      this.mRequestQueue = var1;
      this.mResponseDelivery = var1.getResponseDelivery();
      this.mCacheDispatcher = null;
      this.mNetworkQueue = null;
   }

   boolean maybeAddToWaitingRequests(Request<?> var1) {
      synchronized(this){}

      Throwable var10000;
      label249: {
         boolean var10001;
         List var3;
         String var4;
         label250: {
            try {
               var4 = var1.getCacheKey();
               if (this.mWaitingRequests.containsKey(var4)) {
                  var3 = (List)this.mWaitingRequests.get(var4);
                  break label250;
               }
            } catch (Throwable var24) {
               var10000 = var24;
               var10001 = false;
               break label249;
            }

            try {
               this.mWaitingRequests.put(var4, (Object)null);
               var1.setNetworkRequestCompleteListener(this);
               if (VolleyLog.DEBUG) {
                  VolleyLog.d("new request, sending to network %s", var4);
               }
            } catch (Throwable var23) {
               var10000 = var23;
               var10001 = false;
               break label249;
            }

            return false;
         }

         Object var2 = var3;
         if (var3 == null) {
            try {
               var2 = new ArrayList();
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label249;
            }
         }

         try {
            var1.addMarker("waiting-for-response");
            ((List)var2).add(var1);
            this.mWaitingRequests.put(var4, var2);
            if (VolleyLog.DEBUG) {
               VolleyLog.d("Request for cacheKey=%s is in flight, putting on hold.", var4);
            }
         } catch (Throwable var21) {
            var10000 = var21;
            var10001 = false;
            break label249;
         }

         return true;
      }

      Throwable var25 = var10000;
      throw var25;
   }

   public void onNoUsableResponseReceived(Request<?> param1) {
      // $FF: Couldn't be decompiled
   }

   public void onResponseReceived(Request<?> param1, Response<?> param2) {
      // $FF: Couldn't be decompiled
   }
}
