package com.alibaba.sdk.android.oss.model;

import com.alibaba.sdk.android.oss.common.utils.CaseInsensitiveHashMap;
import com.alibaba.sdk.android.oss.common.utils.DateUtil;
import java.text.ParseException;
import java.util.Collections;
import java.util.Date;
import java.util.Map;

public class ObjectMetadata {
   public static final String AES_256_SERVER_SIDE_ENCRYPTION = "AES256";
   private Map<String, Object> metadata = new CaseInsensitiveHashMap();
   private Map<String, String> userMetadata = new CaseInsensitiveHashMap();

   public void addUserMetadata(String var1, String var2) {
      this.userMetadata.put(var1, var2);
   }

   public String getCacheControl() {
      return (String)this.metadata.get("Cache-Control");
   }

   public String getContentDisposition() {
      return (String)this.metadata.get("Content-Disposition");
   }

   public String getContentEncoding() {
      return (String)this.metadata.get("Content-Encoding");
   }

   public long getContentLength() {
      Long var1 = (Long)this.metadata.get("Content-Length");
      return var1 == null ? 0L : var1;
   }

   public String getContentMD5() {
      return (String)this.metadata.get("Content-MD5");
   }

   public String getContentType() {
      return (String)this.metadata.get("Content-Type");
   }

   public String getETag() {
      return (String)this.metadata.get("ETag");
   }

   public Date getExpirationTime() throws ParseException {
      return DateUtil.parseRfc822Date((String)this.metadata.get("Expires"));
   }

   public Date getLastModified() {
      return (Date)this.metadata.get("Last-Modified");
   }

   public String getObjectType() {
      return (String)this.metadata.get("x-oss-object-type");
   }

   public String getRawExpiresValue() {
      return (String)this.metadata.get("Expires");
   }

   public Map<String, Object> getRawMetadata() {
      return Collections.unmodifiableMap(this.metadata);
   }

   public String getSHA1() {
      return (String)this.metadata.get("x-oss-hash-sha1");
   }

   public String getServerSideEncryption() {
      return (String)this.metadata.get("x-oss-server-side-encryption");
   }

   public Map<String, String> getUserMetadata() {
      return this.userMetadata;
   }

   public void setCacheControl(String var1) {
      this.metadata.put("Cache-Control", var1);
   }

   public void setContentDisposition(String var1) {
      this.metadata.put("Content-Disposition", var1);
   }

   public void setContentEncoding(String var1) {
      this.metadata.put("Content-Encoding", var1);
   }

   public void setContentLength(long var1) {
      if (var1 <= 5368709120L) {
         this.metadata.put("Content-Length", var1);
      } else {
         throw new IllegalArgumentException("The content length could not be more than 5GB.");
      }
   }

   public void setContentMD5(String var1) {
      this.metadata.put("Content-MD5", var1);
   }

   public void setContentType(String var1) {
      this.metadata.put("Content-Type", var1);
   }

   public void setExpirationTime(Date var1) {
      this.metadata.put("Expires", DateUtil.formatRfc822Date(var1));
   }

   public void setHeader(String var1, Object var2) {
      this.metadata.put(var1, var2);
   }

   public void setLastModified(Date var1) {
      this.metadata.put("Last-Modified", var1);
   }

   public void setSHA1(String var1) {
      this.metadata.put("x-oss-hash-sha1", var1);
   }

   public void setServerSideEncryption(String var1) {
      this.metadata.put("x-oss-server-side-encryption", var1);
   }

   public void setUserMetadata(Map<String, String> var1) {
      this.userMetadata.clear();
      if (var1 != null && !var1.isEmpty()) {
         this.userMetadata.putAll(var1);
      }

   }

   public String toString() {
      String var1;
      try {
         var1 = this.getExpirationTime().toString();
      } catch (Exception var3) {
         var1 = "";
      }

      StringBuilder var2 = new StringBuilder();
      var2.append("Last-Modified:");
      var2.append(this.getLastModified());
      var2.append("\n");
      var2.append("Expires");
      var2.append(":");
      var2.append(var1);
      var2.append("\nrawExpires:");
      var2.append(this.getRawExpiresValue());
      var2.append("\n");
      var2.append("Content-MD5");
      var2.append(":");
      var2.append(this.getContentMD5());
      var2.append("\n");
      var2.append("x-oss-object-type");
      var2.append(":");
      var2.append(this.getObjectType());
      var2.append("\n");
      var2.append("x-oss-server-side-encryption");
      var2.append(":");
      var2.append(this.getServerSideEncryption());
      var2.append("\n");
      var2.append("Content-Disposition");
      var2.append(":");
      var2.append(this.getContentDisposition());
      var2.append("\n");
      var2.append("Content-Encoding");
      var2.append(":");
      var2.append(this.getContentEncoding());
      var2.append("\n");
      var2.append("Cache-Control");
      var2.append(":");
      var2.append(this.getCacheControl());
      var2.append("\n");
      var2.append("ETag");
      var2.append(":");
      var2.append(this.getETag());
      var2.append("\n");
      return var2.toString();
   }
}
