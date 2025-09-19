package com.alibaba.sdk.android.oss;

import android.content.Context;
import com.alibaba.sdk.android.oss.callback.OSSCompletedCallback;
import com.alibaba.sdk.android.oss.common.OSSLogToFileUtils;
import com.alibaba.sdk.android.oss.common.auth.OSSCredentialProvider;
import com.alibaba.sdk.android.oss.common.utils.OSSUtils;
import com.alibaba.sdk.android.oss.internal.ExtensionRequestOperation;
import com.alibaba.sdk.android.oss.internal.InternalRequestOperation;
import com.alibaba.sdk.android.oss.internal.OSSAsyncTask;
import com.alibaba.sdk.android.oss.internal.ObjectURLPresigner;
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
import com.alibaba.sdk.android.oss.model.GeneratePresignedUrlRequest;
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
import com.alibaba.sdk.android.oss.model.MultipartUploadRequest;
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
import com.alibaba.sdk.android.oss.model.ResumableUploadRequest;
import com.alibaba.sdk.android.oss.model.ResumableUploadResult;
import com.alibaba.sdk.android.oss.model.TriggerCallbackRequest;
import com.alibaba.sdk.android.oss.model.TriggerCallbackResult;
import com.alibaba.sdk.android.oss.model.UploadPartRequest;
import com.alibaba.sdk.android.oss.model.UploadPartResult;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;

class OSSImpl implements OSS {
   private ClientConfiguration conf;
   private OSSCredentialProvider credentialProvider;
   private URI endpointURI;
   private ExtensionRequestOperation extensionRequestOperation;
   private InternalRequestOperation internalRequestOperation;

   public OSSImpl(Context var1, OSSCredentialProvider var2, ClientConfiguration var3) {
      this.credentialProvider = var2;
      ClientConfiguration var4 = var3;
      if (var3 == null) {
         var4 = ClientConfiguration.getDefaultConf();
      }

      this.conf = var4;
      this.internalRequestOperation = new InternalRequestOperation(var1.getApplicationContext(), var2, this.conf);
      this.extensionRequestOperation = new ExtensionRequestOperation(this.internalRequestOperation);
   }

   public OSSImpl(Context var1, String var2, OSSCredentialProvider var3, ClientConfiguration var4) {
      OSSLogToFileUtils.init(var1.getApplicationContext(), var4);

      String var5;
      boolean var10001;
      try {
         var5 = var2.trim();
      } catch (URISyntaxException var9) {
         var10001 = false;
         throw new IllegalArgumentException("Endpoint must be a string like 'http://oss-cn-****.aliyuncs.com',or your cname like 'http://image.cnamedomain.com'!");
      }

      var2 = var5;

      try {
         if (!var5.startsWith("http")) {
            StringBuilder var10 = new StringBuilder();
            var10.append("http://");
            var10.append(var5);
            var2 = var10.toString();
         }
      } catch (URISyntaxException var8) {
         var10001 = false;
         throw new IllegalArgumentException("Endpoint must be a string like 'http://oss-cn-****.aliyuncs.com',or your cname like 'http://image.cnamedomain.com'!");
      }

      try {
         URI var13 = new URI(var2);
         this.endpointURI = var13;
      } catch (URISyntaxException var7) {
         var10001 = false;
         throw new IllegalArgumentException("Endpoint must be a string like 'http://oss-cn-****.aliyuncs.com',or your cname like 'http://image.cnamedomain.com'!");
      }

      if (var3 != null) {
         Boolean var11 = false;

         label39: {
            Boolean var14;
            try {
               var14 = OSSUtils.isValidateIP(this.endpointURI.getHost());
            } catch (Exception var6) {
               var6.printStackTrace();
               break label39;
            }

            var11 = var14;
         }

         if (this.endpointURI.getScheme().equals("https") && var11) {
            throw new IllegalArgumentException("endpoint should not be format with https://ip.");
         } else {
            this.credentialProvider = var3;
            ClientConfiguration var12 = var4;
            if (var4 == null) {
               var12 = ClientConfiguration.getDefaultConf();
            }

            this.conf = var12;
            this.internalRequestOperation = new InternalRequestOperation(var1.getApplicationContext(), this.endpointURI, var3, this.conf);
            this.extensionRequestOperation = new ExtensionRequestOperation(this.internalRequestOperation);
         }
      } else {
         throw new IllegalArgumentException("CredentialProvider can't be null.");
      }
   }

