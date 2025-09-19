package com.liulishuo.filedownloader.message;

import android.os.Parcel;

public abstract class SmallMessageSnapshot extends MessageSnapshot {
   SmallMessageSnapshot(int var1) {
      super(var1);
      this.isLargeFile = false;
   }

   SmallMessageSnapshot(Parcel var1) {
      super(var1);
   }

   public long getLargeSofarBytes() {
      return (long)this.getSmallSofarBytes();
   }

   public long getLargeTotalBytes() {
      return (long)this.getSmallTotalBytes();
   }

   public static class CompletedFlowDirectlySnapshot extends CompletedSnapshot implements IFlowDirectly {
      CompletedFlowDirectlySnapshot(int var1, boolean var2, int var3) {
         super(var1, var2, var3);
      }

      CompletedFlowDirectlySnapshot(Parcel var1) {
         super(var1);
      }
   }

   public static class CompletedSnapshot extends SmallMessageSnapshot {
      private final boolean reusedDownloadedFile;
      private final int totalBytes;

      CompletedSnapshot(int var1, boolean var2, int var3) {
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
         this.totalBytes = var1.readInt();
      }

      public int describeContents() {
         return 0;
      }

      public int getSmallTotalBytes() {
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
         var1.writeInt(this.totalBytes);
      }
   }

   public static class ConnectedMessageSnapshot extends SmallMessageSnapshot {
      private final String etag;
      private final String fileName;
      private final boolean resuming;
      private final int totalBytes;

      ConnectedMessageSnapshot(int var1, boolean var2, int var3, String var4, String var5) {
         super(var1);
         this.resuming = var2;
         this.totalBytes = var3;
         this.etag = var4;
         this.fileName = var5;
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
         this.totalBytes = var1.readInt();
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

      public int getSmallTotalBytes() {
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
         var1.writeInt(this.totalBytes);
         var1.writeString(this.etag);
         var1.writeString(this.fileName);
      }
   }

   public static class ErrorMessageSnapshot extends SmallMessageSnapshot {
      private final int sofarBytes;
      private final Throwable throwable;

      ErrorMessageSnapshot(int var1, int var2, Throwable var3) {
         super(var1);
         this.sofarBytes = var2;
         this.throwable = var3;
      }

      ErrorMessageSnapshot(Parcel var1) {
         super(var1);
         this.sofarBytes = var1.readInt();
         this.throwable = (Throwable)var1.readSerializable();
      }

      public int describeContents() {
         return 0;
      }

      public int getSmallSofarBytes() {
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
         var1.writeInt(this.sofarBytes);
         var1.writeSerializable(this.throwable);
      }
   }

   public static class PausedSnapshot extends PendingMessageSnapshot {
      PausedSnapshot(int var1, int var2, int var3) {
         super(var1, var2, var3);
      }

      public byte getStatus() {
         return -2;
      }
   }

   public static class PendingMessageSnapshot extends SmallMessageSnapshot {
      private final int sofarBytes;
      private final int totalBytes;

      PendingMessageSnapshot(int var1, int var2, int var3) {
         super(var1);
         this.sofarBytes = var2;
         this.totalBytes = var3;
      }

      PendingMessageSnapshot(Parcel var1) {
         super(var1);
         this.sofarBytes = var1.readInt();
         this.totalBytes = var1.readInt();
      }

      PendingMessageSnapshot(PendingMessageSnapshot var1) {
         this(var1.getId(), var1.getSmallSofarBytes(), var1.getSmallTotalBytes());
      }

      public int getSmallSofarBytes() {
         return this.sofarBytes;
      }

      public int getSmallTotalBytes() {
         return this.totalBytes;
      }

      public byte getStatus() {
         return 1;
      }

      public void writeToParcel(Parcel var1, int var2) {
         super.writeToParcel(var1, var2);
         var1.writeInt(this.sofarBytes);
         var1.writeInt(this.totalBytes);
      }
   }

   public static class ProgressMessageSnapshot extends SmallMessageSnapshot {
      private final int sofarBytes;

      ProgressMessageSnapshot(int var1, int var2) {
         super(var1);
         this.sofarBytes = var2;
      }

      ProgressMessageSnapshot(Parcel var1) {
         super(var1);
         this.sofarBytes = var1.readInt();
      }

      public int describeContents() {
         return 0;
      }

      public int getSmallSofarBytes() {
         return this.sofarBytes;
      }

      public byte getStatus() {
         return 3;
      }

      public void writeToParcel(Parcel var1, int var2) {
         super.writeToParcel(var1, var2);
         var1.writeInt(this.sofarBytes);
      }
   }

   public static class RetryMessageSnapshot extends ErrorMessageSnapshot {
      private final int retryingTimes;

      RetryMessageSnapshot(int var1, int var2, Throwable var3, int var4) {
         super(var1, var2, var3);
         this.retryingTimes = var4;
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
      WarnFlowDirectlySnapshot(int var1, int var2, int var3) {
         super(var1, var2, var3);
      }

      WarnFlowDirectlySnapshot(Parcel var1) {
         super(var1);
      }
   }

   public static class WarnMessageSnapshot extends PendingMessageSnapshot implements MessageSnapshot.IWarnMessageSnapshot {
      WarnMessageSnapshot(int var1, int var2, int var3) {
         super(var1, var2, var3);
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
