package com.liulishuo.filedownloader.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.liulishuo.filedownloader.util.FileDownloadUtils;

public class FileDownloadTaskAtom implements Parcelable {
   public static final Parcelable.Creator<FileDownloadTaskAtom> CREATOR = new Parcelable.Creator<FileDownloadTaskAtom>() {
      public FileDownloadTaskAtom createFromParcel(Parcel var1) {
         return new FileDownloadTaskAtom(var1);
      }

      public FileDownloadTaskAtom[] newArray(int var1) {
         return new FileDownloadTaskAtom[var1];
      }
   };
   private int id;
   private String path;
   private long totalBytes;
   private String url;

   protected FileDownloadTaskAtom(Parcel var1) {
      this.url = var1.readString();
      this.path = var1.readString();
      this.totalBytes = var1.readLong();
   }

   public FileDownloadTaskAtom(String var1, String var2, long var3) {
      this.setUrl(var1);
      this.setPath(var2);
      this.setTotalBytes(var3);
   }

   public int describeContents() {
      return 0;
   }

   public int getId() {
      int var1 = this.id;
      if (var1 != 0) {
         return var1;
      } else {
         var1 = FileDownloadUtils.generateId(this.getUrl(), this.getPath());
         this.id = var1;
         return var1;
      }
   }

   public String getPath() {
      return this.path;
   }

   public long getTotalBytes() {
      return this.totalBytes;
   }

   public String getUrl() {
      return this.url;
   }

   public void setPath(String var1) {
      this.path = var1;
   }

   public void setTotalBytes(long var1) {
      this.totalBytes = var1;
   }

   public void setUrl(String var1) {
      this.url = var1;
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeString(this.url);
      var1.writeString(this.path);
      var1.writeLong(this.totalBytes);
   }
}
