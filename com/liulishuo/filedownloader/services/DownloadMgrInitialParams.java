package com.liulishuo.filedownloader.services;

import com.liulishuo.filedownloader.connection.DefaultConnectionCountAdapter;
import com.liulishuo.filedownloader.connection.FileDownloadUrlConnection;
import com.liulishuo.filedownloader.database.FileDownloadDatabase;
import com.liulishuo.filedownloader.database.RemitDatabase;
import com.liulishuo.filedownloader.stream.FileDownloadRandomAccessFile;
import com.liulishuo.filedownloader.util.FileDownloadHelper;
import com.liulishuo.filedownloader.util.FileDownloadLog;
import com.liulishuo.filedownloader.util.FileDownloadProperties;
import com.liulishuo.filedownloader.util.FileDownloadUtils;

public class DownloadMgrInitialParams {
   private final InitCustomMaker mMaker;

   public DownloadMgrInitialParams() {
      this.mMaker = null;
   }

   public DownloadMgrInitialParams(InitCustomMaker var1) {
      this.mMaker = var1;
   }

   private FileDownloadHelper.ConnectionCountAdapter createDefaultConnectionCountAdapter() {
      return new DefaultConnectionCountAdapter();
   }

   private FileDownloadHelper.ConnectionCreator createDefaultConnectionCreator() {
      return new FileDownloadUrlConnection.Creator();
   }

   private FileDownloadDatabase createDefaultDatabase() {
      return new RemitDatabase();
   }

   private ForegroundServiceConfig createDefaultForegroundServiceConfig() {
      return (new ForegroundServiceConfig.Builder()).needRecreateChannelId(true).build();
   }

   private FileDownloadHelper.IdGenerator createDefaultIdGenerator() {
      return new DefaultIdGenerator();
   }

   private FileDownloadHelper.OutputStreamCreator createDefaultOutputStreamCreator() {
      return new FileDownloadRandomAccessFile.Creator();
   }

   private int getDefaultMaxNetworkThreadCount() {
      return FileDownloadProperties.getImpl().downloadMaxNetworkThreadCount;
   }

   public FileDownloadHelper.ConnectionCountAdapter createConnectionCountAdapter() {
      InitCustomMaker var1 = this.mMaker;
      if (var1 == null) {
         return this.createDefaultConnectionCountAdapter();
      } else {
         FileDownloadHelper.ConnectionCountAdapter var2 = var1.mConnectionCountAdapter;
         if (var2 != null) {
            if (FileDownloadLog.NEED_LOG) {
               FileDownloadLog.d(this, "initial FileDownloader manager with the customize connection count adapter: %s", var2);
            }

            return var2;
         } else {
            return this.createDefaultConnectionCountAdapter();
         }
      }
   }

   public FileDownloadHelper.ConnectionCreator createConnectionCreator() {
      InitCustomMaker var1 = this.mMaker;
      if (var1 == null) {
         return this.createDefaultConnectionCreator();
      } else {
         FileDownloadHelper.ConnectionCreator var2 = var1.mConnectionCreator;
         if (var2 != null) {
            if (FileDownloadLog.NEED_LOG) {
               FileDownloadLog.d(this, "initial FileDownloader manager with the customize connection creator: %s", var2);
            }

            return var2;
         } else {
            return this.createDefaultConnectionCreator();
         }
      }
   }

   public FileDownloadDatabase createDatabase() {
      InitCustomMaker var1 = this.mMaker;
      if (var1 != null && var1.mDatabaseCustomMaker != null) {
         FileDownloadDatabase var2 = this.mMaker.mDatabaseCustomMaker.customMake();
         if (var2 != null) {
            if (FileDownloadLog.NEED_LOG) {
               FileDownloadLog.d(this, "initial FileDownloader manager with the customize database: %s", var2);
            }

            return var2;
         } else {
            return this.createDefaultDatabase();
         }
      } else {
         return this.createDefaultDatabase();
      }
   }

   public ForegroundServiceConfig createForegroundServiceConfig() {
      InitCustomMaker var1 = this.mMaker;
      if (var1 == null) {
         return this.createDefaultForegroundServiceConfig();
      } else {
         ForegroundServiceConfig var2 = var1.mForegroundServiceConfig;
         if (var2 != null) {
            if (FileDownloadLog.NEED_LOG) {
               FileDownloadLog.d(this, "initial FileDownloader manager with the customize foreground service config: %s", var2);
            }

            return var2;
         } else {
            return this.createDefaultForegroundServiceConfig();
         }
      }
   }

