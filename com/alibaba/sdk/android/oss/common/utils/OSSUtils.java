package com.alibaba.sdk.android.oss.common.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.NetworkInfo.State;
import android.os.Build;
import android.os.Build.VERSION;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.MimeTypeMap;
import com.alibaba.sdk.android.oss.common.OSSConstants;
import com.alibaba.sdk.android.oss.common.OSSLog;
import com.alibaba.sdk.android.oss.common.auth.HmacSHA1Signature;
import com.alibaba.sdk.android.oss.common.auth.OSSCredentialProvider;
import com.alibaba.sdk.android.oss.common.auth.OSSCustomSignerCredentialProvider;
import com.alibaba.sdk.android.oss.common.auth.OSSFederationCredentialProvider;
import com.alibaba.sdk.android.oss.common.auth.OSSFederationToken;
import com.alibaba.sdk.android.oss.common.auth.OSSPlainTextAKSKCredentialProvider;
import com.alibaba.sdk.android.oss.common.auth.OSSStsTokenCredentialProvider;
import com.alibaba.sdk.android.oss.exception.InconsistentException;
import com.alibaba.sdk.android.oss.internal.RequestMessage;
import com.alibaba.sdk.android.oss.model.CopyObjectRequest;
import com.alibaba.sdk.android.oss.model.CreateBucketRequest;
import com.alibaba.sdk.android.oss.model.DeleteBucketLifecycleRequest;
import com.alibaba.sdk.android.oss.model.DeleteBucketLoggingRequest;
import com.alibaba.sdk.android.oss.model.DeleteBucketRequest;
import com.alibaba.sdk.android.oss.model.DeleteMultipleObjectRequest;
import com.alibaba.sdk.android.oss.model.GetBucketACLRequest;
import com.alibaba.sdk.android.oss.model.GetBucketInfoRequest;
import com.alibaba.sdk.android.oss.model.GetBucketLifecycleRequest;
import com.alibaba.sdk.android.oss.model.GetBucketLoggingRequest;
import com.alibaba.sdk.android.oss.model.GetBucketRefererRequest;
import com.alibaba.sdk.android.oss.model.ListBucketsRequest;
import com.alibaba.sdk.android.oss.model.ListMultipartUploadsRequest;
import com.alibaba.sdk.android.oss.model.ListObjectsRequest;
import com.alibaba.sdk.android.oss.model.OSSRequest;
import com.alibaba.sdk.android.oss.model.ObjectMetadata;
import com.alibaba.sdk.android.oss.model.PartETag;
import com.alibaba.sdk.android.oss.model.PutBucketLifecycleRequest;
import com.alibaba.sdk.android.oss.model.PutBucketLoggingRequest;
import com.alibaba.sdk.android.oss.model.PutBucketRefererRequest;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONObject;

public class OSSUtils {
   private static final String NEW_LINE = "\n";
   private static final List<String> SIGNED_PARAMTERS = Arrays.asList("bucketInfo", "acl", "uploads", "location", "cors", "logging", "website", "referer", "lifecycle", "delete", "append", "uploadId", "partNumber", "security-token", "position", "response-cache-control", "response-content-disposition", "response-content-encoding", "response-content-language", "response-content-type", "response-expires", "x-oss-process", "sequential", "symlink", "restore");

   public static void addDateHeader(Map<String, String> var0, String var1, Date var2) {
      if (var2 != null) {
         var0.put(var1, DateUtil.formatRfc822Date(var2));
      }

   }

   public static void addHeader(Map<String, String> var0, String var1, String var2) {
      if (var2 != null) {
         var0.put(var1, var2);
      }

   }

   public static void addStringListHeader(Map<String, String> var0, String var1, List<String> var2) {
      if (var2 != null && !var2.isEmpty()) {
         var0.put(var1, join(var2));
      }

   }

   public static void assertTrue(boolean var0, String var1) {
      if (!var0) {
         throw new IllegalArgumentException(var1);
      }
   }

