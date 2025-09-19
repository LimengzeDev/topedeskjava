package com.tpln.core.broadcast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tpln.core.utils.AppInstallUtilsKt;
import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0017¨\u0006\t"},
   d2 = {"Lcom/tpln/core/broadcast/TPPackageReceiver;", "Landroid/content/BroadcastReceiver;", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class TPPackageReceiver extends BroadcastReceiver {
   public void onReceive(Context var1, Intent var2) {
      String var4;
      if (var2 != null) {
         var4 = var2.getAction();
      } else {
         var4 = null;
      }

      if (var4 != null) {
         int var3 = var4.hashCode();
         if (var3 != -810471698) {
            if (var3 != 525384130) {
               if (var3 == 1544582882 && var4.equals("android.intent.action.PACKAGE_ADDED")) {
                  AppInstallUtilsKt.refreshInstalledApkName(var2.getDataString(), var1);
               }
            } else if (var4.equals("android.intent.action.PACKAGE_REMOVED")) {
               AppInstallUtilsKt.removeInstallMap(var2.getDataString());
            }
         } else {
            var4.equals("android.intent.action.PACKAGE_REPLACED");
         }
      }

   }
}
