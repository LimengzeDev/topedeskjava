package com.alibaba.sdk.android.oss.internal;

import android.content.Context;
import android.os.Build.VERSION;
import android.text.TextUtils;
import com.alibaba.sdk.android.oss.ClientConfiguration;
import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.ServiceException;
import com.alibaba.sdk.android.oss.callback.OSSCompletedCallback;
import com.alibaba.sdk.android.oss.common.HttpMethod;
import com.alibaba.sdk.android.oss.common.OSSLog;
import com.alibaba.sdk.android.oss.common.auth.OSSCredentialProvider;
import com.alibaba.sdk.android.oss.common.utils.BinaryUtil;
import com.alibaba.sdk.android.oss.common.utils.CRC64;
import com.alibaba.sdk.android.oss.common.utils.DateUtil;
import com.alibaba.sdk.android.oss.common.utils.HttpUtil;
import com.alibaba.sdk.android.oss.common.utils.OSSUtils;
import com.alibaba.sdk.android.oss.common.utils.VersionInfoUtils;
import com.alibaba.sdk.android.oss.exception.InconsistentException;
import com.alibaba.sdk.android.oss.model.AbortMultipartUploadRequest;
import com.alibaba.sdk.android.oss.model.AbortMultipartUploadResult;
import com.alibaba.sdk.android.oss.model.AppendObjectRequest;
import com.alibaba.sdk.android.oss.model.AppendObjectResult;
import com.alibaba.sdk.android.oss.model.CompleteMultipartUploadRequest;
import com.alibaba.sdk.android.oss.model.CompleteMultipartUploadResult;
import com.alibaba.sdk.android.oss.model.CopyObjectRequest;
import com.alibaba.sdk.android.oss.model.CopyObjectResult;
import com.alibaba.sdk.android.oss.model.CreateBucketRequest;
import com.alibaba.sdk.android.oss.model.CreateBucketResult;
import com.alibaba.sdk.android.oss.model.DeleteBucketLifecycleRequest;
import com.alibaba.sdk.android.oss.model.DeleteBucketLifecycleResult;
import com.alibaba.sdk.android.oss.model.DeleteBucketLoggingRequest;
import com.alibaba.sdk.android.oss.model.DeleteBucketLoggingResult;
import com.alibaba.sdk.android.oss.model.DeleteBucketRequest;
import com.alibaba.sdk.android.oss.model.DeleteBucketResult;
import com.alibaba.sdk.android.oss.model.DeleteMultipleObjectRequest;
import com.alibaba.sdk.android.oss.model.DeleteMultipleObjectResult;
import com.alibaba.sdk.android.oss.model.DeleteObjectRequest;
import com.alibaba.sdk.android.oss.model.DeleteObjectResult;
import com.alibaba.sdk.android.oss.model.GetBucketACLRequest;
import com.alibaba.sdk.android.oss.model.GetBucketACLResult;
import com.alibaba.sdk.android.oss.model.GetBucketInfoRequest;
import com.alibaba.sdk.android.oss.model.GetBucketInfoResult;
import com.alibaba.sdk.android.oss.model.GetBucketLifecycleRequest;
import com.alibaba.sdk.android.oss.model.GetBucketLifecycleResult;
import com.alibaba.sdk.android.oss.model.GetBucketLoggingRequest;
import com.alibaba.sdk.android.oss.model.GetBucketLoggingResult;
import com.alibaba.sdk.android.oss.model.GetBucketRefererRequest;
import com.alibaba.sdk.android.oss.model.GetBucketRefererResult;
import com.alibaba.sdk.android.oss.model.GetObjectACLRequest;
import com.alibaba.sdk.android.oss.model.GetObjectACLResult;
import com.alibaba.sdk.android.oss.model.GetObjectRequest;
import com.alibaba.sdk.android.oss.model.GetObjectResult;
import com.alibaba.sdk.android.oss.model.GetSymlinkRequest;
import com.alibaba.sdk.android.oss.model.GetSymlinkResult;
import com.alibaba.sdk.android.oss.model.HeadObjectRequest;
import com.alibaba.sdk.android.oss.model.HeadObjectResult;
import com.alibaba.sdk.android.oss.model.ImagePersistRequest;
import com.alibaba.sdk.android.oss.model.ImagePersistResult;
import com.alibaba.sdk.android.oss.model.InitiateMultipartUploadRequest;
import com.alibaba.sdk.android.oss.model.InitiateMultipartUploadResult;
import com.alibaba.sdk.android.oss.model.ListBucketsRequest;
import com.alibaba.sdk.android.oss.model.ListBucketsResult;
import com.alibaba.sdk.android.oss.model.ListMultipartUploadsRequest;
import com.alibaba.sdk.android.oss.model.ListMultipartUploadsResult;
import com.alibaba.sdk.android.oss.model.ListObjectsRequest;
import com.alibaba.sdk.android.oss.model.ListObjectsResult;
import com.alibaba.sdk.android.oss.model.ListPartsRequest;
import com.alibaba.sdk.android.oss.model.ListPartsResult;
import com.alibaba.sdk.android.oss.model.OSSRequest;
import com.alibaba.sdk.android.oss.model.OSSResult;
import com.alibaba.sdk.android.oss.model.PartETag;
import com.alibaba.sdk.android.oss.model.PutBucketLifecycleRequest;
import com.alibaba.sdk.android.oss.model.PutBucketLifecycleResult;
import com.alibaba.sdk.android.oss.model.PutBucketLoggingRequest;
import com.alibaba.sdk.android.oss.model.PutBucketLoggingResult;
import com.alibaba.sdk.android.oss.model.PutBucketRefererRequest;
import com.alibaba.sdk.android.oss.model.PutBucketRefererResult;
import com.alibaba.sdk.android.oss.model.PutObjectRequest;
import com.alibaba.sdk.android.oss.model.PutObjectResult;
import com.alibaba.sdk.android.oss.model.PutSymlinkRequest;
import com.alibaba.sdk.android.oss.model.PutSymlinkResult;
import com.alibaba.sdk.android.oss.model.RestoreObjectRequest;
import com.alibaba.sdk.android.oss.model.RestoreObjectResult;
import com.alibaba.sdk.android.oss.model.TriggerCallbackRequest;
import com.alibaba.sdk.android.oss.model.TriggerCallbackResult;
import com.alibaba.sdk.android.oss.model.UploadPartRequest;
import com.alibaba.sdk.android.oss.model.UploadPartResult;
import com.alibaba.sdk.android.oss.network.ExecutionContext;
import com.alibaba.sdk.android.oss.network.OSSRequestTask;
import java.io.UnsupportedEncodingException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URI;
import java.net.Proxy.Type;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;
import okhttp3.Cache;
import okhttp3.Dispatcher;
import okhttp3.OkHttpClient;

public class InternalRequestOperation {
   private static final int LIST_PART_MAX_RETURNS = 1000;
   private static final int MAX_PART_NUMBER = 10000;
   private static ExecutorService executorService = Executors.newFixedThreadPool(5, new ThreadFactory() {
      public Thread newThread(Runnable var1) {
         return new Thread(var1, "oss-android-api-thread");
      }
   });
   private Context applicationContext;
   private ClientConfiguration conf;
   private OSSCredentialProvider credentialProvider;
   private volatile URI endpoint;
   private OkHttpClient innerClient;
   private int maxRetryCount = 2;
   private URI service;

