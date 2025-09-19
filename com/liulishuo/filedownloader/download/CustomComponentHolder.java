package com.liulishuo.filedownloader.download;

import com.liulishuo.filedownloader.connection.FileDownloadConnection;
import com.liulishuo.filedownloader.database.FileDownloadDatabase;
import com.liulishuo.filedownloader.services.DownloadMgrInitialParams;
import com.liulishuo.filedownloader.services.ForegroundServiceConfig;
import com.liulishuo.filedownloader.stream.FileDownloadOutputStream;
import com.liulishuo.filedownloader.util.FileDownloadHelper;
import java.io.File;
import java.io.IOException;

public class CustomComponentHolder {
   private FileDownloadHelper.ConnectionCountAdapter connectionCountAdapter;
   private FileDownloadHelper.ConnectionCreator connectionCreator;
   private FileDownloadDatabase database;
   private ForegroundServiceConfig foregroundServiceConfig;
   private FileDownloadHelper.IdGenerator idGenerator;
   private DownloadMgrInitialParams initialParams;
   private FileDownloadHelper.OutputStreamCreator outputStreamCreator;

   private FileDownloadHelper.ConnectionCountAdapter getConnectionCountAdapter() {
      FileDownloadHelper.ConnectionCountAdapter var1 = this.connectionCountAdapter;
      if (var1 != null) {
         return var1;
      } else {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label145: {
            try {
               if (this.connectionCountAdapter == null) {
                  this.connectionCountAdapter = this.getDownloadMgrInitialParams().createConnectionCountAdapter();
               }
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label145;
            }

            label142:
            try {
               return this.connectionCountAdapter;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               break label142;
            }
         }

         while(true) {
            Throwable var14 = var10000;

            try {
               throw var14;
            } catch (Throwable var11) {
               var10000 = var11;
               var10001 = false;
               continue;
            }
         }
      }
   }

   private FileDownloadHelper.ConnectionCreator getConnectionCreator() {
      FileDownloadHelper.ConnectionCreator var1 = this.connectionCreator;
      if (var1 != null) {
         return var1;
      } else {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label145: {
            try {
               if (this.connectionCreator == null) {
                  this.connectionCreator = this.getDownloadMgrInitialParams().createConnectionCreator();
               }
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label145;
            }

            label142:
            try {
               return this.connectionCreator;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               break label142;
            }
         }

         while(true) {
            Throwable var14 = var10000;

            try {
               throw var14;
            } catch (Throwable var11) {
               var10000 = var11;
               var10001 = false;
               continue;
            }
         }
      }
   }

   private DownloadMgrInitialParams getDownloadMgrInitialParams() {
      DownloadMgrInitialParams var1 = this.initialParams;
      if (var1 != null) {
         return var1;
      } else {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label145: {
            try {
               if (this.initialParams == null) {
                  var1 = new DownloadMgrInitialParams();
                  this.initialParams = var1;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label145;
            }

            label142:
            try {
               return this.initialParams;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               break label142;
            }
         }

         while(true) {
            Throwable var14 = var10000;

            try {
               throw var14;
            } catch (Throwable var11) {
               var10000 = var11;
               var10001 = false;
               continue;
            }
         }
      }
   }

   public static CustomComponentHolder getImpl() {
      return CustomComponentHolder.LazyLoader.INSTANCE;
   }

   private FileDownloadHelper.OutputStreamCreator getOutputStreamCreator() {
      FileDownloadHelper.OutputStreamCreator var1 = this.outputStreamCreator;
      if (var1 != null) {
         return var1;
      } else {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label145: {
            try {
               if (this.outputStreamCreator == null) {
                  this.outputStreamCreator = this.getDownloadMgrInitialParams().createOutputStreamCreator();
               }
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label145;
            }

            label142:
            try {
               return this.outputStreamCreator;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               break label142;
            }
         }

         while(true) {
            Throwable var14 = var10000;

            try {
               throw var14;
            } catch (Throwable var11) {
               var10000 = var11;
               var10001 = false;
               continue;
            }
         }
      }
   }

   private static void maintainDatabase(FileDownloadDatabase.Maintainer param0) {
      // $FF: Couldn't be decompiled
   }

   public FileDownloadConnection createConnection(String var1) throws IOException {
      return this.getConnectionCreator().create(var1);
   }

   public FileDownloadOutputStream createOutputStream(File var1) throws IOException {
      return this.getOutputStreamCreator().create(var1);
   }

   public int determineConnectionCount(int var1, String var2, String var3, long var4) {
      return this.getConnectionCountAdapter().determineConnectionCount(var1, var2, var3, var4);
   }

   public FileDownloadDatabase getDatabaseInstance() {
      FileDownloadDatabase var1 = this.database;
      if (var1 != null) {
         return var1;
      } else {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label145: {
            try {
               if (this.database == null) {
                  var1 = this.getDownloadMgrInitialParams().createDatabase();
                  this.database = var1;
                  maintainDatabase(var1.maintainer());
               }
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label145;
            }

            label142:
            try {
               return this.database;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               break label142;
            }
         }

         while(true) {
            Throwable var14 = var10000;

            try {
               throw var14;
            } catch (Throwable var11) {
               var10000 = var11;
               var10001 = false;
               continue;
            }
         }
      }
   }

   public ForegroundServiceConfig getForegroundConfigInstance() {
      ForegroundServiceConfig var1 = this.foregroundServiceConfig;
      if (var1 != null) {
         return var1;
      } else {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label145: {
            try {
               if (this.foregroundServiceConfig == null) {
                  this.foregroundServiceConfig = this.getDownloadMgrInitialParams().createForegroundServiceConfig();
               }
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label145;
            }

            label142:
            try {
               return this.foregroundServiceConfig;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               break label142;
            }
         }

         while(true) {
            Throwable var14 = var10000;

            try {
               throw var14;
            } catch (Throwable var11) {
               var10000 = var11;
               var10001 = false;
               continue;
            }
         }
      }
   }

   public FileDownloadHelper.IdGenerator getIdGeneratorInstance() {
      FileDownloadHelper.IdGenerator var1 = this.idGenerator;
      if (var1 != null) {
         return var1;
      } else {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label145: {
            try {
               if (this.idGenerator == null) {
                  this.idGenerator = this.getDownloadMgrInitialParams().createIdGenerator();
               }
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label145;
            }

            label142:
            try {
               return this.idGenerator;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               break label142;
            }
         }

         while(true) {
            Throwable var14 = var10000;

            try {
               throw var14;
            } catch (Throwable var11) {
               var10000 = var11;
               var10001 = false;
               continue;
            }
         }
      }
   }

   public int getMaxNetworkThreadCount() {
      return this.getDownloadMgrInitialParams().getMaxNetworkThreadCount();
   }

   public boolean isSupportSeek() {
      return this.getOutputStreamCreator().supportSeek();
   }

   public void setInitCustomMaker(DownloadMgrInitialParams.InitCustomMaker param1) {
      // $FF: Couldn't be decompiled
   }

   private static final class LazyLoader {
      private static final CustomComponentHolder INSTANCE = new CustomComponentHolder();
   }
}
