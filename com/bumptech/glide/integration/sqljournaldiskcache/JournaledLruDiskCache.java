package com.bumptech.glide.integration.sqljournaldiskcache;

import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
import com.bumptech.glide.util.Preconditions;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

final class JournaledLruDiskCache {
   private static final String CANARY_FILE_NAME = "cache_canary";
   private static final float DEFAULT_EVICTION_SLOP_MULTIPLIER = 0.05F;
   private static final int DEFAULT_UPDATE_MODIFIED_TIME_BATCH_SIZE = 20;
   private static final boolean LOG_VERBOSE = Log.isLoggable("DiskCache", 2);
   private static final boolean LOG_WARN = Log.isLoggable("DiskCache", 5);
   private static final String TAG = "DiskCache";
   static final String TEMP_FILE_INDICATOR = ".tmp";
   private final File cacheDirectory;
   private final File canaryFile;
   private final EntryCache entries;
   private final EvictionManager evictionManager;
   private final FileSystem fileSystem;
   private volatile boolean isOpen;
   private final Journal journal;
   private final RecoveryManager recoveryManager;

   JournaledLruDiskCache(File var1, DiskCacheDbHelper var2, long var3, long var5, Clock var7) {
      this(var1, var2, new FileSystem() {
         // $FF: synthetic method
         public boolean createNewFile(File var1) {
            return FileSystem$-CC.$default$createNewFile(this, var1);
         }

         // $FF: synthetic method
         public boolean delete(File var1) {
            return FileSystem$-CC.$default$delete(this, var1);
         }

         // $FF: synthetic method
         public boolean deleteAll(File var1) {
            return FileSystem$-CC.$default$deleteAll(this, var1);
         }

         // $FF: synthetic method
         public boolean exists(File var1) {
            return FileSystem$-CC.$default$exists(this, var1);
         }

         // $FF: synthetic method
         public long getDirectorySize(File var1) {
            return FileSystem$-CC.$default$getDirectorySize(this, var1);
         }

         // $FF: synthetic method
         public long length(File var1) {
            return FileSystem$-CC.$default$length(this, var1);
         }

         // $FF: synthetic method
         public boolean rename(File var1, File var2) {
            return FileSystem$-CC.$default$rename(this, var1, var2);
         }

         // $FF: synthetic method
         public boolean setLastModified(File var1, long var2) {
            return FileSystem$-CC.$default$setLastModified(this, var1, var2);
         }
      }, var3, getBackgroundLooper(), 0.05F, 20, var5, var7);
   }

   JournaledLruDiskCache(File var1, DiskCacheDbHelper var2, FileSystem var3, long var4, Looper var6, float var7, int var8, long var9, Clock var11) {
      this.entries = new EntryCache();
      boolean var12 = true;
      if (var8 < 1) {
         var12 = false;
      }

      Preconditions.checkArgument(var12, "updated modified time batch size must be >= 1");
      this.cacheDirectory = var1;
      this.fileSystem = var3;
      Journal var13 = new Journal(var2, var6, var8, var11);
      this.journal = var13;
      this.canaryFile = new File(var1, "cache_canary");
      this.evictionManager = new EvictionManager(this, var1, var3, var13, var6, var4, var7, var9, var11);
      this.recoveryManager = new RecoveryManager(this, var1, var13, var6);
   }

   private static Looper getBackgroundLooper() {
      HandlerThread var0 = new HandlerThread("disk_cache_journal", 10);
      var0.start();
      return var0.getLooper();
   }

   private File getCacheFile(String var1) {
      return new File(this.cacheDirectory, var1);
   }

   private static long getElapsedTime(long var0) {
      return getLogTime() - var0;
   }

   private static long getLogTime() {
      return System.currentTimeMillis();
   }

   private File getTempFile(String var1) {
      File var2 = this.cacheDirectory;
      StringBuilder var3 = new StringBuilder();
      var3.append(var1);
      var3.append(".tmp");
      return new File(var2, var3.toString());
   }

   private String keyFromFile(File var1) {
      String var2 = var1.getName();
      String var3 = var2;
      if (var2.endsWith(".tmp")) {
         var3 = var2.substring(0, var2.length() - 4);
      }

      return var3;
   }

