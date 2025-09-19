package androidx.room;

import android.database.Cursor;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SimpleSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.sqlite.db.SupportSQLiteQuery;
import java.util.Iterator;
import java.util.List;

public class RoomOpenHelper extends SupportSQLiteOpenHelper.Callback {
   private DatabaseConfiguration mConfiguration;
   private final Delegate mDelegate;
   private final String mIdentityHash;
   private final String mLegacyHash;

   public RoomOpenHelper(DatabaseConfiguration var1, Delegate var2, String var3) {
      this(var1, var2, "", var3);
   }

   public RoomOpenHelper(DatabaseConfiguration var1, Delegate var2, String var3, String var4) {
      super(var2.version);
      this.mConfiguration = var1;
      this.mDelegate = var2;
      this.mIdentityHash = var3;
      this.mLegacyHash = var4;
   }

   private void checkIdentity(SupportSQLiteDatabase var1) {
      ValidationResult var2;
      if (hasRoomMasterTable(var1)) {
         var2 = null;
         Cursor var3 = var1.query((SupportSQLiteQuery)(new SimpleSQLiteQuery("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1")));
         String var6 = var2;

         try {
            if (var3.moveToFirst()) {
               var6 = var3.getString(0);
            }
         } finally {
            var3.close();
         }

         if (!this.mIdentityHash.equals(var6) && !this.mLegacyHash.equals(var6)) {
            throw new IllegalStateException("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number.");
         }
      } else {
         var2 = this.mDelegate.onValidateSchema(var1);
         if (!var2.isValid) {
            StringBuilder var7 = new StringBuilder();
            var7.append("Pre-packaged database has an invalid schema: ");
            var7.append(var2.expectedFoundMsg);
            throw new IllegalStateException(var7.toString());
         }

         this.mDelegate.onPostMigrate(var1);
         this.updateIdentity(var1);
      }

   }

   private void createMasterTableIfNotExists(SupportSQLiteDatabase var1) {
      var1.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
   }

   private static boolean hasEmptySchema(SupportSQLiteDatabase var0) {
      Cursor var5 = var0.query("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");

      boolean var2;
      label86: {
         int var1;
         boolean var3;
         label85: {
            Throwable var10000;
            label90: {
               boolean var10001;
               boolean var4;
               try {
                  var4 = var5.moveToFirst();
               } catch (Throwable var11) {
                  var10000 = var11;
                  var10001 = false;
                  break label90;
               }

               var3 = false;
               var2 = var3;
               if (!var4) {
                  break label86;
               }

               label80:
               try {
                  var1 = var5.getInt(0);
                  break label85;
               } catch (Throwable var10) {
                  var10000 = var10;
                  var10001 = false;
                  break label80;
               }
            }

            Throwable var12 = var10000;
            var5.close();
            throw var12;
         }

         var2 = var3;
         if (var1 == 0) {
            var2 = true;
         }
      }

      var5.close();
      return var2;
   }

   private static boolean hasRoomMasterTable(SupportSQLiteDatabase var0) {
      Cursor var12 = var0.query("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");

      boolean var2;
      label86: {
         int var1;
         boolean var3;
         label85: {
            Throwable var10000;
            label90: {
               boolean var10001;
               boolean var4;
               try {
                  var4 = var12.moveToFirst();
               } catch (Throwable var11) {
                  var10000 = var11;
                  var10001 = false;
                  break label90;
               }

               var3 = false;
               var2 = var3;
               if (!var4) {
                  break label86;
               }

               label80:
               try {
                  var1 = var12.getInt(0);
                  break label85;
               } catch (Throwable var10) {
                  var10000 = var10;
                  var10001 = false;
                  break label80;
               }
            }

            Throwable var5 = var10000;
            var12.close();
            throw var5;
         }

         var2 = var3;
         if (var1 != 0) {
            var2 = true;
         }
      }

      var12.close();
      return var2;
   }

