package com.bumptech.glide.integration.sqljournaldiskcache;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.io.File;
import java.io.FilenameFilter;
import java.util.List;

final class RecoveryManager {
   private final JournaledLruDiskCache diskCache;
   private final File diskCacheDir;
   private final Journal journal;
   private final Handler recoveryHandler;
   private final Looper workLooper;

   RecoveryManager(JournaledLruDiskCache var1, File var2, Journal var3, Looper var4) {
      this.diskCache = var1;
      this.journal = var3;
      this.diskCacheDir = var2;
      this.workLooper = var4;
      this.recoveryHandler = new Handler(var4, new RecoveryCallback(this));
   }

   private void recoverPartialDeletes() {
      List var1 = this.journal.getPendingDeleteKeys();
      this.diskCache.delete(var1);
   }

   private void recoverPartialWrites() {
      File[] var4 = this.diskCacheDir.listFiles(new FilenameFilter(this) {
         final RecoveryManager this$0;

         {
            this.this$0 = var1;
         }

         public boolean accept(File var1, String var2) {
            return var2.endsWith(".tmp");
         }
      });
      if (var4 != null) {
         int var2 = var4.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            File var3 = var4[var1];
            this.diskCache.recoverPartialWrite(var3);
         }
      }

   }

   private void runRecoveryOnWorkThread() {
      if (Looper.myLooper().equals(this.workLooper)) {
         this.recoverPartialWrites();
         this.recoverPartialDeletes();
      } else {
         throw new IllegalStateException("Cannot run recovery on a thread other than the work thread!");
      }
   }

   void triggerRecovery() {
      this.recoveryHandler.obtainMessage(3).sendToTarget();
   }

   private class RecoveryCallback implements Handler.Callback {
      final RecoveryManager this$0;

      private RecoveryCallback(RecoveryManager var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      RecoveryCallback(RecoveryManager var1, Object var2) {
         this(var1);
      }

      public boolean handleMessage(Message var1) {
         if (var1.what != 3) {
            return false;
         } else {
            this.this$0.runRecoveryOnWorkThread();
            return true;
         }
      }
   }
}
