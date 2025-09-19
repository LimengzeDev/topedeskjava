package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.DispatchedContinuation;

@Metadata(
   d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0007\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\bH\u0000\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0018\u0010\u0005\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004¨\u0006\t"},
   d2 = {"classSimpleName", "", "", "getClassSimpleName", "(Ljava/lang/Object;)Ljava/lang/String;", "hexAddress", "getHexAddress", "toDebugString", "Lkotlin/coroutines/Continuation;", "kotlinx-coroutines-core"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class DebugStringsKt {
   public static final String getClassSimpleName(Object var0) {
      return var0.getClass().getSimpleName();
   }

   public static final String getHexAddress(Object var0) {
      return Integer.toHexString(System.identityHashCode(var0));
   }

   public static final String toDebugString(Continuation<?> var0) {
      String var5;
      if (var0 instanceof DispatchedContinuation) {
         var5 = var0.toString();
      } else {
         Object var1;
         StringBuilder var7;
         label38:
         try {
            Result.Companion var6 = Result.Companion;
            var7 = new StringBuilder();
            var7.append(var0);
            var7.append('@');
            var7.append(getHexAddress(var0));
            var1 = Result.constructor-impl(var7.toString());
         } catch (Throwable var4) {
            Result.Companion var2 = Result.Companion;
            var1 = Result.constructor-impl(ResultKt.createFailure(var4));
            break label38;
         }

         if (Result.exceptionOrNull-impl(var1) != null) {
            var7 = new StringBuilder();
            var7.append(var0.getClass().getName());
            var7.append('@');
            var7.append(getHexAddress(var0));
            var1 = var7.toString();
         }

         var5 = (String)var1;
      }

      return var5;
   }
}
