package com.google.android.gms.common.api.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

public final class zabq extends BroadcastReceiver {
   private Context mContext;
   private final zabr zaji;

   public zabq(zabr var1) {
      this.zaji = var1;
   }

   public final void onReceive(Context var1, Intent var2) {
      Uri var3 = var2.getData();
      String var4;
      if (var3 != null) {
         var4 = var3.getSchemeSpecificPart();
      } else {
         var4 = null;
      }

      if ("com.google.android.gms".equals(var4)) {
         this.zaji.zas();
         this.unregister();
      }

   }

   public final void unregister() {
      synchronized(this){}

      Throwable var10000;
      label116: {
         Context var1;
         boolean var10001;
         try {
            var1 = this.mContext;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label116;
         }

         if (var1 != null) {
            try {
               var1.unregisterReceiver(this);
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               break label116;
            }
         }

         label104:
         try {
            this.mContext = null;
            return;
         } catch (Throwable var11) {
            var10000 = var11;
            var10001 = false;
            break label104;
         }
      }

      Throwable var14 = var10000;
      throw var14;
   }

   public final void zac(Context var1) {
      this.mContext = var1;
   }
}