   public static String buildBaseLogInfo(Context var0) {
      StringBuilder var2 = new StringBuilder();
      var2.append("=====[device info]=====\n");
      StringBuilder var1 = new StringBuilder();
      var1.append("[INFO]: android_version：");
      var1.append(VERSION.RELEASE);
      var1.append("\n");
      var2.append(var1.toString());
      var1 = new StringBuilder();
      var1.append("[INFO]: mobile_model：");
      var1.append(Build.MODEL);
      var1.append("\n");
      var2.append(var1.toString());
      String var6 = getOperatorName(var0);
      StringBuilder var3;
      if (!TextUtils.isEmpty(var6)) {
         var3 = new StringBuilder();
         var3.append("[INFO]: operator_name：");
         var3.append(var6);
         var3.append("\n");
         var2.append(var3.toString());
      }

      NetworkInfo var7 = ((ConnectivityManager)var0.getSystemService("connectivity")).getActiveNetworkInfo();
      String var4;
      if (var7 != null && var7.getState() == State.CONNECTED) {
         StringBuilder var5 = new StringBuilder();
         var5.append(var7.getTypeName());
         var5.append(" ");
         var4 = var5.toString();
         var6 = "connected";
      } else {
         var6 = "unconnected";
         var4 = "unknown";
      }

      var3 = new StringBuilder();
      var3.append("[INFO]: network_state：");
      var3.append(var6);
      var3.append("\n");
      var2.append(var3.toString());
      var1 = new StringBuilder();
      var1.append("[INFO]: network_type：");
      var1.append(var4);
      var2.append(var1.toString());
      return var2.toString();
   }

   public static String buildCanonicalString(RequestMessage var0) {
      StringBuilder var1 = new StringBuilder();
      StringBuilder var2 = new StringBuilder();
      var2.append(var0.getMethod().toString());
      var2.append("\n");
      var1.append(var2.toString());
      Map var3 = var0.getHeaders();
      TreeMap var6 = new TreeMap();
      Map.Entry var4;
      if (var3 != null) {
         Iterator var8 = var3.entrySet().iterator();

         label52:
         while(true) {
            String var5;
            do {
               do {
                  if (!var8.hasNext()) {
                     break label52;
                  }

                  var4 = (Map.Entry)var8.next();
               } while(var4.getKey() == null);

               var5 = ((String)var4.getKey()).toLowerCase();
            } while(!var5.equals("Content-Type".toLowerCase()) && !var5.equals("Content-MD5".toLowerCase()) && !var5.equals("Date".toLowerCase()) && !var5.startsWith("x-oss-"));

            var6.put(var5, ((String)var4.getValue()).trim());
         }
      }

      if (!var6.containsKey("Content-Type".toLowerCase())) {
         var6.put("Content-Type".toLowerCase(), "");
      }

      if (!var6.containsKey("Content-MD5".toLowerCase())) {
         var6.put("Content-MD5".toLowerCase(), "");
      }

      for(Iterator var7 = var6.entrySet().iterator(); var7.hasNext(); var1.append("\n")) {
         var4 = (Map.Entry)var7.next();
         String var9 = (String)var4.getKey();
         Object var10 = var4.getValue();
         if (var9.startsWith("x-oss-")) {
            var1.append(var9);
            var1.append(':');
            var1.append(var10);
         } else {
            var1.append(var10);
         }
      }

      var1.append(buildCanonicalizedResource(var0.getBucketName(), var0.getObjectKey(), var0.getParameters()));
      return var1.toString();
   }

   public static String buildCanonicalizedResource(String var0, String var1, Map<String, String> var2) {
      String var3 = "/";
      if (var0 == null && var1 == null) {
         var0 = var3;
      } else if (var1 == null) {
         StringBuilder var4 = new StringBuilder();
         var4.append("/");
         var4.append(var0);
         var4.append("/");
         var0 = var4.toString();
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append("/");
         var5.append(var0);
         var5.append("/");
         var5.append(var1);
         var0 = var5.toString();
      }

      return buildCanonicalizedResource(var0, var2);
   }

   public static String buildCanonicalizedResource(String var0, Map<String, String> var1) {
      StringBuilder var5 = new StringBuilder();
      var5.append(var0);
      if (var1 != null) {
         String[] var7 = (String[])var1.keySet().toArray(new String[var1.size()]);
         Arrays.sort(var7);
         char var2 = '?';
         int var4 = var7.length;

         for(int var3 = 0; var3 < var4; ++var3) {
            String var6 = var7[var3];
            if (SIGNED_PARAMTERS.contains(var6)) {
               var5.append(var2);
               var5.append(var6);
               var6 = (String)var1.get(var6);
               if (!isEmptyString(var6)) {
                  var5.append("=");
                  var5.append(var6);
               }

               var2 = '&';
            }
         }
      }

      return var5.toString();
   }

