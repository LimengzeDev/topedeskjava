package com.tpln.upload;

import android.content.Context;
import com.tpln.upload.oss.AliyunOssUploadHelper;
import com.tpln.upload.s3.AWSUploadHelperKt;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u00ad\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u000528\u0010\u0006\u001a4\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00010\u000728\u0010\r\u001a4\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00010\u00072!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00010\u0010¨\u0006\u0012"},
   d2 = {"customUpload", "", "context", "Landroid/content/Context;", "uploadBean", "Lcom/tpln/upload/UploadBean;", "onUploadSuccess", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "localPath", "key", "onUploadFail", "e", "onProgress", "Lkotlin/Function1;", "progress", "upload_release"},
   k = 2,
   mv = {1, 5, 1},
   xi = 48
)
public final class CustomUploadManagerKt {
   public static final void customUpload(Context var0, UploadBean var1, Function2<? super String, ? super String, Unit> var2, Function2<? super String, ? super String, Unit> var3, Function1<? super String, Unit> var4) {
      Intrinsics.checkNotNullParameter(var0, "context");
      Intrinsics.checkNotNullParameter(var1, "uploadBean");
      Intrinsics.checkNotNullParameter(var2, "onUploadSuccess");
      Intrinsics.checkNotNullParameter(var3, "onUploadFail");
      Intrinsics.checkNotNullParameter(var4, "onProgress");
      if (var1.getUploadChannelType() == 0) {
         if (var1.getAwsUploadType() == 0) {
            String var7 = var1.getAwsObjectKey();
            if (var7 != null) {
               File var6 = var1.getAwsFile();
               if (var6 != null) {
                  String var5 = var1.getAwsRegionName();
                  if (var5 != null) {
                     String var8 = var1.getAwsBucketName();
                     if (var8 != null) {
                        AWSUploadHelperKt.uploadFile(var8, var5, var1.getAwsAccessKey(), var1.getAwsSecretKey(), var6, var7, var2, var3);
                     }
                  }
               }
            }
         }
      } else if (var1.getUploadChannelType() == 1) {
         AliyunOssUploadHelper.getInstance().initOssConfig(var0, var1.getAliEndpoint(), var1.getAliAccessKeyId(), var1.getAliAccessKeySecret(), var1.getAliSecurityToken());
         AliyunOssUploadHelper.getInstance().upLoadFile(var1.getAliBucketName(), var1.getAliObjectKey(), var1.getAliUploadFilePath(), (AliyunOssUploadHelper.onResultListener)(new AliyunOssUploadHelper.onResultListener(var2, var3, var4) {
            final Function1<String, Unit> $onProgress;
            final Function2<String, String, Unit> $onUploadFail;
            final Function2<String, String, Unit> $onUploadSuccess;

            {
               this.$onUploadSuccess = var1;
               this.$onUploadFail = var2;
               this.$onProgress = var3;
            }

            public void onFail(String var1, String var2) {
               if (var2 != null) {
                  this.$onUploadFail.invoke(var1, var2);
               }

            }

            public void onSuccess(String var1, String var2) {
               if (var2 != null) {
                  this.$onUploadSuccess.invoke(var1, var2);
               }

            }

            public void onprogress(String var1) {
               if (var1 != null) {
                  this.$onProgress.invoke(var1);
               }

            }
         }));
      }

   }
}
