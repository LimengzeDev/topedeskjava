package com.tpln.desktop_login.utils;

import android.content.Context;
import android.content.Intent;
import android.os.Build.VERSION;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.tpln.core.storage.TPS;
import com.tpln.core.utils.MdmUtils;
import com.tpln.core.utils.ThreadManager;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;

@Metadata(
   d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"},
   d2 = {"Lcom/tpln/desktop_login/utils/DeskTopUtils;", "", "()V", "Companion", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class DeskTopUtils {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final String action = "Broadcast_close_application";

   @Metadata(
      d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0010\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u000e\u001a\u00020\u000f2\b\u0010\t\u001a\u0004\u0018\u00010\nJ.\u0010\u0010\u001a\u00020\u000f2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u0012\b\u0002\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u0013R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"},
      d2 = {"Lcom/tpln/desktop_login/utils/DeskTopUtils$Companion;", "", "()V", "action", "", "dip2px", "", "dpValue", "", "context", "Landroid/content/Context;", "isLetter", "", "name", "sendBroadToAllApplication", "", "sendBroadToAllApplicationForI5", "packageName", "callback", "Lkotlin/Function0;", "desktop_login_release"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class Companion {
      // $FF: synthetic method
      public static void $r8$lambda$9BzIRInz5EDhTCpE1vdk6WIN2nw(Context var0) {
         sendBroadToAllApplication$lambda$0(var0);
      }

      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      private static final void sendBroadToAllApplication$lambda$0(Context var0) {
         Type var1 = (new TypeToken<List<? extends String>>() {
         }).getType();
         Object var5 = (new Gson()).fromJson((String)TPS.INSTANCE.get("PACKAGE_NAME_LIST", ""), var1);
         Intrinsics.checkNotNullExpressionValue(var5, "Gson().fromJson(TPS.get(…AGE_NAME_LIST, \"\"), type)");
         List var2 = (List)var5;
         String var9;
         if (VERSION.SDK_INT < 26) {
            Intent var6 = new Intent("Broadcast_close_application");
            if (var0 != null) {
               var0.sendBroadcast(var6);
            }

            Iterator var7 = var2.iterator();

            while(var7.hasNext()) {
               String var4 = (String)var7.next();
               MdmUtils.Companion.getINSTANCE().forceStopApp(var4);
            }
         } else {
            for(Iterator var8 = var2.iterator(); var8.hasNext(); MdmUtils.Companion.getINSTANCE().forceStopApp(var9)) {
               var9 = (String)var8.next();
               Intent var3 = new Intent("Broadcast_close_application");
               var3.setPackage(var9);
               if (var0 != null) {
                  var0.sendBroadcast(var3);
               }
            }
         }

      }

      // $FF: synthetic method
      public static void sendBroadToAllApplicationForI5$default(Companion var0, Context var1, String var2, Function0 var3, int var4, Object var5) {
         if ((var4 & 4) != 0) {
            var3 = null;
         }

         var0.sendBroadToAllApplicationForI5(var1, var2, var3);
      }

      public final int dip2px(float var1, Context var2) {
         Intrinsics.checkNotNullParameter(var2, "context");
         return (int)(var1 * var2.getResources().getDisplayMetrics().density + 0.5F);
      }

      public final boolean isLetter(String var1) {
         return Pattern.compile("^[a-zA-Z]+$").matcher((CharSequence)var1).matches();
      }

      public final void sendBroadToAllApplication(Context var1) {
         ThreadManager.Companion.getINSTANCE().setExecutors(new DeskTopUtils$Companion$$ExternalSyntheticLambda0(var1));
      }

      public final void sendBroadToAllApplicationForI5(Context var1, String var2, Function0<Unit> var3) {
         if (var1 instanceof LifecycleOwner) {
            BuildersKt.launch$default((CoroutineScope)LifecycleOwnerKt.getLifecycleScope((LifecycleOwner)var1), (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var2, var1, var3, (Continuation)null) {
               final Function0<Unit> $callback;
               final Context $context;
               final String $packageName;
               int label;

               {
                  this.$packageName = var1;
                  this.$context = var2;
                  this.$callback = var3;
               }

               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  return (Continuation)(new <anonymous constructor>(this.$packageName, this.$context, this.$callback, var2));
               }

               public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                  return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
               }

               public final Object invokeSuspend(Object var1) {
                  Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var2 = this.label;
                  if (var2 != 0) {
                     if (var2 != 1) {
                        if (var2 != 2) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        ResultKt.throwOnFailure(var1);
                        return Unit.INSTANCE;
                     }

                     ResultKt.throwOnFailure(var1);
                  } else {
                     ResultKt.throwOnFailure(var1);
                     Intent var6 = new Intent("Broadcast_close_application");
                     String var4 = this.$packageName;
                     if (var4 != null) {
                        var6.setPackage(var4);
                     }

                     Context var9 = this.$context;
                     if (var9 != null) {
                        var9.sendBroadcast(var6);
                     }

                     Continuation var7 = (Continuation)this;
                     this.label = 1;
                     if (DelayKt.delay(1000L, var7) == var3) {
                        return var3;
                     }
                  }

                  CoroutineContext var5 = (CoroutineContext)Dispatchers.getMain();
                  Function2 var8 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$callback, (Continuation)null) {
                     final Function0<Unit> $callback;
                     int label;

                     {
                        this.$callback = var1;
                     }

                     public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                        return (Continuation)(new <anonymous constructor>(this.$callback, var2));
                     }

                     public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                        return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                     }

                     public final Object invokeSuspend(Object var1) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label == 0) {
                           ResultKt.throwOnFailure(var1);
                           Function0 var2 = this.$callback;
                           if (var2 != null) {
                              Unit var3 = (Unit)var2.invoke();
                           }

                           return Unit.INSTANCE;
                        } else {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                     }
                  });
                  Continuation var10 = (Continuation)this;
                  this.label = 2;
                  if (BuildersKt.withContext(var5, var8, var10) == var3) {
                     return var3;
                  } else {
                     return Unit.INSTANCE;
                  }
               }
            }), 2, (Object)null);
         }

      }
   }
}
