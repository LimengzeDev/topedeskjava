package com.liulishuo.filedownloader.database;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.liulishuo.filedownloader.model.ConnectionModel;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.util.FileDownloadHelper;
import com.liulishuo.filedownloader.util.FileDownloadLog;
import com.liulishuo.filedownloader.util.FileDownloadProperties;
import com.liulishuo.filedownloader.util.FileDownloadUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.LockSupport;

public class RemitDatabase implements FileDownloadDatabase {
   private static final int WHAT_CLEAN_LOCK = 0;
   private final NoDatabaseImpl cachedDatabase = new NoDatabaseImpl();
   private final List<Integer> freeToDBIdList = new ArrayList();
   private Handler handler;
   private AtomicInteger handlingId = new AtomicInteger();
   private final long minInterval;
   private volatile Thread parkThread;
   private final SqliteDatabaseImpl realDatabase = new SqliteDatabaseImpl();

   public RemitDatabase() {
      this.minInterval = FileDownloadProperties.getImpl().downloadMinProgressTime;
      HandlerThread var1 = new HandlerThread(FileDownloadUtils.getThreadPoolName("RemitHandoverToDB"));
      var1.start();
      this.handler = new Handler(var1.getLooper(), new Handler.Callback(this) {
         final RemitDatabase this$0;

         {
            this.this$0 = var1;
         }

         public boolean handleMessage(Message var1) {
            int var2 = var1.what;
            if (var2 == 0) {
               if (this.this$0.parkThread != null) {
                  LockSupport.unpark(this.this$0.parkThread);
                  this.this$0.parkThread = null;
               }

               return false;
            } else {
               try {
                  this.this$0.handlingId.set(var2);
                  this.this$0.syncCacheToDB(var2);
                  this.this$0.freeToDBIdList.add(var2);
               } finally {
                  this.this$0.handlingId.set(0);
                  if (this.this$0.parkThread != null) {
                     LockSupport.unpark(this.this$0.parkThread);
                     this.this$0.parkThread = null;
                  }

               }

               return false;
            }
         }
      });
   }

   private void ensureCacheToDB(int var1) {
      this.handler.removeMessages(var1);
      if (this.handlingId.get() == var1) {
         this.parkThread = Thread.currentThread();
         this.handler.sendEmptyMessage(0);
         LockSupport.park();
      } else {
         this.syncCacheToDB(var1);
      }

   }

   private boolean isNoNeedUpdateToRealDB(int var1) {
      return this.freeToDBIdList.contains(var1) ^ true;
   }

   private void syncCacheToDB(int var1) {
      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.d(this, "sync cache to db %d", var1);
      }

      this.realDatabase.update(this.cachedDatabase.find(var1));
      List var2 = this.cachedDatabase.findConnectionModel(var1);
      this.realDatabase.removeConnections(var1);
      Iterator var3 = var2.iterator();

