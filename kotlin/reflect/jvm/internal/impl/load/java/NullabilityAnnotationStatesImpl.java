package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNamesUtilKt;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;

public final class NullabilityAnnotationStatesImpl<T> implements NullabilityAnnotationStates<T> {
   private final MemoizedFunctionToNullable<FqName, T> cache;
   private final Map<FqName, T> states;
   private final LockBasedStorageManager storageManager;

   public NullabilityAnnotationStatesImpl(Map<FqName, ? extends T> var1) {
      Intrinsics.checkNotNullParameter(var1, "states");
      super();
      this.states = var1;
      LockBasedStorageManager var2 = new LockBasedStorageManager("Java nullability annotation states");
      this.storageManager = var2;
      MemoizedFunctionToNullable var3 = var2.createMemoizedFunctionWithNullableValues((Function1)(new Function1<FqName, T>(this) {
         final NullabilityAnnotationStatesImpl<T> this$0;

         {
            this.this$0 = var1;
         }

         public final T invoke(FqName var1) {
            Intrinsics.checkNotNullExpressionValue(var1, "it");
            return FqNamesUtilKt.findValueForMostSpecificFqname(var1, this.this$0.getStates());
         }
      }));
      Intrinsics.checkNotNullExpressionValue(var3, "storageManager.createMem…cificFqname(states)\n    }");
      this.cache = var3;
   }

   public T get(FqName var1) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      return this.cache.invoke(var1);
   }

   public final Map<FqName, T> getStates() {
      return this.states;
   }
}
