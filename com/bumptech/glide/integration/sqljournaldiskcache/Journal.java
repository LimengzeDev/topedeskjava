package com.bumptech.glide.integration.sqljournaldiskcache;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteStatement;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.util.Preconditions;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

final class Journal {
   private static final int CONTAINS_KEY_KEY_IDX = 1;
   private static final String CONTAINS_KEY_SQL = "SELECT COUNT(*) FROM journal WHERE key = ?";
   private static final int DELETE_BATCH_SIZE = 200;
   private static final int DELETE_ENTRY_KEY_IDX = 1;
   private static final String DELETE_ENTRY_SQL = "DELETE FROM journal WHERE key = ?";
   private static final int INSERT_NEW_KEY_KEY_IDX = 1;
   private static final int INSERT_NEW_KEY_MODIFIED_TIME_IDX = 2;
   private static final int INSERT_NEW_KEY_SIZE_IDX = 3;
   private static final String INSERT_NEW_KEY_SQL = "INSERT OR REPLACE INTO journal(key, last_modified_time, size) VALUES (?, ?, ?)";
   private static final boolean LOG_DEBUG = Log.isLoggable("Journal", 3);
   private static final boolean LOG_VERBOSE = Log.isLoggable("Journal", 2);
   private static final boolean LOG_WARN = Log.isLoggable("Journal", 5);
   private static final int LRU_BATCH_SIZE = 25;
   private static final String LRU_ORDER_BY = "last_modified_time ASC, rowid ASC";
   private static final String[] LRU_PROJECTION = new String[]{"key", "size"};
   private static final String LRU_WHERE = "pending_delete = 0";
   private static final String[] PENDING_DELETE_PROJECTION = new String[]{"key"};
   private static final String ROW_ID = "rowid";
   private static final int SELECT_ENTRY_SIZE_NOT_PENDING_KEY_IDX = 1;
   private static final String SELECT_ENTRY_SIZE_NOT_PENDING_SQL = "SELECT size FROM journal WHERE key = ? AND pending_delete = 0";
   private static final int STALE_BATCH_SIZE = 25;
   private static final String STALE_ORDER_BY = "rowid ASC";
   private static final String[] STALE_PROJECTION = new String[]{"key", "last_modified_time", "rowid"};
   private static final String STALE_WHERE = "rowid > ? AND last_modified_time < ?";
   private static final String SUM_SIZE_WHERE_NOT_PENDING_DELETE = "SELECT SUM(size) FROM journal WHERE pending_delete = 0";
   private static final String TAG = "Journal";
   private static final String WHERE_KEY = "key = ?";
   private static final String WHERE_PENDING_DELETE = "pending_delete != 0";
   private final Clock clock;
   private final DiskCacheDbHelper dbHelper;
   private final SizeJournal sizeJournal;
   private final SqliteStatementPool statementPool;
   private final Handler updateTimesHandler;

   Journal(DiskCacheDbHelper var1, Looper var2, int var3, Clock var4) {
      this.dbHelper = var1;
      this.sizeJournal = new SizeJournal(var1);
      this.statementPool = new SqliteStatementPool(var1);
      this.clock = var4;
      this.updateTimesHandler = new Handler(var2, new UpdateTimesCallback(var1, var3, var4));
   }

