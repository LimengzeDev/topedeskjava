package com.alibaba.sdk.android.oss.network;

import android.content.Context;
import com.alibaba.sdk.android.oss.callback.OSSCompletedCallback;
import com.alibaba.sdk.android.oss.callback.OSSProgressCallback;
import com.alibaba.sdk.android.oss.callback.OSSRetryCallback;
import com.alibaba.sdk.android.oss.model.OSSRequest;
import com.alibaba.sdk.android.oss.model.OSSResult;
import okhttp3.OkHttpClient;

public class ExecutionContext<Request extends OSSRequest, Result extends OSSResult> {
   private Context applicationContext;
   private CancellationHandler cancellationHandler;
   private OkHttpClient client;
   private OSSCompletedCallback completedCallback;
   private OSSProgressCallback progressCallback;
   private Request request;
   private OSSRetryCallback retryCallback;

   public ExecutionContext(OkHttpClient var1, Request var2) {
      this(var1, var2, (Context)null);
   }

   public ExecutionContext(OkHttpClient var1, Request var2, Context var3) {
      this.cancellationHandler = new CancellationHandler();
      this.setClient(var1);
      this.setRequest(var2);
      this.applicationContext = var3;
   }

   public Context getApplicationContext() {
      return this.applicationContext;
   }

   public CancellationHandler getCancellationHandler() {
      return this.cancellationHandler;
   }

   public OkHttpClient getClient() {
      return this.client;
   }

   public OSSCompletedCallback<Request, Result> getCompletedCallback() {
      return this.completedCallback;
   }

   public OSSProgressCallback getProgressCallback() {
      return this.progressCallback;
   }

   public Request getRequest() {
      return this.request;
   }

   public OSSRetryCallback getRetryCallback() {
      return this.retryCallback;
   }

   public void setClient(OkHttpClient var1) {
      this.client = var1;
   }

   public void setCompletedCallback(OSSCompletedCallback<Request, Result> var1) {
      this.completedCallback = var1;
   }

   public void setProgressCallback(OSSProgressCallback var1) {
      this.progressCallback = var1;
   }

   public void setRequest(Request var1) {
      this.request = var1;
   }

   public void setRetryCallback(OSSRetryCallback var1) {
      this.retryCallback = var1;
   }
}
