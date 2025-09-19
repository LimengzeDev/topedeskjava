package com.bumptech.glide.integration.sqljournaldiskcache;

import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteStatement;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;

final class SqliteStatementPool {
   private static final int MAX_SIZE = 10;
   private final SQLiteOpenHelper dbHelper;
   private final Map<String, Queue<SQLiteStatement>> pool = new HashMap();

   SqliteStatementPool(SQLiteOpenHelper var1) {
      this.dbHelper = var1;
   }

   SQLiteStatement obtain(String var1) {
      Map var3 = this.pool;
      synchronized(var3){}

      SQLiteStatement var25;
      label224: {
         Throwable var10000;
         boolean var10001;
         label225: {
            Queue var2;
            try {
               var2 = (Queue)this.pool.get(var1);
            } catch (Throwable var23) {
               var10000 = var23;
               var10001 = false;
               break label225;
            }

            if (var2 != null) {
               try {
                  var25 = (SQLiteStatement)var2.poll();
               } catch (Throwable var22) {
                  var10000 = var22;
                  var10001 = false;
                  break label225;
               }
            } else {
               var25 = null;
            }

            label211:
            try {
               break label224;
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               break label211;
            }
         }

         while(true) {
            Throwable var24 = var10000;

            try {
               throw var24;
            } catch (Throwable var20) {
               var10000 = var20;
               var10001 = false;
               continue;
            }
         }
      }

      SQLiteStatement var26 = var25;
      if (var25 == null) {
         var26 = this.dbHelper.getWritableDatabase().compileStatement(var1);
      }

      return var26;
   }

   void offer(String var1, SQLiteStatement var2) {
      var2.clearBindings();
      Map var5 = this.pool;
      synchronized(var5){}

      Throwable var10000;
      boolean var10001;
      label265: {
         Queue var4;
         try {
            var4 = (Queue)this.pool.get(var1);
         } catch (Throwable var35) {
            var10000 = var35;
            var10001 = false;
            break label265;
         }

         Object var3 = var4;
         if (var4 == null) {
            try {
               var3 = new ArrayDeque(10);
               this.pool.put(var1, var3);
            } catch (Throwable var34) {
               var10000 = var34;
               var10001 = false;
               break label265;
            }
         }

         try {
            if (((Queue)var3).size() < 10) {
               ((Queue)var3).offer(var2);
            }
         } catch (Throwable var33) {
            var10000 = var33;
            var10001 = false;
            break label265;
         }

         label251:
         try {
            return;
         } catch (Throwable var32) {
            var10000 = var32;
            var10001 = false;
            break label251;
         }
      }

      while(true) {
         Throwable var36 = var10000;

         try {
            throw var36;
         } catch (Throwable var31) {
            var10000 = var31;
            var10001 = false;
            continue;
         }
      }
   }
}
