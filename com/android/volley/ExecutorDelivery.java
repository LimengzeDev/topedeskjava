package com.android.volley;

import android.os.Handler;
import java.util.concurrent.Executor;

public class ExecutorDelivery implements ResponseDelivery {
   private final Executor mResponsePoster;

   public ExecutorDelivery(Handler var1) {
      this.mResponsePoster = new Executor(this, var1) {
         final ExecutorDelivery this$0;
         final Handler val$handler;

         {
            this.this$0 = var1;
            this.val$handler = var2;
         }

         public void execute(Runnable var1) {
            this.val$handler.post(var1);
         }
      };
   }

   public ExecutorDelivery(Executor var1) {
      this.mResponsePoster = var1;
   }

   public void postError(Request<?> var1, VolleyError var2) {
      var1.addMarker("post-error");
      Response var3 = Response.error(var2);
      this.mResponsePoster.execute(new ResponseDeliveryRunnable(var1, var3, (Runnable)null));
   }

   public void postResponse(Request<?> var1, Response<?> var2) {
      this.postResponse(var1, var2, (Runnable)null);
   }

   public void postResponse(Request<?> var1, Response<?> var2, Runnable var3) {
      var1.markDelivered();
      var1.addMarker("post-response");
      this.mResponsePoster.execute(new ResponseDeliveryRunnable(var1, var2, var3));
   }

   private static class ResponseDeliveryRunnable implements Runnable {
      private final Request mRequest;
      private final Response mResponse;
      private final Runnable mRunnable;

      public ResponseDeliveryRunnable(Request var1, Response var2, Runnable var3) {
         this.mRequest = var1;
         this.mResponse = var2;
         this.mRunnable = var3;
      }

      public void run() {
         if (this.mRequest.isCanceled()) {
            this.mRequest.finish("canceled-at-delivery");
         } else {
            if (this.mResponse.isSuccess()) {
               this.mRequest.deliverResponse(this.mResponse.result);
            } else {
               this.mRequest.deliverError(this.mResponse.error);
            }

            if (this.mResponse.intermediate) {
               this.mRequest.addMarker("intermediate-response");
            } else {
               this.mRequest.finish("done");
            }

            Runnable var1 = this.mRunnable;
            if (var1 != null) {
               var1.run();
            }

         }
      }
   }
}
