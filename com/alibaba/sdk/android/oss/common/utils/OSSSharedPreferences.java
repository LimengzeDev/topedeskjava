package com.alibaba.sdk.android.oss.common.utils;

import android.content.Context;
import android.content.SharedPreferences;

public class OSSSharedPreferences {
   private static OSSSharedPreferences sInstance;
   private SharedPreferences mSp;

   private OSSSharedPreferences(Context var1) {
      this.mSp = var1.getSharedPreferences("oss_android_sdk_sp", 0);
   }

   public static OSSSharedPreferences instance(Context var0) {
      if (sInstance == null) {
         Class var1 = OSSSharedPreferences.class;
         synchronized(var1){}

         Throwable var10000;
         boolean var10001;
         label144: {
            try {
               if (sInstance == null) {
                  OSSSharedPreferences var2 = new OSSSharedPreferences(var0);
                  sInstance = var2;
               }
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label144;
            }

            label141:
            try {
               return sInstance;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label141;
            }
         }

         while(true) {
            Throwable var15 = var10000;

            try {
               throw var15;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               continue;
            }
         }
      } else {
         return sInstance;
      }
   }

   public boolean contains(String var1) {
      return this.mSp.contains(var1);
   }

   public String getStringValue(String var1) {
      return this.mSp.getString(var1, "");
   }

   public void removeKey(String var1) {
      SharedPreferences.Editor var2 = this.mSp.edit();
      var2.remove(var1);
      var2.commit();
   }

   public void setStringValue(String var1, String var2) {
      SharedPreferences.Editor var3 = this.mSp.edit();
      var3.putString(var1, var2);
      var3.commit();
   }
}
