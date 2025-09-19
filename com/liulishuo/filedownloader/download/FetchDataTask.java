package com.liulishuo.filedownloader.download;

import android.os.SystemClock;
import com.liulishuo.filedownloader.connection.FileDownloadConnection;
import com.liulishuo.filedownloader.database.FileDownloadDatabase;
import com.liulishuo.filedownloader.exception.FileDownloadGiveUpRetryException;
import com.liulishuo.filedownloader.exception.FileDownloadNetworkPolicyException;
import com.liulishuo.filedownloader.stream.FileDownloadOutputStream;
import com.liulishuo.filedownloader.util.FileDownloadLog;
import com.liulishuo.filedownloader.util.FileDownloadUtils;
import java.io.IOException;
import java.io.InputStream;

public class FetchDataTask {
   static final int BUFFER_SIZE = 4096;
   private final ProcessCallback callback;
   private final FileDownloadConnection connection;
   private final int connectionIndex;
   private final long contentLength;
   long currentOffset;
   private final FileDownloadDatabase database;
   private final int downloadId;
   private final long endOffset;
   private final DownloadRunnable hostRunnable;
   private final boolean isWifiRequired;
   private volatile long lastSyncBytes;
   private volatile long lastSyncTimestamp;
   private FileDownloadOutputStream outputStream;
   private final String path;
   private volatile boolean paused;
   private final long startOffset;

   private FetchDataTask(FileDownloadConnection var1, ConnectionProfile var2, DownloadRunnable var3, int var4, int var5, boolean var6, ProcessCallback var7, String var8) {
      this.lastSyncBytes = 0L;
      this.lastSyncTimestamp = 0L;
      this.callback = var7;
      this.path = var8;
      this.connection = var1;
      this.isWifiRequired = var6;
      this.hostRunnable = var3;
      this.connectionIndex = var5;
      this.downloadId = var4;
      this.database = CustomComponentHolder.getImpl().getDatabaseInstance();
      this.startOffset = var2.startOffset;
      this.endOffset = var2.endOffset;
      this.currentOffset = var2.currentOffset;
      this.contentLength = var2.contentLength;
   }