   public static String buildImagePersistentBody(String var0, String var1, String var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append("x-oss-process=");
      if (var2.startsWith("image/")) {
         var3.append(var2);
      } else {
         var3.append("image/");
         var3.append(var2);
      }

      var3.append("|sys/");
      if (!TextUtils.isEmpty(var0) && !TextUtils.isEmpty(var1)) {
         var0 = Base64.encodeToString(var0.getBytes(), 2);
         var1 = Base64.encodeToString(var1.getBytes(), 2);
         var3.append("saveas,o_");
         var3.append(var1);
         var3.append(",b_");
         var3.append(var0);
      }

      var1 = var3.toString();
      StringBuilder var4 = new StringBuilder();
      var4.append("ImagePersistent body : ");
      var4.append(var1);
      OSSLog.logDebug(var4.toString());
      return var1;
   }

   public static String buildTriggerCallbackBody(Map<String, String> var0, Map<String, String> var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("x-oss-process=trigger/callback,callback_");
      if (var0 != null && var0.size() > 0) {
         var2.append(Base64.encodeToString((new JSONObject(var0)).toString().getBytes(), 2));
      }

      var2.append(",callback-var_");
      if (var1 != null && var1.size() > 0) {
         var2.append(Base64.encodeToString((new JSONObject(var1)).toString().getBytes(), 2));
      }

      return var2.toString();
   }

   public static String buildXMLFromPartEtagList(List<PartETag> var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append("<CompleteMultipartUpload>\n");
      Iterator var4 = var0.iterator();

      while(var4.hasNext()) {
         PartETag var2 = (PartETag)var4.next();
         var1.append("<Part>\n");
         StringBuilder var3 = new StringBuilder();
         var3.append("<PartNumber>");
         var3.append(var2.getPartNumber());
         var3.append("</PartNumber>\n");
         var1.append(var3.toString());
         var3 = new StringBuilder();
         var3.append("<ETag>");
         var3.append(var2.getETag());
         var3.append("</ETag>\n");
         var1.append(var3.toString());
         var1.append("</Part>\n");
      }

      var1.append("</CompleteMultipartUpload>\n");
      return var1.toString();
   }

   public static void checkChecksum(Long var0, Long var1, String var2) throws InconsistentException {
      if (var0 != null && var1 != null && !var0.equals(var1)) {
         throw new InconsistentException(var0, var1, var2);
      }
   }

   public static boolean checkParamRange(long var0, long var2, boolean var4, long var5, boolean var7) {
      if (var4 && var7) {
         return var2 <= var0 && var0 <= var5;
      } else if (var4 && !var7) {
         return var2 <= var0 && var0 < var5;
      } else if (!var4 && !var7) {
         return var2 < var0 && var0 < var5;
      } else {
         return var2 < var0 && var0 <= var5;
      }
   }

   public static String determineContentType(String var0, String var1, String var2) {
      if (var0 != null) {
         return var0;
      } else {
         MimeTypeMap var3 = MimeTypeMap.getSingleton();
         if (var1 != null) {
            var1 = var3.getMimeTypeFromExtension(var1.substring(var1.lastIndexOf(46) + 1));
            if (var1 != null) {
               return var1;
            }
         }

         if (var2 != null) {
            var0 = var3.getMimeTypeFromExtension(var2.substring(var2.lastIndexOf(46) + 1));
            if (var0 != null) {
               return var0;
            }
         }

         return "application/octet-stream";
      }
   }

   public static boolean doesBucketNameValid(OSSRequest var0) {
      return !(var0 instanceof ListBucketsRequest);
   }

   public static boolean doesRequestNeedObjectKey(OSSRequest var0) {
      if (!(var0 instanceof ListObjectsRequest) && !(var0 instanceof ListBucketsRequest) && !(var0 instanceof CreateBucketRequest) && !(var0 instanceof DeleteBucketRequest) && !(var0 instanceof GetBucketInfoRequest) && !(var0 instanceof GetBucketACLRequest) && !(var0 instanceof DeleteMultipleObjectRequest) && !(var0 instanceof ListMultipartUploadsRequest) && !(var0 instanceof GetBucketRefererRequest) && !(var0 instanceof PutBucketRefererRequest)) {
         boolean var2 = var0 instanceof PutBucketLoggingRequest;
         if (!var2) {
            boolean var1 = var0 instanceof GetBucketLoggingRequest;
            if (!var1 && !var2 && !var1 && !(var0 instanceof DeleteBucketLoggingRequest) && !(var0 instanceof PutBucketLifecycleRequest) && !(var0 instanceof GetBucketLifecycleRequest) && !(var0 instanceof DeleteBucketLifecycleRequest)) {
               return true;
            }
         }
      }

      return false;
   }

