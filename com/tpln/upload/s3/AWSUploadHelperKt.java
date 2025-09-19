package com.tpln.upload.s3;

import com.tpln.upload.s3.auth.AWS4SignerBase;
import com.tpln.upload.s3.auth.AWS4SignerForAuthorizationHeader;
import com.tpln.upload.s3.auth.AWS4SignerForQueryParameterAuth;
import com.tpln.upload.s3.util.BinaryUtils;
import com.tpln.upload.s3.util.HttpUtils;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

@Metadata(
   d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a2\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0006\u001a\u00020\u0001\u001a®\u0001\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0007\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000128\u0010\u000b\u001a4\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\b0\f28\u0010\u0011\u001a4\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\b0\f\u001a®\u0001\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0014\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000128\u0010\u000b\u001a4\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\b0\f28\u0010\u0011\u001a4\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\b0\f¨\u0006\u0015"},
   d2 = {"getFileDownloadUrl", "", "bucketName", "regionName", "awsAccessKey", "awsSecretKey", "fileName", "uploadFile", "", "Ljava/io/File;", "targetFileName", "onSuccess", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "localPath", "key", "onFail", "e", "uploadFileByString", "uploadData", "upload_release"},
   k = 2,
   mv = {1, 5, 1},
   xi = 48
)
public final class AWSUploadHelperKt {
   public static final String getFileDownloadUrl(String var0, String var1, String var2, String var3, String var4) {
      Intrinsics.checkNotNullParameter(var0, "bucketName");
      Intrinsics.checkNotNullParameter(var1, "regionName");
      Intrinsics.checkNotNullParameter(var4, "fileName");

      URL var7;
      try {
         StringBuilder var5 = new StringBuilder();
         var5.append("https://");
         var5.append(var0);
         var5.append(".s3.");
         var5.append(var1);
         var5.append(".amazonaws.com/public/");
         var5.append(var4);
         var7 = new URL(var5.toString());
      } catch (MalformedURLException var6) {
         throw new RuntimeException(Intrinsics.stringPlus("Unable to parse service endpoint: ", var6.getMessage()));
      }

      Map var9 = (Map)(new HashMap());
      var9.put("X-Amz-Expires", Intrinsics.stringPlus("", 604800));
      Map var10 = (Map)(new HashMap());
      var1 = (new AWS4SignerForQueryParameterAuth(var7, "GET", "s3", var1)).computeSignature(var10, var9, "UNSIGNED-PAYLOAD", var2, var3);
      StringBuilder var8 = new StringBuilder();
      var8.append(var7);
      var8.append('?');
      var8.append(var1);
      return var8.toString();
   }

