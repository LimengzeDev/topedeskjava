package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ArrayValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public final class DeserializedArrayValue extends ArrayValue {
   private final KotlinType type;

   public DeserializedArrayValue(List<? extends ConstantValue<?>> var1, KotlinType var2) {
      Intrinsics.checkNotNullParameter(var1, "value");
      Intrinsics.checkNotNullParameter(var2, "type");
      super(var1, (Function1)(new Function1<ModuleDescriptor, KotlinType>(var2) {
         final KotlinType $type;

         {
            this.$type = var1;
         }

         public final KotlinType invoke(ModuleDescriptor var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            return this.$type;
         }
      }));
      this.type = var2;
   }

   public final KotlinType getType() {
      return this.type;
   }
}
