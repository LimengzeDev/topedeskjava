package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Releasable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.ResultCallbacks;
import com.google.android.gms.common.api.ResultTransform;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.TransformedResult;
import com.google.android.gms.common.internal.Preconditions;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutorService;

public final class zacm<R extends Result> extends TransformedResult<R> implements ResultCallback<R> {
   private final Object zado = new Object();
   private final WeakReference<GoogleApiClient> zadq;
   private ResultTransform<? super R, ? extends Result> zako = null;
   private zacm<? extends Result> zakp = null;
   private volatile ResultCallbacks<? super R> zakq = null;
   private PendingResult<R> zakr = null;
   private Status zaks = null;
   private final zaco zakt;
   private boolean zaku = false;

   public zacm(WeakReference<GoogleApiClient> var1) {
      Preconditions.checkNotNull(var1, "GoogleApiClient reference must not be null");
      this.zadq = var1;
      GoogleApiClient var2 = (GoogleApiClient)var1.get();
      Looper var3;
      if (var2 != null) {
         var3 = var2.getLooper();
      } else {
         var3 = Looper.getMainLooper();
      }

      this.zakt = new zaco(this, var3);
   }

   // $FF: synthetic method
   static void zaa(zacm var0, Result var1) {
      zab(var1);
   }

   // $FF: synthetic method
   static void zaa(zacm var0, Status var1) {
      var0.zad(var1);
   }

   private static void zab(Result var0) {
      if (var0 instanceof Releasable) {
         try {
            ((Releasable)var0).release();
            return;
         } catch (RuntimeException var3) {
            String var4 = String.valueOf(var0);
            StringBuilder var2 = new StringBuilder(String.valueOf(var4).length() + 18);
            var2.append("Unable to release ");
            var2.append(var4);
            Log.w("TransformedResultImpl", var2.toString(), var3);
         }
      }

   }

   private final void zabu() {
      if (this.zako != null || this.zakq != null) {
         GoogleApiClient var1 = (GoogleApiClient)this.zadq.get();
         if (!this.zaku && this.zako != null && var1 != null) {
            var1.zaa(this);
            this.zaku = true;
         }

         Status var2 = this.zaks;
         if (var2 != null) {
            this.zae(var2);
         } else {
            PendingResult var3 = this.zakr;
            if (var3 != null) {
               var3.setResultCallback(this);
            }

         }
      }
   }

   private final boolean zabw() {
      GoogleApiClient var1 = (GoogleApiClient)this.zadq.get();
      return this.zakq != null && var1 != null;
   }

   // $FF: synthetic method
   static ResultTransform zac(zacm var0) {
      return var0.zako;
   }

   // $FF: synthetic method
   static zaco zad(zacm var0) {
      return var0.zakt;
   }

   private final void zad(Status param1) {
      // $FF: Couldn't be decompiled
   }

   // $FF: synthetic method
   static WeakReference zae(zacm var0) {
      return var0.zadq;
   }

   private final void zae(Status var1) {
      Object var2 = this.zado;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label253: {
         ResultTransform var3;
         try {
            var3 = this.zako;
         } catch (Throwable var33) {
            var10000 = var33;
            var10001 = false;
            break label253;
         }

         if (var3 != null) {
            try {
               var1 = var3.onFailure(var1);
               Preconditions.checkNotNull(var1, "onFailure must not return null");
               this.zakp.zad(var1);
            } catch (Throwable var32) {
               var10000 = var32;
               var10001 = false;
               break label253;
            }
         } else {
            try {
               if (this.zabw()) {
                  this.zakq.onFailure(var1);
               }
            } catch (Throwable var31) {
               var10000 = var31;
               var10001 = false;
               break label253;
            }
         }

         label240:
         try {
            return;
         } catch (Throwable var30) {
            var10000 = var30;
            var10001 = false;
            break label240;
         }
      }

      while(true) {
         Throwable var34 = var10000;

         try {
            throw var34;
         } catch (Throwable var29) {
            var10000 = var29;
            var10001 = false;
            continue;
         }
      }
   }

   // $FF: synthetic method
   static Object zaf(zacm var0) {
      return var0.zado;
   }

