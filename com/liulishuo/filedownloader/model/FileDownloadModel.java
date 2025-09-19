package com.liulishuo.filedownloader.model;

import android.content.ContentValues;
import android.os.Parcel;
import android.os.Parcelable;
import com.liulishuo.filedownloader.util.FileDownloadUtils;
import java.io.File;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class FileDownloadModel implements Parcelable {
   public static final String CONNECTION_COUNT = "connectionCount";
   public static final Parcelable.Creator<FileDownloadModel> CREATOR = new Parcelable.Creator<FileDownloadModel>() {
      public FileDownloadModel createFromParcel(Parcel var1) {
         return new FileDownloadModel(var1);
      }

      public FileDownloadModel[] newArray(int var1) {
         return new FileDownloadModel[var1];
      }
   };
   public static final int DEFAULT_CALLBACK_PROGRESS_TIMES = 100;
   public static final String ERR_MSG = "errMsg";
   public static final String ETAG = "etag";
   public static final String FILENAME = "filename";
   public static final String ID = "_id";
   public static final String PATH = "path";
   public static final String PATH_AS_DIRECTORY = "pathAsDirectory";
   public static final String SOFAR = "sofar";
   public static final String STATUS = "status";
   public static final String TOTAL = "total";
   public static final int TOTAL_VALUE_IN_CHUNKED_RESOURCE = -1;
   public static final String URL = "url";
   private int connectionCount;
   private String eTag;
   private String errMsg;
   private String filename;
   private int id;
   private boolean isLargeFile;
   private String path;
   private boolean pathAsDirectory;
   private final AtomicLong soFar;
   private final AtomicInteger status;
   private long total;
   private String url;

   public FileDownloadModel() {
      this.soFar = new AtomicLong();
      this.status = new AtomicInteger();
   }

   protected FileDownloadModel(Parcel var1) {
      this.id = var1.readInt();
      this.url = var1.readString();
      this.path = var1.readString();
      byte var2 = var1.readByte();
      boolean var4 = true;
      boolean var3;
      if (var2 != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.pathAsDirectory = var3;
      this.filename = var1.readString();
      this.status = new AtomicInteger(var1.readByte());
      this.soFar = new AtomicLong(var1.readLong());
      this.total = var1.readLong();
      this.errMsg = var1.readString();
      this.eTag = var1.readString();
      this.connectionCount = var1.readInt();
      if (var1.readByte() != 0) {
         var3 = var4;
      } else {
         var3 = false;
      }

      this.isLargeFile = var3;
   }

   public void deleteTargetFile() {
      String var1 = this.getTargetFilePath();
      if (var1 != null) {
         File var2 = new File(var1);
         if (var2.exists()) {
            var2.delete();
         }
      }

   }

   public void deleteTaskFiles() {
      this.deleteTempFile();
      this.deleteTargetFile();
   }

   public void deleteTempFile() {
      String var1 = this.getTempFilePath();
      if (var1 != null) {
         File var2 = new File(var1);
         if (var2.exists()) {
            var2.delete();
         }
      }

   }

   public int describeContents() {
      return 0;
   }

   public int getConnectionCount() {
      return this.connectionCount;
   }

   public String getETag() {
      return this.eTag;
   }

   public String getErrMsg() {
      return this.errMsg;
   }

   public String getFilename() {
      return this.filename;
   }

   public int getId() {
      return this.id;
   }

   public String getPath() {
      return this.path;
   }

   public long getSoFar() {
      return this.soFar.get();
   }

   public byte getStatus() {
      return (byte)this.status.get();
   }

   public String getTargetFilePath() {
      return FileDownloadUtils.getTargetFilePath(this.getPath(), this.isPathAsDirectory(), this.getFilename());
   }

   public String getTempFilePath() {
      return this.getTargetFilePath() == null ? null : FileDownloadUtils.getTempPath(this.getTargetFilePath());
   }

   public long getTotal() {
      return this.total;
   }

   public String getUrl() {
      return this.url;
   }

   public void increaseSoFar(long var1) {
      this.soFar.addAndGet(var1);
   }

   public boolean isChunked() {
      boolean var1;
      if (this.total == -1L) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isLargeFile() {
      return this.isLargeFile;
   }

   public boolean isPathAsDirectory() {
      return this.pathAsDirectory;
   }

   public void resetConnectionCount() {
      this.connectionCount = 1;
   }

   public void setConnectionCount(int var1) {
      this.connectionCount = var1;
   }

   public void setETag(String var1) {
      this.eTag = var1;
   }

   public void setErrMsg(String var1) {
      this.errMsg = var1;
   }

   public void setFilename(String var1) {
      this.filename = var1;
   }

   public void setId(int var1) {
      this.id = var1;
   }

   public void setPath(String var1, boolean var2) {
      this.path = var1;
      this.pathAsDirectory = var2;
   }

   public void setSoFar(long var1) {
      this.soFar.set(var1);
   }

   public void setStatus(byte var1) {
      this.status.set(var1);
   }

   public void setTotal(long var1) {
      boolean var3;
      if (var1 > 2147483647L) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isLargeFile = var3;
      this.total = var1;
   }

   public void setUrl(String var1) {
      this.url = var1;
   }

   public ContentValues toContentValues() {
      ContentValues var1 = new ContentValues();
      var1.put("_id", this.getId());
      var1.put("url", this.getUrl());
      var1.put("path", this.getPath());
      var1.put("status", this.getStatus());
      var1.put("sofar", this.getSoFar());
      var1.put("total", this.getTotal());
      var1.put("errMsg", this.getErrMsg());
      var1.put("etag", this.getETag());
      var1.put("connectionCount", this.getConnectionCount());
      var1.put("pathAsDirectory", this.isPathAsDirectory());
      if (this.isPathAsDirectory() && this.getFilename() != null) {
         var1.put("filename", this.getFilename());
      }

      return var1;
   }

   public String toString() {
      return FileDownloadUtils.formatString("id[%d], url[%s], path[%s], status[%d], sofar[%s], total[%d], etag[%s], %s", this.id, this.url, this.path, this.status.get(), this.soFar, this.total, this.eTag, super.toString());
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeInt(this.id);
      var1.writeString(this.url);
      var1.writeString(this.path);
      var1.writeByte(this.pathAsDirectory);
      var1.writeString(this.filename);
      var1.writeByte((byte)this.status.get());
      var1.writeLong(this.soFar.get());
      var1.writeLong(this.total);
      var1.writeString(this.errMsg);
      var1.writeString(this.eTag);
      var1.writeInt(this.connectionCount);
      var1.writeByte(this.isLargeFile);
   }
}