   public InternalRequestOperation(Context var1, OSSCredentialProvider var2, ClientConfiguration var3) {
      try {
         URI var4 = new URI("http://oss.aliyuncs.com");
         this.service = var4;
         var4 = new URI("http://127.0.0.1");
         this.endpoint = var4;
      } catch (Exception var5) {
         throw new IllegalArgumentException("Endpoint must be a string like 'http://oss-cn-****.aliyuncs.com',or your cname like 'http://image.cnamedomain.com'!");
      }

      this.applicationContext = var1;
      this.credentialProvider = var2;
      this.conf = var3;
      OkHttpClient.Builder var6 = (new OkHttpClient.Builder()).followRedirects(false).followSslRedirects(false).retryOnConnectionFailure(false).cache((Cache)null).hostnameVerifier(new HostnameVerifier(this) {
         final InternalRequestOperation this$0;

         {
            this.this$0 = var1;
         }

         public boolean verify(String var1, SSLSession var2) {
            return HttpsURLConnection.getDefaultHostnameVerifier().verify(this.this$0.service.getHost(), var2);
         }
      });
      if (var3 != null) {
         Dispatcher var7 = new Dispatcher();
         var7.setMaxRequests(var3.getMaxConcurrentRequest());
         var6.connectTimeout((long)var3.getConnectionTimeout(), TimeUnit.MILLISECONDS).readTimeout((long)var3.getSocketTimeout(), TimeUnit.MILLISECONDS).writeTimeout((long)var3.getSocketTimeout(), TimeUnit.MILLISECONDS).dispatcher(var7);
         if (var3.getProxyHost() != null && var3.getProxyPort() != 0) {
            var6.proxy(new Proxy(Type.HTTP, new InetSocketAddress(var3.getProxyHost(), var3.getProxyPort())));
         }

         this.maxRetryCount = var3.getMaxErrorRetry();
      }

      this.innerClient = var6.build();
   }

   public InternalRequestOperation(Context var1, URI var2, OSSCredentialProvider var3, ClientConfiguration var4) {
      this.applicationContext = var1;
      this.endpoint = var2;
      this.credentialProvider = var3;
      this.conf = var4;
      OkHttpClient.Builder var5 = (new OkHttpClient.Builder()).followRedirects(false).followSslRedirects(false).retryOnConnectionFailure(false).cache((Cache)null).hostnameVerifier(new HostnameVerifier(this, var2) {
         final InternalRequestOperation this$0;
         final URI val$endpoint;

         {
            this.this$0 = var1;
            this.val$endpoint = var2;
         }

         public boolean verify(String var1, SSLSession var2) {
            return HttpsURLConnection.getDefaultHostnameVerifier().verify(this.val$endpoint.getHost(), var2);
         }
      });
      if (var4 != null) {
         Dispatcher var6 = new Dispatcher();
         var6.setMaxRequests(var4.getMaxConcurrentRequest());
         var5.connectTimeout((long)var4.getConnectionTimeout(), TimeUnit.MILLISECONDS).readTimeout((long)var4.getSocketTimeout(), TimeUnit.MILLISECONDS).writeTimeout((long)var4.getSocketTimeout(), TimeUnit.MILLISECONDS).dispatcher(var6);
         if (var4.getProxyHost() != null && var4.getProxyPort() != 0) {
            var5.proxy(new Proxy(Type.HTTP, new InetSocketAddress(var4.getProxyHost(), var4.getProxyPort())));
         }

         this.maxRetryCount = var4.getMaxErrorRetry();
      }

      this.innerClient = var5.build();
   }

   private long calcObjectCRCFromParts(List<PartETag> var1) {
      Iterator var5 = var1.iterator();

      long var2;
      PartETag var4;
      for(var2 = 0L; var5.hasNext(); var2 = CRC64.combine(var2, var4.getCRC64(), var4.getPartSize())) {
         var4 = (PartETag)var5.next();
         if (var4.getCRC64() == 0L || var4.getPartSize() <= 0L) {
            return 0L;
         }
      }

      return var2;
   }

   private void canonicalizeRequestMessage(RequestMessage var1, OSSRequest var2) {
      Map var5 = var1.getHeaders();
      if (var5.get("Date") == null) {
         var5.put("Date", DateUtil.currentFixedSkewedTimeInRFC822Format());
      }

      if ((var1.getMethod() == HttpMethod.POST || var1.getMethod() == HttpMethod.PUT) && OSSUtils.isEmptyString((String)var5.get("Content-Type"))) {
         var5.put("Content-Type", OSSUtils.determineContentType((String)null, var1.getUploadFilePath(), var1.getObjectKey()));
      }

      var1.setHttpDnsEnable(this.checkIfHttpDnsAvailable(this.conf.isHttpDnsEnable()));
      var1.setCredentialProvider(this.credentialProvider);
      var1.getHeaders().put("User-Agent", VersionInfoUtils.getUserAgent(this.conf.getCustomUserMark()));
      boolean var4 = var1.getHeaders().containsKey("Range");
      boolean var3 = false;
      if (var4 || var1.getParameters().containsKey("x-oss-process")) {
         var1.setCheckCRC64(false);
      }

      var1.setIsInCustomCnameExcludeList(OSSUtils.isInCustomCnameExcludeList(this.endpoint.getHost(), this.conf.getCustomCnameExcludeList()));
      if (var2.getCRC64() != OSSRequest.CRC64Config.NULL) {
         if (var2.getCRC64() == OSSRequest.CRC64Config.YES) {
            var3 = true;
         }
      } else {
         var3 = this.conf.isCheckCRC64();
      }

      var1.setCheckCRC64(var3);
      OSSRequest.CRC64Config var6;
      if (var3) {
         var6 = OSSRequest.CRC64Config.YES;
      } else {
         var6 = OSSRequest.CRC64Config.NO;
      }

      var2.setCRC64(var6);
   }

   private <Request extends OSSRequest, Result extends OSSResult> void checkCRC64(Request var1, Result var2) throws ClientException {
      if (var1.getCRC64() == OSSRequest.CRC64Config.YES) {
         try {
            OSSUtils.checkChecksum(var2.getClientCRC(), var2.getServerCRC(), var2.getRequestId());
         } catch (InconsistentException var3) {
            throw new ClientException(var3.getMessage(), var3);
         }
      }

   }

   private <Request extends OSSRequest, Result extends OSSResult> void checkCRC64(Request param1, Result param2, OSSCompletedCallback<Request, Result> param3) {
      // $FF: Couldn't be decompiled
   }

   private boolean checkIfHttpDnsAvailable(boolean var1) {
      boolean var2 = false;
      if (var1) {
         if (this.applicationContext == null) {
            return false;
         } else {
            if (VERSION.SDK_INT >= 14) {
               var2 = true;
            }

            String var3;
            if (var2) {
               var3 = System.getProperty("http.proxyHost");
            } else {
               var3 = android.net.Proxy.getHost(this.applicationContext);
            }

            String var4 = this.conf.getProxyHost();
            if (!TextUtils.isEmpty(var4)) {
               var3 = var4;
            }

            return TextUtils.isEmpty(var3);
         }
      } else {
         return false;
      }
   }

   public OSSAsyncTask<AbortMultipartUploadResult> abortMultipartUpload(AbortMultipartUploadRequest var1, OSSCompletedCallback<AbortMultipartUploadRequest, AbortMultipartUploadResult> var2) {
      RequestMessage var3 = new RequestMessage();
      var3.setIsAuthorizationRequired(var1.isAuthorizationRequired());
      var3.setEndpoint(this.endpoint);
      var3.setMethod(HttpMethod.DELETE);
      var3.setBucketName(var1.getBucketName());
      var3.setObjectKey(var1.getObjectKey());
      var3.getParameters().put("uploadId", var1.getUploadId());
      this.canonicalizeRequestMessage(var3, var1);
      ExecutionContext var4 = new ExecutionContext(this.getInnerClient(), var1, this.applicationContext);
      if (var2 != null) {
         var4.setCompletedCallback(var2);
      }

      OSSRequestTask var5 = new OSSRequestTask(var3, new ResponseParsers.AbortMultipartUploadResponseParser(), var4, this.maxRetryCount);
      return OSSAsyncTask.wrapRequestTask(executorService.submit(var5), var4);
   }