   public static void ensureBucketNameValid(String var0) {
      if (!validateBucketName(var0)) {
         throw new IllegalArgumentException("The bucket name is invalid. \nA bucket name must: \n1) be comprised of lower-case characters, numbers or dash(-); \n2) start with lower case or numbers; \n3) be between 3-63 characters long. ");
      }
   }

   public static void ensureObjectKeyValid(String var0) {
      if (!validateObjectKey(var0)) {
         throw new IllegalArgumentException("The object key is invalid. \nAn object name should be: \n1) between 1 - 1023 bytes long when encoded as UTF-8 \n2) cannot contain LF or CR or unsupported chars in XML1.0, \n3) cannot begin with \"/\" or \"\\\".");
      }
   }

   public static void ensureRequestValid(OSSRequest var0, RequestMessage var1) {
      if (doesBucketNameValid(var0)) {
         ensureBucketNameValid(var1.getBucketName());
      }

      if (doesRequestNeedObjectKey(var0)) {
         ensureObjectKeyValid(var1.getObjectKey());
      }

      if (var0 instanceof CopyObjectRequest) {
         ensureObjectKeyValid(((CopyObjectRequest)var0).getDestinationKey());
      }

   }

   private static String getOperatorName(Context var0) {
      String var1 = ((TelephonyManager)var0.getSystemService("phone")).getSimOperator();
      String var2;
      if (var1 != null) {
         if (!var1.equals("46000") && !var1.equals("46002")) {
            if (var1.equals("46001")) {
               var2 = "CUCC";
            } else {
               var2 = var1;
               if (var1.equals("46003")) {
                  var2 = "CTCC";
               }
            }
         } else {
            var2 = "CMCC";
         }
      } else {
         var2 = "";
      }

      return var2;
   }

   public static boolean isCname(String var0) {
      String[] var3 = OSSConstants.DEFAULT_CNAME_EXCLUDE_LIST;
      int var2 = var3.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         String var4 = var3[var1];
         if (var0.toLowerCase().endsWith(var4)) {
            return false;
         }
      }

