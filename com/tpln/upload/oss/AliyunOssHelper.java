package com.tpln.upload.oss;

import android.app.Application;
import android.util.Log;
import com.alibaba.sdk.android.oss.ClientConfiguration;
import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.OSS;
import com.alibaba.sdk.android.oss.OSSClient;
import com.alibaba.sdk.android.oss.ServiceException;
import com.alibaba.sdk.android.oss.callback.OSSCompletedCallback;
import com.alibaba.sdk.android.oss.callback.OSSProgressCallback;
import com.alibaba.sdk.android.oss.common.auth.OSSCustomSignerCredentialProvider;
import com.alibaba.sdk.android.oss.common.utils.BinaryUtil;
import com.alibaba.sdk.android.oss.common.utils.OSSUtils;
import com.alibaba.sdk.android.oss.model.ObjectMetadata;
import com.alibaba.sdk.android.oss.model.PutObjectRequest;
import com.alibaba.sdk.android.oss.model.PutObjectResult;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class AliyunOssHelper {
   private Application application;
   private final OSS oss;

   private AliyunOssHelper() {
      OSSCustomSignerCredentialProvider var1 = new OSSCustomSignerCredentialProvider(this) {
         final AliyunOssHelper this$0;

         {
            this.this$0 = var1;
         }

         public String signContent(String var1) {
            return OSSUtils.sign("LTAI4FcDpvF6pB9WQPXYpT5s", "VCKSo1jQ6UoIiCoBewJFQeJo7wPW2J", var1);
         }
      };
      ClientConfiguration var2 = new ClientConfiguration();
      var2.setConnectionTimeout(15000);
      var2.setSocketTimeout(15000);
      var2.setMaxConcurrentRequest(5);
      var2.setMaxErrorRetry(2);
      this.oss = new OSSClient(this.getApplicationByReflect(), "http://oss-cn-beijing.aliyuncs.com", var1);
   }

   // $FF: synthetic method
   AliyunOssHelper(Object var1) {
      this();
   }

   private Application getApplicationByReflect() {
      Application var1 = this.application;
      if (var1 != null) {
         return var1;
      } else {
         NoSuchMethodException var24;
         label72: {
            IllegalAccessException var23;
            label73: {
               InvocationTargetException var22;
               label74: {
                  ClassNotFoundException var10000;
                  label52: {
                     Object var16;
                     boolean var10001;
                     try {
                        Class var15 = Class.forName("android.app.ActivityThread");
                        Object var2 = var15.getMethod("currentActivityThread").invoke((Object)null);
                        var16 = var15.getMethod("getApplication").invoke(var2);
                     } catch (NoSuchMethodException var11) {
                        var24 = var11;
                        var10001 = false;
                        break label72;
                     } catch (IllegalAccessException var12) {
                        var23 = var12;
                        var10001 = false;
                        break label73;
                     } catch (InvocationTargetException var13) {
                        var22 = var13;
                        var10001 = false;
                        break label74;
                     } catch (ClassNotFoundException var14) {
                        var10000 = var14;
                        var10001 = false;
                        break label52;
                     }

                     if (var16 != null) {
                        try {
                           this.application = (Application)var16;
                           return (Application)var16;
                        } catch (NoSuchMethodException var3) {
                           var24 = var3;
                           var10001 = false;
                           break label72;
                        } catch (IllegalAccessException var4) {
                           var23 = var4;
                           var10001 = false;
                           break label73;
                        } catch (InvocationTargetException var5) {
                           var22 = var5;
                           var10001 = false;
                           break label74;
                        } catch (ClassNotFoundException var6) {
                           var10000 = var6;
                           var10001 = false;
                        }
                     } else {
                        try {
                           NullPointerException var21 = new NullPointerException("u should init first");
                           throw var21;
                        } catch (NoSuchMethodException var7) {
                           var24 = var7;
                           var10001 = false;
                           break label72;
                        } catch (IllegalAccessException var8) {
                           var23 = var8;
                           var10001 = false;
                           break label73;
                        } catch (InvocationTargetException var9) {
                           var22 = var9;
                           var10001 = false;
                           break label74;
                        } catch (ClassNotFoundException var10) {
                           var10000 = var10;
                           var10001 = false;
                        }
                     }
                  }

                  ClassNotFoundException var17 = var10000;
                  var17.printStackTrace();
                  throw new NullPointerException("u should init first");
               }

               InvocationTargetException var18 = var22;
               var18.printStackTrace();
               throw new NullPointerException("u should init first");
            }

            IllegalAccessException var19 = var23;
            var19.printStackTrace();
            throw new NullPointerException("u should init first");
         }

         NoSuchMethodException var20 = var24;
         var20.printStackTrace();
         throw new NullPointerException("u should init first");
      }
   }

   public static AliyunOssHelper getInstance() {
      return AliyunOssHelper.AliyunOssHelperHolder.instance;
   }

   public void upLoadFileDefault(String var1, String var2, String var3, onResultListener var4) {
      this.upLoadFileDefault("application/octet-stream", var1, var2, var3, var4);
   }

   public void upLoadFileDefault(String var1, String var2, String var3, String var4, onResultListener var5) {
      PutObjectRequest var6 = new PutObjectRequest(var2, var3, var4);
      var6.setProgressCallback(new OSSProgressCallback<PutObjectRequest>(this, var5) {
         final AliyunOssHelper this$0;
         final onResultListener val$listener;

         {
            this.this$0 = var1;
            this.val$listener = var2;
         }

         public void onProgress(PutObjectRequest var1, long var2, long var4) {
            StringBuilder var6 = new StringBuilder();
            var6.append("currentSize: ");
            var6.append(var2);
            var6.append(" totalSize: ");
            var6.append(var4);
            Log.d("PutObject", var6.toString());
            onResultListener var7 = this.val$listener;
            if (var7 != null) {
               var7.onprogress(var2, var4);
            }

         }
      });
      ObjectMetadata var8 = new ObjectMetadata();
      var8.setContentType(var1);

      try {
         var8.setContentMD5(BinaryUtil.calculateBase64Md5(var4));
      } catch (IOException var7) {
         var7.printStackTrace();
      }

      var6.setMetadata(var8);
      this.oss.asyncPutObject(var6, new OSSCompletedCallback<PutObjectRequest, PutObjectResult>(this, var5, var4, var3) {
         final AliyunOssHelper this$0;
         final onResultListener val$listener;
         final String val$objectName;
         final String val$uploadFilePath;

         {
            this.this$0 = var1;
            this.val$listener = var2;
            this.val$uploadFilePath = var3;
            this.val$objectName = var4;
         }

         public void onFailure(PutObjectRequest var1, ClientException var2, ServiceException var3) {
            if (var2 != null) {
               var2.printStackTrace();
            }

            if (var3 != null) {
               Log.e("ErrorCode", var3.getErrorCode());
               Log.e("RequestId", var3.getRequestId());
               Log.e("HostId", var3.getHostId());
               Log.e("RawMessage", var3.getRawMessage());
            }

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
            Log.d("PutObject", "UploadSuccess");
            Log.d("ETag", var2.getETag());
            Log.d("RequestId", var2.getRequestId());
            onResultListener var3 = this.val$listener;
            if (var3 != null) {
               var3.onSuccess(this.val$uploadFilePath, this.val$objectName);
            }

         }
      });
   }

   public void upLoadFileDefaultImage(String var1, String var2, String var3, onResultListener var4) {
      try {
         StringBuilder var5 = new StringBuilder();
         var5.append(var1);
         var5.append("/oral/");
         var5.append(var3);
         var5.append(".png");
         this.upLoadFileDefault("ieng365-note", var5.toString(), var2, var4);
      } catch (Exception var6) {
         var6.printStackTrace();
      }

   }

   public void upLoadFileDefaultMp3(String var1, String var2, String var3, int var4, onResultListener var5) {
      try {
         SimpleDateFormat var7 = new SimpleDateFormat("yyyy-MM-dd");
         StringBuilder var6 = new StringBuilder();
         var6.append("studentReadRecord/");
         var6.append(var1);
         var6.append("/");
         Date var9 = new Date();
         var6.append(var7.format(var9));
         var6.append("/");
         var6.append(var3);
         var6.append("-");
         var6.append(var4);
         var6.append(".mp3");
         this.upLoadFileDefault("tope365-dict", var6.toString(), var2, var5);
      } catch (Exception var8) {
         var8.printStackTrace();
      }

   }

   public void upLoadFileDefaultSpokenIpeiyin(String var1, String var2, String var3, onResultListener var4) {
      try {
         SimpleDateFormat var5 = new SimpleDateFormat("yyyyMMddHHmmss");
         StringBuilder var6 = new StringBuilder();
         var6.append(var1);
         var6.append("/oral/");
         var6.append(var3);
         var6.append("/");
         Date var8 = new Date();
         var6.append(var5.format(var8));
         var6.append("_final.mp4");
         this.upLoadFileDefault("tope365-raw-video", var6.toString(), var2, var4);
      } catch (Exception var7) {
         var4.onFail(var2, var7.toString());
         var7.printStackTrace();
      }

   }

   public void upLoadFileDefaultSpokenIpeiyinMp3(String var1, String var2, String var3, onResultListener var4) {
      try {
         SimpleDateFormat var5 = new SimpleDateFormat("yyyyMMddHHmmss");
         StringBuilder var6 = new StringBuilder();
         var6.append(var1);
         var6.append("/oral/");
         var6.append(var3);
         var6.append("/");
         Date var8 = new Date();
         var6.append(var5.format(var8));
         var6.append("_final_acc.acc");
         this.upLoadFileDefault("tope365-raw-video", var6.toString(), var2, var4);
      } catch (Exception var7) {
         var4.onFail(var2, var7.toString());
         var7.printStackTrace();
      }

   }

   private static class AliyunOssHelperHolder {
      private static AliyunOssHelper instance = new AliyunOssHelper();
   }

   public interface onResultListener {
      void onFail(String var1, String var2);

      void onSuccess(String var1, String var2);

      void onprogress(long var1, long var3);
   }
}
