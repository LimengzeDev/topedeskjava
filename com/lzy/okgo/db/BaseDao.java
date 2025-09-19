package com.lzy.okgo.db;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Pair;
import com.lzy.okgo.utils.OkLogger;
import java.util.List;
import java.util.concurrent.locks.Lock;

public abstract class BaseDao<T> {
   protected static String TAG;
   protected SQLiteDatabase database;
   protected SQLiteOpenHelper helper;
   protected Lock lock;

   public BaseDao(SQLiteOpenHelper var1) {
      TAG = this.getClass().getSimpleName();
      this.lock = DBHelper.lock;
      this.helper = var1;
      this.database = this.openWriter();
   }

   protected final void closeDatabase(SQLiteDatabase var1, Cursor var2) {
      if (var2 != null && !var2.isClosed()) {
         var2.close();
      }

      if (var1 != null && var1.isOpen()) {
         var1.close();
      }

   }

   public long delete(SQLiteDatabase var1, String var2, String[] var3) {
      return (long)var1.delete(this.getTableName(), var2, var3);
   }

   public boolean delete(String var1, String[] var2) {
      long var3 = System.currentTimeMillis();
      this.lock.lock();

      try {
         this.database.beginTransaction();
         this.database.delete(this.getTableName(), var1, var2);
         this.database.setTransactionSuccessful();
         return true;
      } catch (Exception var8) {
         OkLogger.printStackTrace(var8);
      } finally {
         this.database.endTransaction();
         this.lock.unlock();
         var1 = TAG;
         StringBuilder var10 = new StringBuilder();
         var10.append(System.currentTimeMillis() - var3);
         var10.append(" delete");
         OkLogger.v(var1, var10.toString());
      }

      return false;
   }

   public long deleteAll(SQLiteDatabase var1) {
      return this.delete(var1, (String)null, (String[])null);
   }

   public boolean deleteAll() {
      return this.delete((String)null, (String[])null);
   }

   public boolean deleteList(List<Pair<String, String[]>> param1) {
      // $FF: Couldn't be decompiled
   }

   public abstract ContentValues getContentValues(T var1);

   public abstract String getTableName();

   public long insert(SQLiteDatabase var1, T var2) {
      return var1.insert(this.getTableName(), (String)null, this.getContentValues(var2));
   }

   public boolean insert(SQLiteDatabase param1, List<T> param2) {
      // $FF: Couldn't be decompiled
   }

   public boolean insert(T var1) {
      if (var1 == null) {
         return false;
      } else {
         long var2 = System.currentTimeMillis();
         this.lock.lock();
         boolean var8 = false;

         String var4;
         StringBuilder var11;
         label46: {
            try {
               var8 = true;
               this.database.beginTransaction();
               this.database.insert(this.getTableName(), (String)null, this.getContentValues(var1));
               this.database.setTransactionSuccessful();
               var8 = false;
               break label46;
            } catch (Exception var9) {
               OkLogger.printStackTrace(var9);
               var8 = false;
            } finally {
               if (var8) {
                  this.database.endTransaction();
                  this.lock.unlock();
                  String var5 = TAG;
                  var11 = new StringBuilder();
                  var11.append(System.currentTimeMillis() - var2);
                  var11.append(" insertT");
                  OkLogger.v(var5, var11.toString());
               }
            }

            this.database.endTransaction();
            this.lock.unlock();
            var4 = TAG;
            var11 = new StringBuilder();
            var11.append(System.currentTimeMillis() - var2);
            var11.append(" insertT");
            OkLogger.v(var4, var11.toString());
            return false;
         }

         this.database.endTransaction();
         this.lock.unlock();
         var4 = TAG;
         var11 = new StringBuilder();
         var11.append(System.currentTimeMillis() - var2);
         var11.append(" insertT");
         OkLogger.v(var4, var11.toString());
         return true;
      }
   }

   public boolean insert(List<T> param1) {
      // $FF: Couldn't be decompiled
   }

   public SQLiteDatabase openReader() {
      return this.helper.getReadableDatabase();
   }