   public OSSAsyncTask<AppendObjectResult> appendObject(AppendObjectRequest var1, OSSCompletedCallback<AppendObjectRequest, AppendObjectResult> var2) {
      RequestMessage var4 = new RequestMessage();
      var4.setIsAuthorizationRequired(var1.isAuthorizationRequired());
      var4.setEndpoint(this.endpoint);
      var4.setMethod(HttpMethod.POST);
      var4.setBucketName(var1.getBucketName());
      var4.setObjectKey(var1.getObjectKey());
      if (var1.getUploadData() != null) {
         var4.setUploadData(var1.getUploadData());
      }

      if (var1.getUploadFilePath() != null) {
         var4.setUploadFilePath(var1.getUploadFilePath());
      }

      var4.getParameters().put("append", "");
      var4.getParameters().put("position", String.valueOf(var1.getPosition()));
      OSSUtils.populateRequestMetadata(var4.getHeaders(), var1.getMetadata());
      this.canonicalizeRequestMessage(var4, var1);
      ExecutionContext var3 = new ExecutionContext(this.getInnerClient(), var1, this.applicationContext);
      if (var2 != null) {
         var3.setCompletedCallback(new OSSCompletedCallback<AppendObjectRequest, AppendObjectResult>(this, var2) {
            final InternalRequestOperation this$0;
            final OSSCompletedCallback val$completedCallback;

            {
               this.this$0 = var1;
               this.val$completedCallback = var2;
            }

            public void onFailure(AppendObjectRequest var1, ClientException var2, ServiceException var3) {
               this.val$completedCallback.onFailure(var1, var2, var3);
            }

            public void onSuccess(AppendObjectRequest var1, AppendObjectResult var2) {
               boolean var3;
               if (var1.getCRC64() == OSSRequest.CRC64Config.YES) {
                  var3 = true;
               } else {
                  var3 = false;
               }

               if (var1.getInitCRC64() != null && var3) {
                  var2.setClientCRC(CRC64.combine(var1.getInitCRC64(), var2.getClientCRC(), var2.getNextPosition() - var1.getPosition()));
               }

               this.this$0.checkCRC64(var1, var2, this.val$completedCallback);
            }
         });
      }

      var3.setProgressCallback(var1.getProgressCallback());
      OSSRequestTask var5 = new OSSRequestTask(var4, new ResponseParsers.AppendObjectResponseParser(), var3, this.maxRetryCount);
      return OSSAsyncTask.wrapRequestTask(executorService.submit(var5), var3);
   }

   public TriggerCallbackResult asyncTriggerCallback(TriggerCallbackRequest var1) throws ClientException, ServiceException {
      return (TriggerCallbackResult)this.triggerCallback(var1, (OSSCompletedCallback)null).getResult();
   }

   public OSSAsyncTask<CompleteMultipartUploadResult> completeMultipartUpload(CompleteMultipartUploadRequest var1, OSSCompletedCallback<CompleteMultipartUploadRequest, CompleteMultipartUploadResult> var2) {
      RequestMessage var3 = new RequestMessage();
      var3.setIsAuthorizationRequired(var1.isAuthorizationRequired());
      var3.setEndpoint(this.endpoint);
      var3.setMethod(HttpMethod.POST);
      var3.setBucketName(var1.getBucketName());
      var3.setObjectKey(var1.getObjectKey());
      var3.setStringBody(OSSUtils.buildXMLFromPartEtagList(var1.getPartETags()));
      var3.getParameters().put("uploadId", var1.getUploadId());
      if (var1.getCallbackParam() != null) {
         var3.getHeaders().put("x-oss-callback", OSSUtils.populateMapToBase64JsonString(var1.getCallbackParam()));
      }

      if (var1.getCallbackVars() != null) {
         var3.getHeaders().put("x-oss-callback-var", OSSUtils.populateMapToBase64JsonString(var1.getCallbackVars()));
      }

      OSSUtils.populateRequestMetadata(var3.getHeaders(), var1.getMetadata());
      this.canonicalizeRequestMessage(var3, var1);
      ExecutionContext var4 = new ExecutionContext(this.getInnerClient(), var1, this.applicationContext);
      if (var2 != null) {
         var4.setCompletedCallback(new OSSCompletedCallback<CompleteMultipartUploadRequest, CompleteMultipartUploadResult>(this, var2) {
            final InternalRequestOperation this$0;
            final OSSCompletedCallback val$completedCallback;

            {
               this.this$0 = var1;
               this.val$completedCallback = var2;
            }

            public void onFailure(CompleteMultipartUploadRequest var1, ClientException var2, ServiceException var3) {
               this.val$completedCallback.onFailure(var1, var2, var3);
            }

            public void onSuccess(CompleteMultipartUploadRequest var1, CompleteMultipartUploadResult var2) {
               if (var2.getServerCRC() != null) {
                  var2.setClientCRC(this.this$0.calcObjectCRCFromParts(var1.getPartETags()));
               }

               this.this$0.checkCRC64(var1, var2, this.val$completedCallback);
            }
         });
      }

      OSSRequestTask var5 = new OSSRequestTask(var3, new ResponseParsers.CompleteMultipartUploadResponseParser(), var4, this.maxRetryCount);
      return OSSAsyncTask.wrapRequestTask(executorService.submit(var5), var4);
   }

   public OSSAsyncTask<CopyObjectResult> copyObject(CopyObjectRequest var1, OSSCompletedCallback<CopyObjectRequest, CopyObjectResult> var2) {
      RequestMessage var3 = new RequestMessage();
      var3.setIsAuthorizationRequired(var1.isAuthorizationRequired());
      var3.setEndpoint(this.endpoint);
      var3.setMethod(HttpMethod.PUT);
      var3.setBucketName(var1.getDestinationBucketName());
      var3.setObjectKey(var1.getDestinationKey());
      OSSUtils.populateCopyObjectHeaders(var1, var3.getHeaders());
      this.canonicalizeRequestMessage(var3, var1);
      ExecutionContext var4 = new ExecutionContext(this.getInnerClient(), var1, this.applicationContext);
      if (var2 != null) {
         var4.setCompletedCallback(var2);
      }

      OSSRequestTask var5 = new OSSRequestTask(var3, new ResponseParsers.CopyObjectResponseParser(), var4, this.maxRetryCount);
      return OSSAsyncTask.wrapRequestTask(executorService.submit(var5), var4);
   }

   public OSSAsyncTask<CreateBucketResult> createBucket(CreateBucketRequest var1, OSSCompletedCallback<CreateBucketRequest, CreateBucketResult> var2) {
      RequestMessage var3 = new RequestMessage();
      var3.setIsAuthorizationRequired(var1.isAuthorizationRequired());
      var3.setEndpoint(this.endpoint);
      var3.setMethod(HttpMethod.PUT);
      var3.setBucketName(var1.getBucketName());
      if (var1.getBucketACL() != null) {
         var3.getHeaders().put("x-oss-acl", var1.getBucketACL().toString());
      }

      try {
         HashMap var4 = new HashMap();
         if (var1.getLocationConstraint() != null) {
            var4.put("LocationConstraint", var1.getLocationConstraint());
         }

         var4.put("StorageClass", var1.getBucketStorageClass().toString());
         var3.createBucketRequestBodyMarshall(var4);
      } catch (UnsupportedEncodingException var5) {
         var5.printStackTrace();
         return null;
      }

      this.canonicalizeRequestMessage(var3, var1);
      ExecutionContext var6 = new ExecutionContext(this.getInnerClient(), var1, this.applicationContext);
      if (var2 != null) {
         var6.setCompletedCallback(var2);
      }

      OSSRequestTask var7 = new OSSRequestTask(var3, new ResponseParsers.CreateBucketResponseParser(), var6, this.maxRetryCount);
      return OSSAsyncTask.wrapRequestTask(executorService.submit(var7), var6);
   }

