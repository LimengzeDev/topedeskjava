package com.liulishuo.filedownloader.util;

import android.content.Context;
import com.liulishuo.filedownloader.IThreadPoolMonitor;
import com.liulishuo.filedownloader.connection.FileDownloadConnection;
import com.liulishuo.filedownloader.database.FileDownloadDatabase;
import com.liulishuo.filedownloader.exception.PathConflictException;
import com.liulishuo.filedownloader.message.MessageSnapshotFlow;
import com.liulishuo.filedownloader.message.MessageSnapshotTaker;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.stream.FileDownloadOutputStream;
import java.io.File;
import java.io.IOException;

public class FileDownloadHelper {
   private static Context APP_CONTEXT;

   public static Context getAppContext() {
      return APP_CONTEXT;
   }

   public static void holdContext(Context var0) {
      APP_CONTEXT = var0;
   }

   public static boolean inspectAndInflowConflictPath(int var0, long var1, String var3, String var4, IThreadPoolMonitor var5) {
      if (var4 != null && var3 != null) {
         int var6 = var5.findRunningTaskIdBySameTempPath(var3, var0);
         if (var6 != 0) {
            MessageSnapshotFlow.getImpl().inflow(MessageSnapshotTaker.catchException(var0, var1, new PathConflictException(var6, var3, var4)));
            return true;
         }
      }

      return false;
   }

   public static boolean inspectAndInflowDownloaded(int var0, String var1, boolean var2, boolean var3) {
      if (var2) {
         return false;
      } else {
         if (var1 != null) {
            File var4 = new File(var1);
            if (var4.exists()) {
               MessageSnapshotFlow.getImpl().inflow(MessageSnapshotTaker.catchCanReusedOldFile(var0, var4, var3));
               return true;
            }
         }

         return false;
      }
   }

   public static boolean inspectAndInflowDownloading(int var0, FileDownloadModel var1, IThreadPoolMonitor var2, boolean var3) {
      if (var2.isDownloading(var1)) {
         MessageSnapshotFlow.getImpl().inflow(MessageSnapshotTaker.catchWarn(var0, var1.getSoFar(), var1.getTotal(), var3));
         return true;
      } else {
         return false;
      }
   }

   public interface ConnectionCountAdapter {
      int determineConnectionCount(int var1, String var2, String var3, long var4);
   }

   public interface ConnectionCreator {
      FileDownloadConnection create(String var1) throws IOException;
   }

   public interface DatabaseCustomMaker {
      FileDownloadDatabase customMake();
   }

   public interface IdGenerator {
      int generateId(String var1, String var2, boolean var3);

      int transOldId(int var1, String var2, String var3, boolean var4);
   }

   public interface OutputStreamCreator {
      FileDownloadOutputStream create(File var1) throws IOException;

      boolean supportSeek();
   }
}
