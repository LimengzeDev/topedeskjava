package com.alibaba.android.arouter.core;

import android.content.Context;
import com.alibaba.android.arouter.exception.HandlerException;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.callback.InterceptorCallback;
import com.alibaba.android.arouter.facade.service.InterceptorService;
import com.alibaba.android.arouter.facade.template.IInterceptor;
import com.alibaba.android.arouter.thread.CancelableCountDownLatch;
import java.util.concurrent.TimeUnit;

public class InterceptorServiceImpl implements InterceptorService {
   private static boolean interceptorHasInit;
   private static final Object interceptorInitLock = new Object();

   private static void _excute(int var0, CancelableCountDownLatch var1, Postcard var2) {
      if (var0 < Warehouse.interceptors.size()) {
         ((IInterceptor)Warehouse.interceptors.get(var0)).process(var2, new InterceptorCallback(var1, var0, var2) {
            final CancelableCountDownLatch val$counter;
            final int val$index;
            final Postcard val$postcard;

            {
               this.val$counter = var1;
               this.val$index = var2;
               this.val$postcard = var3;
            }

            public void onContinue(Postcard var1) {
               this.val$counter.countDown();
               InterceptorServiceImpl._excute(this.val$index + 1, this.val$counter, var1);
            }

            public void onInterrupt(Throwable var1) {
               Postcard var2 = this.val$postcard;
               Object var3;
               if (var1 == null) {
                  var3 = new HandlerException("No message.");
               } else {
                  var3 = var1.getMessage();
               }

               var2.setTag(var3);
               this.val$counter.cancel();
            }
         });
      }

   }

   // $FF: synthetic method
   static boolean access$102(boolean var0) {
      interceptorHasInit = var0;
      return var0;
   }

   // $FF: synthetic method
   static Object access$200() {
      return interceptorInitLock;
   }

   private static void checkInterceptorsInitStatus() {
      // $FF: Couldn't be decompiled
   }

   public void doInterceptions(Postcard var1, InterceptorCallback var2) {
      if (Warehouse.interceptors != null && Warehouse.interceptors.size() > 0) {
         checkInterceptorsInitStatus();
         if (!interceptorHasInit) {
            var2.onInterrupt(new HandlerException("Interceptors initialization takes too much time."));
            return;
         }

         LogisticsCenter.executor.execute(new Runnable(this, var1, var2) {
            final InterceptorServiceImpl this$0;
            final InterceptorCallback val$callback;
            final Postcard val$postcard;

            {
               this.this$0 = var1;
               this.val$postcard = var2;
               this.val$callback = var3;
            }

            public void run() {
               CancelableCountDownLatch var1 = new CancelableCountDownLatch(Warehouse.interceptors.size());

               try {
                  InterceptorServiceImpl._excute(0, var1, this.val$postcard);
                  var1.await((long)this.val$postcard.getTimeout(), TimeUnit.SECONDS);
                  if (var1.getCount() > 0L) {
                     InterceptorCallback var4 = this.val$callback;
                     HandlerException var2 = new HandlerException("The interceptor processing timed out.");
                     var4.onInterrupt(var2);
                  } else if (this.val$postcard.getTag() != null) {
                     InterceptorCallback var6 = this.val$callback;
                     HandlerException var5 = new HandlerException(this.val$postcard.getTag().toString());
                     var6.onInterrupt(var5);
                  } else {
                     this.val$callback.onContinue(this.val$postcard);
                  }
               } catch (Exception var3) {
                  this.val$callback.onInterrupt(var3);
               }

            }
         });
      } else {
         var2.onContinue(var1);
      }

   }

   public void init(Context var1) {
      LogisticsCenter.executor.execute(new Runnable(this, var1) {
         final InterceptorServiceImpl this$0;
         final Context val$context;

         {
            this.this$0 = var1;
            this.val$context = var2;
         }

         public void run() {
            // $FF: Couldn't be decompiled
         }
      });
   }
}
