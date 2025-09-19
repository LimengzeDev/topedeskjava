package com.tpln.upload.oss;

import android.content.Context;
import android.os.Environment;
import android.util.Log;
import com.alibaba.sdk.android.oss.ClientConfiguration;
import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.OSS;
import com.alibaba.sdk.android.oss.OSSClient;
import com.alibaba.sdk.android.oss.ServiceException;
import com.alibaba.sdk.android.oss.callback.OSSCompletedCallback;
import com.alibaba.sdk.android.oss.callback.OSSProgressCallback;
import com.alibaba.sdk.android.oss.common.auth.OSSStsTokenCredentialProvider;
import com.alibaba.sdk.android.oss.model.PutObjectRequest;
import com.alibaba.sdk.android.oss.model.PutObjectResult;
import com.alibaba.sdk.android.oss.model.ResumableUploadRequest;
import com.alibaba.sdk.android.oss.model.ResumableUploadResult;
import com.tpln.core.storage.TPSKV;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

public class AliyunOssUploadHelper {
   private OSS oss;

   private void downLoadFile() {
   }

   private void fileContinueTransmission() {
      StringBuilder var1 = new StringBuilder();
      var1.append(Environment.getExternalStorageDirectory().getAbsolutePath());
      var1.append("/oss_record/");
      String var3 = var1.toString();
      File var2 = new File(var3);
      if (!var2.exists()) {
         var2.mkdirs();
      }

      ResumableUploadRequest var4 = new ResumableUploadRequest("<bucketName>", "<objectKey>", "<uploadFilePath>", var3);
      var4.setDeleteUploadOnCancelling(false);
      var4.setProgressCallback(new OSSProgressCallback<ResumableUploadRequest>(this) {
         final AliyunOssUploadHelper this$0;

         {
            this.this$0 = var1;
         }

         public void onProgress(ResumableUploadRequest var1, long var2, long var4) {
            StringBuilder var6 = new StringBuilder();
            var6.append("currentSize: ");
            var6.append(var2);
            var6.append(" totalSize: ");
            var6.append(var4);
            Log.d("resumableUpload", var6.toString());
         }
      });
      this.oss.asyncResumableUpload(var4, new OSSCompletedCallback<ResumableUploadRequest, ResumableUploadResult>(this) {
         final AliyunOssUploadHelper this$0;

         {
            this.this$0 = var1;
         }

         public void onFailure(ResumableUploadRequest var1, ClientException var2, ServiceException var3) {
         }

         public void onSuccess(ResumableUploadRequest var1, ResumableUploadResult var2) {
            Log.d("resumableUpload", "success!");
         }
      }).waitUntilFinished();
   }

   public static AliyunOssUploadHelper getInstance() {
      return AliyunOssUploadHelper.AliyunOssHelperHolder.instance;
   }

   private void upLoadFiles(String var1, String var2, String var3, onResultListener var4) {
      ResumableUploadRequest var5 = new ResumableUploadRequest(var1, var2, var3);
      var5.setProgressCallback(new OSSProgressCallback<ResumableUploadRequest>(this) {
         final AliyunOssUploadHelper this$0;

         {
            this.this$0 = var1;
         }

         public void onProgress(ResumableUploadRequest var1, long var2, long var4) {
            StringBuilder var6 = new StringBuilder();
            var6.append("currentSize: ");
            var6.append(var2);
            var6.append(" totalSize: ");
            var6.append(var4);
            Log.d("resumableUpload", var6.toString());
         }
      });
      this.oss.asyncResumableUpload(var5, new OSSCompletedCallback<ResumableUploadRequest, ResumableUploadResult>(this, var4, var3, var2) {
         final AliyunOssUploadHelper this$0;
         final onResultListener val$listener;
         final String val$objectKey;
         final String val$uploadFilePath;

         {
            this.this$0 = var1;
            this.val$listener = var2;
            this.val$uploadFilePath = var3;
            this.val$objectKey = var4;
         }

         public void onFailure(ResumableUploadRequest var1, ClientException var2, ServiceException var3) {
            if (this.val$listener != null) {
               String var4 = "";
               if (var2 != null) {
                  StringBuilder var5 = new StringBuilder();
                  var5.append("");
                  var5.append(var2.getMessage());
                  var5.append(":");
                  var4 = var5.toString();
               }

               String var6 = var4;
               if (var3 != null) {
                  StringBuilder var7 = new StringBuilder();
                  var7.append(var4);
                  var7.append(var3.getErrorCode());
                  var6 = var7.toString();
               }

               this.val$listener.onFail(this.val$uploadFilePath, var6);
            }

         }

         public void onSuccess(ResumableUploadRequest var1, ResumableUploadResult var2) {
            Log.d("resumableUpload", "success!");
            this.val$listener.onSuccess(this.val$uploadFilePath, this.val$objectKey);
         }
      }).waitUntilFinished();
   }