   // $FF: synthetic method
   static zacm zag(zacm var0) {
      return var0.zakp;
   }

   public final void andFinally(ResultCallbacks<? super R> var1) {
      Object var4 = this.zado;
      synchronized(var4){}

      Throwable var10000;
      boolean var10001;
      label226: {
         ResultCallbacks var5;
         try {
            var5 = this.zakq;
         } catch (Throwable var25) {
            var10000 = var25;
            var10001 = false;
            break label226;
         }

         boolean var3 = true;
         boolean var2;
         if (var5 == null) {
            var2 = true;
         } else {
            var2 = false;
         }

         label217: {
            label216: {
               try {
                  Preconditions.checkState(var2, "Cannot call andFinally() twice.");
                  if (this.zako == null) {
                     break label216;
                  }
               } catch (Throwable var24) {
                  var10000 = var24;
                  var10001 = false;
                  break label226;
               }

               var2 = false;
               break label217;
            }

            var2 = var3;
         }

         label210:
         try {
            Preconditions.checkState(var2, "Cannot call then() and andFinally() on the same TransformedResult.");
            this.zakq = var1;
            this.zabu();
            return;
         } catch (Throwable var23) {
            var10000 = var23;
            var10001 = false;
            break label210;
         }
      }

      while(true) {
         Throwable var26 = var10000;

         try {
            throw var26;
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            continue;
         }
      }
   }

   public final void onResult(R var1) {
      Object var2 = this.zado;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label320: {
         label324: {
            label326: {
               try {
                  if (var1.getStatus().isSuccess()) {
                     if (this.zako == null) {
                        break label326;
                     }

                     ExecutorService var3 = zacc.zabb();
                     zacn var4 = new zacn(this, var1);
                     var3.submit(var4);
                     break label324;
                  }
               } catch (Throwable var34) {
                  var10000 = var34;
                  var10001 = false;
                  break label320;
               }

               try {
                  this.zad(var1.getStatus());
                  zab(var1);
                  break label324;
               } catch (Throwable var32) {
                  var10000 = var32;
                  var10001 = false;
                  break label320;
               }
            }

            try {
               if (this.zabw()) {
                  this.zakq.onSuccess(var1);
               }
            } catch (Throwable var33) {
               var10000 = var33;
               var10001 = false;
               break label320;
            }
         }

         label301:
         try {
            return;
         } catch (Throwable var31) {
            var10000 = var31;
            var10001 = false;
            break label301;
         }
      }

      while(true) {
         Throwable var35 = var10000;

         try {
            throw var35;
         } catch (Throwable var30) {
            var10000 = var30;
            var10001 = false;
            continue;
         }
      }
   }

   public final <S extends Result> TransformedResult<S> then(ResultTransform<? super R, ? extends S> var1) {
      Object var4 = this.zado;
      synchronized(var4){}

      Throwable var10000;
      boolean var10001;
      label226: {
         ResultTransform var5;
         try {
            var5 = this.zako;
         } catch (Throwable var25) {
            var10000 = var25;
            var10001 = false;
            break label226;
         }

         boolean var3 = true;
         boolean var2;
         if (var5 == null) {
            var2 = true;
         } else {
            var2 = false;
         }

         label217: {
            label216: {
               try {
                  Preconditions.checkState(var2, "Cannot call then() twice.");
                  if (this.zakq == null) {
                     break label216;
                  }
               } catch (Throwable var24) {
                  var10000 = var24;
                  var10001 = false;
                  break label226;
               }

               var2 = false;
               break label217;
            }

            var2 = var3;
         }

         label210:
         try {
            Preconditions.checkState(var2, "Cannot call then() and andFinally() on the same TransformedResult.");
            this.zako = var1;
            zacm var27 = new zacm(this.zadq);
            this.zakp = var27;
            this.zabu();
            return var27;
         } catch (Throwable var23) {
            var10000 = var23;
            var10001 = false;
            break label210;
         }
      }

      while(true) {
         Throwable var26 = var10000;

         try {
            throw var26;
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            continue;
         }
      }
   }

   public final void zaa(PendingResult<?> param1) {
      // $FF: Couldn't be decompiled
   }

   final void zabv() {
      this.zakq = null;
   }
}