   private void updateIdentity(SupportSQLiteDatabase var1) {
      this.createMasterTableIfNotExists(var1);
      var1.execSQL(RoomMasterTable.createInsertQuery(this.mIdentityHash));
   }

   public void onConfigure(SupportSQLiteDatabase var1) {
      super.onConfigure(var1);
   }

   public void onCreate(SupportSQLiteDatabase var1) {
      boolean var2 = hasEmptySchema(var1);
      this.mDelegate.createAllTables(var1);
      if (!var2) {
         ValidationResult var3 = this.mDelegate.onValidateSchema(var1);
         if (!var3.isValid) {
            StringBuilder var4 = new StringBuilder();
            var4.append("Pre-packaged database has an invalid schema: ");
            var4.append(var3.expectedFoundMsg);
            throw new IllegalStateException(var4.toString());
         }
      }

      this.updateIdentity(var1);
      this.mDelegate.onCreate(var1);
   }

   public void onDowngrade(SupportSQLiteDatabase var1, int var2, int var3) {
      this.onUpgrade(var1, var2, var3);
   }

   public void onOpen(SupportSQLiteDatabase var1) {
      super.onOpen(var1);
      this.checkIdentity(var1);
      this.mDelegate.onOpen(var1);
      this.mConfiguration = null;
   }

   public void onUpgrade(SupportSQLiteDatabase var1, int var2, int var3) {
      boolean var4;
      DatabaseConfiguration var5;
      StringBuilder var6;
      label39: {
         var5 = this.mConfiguration;
         if (var5 != null) {
            List var7 = var5.migrationContainer.findMigrationPath(var2, var3);
            if (var7 != null) {
               this.mDelegate.onPreMigrate(var1);
               Iterator var8 = var7.iterator();

               while(var8.hasNext()) {
                  ((Migration)var8.next()).migrate(var1);
               }

               ValidationResult var9 = this.mDelegate.onValidateSchema(var1);
               if (!var9.isValid) {
                  var6 = new StringBuilder();
                  var6.append("Migration didn't properly handle: ");
                  var6.append(var9.expectedFoundMsg);
                  throw new IllegalStateException(var6.toString());
               }

               this.mDelegate.onPostMigrate(var1);
               this.updateIdentity(var1);
               var4 = true;
               break label39;
            }
         }

         var4 = false;
      }

      if (!var4) {
         var5 = this.mConfiguration;
         if (var5 == null || var5.isMigrationRequired(var2, var3)) {
            var6 = new StringBuilder();
            var6.append("A migration from ");
            var6.append(var2);
            var6.append(" to ");
            var6.append(var3);
            var6.append(" was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
            throw new IllegalStateException(var6.toString());
         }

         this.mDelegate.dropAllTables(var1);
         this.mDelegate.createAllTables(var1);
      }

   }

   public abstract static class Delegate {
      public final int version;

      public Delegate(int var1) {
         this.version = var1;
      }

      protected abstract void createAllTables(SupportSQLiteDatabase var1);

      protected abstract void dropAllTables(SupportSQLiteDatabase var1);

      protected abstract void onCreate(SupportSQLiteDatabase var1);

      protected abstract void onOpen(SupportSQLiteDatabase var1);

      protected void onPostMigrate(SupportSQLiteDatabase var1) {
      }

      protected void onPreMigrate(SupportSQLiteDatabase var1) {
      }

      protected ValidationResult onValidateSchema(SupportSQLiteDatabase var1) {
         this.validateMigration(var1);
         return new ValidationResult(true, (String)null);
      }

      @Deprecated
      protected void validateMigration(SupportSQLiteDatabase var1) {
         throw new UnsupportedOperationException("validateMigration is deprecated");
      }
   }

   public static class ValidationResult {
      public final String expectedFoundMsg;
      public final boolean isValid;

      public ValidationResult(boolean var1, String var2) {
         this.isValid = var1;
         this.expectedFoundMsg = var2;
      }
   }
}
