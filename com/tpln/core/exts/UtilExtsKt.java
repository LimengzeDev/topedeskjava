package com.tpln.core.exts;

import android.text.TextUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\b\u001a\u001e\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005\u001a)\u0010\u0006\u001a\u0004\u0018\u0001H\u0002\"\u0004\b\u0000\u0010\u0002*\u0004\u0018\u00010\u00072\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00020\u0005¢\u0006\u0002\u0010\t\u001a%\u0010\n\u001a\u0002H\u0002\"\u0004\b\u0000\u0010\u0002*\u0004\u0018\u0001H\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0005¢\u0006\u0002\u0010\f\u001a9\u0010\u0004\u001a\u0004\u0018\u0001H\u0002\"\u0004\b\u0000\u0010\u0002*\u0004\u0018\u00010\u00032\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00020\u00052\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00020\u0005¢\u0006\u0002\u0010\u000e¨\u0006\u000f"},
   d2 = {"doSomething", "", "T", "", "todo", "Lkotlin/Function0;", "notnullTo", "", "toDo", "(Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "nullTo", "emptyDo", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "unEmptyDo", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "core_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class UtilExtsKt {
   public static final <T> void doSomething(Object var0, Function0<Unit> var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "todo");
      var1.invoke();
   }

   public static final <T> T notnullTo(CharSequence var0, Function0<? extends T> var1) {
      Intrinsics.checkNotNullParameter(var1, "toDo");
      Object var2;
      if (!TextUtils.isEmpty(var0)) {
         var2 = var1.invoke();
      } else {
         var2 = (Object)var0;
      }

      return var2;
   }

   public static final <T> T nullTo(T var0, Function0<? extends T> var1) {
      Intrinsics.checkNotNullParameter(var1, "emptyDo");
      Object var2 = var0;
      if (var0 == null) {
         var2 = var1.invoke();
      }

      return var2;
   }

   public static final <T> T todo(Object var0, Function0<? extends T> var1, Function0<? extends T> var2) {
      Intrinsics.checkNotNullParameter(var1, "emptyDo");
      Intrinsics.checkNotNullParameter(var2, "unEmptyDo");
      if (var0 == null) {
         var0 = var1.invoke();
      } else {
         var0 = var2.invoke();
      }

      return var0;
   }
}
