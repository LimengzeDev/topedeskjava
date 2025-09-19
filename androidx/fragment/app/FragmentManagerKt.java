package androidx.fragment.app;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a3\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u00042\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0002\b\bH\u0086\bø\u0001\u0000\u001a3\u0010\t\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u00042\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0002\b\bH\u0086\bø\u0001\u0000\u001a=\u0010\n\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u00042\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0002\b\bH\u0087\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\f"},
   d2 = {"commit", "", "Landroidx/fragment/app/FragmentManager;", "allowStateLoss", "", "body", "Lkotlin/Function1;", "Landroidx/fragment/app/FragmentTransaction;", "Lkotlin/ExtensionFunctionType;", "commitNow", "transaction", "now", "fragment-ktx_release"},
   k = 2,
   mv = {1, 4, 1}
)
public final class FragmentManagerKt {
   public static final void commit(FragmentManager var0, boolean var1, Function1<? super FragmentTransaction, Unit> var2) {
      Intrinsics.checkNotNullParameter(var0, "$this$commit");
      Intrinsics.checkNotNullParameter(var2, "body");
      FragmentTransaction var3 = var0.beginTransaction();
      Intrinsics.checkNotNullExpressionValue(var3, "beginTransaction()");
      var2.invoke(var3);
      if (var1) {
         var3.commitAllowingStateLoss();
      } else {
         var3.commit();
      }

   }

   // $FF: synthetic method
   public static void commit$default(FragmentManager var0, boolean var1, Function1 var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = false;
      }

      Intrinsics.checkNotNullParameter(var0, "$this$commit");
      Intrinsics.checkNotNullParameter(var2, "body");
      FragmentTransaction var5 = var0.beginTransaction();
      Intrinsics.checkNotNullExpressionValue(var5, "beginTransaction()");
      var2.invoke(var5);
      if (var1) {
         var5.commitAllowingStateLoss();
      } else {
         var5.commit();
      }

   }

   public static final void commitNow(FragmentManager var0, boolean var1, Function1<? super FragmentTransaction, Unit> var2) {
      Intrinsics.checkNotNullParameter(var0, "$this$commitNow");
      Intrinsics.checkNotNullParameter(var2, "body");
      FragmentTransaction var3 = var0.beginTransaction();
      Intrinsics.checkNotNullExpressionValue(var3, "beginTransaction()");
      var2.invoke(var3);
      if (var1) {
         var3.commitNowAllowingStateLoss();
      } else {
         var3.commitNow();
      }

   }

   // $FF: synthetic method
   public static void commitNow$default(FragmentManager var0, boolean var1, Function1 var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = false;
      }

      Intrinsics.checkNotNullParameter(var0, "$this$commitNow");
      Intrinsics.checkNotNullParameter(var2, "body");
      FragmentTransaction var5 = var0.beginTransaction();
      Intrinsics.checkNotNullExpressionValue(var5, "beginTransaction()");
      var2.invoke(var5);
      if (var1) {
         var5.commitNowAllowingStateLoss();
      } else {
         var5.commitNow();
      }

   }

   @Deprecated(
      message = "Use commit { .. } or commitNow { .. } extensions"
   )
   public static final void transaction(FragmentManager var0, boolean var1, boolean var2, Function1<? super FragmentTransaction, Unit> var3) {
      Intrinsics.checkNotNullParameter(var0, "$this$transaction");
      Intrinsics.checkNotNullParameter(var3, "body");
      FragmentTransaction var4 = var0.beginTransaction();
      Intrinsics.checkNotNullExpressionValue(var4, "beginTransaction()");
      var3.invoke(var4);
      if (var1) {
         if (var2) {
            var4.commitNowAllowingStateLoss();
         } else {
            var4.commitNow();
         }
      } else if (var2) {
         var4.commitAllowingStateLoss();
      } else {
         var4.commit();
      }

   }

   // $FF: synthetic method
   public static void transaction$default(FragmentManager var0, boolean var1, boolean var2, Function1 var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = false;
      }

      if ((var4 & 2) != 0) {
         var2 = false;
      }

      Intrinsics.checkNotNullParameter(var0, "$this$transaction");
      Intrinsics.checkNotNullParameter(var3, "body");
      FragmentTransaction var6 = var0.beginTransaction();
      Intrinsics.checkNotNullExpressionValue(var6, "beginTransaction()");
      var3.invoke(var6);
      if (var1) {
         if (var2) {
            var6.commitNowAllowingStateLoss();
         } else {
            var6.commitNow();
         }
      } else if (var2) {
         var6.commitAllowingStateLoss();
      } else {
         var6.commit();
      }

   }
}