   public OSSAsyncTask<DeleteBucketResult> deleteBucket(DeleteBucketRequest var1, OSSCompletedCallback<DeleteBucketRequest, DeleteBucketResult> var2) {
      RequestMessage var3 = new RequestMessage();
      var3.setIsAuthorizationRequired(var1.isAuthorizationRequired());
      var3.setEndpoint(this.endpoint);
      var3.setMethod(HttpMethod.DELETE);
      var3.setBucketName(var1.getBucketName());
      this.canonicalizeRequestMessage(var3, var1);
      ExecutionContext var4 = new ExecutionContext(this.getInnerClient(), var1, this.applicationContext);
      if (var2 != null) {
         var4.setCompletedCallback(var2);
      }

      OSSRequestTask var5 = new OSSRequestTask(var3, new ResponseParsers.DeleteBucketResponseParser(), var4, this.maxRetryCount);
      return OSSAsyncTask.wrapRequestTask(executorService.submit(var5), var4);
   }

   public OSSAsyncTask<DeleteBucketLifecycleResult> deleteBucketLifecycle(DeleteBucketLifecycleRequest var1, OSSCompletedCallback<DeleteBucketLifecycleRequest, DeleteBucketLifecycleResult> var2) {
      RequestMessage var3 = new RequestMessage();
      LinkedHashMap var4 = new LinkedHashMap();
      var4.put("lifecycle", "");
      var3.setIsAuthorizationRequired(var1.isAuthorizationRequired());
      var3.setEndpoint(this.endpoint);
      var3.setMethod(HttpMethod.DELETE);
      var3.setBucketName(var1.getBucketName());
      var3.setParameters(var4);
      this.canonicalizeRequestMessage(var3, var1);
      ExecutionContext var5 = new ExecutionContext(this.getInnerClient(), var1, this.applicationContext);
      if (var2 != null) {
         var5.setCompletedCallback(var2);
      }

      OSSRequestTask var6 = new OSSRequestTask(var3, new ResponseParsers.DeleteBucketLifecycleResponseParser(), var5, this.maxRetryCount);
      return OSSAsyncTask.wrapRequestTask(executorService.submit(var6), var5);
   }

   public OSSAsyncTask<DeleteBucketLoggingResult> deleteBucketLogging(DeleteBucketLoggingRequest var1, OSSCompletedCallback<DeleteBucketLoggingRequest, DeleteBucketLoggingResult> var2) {
      RequestMessage var3 = new RequestMessage();
      LinkedHashMap var4 = new LinkedHashMap();
      var4.put("logging", "");
      var3.setIsAuthorizationRequired(var1.isAuthorizationRequired());
      var3.setEndpoint(this.endpoint);
      var3.setMethod(HttpMethod.DELETE);
      var3.setBucketName(var1.getBucketName());
      var3.setParameters(var4);
      this.canonicalizeRequestMessage(var3, var1);
      ExecutionContext var5 = new ExecutionContext(this.getInnerClient(), var1, this.applicationContext);
      if (var2 != null) {
         var5.setCompletedCallback(var2);
      }

      OSSRequestTask var6 = new OSSRequestTask(var3, new ResponseParsers.DeleteBucketLoggingResponseParser(), var5, this.maxRetryCount);
      return OSSAsyncTask.wrapRequestTask(executorService.submit(var6), var5);
   }

   public OSSAsyncTask<DeleteMultipleObjectResult> deleteMultipleObject(DeleteMultipleObjectRequest var1, OSSCompletedCallback<DeleteMultipleObjectRequest, DeleteMultipleObjectResult> var2) {
      RequestMessage var3 = new RequestMessage();
      LinkedHashMap var4 = new LinkedHashMap();
      var4.put("delete", "");
      var3.setIsAuthorizationRequired(var1.isAuthorizationRequired());
      var3.setEndpoint(this.endpoint);
      var3.setMethod(HttpMethod.POST);
      var3.setBucketName(var1.getBucketName());
      var3.setParameters(var4);

      label29: {
         UnsupportedEncodingException var10000;
         label33: {
            byte[] var10;
            boolean var10001;
            try {
               var10 = var3.deleteMultipleObjectRequestBodyMarshall(var1.getObjectKeys(), var1.getQuiet());
            } catch (UnsupportedEncodingException var6) {
               var10000 = var6;
               var10001 = false;
               break label33;
            }

            if (var10 == null) {
               break label29;
            }

            try {
               if (var10.length > 0) {
                  var3.getHeaders().put("Content-MD5", BinaryUtil.calculateBase64Md5(var10));
                  var3.getHeaders().put("Content-Length", String.valueOf(var10.length));
               }
               break label29;
            } catch (UnsupportedEncodingException var5) {
               var10000 = var5;
               var10001 = false;
            }
         }

         UnsupportedEncodingException var7 = var10000;
         var7.printStackTrace();
         return null;
      }

      this.canonicalizeRequestMessage(var3, var1);
      ExecutionContext var8 = new ExecutionContext(this.getInnerClient(), var1, this.applicationContext);
      if (var2 != null) {
         var8.setCompletedCallback(var2);
      }

      OSSRequestTask var9 = new OSSRequestTask(var3, new ResponseParsers.DeleteMultipleObjectResponseParser(), var8, this.maxRetryCount);
      return OSSAsyncTask.wrapRequestTask(executorService.submit(var9), var8);
   }

   public OSSAsyncTask<DeleteObjectResult> deleteObject(DeleteObjectRequest var1, OSSCompletedCallback<DeleteObjectRequest, DeleteObjectResult> var2) {
      RequestMessage var3 = new RequestMessage();
      var3.setIsAuthorizationRequired(var1.isAuthorizationRequired());
      var3.setEndpoint(this.endpoint);
      var3.setMethod(HttpMethod.DELETE);
      var3.setBucketName(var1.getBucketName());
      var3.setObjectKey(var1.getObjectKey());
      this.canonicalizeRequestMessage(var3, var1);
      ExecutionContext var4 = new ExecutionContext(this.getInnerClient(), var1, this.applicationContext);
      if (var2 != null) {
         var4.setCompletedCallback(var2);
      }

      OSSRequestTask var5 = new OSSRequestTask(var3, new ResponseParsers.DeleteObjectResponseParser(), var4, this.maxRetryCount);
      return OSSAsyncTask.wrapRequestTask(executorService.submit(var5), var4);
   }

   public Context getApplicationContext() {
      return this.applicationContext;
   }

   public OSSAsyncTask<GetBucketACLResult> getBucketACL(GetBucketACLRequest var1, OSSCompletedCallback<GetBucketACLRequest, GetBucketACLResult> var2) {
      RequestMessage var3 = new RequestMessage();
      LinkedHashMap var4 = new LinkedHashMap();
      var4.put("acl", "");
      var3.setIsAuthorizationRequired(var1.isAuthorizationRequired());
      var3.setEndpoint(this.endpoint);
      var3.setMethod(HttpMethod.GET);
      var3.setBucketName(var1.getBucketName());
      var3.setParameters(var4);
      this.canonicalizeRequestMessage(var3, var1);
      ExecutionContext var5 = new ExecutionContext(this.getInnerClient(), var1, this.applicationContext);
      if (var2 != null) {
         var5.setCompletedCallback(var2);
      }

      OSSRequestTask var6 = new OSSRequestTask(var3, new ResponseParsers.GetBucketACLResponseParser(), var5, this.maxRetryCount);
      return OSSAsyncTask.wrapRequestTask(executorService.submit(var6), var5);
   }