   private void upLoadLastingFile(String var1, String var2, String var3, onResultListener var4) {
      StringBuilder var5 = new StringBuilder();
      var5.append(Environment.getExternalStorageDirectory().getAbsolutePath());
      var5.append("/oss_record/");
      String var6 = var5.toString();
      File var7 = new File(var6);
      if (!var7.exists()) {
         var7.mkdirs();
      }

      ResumableUploadRequest var8 = new ResumableUploadRequest(var1, var2, var3, var6);
      var8.setProgressCallback(new OSSProgressCallback<ResumableUploadRequest>(this, var4) {
         final AliyunOssUploadHelper this$0;
         final onResultListener val$listener;

         {
            this.this$0 = var1;
            this.val$listener = var2;
         }

         public void onProgress(ResumableUploadRequest var1, long var2, long var4) {
            StringBuilder var8 = new StringBuilder();
            var8.append("currentSize: ");
            var8.append(var2);
            var8.append(" totalSize: ");
            var8.append(var4);
            Log.d("PutObject", var8.toString());
            int var6 = (int)((double)var2 / (double)var4 * 100.0);
            onResultListener var7 = this.val$listener;
            var8 = new StringBuilder();
            var8.append(var6);
            var8.append("");
            var7.onprogress(var8.toString());
         }
      });
      this.oss.asyncResumableUpload(var8, new OSSCompletedCallback<ResumableUploadRequest, ResumableUploadResult>(this, var4, var3, var2) {
         final AliyunOssUploadHelper this$0;
         final onResultListener val$listener;
         final String val$objectKey;
         final String val$uploadFilePath;

         {
            this.this$0 = var1;
            this.val$listener = var2;
            this.val$uploadFilePath = var3;
            this.val$objectKey = var4;
         }

         public void onFailure(ResumableUploadRequest var1, ClientException var2, ServiceException var3) {
            if (this.val$listener != null) {
               String var4 = "";
               if (var2 != null) {
                  StringBuilder var5 = new StringBuilder();
                  var5.append("");
                  var5.append(var2.getMessage());
                  var5.append(":");
                  var4 = var5.toString();
               }

               String var6 = var4;
               if (var3 != null) {
                  StringBuilder var7 = new StringBuilder();
                  var7.append(var4);
                  var7.append(var3.getErrorCode());
                  var6 = var7.toString();
               }

               this.val$listener.onFail(this.val$uploadFilePath, var6);
            }

         }

         public void onSuccess(ResumableUploadRequest var1, ResumableUploadResult var2) {
            this.val$listener.onSuccess(this.val$uploadFilePath, this.val$objectKey);
         }
      }).waitUntilFinished();
   }

   public void initOssConfig(Context var1, String var2, String var3, String var4, String var5) {
      StringBuilder var6 = new StringBuilder();
      var6.append("http://");
      var6.append(var2);
      var2 = var6.toString();
      OSSStsTokenCredentialProvider var8 = new OSSStsTokenCredentialProvider(var3, var4, var5);
      ClientConfiguration var7 = new ClientConfiguration();
      var7.setConnectionTimeout(15000);
      var7.setSocketTimeout(15000);
      var7.setMaxConcurrentRequest(8);
      var7.setMaxErrorRetry(2);
      this.oss = new OSSClient(var1, var2, var8, var7);
   }

