package net.bytebuddy.implementation.bind;

import net.bytebuddy.description.method.MethodDescription;

public enum MethodNameEqualityResolver implements MethodDelegationBinder.AmbiguityResolver {
   private static final MethodNameEqualityResolver[] $VALUES;
   INSTANCE;

   static {
      MethodNameEqualityResolver var0 = new MethodNameEqualityResolver("INSTANCE", 0);
      INSTANCE = var0;
      $VALUES = new MethodNameEqualityResolver[]{var0};
   }

   public MethodDelegationBinder.AmbiguityResolver.Resolution resolve(MethodDescription var1, MethodDelegationBinder.MethodBinding var2, MethodDelegationBinder.MethodBinding var3) {
      boolean var4 = var2.getTarget().getName().equals(var1.getName());
      if (var3.getTarget().getName().equals(var1.getName()) ^ var4) {
         MethodDelegationBinder.AmbiguityResolver.Resolution var5;
         if (var4) {
            var5 = MethodDelegationBinder.AmbiguityResolver.Resolution.LEFT;
         } else {
            var5 = MethodDelegationBinder.AmbiguityResolver.Resolution.RIGHT;
         }

         return var5;
      } else {
         return MethodDelegationBinder.AmbiguityResolver.Resolution.AMBIGUOUS;
      }
   }
}
