package com.sensorsdata.analytics.android.sdk.data;

import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import com.sensorsdata.analytics.android.sdk.SALog;
import com.sensorsdata.analytics.android.sdk.encrypt.SensorsDataEncrypt;
import org.json.JSONObject;

class EncryptDataOperation extends DataOperation {
   private SensorsDataEncrypt mSensorsDataEncrypt;

   EncryptDataOperation(Context var1, SensorsDataEncrypt var2) {
      super(var1);
      this.mSensorsDataEncrypt = var2;
   }

   void deleteData(Uri var1, String var2) {
      super.deleteData(var1, var2);
   }

   int insertData(Uri var1, ContentValues var2) {
      try {
         if (this.deleteDataLowMemory(var1) != 0) {
            return -2;
         }

         this.contentResolver.insert(var1, var2);
      } catch (Exception var3) {
         SALog.printStackTrace(var3);
      }

      return 0;
   }

   int insertData(Uri var1, JSONObject var2) {
      try {
         if (this.deleteDataLowMemory(var1) != 0) {
            return -2;
         }

         JSONObject var4 = this.mSensorsDataEncrypt.encryptTrackData(var2);
         ContentValues var6 = new ContentValues();
         StringBuilder var3 = new StringBuilder();
         var3.append(var4.toString());
         var3.append("\t");
         var3.append(var4.toString().hashCode());
         var6.put("data", var3.toString());
         var6.put("created_at", System.currentTimeMillis());
         this.contentResolver.insert(var1, var6);
      } catch (Exception var5) {
         SALog.printStackTrace(var5);
      }

      return 0;
   }

   String[] queryData(Uri param1, int param2) {
      // $FF: Couldn't be decompiled
   }
}
