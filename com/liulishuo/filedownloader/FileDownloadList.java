package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.message.MessageSnapshot;
import com.liulishuo.filedownloader.message.MessageSnapshotTaker;
import com.liulishuo.filedownloader.util.FileDownloadLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class FileDownloadList {
   private final ArrayList<BaseDownloadTask.IRunningTask> mList;

   private FileDownloadList() {
      this.mList = new ArrayList();
   }

   // $FF: synthetic method
   FileDownloadList(Object var1) {
      this();
   }

   public static FileDownloadList getImpl() {
      return FileDownloadList.HolderClass.INSTANCE;
   }

   void add(BaseDownloadTask.IRunningTask var1) {
      if (!var1.getOrigin().isAttached()) {
         var1.setAttachKeyDefault();
      }

      if (var1.getMessageHandler().getMessenger().notifyBegin()) {
         this.addUnchecked(var1);
      }

   }

   void addUnchecked(BaseDownloadTask.IRunningTask var1) {
      if (!var1.isMarkedAdded2List()) {
         ArrayList var2 = this.mList;
         synchronized(var2){}

         Throwable var10000;
         boolean var10001;
         label219: {
            label226: {
               try {
                  if (this.mList.contains(var1)) {
                     FileDownloadLog.w(this, "already has %s", var1);
                     break label226;
                  }
               } catch (Throwable var22) {
                  var10000 = var22;
                  var10001 = false;
                  break label219;
               }

               try {
                  var1.markAdded2List();
                  this.mList.add(var1);
                  if (FileDownloadLog.NEED_LOG) {
                     FileDownloadLog.v(this, "add list in all %s %d %d", var1, var1.getOrigin().getStatus(), this.mList.size());
                  }
               } catch (Throwable var21) {
                  var10000 = var21;
                  var10001 = false;
                  break label219;
               }
            }

            label209:
            try {
               return;
            } catch (Throwable var20) {
               var10000 = var20;
               var10001 = false;
               break label209;
            }
         }

         while(true) {
            Throwable var23 = var10000;

            try {
               throw var23;
            } catch (Throwable var19) {
               var10000 = var19;
               var10001 = false;
               continue;
            }
         }
      }
   }

   List<BaseDownloadTask.IRunningTask> assembleTasksToStart(int var1, FileDownloadListener var2) {
      ArrayList var6 = new ArrayList();
      ArrayList var3 = this.mList;
      synchronized(var3){}

      Throwable var10000;
      boolean var10001;
      label236: {
         Iterator var5;
         try {
            var5 = this.mList.iterator();
         } catch (Throwable var25) {
            var10000 = var25;
            var10001 = false;
            break label236;
         }

         while(true) {
            try {
               while(var5.hasNext()) {
                  BaseDownloadTask.IRunningTask var4 = (BaseDownloadTask.IRunningTask)var5.next();
                  if (var4.getOrigin().getListener() == var2 && !var4.getOrigin().isAttached()) {
                     var4.setAttachKeyByQueue(var1);
                     var6.add(var4);
                  }
               }
            } catch (Throwable var26) {
               var10000 = var26;
               var10001 = false;
               break;
            }

            try {
               return var6;
            } catch (Throwable var24) {
               var10000 = var24;
               var10001 = false;
               break;
            }
         }
      }

      while(true) {
         Throwable var27 = var10000;

         try {
            throw var27;
         } catch (Throwable var23) {
            var10000 = var23;
            var10001 = false;
            continue;
         }
      }
   }

   List<BaseDownloadTask.IRunningTask> copy(FileDownloadListener var1) {
      ArrayList var3 = new ArrayList();
      ArrayList var2 = this.mList;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label221: {
         Iterator var5;
         try {
            var5 = this.mList.iterator();
         } catch (Throwable var24) {
            var10000 = var24;
            var10001 = false;
            break label221;
         }

         while(true) {
            try {
               while(var5.hasNext()) {
                  BaseDownloadTask.IRunningTask var4 = (BaseDownloadTask.IRunningTask)var5.next();
                  if (var4.is(var1)) {
                     var3.add(var4);
                  }
               }
            } catch (Throwable var25) {
               var10000 = var25;
               var10001 = false;
               break;
            }

            try {
               return var3;
            } catch (Throwable var23) {
               var10000 = var23;
               var10001 = false;
               break;
            }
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

   BaseDownloadTask.IRunningTask[] copy() {
      // $FF: Couldn't be decompiled
   }

   int count(int var1) {
      ArrayList var3 = this.mList;
      synchronized(var3){}

      Throwable var10000;
      boolean var10001;
      label216: {
         Iterator var4;
         try {
            var4 = this.mList.iterator();
         } catch (Throwable var24) {
            var10000 = var24;
            var10001 = false;
            break label216;
         }

         int var2 = 0;

         while(true) {
            try {
               if (!var4.hasNext()) {
                  break;
               }

               if (!((BaseDownloadTask.IRunningTask)var4.next()).is(var1)) {
                  continue;
               }
            } catch (Throwable var23) {
               var10000 = var23;
               var10001 = false;
               break label216;
            }

            ++var2;
         }

         label199:
         try {
            return var2;
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            break label199;
         }
      }

      while(true) {
         Throwable var25 = var10000;

         try {
            throw var25;
         } catch (Throwable var21) {
            var10000 = var21;
            var10001 = false;
            continue;
         }
      }
   }

   void divertAndIgnoreDuplicate(List<BaseDownloadTask.IRunningTask> var1) {
      ArrayList var2 = this.mList;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label221: {
         Iterator var4;
         try {
            var4 = this.mList.iterator();
         } catch (Throwable var23) {
            var10000 = var23;
            var10001 = false;
            break label221;
         }

         while(true) {
            try {
               while(var4.hasNext()) {
                  BaseDownloadTask.IRunningTask var3 = (BaseDownloadTask.IRunningTask)var4.next();
                  if (!var1.contains(var3)) {
                     var1.add(var3);
                  }
               }
            } catch (Throwable var24) {
               var10000 = var24;
               var10001 = false;
               break;
            }

            try {
               this.mList.clear();
               return;
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break;
            }
         }
      }

      while(true) {
         Throwable var25 = var10000;

         try {
            throw var25;
         } catch (Throwable var21) {
            var10000 = var21;
            var10001 = false;
            continue;
         }
      }
   }

   public BaseDownloadTask.IRunningTask get(int var1) {
      ArrayList var2 = this.mList;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label202: {
         Iterator var3;
         try {
            var3 = this.mList.iterator();
         } catch (Throwable var24) {
            var10000 = var24;
            var10001 = false;
            break label202;
         }

         try {
            while(var3.hasNext()) {
               BaseDownloadTask.IRunningTask var4 = (BaseDownloadTask.IRunningTask)var3.next();
               if (var4.is(var1)) {
                  return var4;
               }
            }
         } catch (Throwable var23) {
            var10000 = var23;
            var10001 = false;
            break label202;
         }

         label192:
         try {
            return null;
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            break label192;
         }
      }

      while(true) {
         Throwable var25 = var10000;

         try {
            throw var25;
         } catch (Throwable var21) {
            var10000 = var21;
            var10001 = false;
            continue;
         }
      }
   }

   List<BaseDownloadTask.IRunningTask> getDownloadingList(int var1) {
      ArrayList var4 = new ArrayList();
      ArrayList var2 = this.mList;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label236: {
         Iterator var5;
         try {
            var5 = this.mList.iterator();
         } catch (Throwable var24) {
            var10000 = var24;
            var10001 = false;
            break label236;
         }

         while(true) {
            try {
               while(var5.hasNext()) {
                  BaseDownloadTask.IRunningTask var3 = (BaseDownloadTask.IRunningTask)var5.next();
                  if (var3.is(var1) && !var3.isOver()) {
                     var4.add(var3);
                  }
               }
            } catch (Throwable var25) {
               var10000 = var25;
               var10001 = false;
               break;
            }

            try {
               return var4;
            } catch (Throwable var23) {
               var10000 = var23;
               var10001 = false;
               break;
            }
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

   List<BaseDownloadTask.IRunningTask> getReceiveServiceTaskList(int var1) {
      ArrayList var5 = new ArrayList();
      ArrayList var3 = this.mList;
      synchronized(var3){}

      Throwable var10000;
      boolean var10001;
      label332: {
         Iterator var6;
         try {
            var6 = this.mList.iterator();
         } catch (Throwable var35) {
            var10000 = var35;
            var10001 = false;
            break label332;
         }

         while(true) {
            byte var2;
            BaseDownloadTask.IRunningTask var4;
            try {
               if (!var6.hasNext()) {
                  break;
               }

               var4 = (BaseDownloadTask.IRunningTask)var6.next();
               if (!var4.is(var1) || var4.isOver()) {
                  continue;
               }

               var2 = var4.getOrigin().getStatus();
            } catch (Throwable var36) {
               var10000 = var36;
               var10001 = false;
               break label332;
            }

            if (var2 != 0 && var2 != 10) {
               try {
                  var5.add(var4);
               } catch (Throwable var34) {
                  var10000 = var34;
                  var10001 = false;
                  break label332;
               }
            }
         }

         label309:
         try {
            return var5;
         } catch (Throwable var33) {
            var10000 = var33;
            var10001 = false;
            break label309;
         }
      }

      while(true) {
         Throwable var37 = var10000;

         try {
            throw var37;
         } catch (Throwable var32) {
            var10000 = var32;
            var10001 = false;
            continue;
         }
      }
   }

   boolean isEmpty() {
      return this.mList.isEmpty();
   }

   boolean isNotContains(BaseDownloadTask.IRunningTask var1) {
      boolean var2;
      if (!this.mList.isEmpty() && this.mList.contains(var1)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   public boolean remove(BaseDownloadTask.IRunningTask var1, MessageSnapshot var2) {
      byte var3 = var2.getStatus();
      ArrayList var5 = this.mList;
      synchronized(var5){}

      boolean var4;
      label320: {
         Throwable var10000;
         boolean var10001;
         label321: {
            try {
               var4 = this.mList.remove(var1);
            } catch (Throwable var25) {
               var10000 = var25;
               var10001 = false;
               break label321;
            }

            if (var4) {
               try {
                  if (this.mList.size() == 0 && FileDownloadServiceProxy.getImpl().isRunServiceForeground()) {
                     FileDownloader.getImpl().stopForeground(true);
                  }
               } catch (Throwable var24) {
                  var10000 = var24;
                  var10001 = false;
                  break label321;
               }
            }

            label308:
            try {
               break label320;
            } catch (Throwable var23) {
               var10000 = var23;
               var10001 = false;
               break label308;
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

      if (FileDownloadLog.NEED_LOG && this.mList.size() == 0) {
         FileDownloadLog.v(this, "remove %s left %d %d", var1, var3, this.mList.size());
      }

      if (var4) {
         IFileDownloadMessenger var27 = var1.getMessageHandler().getMessenger();
         if (var3 != -4) {
            if (var3 != -3) {
               if (var3 != -2) {
                  if (var3 == -1) {
                     var27.notifyError(var2);
                  }
               } else {
                  var27.notifyPaused(var2);
               }
            } else {
               var27.notifyBlockComplete(MessageSnapshotTaker.takeBlockCompleted(var2));
            }
         } else {
            var27.notifyWarn(var2);
         }
      } else {
         FileDownloadLog.e(this, "remove error, not exist: %s %d", var1, var3);
      }

      return var4;
   }

   int size() {
      return this.mList.size();
   }

   private static final class HolderClass {
      private static final FileDownloadList INSTANCE = new FileDownloadList();
   }
}