   public AbortMultipartUploadResult abortMultipartUpload(AbortMultipartUploadRequest var1) throws ClientException, ServiceException {
      return (AbortMultipartUploadResult)this.internalRequestOperation.abortMultipartUpload(var1, (OSSCompletedCallback)null).getResult();
   }

   public void abortResumableUpload(ResumableUploadRequest var1) throws IOException {
      this.extensionRequestOperation.abortResumableUpload(var1);
   }

   public AppendObjectResult appendObject(AppendObjectRequest var1) throws ClientException, ServiceException {
      return this.internalRequestOperation.syncAppendObject(var1);
   }

   public OSSAsyncTask<AbortMultipartUploadResult> asyncAbortMultipartUpload(AbortMultipartUploadRequest var1, OSSCompletedCallback<AbortMultipartUploadRequest, AbortMultipartUploadResult> var2) {
      return this.internalRequestOperation.abortMultipartUpload(var1, var2);
   }

   public OSSAsyncTask<AppendObjectResult> asyncAppendObject(AppendObjectRequest var1, OSSCompletedCallback<AppendObjectRequest, AppendObjectResult> var2) {
      return this.internalRequestOperation.appendObject(var1, var2);
   }

   public OSSAsyncTask<CompleteMultipartUploadResult> asyncCompleteMultipartUpload(CompleteMultipartUploadRequest var1, OSSCompletedCallback<CompleteMultipartUploadRequest, CompleteMultipartUploadResult> var2) {
      return this.internalRequestOperation.completeMultipartUpload(var1, var2);
   }

   public OSSAsyncTask<CopyObjectResult> asyncCopyObject(CopyObjectRequest var1, OSSCompletedCallback<CopyObjectRequest, CopyObjectResult> var2) {
      return this.internalRequestOperation.copyObject(var1, var2);
   }

   public OSSAsyncTask<CreateBucketResult> asyncCreateBucket(CreateBucketRequest var1, OSSCompletedCallback<CreateBucketRequest, CreateBucketResult> var2) {
      return this.internalRequestOperation.createBucket(var1, var2);
   }

   public OSSAsyncTask<DeleteBucketResult> asyncDeleteBucket(DeleteBucketRequest var1, OSSCompletedCallback<DeleteBucketRequest, DeleteBucketResult> var2) {
      return this.internalRequestOperation.deleteBucket(var1, var2);
   }

   public OSSAsyncTask<DeleteBucketLifecycleResult> asyncDeleteBucketLifecycle(DeleteBucketLifecycleRequest var1, OSSCompletedCallback<DeleteBucketLifecycleRequest, DeleteBucketLifecycleResult> var2) {
      return this.internalRequestOperation.deleteBucketLifecycle(var1, var2);
   }

   public OSSAsyncTask<DeleteBucketLoggingResult> asyncDeleteBucketLogging(DeleteBucketLoggingRequest var1, OSSCompletedCallback<DeleteBucketLoggingRequest, DeleteBucketLoggingResult> var2) {
      return this.internalRequestOperation.deleteBucketLogging(var1, var2);
   }

   public OSSAsyncTask<DeleteMultipleObjectResult> asyncDeleteMultipleObject(DeleteMultipleObjectRequest var1, OSSCompletedCallback<DeleteMultipleObjectRequest, DeleteMultipleObjectResult> var2) {
      return this.internalRequestOperation.deleteMultipleObject(var1, var2);
   }

   public OSSAsyncTask<DeleteObjectResult> asyncDeleteObject(DeleteObjectRequest var1, OSSCompletedCallback<DeleteObjectRequest, DeleteObjectResult> var2) {
      return this.internalRequestOperation.deleteObject(var1, var2);
   }

   public OSSAsyncTask<GetBucketACLResult> asyncGetBucketACL(GetBucketACLRequest var1, OSSCompletedCallback<GetBucketACLRequest, GetBucketACLResult> var2) {
      return this.internalRequestOperation.getBucketACL(var1, var2);
   }

