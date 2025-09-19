package com.lzy.okgo.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import com.lzy.okgo.cookie.SerializableCookie;

public class CookieManager extends BaseDao<SerializableCookie> {
   private static Context context;
   private static volatile CookieManager instance;

   private CookieManager() {
      super(new DBHelper(context));
   }

   public static CookieManager getInstance() {
      if (instance == null) {
         Class var0 = CookieManager.class;
         synchronized(var0){}

         Throwable var10000;
         boolean var10001;
         label144: {
            try {
               if (instance == null) {
                  CookieManager var1 = new CookieManager();
                  instance = var1;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label144;
            }

            label141:
            try {
               return instance;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               break label141;
            }
         }

         while(true) {
            Throwable var14 = var10000;

            try {
               throw var14;
            } catch (Throwable var11) {
               var10000 = var11;
               var10001 = false;
               continue;
            }
         }
      } else {
         return instance;
      }
   }

   public static void init(Context var0) {
      context = var0;
   }

   public ContentValues getContentValues(SerializableCookie var1) {
      return SerializableCookie.getContentValues(var1);
   }

   public String getTableName() {
      return "cookie";
   }

   public SerializableCookie parseCursorToBean(Cursor var1) {
      return SerializableCookie.parseCursorToBean(var1);
   }

   public void unInit() {
   }
}
