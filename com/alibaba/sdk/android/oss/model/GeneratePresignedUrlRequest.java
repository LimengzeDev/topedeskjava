package com.alibaba.sdk.android.oss.model;

import com.alibaba.sdk.android.oss.common.HttpMethod;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class GeneratePresignedUrlRequest {
   private String bucketName;
   private String contentMD5;
   private String contentType;
   private long expiration;
   private String key;
   private HttpMethod method;
   private String process;
   private Map<String, String> queryParam;

   public GeneratePresignedUrlRequest(String var1, String var2) {
      this(var1, var2, 3600L);
   }

   public GeneratePresignedUrlRequest(String var1, String var2, long var3) {
      this(var1, var2, 3600L, HttpMethod.GET);
   }

   public GeneratePresignedUrlRequest(String var1, String var2, long var3, HttpMethod var5) {
      this.queryParam = new HashMap();
      this.bucketName = var1;
      this.key = var2;
      this.expiration = var3;
      this.method = var5;
   }

   public void addQueryParameter(String var1, String var2) {
      this.queryParam.put(var1, var2);
   }

   public String getBucketName() {
      return this.bucketName;
   }

   public String getContentMD5() {
      return this.contentMD5;
   }

   public String getContentType() {
      return this.contentType;
   }

   public long getExpiration() {
      return this.expiration;
   }

   public String getKey() {
      return this.key;
   }

   public HttpMethod getMethod() {
      return this.method;
   }

   public String getProcess() {
      return this.process;
   }

   public Map<String, String> getQueryParameter() {
      return this.queryParam;
   }

   public void setBucketName(String var1) {
      this.bucketName = var1;
   }

   public void setContentMD5(String var1) {
      this.contentMD5 = var1;
   }

   public void setContentType(String var1) {
      this.contentType = var1;
   }

   public void setExpiration(long var1) {
      this.expiration = var1;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public void setMethod(HttpMethod var1) {
      if (var1 != HttpMethod.GET && var1 != HttpMethod.PUT) {
         throw new IllegalArgumentException("Only GET or PUT is supported!");
      } else {
         this.method = var1;
      }
   }

   public void setProcess(String var1) {
      this.process = var1;
   }

   public void setQueryParameter(Map<String, String> var1) {
      Objects.requireNonNull(var1, "The argument 'queryParameter' is null.");
      Map var2 = this.queryParam;
      if (var2 != null && var2.size() > 0) {
         this.queryParam.clear();
      }

      this.queryParam.putAll(var1);
   }
}
