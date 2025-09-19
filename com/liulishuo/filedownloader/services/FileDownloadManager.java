package com.liulishuo.filedownloader.services;

import android.text.TextUtils;
import com.liulishuo.filedownloader.IThreadPoolMonitor;
import com.liulishuo.filedownloader.PauseAllMarker;
import com.liulishuo.filedownloader.database.FileDownloadDatabase;
import com.liulishuo.filedownloader.download.CustomComponentHolder;
import com.liulishuo.filedownloader.download.DownloadLaunchRunnable;
import com.liulishuo.filedownloader.model.ConnectionModel;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.model.FileDownloadStatus;
import com.liulishuo.filedownloader.util.FileDownloadHelper;
import com.liulishuo.filedownloader.util.FileDownloadLog;
import com.liulishuo.filedownloader.util.FileDownloadUtils;
import java.util.Iterator;
import java.util.List;

class FileDownloadManager implements IThreadPoolMonitor {
   private final FileDownloadDatabase mDatabase;
   private final FileDownloadThreadPool mThreadPool;

   FileDownloadManager() {
      CustomComponentHolder var1 = CustomComponentHolder.getImpl();
      this.mDatabase = var1.getDatabaseInstance();
      this.mThreadPool = new FileDownloadThreadPool(var1.getMaxNetworkThreadCount());
   }

   public void clearAllTaskData() {
      this.mDatabase.clear();
   }

   public boolean clearTaskData(int var1) {
      if (var1 == 0) {
         FileDownloadLog.w(this, "The task[%d] id is invalid, can't clear it.", var1);
         return false;
      } else if (this.isDownloading(var1)) {
         FileDownloadLog.w(this, "The task[%d] is downloading, can't clear it.", var1);
         return false;
      } else {
         this.mDatabase.remove(var1);
         this.mDatabase.removeConnections(var1);
         return true;
      }
   }

   public int findRunningTaskIdBySameTempPath(String var1, int var2) {
      return this.mThreadPool.findRunningTaskIdBySameTempPath(var1, var2);
   }

   public long getSoFar(int var1) {
      FileDownloadModel var3 = this.mDatabase.find(var1);
      if (var3 == null) {
         return 0L;
      } else {
         int var2 = var3.getConnectionCount();
         if (var2 <= 1) {
            return var3.getSoFar();
         } else {
            List var4 = this.mDatabase.findConnectionModel(var1);
            return var4 != null && var4.size() == var2 ? ConnectionModel.getTotalOffset(var4) : 0L;
         }
      }
   }

   public byte getStatus(int var1) {
      FileDownloadModel var2 = this.mDatabase.find(var1);
      return var2 == null ? 0 : var2.getStatus();
   }

   public long getTotal(int var1) {
      FileDownloadModel var2 = this.mDatabase.find(var1);
      return var2 == null ? 0L : var2.getTotal();
   }

   public boolean isDownloading(int var1) {
      return this.isDownloading(this.mDatabase.find(var1));
   }

   public boolean isDownloading(FileDownloadModel var1) {
      boolean var2 = false;
      if (var1 == null) {
         return false;
      } else {
         boolean var3 = this.mThreadPool.isInThreadPool(var1.getId());
         if (FileDownloadStatus.isOver(var1.getStatus())) {
            if (!var3) {
               return var2;
            }
         } else if (!var3) {
            FileDownloadLog.e(this, "%d status is[%s](not finish) & but not in the pool", var1.getId(), var1.getStatus());
            return var2;
         }

         var2 = true;
         return var2;
      }
   }

   public boolean isDownloading(String var1, String var2) {
      return this.isDownloading(FileDownloadUtils.generateId(var1, var2));
   }

   public boolean isIdle() {
      boolean var1;
      if (this.mThreadPool.exactSize() <= 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean pause(int var1) {
      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.d(this, "request pause the task %d", var1);
      }

      FileDownloadModel var2 = this.mDatabase.find(var1);
      if (var2 == null) {
         return false;
      } else {
         var2.setStatus((byte)-2);
         this.mThreadPool.cancel(var1);
         return true;
      }
   }

   public void pauseAll() {
      List var1 = this.mThreadPool.getAllExactRunningDownloadIds();
      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.d(this, "pause all tasks %d", var1.size());
      }

      Iterator var2 = var1.iterator();

      while(var2.hasNext()) {
         this.pause((Integer)var2.next());
      }

   }

