package kotlinx.coroutines;

import kotlin.Metadata;
import kotlinx.coroutines.internal.LimitedDispatcherKt;

@Metadata(
   d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\n\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0005R\u0012\u0010\u0003\u001a\u00020\u0000X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\f"},
   d2 = {"Lkotlinx/coroutines/MainCoroutineDispatcher;", "Lkotlinx/coroutines/CoroutineDispatcher;", "()V", "immediate", "getImmediate", "()Lkotlinx/coroutines/MainCoroutineDispatcher;", "limitedParallelism", "parallelism", "", "toString", "", "toStringInternalImpl", "kotlinx-coroutines-core"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public abstract class MainCoroutineDispatcher extends CoroutineDispatcher {
   public abstract MainCoroutineDispatcher getImmediate();

   public CoroutineDispatcher limitedParallelism(int var1) {
      LimitedDispatcherKt.checkParallelism(var1);
      return (CoroutineDispatcher)this;
   }

   public String toString() {
      String var2 = this.toStringInternalImpl();
      String var1 = var2;
      if (var2 == null) {
         StringBuilder var3 = new StringBuilder();
         var3.append(DebugStringsKt.getClassSimpleName(this));
         var3.append('@');
         var3.append(DebugStringsKt.getHexAddress(this));
         var1 = var3.toString();
      }

      return var1;
   }

   protected final String toStringInternalImpl() {
      MainCoroutineDispatcher var1 = Dispatchers.getMain();
      if (this == var1) {
         return "Dispatchers.Main";
      } else {
         try {
            var1 = var1.getImmediate();
         } catch (UnsupportedOperationException var2) {
            var1 = (MainCoroutineDispatcher)null;
            var1 = null;
         }

         return this == var1 ? "Dispatchers.Main.immediate" : null;
      }
   }
}