   // $FF: synthetic method
   FetchDataTask(FileDownloadConnection var1, ConnectionProfile var2, DownloadRunnable var3, int var4, int var5, boolean var6, ProcessCallback var7, String var8, Object var9) {
      this(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   private void checkAndSync() {
      long var1 = SystemClock.elapsedRealtime();
      if (FileDownloadUtils.isNeedSync(this.currentOffset - this.lastSyncBytes, var1 - this.lastSyncTimestamp)) {
         this.sync();
         this.lastSyncBytes = this.currentOffset;
         this.lastSyncTimestamp = var1;
      }

   }

   private void sync() {
      long var3 = SystemClock.uptimeMillis();

      boolean var1;
      label35: {
         try {
            this.outputStream.flushAndSync();
         } catch (IOException var6) {
            if (FileDownloadLog.NEED_LOG) {
               FileDownloadLog.d(this, "Because of the system cannot guarantee that all the buffers have been synchronized with physical media, or write to filefailed, we just not flushAndSync process to database too %s", var6);
            }

            var1 = false;
            break label35;
         }

         var1 = true;
      }

      if (var1) {
         int var2 = this.connectionIndex;
         if (var2 >= 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            this.database.updateConnectionModel(this.downloadId, var2, this.currentOffset);
         } else {
            this.callback.syncProgressFromCache();
         }

         if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.d(this, "require flushAndSync id[%d] index[%d] offset[%d], consume[%d]", this.downloadId, this.connectionIndex, this.currentOffset, SystemClock.uptimeMillis() - var3);
         }
      }

   }

   public void pause() {
      this.paused = true;
   }

   public void run() throws IOException, IllegalAccessException, IllegalArgumentException, FileDownloadGiveUpRetryException {
      if (!this.paused) {
         long var4 = FileDownloadUtils.findContentLength(this.connectionIndex, this.connection);
         long var2 = var4;
         if (var4 == -1L) {
            var2 = FileDownloadUtils.findContentLengthFromContentRange(this.connection);
         }

         if (var2 == 0L) {
            throw new FileDownloadGiveUpRetryException(FileDownloadUtils.formatString("there isn't any content need to download on %d-%d with the content-length is 0", this.downloadId, this.connectionIndex));
         } else {
            var4 = this.contentLength;
            if (var4 > 0L && var2 != var4) {
               String var960;
               if (this.endOffset == -1L) {
                  var960 = FileDownloadUtils.formatString("range[%d-)", this.currentOffset);
               } else {
                  var960 = FileDownloadUtils.formatString("range[%d-%d)", this.currentOffset, this.endOffset);
               }

               throw new FileDownloadGiveUpRetryException(FileDownloadUtils.formatString("require %s with contentLength(%d), but the backend response contentLength is %d on downloadId[%d]-connectionIndex[%d], please ask your backend dev to fix such problem.", var960, this.contentLength, var2, this.downloadId, this.connectionIndex));
            } else {
               var4 = this.currentOffset;
               InputStream var13 = null;
               Throwable var12 = null;

               FileDownloadOutputStream var955;
               label8063: {
                  Throwable var10000;
                  label8075: {
                     boolean var10;
                     boolean var10001;
                     label8061: {
                        try {
                           var10 = CustomComponentHolder.getImpl().isSupportSeek();
                           if (this.hostRunnable == null) {
                              break label8061;
                           }
                        } catch (Throwable var954) {
                           var10000 = var954;
                           var10001 = false;
                           break label8075;
                        }

                        if (!var10) {
                           try {
                              IllegalAccessException var11 = new IllegalAccessException("can't using multi-download when the output stream can't support seek");
                              throw var11;
                           } catch (Throwable var933) {
                              var10000 = var933;
                              var10001 = false;
                              break label8075;
                           }
                        }
                     }

                     FileDownloadOutputStream var14;
                     try {
                        var14 = FileDownloadUtils.createOutputStream(this.path);
                     } catch (Throwable var953) {
                        var10000 = var953;
                        var10001 = false;
                        break label8075;
                     }

                     InputStream var956 = var12;

                     label8076: {
                        try {
                           this.outputStream = var14;
                        } catch (Throwable var949) {
                           var10000 = var949;
                           var10001 = false;
                           break label8076;
                        }

                        if (var10) {
                           var956 = var12;

                           try {
                              var14.seek(this.currentOffset);
                           } catch (Throwable var948) {
                              var10000 = var948;
                              var10001 = false;
                              break label8076;
                           }
                        }

                        var956 = var12;

                        label8077: {
                           try {
                              if (!FileDownloadLog.NEED_LOG) {
                                 break label8077;
                              }
                           } catch (Throwable var952) {
                              var10000 = var952;
                              var10001 = false;
                              break label8076;
                           }

                           var956 = var12;

                           try {
                              FileDownloadLog.d(this, "start fetch(%d): range [%d, %d), seek to[%d]", this.connectionIndex, this.startOffset, this.endOffset, this.currentOffset);
                           } catch (Throwable var947) {
                              var10000 = var947;
                              var10001 = false;
                              break label8076;
                           }
                        }

                        var956 = var12;

                        InputStream var957;
                        try {
                           var957 = this.connection.getInputStream();
                        } catch (Throwable var946) {
                           var10000 = var946;
                           var10001 = false;
                           break label8076;
                        }

                        var956 = var957;

                        byte[] var958;
                        try {
                           var958 = new byte[4096];
                        } catch (Throwable var945) {
                           var10000 = var945;
                           var10001 = false;
                           break label8076;
                        }

                        var956 = var957;

                        try {
                           var10 = this.paused;
                        } catch (Throwable var944) {
                           var10000 = var944;
                           var10001 = false;
                           break label8076;
                        }

                        if (var10) {
                           if (var957 != null) {
                              try {
                                 var957.close();
                              } catch (IOException var926) {
                                 var926.printStackTrace();
                              }
                           }

                           if (var14 != null) {
                              try {
                                 this.sync();
                              } finally {
                                 if (var14 != null) {
                                    try {
                                       var14.close();
                                    } catch (IOException var923) {
                                       var923.printStackTrace();
                                    }
                                 }

                              }
                           }

                           return;
                        }

                        while(true) {
                           var956 = var957;

                           int var1;
                           try {
                              var1 = var957.read(var958);
                           } catch (Throwable var943) {
                              var10000 = var943;
                              var10001 = false;
                              break;
                           }

                           long var6;
                           if (var1 == -1) {
                              if (var957 != null) {
                                 try {
                                    var957.close();
                                 } catch (IOException var927) {
                                    var927.printStackTrace();
                                 }
                              }

                              if (var14 != null) {
                                 try {
                                    this.sync();
                                 } finally {
                                    if (var14 != null) {
                                       try {
                                          var14.close();
                                       } catch (IOException var921) {
                                          var921.printStackTrace();
                                       }
                                    }

                                 }
                              }

                              var6 = this.currentOffset - var4;
                              if (var2 != -1L && var2 != var6) {
                                 throw new FileDownloadGiveUpRetryException(FileDownloadUtils.formatString("fetched length[%d] != content length[%d], range[%d, %d) offset[%d] fetch begin offset[%d]", var6, var2, this.startOffset, this.endOffset, this.currentOffset, var4));
                              } else {
                                 this.callback.onCompleted(this.hostRunnable, this.startOffset, this.endOffset);
                                 return;
                              }
                           }

                           var956 = var957;

                           try {
                              var14.write(var958, 0, var1);
                           } catch (Throwable var942) {
                              var10000 = var942;
                              var10001 = false;
                              break;
                           }

                           var956 = var957;

                           long var8;
                           try {
                              var8 = this.currentOffset;
                           } catch (Throwable var941) {
                              var10000 = var941;
                              var10001 = false;
                              break;
                           }

                           var6 = (long)var1;
                           var956 = var957;

                           try {
                              this.currentOffset = var8 + var6;
                           } catch (Throwable var940) {
                              var10000 = var940;
                              var10001 = false;
                              break;
                           }

                           var956 = var957;

                           try {
                              this.callback.onProgress(var6);
                           } catch (Throwable var939) {
                              var10000 = var939;
                              var10001 = false;
                              break;
                           }

                           var956 = var957;

                           try {
                              this.checkAndSync();
                           } catch (Throwable var938) {
                              var10000 = var938;
                              var10001 = false;
                              break;
                           }

                           var956 = var957;

                           try {
                              var10 = this.paused;
                           } catch (Throwable var937) {
                              var10000 = var937;
                              var10001 = false;
                              break;
                           }

                           if (var10) {
                              if (var957 != null) {
                                 try {
                                    var957.close();
                                 } catch (IOException var928) {
                                    var928.printStackTrace();
                                 }
                              }

                              if (var14 != null) {
                                 try {
                                    this.sync();
                                 } finally {
                                    if (var14 != null) {
                                       try {
                                          var14.close();
                                       } catch (IOException var922) {
                                          var922.printStackTrace();
                                       }
                                    }

                                 }
                              }

                              return;
                           }

                           var956 = var957;

                           try {
                              if (!this.isWifiRequired) {
                                 continue;
                              }
                           } catch (Throwable var951) {
                              var10000 = var951;
                              var10001 = false;
                              break;
                           }

                           var956 = var957;

                           try {
                              if (!FileDownloadUtils.isNetworkNotOnWifiType()) {
                                 continue;
                              }
                           } catch (Throwable var950) {
                              var10000 = var950;
                              var10001 = false;
                              break;
                           }

                           var956 = var957;

                           FileDownloadNetworkPolicyException var959;
                           try {
                              var959 = new FileDownloadNetworkPolicyException;
                           } catch (Throwable var936) {
                              var10000 = var936;
                              var10001 = false;
                              break;
                           }

                           var956 = var957;

                           try {
                              var959.<init>();
                           } catch (Throwable var935) {
                              var10000 = var935;
                              var10001 = false;
                              break;
                           }

                           var956 = var957;

                           try {
                              throw var959;
                           } catch (Throwable var934) {
                              var10000 = var934;
                              var10001 = false;
                              break;
                           }
                        }
                     }

                     var12 = var10000;
                     var13 = var956;
                     var955 = var14;
                     break label8063;
                  }

                  var12 = var10000;
                  var955 = null;
               }

               if (var13 != null) {
                  try {
                     var13.close();
                  } catch (IOException var925) {
                     var925.printStackTrace();
                  }
               }

               if (var955 != null) {
                  try {
                     this.sync();
                  } finally {
                     if (var955 != null) {
                        try {
                           var955.close();
                        } catch (IOException var924) {
                           var924.printStackTrace();
                        }
                     }

                  }
               }

               throw var12;
            }
         }
      }
   }

   public static class Builder {
      ProcessCallback callback;
      FileDownloadConnection connection;
      Integer connectionIndex;
      ConnectionProfile connectionProfile;
      Integer downloadId;
      DownloadRunnable downloadRunnable;
      Boolean isWifiRequired;
      String path;

      public FetchDataTask build() throws IllegalArgumentException {
         if (this.isWifiRequired != null) {
            FileDownloadConnection var3 = this.connection;
            if (var3 != null) {
               ConnectionProfile var1 = this.connectionProfile;
               if (var1 != null && this.callback != null && this.path != null) {
                  Integer var2 = this.downloadId;
                  if (var2 != null && this.connectionIndex != null) {
                     return new FetchDataTask(var3, var1, this.downloadRunnable, var2, this.connectionIndex, this.isWifiRequired, this.callback, this.path);
                  }
               }
            }
         }

         throw new IllegalArgumentException();
      }

      public Builder setCallback(ProcessCallback var1) {
         this.callback = var1;
         return this;
      }

      public Builder setConnection(FileDownloadConnection var1) {
         this.connection = var1;
         return this;
      }

      public Builder setConnectionIndex(int var1) {
         this.connectionIndex = var1;
         return this;
      }

      public Builder setConnectionProfile(ConnectionProfile var1) {
         this.connectionProfile = var1;
         return this;
      }

      public Builder setDownloadId(int var1) {
         this.downloadId = var1;
         return this;
      }

      public Builder setHost(DownloadRunnable var1) {
         this.downloadRunnable = var1;
         return this;
      }

      public Builder setPath(String var1) {
         this.path = var1;
         return this;
      }

      public Builder setWifiRequired(boolean var1) {
         this.isWifiRequired = var1;
         return this;
      }
   }
}