   public OSSAsyncTask<GetBucketInfoResult> asyncGetBucketInfo(GetBucketInfoRequest var1, OSSCompletedCallback<GetBucketInfoRequest, GetBucketInfoResult> var2) {
      return this.internalRequestOperation.getBucketInfo(var1, var2);
   }

   public OSSAsyncTask<GetBucketLifecycleResult> asyncGetBucketLifecycle(GetBucketLifecycleRequest var1, OSSCompletedCallback<GetBucketLifecycleRequest, GetBucketLifecycleResult> var2) {
      return this.internalRequestOperation.getBucketLifecycle(var1, var2);
   }

   public OSSAsyncTask<GetBucketLoggingResult> asyncGetBucketLogging(GetBucketLoggingRequest var1, OSSCompletedCallback<GetBucketLoggingRequest, GetBucketLoggingResult> var2) {
      return this.internalRequestOperation.getBucketLogging(var1, var2);
   }

   public OSSAsyncTask<GetBucketRefererResult> asyncGetBucketReferer(GetBucketRefererRequest var1, OSSCompletedCallback<GetBucketRefererRequest, GetBucketRefererResult> var2) {
      return this.internalRequestOperation.getBucketReferer(var1, var2);
   }

   public OSSAsyncTask<GetObjectResult> asyncGetObject(GetObjectRequest var1, OSSCompletedCallback<GetObjectRequest, GetObjectResult> var2) {
      return this.internalRequestOperation.getObject(var1, var2);
   }

   public OSSAsyncTask<GetObjectACLResult> asyncGetObjectACL(GetObjectACLRequest var1, OSSCompletedCallback<GetObjectACLRequest, GetObjectACLResult> var2) {
      return this.internalRequestOperation.getObjectACL(var1, var2);
   }

   public OSSAsyncTask<GetSymlinkResult> asyncGetSymlink(GetSymlinkRequest var1, OSSCompletedCallback<GetSymlinkRequest, GetSymlinkResult> var2) {
      return this.internalRequestOperation.getSymlink(var1, var2);
   }

   public OSSAsyncTask<HeadObjectResult> asyncHeadObject(HeadObjectRequest var1, OSSCompletedCallback<HeadObjectRequest, HeadObjectResult> var2) {
      return this.internalRequestOperation.headObject(var1, var2);
   }

   public OSSAsyncTask<ImagePersistResult> asyncImagePersist(ImagePersistRequest var1, OSSCompletedCallback<ImagePersistRequest, ImagePersistResult> var2) {
      return this.internalRequestOperation.imageActionPersist(var1, var2);
   }

   public OSSAsyncTask<InitiateMultipartUploadResult> asyncInitMultipartUpload(InitiateMultipartUploadRequest var1, OSSCompletedCallback<InitiateMultipartUploadRequest, InitiateMultipartUploadResult> var2) {
      return this.internalRequestOperation.initMultipartUpload(var1, var2);
   }

   public OSSAsyncTask<ListBucketsResult> asyncListBuckets(ListBucketsRequest var1, OSSCompletedCallback<ListBucketsRequest, ListBucketsResult> var2) {
      return this.internalRequestOperation.listBuckets(var1, var2);
   }

   public OSSAsyncTask<ListMultipartUploadsResult> asyncListMultipartUploads(ListMultipartUploadsRequest var1, OSSCompletedCallback<ListMultipartUploadsRequest, ListMultipartUploadsResult> var2) {
      return this.internalRequestOperation.listMultipartUploads(var1, var2);
   }

   public OSSAsyncTask<ListObjectsResult> asyncListObjects(ListObjectsRequest var1, OSSCompletedCallback<ListObjectsRequest, ListObjectsResult> var2) {
      return this.internalRequestOperation.listObjects(var1, var2);
   }

   public OSSAsyncTask<ListPartsResult> asyncListParts(ListPartsRequest var1, OSSCompletedCallback<ListPartsRequest, ListPartsResult> var2) {
      return this.internalRequestOperation.listParts(var1, var2);
   }

