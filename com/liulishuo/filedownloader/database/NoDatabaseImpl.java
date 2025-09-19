package com.liulishuo.filedownloader.database;

import android.util.SparseArray;
import com.liulishuo.filedownloader.model.ConnectionModel;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.util.FileDownloadHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class NoDatabaseImpl implements FileDownloadDatabase {
   final SparseArray<List<ConnectionModel>> connectionModelListMap = new SparseArray();
   final SparseArray<FileDownloadModel> downloaderModelMap = new SparseArray();

   public static Maker createMaker() {
      return new Maker();
   }

   public void clear() {
      // $FF: Couldn't be decompiled
   }

   public FileDownloadModel find(int param1) {
      // $FF: Couldn't be decompiled
   }

   public List<ConnectionModel> findConnectionModel(int param1) {
      // $FF: Couldn't be decompiled
   }

   public void insert(FileDownloadModel param1) {
      // $FF: Couldn't be decompiled
   }

   public void insertConnectionModel(ConnectionModel var1) {
      int var2 = var1.getId();
      SparseArray var5 = this.connectionModelListMap;
      synchronized(var5){}

      Throwable var10000;
      boolean var10001;
      label176: {
         List var4;
         try {
            var4 = (List)this.connectionModelListMap.get(var2);
         } catch (Throwable var25) {
            var10000 = var25;
            var10001 = false;
            break label176;
         }

         Object var3 = var4;
         if (var4 == null) {
            try {
               var3 = new ArrayList();
               this.connectionModelListMap.put(var2, var3);
            } catch (Throwable var24) {
               var10000 = var24;
               var10001 = false;
               break label176;
            }
         }

         label165:
         try {
            ((List)var3).add(var1);
            return;
         } catch (Throwable var23) {
            var10000 = var23;
            var10001 = false;
            break label165;
         }
      }

      while(true) {
         Throwable var26 = var10000;

         try {
            throw var26;
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            continue;
         }
      }
   }

   public FileDownloadDatabase.Maintainer maintainer() {
      return new Maintainer(this);
   }

   public void onTaskStart(int var1) {
   }

   public boolean remove(int param1) {
      // $FF: Couldn't be decompiled
   }

   public void removeConnections(int param1) {
      // $FF: Couldn't be decompiled
   }

   public void update(FileDownloadModel param1) {
      // $FF: Couldn't be decompiled
   }

   public void updateCompleted(int var1, long var2) {
      this.remove(var1);
   }

   public void updateConnected(int var1, long var2, String var4, String var5) {
   }

   public void updateConnectionCount(int var1, int var2) {
   }

   public void updateConnectionModel(int var1, int var2, long var3) {
      SparseArray var5 = this.connectionModelListMap;
      synchronized(var5){}

      Throwable var10000;
      boolean var10001;
      label356: {
         List var6;
         try {
            var6 = (List)this.connectionModelListMap.get(var1);
         } catch (Throwable var49) {
            var10000 = var49;
            var10001 = false;
            break label356;
         }

         if (var6 == null) {
            label344:
            try {
               return;
            } catch (Throwable var45) {
               var10000 = var45;
               var10001 = false;
               break label344;
            }
         } else {
            label360: {
               Iterator var50;
               try {
                  var50 = var6.iterator();
               } catch (Throwable var48) {
                  var10000 = var48;
                  var10001 = false;
                  break label360;
               }

               try {
                  while(var50.hasNext()) {
                     ConnectionModel var7 = (ConnectionModel)var50.next();
                     if (var7.getIndex() == var2) {
                        var7.setCurrentOffset(var3);
                        return;
                     }
                  }
               } catch (Throwable var47) {
                  var10000 = var47;
                  var10001 = false;
                  break label360;
               }

               label346:
               try {
                  return;
               } catch (Throwable var46) {
                  var10000 = var46;
                  var10001 = false;
                  break label346;
               }
            }
         }
      }

      while(true) {
         Throwable var51 = var10000;

         try {
            throw var51;
         } catch (Throwable var44) {
            var10000 = var44;
            var10001 = false;
            continue;
         }
      }
   }

   public void updateError(int var1, Throwable var2, long var3) {
   }

   public void updateOldEtagOverdue(int var1, String var2, long var3, long var5, int var7) {
   }

   public void updatePause(int var1, long var2) {
   }

   public void updatePending(int var1) {
   }

   public void updateProgress(int var1, long var2) {
   }

   public void updateRetry(int var1, Throwable var2) {
   }

   class Maintainer implements FileDownloadDatabase.Maintainer {
      final NoDatabaseImpl this$0;

      Maintainer(NoDatabaseImpl var1) {
         this.this$0 = var1;
      }

      public void changeFileDownloadModelId(int var1, FileDownloadModel var2) {
      }

      public Iterator<FileDownloadModel> iterator() {
         return this.this$0.new MaintainerIterator(this.this$0);
      }

      public void onFinishMaintain() {
      }

      public void onRefreshedValidData(FileDownloadModel var1) {
      }

      public void onRemovedInvalidData(FileDownloadModel var1) {
      }
   }

   class MaintainerIterator implements Iterator<FileDownloadModel> {
      final NoDatabaseImpl this$0;

      MaintainerIterator(NoDatabaseImpl var1) {
         this.this$0 = var1;
      }

      public boolean hasNext() {
         return false;
      }

      public FileDownloadModel next() {
         return null;
      }

      public void remove() {
      }
   }

   public static class Maker implements FileDownloadHelper.DatabaseCustomMaker {
      public FileDownloadDatabase customMake() {
         return new NoDatabaseImpl();
      }
   }
}
