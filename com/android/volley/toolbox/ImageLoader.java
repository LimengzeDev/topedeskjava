package com.android.volley.toolbox;

import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.ImageView.ScaleType;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

public class ImageLoader {
   private int mBatchResponseDelayMs = 100;
   private final HashMap<String, BatchedImageRequest> mBatchedResponses = new HashMap();
   private final ImageCache mCache;
   private final Handler mHandler = new Handler(Looper.getMainLooper());
   private final HashMap<String, BatchedImageRequest> mInFlightRequests = new HashMap();
   private final RequestQueue mRequestQueue;
   private Runnable mRunnable;

   public ImageLoader(RequestQueue var1, ImageCache var2) {
      this.mRequestQueue = var1;
      this.mCache = var2;
   }

   private void batchResponse(String var1, BatchedImageRequest var2) {
      this.mBatchedResponses.put(var1, var2);
      if (this.mRunnable == null) {
         Runnable var3 = new Runnable(this) {
            final ImageLoader this$0;

            {
               this.this$0 = var1;
            }

            public void run() {
               Iterator var4 = this.this$0.mBatchedResponses.values().iterator();

               while(var4.hasNext()) {
                  BatchedImageRequest var2 = (BatchedImageRequest)var4.next();
                  Iterator var3 = var2.mContainers.iterator();

                  while(var3.hasNext()) {
                     ImageContainer var1 = (ImageContainer)var3.next();
                     if (var1.mListener != null) {
                        if (var2.getError() == null) {
                           var1.mBitmap = var2.mResponseBitmap;
                           var1.mListener.onResponse(var1, false);
                        } else {
                           var1.mListener.onErrorResponse(var2.getError());
                        }
                     }
                  }
               }

               this.this$0.mBatchedResponses.clear();
               this.this$0.mRunnable = null;
            }
         };
         this.mRunnable = var3;
         this.mHandler.postDelayed(var3, (long)this.mBatchResponseDelayMs);
      }

   }

   private static String getCacheKey(String var0, int var1, int var2, ImageView.ScaleType var3) {
      StringBuilder var4 = new StringBuilder(var0.length() + 12);
      var4.append("#W");
      var4.append(var1);
      var4.append("#H");
      var4.append(var2);
      var4.append("#S");
      var4.append(var3.ordinal());
      var4.append(var0);
      return var4.toString();
   }

   public static ImageListener getImageListener(ImageView var0, int var1, int var2) {
      return new ImageListener(var2, var0, var1) {
         final int val$defaultImageResId;
         final int val$errorImageResId;
         final ImageView val$view;

         {
            this.val$errorImageResId = var1;
            this.val$view = var2;
            this.val$defaultImageResId = var3;
         }

         public void onErrorResponse(VolleyError var1) {
            int var2 = this.val$errorImageResId;
            if (var2 != 0) {
               this.val$view.setImageResource(var2);
            }

         }

         public void onResponse(ImageContainer var1, boolean var2) {
            if (var1.getBitmap() != null) {
               this.val$view.setImageBitmap(var1.getBitmap());
            } else {
               int var3 = this.val$defaultImageResId;
               if (var3 != 0) {
                  this.val$view.setImageResource(var3);
               }
            }

         }
      };
   }

   public ImageContainer get(String var1, ImageListener var2) {
      return this.get(var1, var2, 0, 0);
   }

   public ImageContainer get(String var1, ImageListener var2, int var3, int var4) {
      return this.get(var1, var2, var3, var4, ScaleType.CENTER_INSIDE);
   }

   public ImageContainer get(String var1, ImageListener var2, int var3, int var4, ImageView.ScaleType var5) {
      Threads.throwIfNotOnMainThread();
      String var7 = getCacheKey(var1, var3, var4, var5);
      Bitmap var6 = this.mCache.getBitmap(var7);
      if (var6 != null) {
         ImageContainer var10 = new ImageContainer(this, var6, var1, (String)null, (ImageListener)null);
         var2.onResponse(var10, true);
         return var10;
      } else {
         ImageContainer var8 = new ImageContainer(this, (Bitmap)null, var1, var7, var2);
         var2.onResponse(var8, true);
         BatchedImageRequest var12 = (BatchedImageRequest)this.mInFlightRequests.get(var7);
         BatchedImageRequest var11 = var12;
         if (var12 == null) {
            var11 = (BatchedImageRequest)this.mBatchedResponses.get(var7);
         }

         if (var11 != null) {
            var11.addContainer(var8);
            return var8;
         } else {
            Request var9 = this.makeImageRequest(var1, var3, var4, var5, var7);
            this.mRequestQueue.add(var9);
            this.mInFlightRequests.put(var7, new BatchedImageRequest(var9, var8));
            return var8;
         }
      }
   }

