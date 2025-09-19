package com.alibaba.sdk.android.oss.model;

import com.alibaba.sdk.android.oss.common.utils.OSSUtils;
import java.io.File;

public class ResumableUploadRequest extends MultipartUploadRequest {
   private Boolean deleteUploadOnCancelling;
   private String recordDirectory;

   public ResumableUploadRequest(String var1, String var2, String var3) {
      this(var1, var2, var3, (ObjectMetadata)null, (String)null);
   }

   public ResumableUploadRequest(String var1, String var2, String var3, ObjectMetadata var4) {
      this(var1, var2, var3, var4, (String)null);
   }

   public ResumableUploadRequest(String var1, String var2, String var3, ObjectMetadata var4, String var5) {
      super(var1, var2, var3, var4);
      this.deleteUploadOnCancelling = true;
      this.setRecordDirectory(var5);
   }

   public ResumableUploadRequest(String var1, String var2, String var3, String var4) {
      this(var1, var2, var3, (ObjectMetadata)null, var4);
   }

   public Boolean deleteUploadOnCancelling() {
      return this.deleteUploadOnCancelling;
   }

   public String getRecordDirectory() {
      return this.recordDirectory;
   }

   public void setDeleteUploadOnCancelling(Boolean var1) {
      this.deleteUploadOnCancelling = var1;
   }

   public void setRecordDirectory(String var1) {
      if (!OSSUtils.isEmptyString(var1)) {
         File var2 = new File(var1);
         if (!var2.exists() || !var2.isDirectory()) {
            throw new IllegalArgumentException("Record directory must exist, and it should be a directory!");
         }
      }

      this.recordDirectory = var1;
   }
}
