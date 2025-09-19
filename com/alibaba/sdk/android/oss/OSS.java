package com.alibaba.sdk.android.oss;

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

public interface OSS {
   AbortMultipartUploadResult abortMultipartUpload(AbortMultipartUploadRequest var1) throws ClientException, ServiceException;

   void abortResumableUpload(ResumableUploadRequest var1) throws IOException;

   AppendObjectResult appendObject(AppendObjectRequest var1) throws ClientException, ServiceException;

   OSSAsyncTask<AbortMultipartUploadResult> asyncAbortMultipartUpload(AbortMultipartUploadRequest var1, OSSCompletedCallback<AbortMultipartUploadRequest, AbortMultipartUploadResult> var2);

   OSSAsyncTask<AppendObjectResult> asyncAppendObject(AppendObjectRequest var1, OSSCompletedCallback<AppendObjectRequest, AppendObjectResult> var2);

   OSSAsyncTask<CompleteMultipartUploadResult> asyncCompleteMultipartUpload(CompleteMultipartUploadRequest var1, OSSCompletedCallback<CompleteMultipartUploadRequest, CompleteMultipartUploadResult> var2);

   OSSAsyncTask<CopyObjectResult> asyncCopyObject(CopyObjectRequest var1, OSSCompletedCallback<CopyObjectRequest, CopyObjectResult> var2);

   OSSAsyncTask<CreateBucketResult> asyncCreateBucket(CreateBucketRequest var1, OSSCompletedCallback<CreateBucketRequest, CreateBucketResult> var2);

   OSSAsyncTask<DeleteBucketResult> asyncDeleteBucket(DeleteBucketRequest var1, OSSCompletedCallback<DeleteBucketRequest, DeleteBucketResult> var2);

   OSSAsyncTask<DeleteBucketLifecycleResult> asyncDeleteBucketLifecycle(DeleteBucketLifecycleRequest var1, OSSCompletedCallback<DeleteBucketLifecycleRequest, DeleteBucketLifecycleResult> var2);

   OSSAsyncTask<DeleteBucketLoggingResult> asyncDeleteBucketLogging(DeleteBucketLoggingRequest var1, OSSCompletedCallback<DeleteBucketLoggingRequest, DeleteBucketLoggingResult> var2);

   OSSAsyncTask<DeleteMultipleObjectResult> asyncDeleteMultipleObject(DeleteMultipleObjectRequest var1, OSSCompletedCallback<DeleteMultipleObjectRequest, DeleteMultipleObjectResult> var2);

   OSSAsyncTask<DeleteObjectResult> asyncDeleteObject(DeleteObjectRequest var1, OSSCompletedCallback<DeleteObjectRequest, DeleteObjectResult> var2);

   OSSAsyncTask<GetBucketACLResult> asyncGetBucketACL(GetBucketACLRequest var1, OSSCompletedCallback<GetBucketACLRequest, GetBucketACLResult> var2);

   OSSAsyncTask<GetBucketInfoResult> asyncGetBucketInfo(GetBucketInfoRequest var1, OSSCompletedCallback<GetBucketInfoRequest, GetBucketInfoResult> var2);

   OSSAsyncTask<GetBucketLifecycleResult> asyncGetBucketLifecycle(GetBucketLifecycleRequest var1, OSSCompletedCallback<GetBucketLifecycleRequest, GetBucketLifecycleResult> var2);

   OSSAsyncTask<GetBucketLoggingResult> asyncGetBucketLogging(GetBucketLoggingRequest var1, OSSCompletedCallback<GetBucketLoggingRequest, GetBucketLoggingResult> var2);

   OSSAsyncTask<GetBucketRefererResult> asyncGetBucketReferer(GetBucketRefererRequest var1, OSSCompletedCallback<GetBucketRefererRequest, GetBucketRefererResult> var2);

   OSSAsyncTask<GetObjectResult> asyncGetObject(GetObjectRequest var1, OSSCompletedCallback<GetObjectRequest, GetObjectResult> var2);

   OSSAsyncTask<GetObjectACLResult> asyncGetObjectACL(GetObjectACLRequest var1, OSSCompletedCallback<GetObjectACLRequest, GetObjectACLResult> var2);

