package com.tpln.core.utils;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B5\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0007J\u0006\u0010\u0010\u001a\u00020\u0004J\u0006\u0010\u0011\u001a\u00020\u0004R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"},
   d2 = {"Lcom/tpln/core/utils/ScreenStatusListener;", "", "onScreenOn", "Lkotlin/Function0;", "", "onScreenOff", "onScreenPresent", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "mScreenStatusFilter", "Landroid/content/IntentFilter;", "getMScreenStatusFilter", "()Landroid/content/IntentFilter;", "mScreenStatusFilter$delegate", "Lkotlin/Lazy;", "mScreenStatusReceiver", "Landroid/content/BroadcastReceiver;", "startListener", "stopListener", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class ScreenStatusListener {
   private final Lazy mScreenStatusFilter$delegate;
   private final BroadcastReceiver mScreenStatusReceiver;

   public ScreenStatusListener() {
      this((Function0)null, (Function0)null, (Function0)null, 7, (DefaultConstructorMarker)null);
   }

   public ScreenStatusListener(Function0<Unit> var1, Function0<Unit> var2, Function0<Unit> var3) {
      Intrinsics.checkNotNullParameter(var1, "onScreenOn");
      Intrinsics.checkNotNullParameter(var2, "onScreenOff");
      Intrinsics.checkNotNullParameter(var3, "onScreenPresent");
      super();
      this.mScreenStatusFilter$delegate = LazyKt.lazy((Function0)null.INSTANCE);
      this.mScreenStatusReceiver = (BroadcastReceiver)(new BroadcastReceiver(var1, var2, var3) {
         final Function0<Unit> $onScreenOff;
         final Function0<Unit> $onScreenOn;
         final Function0<Unit> $onScreenPresent;

         {
            this.$onScreenOn = var1;
            this.$onScreenOff = var2;
            this.$onScreenPresent = var3;
         }

         public void onReceive(Context var1, Intent var2) {
            Intrinsics.checkNotNullParameter(var1, "context");
            Intrinsics.checkNotNullParameter(var2, "intent");
            String var4 = var2.getAction();
            if (var4 != null) {
               int var3 = var4.hashCode();
               if (var3 != -2128145023) {
                  if (var3 != -1454123155) {
                     if (var3 == 823795052 && var4.equals("android.intent.action.USER_PRESENT")) {
                        this.$onScreenPresent.invoke();
                     }
                  } else if (var4.equals("android.intent.action.SCREEN_ON")) {
                     this.$onScreenOn.invoke();
                  }
               } else if (var4.equals("android.intent.action.SCREEN_OFF")) {
                  this.$onScreenOff.invoke();
               }
            }

         }
      });
   }

   // $FF: synthetic method
   public ScreenStatusListener(Function0 var1, Function0 var2, Function0 var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 1) != 0) {
         var1 = (Function0)null.INSTANCE;
      }

      if ((var4 & 2) != 0) {
         var2 = (Function0)null.INSTANCE;
      }

      if ((var4 & 4) != 0) {
         var3 = (Function0)null.INSTANCE;
      }

      this(var1, var2, var3);
   }

   private final IntentFilter getMScreenStatusFilter() {
      return (IntentFilter)this.mScreenStatusFilter$delegate.getValue();
   }

   public final void startListener() {
      Application var1 = AppManagerKt.getApplication();
      if (var1 != null) {
         var1.registerReceiver(this.mScreenStatusReceiver, this.getMScreenStatusFilter());
      }

   }

   public final void stopListener() {
      Application var1 = AppManagerKt.getApplication();
      if (var1 != null) {
         var1.unregisterReceiver(this.mScreenStatusReceiver);
      }

   }
}
