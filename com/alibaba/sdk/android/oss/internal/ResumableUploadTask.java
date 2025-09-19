package com.alibaba.sdk.android.oss.internal;

import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.ServiceException;
import com.alibaba.sdk.android.oss.callback.OSSCompletedCallback;
import com.alibaba.sdk.android.oss.common.OSSLog;
import com.alibaba.sdk.android.oss.common.utils.OSSSharedPreferences;
import com.alibaba.sdk.android.oss.model.AbortMultipartUploadRequest;
import com.alibaba.sdk.android.oss.model.PartETag;
import com.alibaba.sdk.android.oss.model.ResumableUploadRequest;
import com.alibaba.sdk.android.oss.model.ResumableUploadResult;
import com.alibaba.sdk.android.oss.network.ExecutionContext;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

public class ResumableUploadTask extends BaseMultipartUploadTask<ResumableUploadRequest, ResumableUploadResult> implements Callable<ResumableUploadResult> {
   private List<Integer> mAlreadyUploadIndex = new ArrayList();
   private File mCRC64RecordFile;
   private File mRecordFile;
   private OSSSharedPreferences mSp;

   public ResumableUploadTask(ResumableUploadRequest var1, OSSCompletedCallback<ResumableUploadRequest, ResumableUploadResult> var2, ExecutionContext var3, InternalRequestOperation var4) {
      super(var4, var1, var2, var3);
      this.mSp = OSSSharedPreferences.instance(this.mContext.getApplicationContext());
   }

   protected void abortThisUpload() {
      if (this.mUploadId != null) {
         AbortMultipartUploadRequest var1 = new AbortMultipartUploadRequest(((ResumableUploadRequest)this.mRequest).getBucketName(), ((ResumableUploadRequest)this.mRequest).getObjectKey(), this.mUploadId);
         this.mApiOperation.abortMultipartUpload(var1, (OSSCompletedCallback)null).waitUntilFinished();
      }

   }

   protected void checkException() throws IOException, ServiceException, ClientException {
      // $FF: Couldn't be decompiled
   }

   protected ResumableUploadResult doMultipartUpload() throws IOException, ClientException, ServiceException, InterruptedException {
      // $FF: Couldn't be decompiled
   }

   protected void initMultipartUploadId() throws IOException, ClientException, ServiceException {
      // $FF: Couldn't be decompiled
   }

   protected void processException(Exception var1) {
      Object var2 = this.mLock;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label206: {
         try {
            ++this.mPartExceptionCount;
            this.mUploadException = var1;
            OSSLog.logThrowable2Local(var1);
            if (this.mContext.getCancellationHandler().isCancelled() && !this.mIsCancel) {
               this.mIsCancel = true;
               this.mLock.notify();
            }
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            break label206;
         }

         try {
            if (this.mPartETags.size() == this.mRunPartTaskCount - this.mPartExceptionCount) {
               this.notifyMultipartThread();
            }
         } catch (Throwable var21) {
            var10000 = var21;
            var10001 = false;
            break label206;
         }

         label196:
         try {
            return;
         } catch (Throwable var20) {
            var10000 = var20;
            var10001 = false;
            break label196;
         }
      }

      while(true) {
         Throwable var23 = var10000;

         try {
            throw var23;
         } catch (Throwable var19) {
            var10000 = var19;
            var10001 = false;
            continue;
         }
      }
   }

   protected void uploadPartFinish(PartETag var1) throws Exception {
      if (this.mContext.getCancellationHandler().isCancelled() && !this.mSp.contains(this.mUploadId)) {
         this.mSp.setStringValue(this.mUploadId, String.valueOf(this.mUploadedLength));
         this.onProgressCallback(this.mRequest, this.mUploadedLength, this.mFileLength);
      }

   }
}
