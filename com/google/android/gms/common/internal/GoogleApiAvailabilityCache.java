package com.google.android.gms.common.internal;

import android.content.Context;
import android.util.SparseIntArray;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.Api;

public class GoogleApiAvailabilityCache {
   private final SparseIntArray zaos;
   private GoogleApiAvailabilityLight zaot;

   public GoogleApiAvailabilityCache() {
      this(GoogleApiAvailability.getInstance());
   }

   public GoogleApiAvailabilityCache(GoogleApiAvailabilityLight var1) {
      this.zaos = new SparseIntArray();
      Preconditions.checkNotNull(var1);
      this.zaot = var1;
   }

   public void flush() {
      this.zaos.clear();
   }

   public int getClientAvailability(Context var1, Api.Client var2) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var2);
      boolean var8 = var2.requiresGooglePlayServices();
      byte var5 = 0;
      if (!var8) {
         return 0;
      } else {
         int var6 = var2.getMinApkVersion();
         int var4 = this.zaos.get(var6, -1);
         if (var4 != -1) {
            return var4;
         } else {
            int var3 = 0;

            while(true) {
               if (var3 >= this.zaos.size()) {
                  var3 = var4;
                  break;
               }

               int var7 = this.zaos.keyAt(var3);
               if (var7 > var6 && this.zaos.get(var7) == 0) {
                  var3 = var5;
                  break;
               }

               ++var3;
            }

            var4 = var3;
            if (var3 == -1) {
               var4 = this.zaot.isGooglePlayServicesAvailable(var1, var6);
            }

            this.zaos.put(var6, var4);
            return var4;
         }
      }
   }
}
