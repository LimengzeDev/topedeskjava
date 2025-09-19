package androidx.room.paging;

import android.database.Cursor;
import androidx.paging.PositionalDataSource;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQuery;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

public abstract class LimitOffsetDataSource<T> extends PositionalDataSource<T> {
   private final String mCountQuery;
   private final RoomDatabase mDb;
   private final boolean mInTransaction;
   private final String mLimitOffsetQuery;
   private final InvalidationTracker.Observer mObserver;
   private final AtomicBoolean mRegisteredObserver;
   private final RoomSQLiteQuery mSourceQuery;

   protected LimitOffsetDataSource(RoomDatabase var1, RoomSQLiteQuery var2, boolean var3, boolean var4, String... var5) {
      this.mRegisteredObserver = new AtomicBoolean(false);
      this.mDb = var1;
      this.mSourceQuery = var2;
      this.mInTransaction = var3;
      StringBuilder var6 = new StringBuilder();
      var6.append("SELECT COUNT(*) FROM ( ");
      var6.append(var2.getSql());
      var6.append(" )");
      this.mCountQuery = var6.toString();
      var6 = new StringBuilder();
      var6.append("SELECT * FROM ( ");
      var6.append(var2.getSql());
      var6.append(" ) LIMIT ? OFFSET ?");
      this.mLimitOffsetQuery = var6.toString();
      this.mObserver = new InvalidationTracker.Observer(this, var5) {
         final LimitOffsetDataSource this$0;

         {
            this.this$0 = var1;
         }

         public void onInvalidated(Set<String> var1) {
            this.this$0.invalidate();
         }
      };
      if (var4) {
         this.registerObserverIfNecessary();
      }

   }

   protected LimitOffsetDataSource(RoomDatabase var1, RoomSQLiteQuery var2, boolean var3, String... var4) {
      this(var1, var2, var3, true, var4);
   }

   protected LimitOffsetDataSource(RoomDatabase var1, SupportSQLiteQuery var2, boolean var3, boolean var4, String... var5) {
      this(var1, RoomSQLiteQuery.copyFrom(var2), var3, var4, var5);
   }

   protected LimitOffsetDataSource(RoomDatabase var1, SupportSQLiteQuery var2, boolean var3, String... var4) {
      this(var1, RoomSQLiteQuery.copyFrom(var2), var3, var4);
   }

   private RoomSQLiteQuery getSQLiteQuery(int var1, int var2) {
      RoomSQLiteQuery var3 = RoomSQLiteQuery.acquire(this.mLimitOffsetQuery, this.mSourceQuery.getArgCount() + 2);
      var3.copyArgumentsFrom(this.mSourceQuery);
      var3.bindLong(var3.getArgCount() - 1, (long)var2);
      var3.bindLong(var3.getArgCount(), (long)var1);
      return var3;
   }

   private void registerObserverIfNecessary() {
      if (this.mRegisteredObserver.compareAndSet(false, true)) {
         this.mDb.getInvalidationTracker().addWeakObserver(this.mObserver);
      }

   }

   protected abstract List<T> convertRows(Cursor var1);

   public int countItems() {
      this.registerObserverIfNecessary();
      RoomSQLiteQuery var2 = RoomSQLiteQuery.acquire(this.mCountQuery, this.mSourceQuery.getArgCount());
      var2.copyArgumentsFrom(this.mSourceQuery);
      Cursor var4 = this.mDb.query(var2);

      try {
         if (var4.moveToFirst()) {
            int var1 = var4.getInt(0);
            return var1;
         }
      } finally {
         var4.close();
         var2.release();
      }

      return 0;
   }

   public boolean isInvalid() {
      this.registerObserverIfNecessary();
      this.mDb.getInvalidationTracker().refreshVersionsSync();
      return super.isInvalid();
   }

