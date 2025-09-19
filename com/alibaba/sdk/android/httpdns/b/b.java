package com.alibaba.sdk.android.httpdns.b;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import java.util.List;

public class b extends SQLiteOpenHelper {
   private SQLiteDatabase a;
   private final Object a;
   private final String a;

   public b(Context var1, String var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append("aliclound_httpdns_");
      var3.append(var2);
      var3.append(".db");
      super(var1, var3.toString(), (SQLiteDatabase.CursorFactory)null, 2);
      this.a = new Object();
      this.a = var2;
   }

   private SQLiteDatabase a() {
      if (this.a == null) {
         try {
            this.a = this.getWritableDatabase();
         } catch (Exception var2) {
         }
      }

      return this.a;
   }

   public List<a> a(String param1) {
      // $FF: Couldn't be decompiled
   }

   public void a(List<a> param1) {
      // $FF: Couldn't be decompiled
   }

   public void b(List<a> param1) {
      // $FF: Couldn't be decompiled
   }

   protected void finalize() {
      SQLiteDatabase var1 = this.a;
      if (var1 != null) {
         try {
            var1.close();
         } catch (Exception var2) {
         }
      }

      super.finalize();
   }

   public void onCreate(SQLiteDatabase var1) {
      try {
         var1.execSQL("CREATE TABLE host (id INTEGER PRIMARY KEY,region TEXT,host TEXT,ips TEXT,type INTEGER,time INTEGER,ttl INTEGER,extra TEXT,cache_key TEXT,sp TEXT);");
      } catch (Exception var3) {
         StringBuilder var2 = new StringBuilder();
         var2.append("create db fail ");
         var2.append(this.a);
         HttpDnsLog.b(var2.toString(), var3);
      }

   }

   public void onUpgrade(SQLiteDatabase var1, int var2, int var3) {
      if (var2 != var3) {
         try {
            var1.beginTransaction();
            var1.execSQL("DROP TABLE IF EXISTS host;");
            var1.setTransactionSuccessful();
            var1.endTransaction();
            this.onCreate(var1);
         } catch (Exception var5) {
            StringBuilder var6 = new StringBuilder();
            var6.append("upgrade db fail ");
            var6.append(this.a);
            HttpDnsLog.b(var6.toString(), var5);
         }
      }

   }
}
