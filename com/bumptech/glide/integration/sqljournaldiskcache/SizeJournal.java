package com.bumptech.glide.integration.sqljournaldiskcache;

import android.content.ContentValues;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.database.sqlite.SQLiteTransactionListener;
import androidx.core.util.Pools;
import com.bumptech.glide.util.pool.FactoryPools;
import com.bumptech.glide.util.pool.StateVerifier;
import java.util.concurrent.atomic.AtomicLong;

final class SizeJournal {
   private static final String CACHE_SIZE_QUERY = "SELECT size FROM size";
   private static final String CONTAINS_SIZE_QUERY = "SELECT COUNT(*) FROM size";
   private static final int UPDATE_CACHE_SIZE_SIZE_INCREMENT_IDX = 1;
   private static final String UPDATE_CACHE_SIZE_SQL = "UPDATE size SET size = size + ?";
   private final DiskCacheDbHelper dbHelper;
   private final AtomicLong size = new AtomicLong();
   private final Pools.Pool<SizeSQLiteTransactionListener> sizeListenerPool = FactoryPools.threadSafe(20, new FactoryPools.Factory<SizeSQLiteTransactionListener>(this) {
      final SizeJournal this$0;

      {
         this.this$0 = var1;
      }

      public SizeSQLiteTransactionListener create() {
         return this.this$0.new SizeSQLiteTransactionListener(this.this$0);
      }
   }, new FactoryPools.Resetter<SizeSQLiteTransactionListener>(this) {
      final SizeJournal this$0;

      {
         this.this$0 = var1;
      }

      public void reset(SizeSQLiteTransactionListener var1) {
         var1.clear();
      }
   });
   private final SqliteStatementPool updateCacheSizePool;

   SizeJournal(DiskCacheDbHelper var1) {
      this.dbHelper = var1;
      this.updateCacheSizePool = new SqliteStatementPool(var1);
   }

   void clearInTransaction() {
      this.dbHelper.getReadableDatabase().delete("size", (String)null, (String[])null);
      this.size.set(0L);
   }

   void decrementSizeInTransaction(SizeSQLiteTransactionListener var1, long var2) {
      this.incrementSizeInTransaction(var1, -var2);
   }

   void endSizeTransaction(SizeSQLiteTransactionListener var1) {
      var1.clear();
      this.sizeListenerPool.release(var1);
   }

   long getCacheSizeBytes() {
      return this.size.get();
   }

   void incrementSizeInTransaction(SizeSQLiteTransactionListener var1, long var2) {
      var1.updatedSize = var2;
      SQLiteStatement var7 = this.updateCacheSizePool.obtain("UPDATE size SET size = size + ?");

      try {
         var7.bindLong(1, var2);
         var7.executeUpdateDelete();
         this.size.addAndGet(var2);
      } finally {
         this.updateCacheSizePool.offer("UPDATE size SET size = size + ?", var7);
      }

   }

   void open() {
      SQLiteDatabase var7 = this.dbHelper.getReadableDatabase();
      long var4 = DatabaseUtils.longForQuery(var7, "SELECT COUNT(*) FROM size", (String[])null);
      long var2 = 0L;
      boolean var1;
      if (0L != var4) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (!var1) {
         ContentValues var6 = new ContentValues();
         var6.put("size", 0);
         var7.insert("size", (String)null, var6);
      } else {
         var2 = DatabaseUtils.longForQuery(var7, "SELECT size FROM size", (String[])null);
      }

      this.size.set(var2);
   }

   SizeSQLiteTransactionListener prepareSizeTransaction() {
      SizeSQLiteTransactionListener var2 = (SizeSQLiteTransactionListener)this.sizeListenerPool.acquire();
      SizeSQLiteTransactionListener var1 = var2;
      if (var2 == null) {
         var1 = new SizeSQLiteTransactionListener(this);
      }

      return var1;
   }

   final class SizeSQLiteTransactionListener implements SQLiteTransactionListener, FactoryPools.Poolable {
      final SizeJournal this$0;
      private long updatedSize;

      SizeSQLiteTransactionListener(SizeJournal var1) {
         this.this$0 = var1;
      }

      void clear() {
         this.updatedSize = 0L;
      }

      public StateVerifier getVerifier() {
         return StateVerifier.newInstance();
      }

      public void onBegin() {
      }

      public void onCommit() {
      }

      public void onRollback() {
         this.this$0.size.addAndGet(-this.updatedSize);
      }
   }
}
