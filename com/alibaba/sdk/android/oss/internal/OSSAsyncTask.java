package com.alibaba.sdk.android.oss.internal;

import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.ServiceException;
import com.alibaba.sdk.android.oss.model.OSSResult;
import com.alibaba.sdk.android.oss.network.ExecutionContext;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

public class OSSAsyncTask<T extends OSSResult> {
   private volatile boolean canceled;
   private ExecutionContext context;
   private Future<T> future;

   public static OSSAsyncTask wrapRequestTask(Future var0, ExecutionContext var1) {
      OSSAsyncTask var2 = new OSSAsyncTask();
      var2.future = var0;
      var2.context = var1;
      return var2;
   }

   public void cancel() {
      this.canceled = true;
      ExecutionContext var1 = this.context;
      if (var1 != null) {
         var1.getCancellationHandler().cancel();
      }

   }

   public T getResult() throws ClientException, ServiceException {
      StringBuilder var2;
      try {
         OSSResult var5 = (OSSResult)this.future.get();
         return var5;
      } catch (InterruptedException var3) {
         var2 = new StringBuilder();
         var2.append(" InterruptedException and message : ");
         var2.append(var3.getMessage());
         throw new ClientException(var2.toString(), var3);
      } catch (ExecutionException var4) {
         Throwable var1 = var4.getCause();
         if (!(var1 instanceof ClientException)) {
            if (var1 instanceof ServiceException) {
               throw (ServiceException)var1;
            } else {
               var1.printStackTrace();
               var2 = new StringBuilder();
               var2.append("Unexpected exception!");
               var2.append(var1.getMessage());
               throw new ClientException(var2.toString());
            }
         } else {
            throw (ClientException)var1;
         }
      }
   }

   public boolean isCanceled() {
      return this.canceled;
   }

   public boolean isCompleted() {
      return this.future.isDone();
   }

   public void waitUntilFinished() {
      try {
         this.future.get();
      } catch (Exception var2) {
      }

   }
}
