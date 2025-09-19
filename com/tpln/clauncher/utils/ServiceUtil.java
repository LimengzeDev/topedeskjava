package com.tpln.clauncher.utils;

import android.app.ActivityManager;
import android.content.Context;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\b¨\u0006\t"},
   d2 = {"Lcom/tpln/clauncher/utils/ServiceUtil;", "", "()V", "isServiceRunning", "", "context", "Landroid/content/Context;", "serviceClass", "Ljava/lang/Class;", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class ServiceUtil {
   public static final ServiceUtil INSTANCE = new ServiceUtil();

   private ServiceUtil() {
   }

   public final boolean isServiceRunning(Context var1, Class<?> var2) {
      Intrinsics.checkNotNullParameter(var1, "context");
      Intrinsics.checkNotNullParameter(var2, "serviceClass");
      Object var4 = var1.getSystemService("activity");
      Intrinsics.checkNotNull(var4, "null cannot be cast to non-null type android.app.ActivityManager");
      Iterator var5 = ((ActivityManager)var4).getRunningServices(Integer.MAX_VALUE).iterator();

      ActivityManager.RunningServiceInfo var3;
      do {
         if (!var5.hasNext()) {
            return false;
         }

         var3 = (ActivityManager.RunningServiceInfo)var5.next();
      } while(!Intrinsics.areEqual(var2.getName(), var3.service.getClassName()));

      return true;
   }
}