   public OSSAsyncTask<GetBucketInfoResult> getBucketInfo(GetBucketInfoRequest var1, OSSCompletedCallback<GetBucketInfoRequest, GetBucketInfoResult> var2) {
      RequestMessage var3 = new RequestMessage();
      LinkedHashMap var4 = new LinkedHashMap();
      var4.put("bucketInfo", "");
      var3.setIsAuthorizationRequired(var1.isAuthorizationRequired());
      var3.setEndpoint(this.endpoint);
      var3.setMethod(HttpMethod.GET);
      var3.setBucketName(var1.getBucketName());
      var3.setParameters(var4);
      this.canonicalizeRequestMessage(var3, var1);
      ExecutionContext var5 = new ExecutionContext(this.getInnerClient(), var1, this.applicationContext);
      if (var2 != null) {
         var5.setCompletedCallback(var2);
      }

      OSSRequestTask var6 = new OSSRequestTask(var3, new ResponseParsers.GetBucketInfoResponseParser(), var5, this.maxRetryCount);
      return OSSAsyncTask.wrapRequestTask(executorService.submit(var6), var5);
   }

   public OSSAsyncTask<GetBucketLifecycleResult> getBucketLifecycle(GetBucketLifecycleRequest var1, OSSCompletedCallback<GetBucketLifecycleRequest, GetBucketLifecycleResult> var2) {
      RequestMessage var3 = new RequestMessage();
      LinkedHashMap var4 = new LinkedHashMap();
      var4.put("lifecycle", "");
      var3.setIsAuthorizationRequired(var1.isAuthorizationRequired());
      var3.setEndpoint(this.endpoint);
      var3.setMethod(HttpMethod.GET);
      var3.setBucketName(var1.getBucketName());
      var3.setParameters(var4);
      this.canonicalizeRequestMessage(var3, var1);
      ExecutionContext var5 = new ExecutionContext(this.getInnerClient(), var1, this.applicationContext);
      if (var2 != null) {
         var5.setCompletedCallback(var2);
      }

      OSSRequestTask var6 = new OSSRequestTask(var3, new ResponseParsers.GetBucketLifecycleResponseParser(), var5, this.maxRetryCount);
      return OSSAsyncTask.wrapRequestTask(executorService.submit(var6), var5);
   }

   public OSSAsyncTask<GetBucketLoggingResult> getBucketLogging(GetBucketLoggingRequest var1, OSSCompletedCallback<GetBucketLoggingRequest, GetBucketLoggingResult> var2) {
      RequestMessage var3 = new RequestMessage();
      LinkedHashMap var4 = new LinkedHashMap();
      var4.put("logging", "");
      var3.setIsAuthorizationRequired(var1.isAuthorizationRequired());
      var3.setEndpoint(this.endpoint);
      var3.setMethod(HttpMethod.GET);
      var3.setBucketName(var1.getBucketName());
      var3.setParameters(var4);
      this.canonicalizeRequestMessage(var3, var1);
      ExecutionContext var5 = new ExecutionContext(this.getInnerClient(), var1, this.applicationContext);
      if (var2 != null) {
         var5.setCompletedCallback(var2);
      }

      OSSRequestTask var6 = new OSSRequestTask(var3, new ResponseParsers.GetBucketLoggingResponseParser(), var5, this.maxRetryCount);
      return OSSAsyncTask.wrapRequestTask(executorService.submit(var6), var5);
   }

   public OSSAsyncTask<GetBucketRefererResult> getBucketReferer(GetBucketRefererRequest var1, OSSCompletedCallback<GetBucketRefererRequest, GetBucketRefererResult> var2) {
      RequestMessage var3 = new RequestMessage();
      LinkedHashMap var4 = new LinkedHashMap();
      var4.put("referer", "");
      var3.setIsAuthorizationRequired(var1.isAuthorizationRequired());
      var3.setEndpoint(this.endpoint);
      var3.setMethod(HttpMethod.GET);
      var3.setBucketName(var1.getBucketName());
      var3.setParameters(var4);
      this.canonicalizeRequestMessage(var3, var1);
      ExecutionContext var5 = new ExecutionContext(this.getInnerClient(), var1, this.applicationContext);
      if (var2 != null) {
         var5.setCompletedCallback(var2);
      }

      OSSRequestTask var6 = new OSSRequestTask(var3, new ResponseParsers.GetBucketRefererResponseParser(), var5, this.maxRetryCount);
      return OSSAsyncTask.wrapRequestTask(executorService.submit(var6), var5);
   }

   public ClientConfiguration getConf() {
      return this.conf;
   }

   public OkHttpClient getInnerClient() {
      return this.innerClient;
   }

   public OSSAsyncTask<GetObjectResult> getObject(GetObjectRequest var1, OSSCompletedCallback<GetObjectRequest, GetObjectResult> var2) {
      RequestMessage var3 = new RequestMessage();
      var3.setIsAuthorizationRequired(var1.isAuthorizationRequired());
      var3.setEndpoint(this.endpoint);
      var3.setMethod(HttpMethod.GET);
      var3.setBucketName(var1.getBucketName());
      var3.setObjectKey(var1.getObjectKey());
      if (var1.getRange() != null) {
         var3.getHeaders().put("Range", var1.getRange().toString());
      }

      if (var1.getxOssProcess() != null) {
         var3.getParameters().put("x-oss-process", var1.getxOssProcess());
      }

      this.canonicalizeRequestMessage(var3, var1);
      if (var1.getRequestHeaders() != null) {
         Iterator var5 = var1.getRequestHeaders().entrySet().iterator();

         while(var5.hasNext()) {
            Map.Entry var4 = (Map.Entry)var5.next();
            var3.getHeaders().put(var4.getKey(), var4.getValue());
         }
      }

      ExecutionContext var7 = new ExecutionContext(this.getInnerClient(), var1, this.applicationContext);
      if (var2 != null) {
         var7.setCompletedCallback(var2);
      }

      var7.setProgressCallback(var1.getProgressListener());
      OSSRequestTask var6 = new OSSRequestTask(var3, new ResponseParsers.GetObjectResponseParser(), var7, this.maxRetryCount);
      return OSSAsyncTask.wrapRequestTask(executorService.submit(var6), var7);
   }

   public OSSAsyncTask<GetObjectACLResult> getObjectACL(GetObjectACLRequest var1, OSSCompletedCallback<GetObjectACLRequest, GetObjectACLResult> var2) {
      RequestMessage var3 = new RequestMessage();
      LinkedHashMap var4 = new LinkedHashMap();
      var4.put("acl", "");
      var3.setIsAuthorizationRequired(var1.isAuthorizationRequired());
      var3.setEndpoint(this.endpoint);
      var3.setMethod(HttpMethod.GET);
      var3.setParameters(var4);
      var3.setBucketName(var1.getBucketName());
      var3.setObjectKey(var1.getObjectKey());
      this.canonicalizeRequestMessage(var3, var1);
      ExecutionContext var5 = new ExecutionContext(this.getInnerClient(), var1, this.applicationContext);
      if (var2 != null) {
         var5.setCompletedCallback(var2);
      }

      OSSRequestTask var6 = new OSSRequestTask(var3, new ResponseParsers.GetObjectACLResponseParser(), var5, this.maxRetryCount);
      return OSSAsyncTask.wrapRequestTask(executorService.submit(var6), var5);
   }

   public OSSAsyncTask<GetSymlinkResult> getSymlink(GetSymlinkRequest var1, OSSCompletedCallback<GetSymlinkRequest, GetSymlinkResult> var2) {
      RequestMessage var3 = new RequestMessage();
      LinkedHashMap var4 = new LinkedHashMap();
      var4.put("symlink", "");
      var3.setEndpoint(this.endpoint);
      var3.setMethod(HttpMethod.GET);
      var3.setBucketName(var1.getBucketName());
      var3.setObjectKey(var1.getObjectKey());
      var3.setParameters(var4);
      this.canonicalizeRequestMessage(var3, var1);
      ExecutionContext var5 = new ExecutionContext(this.getInnerClient(), var1, this.applicationContext);
      if (var2 != null) {
         var5.setCompletedCallback(var2);
      }

      OSSRequestTask var6 = new OSSRequestTask(var3, new ResponseParsers.GetSymlinkResponseParser(), var5, this.maxRetryCount);
      return OSSAsyncTask.wrapRequestTask(executorService.submit(var6), var5);
   }

