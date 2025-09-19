package com.alibaba.sdk.android.oss;

import android.content.Context;
import com.alibaba.sdk.android.oss.callback.OSSCompletedCallback;
import com.alibaba.sdk.android.oss.common.auth.OSSCredentialProvider;
import com.alibaba.sdk.android.oss.internal.OSSAsyncTask;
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

public class OSSClient implements OSS {
   private OSS mOss;

   public OSSClient(Context var1, OSSCredentialProvider var2, ClientConfiguration var3) {
      this.mOss = new OSSImpl(var1, var2, var3);
   }

   public OSSClient(Context var1, String var2, OSSCredentialProvider var3) {
      this(var1, var2, var3, (ClientConfiguration)null);
   }

   public OSSClient(Context var1, String var2, OSSCredentialProvider var3, ClientConfiguration var4) {
      this.mOss = new OSSImpl(var1, var2, var3, var4);
   }

   public AbortMultipartUploadResult abortMultipartUpload(AbortMultipartUploadRequest var1) throws ClientException, ServiceException {
      return this.mOss.abortMultipartUpload(var1);
   }

   public void abortResumableUpload(ResumableUploadRequest var1) throws IOException {
      this.mOss.abortResumableUpload(var1);
   }

   public AppendObjectResult appendObject(AppendObjectRequest var1) throws ClientException, ServiceException {
      return this.mOss.appendObject(var1);
   }

   public OSSAsyncTask<AbortMultipartUploadResult> asyncAbortMultipartUpload(AbortMultipartUploadRequest var1, OSSCompletedCallback<AbortMultipartUploadRequest, AbortMultipartUploadResult> var2) {
      return this.mOss.asyncAbortMultipartUpload(var1, var2);
   }

   public OSSAsyncTask<AppendObjectResult> asyncAppendObject(AppendObjectRequest var1, OSSCompletedCallback<AppendObjectRequest, AppendObjectResult> var2) {
      return this.mOss.asyncAppendObject(var1, var2);
   }

   public OSSAsyncTask<CompleteMultipartUploadResult> asyncCompleteMultipartUpload(CompleteMultipartUploadRequest var1, OSSCompletedCallback<CompleteMultipartUploadRequest, CompleteMultipartUploadResult> var2) {
      return this.mOss.asyncCompleteMultipartUpload(var1, var2);
   }

   public OSSAsyncTask<CopyObjectResult> asyncCopyObject(CopyObjectRequest var1, OSSCompletedCallback<CopyObjectRequest, CopyObjectResult> var2) {
      return this.mOss.asyncCopyObject(var1, var2);
   }

   public OSSAsyncTask<CreateBucketResult> asyncCreateBucket(CreateBucketRequest var1, OSSCompletedCallback<CreateBucketRequest, CreateBucketResult> var2) {
      return this.mOss.asyncCreateBucket(var1, var2);
   }

   public OSSAsyncTask<DeleteBucketResult> asyncDeleteBucket(DeleteBucketRequest var1, OSSCompletedCallback<DeleteBucketRequest, DeleteBucketResult> var2) {
      return this.mOss.asyncDeleteBucket(var1, var2);
   }

   public OSSAsyncTask<DeleteBucketLifecycleResult> asyncDeleteBucketLifecycle(DeleteBucketLifecycleRequest var1, OSSCompletedCallback<DeleteBucketLifecycleRequest, DeleteBucketLifecycleResult> var2) {
      return this.mOss.asyncDeleteBucketLifecycle(var1, var2);
   }

   public OSSAsyncTask<DeleteBucketLoggingResult> asyncDeleteBucketLogging(DeleteBucketLoggingRequest var1, OSSCompletedCallback<DeleteBucketLoggingRequest, DeleteBucketLoggingResult> var2) {
      return this.mOss.asyncDeleteBucketLogging(var1, var2);
   }

   public OSSAsyncTask<DeleteMultipleObjectResult> asyncDeleteMultipleObject(DeleteMultipleObjectRequest var1, OSSCompletedCallback<DeleteMultipleObjectRequest, DeleteMultipleObjectResult> var2) {
      return this.mOss.asyncDeleteMultipleObject(var1, var2);
   }

   public OSSAsyncTask<DeleteObjectResult> asyncDeleteObject(DeleteObjectRequest var1, OSSCompletedCallback<DeleteObjectRequest, DeleteObjectResult> var2) {
      return this.mOss.asyncDeleteObject(var1, var2);
   }

   public OSSAsyncTask<GetBucketACLResult> asyncGetBucketACL(GetBucketACLRequest var1, OSSCompletedCallback<GetBucketACLRequest, GetBucketACLResult> var2) {
      return this.mOss.asyncGetBucketACL(var1, var2);
   }