   public boolean setMaxNetworkThreadCount(int var1) {
      synchronized(this){}

      boolean var2;
      try {
         var2 = this.mThreadPool.setMaxNetworkThreadCount(var1);
      } finally {
         ;
      }

      return var2;
   }

   public void start(String var1, String var2, boolean var3, int var4, int var5, int var6, boolean var7, FileDownloadHeader var8, boolean var9) {
      synchronized(this){}

      Throwable var10000;
      label5766: {
         boolean var13;
         boolean var10001;
         try {
            var13 = FileDownloadLog.NEED_LOG;
         } catch (Throwable var617) {
            var10000 = var617;
            var10001 = false;
            break label5766;
         }

         boolean var10 = false;
         if (var13) {
            try {
               FileDownloadLog.d(this, "request start the task with url(%s) path(%s) isDirectory(%B)", var1, var2, var3);
            } catch (Throwable var616) {
               var10000 = var616;
               var10001 = false;
               break label5766;
            }
         }

         int var11;
         FileDownloadModel var16;
         try {
            PauseAllMarker.clearMarker();
            var11 = FileDownloadUtils.generateId(var1, var2, var3);
            var16 = this.mDatabase.find(var11);
         } catch (Throwable var615) {
            var10000 = var615;
            var10001 = false;
            break label5766;
         }

         List var18;
         if (!var3 && var16 == null) {
            int var12;
            try {
               var12 = FileDownloadUtils.generateId(var1, FileDownloadUtils.getParent(var2), true);
               var16 = this.mDatabase.find(var12);
            } catch (Throwable var614) {
               var10000 = var614;
               var10001 = false;
               break label5766;
            }

            List var17;
            label5739: {
               label5738: {
                  if (var16 != null) {
                     try {
                        if (var2.equals(var16.getTargetFilePath())) {
                           if (FileDownloadLog.NEED_LOG) {
                              FileDownloadLog.d(this, "task[%d] find model by dirCaseId[%d]", var11, var12);
                           }
                           break label5738;
                        }
                     } catch (Throwable var619) {
                        var10000 = var619;
                        var10001 = false;
                        break label5766;
                     }
                  }

                  var17 = null;
                  break label5739;
               }

               try {
                  var17 = this.mDatabase.findConnectionModel(var12);
               } catch (Throwable var613) {
                  var10000 = var613;
                  var10001 = false;
                  break label5766;
               }
            }

            var18 = var17;
         } else {
            var18 = null;
         }

         try {
            if (FileDownloadHelper.inspectAndInflowDownloading(var11, var16, this, true)) {
               if (FileDownloadLog.NEED_LOG) {
                  FileDownloadLog.d(this, "has already started download %d", var11);
               }

               return;
            }
         } catch (Throwable var612) {
            var10000 = var612;
            var10001 = false;
            break label5766;
         }

         String var625;
         if (var16 != null) {
            try {
               var625 = var16.getTargetFilePath();
            } catch (Throwable var611) {
               var10000 = var611;
               var10001 = false;
               break label5766;
            }
         } else {
            try {
               var625 = FileDownloadUtils.getTargetFilePath(var2, var3, (String)null);
            } catch (Throwable var610) {
               var10000 = var610;
               var10001 = false;
               break label5766;
            }
         }

         try {
            if (FileDownloadHelper.inspectAndInflowDownloaded(var11, var625, var7, true)) {
               if (FileDownloadLog.NEED_LOG) {
                  FileDownloadLog.d(this, "has already completed downloading %d", var11);
               }

               return;
            }
         } catch (Throwable var618) {
            var10000 = var618;
            var10001 = false;
            break label5766;
         }

         long var14;
         if (var16 != null) {
            try {
               var14 = var16.getSoFar();
            } catch (Throwable var609) {
               var10000 = var609;
               var10001 = false;
               break label5766;
            }
         } else {
            var14 = 0L;
         }

         String var19;
         if (var16 != null) {
            try {
               var19 = var16.getTempFilePath();
            } catch (Throwable var608) {
               var10000 = var608;
               var10001 = false;
               break label5766;
            }
         } else {
            try {
               var19 = FileDownloadUtils.getTempPath(var625);
            } catch (Throwable var607) {
               var10000 = var607;
               var10001 = false;
               break label5766;
            }
         }

         label5759: {
            try {
               if (FileDownloadHelper.inspectAndInflowConflictPath(var11, var14, var19, var625, this)) {
                  if (FileDownloadLog.NEED_LOG) {
                     FileDownloadLog.d(this, "there is an another task with the same target-file-path %d %s", var11, var625);
                  }
                  break label5759;
               }
            } catch (Throwable var606) {
               var10000 = var606;
               var10001 = false;
               break label5766;
            }

            FileDownloadModel var626;
            label5691: {
               label5765: {
                  if (var16 != null) {
                     label5764: {
                        try {
                           if (var16.getStatus() != -2 && var16.getStatus() != -1 && var16.getStatus() != 1 && var16.getStatus() != 6 && var16.getStatus() != 2) {
                              break label5764;
                           }
                        } catch (Throwable var605) {
                           var10000 = var605;
                           var10001 = false;
                           break label5766;
                        }

                        label5762: {
                           try {
                              if (var16.getId() != var11) {
                                 this.mDatabase.remove(var16.getId());
                                 this.mDatabase.removeConnections(var16.getId());
                                 var16.setId(var11);
                                 var16.setPath(var2, var3);
                                 break label5762;
                              }
                           } catch (Throwable var604) {
                              var10000 = var604;
                              var10001 = false;
                              break label5766;
                           }

                           var626 = var16;

                           try {
                              if (TextUtils.equals(var1, var16.getUrl())) {
                                 break label5691;
                              }

                              var16.setUrl(var1);
                           } catch (Throwable var602) {
                              var10000 = var602;
                              var10001 = false;
                              break label5766;
                           }

                           var626 = var16;
                           break label5765;
                        }

                        var626 = var16;
                        if (var18 != null) {
                           Iterator var620;
                           try {
                              var620 = var18.iterator();
                           } catch (Throwable var601) {
                              var10000 = var601;
                              var10001 = false;
                              break label5766;
                           }

                           while(true) {
                              var626 = var16;

                              try {
                                 if (!var620.hasNext()) {
                                    break label5765;
                                 }

                                 ConnectionModel var624 = (ConnectionModel)var620.next();
                                 var624.setId(var11);
                                 this.mDatabase.insertConnectionModel(var624);
                              } catch (Throwable var603) {
                                 var10000 = var603;
                                 var10001 = false;
                                 break label5766;
                              }
                           }
                        }
                        break label5765;
                     }
                  }

                  var626 = var16;
                  if (var16 == null) {
                     try {
                        var626 = new FileDownloadModel();
                     } catch (Throwable var600) {
                        var10000 = var600;
                        var10001 = false;
                        break label5766;
                     }
                  }

                  try {
                     var626.setUrl(var1);
                     var626.setPath(var2, var3);
                     var626.setId(var11);
                     var626.setSoFar(0L);
                     var626.setTotal(0L);
                     var626.setStatus((byte)1);
                     var626.setConnectionCount(1);
                  } catch (Throwable var599) {
                     var10000 = var599;
                     var10001 = false;
                     break label5766;
                  }
               }

               var10 = true;
            }

            if (var10) {
               try {
                  this.mDatabase.update(var626);
               } catch (Throwable var598) {
                  var10000 = var598;
                  var10001 = false;
                  break label5766;
               }
            }

            try {
               DownloadLaunchRunnable.Builder var621 = new DownloadLaunchRunnable.Builder();
               DownloadLaunchRunnable var622 = var621.setModel(var626).setHeader(var8).setThreadPoolMonitor(this).setMinIntervalMillis(var5).setCallbackProgressMaxCount(var4).setForceReDownload(var7).setWifiRequired(var9).setMaxRetryTimes(var6).build();
               this.mThreadPool.execute(var622);
            } catch (Throwable var597) {
               var10000 = var597;
               var10001 = false;
               break label5766;
            }

            return;
         }

         if (var16 != null) {
            try {
               this.mDatabase.remove(var11);
               this.mDatabase.removeConnections(var11);
            } catch (Throwable var596) {
               var10000 = var596;
               var10001 = false;
               break label5766;
            }
         }

         return;
      }

      Throwable var623 = var10000;
      throw var623;
   }
}
