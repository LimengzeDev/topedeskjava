package com.alibaba.sdk.android.oss.network;

import com.alibaba.sdk.android.oss.callback.OSSProgressCallback;
import com.alibaba.sdk.android.oss.model.OSSRequest;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;
import okio.Okio;
import okio.Source;

public class ProgressTouchableResponseBody<T extends OSSRequest> extends ResponseBody {
   private BufferedSource mBufferedSource;
   private OSSProgressCallback mProgressListener;
   private final ResponseBody mResponseBody;
   private T request;

   public ProgressTouchableResponseBody(ResponseBody var1, ExecutionContext var2) {
      this.mResponseBody = var1;
      this.mProgressListener = var2.getProgressCallback();
      this.request = var2.getRequest();
   }

   private Source source(Source var1) {
      return new ForwardingSource(this, var1) {
         final ProgressTouchableResponseBody this$0;
         private long totalBytesRead;

         {
            this.this$0 = var1;
            this.totalBytesRead = 0L;
         }

         public long read(Buffer var1, long var2) throws IOException {
            long var5 = super.read(var1, var2);
            long var7 = this.totalBytesRead;
            long var9;
            int var4 = (var9 = var5 - -1L) == 0L ? 0 : (var9 < 0L ? -1 : 1);
            if (var4 != 0) {
               var2 = var5;
            } else {
               var2 = 0L;
            }

            this.totalBytesRead = var7 + var2;
            if (this.this$0.mProgressListener != null && var4 != 0 && this.totalBytesRead != 0L) {
               this.this$0.mProgressListener.onProgress(this.this$0.request, this.totalBytesRead, this.this$0.mResponseBody.contentLength());
            }

            return var5;
         }
      };
   }

   public long contentLength() {
      return this.mResponseBody.contentLength();
   }

   public MediaType contentType() {
      return this.mResponseBody.contentType();
   }

   public BufferedSource source() {
      if (this.mBufferedSource == null) {
         this.mBufferedSource = Okio.buffer(this.source(this.mResponseBody.source()));
      }

      return this.mBufferedSource;
   }
}
