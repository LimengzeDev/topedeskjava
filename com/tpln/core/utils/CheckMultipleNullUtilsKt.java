package com.tpln.core.utils;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a)\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0016\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u0001H\u00020\u0004\"\u0004\u0018\u0001H\u0002¢\u0006\u0002\u0010\u0005\u001am\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0016\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u0001H\u00020\u0004\"\u0004\u0018\u0001H\u00022B\b\u0002\u0010\u0006\u001a<\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u001d\u0012\u001b\u0012\b\b\u0001\u0012\u0004\u0018\u0001H\u00020\u0004¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\u0002\u0010\r\u001a£\u0001\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0016\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u0001H\u00020\u0004\"\u0004\u0018\u0001H\u00022;\b\u0002\u0010\u000e\u001a5\u0012+\u0012)\u0012\b\b\u0001\u0012\u0004\u0018\u0001H\u00020\u0010j\f\u0012\b\b\u0001\u0012\u0004\u0018\u0001H\u0002`\u0011¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u000f2;\b\u0002\u0010\u0012\u001a5\u0012+\u0012)\u0012\b\b\u0001\u0012\u0004\u0018\u0001H\u00020\u0010j\f\u0012\b\b\u0001\u0012\u0004\u0018\u0001H\u0002`\u0011¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u000f¢\u0006\u0002\u0010\u0013¨\u0006\u0014"},
   d2 = {"checkMultipleNull", "", "R", "args", "", "([Ljava/lang/Object;)Z", "callback", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "isNotNull", "result", "", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Z", "nullBlock", "Lkotlin/Function1;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "notNullBlock", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Z", "core_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class CheckMultipleNullUtilsKt {
   public static final <R> boolean checkMultipleNull(R... var0) {
      Intrinsics.checkNotNullParameter(var0, "args");
      Iterator var2 = ArrayIteratorKt.iterator(var0);
      boolean var1 = true;

      while(var2.hasNext()) {
         if (var2.next() == null) {
            var1 = false;
         }
      }

      return var1;
   }

   public static final <R> boolean checkMultipleNull(R[] var0, Function1<? super ArrayList<? extends R>, Unit> var1, Function1<? super ArrayList<? extends R>, Unit> var2) {
      Intrinsics.checkNotNullParameter(var0, "args");
      Intrinsics.checkNotNullParameter(var1, "nullBlock");
      Intrinsics.checkNotNullParameter(var2, "notNullBlock");
      Iterator var5 = ArrayIteratorKt.iterator(var0);
      ArrayList var4 = new ArrayList();
      ArrayList var6 = new ArrayList();
      boolean var3 = true;

      while(var5.hasNext()) {
         Object var7 = var5.next();
         if (var7 == null) {
            var4.add(var7);
            var3 = false;
         } else {
            var6.add(var7);
         }
      }

      var2.invoke(var6);
      var1.invoke(var4);
      var4.clear();
      var6.clear();
      return var3;
   }

   public static final <R> boolean checkMultipleNull(R[] var0, Function2<? super Boolean, ? super R[], Unit> var1) {
      Intrinsics.checkNotNullParameter(var0, "args");
      Intrinsics.checkNotNullParameter(var1, "callback");
      Iterator var3 = ArrayIteratorKt.iterator(var0);
      boolean var2 = true;

      while(var3.hasNext()) {
         if (var3.next() == null) {
            var2 = false;
         }
      }

      var1.invoke(var2, var0);
      return var2;
   }

   // $FF: synthetic method
   public static boolean checkMultipleNull$default(Object[] var0, Function1 var1, Function1 var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var1 = (Function1)null.INSTANCE;
      }

      if ((var3 & 4) != 0) {
         var2 = (Function1)null.INSTANCE;
      }

      return checkMultipleNull(var0, var1, var2);
   }

   // $FF: synthetic method
   public static boolean checkMultipleNull$default(Object[] var0, Function2 var1, int var2, Object var3) {
      if ((var2 & 2) != 0) {
         var1 = (Function2)null.INSTANCE;
      }

      return checkMultipleNull(var0, var1);
   }
}
