package com.tencent.mmkv;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import java.util.Iterator;

public class MMKVContentProvider extends ContentProvider {
   protected static final String FUNCTION_NAME = "mmkvFromAshmemID";
   protected static final String KEY = "KEY";
   protected static final String KEY_CRYPT = "KEY_CRYPT";
   protected static final String KEY_MODE = "KEY_MODE";
   protected static final String KEY_SIZE = "KEY_SIZE";
   private static Uri gUri;

   protected static Uri contentUri(Context var0) {
      Uri var1 = gUri;
      if (var1 != null) {
         return var1;
      } else if (var0 == null) {
         return null;
      } else {
         String var2 = queryAuthority(var0);
         if (var2 == null) {
            return null;
         } else {
            StringBuilder var4 = new StringBuilder();
            var4.append("content://");
            var4.append(var2);
            Uri var3 = Uri.parse(var4.toString());
            gUri = var3;
            return var3;
         }
      }
   }

   protected static String getProcessNameByPID(Context var0, int var1) {
      ActivityManager var3 = (ActivityManager)var0.getSystemService("activity");
      if (var3 != null) {
         Iterator var2 = var3.getRunningAppProcesses().iterator();

         while(var2.hasNext()) {
            ActivityManager.RunningAppProcessInfo var4 = (ActivityManager.RunningAppProcessInfo)var2.next();
            if (var4.pid == var1) {
               return var4.processName;
            }
         }
      }

      return "";
   }

   private Bundle mmkvFromAshmemID(String var1, int var2, int var3, String var4) {
      MMKV var6 = MMKV.mmkvWithAshmemID(this.getContext(), var1, var2, var3, var4);
      if (var6 != null) {
         ParcelableMMKV var8 = new ParcelableMMKV(var6);
         StringBuilder var5 = new StringBuilder();
         var5.append(var1);
         var5.append(" fd = ");
         var5.append(var6.ashmemFD());
         var5.append(", meta fd = ");
         var5.append(var6.ashmemMetaFD());
         Log.i("MMKV", var5.toString());
         Bundle var7 = new Bundle();
         var7.putParcelable("KEY", var8);
         return var7;
      } else {
         return null;
      }
   }

   private static String queryAuthority(Context var0) {
      Exception var10000;
      label34: {
         ComponentName var1;
         boolean var10001;
         PackageManager var5;
         try {
            var1 = new ComponentName(var0, MMKVContentProvider.class.getName());
            var5 = var0.getPackageManager();
         } catch (Exception var4) {
            var10000 = var4;
            var10001 = false;
            break label34;
         }

         if (var5 == null) {
            return null;
         }

         ProviderInfo var6;
         try {
            var6 = var5.getProviderInfo(var1, 0);
         } catch (Exception var3) {
            var10000 = var3;
            var10001 = false;
            break label34;
         }

         if (var6 == null) {
            return null;
         }

         try {
            String var8 = var6.authority;
            return var8;
         } catch (Exception var2) {
            var10000 = var2;
            var10001 = false;
         }
      }

      Exception var7 = var10000;
      var7.printStackTrace();
      return null;
   }

   public Bundle call(String var1, String var2, Bundle var3) {
      return var1.equals("mmkvFromAshmemID") && var3 != null ? this.mmkvFromAshmemID(var2, var3.getInt("KEY_SIZE"), var3.getInt("KEY_MODE"), var3.getString("KEY_CRYPT")) : null;
   }

   public int delete(Uri var1, String var2, String[] var3) {
      throw new UnsupportedOperationException("Not implement in MMKV");
   }

   public String getType(Uri var1) {
      return null;
   }

   public Uri insert(Uri var1, ContentValues var2) {
      throw new UnsupportedOperationException("Not implement in MMKV");
   }

   public boolean onCreate() {
      Context var1 = this.getContext();
      if (var1 == null) {
         return false;
      } else {
         String var3 = queryAuthority(var1);
         if (var3 == null) {
            return false;
         } else {
            if (gUri == null) {
               StringBuilder var2 = new StringBuilder();
               var2.append("content://");
               var2.append(var3);
               gUri = Uri.parse(var2.toString());
            }

            return true;
         }
      }
   }

   public Cursor query(Uri var1, String[] var2, String var3, String[] var4, String var5) {
      throw new UnsupportedOperationException("Not implement in MMKV");
   }

   public int update(Uri var1, ContentValues var2, String var3, String[] var4) {
      throw new UnsupportedOperationException("Not implement in MMKV");
   }
}