   public void upLoadFile(String var1, String var2, String var3, onResultListener var4) {
      PutObjectRequest var5 = new PutObjectRequest(var1, var2, var3);
      var5.setProgressCallback(new OSSProgressCallback<PutObjectRequest>(this, var4) {
         final AliyunOssUploadHelper this$0;
         final onResultListener val$listener;

         {
            this.this$0 = var1;
            this.val$listener = var2;
         }

         public void onProgress(PutObjectRequest var1, long var2, long var4) {
            int var6 = (int)((double)var2 / (double)var4 * 100.0);
            onResultListener var8 = this.val$listener;
            StringBuilder var7 = new StringBuilder();
            var7.append(var6);
            var7.append("");
            var8.onprogress(var7.toString());
         }
      });
      this.oss.asyncPutObject(var5, new OSSCompletedCallback<PutObjectRequest, PutObjectResult>(this, var4, var3, var2) {
         final AliyunOssUploadHelper this$0;
         final onResultListener val$listener;
         final String val$objectKey;
         final String val$uploadFilePath;

         {
            this.this$0 = var1;
            this.val$listener = var2;
            this.val$uploadFilePath = var3;
            this.val$objectKey = var4;
         }

         public void onFailure(PutObjectRequest var1, ClientException var2, ServiceException var3) {
            if (this.val$listener != null) {
               String var4 = "";
               if (var2 != null) {
                  StringBuilder var5 = new StringBuilder();
                  var5.append("");
                  var5.append(var2.getMessage());
                  var5.append(":");
                  var4 = var5.toString();
               }

               String var6 = var4;
               if (var3 != null) {
                  StringBuilder var7 = new StringBuilder();
                  var7.append(var4);
                  var7.append(var3.getErrorCode());
                  var6 = var7.toString();
               }

               this.val$listener.onFail(this.val$uploadFilePath, var6);
            }

         }

         public void onSuccess(PutObjectRequest var1, PutObjectResult var2) {
            this.val$listener.onSuccess(this.val$uploadFilePath, this.val$objectKey);
         }
      });
   }

   public void upLoadFileEbookIpeiyin(String var1, String var2, String var3, String var4, onResultListener var5) {
      SimpleDateFormat var6 = new SimpleDateFormat("yyyyMMddHHmmss");
      var6.setTimeZone(TimeZone.getTimeZone(TPSKV.INSTANCE.getTimeZone()));
      StringBuilder var7 = new StringBuilder();
      var7.append(var2);
      var7.append("/oral/");
      var7.append(var4);
      var7.append("/");
      var7.append(var6.format(new Date()));
      var7.append("_eBook.mp3");
      this.upLoadFile(var1, var7.toString(), var3, var5);
   }

   public void upLoadFileEbookText(String var1, String var2, String var3, String var4, onResultListener var5) {
      SimpleDateFormat var7 = new SimpleDateFormat("yyyyMMddHHmmss");
      StringBuilder var6 = new StringBuilder();
      var6.append(var2);
      var6.append("/oral/");
      var6.append(var4);
      var6.append("/");
      var6.append(var7.format(new Date()));
      var6.append("_eBook.txt");
      this.upLoadFile(var1, var6.toString(), var3, var5);
   }

   public void upLoadFileItsMp3(String var1, String var2, String var3, String var4, onResultListener var5) {
      new SimpleDateFormat("yyyyMMddHHmmss");
      StringBuilder var6 = new StringBuilder();
      var6.append("recording/");
      var6.append(var2);
      var6.append("/");
      var6.append(var4);
      this.upLoadFile(var1, var6.toString(), var3, var5);
   }

   public void upLoadFileLetterMP3(String var1, String var2, String var3, onResultListener var4) {
      this.upLoadFile(var1, var2, var3, var4);
   }

   public void upLoadFileSpokenIpeiyin(String var1, String var2, String var3, String var4, onResultListener var5) {
      SimpleDateFormat var7 = new SimpleDateFormat("yyyyMMddHHmmss");
      var7.setTimeZone(TimeZone.getTimeZone(TPSKV.INSTANCE.getTimeZone()));
      StringBuilder var6 = new StringBuilder();
      var6.append(var2);
      var6.append("/oral/");
      var6.append(var4);
      var6.append("/");
      var6.append(var7.format(new Date()));
      var6.append("_final.acc");
      this.upLoadFile(var1, var6.toString(), var3, var5);
   }

   private static class AliyunOssHelperHolder {
      private static AliyunOssUploadHelper instance = new AliyunOssUploadHelper();
   }

   public interface onResultListener {
      void onFail(String var1, String var2);

      void onSuccess(String var1, String var2);

      void onprogress(String var1);
   }
}
