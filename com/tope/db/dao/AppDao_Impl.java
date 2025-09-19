package com.tope.db.dao;

import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.tope.db.tables.ApplicationEntity;
import java.util.Collections;
import java.util.List;

public final class AppDao_Impl implements AppDao {
   private final RoomDatabase __db;
   private final EntityDeletionOrUpdateAdapter<ApplicationEntity> __deletionAdapterOfApplicationEntity;
   private final EntityInsertionAdapter<ApplicationEntity> __insertionAdapterOfApplicationEntity;
   private final SharedSQLiteStatement __preparedStmtOfDelete;
   private final SharedSQLiteStatement __preparedStmtOfRemoveAll;
   private final EntityDeletionOrUpdateAdapter<ApplicationEntity> __updateAdapterOfApplicationEntity;

   public AppDao_Impl(RoomDatabase var1) {
      this.__db = var1;
      this.__insertionAdapterOfApplicationEntity = new EntityInsertionAdapter<ApplicationEntity>(this, var1) {
         final AppDao_Impl this$0;

         {
            this.this$0 = var1;
         }

         public void bind(SupportSQLiteStatement var1, ApplicationEntity var2) {
            var1.bindLong(1, (long)var2.getControlStatus());
            var1.bindLong(2, (long)var2.getSilentControl());
            var1.bindLong(3, (long)var2.getNableStatus());
            var1.bindLong(4, (long)var2.getChannel());
            if (var2.getEdition() == null) {
               var1.bindNull(5);
            } else {
               var1.bindString(5, var2.getEdition());
            }

            if (var2.getCreateUserName() == null) {
               var1.bindNull(6);
            } else {
               var1.bindString(6, var2.getCreateUserName());
            }

            if (var2.getUpdateTime() == null) {
               var1.bindNull(7);
            } else {
               var1.bindString(7, var2.getUpdateTime());
            }

            var1.bindLong(8, (long)var2.getSource());
            var1.bindLong(9, (long)var2.getApplyProperty());
            var1.bindLong(10, (long)var2.getWhitelist());
            var1.bindLong(11, (long)var2.getForcedInstallation());
            var1.bindLong(12, (long)var2.getAdapterType());
            var1.bindLong(13, (long)var2.getConnectInternet());
            var1.bindLong(14, (long)var2.getTrustworthiness());
            if (var2.getDownloadLink() == null) {
               var1.bindNull(15);
            } else {
               var1.bindString(15, var2.getDownloadLink());
            }

            if (var2.getCreateTime() == null) {
               var1.bindNull(16);
            } else {
               var1.bindString(16, var2.getCreateTime());
            }

            var1.bindLong(17, (long)var2.getApplicationRegulateID());
            if (var2.getVersionCode() == null) {
               var1.bindNull(18);
            } else {
               var1.bindString(18, var2.getVersionCode());
            }

            if (var2.getVersionName() == null) {
               var1.bindNull(19);
            } else {
               var1.bindString(19, var2.getVersionName());
            }

            if (var2.getAppName() == null) {
               var1.bindNull(20);
            } else {
               var1.bindString(20, var2.getAppName());
            }

            var1.bindLong(21, (long)var2.getForceUpdateVersion());
            var1.bindLong(22, (long)var2.getClientPlatformFlag());
            if (var2.getAppIconLink() == null) {
               var1.bindNull(23);
            } else {
               var1.bindString(23, var2.getAppIconLink());
            }

            if (var2.getReleaseChannel() == null) {
               var1.bindNull(24);
            } else {
               var1.bindString(24, var2.getReleaseChannel());
            }

            if (var2.getVersionLevel() == null) {
               var1.bindNull(25);
            } else {
               var1.bindString(25, var2.getVersionLevel());
            }

            if (var2.getRemarks() == null) {
               var1.bindNull(26);
            } else {
               var1.bindString(26, var2.getRemarks());
            }

            if (var2.getNetAddress() == null) {
               var1.bindNull(27);
            } else {
               var1.bindString(27, var2.getNetAddress());
            }

            if (var2.getCheckCode() == null) {
               var1.bindNull(28);
            } else {
               var1.bindString(28, var2.getCheckCode());
            }

            if (var2.getAppSize() == null) {
               var1.bindNull(29);
            } else {
               var1.bindString(29, var2.getAppSize());
            }

            if (var2.getLauncherName() == null) {
               var1.bindNull(30);
            } else {
               var1.bindString(30, var2.getLauncherName());
            }

            if (var2.getScreenType() == null) {
               var1.bindNull(31);
            } else {
               var1.bindString(31, var2.getScreenType());
            }

            if (var2.getLocPath() == null) {
               var1.bindNull(32);
            } else {
               var1.bindString(32, var2.getLocPath());
            }

            var1.bindLong(33, var2.getId());
            if (var2.getPackageName() == null) {
               var1.bindNull(34);
            } else {
               var1.bindString(34, var2.getPackageName());
            }

            var1.bindLong(35, (long)var2.isValid());
         }

         public String createQuery() {
            return "INSERT OR ABORT INTO `applicationentity` (`controlStatus`,`silentControl`,`nableStatus`,`channel`,`edition`,`createUserName`,`updateTime`,`source`,`applyProperty`,`whitelist`,`forcedInstallation`,`adapterType`,`connectInternet`,`trustworthiness`,`downloadLink`,`createTime`,`applicationRegulateID`,`versionCode`,`versionName`,`appName`,`forceUpdateVersion`,`clientPlatformFlag`,`appIconLink`,`releaseChannel`,`versionLevel`,`remarks`,`netAddress`,`checkCode`,`appSize`,`launcherName`,`screenType`,`locPath`,`id`,`packageName`,`isValid`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
         }
      };
      this.__deletionAdapterOfApplicationEntity = new EntityDeletionOrUpdateAdapter<ApplicationEntity>(this, var1) {
         final AppDao_Impl this$0;

         {
            this.this$0 = var1;
         }

         public void bind(SupportSQLiteStatement var1, ApplicationEntity var2) {
            var1.bindLong(1, var2.getId());
         }

         public String createQuery() {
            return "DELETE FROM `applicationentity` WHERE `id` = ?";
         }
      };
      this.__updateAdapterOfApplicationEntity = new EntityDeletionOrUpdateAdapter<ApplicationEntity>(this, var1) {
         final AppDao_Impl this$0;

         {
            this.this$0 = var1;
         }

         public void bind(SupportSQLiteStatement var1, ApplicationEntity var2) {
            var1.bindLong(1, (long)var2.getControlStatus());
            var1.bindLong(2, (long)var2.getSilentControl());
            var1.bindLong(3, (long)var2.getNableStatus());
            var1.bindLong(4, (long)var2.getChannel());
            if (var2.getEdition() == null) {
               var1.bindNull(5);
            } else {
               var1.bindString(5, var2.getEdition());
            }

            if (var2.getCreateUserName() == null) {
               var1.bindNull(6);
            } else {
               var1.bindString(6, var2.getCreateUserName());
            }

            if (var2.getUpdateTime() == null) {
               var1.bindNull(7);
            } else {
               var1.bindString(7, var2.getUpdateTime());
            }

            var1.bindLong(8, (long)var2.getSource());
            var1.bindLong(9, (long)var2.getApplyProperty());
            var1.bindLong(10, (long)var2.getWhitelist());
            var1.bindLong(11, (long)var2.getForcedInstallation());
            var1.bindLong(12, (long)var2.getAdapterType());
            var1.bindLong(13, (long)var2.getConnectInternet());
            var1.bindLong(14, (long)var2.getTrustworthiness());
            if (var2.getDownloadLink() == null) {
               var1.bindNull(15);
            } else {
               var1.bindString(15, var2.getDownloadLink());
            }

            if (var2.getCreateTime() == null) {
               var1.bindNull(16);
            } else {
               var1.bindString(16, var2.getCreateTime());
            }

            var1.bindLong(17, (long)var2.getApplicationRegulateID());
            if (var2.getVersionCode() == null) {
               var1.bindNull(18);
            } else {
               var1.bindString(18, var2.getVersionCode());
            }

            if (var2.getVersionName() == null) {
               var1.bindNull(19);
            } else {
               var1.bindString(19, var2.getVersionName());
            }

            if (var2.getAppName() == null) {
               var1.bindNull(20);
            } else {
               var1.bindString(20, var2.getAppName());
            }

            var1.bindLong(21, (long)var2.getForceUpdateVersion());
            var1.bindLong(22, (long)var2.getClientPlatformFlag());
            if (var2.getAppIconLink() == null) {
               var1.bindNull(23);
            } else {
               var1.bindString(23, var2.getAppIconLink());
            }

            if (var2.getReleaseChannel() == null) {
               var1.bindNull(24);
            } else {
               var1.bindString(24, var2.getReleaseChannel());
            }

            if (var2.getVersionLevel() == null) {
               var1.bindNull(25);
            } else {
               var1.bindString(25, var2.getVersionLevel());
            }

            if (var2.getRemarks() == null) {
               var1.bindNull(26);
            } else {
               var1.bindString(26, var2.getRemarks());
            }

            if (var2.getNetAddress() == null) {
               var1.bindNull(27);
            } else {
               var1.bindString(27, var2.getNetAddress());
            }

            if (var2.getCheckCode() == null) {
               var1.bindNull(28);
            } else {
               var1.bindString(28, var2.getCheckCode());
            }

            if (var2.getAppSize() == null) {
               var1.bindNull(29);
            } else {
               var1.bindString(29, var2.getAppSize());
            }

            if (var2.getLauncherName() == null) {
               var1.bindNull(30);
            } else {
               var1.bindString(30, var2.getLauncherName());
            }

            if (var2.getScreenType() == null) {
               var1.bindNull(31);
            } else {
               var1.bindString(31, var2.getScreenType());
            }

            if (var2.getLocPath() == null) {
               var1.bindNull(32);
            } else {
               var1.bindString(32, var2.getLocPath());
            }

            var1.bindLong(33, var2.getId());
            if (var2.getPackageName() == null) {
               var1.bindNull(34);
            } else {
               var1.bindString(34, var2.getPackageName());
            }

            var1.bindLong(35, (long)var2.isValid());
            var1.bindLong(36, var2.getId());
         }

         public String createQuery() {
            return "UPDATE OR ABORT `applicationentity` SET `controlStatus` = ?,`silentControl` = ?,`nableStatus` = ?,`channel` = ?,`edition` = ?,`createUserName` = ?,`updateTime` = ?,`source` = ?,`applyProperty` = ?,`whitelist` = ?,`forcedInstallation` = ?,`adapterType` = ?,`connectInternet` = ?,`trustworthiness` = ?,`downloadLink` = ?,`createTime` = ?,`applicationRegulateID` = ?,`versionCode` = ?,`versionName` = ?,`appName` = ?,`forceUpdateVersion` = ?,`clientPlatformFlag` = ?,`appIconLink` = ?,`releaseChannel` = ?,`versionLevel` = ?,`remarks` = ?,`netAddress` = ?,`checkCode` = ?,`appSize` = ?,`launcherName` = ?,`screenType` = ?,`locPath` = ?,`id` = ?,`packageName` = ?,`isValid` = ? WHERE `id` = ?";
         }
      };
      this.__preparedStmtOfRemoveAll = new SharedSQLiteStatement(this, var1) {
         final AppDao_Impl this$0;

         {
            this.this$0 = var1;
         }

         public String createQuery() {
            return "DELETE from applicationentity where id>=0";
         }
      };
      this.__preparedStmtOfDelete = new SharedSQLiteStatement(this, var1) {
         final AppDao_Impl this$0;

         {
            this.this$0 = var1;
         }

         public String createQuery() {
            return "DELETE from applicationentity where packageName ==?";
         }
      };
   }