   public OSSAsyncTask<HeadObjectResult> headObject(HeadObjectRequest var1, OSSCompletedCallback<HeadObjectRequest, HeadObjectResult> var2) {
      RequestMessage var3 = new RequestMessage();
      var3.setIsAuthorizationRequired(var1.isAuthorizationRequired());
      var3.setEndpoint(this.endpoint);
      var3.setMethod(HttpMethod.HEAD);
      var3.setBucketName(var1.getBucketName());
      var3.setObjectKey(var1.getObjectKey());
      this.canonicalizeRequestMessage(var3, var1);
      ExecutionContext var4 = new ExecutionContext(this.getInnerClient(), var1, this.applicationContext);
      if (var2 != null) {
         var4.setCompletedCallback(var2);
      }

      OSSRequestTask var5 = new OSSRequestTask(var3, new ResponseParsers.HeadObjectResponseParser(), var4, this.maxRetryCount);
      return OSSAsyncTask.wrapRequestTask(executorService.submit(var5), var4);
   }

   public OSSAsyncTask<ImagePersistResult> imageActionPersist(ImagePersistRequest var1, OSSCompletedCallback<ImagePersistRequest, ImagePersistResult> var2) {
      RequestMessage var3 = new RequestMessage();
      LinkedHashMap var4 = new LinkedHashMap();
      var4.put("x-oss-process", "");
      var3.setEndpoint(this.endpoint);
      var3.setMethod(HttpMethod.POST);
      var3.setBucketName(var1.mFromBucket);
      var3.setObjectKey(var1.mFromObjectkey);
      var3.setParameters(var4);
      var3.setStringBody(OSSUtils.buildImagePersistentBody(var1.mToBucketName, var1.mToObjectKey, var1.mAction));
      this.canonicalizeRequestMessage(var3, var1);
      ExecutionContext var5 = new ExecutionContext(this.getInnerClient(), var1, this.applicationContext);
      if (var2 != null) {
         var5.setCompletedCallback(var2);
      }

      OSSRequestTask var6 = new OSSRequestTask(var3, new ResponseParsers.ImagePersistResponseParser(), var5, this.maxRetryCount);
      return OSSAsyncTask.wrapRequestTask(executorService.submit(var6), var5);
   }

   public OSSAsyncTask<InitiateMultipartUploadResult> initMultipartUpload(InitiateMultipartUploadRequest var1, OSSCompletedCallback<InitiateMultipartUploadRequest, InitiateMultipartUploadResult> var2) {
      RequestMessage var3 = new RequestMessage();
      var3.setIsAuthorizationRequired(var1.isAuthorizationRequired());
      var3.setEndpoint(this.endpoint);
      var3.setMethod(HttpMethod.POST);
      var3.setBucketName(var1.getBucketName());
      var3.setObjectKey(var1.getObjectKey());
      var3.getParameters().put("uploads", "");
      if (var1.isSequential) {
         var3.getParameters().put("sequential", "");
      }

      OSSUtils.populateRequestMetadata(var3.getHeaders(), var1.getMetadata());
      this.canonicalizeRequestMessage(var3, var1);
      ExecutionContext var4 = new ExecutionContext(this.getInnerClient(), var1, this.applicationContext);
      if (var2 != null) {
         var4.setCompletedCallback(var2);
      }

      OSSRequestTask var5 = new OSSRequestTask(var3, new ResponseParsers.InitMultipartResponseParser(), var4, this.maxRetryCount);
      return OSSAsyncTask.wrapRequestTask(executorService.submit(var5), var4);
   }

   public OSSAsyncTask<ListBucketsResult> listBuckets(ListBucketsRequest var1, OSSCompletedCallback<ListBucketsRequest, ListBucketsResult> var2) {
      RequestMessage var3 = new RequestMessage();
      var3.setIsAuthorizationRequired(var1.isAuthorizationRequired());
      var3.setMethod(HttpMethod.GET);
      var3.setService(this.service);
      var3.setEndpoint(this.endpoint);
      this.canonicalizeRequestMessage(var3, var1);
      OSSUtils.populateListBucketRequestParameters(var1, var3.getParameters());
      ExecutionContext var4 = new ExecutionContext(this.getInnerClient(), var1, this.applicationContext);
      if (var2 != null) {
         var4.setCompletedCallback(var2);
      }

      OSSRequestTask var5 = new OSSRequestTask(var3, new ResponseParsers.ListBucketResponseParser(), var4, this.maxRetryCount);
      return OSSAsyncTask.wrapRequestTask(executorService.submit(var5), var4);
   }

   public OSSAsyncTask<ListMultipartUploadsResult> listMultipartUploads(ListMultipartUploadsRequest var1, OSSCompletedCallback<ListMultipartUploadsRequest, ListMultipartUploadsResult> var2) {
      RequestMessage var3 = new RequestMessage();
      var3.setIsAuthorizationRequired(var1.isAuthorizationRequired());
      var3.setEndpoint(this.endpoint);
      var3.setMethod(HttpMethod.GET);
      var3.setBucketName(var1.getBucketName());
      var3.getParameters().put("uploads", "");
      OSSUtils.populateListMultipartUploadsRequestParameters(var1, var3.getParameters());
      this.canonicalizeRequestMessage(var3, var1);
      ExecutionContext var4 = new ExecutionContext(this.getInnerClient(), var1, this.applicationContext);
      if (var2 != null) {
         var4.setCompletedCallback(var2);
      }

      OSSRequestTask var5 = new OSSRequestTask(var3, new ResponseParsers.ListMultipartUploadsResponseParser(), var4, this.maxRetryCount);
      return OSSAsyncTask.wrapRequestTask(executorService.submit(var5), var4);
   }

   public OSSAsyncTask<ListObjectsResult> listObjects(ListObjectsRequest var1, OSSCompletedCallback<ListObjectsRequest, ListObjectsResult> var2) {
      RequestMessage var3 = new RequestMessage();
      var3.setIsAuthorizationRequired(var1.isAuthorizationRequired());
      var3.setEndpoint(this.endpoint);
      var3.setMethod(HttpMethod.GET);
      var3.setBucketName(var1.getBucketName());
      this.canonicalizeRequestMessage(var3, var1);
      OSSUtils.populateListObjectsRequestParameters(var1, var3.getParameters());
      ExecutionContext var4 = new ExecutionContext(this.getInnerClient(), var1, this.applicationContext);
      if (var2 != null) {
         var4.setCompletedCallback(var2);
      }

      OSSRequestTask var5 = new OSSRequestTask(var3, new ResponseParsers.ListObjectsResponseParser(), var4, this.maxRetryCount);
      return OSSAsyncTask.wrapRequestTask(executorService.submit(var5), var4);
   }

   public OSSAsyncTask<ListPartsResult> listParts(ListPartsRequest var1, OSSCompletedCallback<ListPartsRequest, ListPartsResult> var2) {
      RequestMessage var3 = new RequestMessage();
      var3.setIsAuthorizationRequired(var1.isAuthorizationRequired());
      var3.setEndpoint(this.endpoint);
      var3.setMethod(HttpMethod.GET);
      var3.setBucketName(var1.getBucketName());
      var3.setObjectKey(var1.getObjectKey());
      var3.getParameters().put("uploadId", var1.getUploadId());
      Integer var4 = var1.getMaxParts();
      if (var4 != null) {
         if (!OSSUtils.checkParamRange((long)var4, 0L, true, 1000L, true)) {
            throw new IllegalArgumentException("MaxPartsOutOfRange: 1000");
         }

         var3.getParameters().put("max-parts", var4.toString());
      }

      var4 = var1.getPartNumberMarker();
      if (var4 != null) {
         if (!OSSUtils.checkParamRange((long)var4, 0L, false, 10000L, true)) {
            throw new IllegalArgumentException("PartNumberMarkerOutOfRange: 10000");
         }

         var3.getParameters().put("part-number-marker", var4.toString());
      }

      this.canonicalizeRequestMessage(var3, var1);
      ExecutionContext var5 = new ExecutionContext(this.getInnerClient(), var1, this.applicationContext);
      if (var2 != null) {
         var5.setCompletedCallback(var2);
      }

      OSSRequestTask var6 = new OSSRequestTask(var3, new ResponseParsers.ListPartsResponseParser(), var5, this.maxRetryCount);
      return OSSAsyncTask.wrapRequestTask(executorService.submit(var6), var5);
   }

