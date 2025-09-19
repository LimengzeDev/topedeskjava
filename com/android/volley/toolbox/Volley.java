package com.android.volley.toolbox;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.http.AndroidHttpClient;
import android.os.Build.VERSION;
import com.android.volley.Network;
import com.android.volley.RequestQueue;
import java.io.File;

public class Volley {
   private static final String DEFAULT_CACHE_DIR = "volley";

   public static RequestQueue newRequestQueue(Context var0) {
      BaseHttpStack var1 = (BaseHttpStack)null;
      return newRequestQueue(var0, (BaseHttpStack)null);
   }

   private static RequestQueue newRequestQueue(Context var0, Network var1) {
      RequestQueue var2 = new RequestQueue(new DiskBasedCache(new DiskBasedCache.FileSupplier(var0.getApplicationContext()) {
         private File cacheDir;
         final Context val$appContext;

         {
            this.val$appContext = var1;
            this.cacheDir = null;
         }

         public File get() {
            if (this.cacheDir == null) {
               this.cacheDir = new File(this.val$appContext.getCacheDir(), "volley");
            }

            return this.cacheDir;
         }
      }), var1);
      var2.start();
      return var2;
   }

   public static RequestQueue newRequestQueue(Context var0, BaseHttpStack var1) {
      BasicNetwork var5;
      if (var1 == null) {
         if (VERSION.SDK_INT >= 9) {
            var5 = new BasicNetwork(new HurlStack());
         } else {
            String var6;
            try {
               String var2 = var0.getPackageName();
               PackageInfo var3 = var0.getPackageManager().getPackageInfo(var2, 0);
               StringBuilder var7 = new StringBuilder();
               var7.append(var2);
               var7.append("/");
               var7.append(var3.versionCode);
               var6 = var7.toString();
            } catch (PackageManager.NameNotFoundException var4) {
               var6 = "volley/0";
            }

            var5 = new BasicNetwork(new HttpClientStack(AndroidHttpClient.newInstance(var6)));
         }
      } else {
         var5 = new BasicNetwork(var1);
      }

      return newRequestQueue(var0, (Network)var5);
   }

   @Deprecated
   public static RequestQueue newRequestQueue(Context var0, HttpStack var1) {
      if (var1 == null) {
         BaseHttpStack var2 = (BaseHttpStack)null;
         return newRequestQueue(var0, (BaseHttpStack)null);
      } else {
         return newRequestQueue(var0, (Network)(new BasicNetwork(var1)));
      }
   }
}
