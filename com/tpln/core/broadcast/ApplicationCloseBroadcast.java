package com.tpln.core.broadcast;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.L;
import com.tpln.core.utils.MyUtilsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(
   d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\n"},
   d2 = {"Lcom/tpln/core/broadcast/ApplicationCloseBroadcast;", "Landroid/content/BroadcastReceiver;", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "Companion", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class ApplicationCloseBroadcast extends BroadcastReceiver {
   private static final String ACTION_NAME = "Broadcast_close_application";
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);

   public void onReceive(Context var1, Intent var2) {
      L.d("ApplicationCloseBroadcast");
      MyUtilsKt.killSelf();
   }

   @Metadata(
      d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0007\u001a\u00020\bR\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"},
      d2 = {"Lcom/tpln/core/broadcast/ApplicationCloseBroadcast$Companion;", "", "()V", "ACTION_NAME", "", "getACTION_NAME", "()Ljava/lang/String;", "registerDesktopBraodcast", "", "core_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      public final String getACTION_NAME() {
         return ApplicationCloseBroadcast.ACTION_NAME;
      }

      public final void registerDesktopBraodcast() {
         ApplicationCloseBroadcast var2 = new ApplicationCloseBroadcast();
         IntentFilter var1 = new IntentFilter();
         var1.addAction(this.getACTION_NAME());
         Application var3 = AppManagerKt.getApplication();
         if (var3 != null) {
            var3.registerReceiver((BroadcastReceiver)var2, var1);
         }

      }
   }
}
