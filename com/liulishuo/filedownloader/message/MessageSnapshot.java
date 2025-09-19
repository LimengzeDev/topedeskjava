package com.liulishuo.filedownloader.message;

import android.os.Parcel;
import android.os.Parcelable;
import com.liulishuo.filedownloader.util.FileDownloadUtils;

public abstract class MessageSnapshot implements IMessageSnapshot, Parcelable {
   public static final Parcelable.Creator<MessageSnapshot> CREATOR = new Parcelable.Creator<MessageSnapshot>() {
      public MessageSnapshot createFromParcel(Parcel var1) {
         boolean var3;
         if (var1.readByte() == 1) {
            var3 = true;
         } else {
            var3 = false;
         }

         byte var2 = var1.readByte();
         Object var4;
         if (var2 != -4) {
            if (var2 != -3) {
               if (var2 != -1) {
                  if (var2 != 1) {
                     if (var2 != 2) {
                        if (var2 != 3) {
                           if (var2 != 5) {
                              if (var2 != 6) {
                                 var4 = null;
                              } else {
                                 var4 = new StartedMessageSnapshot(var1);
                              }
                           } else if (var3) {
                              var4 = new LargeMessageSnapshot.RetryMessageSnapshot(var1);
                           } else {
                              var4 = new SmallMessageSnapshot.RetryMessageSnapshot(var1);
                           }
                        } else if (var3) {
                           var4 = new LargeMessageSnapshot.ProgressMessageSnapshot(var1);
                        } else {
                           var4 = new SmallMessageSnapshot.ProgressMessageSnapshot(var1);
                        }
                     } else if (var3) {
                        var4 = new LargeMessageSnapshot.ConnectedMessageSnapshot(var1);
                     } else {
                        var4 = new SmallMessageSnapshot.ConnectedMessageSnapshot(var1);
                     }
                  } else if (var3) {
                     var4 = new LargeMessageSnapshot.PendingMessageSnapshot(var1);
                  } else {
                     var4 = new SmallMessageSnapshot.PendingMessageSnapshot(var1);
                  }
               } else if (var3) {
                  var4 = new LargeMessageSnapshot.ErrorMessageSnapshot(var1);
               } else {
                  var4 = new SmallMessageSnapshot.ErrorMessageSnapshot(var1);
               }
            } else if (var3) {
               var4 = new LargeMessageSnapshot.CompletedSnapshot(var1);
            } else {
               var4 = new SmallMessageSnapshot.CompletedSnapshot(var1);
            }
         } else if (var3) {
            var4 = new LargeMessageSnapshot.WarnMessageSnapshot(var1);
         } else {
            var4 = new SmallMessageSnapshot.WarnMessageSnapshot(var1);
         }

         if (var4 != null) {
            ((MessageSnapshot)var4).isLargeFile = var3;
            return (MessageSnapshot)var4;
         } else {
            StringBuilder var5 = new StringBuilder();
            var5.append("Can't restore the snapshot because unknown status: ");
            var5.append(var2);
            throw new IllegalStateException(var5.toString());
         }
      }

      public MessageSnapshot[] newArray(int var1) {
         return new MessageSnapshot[var1];
      }
   };
   private final int id;
   protected boolean isLargeFile;

   MessageSnapshot(int var1) {
      this.id = var1;
   }

   MessageSnapshot(Parcel var1) {
      this.id = var1.readInt();
   }

   public int describeContents() {
      return 0;
   }

   public String getEtag() {
      throw new NoFieldException("getEtag", this);
   }

   public String getFileName() {
      throw new NoFieldException("getFileName", this);
   }

   public int getId() {
      return this.id;
   }

   public long getLargeSofarBytes() {
      throw new NoFieldException("getLargeSofarBytes", this);
   }

   public long getLargeTotalBytes() {
      throw new NoFieldException("getLargeTotalBytes", this);
   }

   public int getRetryingTimes() {
      throw new NoFieldException("getRetryingTimes", this);
   }

   public int getSmallSofarBytes() {
      throw new NoFieldException("getSmallSofarBytes", this);
   }

   public int getSmallTotalBytes() {
      throw new NoFieldException("getSmallTotalBytes", this);
   }

   public Throwable getThrowable() {
      throw new NoFieldException("getThrowable", this);
   }

   public boolean isLargeFile() {
      return this.isLargeFile;
   }

   public boolean isResuming() {
      throw new NoFieldException("isResuming", this);
   }

   public boolean isReusedDownloadedFile() {
      throw new NoFieldException("isReusedDownloadedFile", this);
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeByte((byte)this.isLargeFile);
      var1.writeByte(this.getStatus());
      var1.writeInt(this.id);
   }

   public interface IWarnMessageSnapshot {
      MessageSnapshot turnToPending();
   }

   public static class NoFieldException extends IllegalStateException {
      NoFieldException(String var1, MessageSnapshot var2) {
         super(FileDownloadUtils.formatString("There isn't a field for '%s' in this message %d %d %s", var1, var2.getId(), var2.getStatus(), var2.getClass().getName()));
      }
   }

   public static class StartedMessageSnapshot extends MessageSnapshot {
      StartedMessageSnapshot(int var1) {
         super(var1);
      }

      StartedMessageSnapshot(Parcel var1) {
         super(var1);
      }

      public byte getStatus() {
         return 6;
      }
   }
}
