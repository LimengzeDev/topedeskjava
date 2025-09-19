package com.lzy.okgo.db;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

public class DBUtils {
   public static boolean isFieldExists(SQLiteDatabase param0, String param1, String param2) {
      // $FF: Couldn't be decompiled
   }

   public static boolean isNeedUpgradeTable(SQLiteDatabase var0, TableEntity var1) {
      if (!isTableExists(var0, var1.tableName)) {
         return true;
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append("select * from ");
         var5.append(var1.tableName);
         Cursor var12 = var0.rawQuery(var5.toString(), (String[])null);
         if (var12 == null) {
            return false;
         } else {
            Throwable var10000;
            label131: {
               boolean var10001;
               int var3;
               label124: {
                  try {
                     var3 = var1.getColumnCount();
                     if (var3 == var12.getColumnCount()) {
                        break label124;
                     }
                  } catch (Throwable var11) {
                     var10000 = var11;
                     var10001 = false;
                     break label131;
                  }

                  var12.close();
                  return true;
               }

               int var2 = 0;

               while(true) {
                  if (var2 >= var3) {
                     var12.close();
                     return false;
                  }

                  int var4;
                  try {
                     var4 = var1.getColumnIndex(var12.getColumnName(var2));
                  } catch (Throwable var10) {
                     var10000 = var10;
                     var10001 = false;
                     break;
                  }

                  if (var4 == -1) {
                     var12.close();
                     return true;
                  }

                  ++var2;
               }
            }

            Throwable var13 = var10000;
            var12.close();
            throw var13;
         }
      }
   }

   public static boolean isTableExists(SQLiteDatabase param0, String param1) {
      // $FF: Couldn't be decompiled
   }
}
