package com.alibaba.sdk.android.oss.internal;

import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.ServiceException;
import com.alibaba.sdk.android.oss.callback.OSSCompletedCallback;
import com.alibaba.sdk.android.oss.model.AbortMultipartUploadRequest;
import com.alibaba.sdk.android.oss.model.CompleteMultipartUploadResult;
import com.alibaba.sdk.android.oss.model.InitiateMultipartUploadRequest;
import com.alibaba.sdk.android.oss.model.InitiateMultipartUploadResult;
import com.alibaba.sdk.android.oss.model.MultipartUploadRequest;
import com.alibaba.sdk.android.oss.network.ExecutionContext;
import java.io.IOException;
import java.util.concurrent.Callable;

public class MultipartUploadTask extends BaseMultipartUploadTask<MultipartUploadRequest, CompleteMultipartUploadResult> implements Callable<CompleteMultipartUploadResult> {
   public MultipartUploadTask(InternalRequestOperation var1, MultipartUploadRequest var2, OSSCompletedCallback<MultipartUploadRequest, CompleteMultipartUploadResult> var3, ExecutionContext var4) {
      super(var1, var2, var3, var4);
   }

   protected void abortThisUpload() {
      if (this.mUploadId != null) {
         AbortMultipartUploadRequest var1 = new AbortMultipartUploadRequest(this.mRequest.getBucketName(), this.mRequest.getObjectKey(), this.mUploadId);
         this.mApiOperation.abortMultipartUpload(var1, (OSSCompletedCallback)null).waitUntilFinished();
      }

   }

   protected CompleteMultipartUploadResult doMultipartUpload() throws IOException, ServiceException, ClientException, InterruptedException {
      // $FF: Couldn't be decompiled
   }

   protected void initMultipartUploadId() throws ClientException, ServiceException {
      InitiateMultipartUploadRequest var1 = new InitiateMultipartUploadRequest(this.mRequest.getBucketName(), this.mRequest.getObjectKey(), this.mRequest.getMetadata());
      this.mUploadId = ((InitiateMultipartUploadResult)this.mApiOperation.initMultipartUpload(var1, (OSSCompletedCallback)null).getResult()).getUploadId();
      this.mRequest.setUploadId(this.mUploadId);
   }

   protected void preUploadPart(int var1, int var2, int var3) throws Exception {
      this.checkException();
   }

   protected void processException(Exception var1) {
      Object var2 = this.mLock;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label122: {
         try {
            ++this.mPartExceptionCount;
            if (this.mUploadException == null) {
               this.mUploadException = var1;
               this.mLock.notify();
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
}
