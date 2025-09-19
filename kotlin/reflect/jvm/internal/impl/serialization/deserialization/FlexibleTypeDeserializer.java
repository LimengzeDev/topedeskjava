package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

public interface FlexibleTypeDeserializer {
   KotlinType create(ProtoBuf.Type var1, String var2, SimpleType var3, SimpleType var4);

   public static final class ThrowException implements FlexibleTypeDeserializer {
      public static final ThrowException INSTANCE = new ThrowException();

      private ThrowException() {
      }

      public KotlinType create(ProtoBuf.Type var1, String var2, SimpleType var3, SimpleType var4) {
         Intrinsics.checkNotNullParameter(var1, "proto");
         Intrinsics.checkNotNullParameter(var2, "flexibleId");
         Intrinsics.checkNotNullParameter(var3, "lowerBound");
         Intrinsics.checkNotNullParameter(var4, "upperBound");
         throw new IllegalArgumentException("This method should not be used.");
      }
   }
}
