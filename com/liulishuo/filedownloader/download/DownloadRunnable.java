package com.liulishuo.filedownloader.download;

import com.liulishuo.filedownloader.database.FileDownloadDatabase;
import com.liulishuo.filedownloader.model.ConnectionModel;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.util.FileDownloadUtils;
import java.util.Iterator;

public class DownloadRunnable implements Runnable {
   private final ProcessCallback callback;
   private final ConnectTask connectTask;
   final int connectionIndex;
   private final int downloadId;
   private FetchDataTask fetchDataTask;
   private final boolean isWifiRequired;
   private final String path;
   private volatile boolean paused;

   private DownloadRunnable(int var1, int var2, ConnectTask var3, ProcessCallback var4, boolean var5, String var6) {
      this.downloadId = var1;
      this.connectionIndex = var2;
      this.paused = false;
      this.callback = var4;
      this.path = var6;
      this.connectTask = var3;
      this.isWifiRequired = var5;
   }

   // $FF: synthetic method
   DownloadRunnable(int var1, int var2, ConnectTask var3, ProcessCallback var4, boolean var5, String var6, Object var7) {
      this(var1, var2, var3, var4, var5, var6);
   }

   private long getDownloadedOffset() {
      FileDownloadDatabase var1 = CustomComponentHolder.getImpl().getDatabaseInstance();
      if (this.connectionIndex >= 0) {
         Iterator var2 = var1.findConnectionModel(this.downloadId).iterator();

         while(var2.hasNext()) {
            ConnectionModel var3 = (ConnectionModel)var2.next();
            if (var3.getIndex() == this.connectionIndex) {
               return var3.getCurrentOffset();
            }
         }
      } else {
         FileDownloadModel var4 = var1.find(this.downloadId);
         if (var4 != null) {
            return var4.getSoFar();
         }
      }

      return 0L;
   }

   public void discard() {
      this.pause();
   }

   public void pause() {
      this.paused = true;
      FetchDataTask var1 = this.fetchDataTask;
      if (var1 != null) {
         var1.pause();
      }

   }

   public void run() {
      // $FF: Couldn't be decompiled
   }

   public static class Builder {
      private ProcessCallback callback;
      private final ConnectTask.Builder connectTaskBuilder = new ConnectTask.Builder();
      private Integer connectionIndex;
      private Boolean isWifiRequired;
      private String path;

      public DownloadRunnable build() {
         if (this.callback != null && this.path != null && this.isWifiRequired != null && this.connectionIndex != null) {
            ConnectTask var1 = this.connectTaskBuilder.build();
            return new DownloadRunnable(var1.downloadId, this.connectionIndex, var1, this.callback, this.isWifiRequired, this.path);
         } else {
            throw new IllegalArgumentException(FileDownloadUtils.formatString("%s %s %B", this.callback, this.path, this.isWifiRequired));
         }
      }

      DownloadRunnable buildForTest(ConnectTask var1) {
         return new DownloadRunnable(var1.downloadId, 0, var1, this.callback, false, "");
      }

      public Builder setCallback(ProcessCallback var1) {
         this.callback = var1;
         return this;
      }

      public Builder setConnectionIndex(Integer var1) {
         this.connectionIndex = var1;
         return this;
      }

      public Builder setConnectionModel(ConnectionProfile var1) {
         this.connectTaskBuilder.setConnectionProfile(var1);
         return this;
      }

      public Builder setEtag(String var1) {
         this.connectTaskBuilder.setEtag(var1);
         return this;
      }

      public Builder setHeader(FileDownloadHeader var1) {
         this.connectTaskBuilder.setHeader(var1);
         return this;
      }

      public Builder setId(int var1) {
         this.connectTaskBuilder.setDownloadId(var1);
         return this;
      }

      public Builder setPath(String var1) {
         this.path = var1;
         return this;
      }

      public Builder setUrl(String var1) {
         this.connectTaskBuilder.setUrl(var1);
         return this;
      }

      public Builder setWifiRequired(boolean var1) {
         this.isWifiRequired = var1;
         return this;
      }
   }
}