   public OSSAsyncTask<CompleteMultipartUploadResult> asyncMultipartUpload(MultipartUploadRequest var1, OSSCompletedCallback<MultipartUploadRequest, CompleteMultipartUploadResult> var2) {
      return this.extensionRequestOperation.multipartUpload(var1, var2);
   }

   public OSSAsyncTask<PutBucketLifecycleResult> asyncPutBucketLifecycle(PutBucketLifecycleRequest var1, OSSCompletedCallback<PutBucketLifecycleRequest, PutBucketLifecycleResult> var2) {
      return this.internalRequestOperation.putBucketLifecycle(var1, var2);
   }

   public OSSAsyncTask<PutBucketLoggingResult> asyncPutBucketLogging(PutBucketLoggingRequest var1, OSSCompletedCallback<PutBucketLoggingRequest, PutBucketLoggingResult> var2) {
      return this.internalRequestOperation.putBucketLogging(var1, var2);
   }

   public OSSAsyncTask<PutBucketRefererResult> asyncPutBucketReferer(PutBucketRefererRequest var1, OSSCompletedCallback<PutBucketRefererRequest, PutBucketRefererResult> var2) {
      return this.internalRequestOperation.putBucketReferer(var1, var2);
   }

   public OSSAsyncTask<PutObjectResult> asyncPutObject(PutObjectRequest var1, OSSCompletedCallback<PutObjectRequest, PutObjectResult> var2) {
      return this.internalRequestOperation.putObject(var1, var2);
   }

   public OSSAsyncTask<PutSymlinkResult> asyncPutSymlink(PutSymlinkRequest var1, OSSCompletedCallback<PutSymlinkRequest, PutSymlinkResult> var2) {
      return this.internalRequestOperation.putSymlink(var1, var2);
   }

   public OSSAsyncTask<RestoreObjectResult> asyncRestoreObject(RestoreObjectRequest var1, OSSCompletedCallback<RestoreObjectRequest, RestoreObjectResult> var2) {
      return this.internalRequestOperation.restoreObject(var1, var2);
   }

   public OSSAsyncTask<ResumableUploadResult> asyncResumableUpload(ResumableUploadRequest var1, OSSCompletedCallback<ResumableUploadRequest, ResumableUploadResult> var2) {
      return this.extensionRequestOperation.resumableUpload(var1, var2);
   }

   public OSSAsyncTask<ResumableUploadResult> asyncSequenceUpload(ResumableUploadRequest var1, OSSCompletedCallback<ResumableUploadRequest, ResumableUploadResult> var2) {
      return this.extensionRequestOperation.sequenceUpload(var1, var2);
   }

   public OSSAsyncTask<TriggerCallbackResult> asyncTriggerCallback(TriggerCallbackRequest var1, OSSCompletedCallback<TriggerCallbackRequest, TriggerCallbackResult> var2) {
      return this.internalRequestOperation.triggerCallback(var1, var2);
   }

   public OSSAsyncTask<UploadPartResult> asyncUploadPart(UploadPartRequest var1, OSSCompletedCallback<UploadPartRequest, UploadPartResult> var2) {
      return this.internalRequestOperation.uploadPart(var1, var2);
   }

   public CompleteMultipartUploadResult completeMultipartUpload(CompleteMultipartUploadRequest var1) throws ClientException, ServiceException {
      return this.internalRequestOperation.syncCompleteMultipartUpload(var1);
   }

   public CopyObjectResult copyObject(CopyObjectRequest var1) throws ClientException, ServiceException {
      return (CopyObjectResult)this.internalRequestOperation.copyObject(var1, (OSSCompletedCallback)null).getResult();
   }

   public CreateBucketResult createBucket(CreateBucketRequest var1) throws ClientException, ServiceException {
      return (CreateBucketResult)this.internalRequestOperation.createBucket(var1, (OSSCompletedCallback)null).getResult();
   }

   public DeleteBucketResult deleteBucket(DeleteBucketRequest var1) throws ClientException, ServiceException {
      return (DeleteBucketResult)this.internalRequestOperation.deleteBucket(var1, (OSSCompletedCallback)null).getResult();
   }

