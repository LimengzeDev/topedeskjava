package com.alibaba.sdk.android.oss.internal;

import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.ServiceException;
import com.alibaba.sdk.android.oss.TaskCancelException;
import com.alibaba.sdk.android.oss.callback.OSSCompletedCallback;
import com.alibaba.sdk.android.oss.callback.OSSProgressCallback;
import com.alibaba.sdk.android.oss.common.OSSLog;
import com.alibaba.sdk.android.oss.model.CompleteMultipartUploadRequest;
import com.alibaba.sdk.android.oss.model.CompleteMultipartUploadResult;
import com.alibaba.sdk.android.oss.model.MultipartUploadRequest;
import com.alibaba.sdk.android.oss.model.OSSRequest;
import com.alibaba.sdk.android.oss.model.PartETag;
import com.alibaba.sdk.android.oss.network.ExecutionContext;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public abstract class BaseMultipartUploadTask<Request extends MultipartUploadRequest, Result extends CompleteMultipartUploadResult> implements Callable<Result> {
   protected final int CPU_SIZE;
   protected final int KEEP_ALIVE_TIME;
   protected final int MAX_CORE_POOL_SIZE;
   protected final int MAX_IMUM_POOL_SIZE;
   protected final int MAX_QUEUE_SIZE;
   protected InternalRequestOperation mApiOperation;
   protected boolean mCheckCRC64;
   protected OSSCompletedCallback<Request, Result> mCompletedCallback;
   protected ExecutionContext mContext;
   protected long mFileLength;
   protected boolean mIsCancel;
   protected long mLastPartSize;
   protected Object mLock;
   protected int[] mPartAttr;
   protected List<PartETag> mPartETags;
   protected int mPartExceptionCount;
   protected ThreadPoolExecutor mPoolExecutor;
   protected OSSProgressCallback<Request> mProgressCallback;
   protected Request mRequest;
   protected int mRunPartTaskCount;
   protected Exception mUploadException;
   protected File mUploadFile;
   protected String mUploadFilePath;
   protected String mUploadId;
   protected long mUploadedLength;

   public BaseMultipartUploadTask(InternalRequestOperation var1, Request var2, OSSCompletedCallback<Request, Result> var3, ExecutionContext var4) {
      int var6 = Runtime.getRuntime().availableProcessors() * 2;
      this.CPU_SIZE = var6;
      int var5;
      if (var6 < 5) {
         var5 = var6;
      } else {
         var5 = 5;
      }

      this.MAX_CORE_POOL_SIZE = var5;
      this.MAX_IMUM_POOL_SIZE = var6;
      this.KEEP_ALIVE_TIME = 3000;
      this.MAX_QUEUE_SIZE = 5000;
      this.mPoolExecutor = new ThreadPoolExecutor(var5, var6, 3000L, TimeUnit.MILLISECONDS, new ArrayBlockingQueue(5000), new ThreadFactory(this) {
         final BaseMultipartUploadTask this$0;

         {
            this.this$0 = var1;
         }

         public Thread newThread(Runnable var1) {
            return new Thread(var1, "oss-android-multipart-thread");
         }
      });
      this.mPartETags = new ArrayList();
      this.mLock = new Object();
      this.mUploadedLength = 0L;
      boolean var7 = false;
      this.mCheckCRC64 = false;
      this.mPartAttr = new int[2];
      this.mApiOperation = var1;
      this.mRequest = var2;
      this.mProgressCallback = var2.getProgressCallback();
      this.mCompletedCallback = var3;
      this.mContext = var4;
      if (var2.getCRC64() == OSSRequest.CRC64Config.YES) {
         var7 = true;
      }

      this.mCheckCRC64 = var7;
   }

   protected abstract void abortThisUpload();

   public Result call() throws Exception {
      // $FF: Couldn't be decompiled
   }

   protected void checkCancel() throws ClientException {
      if (this.mContext.getCancellationHandler().isCancelled()) {
         TaskCancelException var1 = new TaskCancelException("multipart cancel");
         throw new ClientException(var1.getMessage(), var1, true);
      }
   }

   protected void checkException() throws IOException, ServiceException, ClientException {
      if (this.mUploadException != null) {
         this.releasePool();
         Exception var1 = this.mUploadException;
         if (!(var1 instanceof IOException)) {
            if (!(var1 instanceof ServiceException)) {
               if (var1 instanceof ClientException) {
                  throw (ClientException)var1;
               } else {
                  throw new ClientException(this.mUploadException.getMessage(), this.mUploadException);
               }
            } else {
               throw (ServiceException)var1;
            }
         } else {
            throw (IOException)var1;
         }
      }
   }

   protected void checkInitData() throws ClientException {
      this.mUploadFilePath = this.mRequest.getUploadFilePath();
      this.mUploadedLength = 0L;
      File var4 = new File(this.mUploadFilePath);
      this.mUploadFile = var4;
      long var2 = var4.length();
      this.mFileLength = var2;
      if (var2 != 0L) {
         this.checkPartSize(this.mPartAttr);
         var2 = this.mRequest.getPartSize();
         int var1 = this.mPartAttr[1];
         StringBuilder var5 = new StringBuilder();
         var5.append("[checkInitData] - partNumber : ");
         var5.append(var1);
         OSSLog.logDebug(var5.toString());
         var5 = new StringBuilder();
         var5.append("[checkInitData] - partSize : ");
         var5.append(var2);
         OSSLog.logDebug(var5.toString());
         if (var1 > 1 && var2 < 102400L) {
            throw new ClientException("Part size must be greater than or equal to 100KB!");
         }
      } else {
         throw new ClientException("file length must not be 0");
      }
   }

   protected void checkPartSize(int[] var1) {
      long var4 = this.mRequest.getPartSize();
      StringBuilder var8 = new StringBuilder();
      var8.append("[checkPartSize] - mFileLength : ");
      var8.append(this.mFileLength);
      OSSLog.logDebug(var8.toString());
      var8 = new StringBuilder();
      var8.append("[checkPartSize] - partSize : ");
      var8.append(var4);
      OSSLog.logDebug(var8.toString());
      long var6 = this.mFileLength;
      int var3 = (int)(var6 / var4);
      int var2 = var3;
      if (var6 % var4 != 0L) {
         var2 = var3 + 1;
      }

      if (var2 == 1) {
         var4 = var6;
         var3 = var2;
      } else {
         var3 = var2;
         if (var2 > 5000) {
            var4 = var6 / (long)5000;
            var3 = 5000;
         }
      }

      var2 = (int)var4;
      var1[0] = var2;
      var1[1] = var3;
      this.mRequest.setPartSize((long)var2);
      StringBuilder var9 = new StringBuilder();
      var9.append("[checkPartSize] - partNumber : ");
      var9.append(var3);
      OSSLog.logDebug(var9.toString());
      var9 = new StringBuilder();
      var9.append("[checkPartSize] - partSize : ");
      var9.append(var2);
      OSSLog.logDebug(var9.toString());
      var6 = this.mFileLength % var4;
      if (var6 != 0L) {
         var4 = var6;
      }

      this.mLastPartSize = var4;
   }

   protected boolean checkWaitCondition(int var1) {
      return this.mPartETags.size() != var1;
   }

   protected CompleteMultipartUploadResult completeMultipartUploadResult() throws ClientException, ServiceException {
      CompleteMultipartUploadResult var2;
      if (this.mPartETags.size() > 0) {
         Collections.sort(this.mPartETags, new Comparator<PartETag>(this) {
            final BaseMultipartUploadTask this$0;

            {
               this.this$0 = var1;
            }

            public int compare(PartETag var1, PartETag var2) {
               if (var1.getPartNumber() < var2.getPartNumber()) {
                  return -1;
               } else {
                  return var1.getPartNumber() > var2.getPartNumber() ? 1 : 0;
               }
            }
         });
         CompleteMultipartUploadRequest var1 = new CompleteMultipartUploadRequest(this.mRequest.getBucketName(), this.mRequest.getObjectKey(), this.mUploadId, this.mPartETags);
         var1.setMetadata(this.mRequest.getMetadata());
         if (this.mRequest.getCallbackParam() != null) {
            var1.setCallbackParam(this.mRequest.getCallbackParam());
         }

         if (this.mRequest.getCallbackVars() != null) {
            var1.setCallbackVars(this.mRequest.getCallbackVars());
         }

         var1.setCRC64(this.mRequest.getCRC64());
         var2 = this.mApiOperation.syncCompleteMultipartUpload(var1);
      } else {
         var2 = null;
      }

      this.mUploadedLength = 0L;
      return var2;
   }

   protected abstract Result doMultipartUpload() throws IOException, ServiceException, ClientException, InterruptedException;

   protected abstract void initMultipartUploadId() throws IOException, ClientException, ServiceException;

   protected void notifyMultipartThread() {
      this.mLock.notify();
      this.mPartExceptionCount = 0;
   }

   protected void onProgressCallback(Request var1, long var2, long var4) {
      OSSProgressCallback var6 = this.mProgressCallback;
      if (var6 != null) {
         var6.onProgress(var1, var2, var4);
      }

   }

   protected void preUploadPart(int var1, int var2, int var3) throws Exception {
   }

   protected abstract void processException(Exception var1);

   protected void releasePool() {
      ThreadPoolExecutor var1 = this.mPoolExecutor;
      if (var1 != null) {
         var1.getQueue().clear();
         this.mPoolExecutor.shutdown();
      }

   }

   protected void uploadPart(int param1, int param2, int param3) {
      // $FF: Couldn't be decompiled
   }

   protected void uploadPartFinish(PartETag var1) throws Exception {
   }
}
