package com.liulishuo.filedownloader.message;

import android.os.Parcel;

public abstract class LargeMessageSnapshot extends MessageSnapshot {
   LargeMessageSnapshot(int var1) {
      super(var1);
      this.isLargeFile = true;
   }

   LargeMessageSnapshot(Parcel var1) {
      super(var1);
   }

   public int getSmallSofarBytes() {
      return this.getLargeSofarBytes() > 2147483647L ? Integer.MAX_VALUE : (int)this.getLargeSofarBytes();
   }

   public int getSmallTotalBytes() {
      return this.getLargeTotalBytes() > 2147483647L ? Integer.MAX_VALUE : (int)this.getLargeTotalBytes();
   }

   public static class CompletedFlowDirectlySnapshot extends CompletedSnapshot implements IFlowDirectly {
      CompletedFlowDirectlySnapshot(int var1, boolean var2, long var3) {
         super(var1, var2, var3);
      }

      CompletedFlowDirectlySnapshot(Parcel var1) {
         super(var1);
      }
   }

   public static class CompletedSnapshot extends LargeMessageSnapshot {
      private final boolean reusedDownloadedFile;
      private final long totalBytes;

      CompletedSnapshot(int var1, boolean var2, long var3) {
         super(var1);
         this.reusedDownloadedFile = var2;
         this.totalBytes = var3;
      }

      CompletedSnapshot(Parcel var1) {
         super(var1);
         boolean var2;
         if (var1.readByte() != 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         this.reusedDownloadedFile = var2;
         this.totalBytes = var1.readLong();
      }

      public int describeContents() {
         return 0;
      }

      public long getLargeTotalBytes() {
         return this.totalBytes;
      }

      public byte getStatus() {
         return -3;
      }

      public boolean isReusedDownloadedFile() {
         return this.reusedDownloadedFile;
      }

      public void writeToParcel(Parcel var1, int var2) {
         super.writeToParcel(var1, var2);
         var1.writeByte(this.reusedDownloadedFile);
         var1.writeLong(this.totalBytes);
      }
   }

   public static class ConnectedMessageSnapshot extends LargeMessageSnapshot {
      private final String etag;
      private final String fileName;
      private final boolean resuming;
      private final long totalBytes;

      ConnectedMessageSnapshot(int var1, boolean var2, long var3, String var5, String var6) {
         super(var1);
         this.resuming = var2;
         this.totalBytes = var3;
         this.etag = var5;
         this.fileName = var6;
      }

      ConnectedMessageSnapshot(Parcel var1) {
         super(var1);
         boolean var2;
         if (var1.readByte() != 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         this.resuming = var2;
         this.totalBytes = var1.readLong();
         this.etag = var1.readString();
         this.fileName = var1.readString();
      }

      public int describeContents() {
         return 0;
      }

      public String getEtag() {
         return this.etag;
      }

      public String getFileName() {
         return this.fileName;
      }

      public long getLargeTotalBytes() {
         return this.totalBytes;
      }

      public byte getStatus() {
         return 2;
      }

      public boolean isResuming() {
         return this.resuming;
      }

      public void writeToParcel(Parcel var1, int var2) {
         super.writeToParcel(var1, var2);
         var1.writeByte(this.resuming);
         var1.writeLong(this.totalBytes);
         var1.writeString(this.etag);
         var1.writeString(this.fileName);
      }
   }

   public static class ErrorMessageSnapshot extends LargeMessageSnapshot {
      private final long sofarBytes;
      private final Throwable throwable;

      ErrorMessageSnapshot(int var1, long var2, Throwable var4) {
         super(var1);
         this.sofarBytes = var2;
         this.throwable = var4;
      }

      ErrorMessageSnapshot(Parcel var1) {
         super(var1);
         this.sofarBytes = var1.readLong();
         this.throwable = (Throwable)var1.readSerializable();
      }

      public int describeContents() {
         return 0;
      }