   public OSSAsyncTask<GetBucketInfoResult> asyncGetBucketInfo(GetBucketInfoRequest var1, OSSCompletedCallback<GetBucketInfoRequest, GetBucketInfoResult> var2) {
      return this.mOss.asyncGetBucketInfo(var1, var2);
   }

   public OSSAsyncTask<GetBucketLifecycleResult> asyncGetBucketLifecycle(GetBucketLifecycleRequest var1, OSSCompletedCallback<GetBucketLifecycleRequest, GetBucketLifecycleResult> var2) {
      return this.mOss.asyncGetBucketLifecycle(var1, var2);
   }

   public OSSAsyncTask<GetBucketLoggingResult> asyncGetBucketLogging(GetBucketLoggingRequest var1, OSSCompletedCallback<GetBucketLoggingRequest, GetBucketLoggingResult> var2) {
      return this.mOss.asyncGetBucketLogging(var1, var2);
   }

   public OSSAsyncTask<GetBucketRefererResult> asyncGetBucketReferer(GetBucketRefererRequest var1, OSSCompletedCallback<GetBucketRefererRequest, GetBucketRefererResult> var2) {
      return this.mOss.asyncGetBucketReferer(var1, var2);
   }

   public OSSAsyncTask<GetObjectResult> asyncGetObject(GetObjectRequest var1, OSSCompletedCallback<GetObjectRequest, GetObjectResult> var2) {
      return this.mOss.asyncGetObject(var1, var2);
   }

   public OSSAsyncTask<GetObjectACLResult> asyncGetObjectACL(GetObjectACLRequest var1, OSSCompletedCallback<GetObjectACLRequest, GetObjectACLResult> var2) {
      return this.mOss.asyncGetObjectACL(var1, var2);
   }

   public OSSAsyncTask<GetSymlinkResult> asyncGetSymlink(GetSymlinkRequest var1, OSSCompletedCallback<GetSymlinkRequest, GetSymlinkResult> var2) {
      return this.mOss.asyncGetSymlink(var1, var2);
   }

   public OSSAsyncTask<HeadObjectResult> asyncHeadObject(HeadObjectRequest var1, OSSCompletedCallback<HeadObjectRequest, HeadObjectResult> var2) {
      return this.mOss.asyncHeadObject(var1, var2);
   }

   public OSSAsyncTask<ImagePersistResult> asyncImagePersist(ImagePersistRequest var1, OSSCompletedCallback<ImagePersistRequest, ImagePersistResult> var2) {
      return this.mOss.asyncImagePersist(var1, var2);
   }

   public OSSAsyncTask<InitiateMultipartUploadResult> asyncInitMultipartUpload(InitiateMultipartUploadRequest var1, OSSCompletedCallback<InitiateMultipartUploadRequest, InitiateMultipartUploadResult> var2) {
      return this.mOss.asyncInitMultipartUpload(var1, var2);
   }

   public OSSAsyncTask<ListBucketsResult> asyncListBuckets(ListBucketsRequest var1, OSSCompletedCallback<ListBucketsRequest, ListBucketsResult> var2) {
      return this.mOss.asyncListBuckets(var1, var2);
   }

   public OSSAsyncTask<ListMultipartUploadsResult> asyncListMultipartUploads(ListMultipartUploadsRequest var1, OSSCompletedCallback<ListMultipartUploadsRequest, ListMultipartUploadsResult> var2) {
      return this.mOss.asyncListMultipartUploads(var1, var2);
   }

   public OSSAsyncTask<ListObjectsResult> asyncListObjects(ListObjectsRequest var1, OSSCompletedCallback<ListObjectsRequest, ListObjectsResult> var2) {
      return this.mOss.asyncListObjects(var1, var2);
   }

   public OSSAsyncTask<ListPartsResult> asyncListParts(ListPartsRequest var1, OSSCompletedCallback<ListPartsRequest, ListPartsResult> var2) {
      return this.mOss.asyncListParts(var1, var2);
   }

   public OSSAsyncTask<CompleteMultipartUploadResult> asyncMultipartUpload(MultipartUploadRequest var1, OSSCompletedCallback<MultipartUploadRequest, CompleteMultipartUploadResult> var2) {
      return this.mOss.asyncMultipartUpload(var1, var2);
   }

   public OSSAsyncTask<PutBucketLifecycleResult> asyncPutBucketLifecycle(PutBucketLifecycleRequest var1, OSSCompletedCallback<PutBucketLifecycleRequest, PutBucketLifecycleResult> var2) {
      return this.mOss.asyncPutBucketLifecycle(var1, var2);
   }

