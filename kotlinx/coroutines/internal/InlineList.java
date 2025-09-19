package kotlinx.coroutines.internal;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DebugKt;

@Metadata(
   d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0081@\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0016\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ$\u0010\u000b\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\f0\u000eH\u0086\b¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0016\u001a\u00028\u0000H\u0086\u0002ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0002X\u0082\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0003\u0092\u0001\u0004\u0018\u00010\u0002ø\u0001\u0000\u0082\u0002\u000f\n\u0002\b\u0019\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u001d"},
   d2 = {"Lkotlinx/coroutines/internal/InlineList;", "E", "", "holder", "constructor-impl", "(Ljava/lang/Object;)Ljava/lang/Object;", "equals", "", "other", "equals-impl", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "forEachReversed", "", "action", "Lkotlin/Function1;", "forEachReversed-impl", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "hashCode", "", "hashCode-impl", "(Ljava/lang/Object;)I", "plus", "element", "plus-FjFbRPM", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "toString", "", "toString-impl", "(Ljava/lang/Object;)Ljava/lang/String;", "kotlinx-coroutines-core"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
@JvmInline
public final class InlineList<E> {
   private final Object holder;

   // $FF: synthetic method
   private InlineList(Object var1) {
      this.holder = var1;
   }

   // $FF: synthetic method
   public static final InlineList box_impl/* $FF was: box-impl*/(Object var0) {
      return new InlineList(var0);
   }

   public static <E> Object constructor_impl/* $FF was: constructor-impl*/(Object var0) {
      return var0;
   }

   // $FF: synthetic method
   public static Object constructor_impl$default/* $FF was: constructor-impl$default*/(Object var0, int var1, DefaultConstructorMarker var2) {
      if ((var1 & 1) != 0) {
         var0 = null;
      }

      return constructor-impl(var0);
   }

   public static boolean equals_impl/* $FF was: equals-impl*/(Object var0, Object var1) {
      if (!(var1 instanceof InlineList)) {
         return false;
      } else {
         return Intrinsics.areEqual(var0, ((InlineList)var1).unbox-impl());
      }
   }

   public static final boolean equals_impl0/* $FF was: equals-impl0*/(Object var0, Object var1) {
      return Intrinsics.areEqual(var0, var1);
   }

   public static final void forEachReversed_impl/* $FF was: forEachReversed-impl*/(Object var0, Function1<? super E, Unit> var1) {
      if (var0 != null) {
         if (!(var0 instanceof ArrayList)) {
            var1.invoke(var0);
         } else {
            Objects.requireNonNull(var0, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>{ kotlin.collections.TypeAliasesKt.ArrayList<E of kotlinx.coroutines.internal.InlineList> }");
            ArrayList var4 = (ArrayList)var0;
            int var2 = var4.size() - 1;
            if (var2 >= 0) {
               while(true) {
                  int var3 = var2 - 1;
                  var1.invoke(var4.get(var2));
                  if (var3 < 0) {
                     break;
                  }

                  var2 = var3;
               }
            }
         }

      }
   }

   public static int hashCode_impl/* $FF was: hashCode-impl*/(Object var0) {
      int var1;
      if (var0 == null) {
         var1 = 0;
      } else {
         var1 = var0.hashCode();
      }

      return var1;
   }

   public static final Object plus_FjFbRPM/* $FF was: plus-FjFbRPM*/(Object var0, E var1) {
      if (DebugKt.getASSERTIONS_ENABLED() && !(var1 instanceof List ^ true)) {
         throw new AssertionError();
      } else {
         if (var0 == null) {
            var0 = constructor-impl(var1);
         } else if (var0 instanceof ArrayList) {
            Objects.requireNonNull(var0, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>{ kotlin.collections.TypeAliasesKt.ArrayList<E of kotlinx.coroutines.internal.InlineList> }");
            ((ArrayList)var0).add(var1);
            var0 = constructor-impl(var0);
         } else {
            ArrayList var2 = new ArrayList(4);
            var2.add(var0);
            var2.add(var1);
            var0 = constructor-impl(var2);
         }

         return var0;
      }
   }

   public static String toString_impl/* $FF was: toString-impl*/(Object var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append("InlineList(holder=");
      var1.append(var0);
      var1.append(')');
      return var1.toString();
   }

   public boolean equals(Object var1) {
      return equals-impl(this.holder, var1);
   }

   public int hashCode() {
      return hashCode-impl(this.holder);
   }

   public String toString() {
      return toString-impl(this.holder);
   }

   // $FF: synthetic method
   public final Object unbox_impl/* $FF was: unbox-impl*/() {
      return this.holder;
   }
}