      public long getLargeSofarBytes() {
         return this.sofarBytes;
      }

      public byte getStatus() {
         return -1;
      }

      public Throwable getThrowable() {
         return this.throwable;
      }

      public void writeToParcel(Parcel var1, int var2) {
         super.writeToParcel(var1, var2);
         var1.writeLong(this.sofarBytes);
         var1.writeSerializable(this.throwable);
      }
   }

   public static class PausedSnapshot extends PendingMessageSnapshot {
      PausedSnapshot(int var1, long var2, long var4) {
         super(var1, var2, var4);
      }

      public byte getStatus() {
         return -2;
      }
   }

   public static class PendingMessageSnapshot extends LargeMessageSnapshot {
      private final long sofarBytes;
      private final long totalBytes;

      PendingMessageSnapshot(int var1, long var2, long var4) {
         super(var1);
         this.sofarBytes = var2;
         this.totalBytes = var4;
      }

      PendingMessageSnapshot(Parcel var1) {
         super(var1);
         this.sofarBytes = var1.readLong();
         this.totalBytes = var1.readLong();
      }

      PendingMessageSnapshot(PendingMessageSnapshot var1) {
         this(var1.getId(), var1.getLargeSofarBytes(), var1.getLargeTotalBytes());
      }

      public int describeContents() {
         return 0;
      }

      public long getLargeSofarBytes() {
         return this.sofarBytes;
      }

      public long getLargeTotalBytes() {
         return this.totalBytes;
      }

      public byte getStatus() {
         return 1;
      }

      public void writeToParcel(Parcel var1, int var2) {
         super.writeToParcel(var1, var2);
         var1.writeLong(this.sofarBytes);
         var1.writeLong(this.totalBytes);
      }
   }

   public static class ProgressMessageSnapshot extends LargeMessageSnapshot {
      private final long sofarBytes;

      ProgressMessageSnapshot(int var1, long var2) {
         super(var1);
         this.sofarBytes = var2;
      }

      ProgressMessageSnapshot(Parcel var1) {
         super(var1);
         this.sofarBytes = var1.readLong();
      }

      public int describeContents() {
         return 0;
      }

      public long getLargeSofarBytes() {
         return this.sofarBytes;
      }

      public byte getStatus() {
         return 3;
      }

      public void writeToParcel(Parcel var1, int var2) {
         super.writeToParcel(var1, var2);
         var1.writeLong(this.sofarBytes);
      }
   }

   public static class RetryMessageSnapshot extends ErrorMessageSnapshot {
      private final int retryingTimes;

      RetryMessageSnapshot(int var1, long var2, Throwable var4, int var5) {
         super(var1, var2, var4);
         this.retryingTimes = var5;
      }

      RetryMessageSnapshot(Parcel var1) {
         super(var1);
         this.retryingTimes = var1.readInt();
      }

      public int describeContents() {
         return 0;
      }

      public int getRetryingTimes() {
         return this.retryingTimes;
      }

      public byte getStatus() {
         return 5;
      }

      public void writeToParcel(Parcel var1, int var2) {
         super.writeToParcel(var1, var2);
         var1.writeInt(this.retryingTimes);
      }
   }

   public static class WarnFlowDirectlySnapshot extends WarnMessageSnapshot implements IFlowDirectly {
      WarnFlowDirectlySnapshot(int var1, long var2, long var4) {
         super(var1, var2, var4);
      }

      WarnFlowDirectlySnapshot(Parcel var1) {
         super(var1);
      }
   }

   public static class WarnMessageSnapshot extends PendingMessageSnapshot implements MessageSnapshot.IWarnMessageSnapshot {
      WarnMessageSnapshot(int var1, long var2, long var4) {
         super(var1, var2, var4);
      }

      WarnMessageSnapshot(Parcel var1) {
         super(var1);
      }

      public byte getStatus() {
         return -4;
      }

      public MessageSnapshot turnToPending() {
         return new PendingMessageSnapshot(this);
      }
   }
}