   private void openIfNotOpen() {
      if (!this.isOpen) {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label391: {
            label397: {
               boolean var1;
               label389: {
                  label388: {
                     try {
                        if (this.isOpen) {
                           break label397;
                        }

                        if (!this.cacheDirectory.mkdirs() && (!this.cacheDirectory.exists() || !this.cacheDirectory.isDirectory())) {
                           break label388;
                        }
                     } catch (Throwable var33) {
                        var10000 = var33;
                        var10001 = false;
                        break label391;
                     }

                     var1 = true;
                     break label389;
                  }

                  var1 = false;
               }

               if (!var1) {
                  try {
                     StringBuilder var3 = new StringBuilder();
                     var3.append("Failed to create cache directory: ");
                     var3.append(this.cacheDirectory);
                     IllegalStateException var2 = new IllegalStateException(var3.toString());
                     throw var2;
                  } catch (Throwable var30) {
                     var10000 = var30;
                     var10001 = false;
                     break label391;
                  }
               }

               try {
                  this.journal.open();
                  this.isOpen = true;
                  this.recoveryManager.triggerRecovery();
               } catch (Throwable var32) {
                  var10000 = var32;
                  var10001 = false;
                  break label391;
               }
            }

            label370:
            try {
               return;
            } catch (Throwable var31) {
               var10000 = var31;
               var10001 = false;
               break label370;
            }
         }

         while(true) {
            Throwable var34 = var10000;

            try {
               throw var34;
            } catch (Throwable var29) {
               var10000 = var29;
               var10001 = false;
               continue;
            }
         }
      }
   }

   private void touchCanaryFile() {
      try {
         if (!this.fileSystem.createNewFile(this.canaryFile) && LOG_WARN) {
            Log.w("DiskCache", "Failed to create new canary file");
         }
      } catch (IOException var2) {
         if (LOG_WARN) {
            Log.w("DiskCache", "Threw creating canary", var2);
         }
      }

   }

   private void verifyCanaryOrClear() {
      if (!this.fileSystem.exists(this.canaryFile)) {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label217: {
            try {
               if (this.fileSystem.exists(this.canaryFile)) {
                  return;
               }
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               break label217;
            }

            try {
               if (LOG_WARN) {
                  Log.w("DiskCache", "Failed to find canary file, clearing disk cache");
               }
            } catch (Throwable var20) {
               var10000 = var20;
               var10001 = false;
               break label217;
            }

            label205:
            try {
               this.clear();
               return;
            } catch (Throwable var19) {
               var10000 = var19;
               var10001 = false;
               break label205;
            }
         }

         while(true) {
            Throwable var1 = var10000;

            try {
               throw var1;
            } catch (Throwable var18) {
               var10000 = var18;
               var10001 = false;
               continue;
            }
         }
      }
   }

   public void abortPutIfNotCommitted(String var1, File var2) {
      if (var2 != null) {
         try {
            if (this.fileSystem.delete(var2)) {
               this.journal.abortPut(var1);
               this.entries.get(var1).setUnknown();
            }
         } finally {
            this.entries.get(var1).releaseWriteLock();
         }
      }

   }

   public File beginPut(String var1) {
      long var2 = getLogTime();
      this.openIfNotOpen();
      this.verifyCanaryOrClear();
      this.entries.get(var1).acquireWriteLock();
      File var4 = this.getCacheFile(var1);
      if (this.fileSystem.exists(var4)) {
         return null;
      } else {
         var4 = this.getTempFile(var1);
         if (LOG_VERBOSE) {
            StringBuilder var5 = new StringBuilder();
            var5.append("Completed begin put in: ");
            var5.append(getElapsedTime(var2));
            var5.append(", key: ");
            var5.append(var1);
            Log.v("DiskCache", var5.toString());
         }

         return var4;
      }
   }

   public void clear() {
      synchronized(this){}

      try {
         if (LOG_WARN) {
            Log.w("DiskCache", "Clearing cache and deleting all entries!");
         }

         this.fileSystem.deleteAll(this.cacheDirectory);
         this.journal.clear();
         this.isOpen = false;
         this.entries.clear();
         this.openIfNotOpen();
         this.touchCanaryFile();
      } finally {
         ;
      }

   }

   public void commitPut(String var1, File var2) {
      long var4 = getLogTime();
      long var6 = this.fileSystem.length(var2);
      this.journal.put(var1, var6);
      boolean var3 = LOG_VERBOSE;
      if (var3) {
         StringBuilder var8 = new StringBuilder();
         var8.append("Completed insertIntoDb in: ");
         var8.append(getElapsedTime(var4));
         Log.v("DiskCache", var8.toString());
      }

      var6 = getLogTime();
      File var11 = this.getCacheFile(var1);
      StringBuilder var10;
      if (this.fileSystem.rename(var2, var11)) {
         if (var3) {
            var10 = new StringBuilder();
            var10.append("Successfully renamed in: ");
            var10.append(getElapsedTime(var6));
            Log.v("DiskCache", var10.toString());
         }

         this.entries.get(var1).setPresent(var11);
      } else if (LOG_WARN) {
         StringBuilder var9 = new StringBuilder();
         var9.append("Failed to rename file, from: ");
         var9.append(var2);
         var9.append(", to: ");
         var9.append(var11);
         Log.w("DiskCache", var9.toString());
      }

      this.evictionManager.maybeScheduleEviction();
      if (var3) {
         var10 = new StringBuilder();
         var10.append("Completed commitPut in: ");
         var10.append(getElapsedTime(var4));
         var10.append(", current size: ");
         var10.append(this.journal.getCurrentSizeBytes());
         var10.append(", key: ");
         var10.append(var1);
         Log.v("DiskCache", var10.toString());
      }

   }

