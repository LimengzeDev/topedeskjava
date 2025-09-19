package com.tpln.core.share;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J \u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¨\u0006\r"},
   d2 = {"Lcom/tpln/core/share/TplnShareDBHelper;", "Landroid/database/sqlite/SQLiteOpenHelper;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "onCreate", "", "db", "Landroid/database/sqlite/SQLiteDatabase;", "onUpgrade", "oldVersion", "", "newVersion", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class TplnShareDBHelper extends SQLiteOpenHelper {
   public TplnShareDBHelper(Context var1) {
      super(var1, "tpln_share.db", (SQLiteDatabase.CursorFactory)null, 1);
   }

   public void onCreate(SQLiteDatabase var1) {
      Intrinsics.checkNotNullParameter(var1, "db");
      var1.execSQL("CREATE TABLE tpln_shared_data (_id INTEGER PRIMARY KEY AUTOINCREMENT, login_info TEXT, APP_INFO TEXT, APPLICATION_ITEM TEXT, login_name TEXT, data_pwd TEXT, data_token TEXT, data_imei TEXT, pad_type TEXT, extra_json TEXT)");
   }

   public void onUpgrade(SQLiteDatabase var1, int var2, int var3) {
      Intrinsics.checkNotNullParameter(var1, "db");
      var1.execSQL("DROP TABLE IF EXISTS tpln_shared_data;");
      this.onCreate(var1);
   }
}