   public boolean isCached(String var1, int var2, int var3) {
      return this.isCached(var1, var2, var3, ScaleType.CENTER_INSIDE);
   }

   public boolean isCached(String var1, int var2, int var3, ImageView.ScaleType var4) {
      Threads.throwIfNotOnMainThread();
      var1 = getCacheKey(var1, var2, var3, var4);
      boolean var5;
      if (this.mCache.getBitmap(var1) != null) {
         var5 = true;
      } else {
         var5 = false;
      }

      return var5;
   }

   protected Request<Bitmap> makeImageRequest(String var1, int var2, int var3, ImageView.ScaleType var4, String var5) {
      return new ImageRequest(var1, new Response.Listener<Bitmap>(this, var5) {
         final ImageLoader this$0;
         final String val$cacheKey;

         {
            this.this$0 = var1;
            this.val$cacheKey = var2;
         }

         public void onResponse(Bitmap var1) {
            this.this$0.onGetImageSuccess(this.val$cacheKey, var1);
         }
      }, var2, var3, var4, Config.RGB_565, new Response.ErrorListener(this, var5) {
         final ImageLoader this$0;
         final String val$cacheKey;

         {
            this.this$0 = var1;
            this.val$cacheKey = var2;
         }

         public void onErrorResponse(VolleyError var1) {
            this.this$0.onGetImageError(this.val$cacheKey, var1);
         }
      });
   }

   protected void onGetImageError(String var1, VolleyError var2) {
      BatchedImageRequest var3 = (BatchedImageRequest)this.mInFlightRequests.remove(var1);
      if (var3 != null) {
         var3.setError(var2);
         this.batchResponse(var1, var3);
      }

   }

   protected void onGetImageSuccess(String var1, Bitmap var2) {
      this.mCache.putBitmap(var1, var2);
      BatchedImageRequest var3 = (BatchedImageRequest)this.mInFlightRequests.remove(var1);
      if (var3 != null) {
         var3.mResponseBitmap = var2;
         this.batchResponse(var1, var3);
      }

   }

   public void setBatchedResponseDelay(int var1) {
      this.mBatchResponseDelayMs = var1;
   }

   private static class BatchedImageRequest {
      private final List<ImageContainer> mContainers;
      private VolleyError mError;
      private final Request<?> mRequest;
      private Bitmap mResponseBitmap;

      public BatchedImageRequest(Request<?> var1, ImageContainer var2) {
         ArrayList var3 = new ArrayList();
         this.mContainers = var3;
         this.mRequest = var1;
         var3.add(var2);
      }

      public void addContainer(ImageContainer var1) {
         this.mContainers.add(var1);
      }

      public VolleyError getError() {
         return this.mError;
      }

      public boolean removeContainerAndCancelIfNecessary(ImageContainer var1) {
         this.mContainers.remove(var1);
         if (this.mContainers.size() == 0) {
            this.mRequest.cancel();
            return true;
         } else {
            return false;
         }
      }

      public void setError(VolleyError var1) {
         this.mError = var1;
      }
   }

   public interface ImageCache {
      Bitmap getBitmap(String var1);

      void putBitmap(String var1, Bitmap var2);
   }

   public class ImageContainer {
      private Bitmap mBitmap;
      private final String mCacheKey;
      private final ImageListener mListener;
      private final String mRequestUrl;
      final ImageLoader this$0;

      public ImageContainer(ImageLoader var1, Bitmap var2, String var3, String var4, ImageListener var5) {
         this.this$0 = var1;
         this.mBitmap = var2;
         this.mRequestUrl = var3;
         this.mCacheKey = var4;
         this.mListener = var5;
      }

      public void cancelRequest() {
         Threads.throwIfNotOnMainThread();
         if (this.mListener != null) {
            BatchedImageRequest var1 = (BatchedImageRequest)this.this$0.mInFlightRequests.get(this.mCacheKey);
            if (var1 != null) {
               if (var1.removeContainerAndCancelIfNecessary(this)) {
                  this.this$0.mInFlightRequests.remove(this.mCacheKey);
               }
            } else {
               var1 = (BatchedImageRequest)this.this$0.mBatchedResponses.get(this.mCacheKey);
               if (var1 != null) {
                  var1.removeContainerAndCancelIfNecessary(this);
                  if (var1.mContainers.size() == 0) {
                     this.this$0.mBatchedResponses.remove(this.mCacheKey);
                  }
               }
            }

         }
      }

      public Bitmap getBitmap() {
         return this.mBitmap;
      }

      public String getRequestUrl() {
         return this.mRequestUrl;
      }
   }

   public interface ImageListener extends Response.ErrorListener {
      void onResponse(ImageContainer var1, boolean var2);
   }
}
