package kotlin.reflect.jvm.internal.impl.types.extensions;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributeTranslator;

public final class TypeAttributeTranslators {
   private final List<TypeAttributeTranslator> translators;

   public TypeAttributeTranslators(List<? extends TypeAttributeTranslator> var1) {
      Intrinsics.checkNotNullParameter(var1, "translators");
      super();
      this.translators = var1;
   }

   public final List<TypeAttributeTranslator> getTranslators() {
      return this.translators;
   }
}