   public FileDownloadHelper.IdGenerator createIdGenerator() {
      InitCustomMaker var1 = this.mMaker;
      if (var1 == null) {
         return this.createDefaultIdGenerator();
      } else {
         FileDownloadHelper.IdGenerator var2 = var1.mIdGenerator;
         if (var2 != null) {
            if (FileDownloadLog.NEED_LOG) {
               FileDownloadLog.d(this, "initial FileDownloader manager with the customize id generator: %s", var2);
            }

            return var2;
         } else {
            return this.createDefaultIdGenerator();
         }
      }
   }

   public FileDownloadHelper.OutputStreamCreator createOutputStreamCreator() {
      InitCustomMaker var1 = this.mMaker;
      if (var1 == null) {
         return this.createDefaultOutputStreamCreator();
      } else {
         FileDownloadHelper.OutputStreamCreator var2 = var1.mOutputStreamCreator;
         if (var2 != null) {
            if (FileDownloadLog.NEED_LOG) {
               FileDownloadLog.d(this, "initial FileDownloader manager with the customize output stream: %s", var2);
            }

            return var2;
         } else {
            return this.createDefaultOutputStreamCreator();
         }
      }
   }

   public int getMaxNetworkThreadCount() {
      InitCustomMaker var1 = this.mMaker;
      if (var1 == null) {
         return this.getDefaultMaxNetworkThreadCount();
      } else {
         Integer var2 = var1.mMaxNetworkThreadCount;
         if (var2 != null) {
            if (FileDownloadLog.NEED_LOG) {
               FileDownloadLog.d(this, "initial FileDownloader manager with the customize maxNetworkThreadCount: %d", var2);
            }

            return FileDownloadProperties.getValidNetworkThreadCount(var2);
         } else {
            return this.getDefaultMaxNetworkThreadCount();
         }
      }
   }

   public static class InitCustomMaker {
      FileDownloadHelper.ConnectionCountAdapter mConnectionCountAdapter;
      FileDownloadHelper.ConnectionCreator mConnectionCreator;
      FileDownloadHelper.DatabaseCustomMaker mDatabaseCustomMaker;
      ForegroundServiceConfig mForegroundServiceConfig;
      FileDownloadHelper.IdGenerator mIdGenerator;
      Integer mMaxNetworkThreadCount;
      FileDownloadHelper.OutputStreamCreator mOutputStreamCreator;

      public void commit() {
      }

      public InitCustomMaker connectionCountAdapter(FileDownloadHelper.ConnectionCountAdapter var1) {
         this.mConnectionCountAdapter = var1;
         return this;
      }

      public InitCustomMaker connectionCreator(FileDownloadHelper.ConnectionCreator var1) {
         this.mConnectionCreator = var1;
         return this;
      }

      public InitCustomMaker database(FileDownloadHelper.DatabaseCustomMaker var1) {
         this.mDatabaseCustomMaker = var1;
         return this;
      }

      public InitCustomMaker foregroundServiceConfig(ForegroundServiceConfig var1) {
         this.mForegroundServiceConfig = var1;
         return this;
      }

      public InitCustomMaker idGenerator(FileDownloadHelper.IdGenerator var1) {
         this.mIdGenerator = var1;
         return this;
      }

      public InitCustomMaker maxNetworkThreadCount(int var1) {
         if (var1 > 0) {
            this.mMaxNetworkThreadCount = var1;
         }

         return this;
      }

      public InitCustomMaker outputStreamCreator(FileDownloadHelper.OutputStreamCreator var1) {
         this.mOutputStreamCreator = var1;
         if (var1 != null && !var1.supportSeek() && !FileDownloadProperties.getImpl().fileNonPreAllocation) {
            throw new IllegalArgumentException("Since the provided FileDownloadOutputStream does not support the seek function, if FileDownloader pre-allocates file size at the beginning of the download, it will can not be resumed from the breakpoint. If you need to ensure that the resumption is available, please add and set the value of 'file.non-pre-allocation' field to 'true' in the 'filedownloader.properties' file which is in your application assets folder manually for resolving this problem.");
         } else {
            return this;
         }
      }

      public String toString() {
         return FileDownloadUtils.formatString("component: database[%s], maxNetworkCount[%s], outputStream[%s], connection[%s], connectionCountAdapter[%s]", this.mDatabaseCustomMaker, this.mMaxNetworkThreadCount, this.mOutputStreamCreator, this.mConnectionCreator, this.mConnectionCountAdapter);
      }
   }
}
