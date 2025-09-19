package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.GoogleApiAvailabilityCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

final class zaan extends zaau {
   final zaak zagj;
   private final Map<Api.Client, zaam> zagl;

   public zaan(zaak var1, Map var2) {
      super(var1, (zaal)null);
      this.zagj = var1;
      this.zagl = var2;
   }

   public final void zaan() {
      GoogleApiAvailabilityCache var6 = new GoogleApiAvailabilityCache(zaak.zab(this.zagj));
      ArrayList var8 = new ArrayList();
      ArrayList var7 = new ArrayList();
      Iterator var9 = this.zagl.keySet().iterator();

      while(true) {
         while(var9.hasNext()) {
            Api.Client var10 = (Api.Client)var9.next();
            if (var10.requiresGooglePlayServices() && !zaam.zaa((zaam)this.zagl.get(var10))) {
               var8.add(var10);
            } else {
               var7.add(var10);
            }
         }

         int var1 = -1;
         boolean var5 = var8.isEmpty();
         int var2 = 0;
         int var3 = 0;
         int var4;
         if (var5) {
            var8 = (ArrayList)var7;
            var4 = var7.size();
            var2 = var3;

            while(var2 < var4) {
               Object var15 = var7.get(var2);
               ++var2;
               Api.Client var16 = (Api.Client)var15;
               var3 = var6.getClientAvailability(zaak.zaa(this.zagj), var16);
               var1 = var3;
               if (var3 == 0) {
                  var1 = var3;
                  break;
               }
            }
         } else {
            var7 = (ArrayList)var8;
            var4 = var8.size();

            while(var2 < var4) {
               Object var12 = var8.get(var2);
               ++var2;
               Api.Client var13 = (Api.Client)var12;
               var3 = var6.getClientAvailability(zaak.zaa(this.zagj), var13);
               var1 = var3;
               if (var3 != 0) {
                  var1 = var3;
                  break;
               }
            }
         }

         if (var1 != 0) {
            ConnectionResult var11 = new ConnectionResult(var1, (PendingIntent)null);
            zaak.zad(this.zagj).zaa((zabf)(new zaao(this, this.zagj, var11)));
            return;
         }

         if (zaak.zae(this.zagj) && zaak.zaf(this.zagj) != null) {
            zaak.zaf(this.zagj).connect();
         }

         Iterator var14 = this.zagl.keySet().iterator();

         while(true) {
            while(var14.hasNext()) {
               Api.Client var17 = (Api.Client)var14.next();
               BaseGmsClient.ConnectionProgressReportCallbacks var18 = (BaseGmsClient.ConnectionProgressReportCallbacks)this.zagl.get(var17);
               if (var17.requiresGooglePlayServices() && var6.getClientAvailability(zaak.zaa(this.zagj), var17) != 0) {
                  zaak.zad(this.zagj).zaa((zabf)(new zaap(this, this.zagj, var18)));
               } else {
                  var17.connect(var18);
               }
            }

            return;
         }
      }
   }
}
