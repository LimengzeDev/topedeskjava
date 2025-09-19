package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Releasable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.ResultTransform;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.TransformedResult;
import com.google.android.gms.common.internal.ICancelToken;
import com.google.android.gms.common.internal.Preconditions;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public abstract class BasePendingResult<R extends Result> extends PendingResult<R> {
   static final ThreadLocal<Boolean> zadn = new zap();
   private zaa mResultGuardian;
   private Status mStatus;
   private R zacj;
   private final Object zado = new Object();
   private final CallbackHandler<R> zadp;
   private final WeakReference<GoogleApiClient> zadq;
   private final CountDownLatch zadr = new CountDownLatch(1);
   private final ArrayList<PendingResult.StatusListener> zads = new ArrayList();
   private ResultCallback<? super R> zadt;
   private final AtomicReference<zacs> zadu = new AtomicReference();
   private volatile boolean zadv;
   private boolean zadw;
   private boolean zadx;
   private ICancelToken zady;
   private volatile zacm<R> zadz;
   private boolean zaea = false;

   @Deprecated
   BasePendingResult() {
      this.zadp = new CallbackHandler(Looper.getMainLooper());
      this.zadq = new WeakReference((Object)null);
   }

   @Deprecated
   protected BasePendingResult(Looper var1) {
      this.zadp = new CallbackHandler(var1);
      this.zadq = new WeakReference((Object)null);
   }

   protected BasePendingResult(GoogleApiClient var1) {
      Looper var2;
      if (var1 != null) {
         var2 = var1.getLooper();
      } else {
         var2 = Looper.getMainLooper();
      }

      this.zadp = new CallbackHandler(var2);
      this.zadq = new WeakReference(var1);
   }

   protected BasePendingResult(CallbackHandler<R> var1) {
      this.zadp = (CallbackHandler)Preconditions.checkNotNull(var1, "CallbackHandler must not be null");
      this.zadq = new WeakReference((Object)null);
   }

   private final R get() {
      Object var3 = this.zado;
      synchronized(var3){}

      Result var16;
      label164: {
         Throwable var10000;
         boolean var10001;
         label159: {
            boolean var1;
            label158: {
               label157: {
                  try {
                     if (!this.zadv) {
                        break label157;
                     }
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label159;
                  }

                  var1 = false;
                  break label158;
               }

               var1 = true;
            }

            label151:
            try {
               Preconditions.checkState(var1, "Result has already been consumed.");
               Preconditions.checkState(this.isReady(), "Result is not ready.");
               var16 = this.zacj;
               this.zacj = null;
               this.zadt = null;
               this.zadv = true;
               break label164;
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label151;
            }
         }

         while(true) {
            Throwable var2 = var10000;

            try {
               throw var2;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               continue;
            }
         }
      }

      zacs var17 = (zacs)this.zadu.getAndSet((Object)null);
      if (var17 != null) {
         var17.zac(this);
      }

      return var16;
   }

   private final void zaa(R var1) {
      this.zacj = var1;
      this.zady = null;
      this.zadr.countDown();
      this.mStatus = this.zacj.getStatus();
      if (this.zadw) {
         this.zadt = null;
      } else if (this.zadt == null) {
         if (this.zacj instanceof Releasable) {
            this.mResultGuardian = new zaa(this, (zap)null);
         }
      } else {
         this.zadp.removeMessages(2);
         this.zadp.zaa(this.zadt, this.get());
      }

      ArrayList var5 = this.zads;
      ArrayList var4 = (ArrayList)var5;
      int var3 = var5.size();
      int var2 = 0;

      while(var2 < var3) {
         Object var6 = var5.get(var2);
         ++var2;
         ((PendingResult.StatusListener)var6).onComplete(this.mStatus);
      }

      this.zads.clear();
   }

   public static void zab(Result var0) {
      if (var0 instanceof Releasable) {
         try {
            ((Releasable)var0).release();
            return;
         } catch (RuntimeException var3) {
            String var2 = String.valueOf(var0);
            StringBuilder var4 = new StringBuilder(String.valueOf(var2).length() + 18);
            var4.append("Unable to release ");
            var4.append(var2);
            Log.w("BasePendingResult", var4.toString(), var3);
         }
      }

   }

   public final void addStatusListener(PendingResult.StatusListener var1) {
      boolean var2;
      if (var1 != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      Preconditions.checkArgument(var2, "Callback cannot be null.");
      Object var3 = this.zado;
      synchronized(var3){}

      Throwable var10000;
      boolean var10001;
      label220: {
         label213: {
            try {
               if (this.isReady()) {
                  var1.onComplete(this.mStatus);
                  break label213;
               }
            } catch (Throwable var23) {
               var10000 = var23;
               var10001 = false;
               break label220;
            }

            try {
               this.zads.add(var1);
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label220;
            }
         }

         label204:
         try {
            return;
         } catch (Throwable var21) {
            var10000 = var21;
            var10001 = false;
            break label204;
         }
      }

      while(true) {
         Throwable var24 = var10000;

         try {
            throw var24;
         } catch (Throwable var20) {
            var10000 = var20;
            var10001 = false;
            continue;
         }
      }
   }

   public final R await() {
      Preconditions.checkNotMainThread("await must not be called on the UI thread");
      boolean var2 = this.zadv;
      boolean var1 = true;
      Preconditions.checkState(var2 ^ true, "Result has already been consumed");
      if (this.zadz != null) {
         var1 = false;
      }

      Preconditions.checkState(var1, "Cannot await if then() has been called.");

      try {
         this.zadr.await();
      } catch (InterruptedException var4) {
         this.zab(Status.RESULT_INTERRUPTED);
      }

      Preconditions.checkState(this.isReady(), "Result is not ready.");
      return this.get();
   }

   public final R await(long var1, TimeUnit var3) {
      if (var1 > 0L) {
         Preconditions.checkNotMainThread("await must not be called on the UI thread when time is greater than zero.");
      }

      boolean var5 = this.zadv;
      boolean var4 = true;
      Preconditions.checkState(var5 ^ true, "Result has already been consumed.");
      if (this.zadz != null) {
         var4 = false;
      }

      Preconditions.checkState(var4, "Cannot await if then() has been called.");

      try {
         if (!this.zadr.await(var1, var3)) {
            this.zab(Status.RESULT_TIMEOUT);
         }
      } catch (InterruptedException var6) {
         this.zab(Status.RESULT_INTERRUPTED);
      }

      Preconditions.checkState(this.isReady(), "Result is not ready.");
      return this.get();
   }

   public void cancel() {
      // $FF: Couldn't be decompiled
   }

   protected abstract R createFailedResult(Status var1);

   public boolean isCanceled() {
      // $FF: Couldn't be decompiled
   }

   public final boolean isReady() {
      return this.zadr.getCount() == 0L;
   }

   protected final void setCancelToken(ICancelToken param1) {
      // $FF: Couldn't be decompiled
   }

   public final void setResult(R var1) {
      Object var4 = this.zado;
      synchronized(var4){}

      Throwable var10000;
      boolean var10001;
      label344: {
         boolean var2;
         label339: {
            try {
               if (!this.zadx && !this.zadw) {
                  this.isReady();
                  var2 = this.isReady();
                  break label339;
               }
            } catch (Throwable var34) {
               var10000 = var34;
               var10001 = false;
               break label344;
            }

            try {
               zab(var1);
               return;
            } catch (Throwable var33) {
               var10000 = var33;
               var10001 = false;
               break label344;
            }
         }

         boolean var3 = true;
         if (!var2) {
            var2 = true;
         } else {
            var2 = false;
         }

         label327: {
            label326: {
               try {
                  Preconditions.checkState(var2, "Results have already been set");
                  if (!this.zadv) {
                     break label326;
                  }
               } catch (Throwable var32) {
                  var10000 = var32;
                  var10001 = false;
                  break label344;
               }

               var2 = false;
               break label327;
            }

            var2 = var3;
         }

         label320:
         try {
            Preconditions.checkState(var2, "Result has already been consumed");
            this.zaa(var1);
            return;
         } catch (Throwable var31) {
            var10000 = var31;
            var10001 = false;
            break label320;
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

   public final void setResultCallback(ResultCallback<? super R> var1) {
      Object var4 = this.zado;
      synchronized(var4){}
      Throwable var10000;
      boolean var10001;
      if (var1 == null) {
         label619:
         try {
            this.zadt = null;
            return;
         } catch (Throwable var70) {
            var10000 = var70;
            var10001 = false;
            break label619;
         }
      } else {
         label652: {
            boolean var2;
            try {
               var2 = this.zadv;
            } catch (Throwable var76) {
               var10000 = var76;
               var10001 = false;
               break label652;
            }

            boolean var3 = true;
            if (!var2) {
               var2 = true;
            } else {
               var2 = false;
            }

            label642: {
               label641: {
                  try {
                     Preconditions.checkState(var2, "Result has already been consumed.");
                     if (this.zadz == null) {
                        break label641;
                     }
                  } catch (Throwable var75) {
                     var10000 = var75;
                     var10001 = false;
                     break label652;
                  }

                  var2 = false;
                  break label642;
               }

               var2 = var3;
            }

            try {
               Preconditions.checkState(var2, "Cannot set callbacks if then() has been called.");
               if (this.isCanceled()) {
                  return;
               }
            } catch (Throwable var74) {
               var10000 = var74;
               var10001 = false;
               break label652;
            }

            label630: {
               try {
                  if (this.isReady()) {
                     this.zadp.zaa(var1, this.get());
                     break label630;
                  }
               } catch (Throwable var73) {
                  var10000 = var73;
                  var10001 = false;
                  break label652;
               }

               try {
                  this.zadt = var1;
               } catch (Throwable var72) {
                  var10000 = var72;
                  var10001 = false;
                  break label652;
               }
            }

            label621:
            try {
               return;
            } catch (Throwable var71) {
               var10000 = var71;
               var10001 = false;
               break label621;
            }
         }
      }

      while(true) {
         Throwable var77 = var10000;

         try {
            throw var77;
         } catch (Throwable var69) {
            var10000 = var69;
            var10001 = false;
            continue;
         }
      }
   }

   public final void setResultCallback(ResultCallback<? super R> var1, long var2, TimeUnit var4) {
      Object var7 = this.zado;
      synchronized(var7){}
      Throwable var10000;
      boolean var10001;
      if (var1 == null) {
         label619:
         try {
            this.zadt = null;
            return;
         } catch (Throwable var73) {
            var10000 = var73;
            var10001 = false;
            break label619;
         }
      } else {
         label652: {
            boolean var5;
            try {
               var5 = this.zadv;
            } catch (Throwable var79) {
               var10000 = var79;
               var10001 = false;
               break label652;
            }

            boolean var6 = true;
            if (!var5) {
               var5 = true;
            } else {
               var5 = false;
            }

            label642: {
               label641: {
                  try {
                     Preconditions.checkState(var5, "Result has already been consumed.");
                     if (this.zadz == null) {
                        break label641;
                     }
                  } catch (Throwable var78) {
                     var10000 = var78;
                     var10001 = false;
                     break label652;
                  }

                  var5 = false;
                  break label642;
               }

               var5 = var6;
            }

            try {
               Preconditions.checkState(var5, "Cannot set callbacks if then() has been called.");
               if (this.isCanceled()) {
                  return;
               }
            } catch (Throwable var77) {
               var10000 = var77;
               var10001 = false;
               break label652;
            }

            label630: {
               try {
                  if (this.isReady()) {
                     this.zadp.zaa(var1, this.get());
                     break label630;
                  }
               } catch (Throwable var76) {
                  var10000 = var76;
                  var10001 = false;
                  break label652;
               }

               try {
                  this.zadt = var1;
                  CallbackHandler var80 = this.zadp;
                  var2 = var4.toMillis(var2);
                  var80.sendMessageDelayed(var80.obtainMessage(2, this), var2);
               } catch (Throwable var75) {
                  var10000 = var75;
                  var10001 = false;
                  break label652;
               }
            }

            label621:
            try {
               return;
            } catch (Throwable var74) {
               var10000 = var74;
               var10001 = false;
               break label621;
            }
         }
      }

      while(true) {
         Throwable var81 = var10000;

         try {
            throw var81;
         } catch (Throwable var72) {
            var10000 = var72;
            var10001 = false;
            continue;
         }
      }
   }

   public <S extends Result> TransformedResult<S> then(ResultTransform<? super R, ? extends S> var1) {
      Preconditions.checkState(this.zadv ^ true, "Result has already been consumed.");
      Object var4 = this.zado;
      synchronized(var4){}

      Throwable var10000;
      boolean var10001;
      label694: {
         zacm var5;
         try {
            var5 = this.zadz;
         } catch (Throwable var77) {
            var10000 = var77;
            var10001 = false;
            break label694;
         }

         boolean var3 = false;
         boolean var2;
         if (var5 == null) {
            var2 = true;
         } else {
            var2 = false;
         }

         label685: {
            label684: {
               try {
                  Preconditions.checkState(var2, "Cannot call then() twice.");
                  if (this.zadt == null) {
                     break label684;
                  }
               } catch (Throwable var76) {
                  var10000 = var76;
                  var10001 = false;
                  break label694;
               }

               var2 = false;
               break label685;
            }

            var2 = true;
         }

         try {
            Preconditions.checkState(var2, "Cannot call then() if callbacks are set.");
         } catch (Throwable var75) {
            var10000 = var75;
            var10001 = false;
            break label694;
         }

         var2 = var3;

         label673: {
            try {
               if (this.zadw) {
                  break label673;
               }
            } catch (Throwable var74) {
               var10000 = var74;
               var10001 = false;
               break label694;
            }

            var2 = true;
         }

         TransformedResult var78;
         label695: {
            try {
               Preconditions.checkState(var2, "Cannot call then() if result was canceled.");
               this.zaea = true;
               var5 = new zacm(this.zadq);
               this.zadz = var5;
               var78 = this.zadz.then(var1);
               if (this.isReady()) {
                  this.zadp.zaa(this.zadz, this.get());
                  break label695;
               }
            } catch (Throwable var73) {
               var10000 = var73;
               var10001 = false;
               break label694;
            }

            try {
               this.zadt = this.zadz;
            } catch (Throwable var72) {
               var10000 = var72;
               var10001 = false;
               break label694;
            }
         }

         label658:
         try {
            return var78;
         } catch (Throwable var71) {
            var10000 = var71;
            var10001 = false;
            break label658;
         }
      }

      while(true) {
         Throwable var79 = var10000;

         try {
            throw var79;
         } catch (Throwable var70) {
            var10000 = var70;
            var10001 = false;
            continue;
         }
      }
   }

   public final void zaa(zacs var1) {
      this.zadu.set(var1);
   }

   public final void zab(Status var1) {
      Object var2 = this.zado;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label122: {
         try {
            if (!this.isReady()) {
               this.setResult(this.createFailedResult(var1));
               this.zadx = true;
            }
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label122;
         }

         label119:
         try {
            return;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label119;
         }
      }

      while(true) {
         Throwable var15 = var10000;

         try {
            throw var15;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            continue;
         }
      }
   }

   public final Integer zam() {
      return null;
   }

   public final boolean zat() {
      Object var2 = this.zado;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label183: {
         label182: {
            try {
               if ((GoogleApiClient)this.zadq.get() != null && this.zaea) {
                  break label182;
               }
            } catch (Throwable var23) {
               var10000 = var23;
               var10001 = false;
               break label183;
            }

            try {
               this.cancel();
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label183;
            }
         }

         label173:
         try {
            boolean var1 = this.isCanceled();
            return var1;
         } catch (Throwable var21) {
            var10000 = var21;
            var10001 = false;
            break label173;
         }
      }

      while(true) {
         Throwable var3 = var10000;

         try {
            throw var3;
         } catch (Throwable var20) {
            var10000 = var20;
            var10001 = false;
            continue;
         }
      }
   }

   public final void zau() {
      boolean var1;
      if (!this.zaea && !(Boolean)zadn.get()) {
         var1 = false;
      } else {
         var1 = true;
      }

      this.zaea = var1;
   }

   public static class CallbackHandler<R extends Result> extends com.google.android.gms.internal.base.zap {
      public CallbackHandler() {
         this(Looper.getMainLooper());
      }

      public CallbackHandler(Looper var1) {
         super(var1);
      }

      public void handleMessage(Message var1) {
         int var2 = var1.what;
         if (var2 != 1) {
            if (var2 != 2) {
               var2 = var1.what;
               StringBuilder var6 = new StringBuilder(45);
               var6.append("Don't know how to handle message: ");
               var6.append(var2);
               Log.wtf("BasePendingResult", var6.toString(), new Exception());
            } else {
               ((BasePendingResult)var1.obj).zab(Status.RESULT_TIMEOUT);
            }
         } else {
            Pair var3 = (Pair)var1.obj;
            ResultCallback var5 = (ResultCallback)var3.first;
            Result var7 = (Result)var3.second;

            try {
               var5.onResult(var7);
            } catch (RuntimeException var4) {
               BasePendingResult.zab(var7);
               throw var4;
            }
         }
      }

      public final void zaa(ResultCallback<? super R> var1, R var2) {
         this.sendMessage(this.obtainMessage(1, new Pair(var1, var2)));
      }
   }

   private final class zaa {
      private final BasePendingResult zaeb;

      private zaa(BasePendingResult var1) {
         this.zaeb = var1;
      }

      // $FF: synthetic method
      zaa(BasePendingResult var1, zap var2) {
         this(var1);
      }

      protected final void finalize() throws Throwable {
         BasePendingResult.zab(this.zaeb.zacj);
         super.finalize();
      }
   }
}
