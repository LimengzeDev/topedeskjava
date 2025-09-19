package com.alibaba.sdk.android.oss.internal;

import android.os.Environment;
import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.ServiceException;
import com.alibaba.sdk.android.oss.callback.OSSCompletedCallback;
import com.alibaba.sdk.android.oss.common.OSSLog;
import com.alibaba.sdk.android.oss.common.utils.BinaryUtil;
import com.alibaba.sdk.android.oss.common.utils.OSSUtils;
import com.alibaba.sdk.android.oss.model.AbortMultipartUploadRequest;
import com.alibaba.sdk.android.oss.model.CompleteMultipartUploadResult;
import com.alibaba.sdk.android.oss.model.HeadObjectRequest;
import com.alibaba.sdk.android.oss.model.MultipartUploadRequest;
import com.alibaba.sdk.android.oss.model.OSSRequest;
import com.alibaba.sdk.android.oss.model.ResumableUploadRequest;
import com.alibaba.sdk.android.oss.model.ResumableUploadResult;
import com.alibaba.sdk.android.oss.network.ExecutionContext;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

public class ExtensionRequestOperation {
   private static ExecutorService executorService = Executors.newFixedThreadPool(5, new ThreadFactory() {
      public Thread newThread(Runnable var1) {
         return new Thread(var1, "oss-android-extensionapi-thread");
      }
   });
   private InternalRequestOperation apiOperation;

   public ExtensionRequestOperation(InternalRequestOperation var1) {
      this.apiOperation = var1;
   }

   private void setCRC64(OSSRequest var1) {
      Object var2;
      if (var1.getCRC64() != OSSRequest.CRC64Config.NULL) {
         var2 = var1.getCRC64();
      } else if (this.apiOperation.getConf().isCheckCRC64()) {
         var2 = OSSRequest.CRC64Config.YES;
      } else {
         var2 = OSSRequest.CRC64Config.NO;
      }

      var1.setCRC64((Enum)var2);
   }

   public void abortResumableUpload(ResumableUploadRequest var1) throws IOException {
      this.setCRC64(var1);
      String var2 = var1.getUploadFilePath();
      if (!OSSUtils.isEmptyString(var1.getRecordDirectory())) {
         String var3 = BinaryUtil.calculateMd5Str(var2);
         StringBuilder var6 = new StringBuilder();
         var6.append(var3);
         var6.append(var1.getBucketName());
         var6.append(var1.getObjectKey());
         var6.append(String.valueOf(var1.getPartSize()));
         var2 = BinaryUtil.calculateMd5Str(var6.toString().getBytes());
         StringBuilder var8 = new StringBuilder();
         var8.append(var1.getRecordDirectory());
         var8.append("/");
         var8.append(var2);
         File var7 = new File(var8.toString());
         if (var7.exists()) {
            BufferedReader var4 = new BufferedReader(new FileReader(var7));
            var3 = var4.readLine();
            var4.close();
            StringBuilder var9 = new StringBuilder();
            var9.append("[initUploadId] - Found record file, uploadid: ");
            var9.append(var3);
            OSSLog.logDebug(var9.toString());
            if (var1.getCRC64() == OSSRequest.CRC64Config.YES) {
               var9 = new StringBuilder();
               var9.append(Environment.getExternalStorageDirectory().getPath());
               var9.append(File.separator);
               var9.append("oss");
               var9.append(File.separator);
               var9.append(var3);
               File var10 = new File(var9.toString());
               if (var10.exists()) {
                  var10.delete();
               }
            }

            AbortMultipartUploadRequest var5 = new AbortMultipartUploadRequest(var1.getBucketName(), var1.getObjectKey(), var3);
            this.apiOperation.abortMultipartUpload(var5, (OSSCompletedCallback)null);
         }

         var7.delete();
      }

   }

   public boolean doesObjectExist(String var1, String var2) throws ClientException, ServiceException {
      try {
         HeadObjectRequest var3 = new HeadObjectRequest(var1, var2);
         this.apiOperation.headObject(var3, (OSSCompletedCallback)null).getResult();
         return true;
      } catch (ServiceException var4) {
         if (var4.getStatusCode() == 404) {
            return false;
         } else {
            throw var4;
         }
      }
   }

   public OSSAsyncTask<CompleteMultipartUploadResult> multipartUpload(MultipartUploadRequest var1, OSSCompletedCallback<MultipartUploadRequest, CompleteMultipartUploadResult> var2) {
      this.setCRC64(var1);
      ExecutionContext var3 = new ExecutionContext(this.apiOperation.getInnerClient(), var1, this.apiOperation.getApplicationContext());
      return OSSAsyncTask.wrapRequestTask(executorService.submit(new MultipartUploadTask(this.apiOperation, var1, var2, var3)), var3);
   }

   public OSSAsyncTask<ResumableUploadResult> resumableUpload(ResumableUploadRequest var1, OSSCompletedCallback<ResumableUploadRequest, ResumableUploadResult> var2) {
      this.setCRC64(var1);
      ExecutionContext var3 = new ExecutionContext(this.apiOperation.getInnerClient(), var1, this.apiOperation.getApplicationContext());
      return OSSAsyncTask.wrapRequestTask(executorService.submit(new ResumableUploadTask(var1, var2, var3, this.apiOperation)), var3);
   }

   public OSSAsyncTask<ResumableUploadResult> sequenceUpload(ResumableUploadRequest var1, OSSCompletedCallback<ResumableUploadRequest, ResumableUploadResult> var2) {
      this.setCRC64(var1);
      ExecutionContext var3 = new ExecutionContext(this.apiOperation.getInnerClient(), var1, this.apiOperation.getApplicationContext());
      SequenceUploadTask var4 = new SequenceUploadTask(var1, var2, var3, this.apiOperation);
      return OSSAsyncTask.wrapRequestTask(executorService.submit(var4), var3);
   }
}
