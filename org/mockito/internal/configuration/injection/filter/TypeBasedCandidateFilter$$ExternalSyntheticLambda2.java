package org.mockito.internal.configuration.injection.filter;

import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.function.Predicate;

// $FF: synthetic class
public final class TypeBasedCandidateFilter$$ExternalSyntheticLambda2 implements Predicate {
   public final TypeBasedCandidateFilter f$0;
   public final Type f$1;
   public final Field f$2;

   // $FF: synthetic method
   public TypeBasedCandidateFilter$$ExternalSyntheticLambda2(TypeBasedCandidateFilter var1, Type var2, Field var3) {
      this.f$0 = var1;
      this.f$1 = var2;
      this.f$2 = var3;
   }

   public final boolean test(Object var1) {
      return this.f$0.lambda$recurseOnTypeArguments$2$org-mockito-internal-configuration-injection-filter-TypeBasedCandidateFilter(this.f$1, this.f$2, (Type)var1);
   }
}