   List<String> delete(List<String> var1) {
      this.journal.markPendingDelete(var1);
      ArrayList var2 = new ArrayList(var1.size());

      EntryCache.Entry var18;
      for(Iterator var3 = var1.iterator(); var3.hasNext(); var18.releaseWriteLock()) {
         String var5 = (String)var3.next();
         var18 = this.entries.get(var5);
         var18.acquireWriteLock();

         Throwable var10000;
         label171: {
            boolean var10001;
            label181: {
               File var4;
               try {
                  var4 = this.getCacheFile(var5);
                  if (this.fileSystem.delete(var4)) {
                     var2.add(var5);
                     break label181;
                  }
               } catch (Throwable var17) {
                  var10000 = var17;
                  var10001 = false;
                  break label171;
               }

               try {
                  if (LOG_WARN) {
                     StringBuilder var20 = new StringBuilder();
                     var20.append("Failed to delete file: ");
                     var20.append(var4);
                     Log.w("DiskCache", var20.toString());
                  }
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }
            }

            label161:
            try {
               var18.setNotPresent();
               continue;
            } catch (Throwable var15) {
               var10000 = var15;
               var10001 = false;
               break label161;
            }
         }

         Throwable var19 = var10000;
         var18.releaseWriteLock();
         throw var19;
      }

      this.journal.delete(var2);
      return var2;
   }

   public void delete(String var1) {
      this.delete(Collections.singletonList(var1));
   }

   public File get(String var1) {
      long var3 = getLogTime();
      this.openIfNotOpen();
      EntryCache.Entry var7 = this.entries.get(var1);
      var7.acquireReadLock();

      File var5;
      label393: {
         Throwable var10000;
         label397: {
            boolean var2;
            boolean var10001;
            try {
               var2 = var7.isStateKnown();
            } catch (Throwable var49) {
               var10000 = var49;
               var10001 = false;
               break label397;
            }

            var5 = null;
            if (var2) {
               try {
                  if (var7.isPresent()) {
                     var5 = var7.getFile();
                  }
               } catch (Throwable var46) {
                  var10000 = var46;
                  var10001 = false;
                  break label397;
               }
            } else {
               label387: {
                  File var6;
                  label386: {
                     try {
                        var6 = this.getCacheFile(var1);
                        if (this.fileSystem.exists(var6)) {
                           var7.setPresent(var6);
                           break label386;
                        }
                     } catch (Throwable var48) {
                        var10000 = var48;
                        var10001 = false;
                        break label397;
                     }

                     try {
                        var7.setNotPresent();
                        break label387;
                     } catch (Throwable var47) {
                        var10000 = var47;
                        var10001 = false;
                        break label397;
                     }
                  }

                  var5 = var6;
               }
            }

            if (var5 != null) {
               try {
                  this.journal.get(var1);
               } catch (Throwable var45) {
                  var10000 = var45;
                  var10001 = false;
                  break label397;
               }
            }

            label372:
            try {
               if (LOG_VERBOSE) {
                  StringBuilder var51 = new StringBuilder();
                  var51.append("Completed get in: ");
                  var51.append(getElapsedTime(var3));
                  var51.append(", key: ");
                  var51.append(var1);
                  Log.v("DiskCache", var51.toString());
               }
               break label393;
            } catch (Throwable var44) {
               var10000 = var44;
               var10001 = false;
               break label372;
            }
         }

         Throwable var50 = var10000;
         var7.releaseReadLock();
         throw var50;
      }

      var7.releaseReadLock();
      return var5;
   }

   long getCurrentSizeBytes() {
      return this.journal.getCurrentSizeBytes();
   }

   void recoverPartialWrite(File var1) {
      String var3 = this.keyFromFile(var1);
      EntryCache.Entry var2 = this.entries.get(var3);
      var2.acquireWriteLock();

      try {
         if (var1.delete()) {
            this.delete(var3);
            return;
         }

         if (LOG_WARN) {
            StringBuilder var6 = new StringBuilder();
            var6.append("Failed to cleanup in progress write: ");
            var6.append(var1);
            Log.w("DiskCache", var6.toString());
         }
      } finally {
         var2.releaseWriteLock();
      }

   }

   public void setMaximumSizeBytes(long var1) {
      this.evictionManager.setMaximumSizeBytes(var1);
   }
}
