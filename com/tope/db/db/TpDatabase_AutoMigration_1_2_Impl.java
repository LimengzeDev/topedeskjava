package com.tope.db.db;

import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;

class TpDatabase_AutoMigration_1_2_Impl extends Migration {
   public TpDatabase_AutoMigration_1_2_Impl() {
      super(1, 2);
   }

   public void migrate(SupportSQLiteDatabase var1) {
      var1.execSQL("CREATE TABLE IF NOT EXISTS `applicationentity` (`controlStatus` INTEGER NOT NULL, `silentControl` INTEGER NOT NULL, `nableStatus` INTEGER NOT NULL, `channel` INTEGER NOT NULL, `edition` TEXT, `createUserName` TEXT, `updateTime` TEXT, `source` INTEGER NOT NULL, `applyProperty` INTEGER NOT NULL, `whitelist` INTEGER NOT NULL, `forcedInstallation` INTEGER NOT NULL, `adapterType` INTEGER NOT NULL, `connectInternet` INTEGER NOT NULL, `trustworthiness` INTEGER NOT NULL, `downloadLink` TEXT, `createTime` TEXT, `applicationRegulateID` INTEGER NOT NULL, `versionCode` TEXT, `versionName` TEXT, `appName` TEXT, `forceUpdateVersion` INTEGER NOT NULL, `clientPlatformFlag` INTEGER NOT NULL, `appIconLink` TEXT, `releaseChannel` TEXT, `versionLevel` TEXT, `remarks` TEXT, `netAddress` TEXT, `checkCode` TEXT, `appSize` TEXT, `launcherName` TEXT, `screenType` TEXT, `locPath` TEXT, `id` INTEGER NOT NULL, `packageName` TEXT NOT NULL, `isValid` INTEGER NOT NULL, PRIMARY KEY(`id`))");
   }
}