   OSSAsyncTask<GetSymlinkResult> asyncGetSymlink(GetSymlinkRequest var1, OSSCompletedCallback<GetSymlinkRequest, GetSymlinkResult> var2);

   OSSAsyncTask<HeadObjectResult> asyncHeadObject(HeadObjectRequest var1, OSSCompletedCallback<HeadObjectRequest, HeadObjectResult> var2);

   OSSAsyncTask<ImagePersistResult> asyncImagePersist(ImagePersistRequest var1, OSSCompletedCallback<ImagePersistRequest, ImagePersistResult> var2);

   OSSAsyncTask<InitiateMultipartUploadResult> asyncInitMultipartUpload(InitiateMultipartUploadRequest var1, OSSCompletedCallback<InitiateMultipartUploadRequest, InitiateMultipartUploadResult> var2);

   OSSAsyncTask<ListBucketsResult> asyncListBuckets(ListBucketsRequest var1, OSSCompletedCallback<ListBucketsRequest, ListBucketsResult> var2);

   OSSAsyncTask<ListMultipartUploadsResult> asyncListMultipartUploads(ListMultipartUploadsRequest var1, OSSCompletedCallback<ListMultipartUploadsRequest, ListMultipartUploadsResult> var2);

   OSSAsyncTask<ListObjectsResult> asyncListObjects(ListObjectsRequest var1, OSSCompletedCallback<ListObjectsRequest, ListObjectsResult> var2);

   OSSAsyncTask<ListPartsResult> asyncListParts(ListPartsRequest var1, OSSCompletedCallback<ListPartsRequest, ListPartsResult> var2);

   OSSAsyncTask<CompleteMultipartUploadResult> asyncMultipartUpload(MultipartUploadRequest var1, OSSCompletedCallback<MultipartUploadRequest, CompleteMultipartUploadResult> var2);

   OSSAsyncTask<PutBucketLifecycleResult> asyncPutBucketLifecycle(PutBucketLifecycleRequest var1, OSSCompletedCallback<PutBucketLifecycleRequest, PutBucketLifecycleResult> var2);

   OSSAsyncTask<PutBucketLoggingResult> asyncPutBucketLogging(PutBucketLoggingRequest var1, OSSCompletedCallback<PutBucketLoggingRequest, PutBucketLoggingResult> var2);

   OSSAsyncTask<PutBucketRefererResult> asyncPutBucketReferer(PutBucketRefererRequest var1, OSSCompletedCallback<PutBucketRefererRequest, PutBucketRefererResult> var2);

   OSSAsyncTask<PutObjectResult> asyncPutObject(PutObjectRequest var1, OSSCompletedCallback<PutObjectRequest, PutObjectResult> var2);

   OSSAsyncTask<PutSymlinkResult> asyncPutSymlink(PutSymlinkRequest var1, OSSCompletedCallback<PutSymlinkRequest, PutSymlinkResult> var2);

   OSSAsyncTask<RestoreObjectResult> asyncRestoreObject(RestoreObjectRequest var1, OSSCompletedCallback<RestoreObjectRequest, RestoreObjectResult> var2);

   OSSAsyncTask<ResumableUploadResult> asyncResumableUpload(ResumableUploadRequest var1, OSSCompletedCallback<ResumableUploadRequest, ResumableUploadResult> var2);

   OSSAsyncTask<ResumableUploadResult> asyncSequenceUpload(ResumableUploadRequest var1, OSSCompletedCallback<ResumableUploadRequest, ResumableUploadResult> var2);

   OSSAsyncTask<TriggerCallbackResult> asyncTriggerCallback(TriggerCallbackRequest var1, OSSCompletedCallback<TriggerCallbackRequest, TriggerCallbackResult> var2);

   OSSAsyncTask<UploadPartResult> asyncUploadPart(UploadPartRequest var1, OSSCompletedCallback<UploadPartRequest, UploadPartResult> var2);

   CompleteMultipartUploadResult completeMultipartUpload(CompleteMultipartUploadRequest var1) throws ClientException, ServiceException;

