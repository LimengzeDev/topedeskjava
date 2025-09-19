package androidx.room;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.os.Build.VERSION;
import android.util.Log;
import androidx.arch.core.internal.SafeIterableMap;
import androidx.lifecycle.LiveData;
import androidx.sqlite.db.SimpleSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;

public class InvalidationTracker {
   private static final String CREATE_TRACKING_TABLE_SQL = "CREATE TEMP TABLE room_table_modification_log(table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)";
   private static final String INVALIDATED_COLUMN_NAME = "invalidated";
   static final String RESET_UPDATED_TABLES_SQL = "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1 ";
   static final String SELECT_UPDATED_TABLES_SQL = "SELECT * FROM room_table_modification_log WHERE invalidated = 1;";
   private static final String TABLE_ID_COLUMN_NAME = "table_id";
   private static final String[] TRIGGERS = new String[]{"UPDATE", "DELETE", "INSERT"};
   private static final String UPDATE_TABLE_NAME = "room_table_modification_log";
   AutoCloser mAutoCloser;
   volatile SupportSQLiteStatement mCleanupStatement;
   final RoomDatabase mDatabase;
   private volatile boolean mInitialized;
   private final InvalidationLiveDataContainer mInvalidationLiveDataContainer;
   private MultiInstanceInvalidationClient mMultiInstanceInvalidationClient;
   private ObservedTableTracker mObservedTableTracker;
   final SafeIterableMap<Observer, ObserverWrapper> mObserverMap;
   AtomicBoolean mPendingRefresh;
   Runnable mRefreshRunnable;
   final HashMap<String, Integer> mTableIdLookup;
   final String[] mTableNames;
   private Map<String, Set<String>> mViewTables;

   public InvalidationTracker(RoomDatabase var1, Map<String, String> var2, Map<String, Set<String>> var3, String... var4) {
      this.mAutoCloser = null;
      int var5 = 0;
      this.mPendingRefresh = new AtomicBoolean(false);
      this.mInitialized = false;
      this.mObserverMap = new SafeIterableMap();
      this.mRefreshRunnable = new Runnable(this) {
         final InvalidationTracker this$0;

         {
            this.this$0 = var1;
         }

         private Set<Integer> checkUpdatedTable() {
            HashSet var2 = new HashSet();
            Cursor var1 = this.this$0.mDatabase.query(new SimpleSQLiteQuery("SELECT * FROM room_table_modification_log WHERE invalidated = 1;"));

            while(true) {
               boolean var4 = false;

               try {
                  var4 = true;
                  if (!var1.moveToNext()) {
                     var4 = false;
                     break;
                  }

                  var2.add(var1.getInt(0));
                  var4 = false;
               } finally {
                  if (var4) {
                     var1.close();
                  }
               }
            }

            var1.close();
            if (!var2.isEmpty()) {
               this.this$0.mCleanupStatement.executeUpdateDelete();
            }

            return var2;
         }

         public void run() {
            // $FF: Couldn't be decompiled
         }
      };
      this.mDatabase = var1;
      this.mObservedTableTracker = new ObservedTableTracker(var4.length);
      this.mTableIdLookup = new HashMap();
      this.mViewTables = var3;
      this.mInvalidationLiveDataContainer = new InvalidationLiveDataContainer(var1);
      int var6 = var4.length;

      String var10;
      for(this.mTableNames = new String[var6]; var5 < var6; ++var5) {
         String var7 = var4[var5].toLowerCase(Locale.US);
         this.mTableIdLookup.put(var7, var5);
         var10 = (String)var2.get(var4[var5]);
         if (var10 != null) {
            this.mTableNames[var5] = var10.toLowerCase(Locale.US);
         } else {
            this.mTableNames[var5] = var7;
         }
      }

      Iterator var8 = var2.entrySet().iterator();

      while(var8.hasNext()) {
         Map.Entry var11 = (Map.Entry)var8.next();
         String var9 = ((String)var11.getValue()).toLowerCase(Locale.US);
         if (this.mTableIdLookup.containsKey(var9)) {
            var10 = ((String)var11.getKey()).toLowerCase(Locale.US);
            HashMap var12 = this.mTableIdLookup;
            var12.put(var10, (Integer)var12.get(var9));
         }
      }

   }

