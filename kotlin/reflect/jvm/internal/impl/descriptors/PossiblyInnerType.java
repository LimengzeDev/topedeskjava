package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;

public final class PossiblyInnerType {
   private final List<TypeProjection> arguments;
   private final ClassifierDescriptorWithTypeParameters classifierDescriptor;
   private final PossiblyInnerType outerType;

   public PossiblyInnerType(ClassifierDescriptorWithTypeParameters var1, List<? extends TypeProjection> var2, PossiblyInnerType var3) {
      Intrinsics.checkNotNullParameter(var1, "classifierDescriptor");
      Intrinsics.checkNotNullParameter(var2, "arguments");
      super();
      this.classifierDescriptor = var1;
      this.arguments = var2;
      this.outerType = var3;
   }

   public final List<TypeProjection> getArguments() {
      return this.arguments;
   }

   public final ClassifierDescriptorWithTypeParameters getClassifierDescriptor() {
      return this.classifierDescriptor;
   }

   public final PossiblyInnerType getOuterType() {
      return this.outerType;
   }
}
