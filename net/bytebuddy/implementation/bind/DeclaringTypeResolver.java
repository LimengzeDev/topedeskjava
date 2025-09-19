package net.bytebuddy.implementation.bind;

import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.type.TypeDescription;

public enum DeclaringTypeResolver implements MethodDelegationBinder.AmbiguityResolver {
   private static final DeclaringTypeResolver[] $VALUES;
   INSTANCE;

   static {
      DeclaringTypeResolver var0 = new DeclaringTypeResolver("INSTANCE", 0);
      INSTANCE = var0;
      $VALUES = new DeclaringTypeResolver[]{var0};
   }

   public MethodDelegationBinder.AmbiguityResolver.Resolution resolve(MethodDescription var1, MethodDelegationBinder.MethodBinding var2, MethodDelegationBinder.MethodBinding var3) {
      TypeDescription var4 = var2.getTarget().getDeclaringType().asErasure();
      TypeDescription var5 = var3.getTarget().getDeclaringType().asErasure();
      if (var4.equals(var5)) {
         return MethodDelegationBinder.AmbiguityResolver.Resolution.AMBIGUOUS;
      } else if (var4.isAssignableFrom(var5)) {
         return MethodDelegationBinder.AmbiguityResolver.Resolution.RIGHT;
      } else {
         return var4.isAssignableTo(var5) ? MethodDelegationBinder.AmbiguityResolver.Resolution.LEFT : MethodDelegationBinder.AmbiguityResolver.Resolution.AMBIGUOUS;
      }
   }
}