   public OSSAsyncTask<PutBucketLoggingResult> asyncPutBucketLogging(PutBucketLoggingRequest var1, OSSCompletedCallback<PutBucketLoggingRequest, PutBucketLoggingResult> var2) {
      return this.mOss.asyncPutBucketLogging(var1, var2);
   }

   public OSSAsyncTask<PutBucketRefererResult> asyncPutBucketReferer(PutBucketRefererRequest var1, OSSCompletedCallback<PutBucketRefererRequest, PutBucketRefererResult> var2) {
      return this.mOss.asyncPutBucketReferer(var1, var2);
   }

   public OSSAsyncTask<PutObjectResult> asyncPutObject(PutObjectRequest var1, OSSCompletedCallback<PutObjectRequest, PutObjectResult> var2) {
      return this.mOss.asyncPutObject(var1, var2);
   }

   public OSSAsyncTask<PutSymlinkResult> asyncPutSymlink(PutSymlinkRequest var1, OSSCompletedCallback<PutSymlinkRequest, PutSymlinkResult> var2) {
      return this.mOss.asyncPutSymlink(var1, var2);
   }

   public OSSAsyncTask<RestoreObjectResult> asyncRestoreObject(RestoreObjectRequest var1, OSSCompletedCallback<RestoreObjectRequest, RestoreObjectResult> var2) {
      return this.mOss.asyncRestoreObject(var1, var2);
   }

   public OSSAsyncTask<ResumableUploadResult> asyncResumableUpload(ResumableUploadRequest var1, OSSCompletedCallback<ResumableUploadRequest, ResumableUploadResult> var2) {
      return this.mOss.asyncResumableUpload(var1, var2);
   }

   public OSSAsyncTask<ResumableUploadResult> asyncSequenceUpload(ResumableUploadRequest var1, OSSCompletedCallback<ResumableUploadRequest, ResumableUploadResult> var2) {
      return this.mOss.asyncSequenceUpload(var1, var2);
   }

   public OSSAsyncTask<TriggerCallbackResult> asyncTriggerCallback(TriggerCallbackRequest var1, OSSCompletedCallback<TriggerCallbackRequest, TriggerCallbackResult> var2) {
      return this.mOss.asyncTriggerCallback(var1, var2);
   }

   public OSSAsyncTask<UploadPartResult> asyncUploadPart(UploadPartRequest var1, OSSCompletedCallback<UploadPartRequest, UploadPartResult> var2) {
      return this.mOss.asyncUploadPart(var1, var2);
   }

   public CompleteMultipartUploadResult completeMultipartUpload(CompleteMultipartUploadRequest var1) throws ClientException, ServiceException {
      return this.mOss.completeMultipartUpload(var1);
   }

   public CopyObjectResult copyObject(CopyObjectRequest var1) throws ClientException, ServiceException {
      return this.mOss.copyObject(var1);
   }

   public CreateBucketResult createBucket(CreateBucketRequest var1) throws ClientException, ServiceException {
      return this.mOss.createBucket(var1);
   }

   public DeleteBucketResult deleteBucket(DeleteBucketRequest var1) throws ClientException, ServiceException {
      return this.mOss.deleteBucket(var1);
   }

   public DeleteBucketLifecycleResult deleteBucketLifecycle(DeleteBucketLifecycleRequest var1) throws ClientException, ServiceException {
      return this.mOss.deleteBucketLifecycle(var1);
   }

   public DeleteBucketLoggingResult deleteBucketLogging(DeleteBucketLoggingRequest var1) throws ClientException, ServiceException {
      return this.mOss.deleteBucketLogging(var1);
   }

   public DeleteMultipleObjectResult deleteMultipleObject(DeleteMultipleObjectRequest var1) throws ClientException, ServiceException {
      return this.mOss.deleteMultipleObject(var1);
   }

   public DeleteObjectResult deleteObject(DeleteObjectRequest var1) throws ClientException, ServiceException {
      return this.mOss.deleteObject(var1);
   }

   public boolean doesObjectExist(String var1, String var2) throws ClientException, ServiceException {
      return this.mOss.doesObjectExist(var1, var2);
   }

   public GetBucketACLResult getBucketACL(GetBucketACLRequest var1) throws ClientException, ServiceException {
      return this.mOss.getBucketACL(var1);
   }

   public GetBucketInfoResult getBucketInfo(GetBucketInfoRequest var1) throws ClientException, ServiceException {
      return this.mOss.getBucketInfo(var1);
   }

