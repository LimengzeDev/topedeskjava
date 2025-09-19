package com.alibaba.sdk.android.oss.internal;

import android.text.TextUtils;
import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.ServiceException;
import com.alibaba.sdk.android.oss.callback.OSSCompletedCallback;
import com.alibaba.sdk.android.oss.common.OSSLog;
import com.alibaba.sdk.android.oss.common.utils.OSSSharedPreferences;
import com.alibaba.sdk.android.oss.model.AbortMultipartUploadRequest;
import com.alibaba.sdk.android.oss.model.CompleteMultipartUploadResult;
import com.alibaba.sdk.android.oss.model.PartETag;
import com.alibaba.sdk.android.oss.model.ResumableUploadRequest;
import com.alibaba.sdk.android.oss.model.ResumableUploadResult;
import com.alibaba.sdk.android.oss.network.ExecutionContext;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

public class SequenceUploadTask extends BaseMultipartUploadTask<ResumableUploadRequest, ResumableUploadResult> implements Callable<ResumableUploadResult> {
   private List<Integer> mAlreadyUploadIndex = new ArrayList();
   private File mCRC64RecordFile;
   private long mFirstPartSize;
   private File mRecordFile;
   private OSSSharedPreferences mSp;

   public SequenceUploadTask(ResumableUploadRequest var1, OSSCompletedCallback<ResumableUploadRequest, ResumableUploadResult> var2, ExecutionContext var3, InternalRequestOperation var4) {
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
      long var8 = this.mUploadedLength;
      this.checkCancel();
      int[] var10 = this.mPartAttr;
      byte var3 = 0;
      int var4 = var10[0];
      int var5 = this.mPartAttr[1];
      long var6 = var8;
      int var1 = var4;
      int var2 = var3;
      if (this.mPartETags.size() > 0) {
         var6 = var8;
         var1 = var4;
         var2 = var3;
         if (this.mAlreadyUploadIndex.size() > 0) {
            if (this.mUploadedLength > this.mFileLength) {
               throw new ClientException("The uploading file is inconsistent with before");
            }

            if (this.mFirstPartSize != (long)var4) {
               throw new ClientException("The part size setting is inconsistent with before");
            }

            var6 = this.mUploadedLength;
            if (!TextUtils.isEmpty(this.mSp.getStringValue(this.mUploadId))) {
               var6 = Long.valueOf(this.mSp.getStringValue(this.mUploadId));
            }

            if (this.mProgressCallback != null) {
               this.mProgressCallback.onProgress(this.mRequest, var6, this.mFileLength);
            }

            this.mSp.removeKey(this.mUploadId);
            var6 = var8;
            var1 = var4;
            var2 = var3;
         }
      }

      for(; var2 < var5; ++var2) {
         if (this.mAlreadyUploadIndex.size() == 0 || !this.mAlreadyUploadIndex.contains(var2 + 1)) {
            if (var2 == var5 - 1) {
               var1 = (int)(this.mFileLength - var6);
            }

            StringBuilder var12 = new StringBuilder();
            var12.append("upload part readByte : ");
            var12.append(var1);
            OSSLog.logDebug(var12.toString());
            var6 += (long)var1;
            this.uploadPart(var2, var1, var5);
            if (this.mUploadException != null) {
               break;
            }
         }
      }

      this.checkException();
      CompleteMultipartUploadResult var11 = this.completeMultipartUploadResult();
      ResumableUploadResult var13 = null;
      if (var11 != null) {
         var13 = new ResumableUploadResult(var11);
      }

      File var14 = this.mRecordFile;
      if (var14 != null) {
         var14.delete();
      }

      var14 = this.mCRC64RecordFile;
      if (var14 != null) {
         var14.delete();
      }

      return var13;
   }

   protected void initMultipartUploadId() throws IOException, ClientException, ServiceException {
      // $FF: Couldn't be decompiled
   }

   protected void processException(Exception var1) {
      if (this.mUploadException == null || !var1.getMessage().equals(this.mUploadException.getMessage())) {
         this.mUploadException = var1;
      }

      OSSLog.logThrowable2Local(var1);
      if (this.mContext.getCancellationHandler().isCancelled() && !this.mIsCancel) {
         this.mIsCancel = true;
      }

   }

   public void uploadPart(int param1, int param2, int param3) {
      // $FF: Couldn't be decompiled
   }

   protected void uploadPartFinish(PartETag var1) throws Exception {
      if (this.mContext.getCancellationHandler().isCancelled() && !this.mSp.contains(this.mUploadId)) {
         this.mSp.setStringValue(this.mUploadId, String.valueOf(this.mUploadedLength));
         this.onProgressCallback(this.mRequest, this.mUploadedLength, this.mFileLength);
      }

   }
}
