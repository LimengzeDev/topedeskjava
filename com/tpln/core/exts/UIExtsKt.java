package com.tpln.core.exts;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.ResourceUtils;
import com.tpln.core.utils.ToastUtils;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

@Metadata(
   d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u001a\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007\u001a\u001a\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007\u001a&\u0010\u0007\u001a\u00020\u00012\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\n\u001a\u00020\u0003H\u0003\u001a\u0014\u0010\u000b\u001a\u00020\u0001*\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u0003\u001a\"\u0010\u000b\u001a\u00020\u0001*\u0004\u0018\u00010\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007\u001a \u0010\u000b\u001a\u00020\u0001*\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007\u001a\"\u0010\u000b\u001a\u00020\u0001*\u0004\u0018\u00010\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007\u001a\u0014\u0010\u000b\u001a\u00020\u0001*\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u0003\u001a\"\u0010\u000b\u001a\u00020\u0001*\u0004\u0018\u00010\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¨\u0006\u000e"},
   d2 = {"globalToast", "", "messageId", "", "gravity", "message", "", "showToast", "context", "Landroid/content/Context;", "showGravity", "toast", "Landroid/app/Activity;", "Landroidx/fragment/app/Fragment;", "core_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class UIExtsKt {
   public static final void globalToast(int var0) {
      globalToast$default(var0, 0, 2, (Object)null);
   }

   public static final void globalToast(int var0, int var1) {
      Application var2 = AppManagerKt.getApplication();
      if (var2 != null) {
         showToast(var2.getApplicationContext(), ResourceUtils.getString(var0), var1);
      }

   }

   public static final void globalToast(String var0) {
      Intrinsics.checkNotNullParameter(var0, "message");
      globalToast$default(var0, 0, 2, (Object)null);
   }

   public static final void globalToast(String var0, int var1) {
      Intrinsics.checkNotNullParameter(var0, "message");
      Application var2 = AppManagerKt.getApplication();
      if (var2 != null) {
         showToast(var2.getApplicationContext(), var0, var1);
      }

   }

   // $FF: synthetic method
   public static void globalToast$default(int var0, int var1, int var2, Object var3) {
      if ((var2 & 2) != 0) {
         var1 = 80;
      }

      globalToast(var0, var1);
   }

   // $FF: synthetic method
   public static void globalToast$default(String var0, int var1, int var2, Object var3) {
      if ((var2 & 2) != 0) {
         var1 = 80;
      }

      globalToast(var0, var1);
   }

   private static final void showToast(Context var0, String var1, int var2) {
      if (var1 != null) {
         BuildersKt.launch$default((CoroutineScope)GlobalScope.INSTANCE, (CoroutineContext)Dispatchers.getMain(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var0, var1, var2, (Continuation)null) {
            final Context $context;
            final String $message;
            final int $showGravity;
            int label;

            {
               this.$context = var1;
               this.$message = var2;
               this.$showGravity = var3;
            }

            public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
               return (Continuation)(new <anonymous constructor>(this.$context, this.$message, this.$showGravity, var2));
            }

            public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
               return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object var1) {
               IntrinsicsKt.getCOROUTINE_SUSPENDED();
               if (this.label == 0) {
                  ResultKt.throwOnFailure(var1);
                  Context var2 = this.$context;
                  if (var2 != null) {
                     ToastUtils.show(var2, this.$message, this.$showGravity, 0);
                  }

                  return Unit.INSTANCE;
               } else {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }
            }
         }), 2, (Object)null);
      }

   }

   // $FF: synthetic method
   static void showToast$default(Context var0, String var1, int var2, int var3, Object var4) {
      if ((var3 & 4) != 0) {
         var2 = 80;
      }

      showToast(var0, var1, var2);
   }

   public static final void toast(Activity var0, int var1) {
      if (var0 != null) {
         toast$default((Activity)var0, ResourceUtils.getString(var1), 0, 2, (Object)null);
      }

   }

   public static final void toast(Activity var0, String var1) {
      toast$default((Activity)var0, var1, 0, 2, (Object)null);
   }

   public static final void toast(Activity var0, String var1, int var2) {
      if (var0 != null) {
         showToast((Context)var0, var1, var2);
      }

   }

   public static final void toast(Context var0, int var1) {
      toast$default(var0, var1, 0, 2, (Object)null);
   }

   public static final void toast(Context var0, int var1, int var2) {
      if (var0 != null) {
         toast(var0, ResourceUtils.getString(var1), var2);
      }

   }

   public static final void toast(Context var0, String var1) {
      toast$default((Context)var0, var1, 0, 2, (Object)null);
   }

   public static final void toast(Context var0, String var1, int var2) {
      if (var0 != null) {
         showToast(var0, var1, var2);
      }

   }

   public static final void toast(Fragment var0, int var1) {
      if (var0 != null) {
         toast$default((Fragment)var0, ResourceUtils.getString(var1), 0, 2, (Object)null);
      }

   }

   public static final void toast(Fragment var0, String var1) {
      toast$default((Fragment)var0, var1, 0, 2, (Object)null);
   }

   public static final void toast(Fragment var0, String var1, int var2) {
      if (var0 != null) {
         showToast(var0.getContext(), var1, var2);
      }

   }

   // $FF: synthetic method
   public static void toast$default(Activity var0, String var1, int var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = 80;
      }

      toast(var0, var1, var2);
   }

   // $FF: synthetic method
   public static void toast$default(Context var0, int var1, int var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = 80;
      }

      toast(var0, var1, var2);
   }

   // $FF: synthetic method
   public static void toast$default(Context var0, String var1, int var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = 80;
      }

      toast(var0, var1, var2);
   }

   // $FF: synthetic method
   public static void toast$default(Fragment var0, String var1, int var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = 80;
      }

      toast(var0, var1, var2);
   }
}
