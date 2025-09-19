package androidx.room;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import androidx.arch.core.util.Function;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.io.IOException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

final class AutoCloser {
   final long mAutoCloseTimeoutInMs;
   final Runnable mAutoCloser = new Runnable(this) {
      final AutoCloser this$0;

      {
         this.this$0 = var1;
      }

      public void run() {
         // $FF: Couldn't be decompiled
      }
   };
   SupportSQLiteDatabase mDelegateDatabase;
   private SupportSQLiteOpenHelper mDelegateOpenHelper = null;
   private final Runnable mExecuteAutoCloser = new Runnable(this) {
      final AutoCloser this$0;

      {
         this.this$0 = var1;
      }

      public void run() {
         this.this$0.mExecutor.execute(this.this$0.mAutoCloser);
      }
   };
   final Executor mExecutor;
   private final Handler mHandler = new Handler(Looper.getMainLooper());
   long mLastDecrementRefCountTimeStamp = SystemClock.uptimeMillis();
   final Object mLock = new Object();
   private boolean mManuallyClosed = false;
   Runnable mOnAutoCloseCallback = null;
   int mRefCount = 0;

   AutoCloser(long var1, TimeUnit var3, Executor var4) {
      this.mAutoCloseTimeoutInMs = var3.toMillis(var1);
      this.mExecutor = var4;
   }

   public void closeDatabaseIfOpen() throws IOException {
      Object var1 = this.mLock;
      synchronized(var1){}

      Throwable var10000;
      boolean var10001;
      label176: {
         SupportSQLiteDatabase var2;
         try {
            this.mManuallyClosed = true;
            var2 = this.mDelegateDatabase;
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            break label176;
         }

         if (var2 != null) {
            try {
               var2.close();
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               break label176;
            }
         }

         label165:
         try {
            this.mDelegateDatabase = null;
            return;
         } catch (Throwable var20) {
            var10000 = var20;
            var10001 = false;
            break label165;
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

   public void decrementCountAndScheduleClose() {
      Object var2 = this.mLock;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label488: {
         int var1;
         try {
            var1 = this.mRefCount;
         } catch (Throwable var58) {
            var10000 = var58;
            var10001 = false;
            break label488;
         }

         if (var1 > 0) {
            label492: {
               --var1;

               try {
                  this.mRefCount = var1;
               } catch (Throwable var57) {
                  var10000 = var57;
                  var10001 = false;
                  break label492;
               }

               if (var1 == 0) {
                  try {
                     if (this.mDelegateDatabase == null) {
                        return;
                     }
                  } catch (Throwable var59) {
                     var10000 = var59;
                     var10001 = false;
                     break label492;
                  }

                  try {
                     this.mHandler.postDelayed(this.mExecuteAutoCloser, this.mAutoCloseTimeoutInMs);
                  } catch (Throwable var56) {
                     var10000 = var56;
                     var10001 = false;
                     break label492;
                  }
               }

               label462:
               try {
                  return;
               } catch (Throwable var54) {
                  var10000 = var54;
                  var10001 = false;
                  break label462;
               }
            }
         } else {
            label464:
            try {
               IllegalStateException var3 = new IllegalStateException("ref count is 0 or lower but we're supposed to decrement");
               throw var3;
            } catch (Throwable var55) {
               var10000 = var55;
               var10001 = false;
               break label464;
            }
         }
      }

      while(true) {
         Throwable var60 = var10000;

         try {
            throw var60;
         } catch (Throwable var53) {
            var10000 = var53;
            var10001 = false;
            continue;
         }
      }
   }

   public <V> V executeRefCountingFunction(Function<SupportSQLiteDatabase, V> var1) {
      Object var4;
      try {
         var4 = var1.apply(this.incrementCountAndEnsureDbIsOpen());
      } finally {
         this.decrementCountAndScheduleClose();
      }

      return var4;
   }

   public SupportSQLiteDatabase getDelegateDatabase() {
      // $FF: Couldn't be decompiled
   }

   public int getRefCountForTest() {
      // $FF: Couldn't be decompiled
   }

   public SupportSQLiteDatabase incrementCountAndEnsureDbIsOpen() {
      Object var1 = this.mLock;
      synchronized(var1){}

      Throwable var10000;
      boolean var10001;
      label464: {
         IllegalStateException var2;
         SupportSQLiteDatabase var59;
         label459: {
            try {
               this.mHandler.removeCallbacks(this.mExecuteAutoCloser);
               ++this.mRefCount;
               if (!this.mManuallyClosed) {
                  var59 = this.mDelegateDatabase;
                  break label459;
               }
            } catch (Throwable var58) {
               var10000 = var58;
               var10001 = false;
               break label464;
            }

            try {
               var2 = new IllegalStateException("Attempting to open already closed database.");
               throw var2;
            } catch (Throwable var57) {
               var10000 = var57;
               var10001 = false;
               break label464;
            }
         }

         if (var59 != null) {
            try {
               if (var59.isOpen()) {
                  var59 = this.mDelegateDatabase;
                  return var59;
               }
            } catch (Throwable var56) {
               var10000 = var56;
               var10001 = false;
               break label464;
            }
         }

         SupportSQLiteOpenHelper var60;
         try {
            var60 = this.mDelegateOpenHelper;
         } catch (Throwable var55) {
            var10000 = var55;
            var10001 = false;
            break label464;
         }

         if (var60 != null) {
            label440:
            try {
               var59 = var60.getWritableDatabase();
               this.mDelegateDatabase = var59;
               return var59;
            } catch (Throwable var53) {
               var10000 = var53;
               var10001 = false;
               break label440;
            }
         } else {
            label442:
            try {
               var2 = new IllegalStateException("AutoCloser has not been initialized. Please file a bug against Room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568");
               throw var2;
            } catch (Throwable var54) {
               var10000 = var54;
               var10001 = false;
               break label442;
            }
         }
      }

      while(true) {
         Throwable var61 = var10000;

         try {
            throw var61;
         } catch (Throwable var52) {
            var10000 = var52;
            var10001 = false;
            continue;
         }
      }
   }

   public void init(SupportSQLiteOpenHelper var1) {
      if (this.mDelegateOpenHelper != null) {
         Log.e("ROOM", "AutoCloser initialized multiple times. Please file a bug against room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568");
      } else {
         this.mDelegateOpenHelper = var1;
      }
   }

   public boolean isActive() {
      return this.mManuallyClosed ^ true;
   }

   public void setAutoCloseCallback(Runnable var1) {
      this.mOnAutoCloseCallback = var1;
   }
}