      while(var3.hasNext()) {
         ConnectionModel var4 = (ConnectionModel)var3.next();
         this.realDatabase.insertConnectionModel(var4);
      }

   }

   public void clear() {
      this.cachedDatabase.clear();
      this.realDatabase.clear();
   }

   public FileDownloadModel find(int var1) {
      return this.cachedDatabase.find(var1);
   }

   public List<ConnectionModel> findConnectionModel(int var1) {
      return this.cachedDatabase.findConnectionModel(var1);
   }

   public void insert(FileDownloadModel var1) {
      this.cachedDatabase.insert(var1);
      if (!this.isNoNeedUpdateToRealDB(var1.getId())) {
         this.realDatabase.insert(var1);
      }
   }

   public void insertConnectionModel(ConnectionModel var1) {
      this.cachedDatabase.insertConnectionModel(var1);
      if (!this.isNoNeedUpdateToRealDB(var1.getId())) {
         this.realDatabase.insertConnectionModel(var1);
      }
   }

   public FileDownloadDatabase.Maintainer maintainer() {
      return this.realDatabase.maintainer(this.cachedDatabase.downloaderModelMap, this.cachedDatabase.connectionModelListMap);
   }

   public void onTaskStart(int var1) {
      this.handler.sendEmptyMessageDelayed(var1, this.minInterval);
   }

   public boolean remove(int var1) {
      this.realDatabase.remove(var1);
      return this.cachedDatabase.remove(var1);
   }

   public void removeConnections(int var1) {
      this.cachedDatabase.removeConnections(var1);
      if (!this.isNoNeedUpdateToRealDB(var1)) {
         this.realDatabase.removeConnections(var1);
      }
   }

   public void update(FileDownloadModel var1) {
      this.cachedDatabase.update(var1);
      if (!this.isNoNeedUpdateToRealDB(var1.getId())) {
         this.realDatabase.update(var1);
      }
   }

   public void updateCompleted(int var1, long var2) {
      this.cachedDatabase.updateCompleted(var1, var2);
      if (this.isNoNeedUpdateToRealDB(var1)) {
         this.handler.removeMessages(var1);
         if (this.handlingId.get() == var1) {
            this.parkThread = Thread.currentThread();
            this.handler.sendEmptyMessage(0);
            LockSupport.park();
            this.realDatabase.updateCompleted(var1, var2);
         }
      } else {
         this.realDatabase.updateCompleted(var1, var2);
      }

      this.freeToDBIdList.remove(var1);
   }

   public void updateConnected(int var1, long var2, String var4, String var5) {
      this.cachedDatabase.updateConnected(var1, var2, var4, var5);
      if (!this.isNoNeedUpdateToRealDB(var1)) {
         this.realDatabase.updateConnected(var1, var2, var4, var5);
      }
   }

   public void updateConnectionCount(int var1, int var2) {
      this.cachedDatabase.updateConnectionCount(var1, var2);
      if (!this.isNoNeedUpdateToRealDB(var1)) {
         this.realDatabase.updateConnectionCount(var1, var2);
      }
   }

   public void updateConnectionModel(int var1, int var2, long var3) {
      this.cachedDatabase.updateConnectionModel(var1, var2, var3);
      if (!this.isNoNeedUpdateToRealDB(var1)) {
         this.realDatabase.updateConnectionModel(var1, var2, var3);
      }
   }

   public void updateError(int var1, Throwable var2, long var3) {
      this.cachedDatabase.updateError(var1, var2, var3);
      if (this.isNoNeedUpdateToRealDB(var1)) {
         this.ensureCacheToDB(var1);
      }

      this.realDatabase.updateError(var1, var2, var3);
      this.freeToDBIdList.remove(var1);
   }

   public void updateOldEtagOverdue(int var1, String var2, long var3, long var5, int var7) {
      this.cachedDatabase.updateOldEtagOverdue(var1, var2, var3, var5, var7);
      if (!this.isNoNeedUpdateToRealDB(var1)) {
         this.realDatabase.updateOldEtagOverdue(var1, var2, var3, var5, var7);
      }
   }

   public void updatePause(int var1, long var2) {
      this.cachedDatabase.updatePause(var1, var2);
      if (this.isNoNeedUpdateToRealDB(var1)) {
         this.ensureCacheToDB(var1);
      }

      this.realDatabase.updatePause(var1, var2);
      this.freeToDBIdList.remove(var1);
   }

   public void updatePending(int var1) {
      this.cachedDatabase.updatePending(var1);
      if (!this.isNoNeedUpdateToRealDB(var1)) {
         this.realDatabase.updatePending(var1);
      }
   }

   public void updateProgress(int var1, long var2) {
      this.cachedDatabase.updateProgress(var1, var2);
      if (!this.isNoNeedUpdateToRealDB(var1)) {
         this.realDatabase.updateProgress(var1, var2);
      }
   }

   public void updateRetry(int var1, Throwable var2) {
      this.cachedDatabase.updateRetry(var1, var2);
      if (!this.isNoNeedUpdateToRealDB(var1)) {
         this.realDatabase.updateRetry(var1, var2);
      }
   }

   public static class Maker implements FileDownloadHelper.DatabaseCustomMaker {
      public FileDownloadDatabase customMake() {
         return new RemitDatabase();
      }
   }
}
