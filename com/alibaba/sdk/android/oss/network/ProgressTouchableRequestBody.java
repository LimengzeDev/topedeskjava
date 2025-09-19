package com.alibaba.sdk.android.oss.network;

import com.alibaba.sdk.android.oss.callback.OSSProgressCallback;
import com.alibaba.sdk.android.oss.model.OSSRequest;
import java.io.IOException;
import java.io.InputStream;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.BufferedSink;
import okio.Okio;
import okio.Source;

public class ProgressTouchableRequestBody<T extends OSSRequest> extends RequestBody {
   private static final int SEGMENT_SIZE = 2048;
   private OSSProgressCallback callback;
   private long contentLength;
   private String contentType;
   private InputStream inputStream;
   private T request;

   public ProgressTouchableRequestBody(InputStream var1, long var2, String var4, ExecutionContext var5) {
      this.inputStream = var1;
      this.contentType = var4;
      this.contentLength = var2;
      this.callback = var5.getProgressCallback();
      this.request = var5.getRequest();
   }

   public long contentLength() throws IOException {
      return this.contentLength;
   }

   public MediaType contentType() {
      return MediaType.parse(this.contentType);
   }

   public void writeTo(BufferedSink var1) throws IOException {
      Source var7 = Okio.source(this.inputStream);
      long var2 = 0L;

      while(true) {
         long var4 = this.contentLength;
         if (var2 >= var4) {
            break;
         }

         var4 = Math.min(var4 - var2, 2048L);
         var4 = var7.read(var1.buffer(), var4);
         if (var4 == -1L) {
            break;
         }

         var4 += var2;
         var1.flush();
         OSSProgressCallback var6 = this.callback;
         var2 = var4;
         if (var6 != null) {
            var2 = var4;
            if (var4 != 0L) {
               var6.onProgress(this.request, var4, this.contentLength);
               var2 = var4;
            }
         }
      }

      if (var7 != null) {
         var7.close();
      }

   }
}
