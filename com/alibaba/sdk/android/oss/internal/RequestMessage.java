package com.alibaba.sdk.android.oss.internal;

import android.text.TextUtils;
import com.alibaba.sdk.android.oss.common.HttpMethod;
import com.alibaba.sdk.android.oss.common.OSSLog;
import com.alibaba.sdk.android.oss.common.auth.OSSCredentialProvider;
import com.alibaba.sdk.android.oss.common.utils.HttpUtil;
import com.alibaba.sdk.android.oss.common.utils.HttpdnsMini;
import com.alibaba.sdk.android.oss.common.utils.OSSUtils;
import com.alibaba.sdk.android.oss.model.BucketLifecycleRule;
import java.io.ByteArrayInputStream;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class RequestMessage extends HttpMessage {
   private String bucketName;
   private boolean checkCRC64;
   private OSSCredentialProvider credentialProvider;
   private URI endpoint;
   private boolean httpDnsEnable = false;
   private boolean isAuthorizationRequired = true;
   private boolean isInCustomCnameExcludeList = false;
   private HttpMethod method;
   private String objectKey;
   private Map<String, String> parameters = new LinkedHashMap();
   private URI service;
   private byte[] uploadData;
   private String uploadFilePath;

   public String buildCanonicalURL() throws Exception {
      boolean var2;
      if (this.endpoint != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      OSSUtils.assertTrue(var2, "Endpoint haven't been set!");
      String var7 = this.endpoint.getScheme();
      String var8 = this.endpoint.getHost();
      int var1 = this.endpoint.getPort();
      StringBuilder var5 = null;
      String var3;
      if (var1 != -1) {
         var3 = String.valueOf(var1);
      } else {
         var3 = null;
      }

      StringBuilder var4;
      String var6;
      if (TextUtils.isEmpty(var8)) {
         var6 = this.endpoint.toString();
         var4 = new StringBuilder();
         var4.append("endpoint url : ");
         var4.append(var6);
         OSSLog.logDebug(var4.toString());
      }

      var4 = new StringBuilder();
      var4.append(" scheme : ");
      var4.append(var7);
      OSSLog.logDebug(var4.toString());
      var4 = new StringBuilder();
      var4.append(" originHost : ");
      var4.append(var8);
      OSSLog.logDebug(var4.toString());
      var4 = new StringBuilder();
      var4.append(" port : ");
      var4.append(var3);
      OSSLog.logDebug(var4.toString());
      var4 = new StringBuilder();
      var4.append(var7);
      var4.append("://");
      var4.append(var8);
      var6 = var4.toString();
      String var10 = var6;
      if (!TextUtils.isEmpty(var3)) {
         var4 = new StringBuilder();
         var4.append(var6);
         var4.append(":");
         var4.append(var3);
         var10 = var4.toString();
      }

      var3 = var10;
      if (!TextUtils.isEmpty(this.bucketName)) {
         StringBuilder var9;
         if (OSSUtils.isOssOriginHost(var8)) {
            var9 = new StringBuilder();
            var9.append(this.bucketName);
            var9.append(".");
            var9.append(var8);
            var10 = var9.toString();
            if (this.isHttpDnsEnable()) {
               var3 = HttpdnsMini.getInstance().getIpByHostAsync(var10);
            } else {
               OSSLog.logDebug("[buildCannonicalURL], disable httpdns");
               var3 = var5;
            }

            this.addHeader("Host", var10);
            if (!TextUtils.isEmpty(var3)) {
               var4 = new StringBuilder();
               var4.append(var7);
               var4.append("://");
               var4.append(var3);
               var3 = var4.toString();
            } else {
               var9 = new StringBuilder();
               var9.append(var7);
               var9.append("://");
               var9.append(var10);
               var3 = var9.toString();
            }
         } else {
            var3 = var10;
            if (OSSUtils.isValidateIP(var8)) {
               var9 = new StringBuilder();
               var9.append(var10);
               var9.append("/");
               var9.append(this.bucketName);
               var3 = var9.toString();
            }
         }
      }

      var10 = var3;
      if (!TextUtils.isEmpty(this.objectKey)) {
         var4 = new StringBuilder();
         var4.append(var3);
         var4.append("/");
         var4.append(HttpUtil.urlEncode(this.objectKey, "utf-8"));
         var10 = var4.toString();
      }

      var3 = OSSUtils.paramToQueryString(this.parameters, "utf-8");
      var5 = new StringBuilder();
      var5.append("request---------------------\n");
      StringBuilder var11 = new StringBuilder();
      var11.append("request url=");
      var11.append(var10);
      var11.append("\n");
      var5.append(var11.toString());
      var11 = new StringBuilder();
      var11.append("request params=");
      var11.append(var3);
      var11.append("\n");
      var5.append(var11.toString());
      Iterator var12 = this.getHeaders().keySet().iterator();

      while(var12.hasNext()) {
         var7 = (String)var12.next();
         StringBuilder var13 = new StringBuilder();
         var13.append("requestHeader [");
         var13.append(var7);
         var13.append("]: ");
         var5.append(var13.toString());
         var13 = new StringBuilder();
         var13.append((String)this.getHeaders().get(var7));
         var13.append("\n");
         var5.append(var13.toString());
      }

      OSSLog.logDebug(var5.toString());
      if (OSSUtils.isEmptyString(var3)) {
         return var10;
      } else {
         var5 = new StringBuilder();
         var5.append(var10);
         var5.append("?");
         var5.append(var3);
         return var5.toString();
      }
   }

   public String buildOSSServiceURL() {
      boolean var1;
      if (this.service != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      OSSUtils.assertTrue(var1, "Service haven't been set!");
      String var4 = this.service.getHost();
      String var5 = this.service.getScheme();
      String var2 = null;
      if (this.isHttpDnsEnable() && var5.equalsIgnoreCase("http")) {
         var2 = HttpdnsMini.getInstance().getIpByHostAsync(var4);
      } else {
         OSSLog.logDebug("[buildOSSServiceURL], disable httpdns or http is not need httpdns");
      }

      String var3 = var2;
      if (var2 == null) {
         var3 = var4;
      }

      this.getHeaders().put("Host", var4);
      StringBuilder var6 = new StringBuilder();
      var6.append(var5);
      var6.append("://");
      var6.append(var3);
      var3 = var6.toString();
      var2 = OSSUtils.paramToQueryString(this.parameters, "utf-8");
      if (OSSUtils.isEmptyString(var2)) {
         return var3;
      } else {
         StringBuilder var7 = new StringBuilder();
         var7.append(var3);
         var7.append("?");
         var7.append(var2);
         return var7.toString();
      }
   }

   public void createBucketRequestBodyMarshall(Map<String, String> var1) throws UnsupportedEncodingException {
      StringBuffer var4 = new StringBuffer();
      if (var1 != null) {
         var4.append("<CreateBucketConfiguration>");
         Iterator var6 = var1.entrySet().iterator();

         while(var6.hasNext()) {
            Map.Entry var5 = (Map.Entry)var6.next();
            StringBuilder var7 = new StringBuilder();
            var7.append("<");
            var7.append((String)var5.getKey());
            var7.append(">");
            var7.append((String)var5.getValue());
            var7.append("</");
            var7.append((String)var5.getKey());
            var7.append(">");
            var4.append(var7.toString());
         }

         var4.append("</CreateBucketConfiguration>");
         byte[] var8 = var4.toString().getBytes("utf-8");
         long var2 = (long)var8.length;
         this.setContent(new ByteArrayInputStream(var8));
         this.setContentLength(var2);
      }

   }

   public byte[] deleteMultipleObjectRequestBodyMarshall(List<String> var1, boolean var2) throws UnsupportedEncodingException {
      StringBuffer var5 = new StringBuffer();
      var5.append("<Delete>");
      if (var2) {
         var5.append("<Quiet>true</Quiet>");
      } else {
         var5.append("<Quiet>false</Quiet>");
      }

      Iterator var6 = var1.iterator();

      while(var6.hasNext()) {
         String var7 = (String)var6.next();
         var5.append("<Object>");
         var5.append("<Key>");
         var5.append(var7);
         var5.append("</Key>");
         var5.append("</Object>");
      }

      var5.append("</Delete>");
      byte[] var8 = var5.toString().getBytes("utf-8");
      long var3 = (long)var8.length;
      this.setContent(new ByteArrayInputStream(var8));
      this.setContentLength(var3);
      return var8;
   }

   public String getBucketName() {
      return this.bucketName;
   }

   public OSSCredentialProvider getCredentialProvider() {
      return this.credentialProvider;
   }

   public URI getEndpoint() {
      return this.endpoint;
   }

   public HttpMethod getMethod() {
      return this.method;
   }

   public String getObjectKey() {
      return this.objectKey;
   }

   public Map<String, String> getParameters() {
      return this.parameters;
   }

   public URI getService() {
      return this.service;
   }

   public byte[] getUploadData() {
      return this.uploadData;
   }

   public String getUploadFilePath() {
      return this.uploadFilePath;
   }

   public boolean isAuthorizationRequired() {
      return this.isAuthorizationRequired;
   }

   public boolean isCheckCRC64() {
      return this.checkCRC64;
   }

   public boolean isHttpDnsEnable() {
      return this.httpDnsEnable;
   }

   public boolean isInCustomCnameExcludeList() {
      return this.isInCustomCnameExcludeList;
   }

   public void putBucketLifecycleRequestBodyMarshall(ArrayList<BucketLifecycleRule> var1) throws UnsupportedEncodingException {
      StringBuffer var4 = new StringBuffer();
      var4.append("<LifecycleConfiguration>");

      for(Iterator var5 = var1.iterator(); var5.hasNext(); var4.append("</Rule>")) {
         BucketLifecycleRule var6 = (BucketLifecycleRule)var5.next();
         var4.append("<Rule>");
         StringBuilder var8;
         if (var6.getIdentifier() != null) {
            var8 = new StringBuilder();
            var8.append("<ID>");
            var8.append(var6.getIdentifier());
            var8.append("</ID>");
            var4.append(var8.toString());
         }

         if (var6.getPrefix() != null) {
            var8 = new StringBuilder();
            var8.append("<Prefix>");
            var8.append(var6.getPrefix());
            var8.append("</Prefix>");
            var4.append(var8.toString());
         }

         StringBuilder var7 = new StringBuilder();
         var7.append("<Status>");
         String var9;
         if (var6.getStatus()) {
            var9 = "Enabled";
         } else {
            var9 = "Disabled";
         }

         var7.append(var9);
         var7.append("</Status>");
         var4.append(var7.toString());
         if (var6.getDays() != null) {
            var8 = new StringBuilder();
            var8.append("<Days>");
            var8.append(var6.getDays());
            var8.append("</Days>");
            var4.append(var8.toString());
         } else if (var6.getExpireDate() != null) {
            var8 = new StringBuilder();
            var8.append("<Date>");
            var8.append(var6.getExpireDate());
            var8.append("</Date>");
            var4.append(var8.toString());
         }

         if (var6.getMultipartDays() != null) {
            var8 = new StringBuilder();
            var8.append("<AbortMultipartUpload><Days>");
            var8.append(var6.getMultipartDays());
            var8.append("</Days></AbortMultipartUpload>");
            var4.append(var8.toString());
         } else if (var6.getMultipartExpireDate() != null) {
            var8 = new StringBuilder();
            var8.append("<AbortMultipartUpload><Date>");
            var8.append(var6.getMultipartDays());
            var8.append("</Date></AbortMultipartUpload>");
            var4.append(var8.toString());
         }

         if (var6.getIADays() != null) {
            var8 = new StringBuilder();
            var8.append("<Transition><Days>");
            var8.append(var6.getIADays());
            var8.append("</Days><StorageClass>IA</StorageClass></Transition>");
            var4.append(var8.toString());
         } else if (var6.getIAExpireDate() != null) {
            var8 = new StringBuilder();
            var8.append("<Transition><Date>");
            var8.append(var6.getIAExpireDate());
            var8.append("</Date><StorageClass>IA</StorageClass></Transition>");
            var4.append(var8.toString());
         } else if (var6.getArchiveDays() != null) {
            var8 = new StringBuilder();
            var8.append("<Transition><Days>");
            var8.append(var6.getArchiveDays());
            var8.append("</Days><StorageClass>Archive</StorageClass></Transition>");
            var4.append(var8.toString());
         } else if (var6.getArchiveExpireDate() != null) {
            var8 = new StringBuilder();
            var8.append("<Transition><Date>");
            var8.append(var6.getArchiveExpireDate());
            var8.append("</Date><StorageClass>Archive</StorageClass></Transition>");
            var4.append(var8.toString());
         }
      }

      var4.append("</LifecycleConfiguration>");
      byte[] var10 = var4.toString().getBytes("utf-8");
      long var2 = (long)var10.length;
      this.setContent(new ByteArrayInputStream(var10));
      this.setContentLength(var2);
   }

   public void putBucketLoggingRequestBodyMarshall(String var1, String var2) throws UnsupportedEncodingException {
      StringBuffer var5 = new StringBuffer();
      var5.append("<BucketLoggingStatus>");
      if (var1 != null) {
         StringBuilder var6 = new StringBuilder();
         var6.append("<LoggingEnabled><TargetBucket>");
         var6.append(var1);
         var6.append("</TargetBucket>");
         var5.append(var6.toString());
         if (var2 != null) {
            StringBuilder var7 = new StringBuilder();
            var7.append("<TargetPrefix>");
            var7.append(var2);
            var7.append("</TargetPrefix>");
            var5.append(var7.toString());
         }

         var5.append("</LoggingEnabled>");
      }

      var5.append("</BucketLoggingStatus>");
      byte[] var8 = var5.toString().getBytes("utf-8");
      long var3 = (long)var8.length;
      this.setContent(new ByteArrayInputStream(var8));
      this.setContentLength(var3);
   }

   public void putBucketRefererRequestBodyMarshall(ArrayList<String> var1, boolean var2) throws UnsupportedEncodingException {
      StringBuffer var6 = new StringBuffer();
      var6.append("<RefererConfiguration>");
      StringBuilder var7 = new StringBuilder();
      var7.append("<AllowEmptyReferer>");
      String var5;
      if (var2) {
         var5 = "true";
      } else {
         var5 = "false";
      }

      var7.append(var5);
      var7.append("</AllowEmptyReferer>");
      var6.append(var7.toString());
      if (var1 != null && var1.size() > 0) {
         var6.append("<RefererList>");
         Iterator var10 = var1.iterator();

         while(var10.hasNext()) {
            String var8 = (String)var10.next();
            var7 = new StringBuilder();
            var7.append("<Referer>");
            var7.append(var8);
            var7.append("</Referer>");
            var6.append(var7.toString());
         }

         var6.append("</RefererList>");
      }

      var6.append("</RefererConfiguration>");
      byte[] var9 = var6.toString().getBytes("utf-8");
      long var3 = (long)var9.length;
      this.setContent(new ByteArrayInputStream(var9));
      this.setContentLength(var3);
   }

   public void setBucketName(String var1) {
      this.bucketName = var1;
   }

   public void setCheckCRC64(boolean var1) {
      this.checkCRC64 = var1;
   }

   public void setCredentialProvider(OSSCredentialProvider var1) {
      this.credentialProvider = var1;
   }

   public void setEndpoint(URI var1) {
      this.endpoint = var1;
   }

   public void setHttpDnsEnable(boolean var1) {
      this.httpDnsEnable = var1;
   }

   public void setIsAuthorizationRequired(boolean var1) {
      this.isAuthorizationRequired = var1;
   }

   public void setIsInCustomCnameExcludeList(boolean var1) {
      this.isInCustomCnameExcludeList = var1;
   }

   public void setMethod(HttpMethod var1) {
      this.method = var1;
   }

   public void setObjectKey(String var1) {
      this.objectKey = var1;
   }

   public void setParameters(Map<String, String> var1) {
      this.parameters = var1;
   }

   public void setService(URI var1) {
      this.service = var1;
   }

   public void setUploadData(byte[] var1) {
      this.uploadData = var1;
   }

   public void setUploadFilePath(String var1) {
      this.uploadFilePath = var1;
   }
}
