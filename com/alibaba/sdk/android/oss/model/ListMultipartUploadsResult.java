package com.alibaba.sdk.android.oss.model;

import android.util.Xml;
import com.alibaba.sdk.android.oss.common.utils.DateUtil;
import com.alibaba.sdk.android.oss.common.utils.OSSUtils;
import com.alibaba.sdk.android.oss.internal.ResponseMessage;
import java.util.ArrayList;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;

public class ListMultipartUploadsResult extends OSSResult {
   private String bucketName;
   private List<String> commonPrefixes = new ArrayList();
   private String delimiter;
   private boolean isTruncated;
   private String keyMarker;
   private int maxUploads;
   private List<MultipartUpload> multipartUploads = new ArrayList();
   private String nextKeyMarker;
   private String nextUploadIdMarker;
   private String prefix;
   private String uploadIdMarker;

   public void addCommonPrefix(String var1) {
      this.commonPrefixes.add(var1);
   }

   public void addMultipartUpload(MultipartUpload var1) {
      this.multipartUploads.add(var1);
   }

   public String getBucketName() {
      return this.bucketName;
   }

   public List<String> getCommonPrefixes() {
      return this.commonPrefixes;
   }

   public String getDelimiter() {
      return this.delimiter;
   }

   public String getKeyMarker() {
      return this.keyMarker;
   }

   public int getMaxUploads() {
      return this.maxUploads;
   }

   public List<MultipartUpload> getMultipartUploads() {
      return this.multipartUploads;
   }

   public String getNextKeyMarker() {
      return this.nextKeyMarker;
   }

   public String getNextUploadIdMarker() {
      return this.nextUploadIdMarker;
   }

   public String getPrefix() {
      return this.prefix;
   }

   public String getUploadIdMarker() {
      return this.uploadIdMarker;
   }

   public boolean isTruncated() {
      return this.isTruncated;
   }

   public ListMultipartUploadsResult parseData(ResponseMessage var1) throws Exception {
      ArrayList var8 = new ArrayList();
      XmlPullParser var7 = Xml.newPullParser();
      var7.setInput(var1.getContent(), "utf-8");
      int var2 = var7.getEventType();
      MultipartUpload var6 = null;
      boolean var4 = false;

      while(var2 != 1) {
         boolean var3;
         MultipartUpload var10;
         if (var2 != 2) {
            if (var2 != 3) {
               var10 = var6;
               var3 = var4;
            } else if ("Upload".equals(var7.getName())) {
               var8.add(var6);
               var10 = var6;
               var3 = var4;
            } else {
               var10 = var6;
               var3 = var4;
               if ("CommonPrefixes".equals(var7.getName())) {
                  var3 = false;
                  var10 = var6;
               }
            }
         } else {
            String var9 = var7.getName();
            if ("Bucket".equals(var9)) {
               this.setBucketName(var7.nextText());
               var10 = var6;
               var3 = var4;
            } else if ("Delimiter".equals(var9)) {
               this.setDelimiter(var7.nextText());
               var10 = var6;
               var3 = var4;
            } else if ("Prefix".equals(var9)) {
               if (var4) {
                  var9 = var7.nextText();
                  var10 = var6;
                  var3 = var4;
                  if (!OSSUtils.isEmptyString(var9)) {
                     this.addCommonPrefix(var9);
                     var10 = var6;
                     var3 = var4;
                  }
               } else {
                  this.setPrefix(var7.nextText());
                  var10 = var6;
                  var3 = var4;
               }
            } else if ("MaxUploads".equals(var9)) {
               var9 = var7.nextText();
               var10 = var6;
               var3 = var4;
               if (!OSSUtils.isEmptyString(var9)) {
                  this.setMaxUploads(Integer.valueOf(var9));
                  var10 = var6;
                  var3 = var4;
               }
            } else if ("IsTruncated".equals(var9)) {
               var9 = var7.nextText();
               var10 = var6;
               var3 = var4;
               if (!OSSUtils.isEmptyString(var9)) {
                  this.setTruncated(Boolean.valueOf(var9));
                  var10 = var6;
                  var3 = var4;
               }
            } else if ("KeyMarker".equals(var9)) {
               this.setKeyMarker(var7.nextText());
               var10 = var6;
               var3 = var4;
            } else if ("UploadIdMarker".equals(var9)) {
               this.setUploadIdMarker(var7.nextText());
               var10 = var6;
               var3 = var4;
            } else if ("NextKeyMarker".equals(var9)) {
               this.setNextKeyMarker(var7.nextText());
               var10 = var6;
               var3 = var4;
            } else if ("NextUploadIdMarker".equals(var9)) {
               this.setNextUploadIdMarker(var7.nextText());
               var10 = var6;
               var3 = var4;
            } else if ("Upload".equals(var9)) {
               var10 = new MultipartUpload();
               var3 = var4;
            } else if ("Key".equals(var9)) {
               var6.setKey(var7.nextText());
               var10 = var6;
               var3 = var4;
            } else if ("UploadId".equals(var9)) {
               var6.setUploadId(var7.nextText());
               var10 = var6;
               var3 = var4;
            } else if ("Initiated".equals(var9)) {
               var6.setInitiated(DateUtil.parseIso8601Date(var7.nextText()));
               var10 = var6;
               var3 = var4;
            } else if ("StorageClass".equals(var9)) {
               var6.setStorageClass(var7.nextText());
               var10 = var6;
               var3 = var4;
            } else {
               var10 = var6;
               var3 = var4;
               if ("CommonPrefixes".equals(var9)) {
                  var3 = true;
                  var10 = var6;
               }
            }
         }

         int var5 = var7.next();
         var6 = var10;
         var4 = var3;
         var2 = var5;
         if (var5 == 4) {
            var2 = var7.next();
            var6 = var10;
            var4 = var3;
         }
      }

      if (var8.size() > 0) {
         this.setMultipartUploads(var8);
      }

      return this;
   }

   public void setBucketName(String var1) {
      this.bucketName = var1;
   }

   public void setCommonPrefixes(List<String> var1) {
      this.commonPrefixes.clear();
      if (var1 != null && !var1.isEmpty()) {
         this.commonPrefixes.addAll(var1);
      }

   }

   public void setDelimiter(String var1) {
      this.delimiter = var1;
   }

   public void setKeyMarker(String var1) {
      this.keyMarker = var1;
   }

   public void setMaxUploads(int var1) {
      this.maxUploads = var1;
   }

   public void setMultipartUploads(List<MultipartUpload> var1) {
      this.multipartUploads.clear();
      if (var1 != null && !var1.isEmpty()) {
         this.multipartUploads.addAll(var1);
      }

   }

   public void setNextKeyMarker(String var1) {
      this.nextKeyMarker = var1;
   }

   public void setNextUploadIdMarker(String var1) {
      this.nextUploadIdMarker = var1;
   }

   public void setPrefix(String var1) {
      this.prefix = var1;
   }

   public void setTruncated(boolean var1) {
      this.isTruncated = var1;
   }

   public void setUploadIdMarker(String var1) {
      this.uploadIdMarker = var1;
   }
}
