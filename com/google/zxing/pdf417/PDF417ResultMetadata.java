package com.google.zxing.pdf417;

public final class PDF417ResultMetadata {
   private String addressee;
   private int checksum = -1;
   private String fileId;
   private String fileName;
   private long fileSize = -1L;
   private boolean lastSegment;
   private int[] optionalData;
   private int segmentCount = -1;
   private int segmentIndex;
   private String sender;
   private long timestamp = -1L;

   public String getAddressee() {
      return this.addressee;
   }

   public int getChecksum() {
      return this.checksum;
   }

   public String getFileId() {
      return this.fileId;
   }

   public String getFileName() {
      return this.fileName;
   }

   public long getFileSize() {
      return this.fileSize;
   }

   @Deprecated
   public int[] getOptionalData() {
      return this.optionalData;
   }

   public int getSegmentCount() {
      return this.segmentCount;
   }

   public int getSegmentIndex() {
      return this.segmentIndex;
   }

   public String getSender() {
      return this.sender;
   }

   public long getTimestamp() {
      return this.timestamp;
   }

   public boolean isLastSegment() {
      return this.lastSegment;
   }

   public void setAddressee(String var1) {
      this.addressee = var1;
   }

   public void setChecksum(int var1) {
      this.checksum = var1;
   }

   public void setFileId(String var1) {
      this.fileId = var1;
   }

   public void setFileName(String var1) {
      this.fileName = var1;
   }

   public void setFileSize(long var1) {
      this.fileSize = var1;
   }

   public void setLastSegment(boolean var1) {
      this.lastSegment = var1;
   }

   @Deprecated
   public void setOptionalData(int[] var1) {
      this.optionalData = var1;
   }

   public void setSegmentCount(int var1) {
      this.segmentCount = var1;
   }

   public void setSegmentIndex(int var1) {
      this.segmentIndex = var1;
   }

   public void setSender(String var1) {
      this.sender = var1;
   }

   public void setTimestamp(long var1) {
      this.timestamp = var1;
   }
}
