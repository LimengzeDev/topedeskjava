package androidx.sqlite.db;

import android.app.ActivityManager;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import java.io.File;
import java.util.List;

public final class SupportSQLiteCompat {
   private SupportSQLiteCompat() {
   }

   public static final class Api16Impl {
      private Api16Impl() {
      }

      public static void cancel(CancellationSignal var0) {
         var0.cancel();
      }

      public static CancellationSignal createCancellationSignal() {
         return new CancellationSignal();
      }

      public static boolean deleteDatabase(File var0) {
         return SQLiteDatabase.deleteDatabase(var0);
      }

      public static void disableWriteAheadLogging(SQLiteDatabase var0) {
         var0.disableWriteAheadLogging();
      }

      public static boolean isWriteAheadLoggingEnabled(SQLiteDatabase var0) {
         return var0.isWriteAheadLoggingEnabled();
      }

      public static Cursor rawQueryWithFactory(SQLiteDatabase var0, String var1, String[] var2, String var3, CancellationSignal var4, SQLiteDatabase.CursorFactory var5) {
         return var0.rawQueryWithFactory(var5, var1, var2, var3, var4);
      }

      public static void setForeignKeyConstraintsEnabled(SQLiteDatabase var0, boolean var1) {
         var0.setForeignKeyConstraintsEnabled(var1);
      }

      public static void setWriteAheadLoggingEnabled(SQLiteOpenHelper var0, boolean var1) {
         var0.setWriteAheadLoggingEnabled(var1);
      }
   }

   public static final class Api19Impl {
      private Api19Impl() {
      }

      public static Uri getNotificationUri(Cursor var0) {
         return var0.getNotificationUri();
      }

      public static boolean isLowRamDevice(ActivityManager var0) {
         return var0.isLowRamDevice();
      }
   }

   public static final class Api21Impl {
      private Api21Impl() {
      }

      public static File getNoBackupFilesDir(Context var0) {
         return var0.getNoBackupFilesDir();
      }
   }

   public static final class Api23Impl {
      private Api23Impl() {
      }

      public static void setExtras(Cursor var0, Bundle var1) {
         var0.setExtras(var1);
      }
   }

   public static final class Api29Impl {
      private Api29Impl() {
      }

      public static List<Uri> getNotificationUris(Cursor var0) {
         return var0.getNotificationUris();
      }

      public static void setNotificationUris(Cursor var0, ContentResolver var1, List<Uri> var2) {
         var0.setNotificationUris(var1, var2);
      }
   }
}