   public DeleteBucketLifecycleResult deleteBucketLifecycle(DeleteBucketLifecycleRequest var1) throws ClientException, ServiceException {
      return (DeleteBucketLifecycleResult)this.internalRequestOperation.deleteBucketLifecycle(var1, (OSSCompletedCallback)null).getResult();
   }

   public DeleteBucketLoggingResult deleteBucketLogging(DeleteBucketLoggingRequest var1) throws ClientException, ServiceException {
      return (DeleteBucketLoggingResult)this.internalRequestOperation.deleteBucketLogging(var1, (OSSCompletedCallback)null).getResult();
   }

   public DeleteMultipleObjectResult deleteMultipleObject(DeleteMultipleObjectRequest var1) throws ClientException, ServiceException {
      return (DeleteMultipleObjectResult)this.internalRequestOperation.deleteMultipleObject(var1, (OSSCompletedCallback)null).getResult();
   }

   public DeleteObjectResult deleteObject(DeleteObjectRequest var1) throws ClientException, ServiceException {
      return (DeleteObjectResult)this.internalRequestOperation.deleteObject(var1, (OSSCompletedCallback)null).getResult();
   }

   public boolean doesObjectExist(String var1, String var2) throws ClientException, ServiceException {
      return this.extensionRequestOperation.doesObjectExist(var1, var2);
   }

   public GetBucketACLResult getBucketACL(GetBucketACLRequest var1) throws ClientException, ServiceException {
      return (GetBucketACLResult)this.internalRequestOperation.getBucketACL(var1, (OSSCompletedCallback)null).getResult();
   }

   public GetBucketInfoResult getBucketInfo(GetBucketInfoRequest var1) throws ClientException, ServiceException {
      return (GetBucketInfoResult)this.internalRequestOperation.getBucketInfo(var1, (OSSCompletedCallback)null).getResult();
   }

   public GetBucketLifecycleResult getBucketLifecycle(GetBucketLifecycleRequest var1) throws ClientException, ServiceException {
      return (GetBucketLifecycleResult)this.internalRequestOperation.getBucketLifecycle(var1, (OSSCompletedCallback)null).getResult();
   }

   public GetBucketLoggingResult getBucketLogging(GetBucketLoggingRequest var1) throws ClientException, ServiceException {
      return (GetBucketLoggingResult)this.internalRequestOperation.getBucketLogging(var1, (OSSCompletedCallback)null).getResult();
   }

   public GetBucketRefererResult getBucketReferer(GetBucketRefererRequest var1) throws ClientException, ServiceException {
      return (GetBucketRefererResult)this.internalRequestOperation.getBucketReferer(var1, (OSSCompletedCallback)null).getResult();
   }

   public GetObjectResult getObject(GetObjectRequest var1) throws ClientException, ServiceException {
      return (GetObjectResult)this.internalRequestOperation.getObject(var1, (OSSCompletedCallback)null).getResult();
   }

   public GetObjectACLResult getObjectACL(GetObjectACLRequest var1) throws ClientException, ServiceException {
      return (GetObjectACLResult)this.internalRequestOperation.getObjectACL(var1, (OSSCompletedCallback)null).getResult();
   }

   public GetSymlinkResult getSymlink(GetSymlinkRequest var1) throws ClientException, ServiceException {
      return this.internalRequestOperation.syncGetSymlink(var1);
   }

   public HeadObjectResult headObject(HeadObjectRequest var1) throws ClientException, ServiceException {
      return (HeadObjectResult)this.internalRequestOperation.headObject(var1, (OSSCompletedCallback)null).getResult();
   }

   public ImagePersistResult imagePersist(ImagePersistRequest var1) throws ClientException, ServiceException {
      return (ImagePersistResult)this.internalRequestOperation.imageActionPersist(var1, (OSSCompletedCallback)null).getResult();
   }

   public InitiateMultipartUploadResult initMultipartUpload(InitiateMultipartUploadRequest var1) throws ClientException, ServiceException {
      return (InitiateMultipartUploadResult)this.internalRequestOperation.initMultipartUpload(var1, (OSSCompletedCallback)null).getResult();
   }

   public ListBucketsResult listBuckets(ListBucketsRequest var1) throws ClientException, ServiceException {
      return (ListBucketsResult)this.internalRequestOperation.listBuckets(var1, (OSSCompletedCallback)null).getResult();
   }

