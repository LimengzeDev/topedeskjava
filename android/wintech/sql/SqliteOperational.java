package android.wintech.sql;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;
import android.wintech.sql.db.DB;
import android.wintech.sql.db.DBHelper;
import java.util.ArrayList;
import java.util.List;

public class SqliteOperational {
   private static final String BASE_URI = "content://android.wintech.sql/";
   private static final String WINTECH_DATA_URI = "content://android.wintech.sql/wintech_data/1";
   public static final String WINTECH_KEY_ALIVE_APPS = "alive_apps";
   public static final String WINTECH_KEY_BLACK_IPS = "black_ips";
   public static final String WINTECH_KEY_BLACK_NET_APPS = "black_net_apps";
   public static final String WINTECH_KEY_BLACK_URLS = "black_urls";
   public static final String WINTECH_KEY_DIS_ACTI = "dis_activities";
   public static final String WINTECH_KEY_DIS_RUN_APPS = "dis_run_apps";
   public static final String WINTECH_KEY_FIR_WALL = "fire_wall";
   public static final String WINTECH_KEY_NOTIFICATION_WHITE_APPS = "notification_white_apps";
   public static final String WINTECH_KEY_PERMISSION_APPS = "permission_apps";
   public static final String WINTECH_KEY_UNINSTALL_APPS = "uninstall_apps";
   public static final String WINTECH_KEY_WHITE_APPS = "white_apps";
   public static final String WINTECH_KEY_WHITE_IPS = "white_ips";
   public static final String WINTECH_KEY_WHITE_NET_APPS = "white_net_apps";
   public static final String WINTECH_KEY_WHITE_NOTI_APPS = "white_noti_apps";
   public static final String WINTECH_KEY_WHITE_URLS = "white_urls";
   private final long DAY_TIME_MILLIS = 86400000L;
   private String TAG = "SqliteOperational";
   private DB db;
   private Context mContex;

   public SqliteOperational(Context var1) {
      this.mContex = var1;
      this.db = new DB(this.mContex);
   }

   private void deleteTable() {
      (new Thread(this) {
         final SqliteOperational this$0;

         {
            this.this$0 = var1;
         }

         public void run() {
            try {
               Uri var1 = Uri.parse("content://android.wintech.sql/wintech_data/1");
               this.this$0.mContex.getContentResolver().delete(var1, (String)null, (String[])null);
            } catch (Exception var2) {
               Log.d(this.this$0.TAG, "delete database failure!");
            }

         }
      }).start();
   }

   public void ice_IANDOS_DELETE_TABLE() {
      try {
         this.deleteTable();
      } catch (Exception var2) {
         Log.d(this.TAG, "delete database failure!");
      }

   }

   public void wintech_delete_data(String var1) {
      Uri var2 = Uri.parse("content://android.wintech.sql/wintech_data/1");
      this.mContex.getContentResolver().delete(var2, "keyid = ?", new String[]{var1});
   }

   public void wintech_inset_data(String var1, String var2) {
      ContentValues var3 = new ContentValues();
      var3.put("keyid", var1);
      var3.put("keyvalue", var2);
      Uri var4 = Uri.parse("content://android.wintech.sql/wintech_data/1");
      this.mContex.getContentResolver().insert(var4, var3);
   }

   public List<String> wintech_query_data(String var1) {
      Uri var3 = Uri.parse("content://android.wintech.sql/wintech_data/1");
      ArrayList var2 = new ArrayList();
      Cursor var4 = this.mContex.getContentResolver().query(var3, DBHelper.COLUMN_ARRAY, "keyid =?", new String[]{var1}, "keyid asc ");
      if (var4 != null) {
         while(var4.moveToNext()) {
            var2.add(var4.getString(var4.getColumnIndex("keyvalue")));
         }
      }

      return var2;
   }
}