   public OSSAsyncTask<PutBucketLifecycleResult> putBucketLifecycle(PutBucketLifecycleRequest var1, OSSCompletedCallback<PutBucketLifecycleRequest, PutBucketLifecycleResult> var2) {
      RequestMessage var3 = new RequestMessage();
      LinkedHashMap var4 = new LinkedHashMap();
      var4.put("lifecycle", "");
      var3.setIsAuthorizationRequired(var1.isAuthorizationRequired());
      var3.setEndpoint(this.endpoint);
      var3.setMethod(HttpMethod.PUT);
      var3.setBucketName(var1.getBucketName());
      var3.setParameters(var4);

      try {
         var3.putBucketLifecycleRequestBodyMarshall(var1.getLifecycleRules());
      } catch (UnsupportedEncodingException var5) {
         var5.printStackTrace();
         return null;
      }

      this.canonicalizeRequestMessage(var3, var1);
      ExecutionContext var6 = new ExecutionContext(this.getInnerClient(), var1, this.applicationContext);
      if (var2 != null) {
         var6.setCompletedCallback(var2);
      }

      OSSRequestTask var7 = new OSSRequestTask(var3, new ResponseParsers.PutBucketLifecycleResponseParser(), var6, this.maxRetryCount);
      return OSSAsyncTask.wrapRequestTask(executorService.submit(var7), var6);
   }

   public OSSAsyncTask<PutBucketLoggingResult> putBucketLogging(PutBucketLoggingRequest var1, OSSCompletedCallback<PutBucketLoggingRequest, PutBucketLoggingResult> var2) {
      RequestMessage var3 = new RequestMessage();
      LinkedHashMap var4 = new LinkedHashMap();
      var4.put("logging", "");
      var3.setIsAuthorizationRequired(var1.isAuthorizationRequired());
      var3.setEndpoint(this.endpoint);
      var3.setMethod(HttpMethod.PUT);
      var3.setBucketName(var1.getBucketName());
      var3.setParameters(var4);

      try {
         var3.putBucketLoggingRequestBodyMarshall(var1.getTargetBucketName(), var1.getTargetPrefix());
      } catch (UnsupportedEncodingException var5) {
         var5.printStackTrace();
         return null;
      }

      this.canonicalizeRequestMessage(var3, var1);
      ExecutionContext var6 = new ExecutionContext(this.getInnerClient(), var1, this.applicationContext);
      if (var2 != null) {
         var6.setCompletedCallback(var2);
      }

      OSSRequestTask var7 = new OSSRequestTask(var3, new ResponseParsers.PutBucketLoggingResponseParser(), var6, this.maxRetryCount);
      return OSSAsyncTask.wrapRequestTask(executorService.submit(var7), var6);
   }

   public OSSAsyncTask<PutBucketRefererResult> putBucketReferer(PutBucketRefererRequest var1, OSSCompletedCallback<PutBucketRefererRequest, PutBucketRefererResult> var2) {
      RequestMessage var3 = new RequestMessage();
      LinkedHashMap var4 = new LinkedHashMap();
      var4.put("referer", "");
      var3.setIsAuthorizationRequired(var1.isAuthorizationRequired());
      var3.setEndpoint(this.endpoint);
      var3.setMethod(HttpMethod.PUT);
      var3.setBucketName(var1.getBucketName());
      var3.setParameters(var4);

      try {
         var3.putBucketRefererRequestBodyMarshall(var1.getReferers(), var1.isAllowEmpty());
      } catch (UnsupportedEncodingException var5) {
         var5.printStackTrace();
         return null;
      }

      this.canonicalizeRequestMessage(var3, var1);
      ExecutionContext var6 = new ExecutionContext(this.getInnerClient(), var1, this.applicationContext);
      if (var2 != null) {
         var6.setCompletedCallback(var2);
      }

      OSSRequestTask var7 = new OSSRequestTask(var3, new ResponseParsers.PutBucketRefererResponseParser(), var6, this.maxRetryCount);
      return OSSAsyncTask.wrapRequestTask(executorService.submit(var7), var6);
   }

   public OSSAsyncTask<PutObjectResult> putObject(PutObjectRequest var1, OSSCompletedCallback<PutObjectRequest, PutObjectResult> var2) {
      OSSLog.logDebug(" Internal putObject Start ");
      RequestMessage var4 = new RequestMessage();
      var4.setIsAuthorizationRequired(var1.isAuthorizationRequired());
      var4.setEndpoint(this.endpoint);
      var4.setMethod(HttpMethod.PUT);
      var4.setBucketName(var1.getBucketName());
      var4.setObjectKey(var1.getObjectKey());
      if (var1.getUploadData() != null) {
         var4.setUploadData(var1.getUploadData());
      }

      if (var1.getUploadFilePath() != null) {
         var4.setUploadFilePath(var1.getUploadFilePath());
      }

      if (var1.getCallbackParam() != null) {
         var4.getHeaders().put("x-oss-callback", OSSUtils.populateMapToBase64JsonString(var1.getCallbackParam()));
      }

      if (var1.getCallbackVars() != null) {
         var4.getHeaders().put("x-oss-callback-var", OSSUtils.populateMapToBase64JsonString(var1.getCallbackVars()));
      }

      OSSLog.logDebug(" populateRequestMetadata ");
      OSSUtils.populateRequestMetadata(var4.getHeaders(), var1.getMetadata());
      OSSLog.logDebug(" canonicalizeRequestMessage ");
      this.canonicalizeRequestMessage(var4, var1);
      OSSLog.logDebug(" ExecutionContext ");
      ExecutionContext var3 = new ExecutionContext(this.getInnerClient(), var1, this.applicationContext);
      if (var2 != null) {
         var3.setCompletedCallback(new OSSCompletedCallback<PutObjectRequest, PutObjectResult>(this, var2) {
            final InternalRequestOperation this$0;
            final OSSCompletedCallback val$completedCallback;

            {
               this.this$0 = var1;
               this.val$completedCallback = var2;
            }

            public void onFailure(PutObjectRequest var1, ClientException var2, ServiceException var3) {
               this.val$completedCallback.onFailure(var1, var2, var3);
            }

            public void onSuccess(PutObjectRequest var1, PutObjectResult var2) {
               this.this$0.checkCRC64(var1, var2, this.val$completedCallback);
            }
         });
      }

      if (var1.getRetryCallback() != null) {
         var3.setRetryCallback(var1.getRetryCallback());
      }

      var3.setProgressCallback(var1.getProgressCallback());
      OSSRequestTask var5 = new OSSRequestTask(var4, new ResponseParsers.PutObjectResponseParser(), var3, this.maxRetryCount);
      OSSLog.logDebug(" call OSSRequestTask ");
      return OSSAsyncTask.wrapRequestTask(executorService.submit(var5), var3);
   }

