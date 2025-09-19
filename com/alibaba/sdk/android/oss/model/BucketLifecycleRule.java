package com.alibaba.sdk.android.oss.model;

public class BucketLifecycleRule {
   private String mArchiveDays;
   private String mArchiveExpireDate;
   private String mDays;
   private String mExpireDate;
   private String mIADays;
   private String mIAExpireDate;
   private String mIdentifier;
   private String mMultipartDays;
   private String mMultipartExpireDate;
   private String mPrefix;
   private boolean mStatus;

   public String getArchiveDays() {
      return this.mArchiveDays;
   }

   public String getArchiveExpireDate() {
      return this.mArchiveExpireDate;
   }

   public String getDays() {
      return this.mDays;
   }

   public String getExpireDate() {
      return this.mExpireDate;
   }

   public String getIADays() {
      return this.mIADays;
   }

   public String getIAExpireDate() {
      return this.mIAExpireDate;
   }

   public String getIdentifier() {
      return this.mIdentifier;
   }

   public String getMultipartDays() {
      return this.mMultipartDays;
   }

   public String getMultipartExpireDate() {
      return this.mMultipartExpireDate;
   }

   public String getPrefix() {
      return this.mPrefix;
   }

   public boolean getStatus() {
      return this.mStatus;
   }

   public void setArchiveDays(String var1) {
      this.mArchiveDays = var1;
   }

   public void setArchiveExpireDate(String var1) {
      this.mArchiveExpireDate = var1;
   }

   public void setDays(String var1) {
      this.mDays = var1;
   }

   public void setExpireDate(String var1) {
      this.mExpireDate = var1;
   }

   public void setIADays(String var1) {
      this.mIADays = var1;
   }

   public void setIAExpireDate(String var1) {
      this.mIAExpireDate = var1;
   }

   public void setIdentifier(String var1) {
      this.mIdentifier = var1;
   }

   public void setMultipartDays(String var1) {
      this.mMultipartDays = var1;
   }

   public void setMultipartExpireDate(String var1) {
      this.mMultipartExpireDate = var1;
   }

   public void setPrefix(String var1) {
      this.mPrefix = var1;
   }

   public void setStatus(boolean var1) {
      this.mStatus = var1;
   }
}