      return true;
   }

   public static boolean isEmptyString(String var0) {
      return TextUtils.isEmpty(var0);
   }

   public static boolean isInCustomCnameExcludeList(String var0, List<String> var1) {
      Iterator var2 = var1.iterator();

      do {
         if (!var2.hasNext()) {
            return false;
         }
      } while(!var0.endsWith(((String)var2.next()).toLowerCase()));

      return true;
   }

   public static boolean isOssOriginHost(String var0) {
      if (TextUtils.isEmpty(var0)) {
         return false;
      } else {
         String[] var3 = OSSConstants.OSS_ORIGN_HOST;
         int var2 = var3.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            String var4 = var3[var1];
            if (var0.toLowerCase().endsWith(var4)) {
               return true;
            }
         }

         return false;
      }
   }

   public static boolean isValidateIP(String var0) throws Exception {
      if (var0 != null) {
         InetAddress var1;
         try {
            var1 = InetAddress.getByName(var0);
         } catch (UnknownHostException var2) {
            return false;
         }

         if (var0.equals(var1.getHostAddress())) {
            return true;
         } else {
            return false;
         }
      } else {
         throw new Exception("host is null");
      }
   }

   public static String join(List<String> var0) {
      StringBuilder var2 = new StringBuilder();
      Iterator var4 = var0.iterator();

      for(boolean var1 = true; var4.hasNext(); var1 = false) {
         String var3 = (String)var4.next();
         if (!var1) {
            var2.append(", ");
         }

         var2.append(var3);
      }

      return var2.toString();
   }

   public static String paramToQueryString(Map<String, String> var0, String var1) {
      if (var0 != null && !var0.isEmpty()) {
         StringBuilder var3 = new StringBuilder();
         boolean var2 = true;

         for(Iterator var6 = var0.entrySet().iterator(); var6.hasNext(); var2 = false) {
            Map.Entry var5 = (Map.Entry)var6.next();
            String var4 = (String)var5.getKey();
            String var7 = (String)var5.getValue();
            if (!var2) {
               var3.append("&");
            }

            var3.append(HttpUtil.urlEncode(var4, var1));
            if (!isEmptyString(var7)) {
               var3.append("=");
               var3.append(HttpUtil.urlEncode(var7, var1));
            }
         }

         return var3.toString();
      } else {
         return null;
      }
   }

   public static void populateCopyObjectHeaders(CopyObjectRequest var0, Map<String, String> var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("/");
      var2.append(var0.getSourceBucketName());
      var2.append("/");
      var2.append(HttpUtil.urlEncode(var0.getSourceKey(), "utf-8"));
      var1.put("x-oss-copy-source", var2.toString());
      addDateHeader(var1, "x-oss-copy-source-if-modified-since", var0.getModifiedSinceConstraint());
      addDateHeader(var1, "x-oss-copy-source-if-unmodified-since", var0.getUnmodifiedSinceConstraint());
      addStringListHeader(var1, "x-oss-copy-source-if-match", var0.getMatchingETagConstraints());
      addStringListHeader(var1, "x-oss-copy-source-if-none-match", var0.getNonmatchingEtagConstraints());
      addHeader(var1, "x-oss-server-side-encryption", var0.getServerSideEncryption());
      ObjectMetadata var3 = var0.getNewObjectMetadata();
      if (var3 != null) {
         var1.put("x-oss-metadata-directive", OSSUtils.MetadataDirective.REPLACE.toString());
         populateRequestMetadata(var1, var3);
      }

      removeHeader(var1, "Content-Length");
   }

   public static void populateListBucketRequestParameters(ListBucketsRequest var0, Map<String, String> var1) {
      if (var0.getPrefix() != null) {
         var1.put("prefix", var0.getPrefix());
      }

      if (var0.getMarker() != null) {
         var1.put("marker", var0.getMarker());
      }

      if (var0.getMaxKeys() != null) {
         var1.put("max-keys", Integer.toString(var0.getMaxKeys()));
      }

   }

   public static void populateListMultipartUploadsRequestParameters(ListMultipartUploadsRequest var0, Map<String, String> var1) {
      if (var0.getDelimiter() != null) {
         var1.put("delimiter", var0.getDelimiter());
      }

      if (var0.getMaxUploads() != null) {
         var1.put("max-uploads", Integer.toString(var0.getMaxUploads()));
      }

      if (var0.getKeyMarker() != null) {
         var1.put("key-marker", var0.getKeyMarker());
      }

      if (var0.getPrefix() != null) {
         var1.put("prefix", var0.getPrefix());
      }

      if (var0.getUploadIdMarker() != null) {
         var1.put("upload-id-marker", var0.getUploadIdMarker());
      }

      if (var0.getEncodingType() != null) {
         var1.put("encoding-type", var0.getEncodingType());
      }

   }

   public static void populateListObjectsRequestParameters(ListObjectsRequest var0, Map<String, String> var1) {
      if (var0.getPrefix() != null) {
         var1.put("prefix", var0.getPrefix());
      }

      if (var0.getMarker() != null) {
         var1.put("marker", var0.getMarker());
      }

      if (var0.getDelimiter() != null) {
         var1.put("delimiter", var0.getDelimiter());
      }

      if (var0.getMaxKeys() != null) {
         var1.put("max-keys", Integer.toString(var0.getMaxKeys()));
      }

      if (var0.getEncodingType() != null) {
         var1.put("encoding-type", var0.getEncodingType());
      }

   }

   public static String populateMapToBase64JsonString(Map<String, String> var0) {
      return Base64.encodeToString((new JSONObject(var0)).toString().getBytes(), 2);
   }

   public static void populateRequestMetadata(Map<String, String> var0, ObjectMetadata var1) {
      if (var1 != null) {
         Map var2 = var1.getRawMetadata();
         if (var2 != null) {
            Iterator var8 = var2.entrySet().iterator();

            while(var8.hasNext()) {
               Map.Entry var3 = (Map.Entry)var8.next();
               var0.put(var3.getKey(), var3.getValue().toString());
            }
         }

         Map var5 = var1.getUserMetadata();
         String var7;
         String var9;
         if (var5 != null) {
            for(Iterator var4 = var5.entrySet().iterator(); var4.hasNext(); var0.put(var7, var9)) {
               Map.Entry var6 = (Map.Entry)var4.next();
               var9 = (String)var6.getKey();
               String var10 = (String)var6.getValue();
               var7 = var9;
               if (var9 != null) {
                  var7 = var9.trim();
               }

               var9 = var10;
               if (var10 != null) {
                  var9 = var10.trim();
               }
            }
         }

      }
   }

   public static void removeHeader(Map<String, String> var0, String var1) {
      if (var1 != null && var0.containsKey(var1)) {
         var0.remove(var1);
      }

   }

   public static String sign(String var0, String var1, String var2) {
      try {
         HmacSHA1Signature var3 = new HmacSHA1Signature();
         var1 = var3.computeSignature(var1, var2).trim();
      } catch (Exception var4) {
         throw new IllegalStateException("Compute signature failed!", var4);
      }

      StringBuilder var5 = new StringBuilder();
      var5.append("OSS ");
      var5.append(var0);
      var5.append(":");
      var5.append(var1);
      return var5.toString();
   }

   public static void signRequest(RequestMessage var0) throws Exception {
      OSSLog.logDebug("signRequest start");
      if (var0.isAuthorizationRequired()) {
         if (var0.getCredentialProvider() != null) {
            OSSCredentialProvider var4 = var0.getCredentialProvider();
            OSSFederationToken var2 = null;
            boolean var1 = var4 instanceof OSSFederationCredentialProvider;
            if (var1) {
               var2 = ((OSSFederationCredentialProvider)var4).getValidFederationToken();
               if (var2 == null) {
                  OSSLog.logError("Can't get a federation token");
                  throw new IOException("Can't get a federation token");
               }

               var0.getHeaders().put("x-oss-security-token", var2.getSecurityToken());
            } else if (var4 instanceof OSSStsTokenCredentialProvider) {
               var2 = var4.getFederationToken();
               var0.getHeaders().put("x-oss-security-token", var2.getSecurityToken());
            }

            String var3 = buildCanonicalString(var0);
            OSSLog.logDebug("get contentToSign");
            String var5;
            if (!var1 && !(var4 instanceof OSSStsTokenCredentialProvider)) {
               if (var4 instanceof OSSPlainTextAKSKCredentialProvider) {
                  OSSPlainTextAKSKCredentialProvider var6 = (OSSPlainTextAKSKCredentialProvider)var4;
                  var5 = sign(var6.getAccessKeyId(), var6.getAccessKeySecret(), var3);
               } else if (var4 instanceof OSSCustomSignerCredentialProvider) {
                  var5 = ((OSSCustomSignerCredentialProvider)var4).signContent(var3);
               } else {
                  var5 = "---initValue---";
               }
            } else {
               var5 = sign(var2.getTempAK(), var2.getTempSK(), var3);
            }

            StringBuilder var7 = new StringBuilder();
            var7.append("signed content: ");
            var7.append(var3);
            var7.append("   \n ---------   signature: ");
            var7.append(var5);
            OSSLog.logDebug(var7.toString(), false);
            OSSLog.logDebug("get signature");
            var0.getHeaders().put("Authorization", var5);
         } else {
            throw new IllegalStateException("当前CredentialProvider为空！！！\n1. 请检查您是否在初始化OSSService时设置CredentialProvider;\n2. 如果您bucket为公共权限，请确认获取到Bucket后已经调用Bucket中接口声明ACL;");
         }
      }
   }

   public static boolean validateBucketName(String var0) {
      return var0 == null ? false : var0.matches("^[a-z0-9][a-z0-9\\-]{1,61}[a-z0-9]$");
   }

   public static boolean validateObjectKey(String var0) {
      if (var0 == null) {
         return false;
      } else {
         if (var0.length() > 0 && var0.length() <= 1023) {
            try {
               var0.getBytes("utf-8");
            } catch (UnsupportedEncodingException var4) {
               return false;
            }

            char[] var5 = var0.toCharArray();
            int var1 = var5[0];
            if (var1 != 47 && var1 != 92) {
               int var2 = var5.length;

               for(var1 = 0; var1 < var2; ++var1) {
                  char var3 = var5[var1];
                  if (var3 != '\t' && var3 < ' ') {
                     return false;
                  }
               }

               return true;
            }
         }

         return false;
      }
   }

   private static enum MetadataDirective {
      private static final MetadataDirective[] $VALUES;
      COPY,
      REPLACE;

      private final String directiveAsString;

      static {
         MetadataDirective var1 = new MetadataDirective("COPY", 0, "COPY");
         COPY = var1;
         MetadataDirective var0 = new MetadataDirective("REPLACE", 1, "REPLACE");
         REPLACE = var0;
         $VALUES = new MetadataDirective[]{var1, var0};
      }

      private MetadataDirective(String var3) {
         this.directiveAsString = var3;
      }

      public String toString() {
         return this.directiveAsString;
      }
   }
}
