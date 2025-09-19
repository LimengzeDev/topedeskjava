package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.collections.MapsKt;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public interface NullabilityAnnotationStates<T> {
   Companion Companion = NullabilityAnnotationStates.Companion.$$INSTANCE;

   T get(FqName var1);

   public static final class Companion {
      static final Companion $$INSTANCE = new Companion();
      private static final NullabilityAnnotationStates EMPTY = (NullabilityAnnotationStates)(new NullabilityAnnotationStatesImpl(MapsKt.emptyMap()));

      private Companion() {
      }

      public final NullabilityAnnotationStates getEMPTY() {
         return EMPTY;
      }
   }
}