   public void loadInitial(PositionalDataSource.LoadInitialParams var1, PositionalDataSource.LoadInitialCallback<T> var2) {
      this.registerObserverIfNecessary();
      List var7 = Collections.emptyList();
      this.mDb.beginTransaction();
      Object var8 = null;
      Cursor var6 = null;
      Object var9 = null;

      int var3;
      int var4;
      RoomSQLiteQuery var5;
      List var43;
      label459: {
         Throwable var40;
         label464: {
            Throwable var10000;
            boolean var10001;
            label452: {
               label461: {
                  try {
                     var4 = this.countItems();
                  } catch (Throwable var39) {
                     var10000 = var39;
                     var10001 = false;
                     break label461;
                  }

                  if (var4 == 0) {
                     var3 = 0;
                     var5 = null;
                     var6 = (Cursor)var8;
                     var43 = var7;
                     break label459;
                  }

                  label447:
                  try {
                     var3 = computeInitialLoadPosition(var1, var4);
                     var5 = this.getSQLiteQuery(var3, computeInitialLoadSize(var1, var3, var4));
                     break label452;
                  } catch (Throwable var38) {
                     var10000 = var38;
                     var10001 = false;
                     break label447;
                  }
               }

               var40 = var10000;
               var5 = null;
               break label464;
            }

            Cursor var41 = (Cursor)var9;

            label462: {
               try {
                  var6 = this.mDb.query(var5);
               } catch (Throwable var37) {
                  var10000 = var37;
                  var10001 = false;
                  break label462;
               }

               var41 = var6;

               try {
                  var7 = this.convertRows(var6);
               } catch (Throwable var36) {
                  var10000 = var36;
                  var10001 = false;
                  break label462;
               }

               var41 = var6;

               try {
                  this.mDb.setTransactionSuccessful();
               } catch (Throwable var35) {
                  var10000 = var35;
                  var10001 = false;
                  break label462;
               }

               var43 = var7;
               break label459;
            }

            Throwable var42 = var10000;
            var6 = var41;
            var40 = var42;
         }

         if (var6 != null) {
            var6.close();
         }

         this.mDb.endTransaction();
         if (var5 != null) {
            var5.release();
         }

         throw var40;
      }

      if (var6 != null) {
         var6.close();
      }

      this.mDb.endTransaction();
      if (var5 != null) {
         var5.release();
      }

      var2.onResult(var43, var3, var4);
   }

   public List<T> loadRange(int var1, int var2) {
      RoomSQLiteQuery var5 = this.getSQLiteQuery(var1, var2);
      Cursor var3;
      if (this.mInTransaction) {
         this.mDb.beginTransaction();
         var3 = null;

         List var6;
         Cursor var27;
         label254: {
            Throwable var10000;
            label255: {
               boolean var10001;
               try {
                  var27 = this.mDb.query(var5);
               } catch (Throwable var26) {
                  var10000 = var26;
                  var10001 = false;
                  break label255;
               }

               var3 = var27;

               try {
                  var6 = this.convertRows(var27);
               } catch (Throwable var25) {
                  var10000 = var25;
                  var10001 = false;
                  break label255;
               }

               var3 = var27;

               label238:
               try {
                  this.mDb.setTransactionSuccessful();
                  break label254;
               } catch (Throwable var24) {
                  var10000 = var24;
                  var10001 = false;
                  break label238;
               }
            }

            Throwable var28 = var10000;
            if (var3 != null) {
               var3.close();
            }

            this.mDb.endTransaction();
            var5.release();
            throw var28;
         }

         if (var27 != null) {
            var27.close();
         }

         this.mDb.endTransaction();
         var5.release();
         return var6;
      } else {
         var3 = this.mDb.query(var5);

         List var4;
         try {
            var4 = this.convertRows(var3);
         } finally {
            var3.close();
            var5.release();
         }

         return var4;
      }
   }

   public void loadRange(PositionalDataSource.LoadRangeParams var1, PositionalDataSource.LoadRangeCallback<T> var2) {
      var2.onResult(this.loadRange(var1.startPosition, var1.loadSize));
   }
}
