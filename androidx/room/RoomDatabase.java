package androidx.room;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import android.os.Build.VERSION;
import android.util.Log;
import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.SneakyThrow;
import androidx.sqlite.db.SimpleSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteCompat;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteStatement;
import androidx.sqlite.db.framework.FrameworkSQLiteOpenHelperFactory;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public abstract class RoomDatabase {
   private static final String DB_IMPL_SUFFIX = "_Impl";
   public static final int MAX_BIND_PARAMETER_CNT = 999;
   private boolean mAllowMainThreadQueries;
   private AutoCloser mAutoCloser;
   protected Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> mAutoMigrationSpecs = new HashMap();
   private final Map<String, Object> mBackingFieldMap = Collections.synchronizedMap(new HashMap());
   @Deprecated
   protected List<Callback> mCallbacks;
   private final ReentrantReadWriteLock mCloseLock = new ReentrantReadWriteLock();
   @Deprecated
   protected volatile SupportSQLiteDatabase mDatabase;
   private final InvalidationTracker mInvalidationTracker = this.createInvalidationTracker();
   private SupportSQLiteOpenHelper mOpenHelper;
   private Executor mQueryExecutor;
   private final ThreadLocal<Integer> mSuspendingTransactionId = new ThreadLocal();
   private Executor mTransactionExecutor;
   private final Map<Class<?>, Object> mTypeConverters = new HashMap();
   boolean mWriteAheadLoggingEnabled;

   private void internalBeginTransaction() {
      this.assertNotMainThread();
      SupportSQLiteDatabase var1 = this.mOpenHelper.getWritableDatabase();
      this.mInvalidationTracker.syncTriggers(var1);
      if (VERSION.SDK_INT >= 16 && var1.isWriteAheadLoggingEnabled()) {
         var1.beginTransactionNonExclusive();
      } else {
         var1.beginTransaction();
      }

   }

   private void internalEndTransaction() {
      this.mOpenHelper.getWritableDatabase().endTransaction();
      if (!this.inTransaction()) {
         this.mInvalidationTracker.refreshVersionsAsync();
      }

   }

   private static boolean isMainThread() {
      boolean var0;
      if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   private <T> T unwrapOpenHelper(Class<T> var1, SupportSQLiteOpenHelper var2) {
      if (var1.isInstance(var2)) {
         return var2;
      } else {
         return var2 instanceof DelegatingOpenHelper ? this.unwrapOpenHelper(var1, ((DelegatingOpenHelper)var2).getDelegate()) : null;
      }
   }

   public void assertNotMainThread() {
      if (!this.mAllowMainThreadQueries) {
         if (isMainThread()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
         }
      }
   }

   public void assertNotSuspendingTransaction() {
      if (!this.inTransaction() && this.mSuspendingTransactionId.get() != null) {
         throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
      }
   }

   @Deprecated
   public void beginTransaction() {
      this.assertNotMainThread();
      AutoCloser var1 = this.mAutoCloser;
      if (var1 == null) {
         this.internalBeginTransaction();
      } else {
         var1.executeRefCountingFunction(new RoomDatabase$$ExternalSyntheticLambda0(this));
      }

   }

   public abstract void clearAllTables();

   public void close() {
      if (this.isOpen()) {
         ReentrantReadWriteLock.WriteLock var2 = this.mCloseLock.writeLock();
         var2.lock();

         try {
            this.mInvalidationTracker.stopMultiInstanceInvalidation();
            this.mOpenHelper.close();
         } finally {
            var2.unlock();
         }
      }

   }

   public SupportSQLiteStatement compileStatement(String var1) {
      this.assertNotMainThread();
      this.assertNotSuspendingTransaction();
      return this.mOpenHelper.getWritableDatabase().compileStatement(var1);
   }

   protected abstract InvalidationTracker createInvalidationTracker();

   protected abstract SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration var1);

   @Deprecated
   public void endTransaction() {
      AutoCloser var1 = this.mAutoCloser;
      if (var1 == null) {
         this.internalEndTransaction();
      } else {
         var1.executeRefCountingFunction(new RoomDatabase$$ExternalSyntheticLambda1(this));
      }

   }

   public List<Migration> getAutoMigrations(Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> var1) {
      return Collections.emptyList();
   }

   Map<String, Object> getBackingFieldMap() {
      return this.mBackingFieldMap;
   }

   Lock getCloseLock() {
      return this.mCloseLock.readLock();
   }

   public InvalidationTracker getInvalidationTracker() {
      return this.mInvalidationTracker;
   }

   public SupportSQLiteOpenHelper getOpenHelper() {
      return this.mOpenHelper;
   }

   public Executor getQueryExecutor() {
      return this.mQueryExecutor;
   }

   public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
      return Collections.emptySet();
   }

   protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
      return Collections.emptyMap();
   }

   ThreadLocal<Integer> getSuspendingTransactionId() {
      return this.mSuspendingTransactionId;
   }

   public Executor getTransactionExecutor() {
      return this.mTransactionExecutor;
   }

   public <T> T getTypeConverter(Class<T> var1) {
      return this.mTypeConverters.get(var1);
   }

   public boolean inTransaction() {
      return this.mOpenHelper.getWritableDatabase().inTransaction();
   }

   public void init(DatabaseConfiguration var1) {
      this.mOpenHelper = this.createOpenHelper(var1);
      Set var9 = this.getRequiredAutoMigrationSpecs();
      BitSet var8 = new BitSet();
      Iterator var10 = var9.iterator();

      while(true) {
         boolean var5 = var10.hasNext();
         byte var4 = -1;
         int var2;
         StringBuilder var13;
         Class var17;
         if (!var5) {
            for(var2 = var1.autoMigrationSpecs.size() - 1; var2 >= 0; --var2) {
               if (!var8.get(var2)) {
                  throw new IllegalArgumentException("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
               }
            }

            Iterator var14 = this.getAutoMigrations(this.mAutoMigrationSpecs).iterator();

            while(true) {
               boolean var7 = var14.hasNext();
               var5 = false;
               boolean var6 = false;
               if (!var7) {
                  SQLiteCopyOpenHelper var15 = (SQLiteCopyOpenHelper)this.unwrapOpenHelper(SQLiteCopyOpenHelper.class, this.mOpenHelper);
                  if (var15 != null) {
                     var15.setDatabaseConfiguration(var1);
                  }

                  AutoClosingRoomOpenHelper var16 = (AutoClosingRoomOpenHelper)this.unwrapOpenHelper(AutoClosingRoomOpenHelper.class, this.mOpenHelper);
                  if (var16 != null) {
                     AutoCloser var18 = var16.getAutoCloser();
                     this.mAutoCloser = var18;
                     this.mInvalidationTracker.setAutoCloser(var18);
                  }

                  if (VERSION.SDK_INT >= 16) {
                     var5 = var6;
                     if (var1.journalMode == RoomDatabase.JournalMode.WRITE_AHEAD_LOGGING) {
                        var5 = true;
                     }

                     this.mOpenHelper.setWriteAheadLoggingEnabled(var5);
                  }

                  this.mCallbacks = var1.callbacks;
                  this.mQueryExecutor = var1.queryExecutor;
                  this.mTransactionExecutor = new TransactionExecutor(var1.transactionExecutor);
                  this.mAllowMainThreadQueries = var1.allowMainThreadQueries;
                  this.mWriteAheadLoggingEnabled = var5;
                  if (var1.multiInstanceInvalidationServiceIntent != null) {
                     this.mInvalidationTracker.startMultiInstanceInvalidation(var1.context, var1.name, var1.multiInstanceInvalidationServiceIntent);
                  }

                  Map var20 = this.getRequiredTypeConverters();
                  var8 = new BitSet();
                  Iterator var11 = var20.entrySet().iterator();

                  while(var11.hasNext()) {
                     Map.Entry var22 = (Map.Entry)var11.next();
                     var17 = (Class)var22.getKey();
                     Iterator var12 = ((List)var22.getValue()).iterator();

                     while(var12.hasNext()) {
                        Class var23 = (Class)var12.next();
                        var2 = var1.typeConverters.size() - 1;

                        while(true) {
                           if (var2 < 0) {
                              var2 = -1;
                              break;
                           }

                           if (var23.isAssignableFrom(var1.typeConverters.get(var2).getClass())) {
                              var8.set(var2);
                              break;
                           }

                           --var2;
                        }

                        if (var2 < 0) {
                           var13 = new StringBuilder();
                           var13.append("A required type converter (");
                           var13.append(var23);
                           var13.append(") for ");
                           var13.append(var17.getCanonicalName());
                           var13.append(" is missing in the database configuration.");
                           throw new IllegalArgumentException(var13.toString());
                        }

                        this.mTypeConverters.put(var23, var1.typeConverters.get(var2));
                     }
                  }

                  for(var2 = var1.typeConverters.size() - 1; var2 >= 0; --var2) {
                     if (!var8.get(var2)) {
                        Object var21 = var1.typeConverters.get(var2);
                        var13 = new StringBuilder();
                        var13.append("Unexpected type converter ");
                        var13.append(var21);
                        var13.append(". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
                        throw new IllegalArgumentException(var13.toString());
                     }
                  }

                  return;
               }

               Migration var19 = (Migration)var14.next();
               if (!var1.migrationContainer.getMigrations().containsKey(var19.startVersion)) {
                  var1.migrationContainer.addMigrations(var19);
               }
            }
         }

         var17 = (Class)var10.next();
         var2 = var1.autoMigrationSpecs.size() - 1;

         int var3;
         while(true) {
            var3 = var4;
            if (var2 < 0) {
               break;
            }

            if (var17.isAssignableFrom(var1.autoMigrationSpecs.get(var2).getClass())) {
               var8.set(var2);
               var3 = var2;
               break;
            }

            --var2;
         }

         if (var3 < 0) {
            var13 = new StringBuilder();
            var13.append("A required auto migration spec (");
            var13.append(var17.getCanonicalName());
            var13.append(") is missing in the database configuration.");
            throw new IllegalArgumentException(var13.toString());
         }

         this.mAutoMigrationSpecs.put(var17, (AutoMigrationSpec)var1.autoMigrationSpecs.get(var3));
      }
   }

   protected void internalInitInvalidationTracker(SupportSQLiteDatabase var1) {
      this.mInvalidationTracker.internalInit(var1);
   }

   public boolean isOpen() {
      AutoCloser var2 = this.mAutoCloser;
      if (var2 != null) {
         return var2.isActive();
      } else {
         SupportSQLiteDatabase var3 = this.mDatabase;
         boolean var1;
         if (var3 != null && var3.isOpen()) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }
   }

   // $FF: synthetic method
   public Object lambda$beginTransaction$0$androidx_room_RoomDatabase/* $FF was: lambda$beginTransaction$0$androidx-room-RoomDatabase*/(SupportSQLiteDatabase var1) {
      this.internalBeginTransaction();
      return null;
   }

   // $FF: synthetic method
   public Object lambda$endTransaction$1$androidx_room_RoomDatabase/* $FF was: lambda$endTransaction$1$androidx-room-RoomDatabase*/(SupportSQLiteDatabase var1) {
      this.internalEndTransaction();
      return null;
   }

   public Cursor query(SupportSQLiteQuery var1) {
      return this.query((SupportSQLiteQuery)var1, (CancellationSignal)null);
   }

   public Cursor query(SupportSQLiteQuery var1, CancellationSignal var2) {
      this.assertNotMainThread();
      this.assertNotSuspendingTransaction();
      return var2 != null && VERSION.SDK_INT >= 16 ? this.mOpenHelper.getWritableDatabase().query(var1, var2) : this.mOpenHelper.getWritableDatabase().query(var1);
   }

   public Cursor query(String var1, Object[] var2) {
      return this.mOpenHelper.getWritableDatabase().query((SupportSQLiteQuery)(new SimpleSQLiteQuery(var1, var2)));
   }

   public <V> V runInTransaction(Callable<V> var1) {
      this.beginTransaction();

      try {
         Object var8 = var1.call();
         this.setTransactionSuccessful();
         return var8;
      } catch (RuntimeException var5) {
         throw var5;
      } catch (Exception var6) {
         SneakyThrow.reThrow(var6);
      } finally {
         this.endTransaction();
      }

      return null;
   }

   public void runInTransaction(Runnable var1) {
      this.beginTransaction();

      try {
         var1.run();
         this.setTransactionSuccessful();
      } finally {
         this.endTransaction();
      }

   }

   @Deprecated
   public void setTransactionSuccessful() {
      this.mOpenHelper.getWritableDatabase().setTransactionSuccessful();
   }

   public static class Builder<T extends RoomDatabase> {
      private boolean mAllowDestructiveMigrationOnDowngrade;
      private boolean mAllowMainThreadQueries;
      private TimeUnit mAutoCloseTimeUnit;
      private long mAutoCloseTimeout = -1L;
      private List<AutoMigrationSpec> mAutoMigrationSpecs;
      private ArrayList<Callback> mCallbacks;
      private final Context mContext;
      private String mCopyFromAssetPath;
      private File mCopyFromFile;
      private Callable<InputStream> mCopyFromInputStream;
      private final Class<T> mDatabaseClass;
      private SupportSQLiteOpenHelper.Factory mFactory;
      private JournalMode mJournalMode;
      private final MigrationContainer mMigrationContainer;
      private Set<Integer> mMigrationStartAndEndVersions;
      private Set<Integer> mMigrationsNotRequiredFrom;
      private Intent mMultiInstanceInvalidationIntent;
      private final String mName;
      private PrepackagedDatabaseCallback mPrepackagedDatabaseCallback;
      private QueryCallback mQueryCallback;
      private Executor mQueryCallbackExecutor;
      private Executor mQueryExecutor;
      private boolean mRequireMigration;
      private Executor mTransactionExecutor;
      private List<Object> mTypeConverters;

      Builder(Context var1, Class<T> var2, String var3) {
         this.mContext = var1;
         this.mDatabaseClass = var2;
         this.mName = var3;
         this.mJournalMode = RoomDatabase.JournalMode.AUTOMATIC;
         this.mRequireMigration = true;
         this.mMigrationContainer = new MigrationContainer();
      }

      public Builder<T> addAutoMigrationSpec(AutoMigrationSpec var1) {
         if (this.mAutoMigrationSpecs == null) {
            this.mAutoMigrationSpecs = new ArrayList();
         }

         this.mAutoMigrationSpecs.add(var1);
         return this;
      }

      public Builder<T> addCallback(Callback var1) {
         if (this.mCallbacks == null) {
            this.mCallbacks = new ArrayList();
         }

         this.mCallbacks.add(var1);
         return this;
      }

      public Builder<T> addMigrations(Migration... var1) {
         if (this.mMigrationStartAndEndVersions == null) {
            this.mMigrationStartAndEndVersions = new HashSet();
         }

         int var3 = var1.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            Migration var4 = var1[var2];
            this.mMigrationStartAndEndVersions.add(var4.startVersion);
            this.mMigrationStartAndEndVersions.add(var4.endVersion);
         }

         this.mMigrationContainer.addMigrations(var1);
         return this;
      }

      public Builder<T> addTypeConverter(Object var1) {
         if (this.mTypeConverters == null) {
            this.mTypeConverters = new ArrayList();
         }

         this.mTypeConverters.add(var1);
         return this;
      }

      public Builder<T> allowMainThreadQueries() {
         this.mAllowMainThreadQueries = true;
         return this;
      }

      public T build() {
         if (this.mContext != null) {
            if (this.mDatabaseClass == null) {
               throw new IllegalArgumentException("Must provide an abstract class that extends RoomDatabase");
            } else {
               Executor var6 = this.mQueryExecutor;
               if (var6 == null && this.mTransactionExecutor == null) {
                  var6 = ArchTaskExecutor.getIOThreadExecutor();
                  this.mTransactionExecutor = var6;
                  this.mQueryExecutor = var6;
               } else if (var6 != null && this.mTransactionExecutor == null) {
                  this.mTransactionExecutor = var6;
               } else if (var6 == null) {
                  var6 = this.mTransactionExecutor;
                  if (var6 != null) {
                     this.mQueryExecutor = var6;
                  }
               }

               Set var10 = this.mMigrationStartAndEndVersions;
               if (var10 != null && this.mMigrationsNotRequiredFrom != null) {
                  Iterator var7 = var10.iterator();

                  while(var7.hasNext()) {
                     Integer var11 = (Integer)var7.next();
                     if (this.mMigrationsNotRequiredFrom.contains(var11)) {
                        StringBuilder var12 = new StringBuilder();
                        var12.append("Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: ");
                        var12.append(var11);
                        throw new IllegalArgumentException(var12.toString());
                     }
                  }
               }

               SupportSQLiteOpenHelper.Factory var13 = this.mFactory;
               Object var14 = var13;
               if (var13 == null) {
                  var14 = new FrameworkSQLiteOpenHelperFactory();
               }

               long var4 = this.mAutoCloseTimeout;
               Object var15 = var14;
               if (var4 > 0L) {
                  if (this.mName == null) {
                     throw new IllegalArgumentException("Cannot create auto-closing database for an in-memory database.");
                  }

                  var15 = new AutoClosingRoomOpenHelperFactory((SupportSQLiteOpenHelper.Factory)var14, new AutoCloser(var4, this.mAutoCloseTimeUnit, this.mTransactionExecutor));
               }

               label101: {
                  String var8 = this.mCopyFromAssetPath;
                  if (var8 == null && this.mCopyFromFile == null) {
                     var14 = var15;
                     if (this.mCopyFromInputStream == null) {
                        break label101;
                     }
                  }

                  if (this.mName == null) {
                     throw new IllegalArgumentException("Cannot create from asset or file for an in-memory database.");
                  }

                  byte var3 = 0;
                  byte var1;
                  if (var8 == null) {
                     var1 = 0;
                  } else {
                     var1 = 1;
                  }

                  File var9 = this.mCopyFromFile;
                  byte var2;
                  if (var9 == null) {
                     var2 = 0;
                  } else {
                     var2 = 1;
                  }

                  Callable var16 = this.mCopyFromInputStream;
                  if (var16 != null) {
                     var3 = 1;
                  }

                  if (var1 + var2 + var3 != 1) {
                     throw new IllegalArgumentException("More than one of createFromAsset(), createFromInputStream(), and createFromFile() were called on this Builder, but the database can only be created using one of the three configurations.");
                  }

                  var14 = new SQLiteCopyOpenHelperFactory(var8, var9, var16, (SupportSQLiteOpenHelper.Factory)var15);
               }

               QueryCallback var17 = this.mQueryCallback;
               if (var17 != null) {
                  var15 = new QueryInterceptorOpenHelperFactory((SupportSQLiteOpenHelper.Factory)var14, var17, this.mQueryCallbackExecutor);
               } else {
                  var15 = var14;
               }

               Context var18 = this.mContext;
               DatabaseConfiguration var19 = new DatabaseConfiguration(var18, this.mName, (SupportSQLiteOpenHelper.Factory)var15, this.mMigrationContainer, this.mCallbacks, this.mAllowMainThreadQueries, this.mJournalMode.resolve(var18), this.mQueryExecutor, this.mTransactionExecutor, this.mMultiInstanceInvalidationIntent, this.mRequireMigration, this.mAllowDestructiveMigrationOnDowngrade, this.mMigrationsNotRequiredFrom, this.mCopyFromAssetPath, this.mCopyFromFile, this.mCopyFromInputStream, this.mPrepackagedDatabaseCallback, this.mTypeConverters, this.mAutoMigrationSpecs);
               RoomDatabase var20 = (RoomDatabase)Room.getGeneratedImplementation(this.mDatabaseClass, "_Impl");
               var20.init(var19);
               return var20;
            }
         } else {
            throw new IllegalArgumentException("Cannot provide null context for the database.");
         }
      }

      public Builder<T> createFromAsset(String var1) {
         this.mCopyFromAssetPath = var1;
         return this;
      }

      public Builder<T> createFromAsset(String var1, PrepackagedDatabaseCallback var2) {
         this.mPrepackagedDatabaseCallback = var2;
         this.mCopyFromAssetPath = var1;
         return this;
      }

      public Builder<T> createFromFile(File var1) {
         this.mCopyFromFile = var1;
         return this;
      }

      public Builder<T> createFromFile(File var1, PrepackagedDatabaseCallback var2) {
         this.mPrepackagedDatabaseCallback = var2;
         this.mCopyFromFile = var1;
         return this;
      }

      public Builder<T> createFromInputStream(Callable<InputStream> var1) {
         this.mCopyFromInputStream = var1;
         return this;
      }

      public Builder<T> createFromInputStream(Callable<InputStream> var1, PrepackagedDatabaseCallback var2) {
         this.mPrepackagedDatabaseCallback = var2;
         this.mCopyFromInputStream = var1;
         return this;
      }

      public Builder<T> enableMultiInstanceInvalidation() {
         Intent var1;
         if (this.mName != null) {
            var1 = new Intent(this.mContext, MultiInstanceInvalidationService.class);
         } else {
            var1 = null;
         }

         this.mMultiInstanceInvalidationIntent = var1;
         return this;
      }

      public Builder<T> fallbackToDestructiveMigration() {
         this.mRequireMigration = false;
         this.mAllowDestructiveMigrationOnDowngrade = true;
         return this;
      }

      public Builder<T> fallbackToDestructiveMigrationFrom(int... var1) {
         if (this.mMigrationsNotRequiredFrom == null) {
            this.mMigrationsNotRequiredFrom = new HashSet(var1.length);
         }

         int var3 = var1.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            int var4 = var1[var2];
            this.mMigrationsNotRequiredFrom.add(var4);
         }

         return this;
      }

      public Builder<T> fallbackToDestructiveMigrationOnDowngrade() {
         this.mRequireMigration = true;
         this.mAllowDestructiveMigrationOnDowngrade = true;
         return this;
      }

      public Builder<T> openHelperFactory(SupportSQLiteOpenHelper.Factory var1) {
         this.mFactory = var1;
         return this;
      }

      public Builder<T> setAutoCloseTimeout(long var1, TimeUnit var3) {
         if (var1 >= 0L) {
            this.mAutoCloseTimeout = var1;
            this.mAutoCloseTimeUnit = var3;
            return this;
         } else {
            throw new IllegalArgumentException("autoCloseTimeout must be >= 0");
         }
      }

      public Builder<T> setJournalMode(JournalMode var1) {
         this.mJournalMode = var1;
         return this;
      }

      public Builder<T> setMultiInstanceInvalidationServiceIntent(Intent var1) {
         if (this.mName == null) {
            var1 = null;
         }

         this.mMultiInstanceInvalidationIntent = var1;
         return this;
      }

      public Builder<T> setQueryCallback(QueryCallback var1, Executor var2) {
         this.mQueryCallback = var1;
         this.mQueryCallbackExecutor = var2;
         return this;
      }

      public Builder<T> setQueryExecutor(Executor var1) {
         this.mQueryExecutor = var1;
         return this;
      }

      public Builder<T> setTransactionExecutor(Executor var1) {
         this.mTransactionExecutor = var1;
         return this;
      }
   }

   public abstract static class Callback {
      public void onCreate(SupportSQLiteDatabase var1) {
      }

      public void onDestructiveMigration(SupportSQLiteDatabase var1) {
      }

      public void onOpen(SupportSQLiteDatabase var1) {
      }
   }

   public static enum JournalMode {
      private static final JournalMode[] $VALUES;
      AUTOMATIC,
      TRUNCATE,
      WRITE_AHEAD_LOGGING;

      static {
         JournalMode var1 = new JournalMode("AUTOMATIC", 0);
         AUTOMATIC = var1;
         JournalMode var2 = new JournalMode("TRUNCATE", 1);
         TRUNCATE = var2;
         JournalMode var0 = new JournalMode("WRITE_AHEAD_LOGGING", 2);
         WRITE_AHEAD_LOGGING = var0;
         $VALUES = new JournalMode[]{var1, var2, var0};
      }

      private static boolean isLowRamDevice(ActivityManager var0) {
         return VERSION.SDK_INT >= 19 ? SupportSQLiteCompat.Api19Impl.isLowRamDevice(var0) : false;
      }

      JournalMode resolve(Context var1) {
         if (this != AUTOMATIC) {
            return this;
         } else {
            if (VERSION.SDK_INT >= 16) {
               ActivityManager var2 = (ActivityManager)var1.getSystemService("activity");
               if (var2 != null && !isLowRamDevice(var2)) {
                  return WRITE_AHEAD_LOGGING;
               }
            }

            return TRUNCATE;
         }
      }
   }

   public static class MigrationContainer {
      private HashMap<Integer, TreeMap<Integer, Migration>> mMigrations = new HashMap();

      private void addMigration(Migration var1) {
         int var2 = var1.startVersion;
         int var3 = var1.endVersion;
         TreeMap var5 = (TreeMap)this.mMigrations.get(var2);
         TreeMap var4 = var5;
         if (var5 == null) {
            var4 = new TreeMap();
            this.mMigrations.put(var2, var4);
         }

         Migration var7 = (Migration)var4.get(var3);
         if (var7 != null) {
            StringBuilder var6 = new StringBuilder();
            var6.append("Overriding migration ");
            var6.append(var7);
            var6.append(" with ");
            var6.append(var1);
            Log.w("ROOM", var6.toString());
         }

         var4.put(var3, var1);
      }

      private List<Migration> findUpMigrationPath(List<Migration> var1, boolean var2, int var3, int var4) {
         boolean var5;
         label58:
         do {
            label56: {
               if (var2) {
                  if (var3 < var4) {
                     break label56;
                  }
               } else if (var3 > var4) {
                  break label56;
               }

               return var1;
            }

            TreeMap var11 = (TreeMap)this.mMigrations.get(var3);
            if (var11 == null) {
               return null;
            }

            Object var10;
            if (var2) {
               var10 = var11.descendingKeySet();
            } else {
               var10 = var11.keySet();
            }

            Iterator var12 = ((Set)var10).iterator();

            boolean var6;
            int var7;
            do {
               boolean var9 = var12.hasNext();
               var6 = true;
               boolean var8 = false;
               if (!var9) {
                  var5 = false;
                  continue label58;
               }

               var7 = (Integer)var12.next();
               if (var2) {
                  var5 = var8;
                  if (var7 > var4) {
                     continue;
                  }

                  var5 = var8;
                  if (var7 <= var3) {
                     continue;
                  }
               } else {
                  var5 = var8;
                  if (var7 < var4) {
                     continue;
                  }

                  var5 = var8;
                  if (var7 >= var3) {
                     continue;
                  }
               }

               var5 = true;
            } while(!var5);

            var1.add((Migration)var11.get(var7));
            var3 = var7;
            var5 = var6;
         } while(var5);

         return null;
      }

      public void addMigrations(List<Migration> var1) {
         Iterator var2 = var1.iterator();

         while(var2.hasNext()) {
            this.addMigration((Migration)var2.next());
         }

      }

      public void addMigrations(Migration... var1) {
         int var3 = var1.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            this.addMigration(var1[var2]);
         }

      }

      public List<Migration> findMigrationPath(int var1, int var2) {
         if (var1 == var2) {
            return Collections.emptyList();
         } else {
            boolean var3;
            if (var2 > var1) {
               var3 = true;
            } else {
               var3 = false;
            }

            return this.findUpMigrationPath(new ArrayList(), var3, var1, var2);
         }
      }

      public Map<Integer, Map<Integer, Migration>> getMigrations() {
         return Collections.unmodifiableMap(this.mMigrations);
      }
   }

   public abstract static class PrepackagedDatabaseCallback {
      public void onOpenPrepackagedDatabase(SupportSQLiteDatabase var1) {
      }
   }

   public interface QueryCallback {
      void onQuery(String var1, List<Object> var2);
   }
}