   public static final void uploadFile(String var0, String var1, String var2, String var3, File var4, String var5, Function2<? super String, ? super String, Unit> var6, Function2<? super String, ? super String, Unit> var7) {
      Intrinsics.checkNotNullParameter(var0, "bucketName");
      Intrinsics.checkNotNullParameter(var1, "regionName");
      Intrinsics.checkNotNullParameter(var4, "uploadFile");
      Intrinsics.checkNotNullParameter(var5, "targetFileName");
      Intrinsics.checkNotNullParameter(var6, "onSuccess");
      Intrinsics.checkNotNullParameter(var7, "onFail");
      byte[] var12 = HttpUtils.File2byte(var4);

      URL var13;
      try {
         StringBuilder var8 = new StringBuilder();
         var8.append("https://");
         var8.append(var0);
         var8.append(".s3.");
         var8.append(var1);
         var8.append(".amazonaws.com/public/");
         var8.append(var5);
         var13 = new URL(var8.toString());
      } catch (MalformedURLException var11) {
         throw new RuntimeException(Intrinsics.stringPlus("Unable to parse service endpoint: ", var11.getMessage()));
      }

      String var10 = BinaryUtils.toHex(AWS4SignerBase.hash(var12));
      Map var9 = (Map)(new HashMap());
      Intrinsics.checkNotNullExpressionValue(var10, "contentHashString");
      var9.put("x-amz-content-sha256", var10);
      var9.put("content-length", Intrinsics.stringPlus("", var12.length));
      var9.put("x-amz-storage-class", "REDUCED_REDUNDANCY");
      var10 = (new AWS4SignerForAuthorizationHeader(var13, "PUT", "s3", var1)).computeSignature(var9, (Map)null, var10, var2, var3);
      Intrinsics.checkNotNullExpressionValue(var10, "authorization");
      var9.put("Authorization", var10);
      BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(JobKt.Job$default((Job)null, 1, (Object)null).plus((CoroutineContext)Dispatchers.getMain())), (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var13, var9, var12, var0, var1, var2, var3, var5, var6, var7, (Continuation)null) {
         final String $awsAccessKey;
         final String $awsSecretKey;
         final String $bucketName;
         final URL $endpointUrl;
         final Map<String, String> $headers;
         final Function2<String, String, Unit> $onFail;
         final Function2<String, String, Unit> $onSuccess;
         final String $regionName;
         final String $targetFileName;
         final byte[] $uploadData;
         int label;

         {
            this.$endpointUrl = var1;
            this.$headers = var2;
            this.$uploadData = var3;
            this.$bucketName = var4;
            this.$regionName = var5;
            this.$awsAccessKey = var6;
            this.$awsSecretKey = var7;
            this.$targetFileName = var8;
            this.$onSuccess = var9;
            this.$onFail = var10;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.$endpointUrl, this.$headers, this.$uploadData, this.$bucketName, this.$regionName, this.$awsAccessKey, this.$awsSecretKey, this.$targetFileName, this.$onSuccess, this.$onFail, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
               ResultKt.throwOnFailure(var1);
               String var3 = HttpUtils.invokeHttpRequestByte(this.$endpointUrl, "PUT", this.$headers, this.$uploadData);
               String var4 = AWSUploadHelperKt.getFileDownloadUrl(this.$bucketName, this.$regionName, this.$awsAccessKey, this.$awsSecretKey, this.$targetFileName);
               Intrinsics.checkNotNullExpressionValue(var3, "response");
               boolean var2;
               if (((CharSequence)var3).length() == 0) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               if (var2) {
                  this.$onSuccess.invoke(var4, this.$targetFileName);
               } else {
                  this.$onFail.invoke(var4, var3);
               }

               return Unit.INSTANCE;
            } else {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }
      }), 2, (Object)null);
   }

   public static final void uploadFileByString(String var0, String var1, String var2, String var3, String var4, String var5, Function2<? super String, ? super String, Unit> var6, Function2<? super String, ? super String, Unit> var7) {
      Intrinsics.checkNotNullParameter(var0, "bucketName");
      Intrinsics.checkNotNullParameter(var1, "regionName");
      Intrinsics.checkNotNullParameter(var4, "uploadData");
      Intrinsics.checkNotNullParameter(var5, "targetFileName");
      Intrinsics.checkNotNullParameter(var6, "onSuccess");
      Intrinsics.checkNotNullParameter(var7, "onFail");

      URL var9;
      try {
         StringBuilder var8 = new StringBuilder();
         var8.append("https://");
         var8.append(var0);
         var8.append(".s3.");
         var8.append(var1);
         var8.append(".amazonaws.com/public/");
         var8.append(var5);
         var9 = new URL(var8.toString());
      } catch (MalformedURLException var11) {
         throw new RuntimeException(Intrinsics.stringPlus("Unable to parse service endpoint: ", var11.getMessage()));
      }

      String var10 = BinaryUtils.toHex(AWS4SignerBase.hash(var4));
      Map var12 = (Map)(new HashMap());
      Intrinsics.checkNotNullExpressionValue(var10, "contentHashString");
      var12.put("x-amz-content-sha256", var10);
      var12.put("content-length", Intrinsics.stringPlus("", var4.length()));
      var12.put("x-amz-storage-class", "REDUCED_REDUNDANCY");
      var10 = (new AWS4SignerForAuthorizationHeader(var9, "PUT", "s3", var1)).computeSignature(var12, (Map)null, var10, var2, var3);
      Intrinsics.checkNotNullExpressionValue(var10, "authorization");
      var12.put("Authorization", var10);
      BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(JobKt.Job$default((Job)null, 1, (Object)null).plus((CoroutineContext)Dispatchers.getMain())), (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var9, var12, var4, var0, var1, var2, var3, var5, var6, var7, (Continuation)null) {
         final String $awsAccessKey;
         final String $awsSecretKey;
         final String $bucketName;
         final URL $endpointUrl;
         final Map<String, String> $headers;
         final Function2<String, String, Unit> $onFail;
         final Function2<String, String, Unit> $onSuccess;
         final String $regionName;
         final String $targetFileName;
         final String $uploadData;
         int label;

         {
            this.$endpointUrl = var1;
            this.$headers = var2;
            this.$uploadData = var3;
            this.$bucketName = var4;
            this.$regionName = var5;
            this.$awsAccessKey = var6;
            this.$awsSecretKey = var7;
            this.$targetFileName = var8;
            this.$onSuccess = var9;
            this.$onFail = var10;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.$endpointUrl, this.$headers, this.$uploadData, this.$bucketName, this.$regionName, this.$awsAccessKey, this.$awsSecretKey, this.$targetFileName, this.$onSuccess, this.$onFail, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
               ResultKt.throwOnFailure(var1);
               String var3 = HttpUtils.invokeHttpRequest(this.$endpointUrl, "PUT", this.$headers, this.$uploadData);
               String var4 = AWSUploadHelperKt.getFileDownloadUrl(this.$bucketName, this.$regionName, this.$awsAccessKey, this.$awsSecretKey, this.$targetFileName);
               Intrinsics.checkNotNullExpressionValue(var3, "response");
               boolean var2;
               if (((CharSequence)var3).length() == 0) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               if (var2) {
                  this.$onSuccess.invoke(var4, this.$targetFileName);
               } else {
                  this.$onFail.invoke(var4, var3);
               }

               return Unit.INSTANCE;
            } else {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }
      }), 2, (Object)null);
   }
}
