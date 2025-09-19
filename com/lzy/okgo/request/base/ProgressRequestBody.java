package com.lzy.okgo.request.base;

import com.lzy.okgo.callback.Callback;
import com.lzy.okgo.model.Progress;
import com.lzy.okgo.utils.HttpUtils;
import com.lzy.okgo.utils.OkLogger;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.Buffer;
import okio.BufferedSink;
import okio.ForwardingSink;
import okio.Okio;
import okio.Sink;

public class ProgressRequestBody<T> extends RequestBody {
   private Callback<T> callback;
   private UploadInterceptor interceptor;
   private RequestBody requestBody;

   ProgressRequestBody(RequestBody var1, Callback<T> var2) {
      this.requestBody = var1;
      this.callback = var2;
   }

   private void onProgress(Progress var1) {
      HttpUtils.runOnUiThread(new Runnable(this, var1) {
         final ProgressRequestBody this$0;
         final Progress val$progress;

         {
            this.this$0 = var1;
            this.val$progress = var2;
         }

         public void run() {
            if (this.this$0.callback != null) {
               this.this$0.callback.uploadProgress(this.val$progress);
            }

         }
      });
   }

   public long contentLength() {
      try {
         long var1 = this.requestBody.contentLength();
         return var1;
      } catch (IOException var4) {
         OkLogger.printStackTrace(var4);
         return -1L;
      }
   }

   public MediaType contentType() {
      return this.requestBody.contentType();
   }

   public void setInterceptor(UploadInterceptor var1) {
      this.interceptor = var1;
   }

   public void writeTo(BufferedSink var1) throws IOException {
      var1 = Okio.buffer(new CountingSink(this, var1));
      this.requestBody.writeTo(var1);
      var1.flush();
   }

   private final class CountingSink extends ForwardingSink {
      private Progress progress;
      final ProgressRequestBody this$0;

      CountingSink(ProgressRequestBody var1, Sink var2) {
         super(var2);
         this.this$0 = var1;
         Progress var3 = new Progress();
         this.progress = var3;
         var3.totalSize = var1.contentLength();
      }

      public void write(Buffer var1, long var2) throws IOException {
         super.write(var1, var2);
         Progress.changeProgress(this.progress, var2, new Progress.Action(this) {
            final CountingSink this$1;

            {
               this.this$1 = var1;
            }

            public void call(Progress var1) {
               if (this.this$1.this$0.interceptor != null) {
                  this.this$1.this$0.interceptor.uploadProgress(var1);
               } else {
                  this.this$1.this$0.onProgress(var1);
               }

            }
         });
      }
   }

   public interface UploadInterceptor {
      void uploadProgress(Progress var1);
   }
}
