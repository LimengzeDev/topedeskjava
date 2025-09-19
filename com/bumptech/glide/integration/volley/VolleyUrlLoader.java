package com.bumptech.glide.integration.volley;

import android.content.Context;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.Volley;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.MultiModelLoaderFactory;
import java.io.InputStream;

public class VolleyUrlLoader implements ModelLoader<GlideUrl, InputStream> {
   private final VolleyRequestFactory requestFactory;
   private final RequestQueue requestQueue;

   public VolleyUrlLoader(RequestQueue var1) {
      this(var1, VolleyStreamFetcher.DEFAULT_REQUEST_FACTORY);
   }

   public VolleyUrlLoader(RequestQueue var1, VolleyRequestFactory var2) {
      this.requestQueue = var1;
      this.requestFactory = var2;
   }

   public ModelLoader.LoadData<InputStream> buildLoadData(GlideUrl var1, int var2, int var3, Options var4) {
      return new ModelLoader.LoadData(var1, new VolleyStreamFetcher(this.requestQueue, var1, this.requestFactory));
   }

   public boolean handles(GlideUrl var1) {
      return true;
   }

   public static class Factory implements ModelLoaderFactory<GlideUrl, InputStream> {
      private static volatile RequestQueue internalQueue;
      private final VolleyRequestFactory requestFactory;
      private final RequestQueue requestQueue;

      public Factory(Context var1) {
         this(getInternalQueue(var1));
      }

      public Factory(RequestQueue var1) {
         this(var1, VolleyStreamFetcher.DEFAULT_REQUEST_FACTORY);
      }

      public Factory(RequestQueue var1, VolleyRequestFactory var2) {
         this.requestFactory = var2;
         this.requestQueue = var1;
      }

      private static RequestQueue getInternalQueue(Context var0) {
         if (internalQueue == null) {
            Class var1 = Factory.class;
            synchronized(var1){}

            Throwable var10000;
            boolean var10001;
            label144: {
               try {
                  if (internalQueue == null) {
                     internalQueue = Volley.newRequestQueue(var0);
                  }
               } catch (Throwable var13) {
                  var10000 = var13;
                  var10001 = false;
                  break label144;
               }

               label141:
               try {
                  return internalQueue;
               } catch (Throwable var12) {
                  var10000 = var12;
                  var10001 = false;
                  break label141;
               }
            }

            while(true) {
               Throwable var14 = var10000;

               try {
                  throw var14;
               } catch (Throwable var11) {
                  var10000 = var11;
                  var10001 = false;
                  continue;
               }
            }
         } else {
            return internalQueue;
         }
      }

      public ModelLoader<GlideUrl, InputStream> build(MultiModelLoaderFactory var1) {
         return new VolleyUrlLoader(this.requestQueue, this.requestFactory);
      }

      public void teardown() {
      }
   }
}