   public ListMultipartUploadsResult listMultipartUploads(ListMultipartUploadsRequest var1) throws ClientException, ServiceException {
      return (ListMultipartUploadsResult)this.internalRequestOperation.listMultipartUploads(var1, (OSSCompletedCallback)null).getResult();
   }

   public ListObjectsResult listObjects(ListObjectsRequest var1) throws ClientException, ServiceException {
      return (ListObjectsResult)this.internalRequestOperation.listObjects(var1, (OSSCompletedCallback)null).getResult();
   }

   public ListPartsResult listParts(ListPartsRequest var1) throws ClientException, ServiceException {
      return (ListPartsResult)this.internalRequestOperation.listParts(var1, (OSSCompletedCallback)null).getResult();
   }

   public CompleteMultipartUploadResult multipartUpload(MultipartUploadRequest var1) throws ClientException, ServiceException {
      return (CompleteMultipartUploadResult)this.extensionRequestOperation.multipartUpload(var1, (OSSCompletedCallback)null).getResult();
   }

   public String presignConstrainedObjectURL(GeneratePresignedUrlRequest var1) throws ClientException {
      return (new ObjectURLPresigner(this.endpointURI, this.credentialProvider, this.conf)).presignConstrainedURL(var1);
   }

   public String presignConstrainedObjectURL(String var1, String var2, long var3) throws ClientException {
      return (new ObjectURLPresigner(this.endpointURI, this.credentialProvider, this.conf)).presignConstrainedURL(var1, var2, var3);
   }

   public String presignPublicObjectURL(String var1, String var2) {
      return (new ObjectURLPresigner(this.endpointURI, this.credentialProvider, this.conf)).presignPublicURL(var1, var2);
   }

   public PutBucketLifecycleResult putBucketLifecycle(PutBucketLifecycleRequest var1) throws ClientException, ServiceException {
      return (PutBucketLifecycleResult)this.internalRequestOperation.putBucketLifecycle(var1, (OSSCompletedCallback)null).getResult();
   }

   public PutBucketLoggingResult putBucketLogging(PutBucketLoggingRequest var1) throws ClientException, ServiceException {
      return (PutBucketLoggingResult)this.internalRequestOperation.putBucketLogging(var1, (OSSCompletedCallback)null).getResult();
   }

   public PutBucketRefererResult putBucketReferer(PutBucketRefererRequest var1) throws ClientException, ServiceException {
      return (PutBucketRefererResult)this.internalRequestOperation.putBucketReferer(var1, (OSSCompletedCallback)null).getResult();
   }

   public PutObjectResult putObject(PutObjectRequest var1) throws ClientException, ServiceException {
      return this.internalRequestOperation.syncPutObject(var1);
   }

   public PutSymlinkResult putSymlink(PutSymlinkRequest var1) throws ClientException, ServiceException {
      return this.internalRequestOperation.syncPutSymlink(var1);
   }

   public RestoreObjectResult restoreObject(RestoreObjectRequest var1) throws ClientException, ServiceException {
      return this.internalRequestOperation.syncRestoreObject(var1);
   }

   public ResumableUploadResult resumableUpload(ResumableUploadRequest var1) throws ClientException, ServiceException {
      return (ResumableUploadResult)this.extensionRequestOperation.resumableUpload(var1, (OSSCompletedCallback)null).getResult();
   }

   public ResumableUploadResult sequenceUpload(ResumableUploadRequest var1) throws ClientException, ServiceException {
      return (ResumableUploadResult)this.extensionRequestOperation.sequenceUpload(var1, (OSSCompletedCallback)null).getResult();
   }

   public TriggerCallbackResult triggerCallback(TriggerCallbackRequest var1) throws ClientException, ServiceException {
      return this.internalRequestOperation.asyncTriggerCallback(var1);
   }

   public void updateCredentialProvider(OSSCredentialProvider var1) {
      this.credentialProvider = var1;
      this.internalRequestOperation.setCredentialProvider(var1);
   }

   public UploadPartResult uploadPart(UploadPartRequest var1) throws ClientException, ServiceException {
      return this.internalRequestOperation.syncUploadPart(var1);
   }
}
