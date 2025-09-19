package com.sensorsdata.analytics.android.sdk.data;

import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import com.sensorsdata.analytics.android.sdk.SALog;
import org.json.JSONObject;

class EventDataOperation extends DataOperation {
   EventDataOperation(Context var1) {
      super(var1);
      this.TAG = this.getClass().getSimpleName();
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

         ContentValues var3 = new ContentValues();
         StringBuilder var4 = new StringBuilder();
         var4.append(var2.toString());
         var4.append("\t");
         var4.append(var2.toString().hashCode());
         var3.put("data", var4.toString());
         var3.put("created_at", System.currentTimeMillis());
         this.contentResolver.insert(var1, var3);
      } catch (Exception var5) {
         SALog.printStackTrace(var5);
      }

      return 0;
   }

   String[] queryData(Uri param1, int param2) {
      // $FF: Couldn't be decompiled
   }
}
