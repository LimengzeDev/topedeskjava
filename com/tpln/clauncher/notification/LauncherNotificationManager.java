package com.tpln.clauncher.notification;

import android.app.Activity;
import com.tpln.clauncher.bean.NotificationItemBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"},
   d2 = {"Lcom/tpln/clauncher/notification/LauncherNotificationManager;", "", "()V", "notificationDialog", "Lcom/tpln/clauncher/notification/NotificationDialog;", "showNotifications", "", "activity", "Landroid/app/Activity;", "notifyBean", "", "Lcom/tpln/clauncher/bean/NotificationItemBean;", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class LauncherNotificationManager {
   public static final LauncherNotificationManager INSTANCE = new LauncherNotificationManager();
   private static NotificationDialog notificationDialog;

   private LauncherNotificationManager() {
   }

   public final void showNotifications(Activity var1, List<NotificationItemBean> var2) {
      label24: {
         Intrinsics.checkNotNullParameter(var1, "activity");
         Intrinsics.checkNotNullParameter(var2, "notifyBean");
         NotificationDialog var4 = notificationDialog;
         if (var4 != null) {
            boolean var3 = true;
            if (var4 == null || !var4.isShowing()) {
               var3 = false;
            }

            if (var3) {
               break label24;
            }
         }

         notificationDialog = new NotificationDialog(var1);
      }

      NotificationDialog var5 = notificationDialog;
      if (var5 != null) {
         var5.showNotifications(var2, (Function0)null.INSTANCE);
      }

   }
}
