package com.tpln.webview;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tpln.core.utils.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\fB\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u000e\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"},
   d2 = {"Lcom/tpln/webview/HomeKeyReceiver;", "Landroid/content/BroadcastReceiver;", "()V", "listener", "Lcom/tpln/webview/HomeKeyReceiver$HomeKeyListener;", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "setHomeKeyListener", "HomeKeyListener", "webview_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class HomeKeyReceiver extends BroadcastReceiver {
   private HomeKeyListener listener;

   public void onReceive(Context var1, Intent var2) {
      String var3;
      if (var2 != null) {
         var3 = var2.getAction();
      } else {
         var3 = null;
      }

      if (Intrinsics.areEqual((Object)"android.intent.action.CLOSE_SYSTEM_DIALOGS", (Object)var3)) {
         var3 = var2.getStringExtra("reason");
         if (var3 != null) {
            if (Intrinsics.areEqual((Object)var3, (Object)"homekey")) {
               L.d("HomeKey Home key is pressed");
               HomeKeyListener var5 = this.listener;
               if (var5 != null) {
                  var5.onHomeKeyPressed();
               }
            } else if (Intrinsics.areEqual((Object)var3, (Object)"recentapps")) {
               L.d("HomeKey Recent apps key is pressed");
            } else {
               StringBuilder var4 = new StringBuilder();
               var4.append("HomeKey System dialog closed: ");
               var4.append(var3);
               L.d(var4.toString());
            }
         }
      }

   }

   public final void setHomeKeyListener(HomeKeyListener var1) {
      Intrinsics.checkNotNullParameter(var1, "listener");
      this.listener = var1;
   }

   @Metadata(
      d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"},
      d2 = {"Lcom/tpln/webview/HomeKeyReceiver$HomeKeyListener;", "", "onHomeKeyPressed", "", "webview_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public interface HomeKeyListener {
      void onHomeKeyPressed();
   }
}