   private static String buildKeySelectionSet(int var0) {
      byte var1 = 0;
      boolean var3;
      if (var0 > 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      Preconditions.checkArgument(var3);
      int var2 = var0 - 1;
      StringBuilder var4 = new StringBuilder(7 + var2 * 2 + 2);
      var4.append("key");
      var4.append(" IN(");

      for(var0 = var1; var0 < var2; ++var0) {
         var4.append("?,");
      }

      var4.append("?)");
      return var4.toString();
   }

   void abortPut(String param1) {
      // $FF: Couldn't be decompiled
   }

   void clear() {
      SQLiteDatabase var2 = this.dbHelper.getWritableDatabase();
      var2.beginTransactionNonExclusive();

      try {
         var2.delete("journal", (String)null, (String[])null);
         this.sizeJournal.clearInTransaction();
         var2.setTransactionSuccessful();
      } finally {
         var2.endTransaction();
      }

   }

   void delete(List<String> var1) {
      SQLiteDatabase var6 = this.dbHelper.getWritableDatabase();

      int var3;
      for(int var2 = 0; var2 < var1.size(); var2 = var3) {
         int var4 = var1.size();
         var3 = var2 + 200;
         var4 = Math.min(var4, var3);
         List var7 = var1.subList(var2, var4);
         int var5 = var7.size();
         StringBuilder var11;
         if (var5 == 0) {
            if (LOG_WARN) {
               var11 = new StringBuilder();
               var11.append("Unexpectedly 0 sized batch between: ");
               var11.append(var2);
               var11.append(" and endPosition: ");
               var11.append(var4);
               Log.w("Journal", var11.toString());
            }
         } else {
            String[] var8 = (String[])var7.toArray(new String[var5]);
            var6.beginTransactionNonExclusive();

            try {
               var2 = var6.delete("journal", buildKeySelectionSet(var5), var8);
               if (var2 != var8.length && LOG_WARN) {
                  var11 = new StringBuilder();
                  var11.append("Failed to delete all expected entries, expected: ");
                  var11.append(var8.length);
                  var11.append(", deleted: ");
                  var11.append(var2);
                  Log.w("Journal", var11.toString());
               }

               var6.setTransactionSuccessful();
            } finally {
               var6.endTransaction();
            }
         }
      }

   }

   void get(String var1) {
      this.updateTimesHandler.obtainMessage(1, var1).sendToTarget();
   }

   long getCurrentSizeBytes() {
      return this.sizeJournal.getCacheSizeBytes();
   }

   List<String> getLeastRecentlyUsed(long var1) {
      SQLiteDatabase var9 = this.dbHelper.getReadableDatabase();
      ArrayList var8 = new ArrayList();
      long var6 = 0L;
      boolean var3 = false;

      for(int var4 = 0; !var3 && var6 < var1; var4 += 25) {
         String[] var11 = LRU_PROJECTION;
         StringBuilder var10 = new StringBuilder();
         var10.append(var4);
         var10.append(", ");
         var10.append(25);
         Cursor var35 = var9.query("journal", var11, "pending_delete = 0", (String[])null, (String)null, (String)null, "last_modified_time ASC, rowid ASC", var10.toString());

         int var32;
         label303: {
            Throwable var10000;
            label311: {
               int var5;
               boolean var10001;
               try {
                  var5 = var35.getColumnIndexOrThrow("key");
                  var32 = var35.getColumnIndexOrThrow("size");
               } catch (Throwable var30) {
                  var10000 = var30;
                  var10001 = false;
                  break label311;
               }

               while(true) {
                  try {
                     if (!var35.moveToNext()) {
                        break;
                     }
                  } catch (Throwable var31) {
                     var10000 = var31;
                     var10001 = false;
                     break label311;
                  }

                  if (var6 >= var1) {
                     break;
                  }

                  try {
                     var8.add(var35.getString(var5));
                     var6 += var35.getLong(var32);
                  } catch (Throwable var29) {
                     var10000 = var29;
                     var10001 = false;
                     break label311;
                  }
               }

               label289:
               try {
                  var32 = var35.getCount();
                  break label303;
               } catch (Throwable var28) {
                  var10000 = var28;
                  var10001 = false;
                  break label289;
               }
            }

            Throwable var33 = var10000;
            var35.close();
            throw var33;
         }

         if (var32 < 25) {
            var3 = true;
         } else {
            var3 = false;
         }

         var35.close();
      }

      if (var3 && var6 < var1) {
         StringBuilder var34 = new StringBuilder();
         var34.append("Size mismatch, expected to be able to evict at least ");
         var34.append(var1);
         var34.append(" bytes, but only found ");
         var34.append(var6);
         var34.append(" bytes worth of entries!");
         throw new IllegalStateException(var34.toString());
      } else {
         return var8;
      }
   }

   List<String> getPendingDeleteKeys() {
      ArrayList var4 = new ArrayList();
      Cursor var1 = this.dbHelper.getReadableDatabase().query("journal", PENDING_DELETE_PROJECTION, "pending_delete != 0", (String[])null, (String)null, (String)null, (String)null);

      while(true) {
         boolean var6 = false;

         try {
            var6 = true;
            if (!var1.moveToNext()) {
               var6 = false;
               break;
            }

            String var3 = var1.getString(var1.getColumnIndexOrThrow("key"));
            if (TextUtils.isEmpty(var3)) {
               if (LOG_WARN) {
                  StringBuilder var2 = new StringBuilder();
                  var2.append("Found empty or null key: %s, skipping delete: ");
                  var2.append(var3);
                  Log.w("Journal", var2.toString());
                  var6 = false;
               }
            } else {
               var4.add(var3);
               var6 = false;
            }
         } finally {
            if (var6) {
               var1.close();
            }
         }
      }

      var1.close();
      return var4;
   }

   List<String> getStaleEntries(long var1) {
      SQLiteDatabase var7 = this.dbHelper.getReadableDatabase();
      ArrayList var8 = new ArrayList();
      long var5 = 0L;
      boolean var3 = false;

      while(!var3) {
         String[] var9 = STALE_PROJECTION;
         var3 = true;
         Cursor var31 = var7.query("journal", var9, "pending_delete = 0 AND rowid > ? AND last_modified_time < ?", new String[]{String.valueOf(var5), String.valueOf(var1)}, (String)null, (String)null, "rowid ASC", String.valueOf(25));

         int var4;
         label292: {
            Throwable var10000;
            label293: {
               boolean var10001;
               try {
                  var4 = var31.getColumnIndexOrThrow("key");
               } catch (Throwable var28) {
                  var10000 = var28;
                  var10001 = false;
                  break label293;
               }

               while(true) {
                  try {
                     if (!var31.moveToNext()) {
                        break;
                     }

                     var8.add(var31.getString(var4));
                     var5 = var31.getLong(var31.getColumnIndexOrThrow("rowid"));
                  } catch (Throwable var29) {
                     var10000 = var29;
                     var10001 = false;
                     break label293;
                  }
               }

               label272:
               try {
                  var4 = var31.getCount();
                  break label292;
               } catch (Throwable var27) {
                  var10000 = var27;
                  var10001 = false;
                  break label272;
               }
            }

            Throwable var30 = var10000;
            if (var31 != null) {
               try {
                  var31.close();
               } catch (Throwable var26) {
                  var30.addSuppressed(var26);
                  throw var30;
               }
            }

            throw var30;
         }

         if (var4 >= 25) {
            var3 = false;
         }

         if (var31 != null) {
            var31.close();
         }
      }

      return var8;
   }

   void markPendingDelete(List<String> var1) {
      ContentValues var8 = new ContentValues();
      var8.put("pending_delete", 1);
      SQLiteDatabase var7 = this.dbHelper.getWritableDatabase();

      int var3;
      for(int var2 = 0; var2 < var1.size(); var2 = var3) {
         int var4 = var1.size();
         var3 = var2 + 200;
         List var9 = var1.subList(var2, Math.min(var4, var3));
         var2 = var9.size();
         String[] var12 = (String[])var9.toArray(new String[var2]);
         String var11 = buildKeySelectionSet(var2);
         SizeJournal.SizeSQLiteTransactionListener var15 = this.sizeJournal.prepareSizeTransaction();
         var7.beginTransactionWithListenerNonExclusive(var15);

         try {
            StringBuilder var10 = new StringBuilder();
            var10.append("SELECT SUM(size) FROM journal WHERE pending_delete = 0 AND ");
            var10.append(var11);
            long var5 = DatabaseUtils.longForQuery(var7, var10.toString(), var12);
            this.sizeJournal.decrementSizeInTransaction(var15, var5);
            var7.update("journal", var8, var11, var12);
            var7.setTransactionSuccessful();
         } finally {
            var7.endTransaction();
            this.sizeJournal.endSizeTransaction(var15);
         }
      }

   }

   void open() {
      this.sizeJournal.open();
   }

   void put(String var1, long var2) {
      Preconditions.checkArgument(TextUtils.isEmpty(var1) ^ true);
      SQLiteDatabase var4 = this.dbHelper.getWritableDatabase();
      SQLiteStatement var5 = this.statementPool.obtain("INSERT OR REPLACE INTO journal(key, last_modified_time, size) VALUES (?, ?, ?)");
      var5.bindString(1, var1);
      var5.bindLong(2, this.clock.currentTimeMillis());
      var5.bindLong(3, var2);
      SizeJournal.SizeSQLiteTransactionListener var6 = this.sizeJournal.prepareSizeTransaction();
      var4.beginTransactionWithListenerNonExclusive(var6);

      try {
         var5.executeInsert();
         this.sizeJournal.incrementSizeInTransaction(var6, var2);
         var4.setTransactionSuccessful();
      } finally {
         var4.endTransaction();
         this.statementPool.offer("INSERT OR REPLACE INTO journal(key, last_modified_time, size) VALUES (?, ?, ?)", var5);
         this.sizeJournal.endSizeTransaction(var6);
      }

   }

   private static class UpdateTimesCallback implements Handler.Callback {
      private final String batchUpdatedModifiedTimeSql;
      private final Clock clock;
      private final SQLiteOpenHelper dbHelper;
      private final List<String> keysToUpdate;
      private SQLiteStatement sqlStatement;
      private final int updateModifiedTimeBatchSize;

      UpdateTimesCallback(SQLiteOpenHelper var1, int var2, Clock var3) {
         this.clock = var3;
         boolean var4;
         if (var2 > 0) {
            var4 = true;
         } else {
            var4 = false;
         }

         Preconditions.checkArgument(var4);
         this.dbHelper = var1;
         this.updateModifiedTimeBatchSize = var2;
         this.keysToUpdate = new ArrayList(var2);
         StringBuilder var5 = new StringBuilder();
         var5.append("UPDATE journal SET last_modified_time = ? WHERE ");
         var5.append(Journal.buildKeySelectionSet(var2));
         this.batchUpdatedModifiedTimeSql = var5.toString();
      }

      private SQLiteStatement getSqlStatement() {
         if (this.sqlStatement == null) {
            this.sqlStatement = this.dbHelper.getWritableDatabase().compileStatement(this.batchUpdatedModifiedTimeSql);
         }

         return this.sqlStatement;
      }

      private void updateTimes() {
         long var3 = this.clock.currentTimeMillis();
         SQLiteDatabase var7 = this.dbHelper.getWritableDatabase();
         SQLiteStatement var8 = this.getSqlStatement();
         long var5 = this.clock.currentTimeMillis();
         var8.bindLong(1, var5);
         int var2 = this.keysToUpdate.size();

         int var1;
         for(var1 = 0; var1 < var2; ++var1) {
            var8.bindString(var1 + 2, (String)this.keysToUpdate.get(var1));
         }

         var7.beginTransactionNonExclusive();

         label166: {
            Throwable var10000;
            label176: {
               boolean var10001;
               try {
                  var2 = var8.executeUpdateDelete();
                  var1 = this.updateModifiedTimeBatchSize;
               } catch (Throwable var21) {
                  var10000 = var21;
                  var10001 = false;
                  break label176;
               }

               if (var2 != var1) {
                  try {
                     if (Journal.LOG_DEBUG) {
                        HashSet var9 = new HashSet(this.keysToUpdate);
                        StringBuilder var23 = new StringBuilder();
                        var23.append("Failed to update modified time for all rows, time: ");
                        var23.append(var5);
                        var23.append(", expected: ");
                        var23.append(this.updateModifiedTimeBatchSize);
                        var23.append(", actually updated: ");
                        var23.append(var2);
                        var23.append(", unique keys: ");
                        var23.append(var9.size());
                        Log.d("Journal", var23.toString());
                     }
                  } catch (Throwable var20) {
                     var10000 = var20;
                     var10001 = false;
                     break label176;
                  }
               }

               label158:
               try {
                  var7.setTransactionSuccessful();
                  break label166;
               } catch (Throwable var19) {
                  var10000 = var19;
                  var10001 = false;
                  break label158;
               }
            }

            Throwable var24 = var10000;
            var7.endTransaction();
            throw var24;
         }

         var7.endTransaction();
         if (Journal.LOG_VERBOSE) {
            StringBuilder var22 = new StringBuilder();
            var22.append("Completed update times with ");
            var22.append(this.keysToUpdate.size());
            var22.append(" updates in ");
            var22.append(this.clock.currentTimeMillis() - var3);
            Log.v("Journal", var22.toString());
         }

      }

      public boolean handleMessage(Message var1) {
         if (var1.what != 1) {
            return false;
         } else {
            String var2 = (String)var1.obj;
            if (!this.keysToUpdate.contains(var2)) {
               this.keysToUpdate.add(var2);
            }

            if (this.keysToUpdate.size() == this.updateModifiedTimeBatchSize) {
               this.updateTimes();
               this.keysToUpdate.clear();
            }

            return true;
         }
      }
   }
}