   CopyObjectResult copyObject(CopyObjectRequest var1) throws ClientException, ServiceException;

   CreateBucketResult createBucket(CreateBucketRequest var1) throws ClientException, ServiceException;

   DeleteBucketResult deleteBucket(DeleteBucketRequest var1) throws ClientException, ServiceException;

   DeleteBucketLifecycleResult deleteBucketLifecycle(DeleteBucketLifecycleRequest var1) throws ClientException, ServiceException;

   DeleteBucketLoggingResult deleteBucketLogging(DeleteBucketLoggingRequest var1) throws ClientException, ServiceException;

   DeleteMultipleObjectResult deleteMultipleObject(DeleteMultipleObjectRequest var1) throws ClientException, ServiceException;

   DeleteObjectResult deleteObject(DeleteObjectRequest var1) throws ClientException, ServiceException;

   boolean doesObjectExist(String var1, String var2) throws ClientException, ServiceException;

   GetBucketACLResult getBucketACL(GetBucketACLRequest var1) throws ClientException, ServiceException;

   GetBucketInfoResult getBucketInfo(GetBucketInfoRequest var1) throws ClientException, ServiceException;

   GetBucketLifecycleResult getBucketLifecycle(GetBucketLifecycleRequest var1) throws ClientException, ServiceException;

   GetBucketLoggingResult getBucketLogging(GetBucketLoggingRequest var1) throws ClientException, ServiceException;

   GetBucketRefererResult getBucketReferer(GetBucketRefererRequest var1) throws ClientException, ServiceException;

   GetObjectResult getObject(GetObjectRequest var1) throws ClientException, ServiceException;

   GetObjectACLResult getObjectACL(GetObjectACLRequest var1) throws ClientException, ServiceException;

   GetSymlinkResult getSymlink(GetSymlinkRequest var1) throws ClientException, ServiceException;

   HeadObjectResult headObject(HeadObjectRequest var1) throws ClientException, ServiceException;

   ImagePersistResult imagePersist(ImagePersistRequest var1) throws ClientException, ServiceException;

   InitiateMultipartUploadResult initMultipartUpload(InitiateMultipartUploadRequest var1) throws ClientException, ServiceException;

   ListBucketsResult listBuckets(ListBucketsRequest var1) throws ClientException, ServiceException;

   ListMultipartUploadsResult listMultipartUploads(ListMultipartUploadsRequest var1) throws ClientException, ServiceException;

   ListObjectsResult listObjects(ListObjectsRequest var1) throws ClientException, ServiceException;

   ListPartsResult listParts(ListPartsRequest var1) throws ClientException, ServiceException;

   CompleteMultipartUploadResult multipartUpload(MultipartUploadRequest var1) throws ClientException, ServiceException;

   String presignConstrainedObjectURL(GeneratePresignedUrlRequest var1) throws ClientException;

   String presignConstrainedObjectURL(String var1, String var2, long var3) throws ClientException;

   String presignPublicObjectURL(String var1, String var2);

   PutBucketLifecycleResult putBucketLifecycle(PutBucketLifecycleRequest var1) throws ClientException, ServiceException;

   PutBucketLoggingResult putBucketLogging(PutBucketLoggingRequest var1) throws ClientException, ServiceException;

   PutBucketRefererResult putBucketReferer(PutBucketRefererRequest var1) throws ClientException, ServiceException;

   PutObjectResult putObject(PutObjectRequest var1) throws ClientException, ServiceException;

   PutSymlinkResult putSymlink(PutSymlinkRequest var1) throws ClientException, ServiceException;

   RestoreObjectResult restoreObject(RestoreObjectRequest var1) throws ClientException, ServiceException;

   ResumableUploadResult resumableUpload(ResumableUploadRequest var1) throws ClientException, ServiceException;

   ResumableUploadResult sequenceUpload(ResumableUploadRequest var1) throws ClientException, ServiceException;

   TriggerCallbackResult triggerCallback(TriggerCallbackRequest var1) throws ClientException, ServiceException;

   void updateCredentialProvider(OSSCredentialProvider var1);

   UploadPartResult uploadPart(UploadPartRequest var1) throws ClientException, ServiceException;
}