   public OSSAsyncTask<PutSymlinkResult> putSymlink(PutSymlinkRequest var1, OSSCompletedCallback<PutSymlinkRequest, PutSymlinkResult> var2) {
      RequestMessage var3 = new RequestMessage();
      LinkedHashMap var4 = new LinkedHashMap();
      var4.put("symlink", "");
      var3.setEndpoint(this.endpoint);
      var3.setMethod(HttpMethod.PUT);
      var3.setBucketName(var1.getBucketName());
      var3.setObjectKey(var1.getObjectKey());
      var3.setParameters(var4);
      if (!OSSUtils.isEmptyString(var1.getTargetObjectName())) {
         String var7 = HttpUtil.urlEncode(var1.getTargetObjectName(), "utf-8");
         var3.getHeaders().put("x-oss-symlink-target", var7);
      }

      OSSUtils.populateRequestMetadata(var3.getHeaders(), var1.getMetadata());
      this.canonicalizeRequestMessage(var3, var1);
      ExecutionContext var5 = new ExecutionContext(this.getInnerClient(), var1, this.applicationContext);
      if (var2 != null) {
         var5.setCompletedCallback(var2);
      }

      OSSRequestTask var6 = new OSSRequestTask(var3, new ResponseParsers.PutSymlinkResponseParser(), var5, this.maxRetryCount);
      return OSSAsyncTask.wrapRequestTask(executorService.submit(var6), var5);
   }

   public OSSAsyncTask<RestoreObjectResult> restoreObject(RestoreObjectRequest var1, OSSCompletedCallback<RestoreObjectRequest, RestoreObjectResult> var2) {
      RequestMessage var3 = new RequestMessage();
      LinkedHashMap var4 = new LinkedHashMap();
      var4.put("restore", "");
      var3.setEndpoint(this.endpoint);
      var3.setMethod(HttpMethod.POST);
      var3.setBucketName(var1.getBucketName());
      var3.setObjectKey(var1.getObjectKey());
      var3.setParameters(var4);
      this.canonicalizeRequestMessage(var3, var1);
      ExecutionContext var5 = new ExecutionContext(this.getInnerClient(), var1, this.applicationContext);
      if (var2 != null) {
         var5.setCompletedCallback(var2);
      }

      OSSRequestTask var6 = new OSSRequestTask(var3, new ResponseParsers.RestoreObjectResponseParser(), var5, this.maxRetryCount);
      return OSSAsyncTask.wrapRequestTask(executorService.submit(var6), var5);
   }

   public void setCredentialProvider(OSSCredentialProvider var1) {
      this.credentialProvider = var1;
   }

   public AppendObjectResult syncAppendObject(AppendObjectRequest var1) throws ClientException, ServiceException {
      AppendObjectResult var3 = (AppendObjectResult)this.appendObject(var1, (OSSCompletedCallback)null).getResult();
      boolean var2;
      if (var1.getCRC64() == OSSRequest.CRC64Config.YES) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var1.getInitCRC64() != null && var2) {
         var3.setClientCRC(CRC64.combine(var1.getInitCRC64(), var3.getClientCRC(), var3.getNextPosition() - var1.getPosition()));
      }

      this.checkCRC64(var1, var3);
      return var3;
   }

   public CompleteMultipartUploadResult syncCompleteMultipartUpload(CompleteMultipartUploadRequest var1) throws ClientException, ServiceException {
      CompleteMultipartUploadResult var2 = (CompleteMultipartUploadResult)this.completeMultipartUpload(var1, (OSSCompletedCallback)null).getResult();
      if (var2.getServerCRC() != null) {
         var2.setClientCRC(this.calcObjectCRCFromParts(var1.getPartETags()));
      }

      this.checkCRC64(var1, var2);
      return var2;
   }

   public GetSymlinkResult syncGetSymlink(GetSymlinkRequest var1) throws ClientException, ServiceException {
      return (GetSymlinkResult)this.getSymlink(var1, (OSSCompletedCallback)null).getResult();
   }

   public PutObjectResult syncPutObject(PutObjectRequest var1) throws ClientException, ServiceException {
      PutObjectResult var2 = (PutObjectResult)this.putObject(var1, (OSSCompletedCallback)null).getResult();
      this.checkCRC64(var1, var2);
      return var2;
   }

   public PutSymlinkResult syncPutSymlink(PutSymlinkRequest var1) throws ClientException, ServiceException {
      return (PutSymlinkResult)this.putSymlink(var1, (OSSCompletedCallback)null).getResult();
   }

   public RestoreObjectResult syncRestoreObject(RestoreObjectRequest var1) throws ClientException, ServiceException {
      return (RestoreObjectResult)this.restoreObject(var1, (OSSCompletedCallback)null).getResult();
   }

   public UploadPartResult syncUploadPart(UploadPartRequest var1) throws ClientException, ServiceException {
      UploadPartResult var2 = (UploadPartResult)this.uploadPart(var1, (OSSCompletedCallback)null).getResult();
      this.checkCRC64(var1, var2);
      return var2;
   }

   public OSSAsyncTask<TriggerCallbackResult> triggerCallback(TriggerCallbackRequest var1, OSSCompletedCallback<TriggerCallbackRequest, TriggerCallbackResult> var2) {
      RequestMessage var3 = new RequestMessage();
      LinkedHashMap var4 = new LinkedHashMap();
      var4.put("x-oss-process", "");
      var3.setEndpoint(this.endpoint);
      var3.setMethod(HttpMethod.POST);
      var3.setBucketName(var1.getBucketName());
      var3.setObjectKey(var1.getObjectKey());
      var3.setParameters(var4);
      String var7 = OSSUtils.buildTriggerCallbackBody(var1.getCallbackParam(), var1.getCallbackVars());
      var3.setStringBody(var7);
      var7 = BinaryUtil.calculateBase64Md5(var7.getBytes());
      var3.getHeaders().put("Content-MD5", var7);
      this.canonicalizeRequestMessage(var3, var1);
      ExecutionContext var5 = new ExecutionContext(this.getInnerClient(), var1, this.applicationContext);
      if (var2 != null) {
         var5.setCompletedCallback(var2);
      }

      OSSRequestTask var6 = new OSSRequestTask(var3, new ResponseParsers.TriggerCallbackResponseParser(), var5, this.maxRetryCount);
      return OSSAsyncTask.wrapRequestTask(executorService.submit(var6), var5);
   }

   public OSSAsyncTask<UploadPartResult> uploadPart(UploadPartRequest var1, OSSCompletedCallback<UploadPartRequest, UploadPartResult> var2) {
      RequestMessage var4 = new RequestMessage();
      var4.setIsAuthorizationRequired(var1.isAuthorizationRequired());
      var4.setEndpoint(this.endpoint);
      var4.setMethod(HttpMethod.PUT);
      var4.setBucketName(var1.getBucketName());
      var4.setObjectKey(var1.getObjectKey());
      var4.getParameters().put("uploadId", var1.getUploadId());
      var4.getParameters().put("partNumber", String.valueOf(var1.getPartNumber()));
      var4.setUploadData(var1.getPartContent());
      if (var1.getMd5Digest() != null) {
         var4.getHeaders().put("Content-MD5", var1.getMd5Digest());
      }

      this.canonicalizeRequestMessage(var4, var1);
      ExecutionContext var3 = new ExecutionContext(this.getInnerClient(), var1, this.applicationContext);
      if (var2 != null) {
         var3.setCompletedCallback(new OSSCompletedCallback<UploadPartRequest, UploadPartResult>(this, var2) {
            final InternalRequestOperation this$0;
            final OSSCompletedCallback val$completedCallback;

            {
               this.this$0 = var1;
               this.val$completedCallback = var2;
            }

            public void onFailure(UploadPartRequest var1, ClientException var2, ServiceException var3) {
               this.val$completedCallback.onFailure(var1, var2, var3);
            }

            public void onSuccess(UploadPartRequest var1, UploadPartResult var2) {
               this.this$0.checkCRC64(var1, var2, this.val$completedCallback);
            }
         });
      }

      var3.setProgressCallback(var1.getProgressCallback());
      OSSRequestTask var5 = new OSSRequestTask(var4, new ResponseParsers.UploadPartResponseParser(), var3, this.maxRetryCount);
      return OSSAsyncTask.wrapRequestTask(executorService.submit(var5), var3);
   }
}
