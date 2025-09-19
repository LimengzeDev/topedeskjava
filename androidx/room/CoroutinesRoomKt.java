package androidx.room;

import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;

@Metadata(
   d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\f\u0010\u0005\u001a\u00020\u0001*\u00020\u0002H\u0007\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"},
   d2 = {"transactionDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "Landroidx/room/RoomDatabase;", "getTransactionDispatcher", "(Landroidx/room/RoomDatabase;)Lkotlinx/coroutines/CoroutineDispatcher;", "getQueryDispatcher", "room-ktx_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class CoroutinesRoomKt {
   public static final CoroutineDispatcher getQueryDispatcher(RoomDatabase var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Map var3 = var0.getBackingFieldMap();
      Intrinsics.checkNotNullExpressionValue(var3, "backingFieldMap");
      Object var2 = var3.get("QueryDispatcher");
      Object var1 = var2;
      if (var2 == null) {
         Executor var4 = var0.getQueryExecutor();
         Intrinsics.checkNotNullExpressionValue(var4, "queryExecutor");
         var1 = ExecutorsKt.from(var4);
         var3.put("QueryDispatcher", var1);
      }

      Objects.requireNonNull(var1, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
      return (CoroutineDispatcher)var1;
   }

   public static final CoroutineDispatcher getTransactionDispatcher(RoomDatabase var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Map var3 = var0.getBackingFieldMap();
      Intrinsics.checkNotNullExpressionValue(var3, "backingFieldMap");
      Object var2 = var3.get("TransactionDispatcher");
      Object var1 = var2;
      if (var2 == null) {
         Executor var4 = var0.getTransactionExecutor();
         Intrinsics.checkNotNullExpressionValue(var4, "transactionExecutor");
         var1 = ExecutorsKt.from(var4);
         var3.put("TransactionDispatcher", var1);
      }

      Objects.requireNonNull(var1, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
      return (CoroutineDispatcher)var1;
   }
}
