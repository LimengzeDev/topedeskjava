package org.mockito.internal.configuration.injection;

import java.lang.reflect.Field;
import java.util.function.Predicate;

// $FF: synthetic class
public final class PropertyAndSetterInjection$$ExternalSyntheticLambda0 implements Predicate {
   public static final PropertyAndSetterInjection$$ExternalSyntheticLambda0 INSTANCE = new PropertyAndSetterInjection$$ExternalSyntheticLambda0();

   // $FF: synthetic method
   private PropertyAndSetterInjection$$ExternalSyntheticLambda0() {
   }

   public final boolean test(Object var1) {
      return PropertyAndSetterInjection.lambda$orderedInstanceFieldsFrom$0((Field)var1);
   }
}
