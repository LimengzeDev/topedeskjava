package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;

final class zaco extends com.google.android.gms.internal.base.zap {
   private final zacm zakw;

   public zaco(zacm var1, Looper var2) {
      super(var2);
      this.zakw = var1;
   }

   public final void handleMessage(Message var1) {
      int var2 = var1.what;
      if (var2 != 0) {
         if (var2 != 1) {
            var2 = var1.what;
            StringBuilder var37 = new StringBuilder(70);
            var37.append("TransformationResultHandler received unknown message type: ");
            var37.append(var2);
            Log.e("TransformedResultImpl", var37.toString());
         } else {
            RuntimeException var40 = (RuntimeException)var1.obj;
            String var36 = String.valueOf(var40.getMessage());
            if (var36.length() != 0) {
               var36 = "Runtime exception on the transformation worker thread: ".concat(var36);
            } else {
               var36 = new String("Runtime exception on the transformation worker thread: ");
            }

            Log.e("TransformedResultImpl", var36);
            throw var40;
         }
      } else {
         Throwable var10000;
         boolean var10001;
         label365: {
            PendingResult var3 = (PendingResult)var1.obj;
            Object var35 = zacm.zaf(this.zakw);
            synchronized(var35){}
            if (var3 == null) {
               try {
                  zacm var4 = zacm.zag(this.zakw);
                  Status var38 = new Status(13, "Transform returned null");
                  zacm.zaa(var4, var38);
               } catch (Throwable var33) {
                  var10000 = var33;
                  var10001 = false;
                  break label365;
               }
            } else {
               label366: {
                  try {
                     if (var3 instanceof zacd) {
                        zacm.zaa(zacm.zag(this.zakw), ((zacd)var3).getStatus());
                        break label366;
                     }
                  } catch (Throwable var34) {
                     var10000 = var34;
                     var10001 = false;
                     break label365;
                  }

                  try {
                     zacm.zag(this.zakw).zaa(var3);
                  } catch (Throwable var32) {
                     var10000 = var32;
                     var10001 = false;
                     break label365;
                  }
               }
            }

            label341:
            try {
               return;
            } catch (Throwable var31) {
               var10000 = var31;
               var10001 = false;
               break label341;
            }
         }

         while(true) {
            Throwable var39 = var10000;

            try {
               throw var39;
            } catch (Throwable var30) {
               var10000 = var30;
               var10001 = false;
               continue;
            }
         }
      }
   }
}
