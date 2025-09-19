package com.sensorsdata.analytics.android.sdk.internal.rpc;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import com.sensorsdata.analytics.android.sdk.SALog;
import com.sensorsdata.analytics.android.sdk.SensorsDataAPI;
import com.sensorsdata.analytics.android.sdk.data.DbAdapter;
import com.sensorsdata.analytics.android.sdk.data.DbParams;

public class SensorsDataContentObserver extends ContentObserver {
   public SensorsDataContentObserver() {
      super(new Handler(Looper.getMainLooper()));
   }

   public void onChange(boolean var1, Uri var2) {
      try {
         if (DbParams.getInstance().getDataCollectUri().equals(var2)) {
            SensorsDataAPI.sharedInstance().enableDataCollect();
         } else if (DbParams.getInstance().getSessionTimeUri().equals(var2)) {
            SensorsDataAPI.sharedInstance().setSessionIntervalTime(DbAdapter.getInstance().getSessionIntervalTime());
         }
      } catch (Exception var3) {
         SALog.printStackTrace(var3);
      }

   }
}