   public GetBucketLifecycleResult getBucketLifecycle(GetBucketLifecycleRequest var1) throws ClientException, ServiceException {
      return this.mOss.getBucketLifecycle(var1);
   }

   public GetBucketLoggingResult getBucketLogging(GetBucketLoggingRequest var1) throws ClientException, ServiceException {
      return this.mOss.getBucketLogging(var1);
   }

   public GetBucketRefererResult getBucketReferer(GetBucketRefererRequest var1) throws ClientException, ServiceException {
      return this.mOss.getBucketReferer(var1);
   }

   public GetObjectResult getObject(GetObjectRequest var1) throws ClientException, ServiceException {
      return this.mOss.getObject(var1);
   }

   public GetObjectACLResult getObjectACL(GetObjectACLRequest var1) throws ClientException, ServiceException {
      return this.mOss.getObjectACL(var1);
   }

   public GetSymlinkResult getSymlink(GetSymlinkRequest var1) throws ClientException, ServiceException {
      return this.mOss.getSymlink(var1);
   }

   public HeadObjectResult headObject(HeadObjectRequest var1) throws ClientException, ServiceException {
      return this.mOss.headObject(var1);
   }

   public ImagePersistResult imagePersist(ImagePersistRequest var1) throws ClientException, ServiceException {
      return this.mOss.imagePersist(var1);
   }

   public InitiateMultipartUploadResult initMultipartUpload(InitiateMultipartUploadRequest var1) throws ClientException, ServiceException {
      return this.mOss.initMultipartUpload(var1);
   }

   public ListBucketsResult listBuckets(ListBucketsRequest var1) throws ClientException, ServiceException {
      return this.mOss.listBuckets(var1);
   }

   public ListMultipartUploadsResult listMultipartUploads(ListMultipartUploadsRequest var1) throws ClientException, ServiceException {
      return this.mOss.listMultipartUploads(var1);
   }

   public ListObjectsResult listObjects(ListObjectsRequest var1) throws ClientException, ServiceException {
      return this.mOss.listObjects(var1);
   }

   public ListPartsResult listParts(ListPartsRequest var1) throws ClientException, ServiceException {
      return this.mOss.listParts(var1);
   }

   public CompleteMultipartUploadResult multipartUpload(MultipartUploadRequest var1) throws ClientException, ServiceException {
      return this.mOss.multipartUpload(var1);
   }

   public String presignConstrainedObjectURL(GeneratePresignedUrlRequest var1) throws ClientException {
      return this.mOss.presignConstrainedObjectURL(var1);
   }

   public String presignConstrainedObjectURL(String var1, String var2, long var3) throws ClientException {
      return this.mOss.presignConstrainedObjectURL(var1, var2, var3);
   }

   public String presignPublicObjectURL(String var1, String var2) {
      return this.mOss.presignPublicObjectURL(var1, var2);
   }

   public PutBucketLifecycleResult putBucketLifecycle(PutBucketLifecycleRequest var1) throws ClientException, ServiceException {
      return this.mOss.putBucketLifecycle(var1);
   }

   public PutBucketLoggingResult putBucketLogging(PutBucketLoggingRequest var1) throws ClientException, ServiceException {
      return this.mOss.putBucketLogging(var1);
   }

   public PutBucketRefererResult putBucketReferer(PutBucketRefererRequest var1) throws ClientException, ServiceException {
      return this.mOss.putBucketReferer(var1);
   }

   public PutObjectResult putObject(PutObjectRequest var1) throws ClientException, ServiceException {
      return this.mOss.putObject(var1);
   }

   public PutSymlinkResult putSymlink(PutSymlinkRequest var1) throws ClientException, ServiceException {
      return this.mOss.putSymlink(var1);
   }

   public RestoreObjectResult restoreObject(RestoreObjectRequest var1) throws ClientException, ServiceException {
      return this.mOss.restoreObject(var1);
   }

   public ResumableUploadResult resumableUpload(ResumableUploadRequest var1) throws ClientException, ServiceException {
      return this.mOss.resumableUpload(var1);
   }

   public ResumableUploadResult sequenceUpload(ResumableUploadRequest var1) throws ClientException, ServiceException {
      return this.mOss.sequenceUpload(var1);
   }

   public TriggerCallbackResult triggerCallback(TriggerCallbackRequest var1) throws ClientException, ServiceException {
      return this.mOss.triggerCallback(var1);
   }

   public void updateCredentialProvider(OSSCredentialProvider var1) {
      this.mOss.updateCredentialProvider(var1);
   }

   public UploadPartResult uploadPart(UploadPartRequest var1) throws ClientException, ServiceException {
      return this.mOss.uploadPart(var1);
   }
}
