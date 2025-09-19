package com.liulishuo.filedownloader.database;

import com.liulishuo.filedownloader.model.ConnectionModel;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import java.util.List;

public interface FileDownloadDatabase {
   void clear();

   FileDownloadModel find(int var1);

   List<ConnectionModel> findConnectionModel(int var1);

   void insert(FileDownloadModel var1);

   void insertConnectionModel(ConnectionModel var1);

   Maintainer maintainer();

   void onTaskStart(int var1);

   boolean remove(int var1);

   void removeConnections(int var1);

   void update(FileDownloadModel var1);

   void updateCompleted(int var1, long var2);

   void updateConnected(int var1, long var2, String var4, String var5);

   void updateConnectionCount(int var1, int var2);

   void updateConnectionModel(int var1, int var2, long var3);

   void updateError(int var1, Throwable var2, long var3);

   void updateOldEtagOverdue(int var1, String var2, long var3, long var5, int var7);

   void updatePause(int var1, long var2);

   void updatePending(int var1);

   void updateProgress(int var1, long var2);

   void updateRetry(int var1, Throwable var2);

   public interface Maintainer extends Iterable<FileDownloadModel> {
      void changeFileDownloadModelId(int var1, FileDownloadModel var2);

      void onFinishMaintain();

      void onRefreshedValidData(FileDownloadModel var1);

      void onRemovedInvalidData(FileDownloadModel var1);
   }
}