   public SQLiteDatabase openWriter() {
      return this.helper.getWritableDatabase();
   }

   public abstract T parseCursorToBean(Cursor var1);

   public List<T> query(SQLiteDatabase var1, String var2, String[] var3) {
      return this.query(var1, (String[])null, var2, var3, (String)null, (String)null, (String)null, (String)null);
   }

   public List<T> query(SQLiteDatabase param1, String[] param2, String param3, String[] param4, String param5, String param6, String param7, String param8) {
      // $FF: Couldn't be decompiled
   }

   public List<T> query(String var1, String[] var2) {
      return this.query((String[])null, var1, var2, (String)null, (String)null, (String)null, (String)null);
   }

   public List<T> query(String[] param1, String param2, String[] param3, String param4, String param5, String param6, String param7) {
      // $FF: Couldn't be decompiled
   }

   public List<T> queryAll() {
      return this.query((String)null, (String[])null);
   }

   public List<T> queryAll(SQLiteDatabase var1) {
      return this.query(var1, (String)null, (String[])null);
   }

   public T queryOne(SQLiteDatabase var1, String var2, String[] var3) {
      List var4 = this.query(var1, (String[])null, var2, var3, (String)null, (String)null, (String)null, "1");
      return var4.size() > 0 ? var4.get(0) : null;
   }

   public T queryOne(String var1, String[] var2) {
      long var3 = System.currentTimeMillis();
      List var6 = this.query((String[])null, var1, var2, (String)null, (String)null, (String)null, "1");
      String var8 = TAG;
      StringBuilder var5 = new StringBuilder();
      var5.append(System.currentTimeMillis() - var3);
      var5.append(" queryOne");
      OkLogger.v(var8, var5.toString());
      Object var7;
      if (var6.size() > 0) {
         var7 = var6.get(0);
      } else {
         var7 = null;
      }

      return var7;
   }

   public long replace(SQLiteDatabase var1, ContentValues var2) {
      return var1.replace(this.getTableName(), (String)null, var2);
   }

   public long replace(SQLiteDatabase var1, T var2) {
      return var1.replace(this.getTableName(), (String)null, this.getContentValues(var2));
   }

   public boolean replace(ContentValues var1) {
      long var2 = System.currentTimeMillis();
      this.lock.lock();
      boolean var8 = false;

      String var4;
      StringBuilder var11;
      label40: {
         try {
            var8 = true;
            this.database.beginTransaction();
            this.database.replace(this.getTableName(), (String)null, var1);
            this.database.setTransactionSuccessful();
            var8 = false;
            break label40;
         } catch (Exception var9) {
            OkLogger.printStackTrace(var9);
            var8 = false;
         } finally {
            if (var8) {
               this.database.endTransaction();
               this.lock.unlock();
               var4 = TAG;
               var11 = new StringBuilder();
               var11.append(System.currentTimeMillis() - var2);
               var11.append(" replaceContentValues");
               OkLogger.v(var4, var11.toString());
            }
         }

         this.database.endTransaction();
         this.lock.unlock();
         String var12 = TAG;
         StringBuilder var13 = new StringBuilder();
         var13.append(System.currentTimeMillis() - var2);
         var13.append(" replaceContentValues");
         OkLogger.v(var12, var13.toString());
         return false;
      }

      this.database.endTransaction();
      this.lock.unlock();
      var4 = TAG;
      var11 = new StringBuilder();
      var11.append(System.currentTimeMillis() - var2);
      var11.append(" replaceContentValues");
      OkLogger.v(var4, var11.toString());
      return true;
   }

   public boolean replace(SQLiteDatabase param1, List<T> param2) {
      // $FF: Couldn't be decompiled
   }

   public boolean replace(T var1) {
      if (var1 == null) {
         return false;
      } else {
         long var2 = System.currentTimeMillis();
         this.lock.lock();

         try {
            this.database.beginTransaction();
            this.database.replace(this.getTableName(), (String)null, this.getContentValues(var1));
            this.database.setTransactionSuccessful();
            return true;
         } catch (Exception var8) {
            OkLogger.printStackTrace(var8);
         } finally {
            this.database.endTransaction();
            this.lock.unlock();
            String var10 = TAG;
            StringBuilder var4 = new StringBuilder();
            var4.append(System.currentTimeMillis() - var2);
            var4.append(" replaceT");
            OkLogger.v(var10, var4.toString());
         }

         return false;
      }
   }

