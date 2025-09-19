package com.tpln.desktop_login.utils;

import android.app.Application;
import android.content.Context;
import com.tpln.core.base.constants.ConstantsKt;
import com.tpln.core.storage.SPType;
import com.tpln.core.storage.TPS;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.FileUtilKt;
import java.io.File;
import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\nJ\u0006\u0010\f\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"},
   d2 = {"Lcom/tpln/desktop_login/utils/MMKVUtil;", "", "()V", "DESKTOP", "", "TPS_CHECK_TIME", "defDir", "canCheckTime", "", "clearMMKV", "", "copyMMKVInfo", "saveTimeCheckTime", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class MMKVUtil {
   private static final String DESKTOP = "desktop";
   public static final MMKVUtil INSTANCE;
   private static final String TPS_CHECK_TIME = "tps_check_time";
   private static final String defDir;

   static {
      StringBuilder var1;
      String var4;
      label14: {
         INSTANCE = new MMKVUtil();
         var1 = new StringBuilder();
         Application var0 = AppManagerKt.getApplication();
         if (var0 != null) {
            Context var2 = var0.getApplicationContext();
            if (var2 != null) {
               File var3 = var2.getObbDir();
               if (var3 != null) {
                  var4 = var3.getAbsolutePath();
                  break label14;
               }
            }
         }

         var4 = null;
      }

      var1.append(var4);
      var1.append("/mmkv");
      defDir = var1.toString();
   }

   private MMKVUtil() {
   }

   public final boolean canCheckTime() {
      boolean var1;
      if (System.currentTimeMillis() - ((Number)TPS.INSTANCE.get("tps_check_time", 0L)).longValue() > 15000L) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final void clearMMKV() {
      StringBuilder var1 = new StringBuilder();
      String var2 = defDir;
      var1.append(var2);
      var1.append('/');
      var1.append(SPType.SP_TYPE_USER.getKey());
      File var5 = new File(var1.toString());
      StringBuilder var3 = new StringBuilder();
      var3.append(var2);
      var3.append('/');
      var3.append(SPType.SP_TYPE_USER.getKey());
      var3.append(".crc");
      File var6 = new File(var3.toString());
      var3 = new StringBuilder();
      var3.append(ConstantsKt.getEnvMMKVPath());
      var3.append("/desktop");
      File var7 = new File(var3.toString());
      StringBuilder var4 = new StringBuilder();
      var4.append(ConstantsKt.getEnvMMKVPath());
      var4.append("/desktop.crc");
      File var8 = new File(var4.toString());
      if (var5.exists()) {
         var7.delete();
      }

      if (var6.exists()) {
         var8.delete();
      }

      if (var7.exists()) {
         var7.delete();
      }

      if (var8.exists()) {
         var8.delete();
      }

   }

   public final void copyMMKVInfo() {
      try {
         StringBuilder var2 = new StringBuilder();
         String var3 = defDir;
         var2.append(var3);
         var2.append('/');
         var2.append(SPType.SP_TYPE_USER.getKey());
         File var1 = new File(var2.toString());
         StringBuilder var4 = new StringBuilder();
         var4.append(var3);
         var4.append('/');
         var4.append(SPType.SP_TYPE_USER.getKey());
         var4.append(".crc");
         File var7 = new File(var4.toString());
         var4 = new StringBuilder();
         var4.append(ConstantsKt.getEnvMMKVPath());
         var4.append("/desktop");
         File var8 = new File(var4.toString());
         StringBuilder var5 = new StringBuilder();
         var5.append(ConstantsKt.getEnvMMKVPath());
         var5.append("/desktop.crc");
         File var9 = new File(var5.toString());
         File var10 = new File(ConstantsKt.getEnvMMKVPath());
         if (!var10.exists()) {
            var10.mkdirs();
         }

         if (var8.exists()) {
            var8.delete();
         }

         if (var9.exists()) {
            var9.delete();
         }

         if (var1.exists()) {
            FileUtilKt.copyFileUsingFileStreams(var1, var8);
         }

         if (var7.exists()) {
            FileUtilKt.copyFileUsingFileStreams(var7, var9);
         }
      } catch (Exception var6) {
         var6.printStackTrace();
      }

   }

   public final void saveTimeCheckTime() {
      TPS.INSTANCE.set("tps_check_time", System.currentTimeMillis());
   }
}