   public static List<Class<?>> getRequiredConverters() {
      return Collections.emptyList();
   }

   public void add(ApplicationEntity var1) {
      this.__db.assertNotSuspendingTransaction();
      this.__db.beginTransaction();

      try {
         this.__insertionAdapterOfApplicationEntity.insert(var1);
         this.__db.setTransactionSuccessful();
      } finally {
         this.__db.endTransaction();
      }

   }

   public void addAll(List<ApplicationEntity> var1) {
      this.__db.assertNotSuspendingTransaction();
      this.__db.beginTransaction();

      try {
         this.__insertionAdapterOfApplicationEntity.insert(var1);
         this.__db.setTransactionSuccessful();
      } finally {
         this.__db.endTransaction();
      }

   }

   public void delete(ApplicationEntity var1) {
      this.__db.assertNotSuspendingTransaction();
      this.__db.beginTransaction();

      try {
         this.__deletionAdapterOfApplicationEntity.handle(var1);
         this.__db.setTransactionSuccessful();
      } finally {
         this.__db.endTransaction();
      }

   }

   public void delete(String var1) {
      this.__db.assertNotSuspendingTransaction();
      SupportSQLiteStatement var2 = this.__preparedStmtOfDelete.acquire();
      if (var1 == null) {
         var2.bindNull(1);
      } else {
         var2.bindString(1, var1);
      }

      this.__db.beginTransaction();

      try {
         var2.executeUpdateDelete();
         this.__db.setTransactionSuccessful();
      } finally {
         this.__db.endTransaction();
         this.__preparedStmtOfDelete.release(var2);
      }

   }

   public List<ApplicationEntity> queryAll() {
      // $FF: Couldn't be decompiled
   }

   public List<ApplicationEntity> queryReader(String param1) {
      // $FF: Couldn't be decompiled
   }

   public void removeAll() {
      this.__db.assertNotSuspendingTransaction();
      SupportSQLiteStatement var1 = this.__preparedStmtOfRemoveAll.acquire();
      this.__db.beginTransaction();

      try {
         var1.executeUpdateDelete();
         this.__db.setTransactionSuccessful();
      } finally {
         this.__db.endTransaction();
         this.__preparedStmtOfRemoveAll.release(var1);
      }

   }

   public void update(ApplicationEntity var1) {
      this.__db.assertNotSuspendingTransaction();
      this.__db.beginTransaction();

      try {
         this.__updateAdapterOfApplicationEntity.handle(var1);
         this.__db.setTransactionSuccessful();
      } finally {
         this.__db.endTransaction();
      }

   }
}