   public InvalidationTracker(RoomDatabase var1, String... var2) {
      this(var1, new HashMap(), Collections.emptyMap(), var2);
   }

   private static void appendTriggerName(StringBuilder var0, String var1, String var2) {
      var0.append("`");
      var0.append("room_table_modification_trigger_");
      var0.append(var1);
      var0.append("_");
      var0.append(var2);
      var0.append("`");
   }

   private static void beginTransactionInternal(SupportSQLiteDatabase var0) {
      if (VERSION.SDK_INT >= 16 && var0.isWriteAheadLoggingEnabled()) {
         var0.beginTransactionNonExclusive();
      } else {
         var0.beginTransaction();
      }

   }

   private String[] resolveViews(String[] var1) {
      HashSet var6 = new HashSet();
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         String var5 = var1[var2];
         String var4 = var5.toLowerCase(Locale.US);
         if (this.mViewTables.containsKey(var4)) {
            var6.addAll((Collection)this.mViewTables.get(var4));
         } else {
            var6.add(var5);
         }
      }

      return (String[])var6.toArray(new String[var6.size()]);
   }

   private void startTrackingTable(SupportSQLiteDatabase var1, int var2) {
      StringBuilder var5 = new StringBuilder();
      var5.append("INSERT OR IGNORE INTO room_table_modification_log VALUES(");
      var5.append(var2);
      var5.append(", 0)");
      var1.execSQL(var5.toString());
      String var6 = this.mTableNames[var2];
      StringBuilder var8 = new StringBuilder();
      String[] var7 = TRIGGERS;
      int var4 = var7.length;

      for(int var3 = 0; var3 < var4; ++var3) {
         String var9 = var7[var3];
         var8.setLength(0);
         var8.append("CREATE TEMP TRIGGER IF NOT EXISTS ");
         appendTriggerName(var8, var6, var9);
         var8.append(" AFTER ");
         var8.append(var9);
         var8.append(" ON `");
         var8.append(var6);
         var8.append("` BEGIN UPDATE ");
         var8.append("room_table_modification_log");
         var8.append(" SET ");
         var8.append("invalidated");
         var8.append(" = 1");
         var8.append(" WHERE ");
         var8.append("table_id");
         var8.append(" = ");
         var8.append(var2);
         var8.append(" AND ");
         var8.append("invalidated");
         var8.append(" = 0");
         var8.append("; END");
         var1.execSQL(var8.toString());
      }

   }

   private void stopTrackingTable(SupportSQLiteDatabase var1, int var2) {
      String var6 = this.mTableNames[var2];
      StringBuilder var7 = new StringBuilder();
      String[] var4 = TRIGGERS;
      int var3 = var4.length;

      for(var2 = 0; var2 < var3; ++var2) {
         String var5 = var4[var2];
         var7.setLength(0);
         var7.append("DROP TRIGGER IF EXISTS ");
         appendTriggerName(var7, var6, var5);
         var1.execSQL(var7.toString());
      }

   }

   private String[] validateAndResolveTableNames(String[] var1) {
      String[] var4 = this.resolveViews(var1);
      int var3 = var4.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         String var5 = var4[var2];
         if (!this.mTableIdLookup.containsKey(var5.toLowerCase(Locale.US))) {
            StringBuilder var6 = new StringBuilder();
            var6.append("There is no table with name ");
            var6.append(var5);
            throw new IllegalArgumentException(var6.toString());
         }
      }

      return var4;
   }

   public void addObserver(Observer param1) {
      // $FF: Couldn't be decompiled
   }

   public void addWeakObserver(Observer var1) {
      this.addObserver(new WeakObserver(this, var1));
   }

   @Deprecated
   public <T> LiveData<T> createLiveData(String[] var1, Callable<T> var2) {
      return this.createLiveData(var1, false, var2);
   }

   public <T> LiveData<T> createLiveData(String[] var1, boolean var2, Callable<T> var3) {
      return this.mInvalidationLiveDataContainer.create(this.validateAndResolveTableNames(var1), var2, var3);
   }

   boolean ensureInitialization() {
      if (!this.mDatabase.isOpen()) {
         return false;
      } else {
         if (!this.mInitialized) {
            this.mDatabase.getOpenHelper().getWritableDatabase();
         }

         if (!this.mInitialized) {
            Log.e("ROOM", "database is not initialized even though it is open");
            return false;
         } else {
            return true;
         }
      }
   }

   void internalInit(SupportSQLiteDatabase var1) {
      synchronized(this){}

      Throwable var10000;
      boolean var10001;
      label123: {
         try {
            if (this.mInitialized) {
               Log.e("ROOM", "Invalidation tracker is initialized twice :/.");
               return;
            }
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label123;
         }

         label117:
         try {
            var1.execSQL("PRAGMA temp_store = MEMORY;");
            var1.execSQL("PRAGMA recursive_triggers='ON';");
            var1.execSQL("CREATE TEMP TABLE room_table_modification_log(table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
            this.syncTriggers(var1);
            this.mCleanupStatement = var1.compileStatement("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1 ");
            this.mInitialized = true;
            return;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            break label117;
         }
      }

      while(true) {
         Throwable var14 = var10000;

         try {
            throw var14;
         } catch (Throwable var11) {
            var10000 = var11;
            var10001 = false;
            continue;
         }
      }
   }

   public void notifyObserversByTableNames(String... var1) {
      SafeIterableMap var2 = this.mObserverMap;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label221: {
         Iterator var3;
         try {
            var3 = this.mObserverMap.iterator();
         } catch (Throwable var23) {
            var10000 = var23;
            var10001 = false;
            break label221;
         }

         while(true) {
            try {
               while(var3.hasNext()) {
                  Map.Entry var4 = (Map.Entry)var3.next();
                  if (!((Observer)var4.getKey()).isRemote()) {
                     ((ObserverWrapper)var4.getValue()).notifyByTableNames(var1);
                  }
               }
            } catch (Throwable var24) {
               var10000 = var24;
               var10001 = false;
               break;
            }

            try {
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

   void onAutoCloseCallback() {
      // $FF: Couldn't be decompiled
   }

   public void refreshVersionsAsync() {
      if (this.mPendingRefresh.compareAndSet(false, true)) {
         AutoCloser var1 = this.mAutoCloser;
         if (var1 != null) {
            var1.incrementCountAndEnsureDbIsOpen();
         }

         this.mDatabase.getQueryExecutor().execute(this.mRefreshRunnable);
      }

   }

   public void refreshVersionsSync() {
      AutoCloser var1 = this.mAutoCloser;
      if (var1 != null) {
         var1.incrementCountAndEnsureDbIsOpen();
      }

      this.syncTriggers();
      this.mRefreshRunnable.run();
   }

   public void removeObserver(Observer param1) {
      // $FF: Couldn't be decompiled
   }

   void setAutoCloser(AutoCloser var1) {
      this.mAutoCloser = var1;
      var1.setAutoCloseCallback(new InvalidationTracker$$ExternalSyntheticLambda0(this));
   }

   void startMultiInstanceInvalidation(Context var1, String var2, Intent var3) {
      this.mMultiInstanceInvalidationClient = new MultiInstanceInvalidationClient(var1, var2, var3, this, this.mDatabase.getQueryExecutor());
   }

   void stopMultiInstanceInvalidation() {
      MultiInstanceInvalidationClient var1 = this.mMultiInstanceInvalidationClient;
      if (var1 != null) {
         var1.stop();
         this.mMultiInstanceInvalidationClient = null;
      }

   }

   void syncTriggers() {
      if (this.mDatabase.isOpen()) {
         this.syncTriggers(this.mDatabase.getOpenHelper().getWritableDatabase());
      }
   }

   void syncTriggers(SupportSQLiteDatabase var1) {
      if (!var1.inTransaction()) {
         while(true) {
            Object var128;
            label796: {
               IllegalStateException var130;
               label795: {
                  SQLiteException var10000;
                  label801: {
                     Lock var5;
                     boolean var10001;
                     try {
                        var5 = this.mDatabase.getCloseLock();
                        var5.lock();
                     } catch (IllegalStateException var125) {
                        var130 = var125;
                        var10001 = false;
                        break label795;
                     } catch (SQLiteException var126) {
                        var10000 = var126;
                        var10001 = false;
                        break label801;
                     }

                     Throwable var131;
                     label802: {
                        int[] var6;
                        try {
                           var6 = this.mObservedTableTracker.getTablesToSync();
                        } catch (Throwable var124) {
                           var131 = var124;
                           var10001 = false;
                           break label802;
                        }

                        if (var6 == null) {
                           try {
                              var5.unlock();
                              return;
                           } catch (IllegalStateException var115) {
                              var130 = var115;
                              var10001 = false;
                              break label795;
                           } catch (SQLiteException var116) {
                              var10000 = var116;
                              var10001 = false;
                              break label801;
                           }
                        }

                        int var3;
                        try {
                           var3 = var6.length;
                           beginTransactionInternal(var1);
                        } catch (Throwable var123) {
                           var131 = var123;
                           var10001 = false;
                           break label802;
                        }

                        int var2 = 0;

                        while(true) {
                           if (var2 < var3) {
                              label775: {
                                 int var4 = var6[var2];
                                 if (var4 != 1) {
                                    if (var4 == 2) {
                                       try {
                                          this.stopTrackingTable(var1, var2);
                                       } catch (Throwable var121) {
                                          var131 = var121;
                                          var10001 = false;
                                          break label775;
                                       }
                                    }
                                 } else {
                                    try {
                                       this.startTrackingTable(var1, var2);
                                    } catch (Throwable var120) {
                                       var131 = var120;
                                       var10001 = false;
                                       break label775;
                                    }
                                 }

                                 ++var2;
                                 continue;
                              }
                           } else {
                              label777:
                              try {
                                 var1.setTransactionSuccessful();
                                 break;
                              } catch (Throwable var122) {
                                 var131 = var122;
                                 var10001 = false;
                                 break label777;
                              }
                           }

                           Throwable var129 = var131;

                           try {
                              var1.endTransaction();
                              throw var129;
                           } catch (Throwable var112) {
                              var131 = var112;
                              var10001 = false;
                              break label802;
                           }
                        }

                        try {
                           var1.endTransaction();
                           this.mObservedTableTracker.onSyncCompleted();
                        } catch (Throwable var119) {
                           var131 = var119;
                           var10001 = false;
                           break label802;
                        }

                        try {
                           var5.unlock();
                           continue;
                        } catch (IllegalStateException var117) {
                           var130 = var117;
                           var10001 = false;
                           break label795;
                        } catch (SQLiteException var118) {
                           var10000 = var118;
                           var10001 = false;
                           break label801;
                        }
                     }

                     Throwable var127 = var131;

                     try {
                        var5.unlock();
                        throw var127;
                     } catch (IllegalStateException var113) {
                        var130 = var113;
                        var10001 = false;
                        break label795;
                     } catch (SQLiteException var114) {
                        var10000 = var114;
                        var10001 = false;
                     }
                  }

                  var128 = var10000;
                  break label796;
               }

               var128 = var130;
            }

            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", (Throwable)var128);
            return;
         }
      }
   }

   static class ObservedTableTracker {
      static final int ADD = 1;
      static final int NO_OP = 0;
      static final int REMOVE = 2;
      boolean mNeedsSync;
      boolean mPendingSync;
      final long[] mTableObservers;
      final int[] mTriggerStateChanges;
      final boolean[] mTriggerStates;

      ObservedTableTracker(int var1) {
         long[] var2 = new long[var1];
         this.mTableObservers = var2;
         boolean[] var3 = new boolean[var1];
         this.mTriggerStates = var3;
         this.mTriggerStateChanges = new int[var1];
         Arrays.fill(var2, 0L);
         Arrays.fill(var3, false);
      }

      int[] getTablesToSync() {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label871: {
            label874: {
               try {
                  if (this.mNeedsSync && !this.mPendingSync) {
                     break label874;
                  }
               } catch (Throwable var96) {
                  var10000 = var96;
                  var10001 = false;
                  break label871;
               }

               try {
                  return null;
               } catch (Throwable var95) {
                  var10000 = var95;
                  var10001 = false;
                  break label871;
               }
            }

            int var3;
            try {
               var3 = this.mTableObservers.length;
            } catch (Throwable var94) {
               var10000 = var94;
               var10001 = false;
               break label871;
            }

            int var1 = 0;

            while(true) {
               byte var2 = 1;
               int[] var5;
               if (var1 >= var3) {
                  try {
                     this.mPendingSync = true;
                     this.mNeedsSync = false;
                     var5 = this.mTriggerStateChanges;
                     return var5;
                  } catch (Throwable var89) {
                     var10000 = var89;
                     var10001 = false;
                     break;
                  }
               }

               boolean var4;
               label848: {
                  label847: {
                     try {
                        if (this.mTableObservers[var1] > 0L) {
                           break label847;
                        }
                     } catch (Throwable var93) {
                        var10000 = var93;
                        var10001 = false;
                        break;
                     }

                     var4 = false;
                     break label848;
                  }

                  var4 = true;
               }

               boolean[] var6;
               try {
                  var6 = this.mTriggerStates;
               } catch (Throwable var92) {
                  var10000 = var92;
                  var10001 = false;
                  break;
               }

               if (var4 != var6[var1]) {
                  try {
                     var5 = this.mTriggerStateChanges;
                  } catch (Throwable var90) {
                     var10000 = var90;
                     var10001 = false;
                     break;
                  }

                  if (!var4) {
                     var2 = 2;
                  }

                  var5[var1] = var2;
               } else {
                  try {
                     this.mTriggerStateChanges[var1] = 0;
                  } catch (Throwable var91) {
                     var10000 = var91;
                     var10001 = false;
                     break;
                  }
               }

               var6[var1] = var4;
               ++var1;
            }
         }

         while(true) {
            Throwable var97 = var10000;

            try {
               throw var97;
            } catch (Throwable var88) {
               var10000 = var88;
               var10001 = false;
               continue;
            }
         }
      }

      boolean onAdded(int... var1) {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label318: {
            int var3;
            try {
               var3 = var1.length;
            } catch (Throwable var38) {
               var10000 = var38;
               var10001 = false;
               break label318;
            }

            int var2 = 0;

            boolean var5;
            for(var5 = false; var2 < var3; ++var2) {
               int var4 = var1[var2];

               long[] var8;
               try {
                  var8 = this.mTableObservers;
               } catch (Throwable var37) {
                  var10000 = var37;
                  var10001 = false;
                  break label318;
               }

               int var6 = var8[var4]++;
               if (var6 == 0L) {
                  try {
                     this.mNeedsSync = true;
                  } catch (Throwable var36) {
                     var10000 = var36;
                     var10001 = false;
                     break label318;
                  }

                  var5 = true;
               }
            }

            label297:
            try {
               return var5;
            } catch (Throwable var35) {
               var10000 = var35;
               var10001 = false;
               break label297;
            }
         }

         while(true) {
            Throwable var39 = var10000;

            try {
               throw var39;
            } catch (Throwable var34) {
               var10000 = var34;
               var10001 = false;
               continue;
            }
         }
      }

      boolean onRemoved(int... var1) {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label318: {
            int var3;
            try {
               var3 = var1.length;
            } catch (Throwable var38) {
               var10000 = var38;
               var10001 = false;
               break label318;
            }

            int var2 = 0;

            boolean var7;
            for(var7 = false; var2 < var3; ++var2) {
               int var4 = var1[var2];

               long[] var8;
               try {
                  var8 = this.mTableObservers;
               } catch (Throwable var37) {
                  var10000 = var37;
                  var10001 = false;
                  break label318;
               }

               int var5 = var8[var4]--;
               if (var5 == 1L) {
                  try {
                     this.mNeedsSync = true;
                  } catch (Throwable var36) {
                     var10000 = var36;
                     var10001 = false;
                     break label318;
                  }

                  var7 = true;
               }
            }

            label297:
            try {
               return var7;
            } catch (Throwable var35) {
               var10000 = var35;
               var10001 = false;
               break label297;
            }
         }

         while(true) {
            Throwable var39 = var10000;

            try {
               throw var39;
            } catch (Throwable var34) {
               var10000 = var34;
               var10001 = false;
               continue;
            }
         }
      }

      void onSyncCompleted() {
         // $FF: Couldn't be decompiled
      }

      void resetTriggerState() {
         // $FF: Couldn't be decompiled
      }
   }

   public abstract static class Observer {
      final String[] mTables;

      protected Observer(String var1, String... var2) {
         String[] var3 = (String[])Arrays.copyOf(var2, var2.length + 1);
         this.mTables = var3;
         var3[var2.length] = var1;
      }

      public Observer(String[] var1) {
         this.mTables = (String[])Arrays.copyOf(var1, var1.length);
      }

      boolean isRemote() {
         return false;
      }

      public abstract void onInvalidated(Set<String> var1);
   }

   static class ObserverWrapper {
      final Observer mObserver;
      private final Set<String> mSingleTableSet;
      final int[] mTableIds;
      private final String[] mTableNames;

      ObserverWrapper(Observer var1, int[] var2, String[] var3) {
         this.mObserver = var1;
         this.mTableIds = var2;
         this.mTableNames = var3;
         if (var2.length == 1) {
            HashSet var4 = new HashSet();
            var4.add(var3[0]);
            this.mSingleTableSet = Collections.unmodifiableSet(var4);
         } else {
            this.mSingleTableSet = null;
         }

      }

      void notifyByTableInvalidStatus(Set<Integer> var1) {
         int var3 = this.mTableIds.length;
         Object var4 = null;

         Object var5;
         for(int var2 = 0; var2 < var3; var4 = var5) {
            var5 = var4;
            if (var1.contains(this.mTableIds[var2])) {
               if (var3 == 1) {
                  var5 = this.mSingleTableSet;
               } else {
                  var5 = var4;
                  if (var4 == null) {
                     var5 = new HashSet(var3);
                  }

                  ((Set)var5).add(this.mTableNames[var2]);
               }
            }

            ++var2;
         }

         if (var4 != null) {
            this.mObserver.onInvalidated((Set)var4);
         }

      }

      void notifyByTableNames(String[] var1) {
         int var2 = this.mTableNames.length;
         Object var7 = null;
         int var3;
         Object var6;
         if (var2 == 1) {
            var3 = var1.length;
            var2 = 0;

            while(true) {
               var6 = var7;
               if (var2 >= var3) {
                  break;
               }

               if (var1[var2].equalsIgnoreCase(this.mTableNames[0])) {
                  var6 = this.mSingleTableSet;
                  break;
               }

               ++var2;
            }
         } else {
            HashSet var8 = new HashSet();
            int var4 = var1.length;

            for(var2 = 0; var2 < var4; ++var2) {
               String var10 = var1[var2];
               String[] var9 = this.mTableNames;
               int var5 = var9.length;

               for(var3 = 0; var3 < var5; ++var3) {
                  String var11 = var9[var3];
                  if (var11.equalsIgnoreCase(var10)) {
                     var8.add(var11);
                     break;
                  }
               }
            }

            var6 = var7;
            if (var8.size() > 0) {
               var6 = var8;
            }
         }

         if (var6 != null) {
            this.mObserver.onInvalidated((Set)var6);
         }

      }
   }

   static class WeakObserver extends Observer {
      final WeakReference<Observer> mDelegateRef;
      final InvalidationTracker mTracker;

      WeakObserver(InvalidationTracker var1, Observer var2) {
         super(var2.mTables);
         this.mTracker = var1;
         this.mDelegateRef = new WeakReference(var2);
      }

      public void onInvalidated(Set<String> var1) {
         Observer var2 = (Observer)this.mDelegateRef.get();
         if (var2 == null) {
            this.mTracker.removeObserver(this);
         } else {
            var2.onInvalidated(var1);
         }

      }
   }
}