   public boolean replace(List<T> param1) {
      // $FF: Couldn't be decompiled
   }

   public void startTransaction(Action var1) {
      this.lock.lock();

      try {
         this.database.beginTransaction();
         var1.call(this.database);
         this.database.setTransactionSuccessful();
      } catch (Exception var4) {
         OkLogger.printStackTrace(var4);
      } finally {
         this.database.endTransaction();
         this.lock.unlock();
      }

   }

   public abstract void unInit();

   public long update(SQLiteDatabase var1, ContentValues var2, String var3, String[] var4) {
      return (long)var1.update(this.getTableName(), var2, var3, var4);
   }

   public long update(SQLiteDatabase var1, T var2, String var3, String[] var4) {
      return (long)var1.update(this.getTableName(), this.getContentValues(var2), var3, var4);
   }

   public boolean update(ContentValues var1, String var2, String[] var3) {
      long var4 = System.currentTimeMillis();
      this.lock.lock();
      boolean var8 = false;

      StringBuilder var11;
      label40: {
         try {
            var8 = true;
            this.database.beginTransaction();
            this.database.update(this.getTableName(), var1, var2, var3);
            this.database.setTransactionSuccessful();
            var8 = false;
            break label40;
         } catch (Exception var9) {
            OkLogger.printStackTrace(var9);
            var8 = false;
         } finally {
            if (var8) {
               this.database.endTransaction();
               this.lock.unlock();
               String var12 = TAG;
               var11 = new StringBuilder();
               var11.append(System.currentTimeMillis() - var4);
               var11.append(" updateContentValues");
               OkLogger.v(var12, var11.toString());
            }
         }

         this.database.endTransaction();
         this.lock.unlock();
         var2 = TAG;
         var11 = new StringBuilder();
         var11.append(System.currentTimeMillis() - var4);
         var11.append(" updateContentValues");
         OkLogger.v(var2, var11.toString());
         return false;
      }

      this.database.endTransaction();
      this.lock.unlock();
      var2 = TAG;
      var11 = new StringBuilder();
      var11.append(System.currentTimeMillis() - var4);
      var11.append(" updateContentValues");
      OkLogger.v(var2, var11.toString());
      return true;
   }

   public boolean update(T var1, String var2, String[] var3) {
      if (var1 == null) {
         return false;
      } else {
         long var4 = System.currentTimeMillis();
         this.lock.lock();
         boolean var8 = false;

         String var11;
         StringBuilder var12;
         label46: {
            try {
               var8 = true;
               this.database.beginTransaction();
               this.database.update(this.getTableName(), this.getContentValues(var1), var2, var3);
               this.database.setTransactionSuccessful();
               var8 = false;
               break label46;
            } catch (Exception var9) {
               OkLogger.printStackTrace(var9);
               var8 = false;
            } finally {
               if (var8) {
                  this.database.endTransaction();
                  this.lock.unlock();
                  var2 = TAG;
                  StringBuilder var13 = new StringBuilder();
                  var13.append(System.currentTimeMillis() - var4);
                  var13.append(" updateT");
                  OkLogger.v(var2, var13.toString());
               }
            }

            this.database.endTransaction();
            this.lock.unlock();
            var11 = TAG;
            var12 = new StringBuilder();
            var12.append(System.currentTimeMillis() - var4);
            var12.append(" updateT");
            OkLogger.v(var11, var12.toString());
            return false;
         }

         this.database.endTransaction();
         this.lock.unlock();
         var11 = TAG;
         var12 = new StringBuilder();
         var12.append(System.currentTimeMillis() - var4);
         var12.append(" updateT");
         OkLogger.v(var11, var12.toString());
         return true;
      }
   }

   public interface Action {
      void call(SQLiteDatabase var1);
   }
}
