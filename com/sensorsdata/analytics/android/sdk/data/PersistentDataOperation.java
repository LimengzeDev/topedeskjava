package com.sensorsdata.analytics.android.sdk.data;

import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import org.json.JSONObject;

class PersistentDataOperation extends DataOperation {
   PersistentDataOperation(Context var1) {
      super(var1);
   }

   private int handleInsertUri(Uri var1, JSONObject var2) {
      if (var1 == null) {
         return -1;
      } else {
         ContentValues var4 = new ContentValues();
         if (!TextUtils.isEmpty(var5)) {
            byte var3;
            label59: {
               var3 = 1;
               var5 = var5.substring(1);
               var5.hashCode();
               switch (var5) {
                  case "activity_started_count":
                     var3 = 0;
                     break label59;
                  case "events_login_id":
                  case "session_interval_time":
                     var3 = 2;
                     break label59;
                  case "first_process_start":
                     var3 = 3;
                     break label59;
                  case "app_start_time":
                     var3 = 4;
                     break label59;
                  case "app_end_data":
                     var3 = 5;
                     break label59;
                  case "app_end_time":
                     var3 = 6;
                     break label59;
                  case "sub_process_flush_data":
                     var3 = 7;
                     break label59;
               }

               var3 = -1;
            }

            switch (var3) {
               case 0:
                  var4.put("activity_started_count", var2.optInt("value"));
                  break;
               case 1:
                  var4.put("events_login_id", var2.optString("value"));
                  break;
               case 2:
                  var4.put("session_interval_time", var2.optLong("value"));
                  break;
               case 3:
                  var4.put("first_process_start", var2.optBoolean("value"));
                  break;
               case 4:
                  var4.put("app_start_time", var2.optLong("value"));
                  break;
               case 5:
                  var4.put("app_end_data", var2.optString("value"));
                  break;
               case 6:
                  var4.put("app_end_time", var2.optLong("value"));
                  break;
               case 7:
                  var4.put("sub_process_flush_data", var2.optBoolean("value"));
                  break;
               default:
                  return -1;
            }

            this.contentResolver.insert(var1, var4);
         }

         return 0;
      }
   }

   private String[] handleQueryUri(Uri param1) {
      // $FF: Couldn't be decompiled
   }

   int insertData(Uri var1, ContentValues var2) {
      this.contentResolver.insert(var1, var2);
      return 0;
   }

   int insertData(Uri var1, JSONObject var2) {
      return this.handleInsertUri(var1, var2);
   }

   String[] queryData(Uri var1, int var2) {
      return this.handleQueryUri(var1);
   }
}
