package com.sensorsdata.analytics.android.sdk.data;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

class SharedPreferencesLoader {
   private final Executor mExecutor = Executors.newSingleThreadExecutor();

   Future<SharedPreferences> loadPreferences(Context var1, String var2) {
      FutureTask var3 = new FutureTask(new LoadSharedPreferences(var1, var2));
      this.mExecutor.execute(var3);
      return var3;
   }

   private static class LoadSharedPreferences implements Callable<SharedPreferences> {
      private final Context mContext;
      private final String mPrefsName;

      LoadSharedPreferences(Context var1, String var2) {
         this.mContext = var1;
         this.mPrefsName = var2;
      }

      public SharedPreferences call() {
         return this.mContext.getSharedPreferences(this.mPrefsName, 0);
      }
   }
}
