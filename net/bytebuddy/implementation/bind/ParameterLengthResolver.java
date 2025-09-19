package net.bytebuddy.implementation.bind;

import net.bytebuddy.description.method.MethodDescription;

public enum ParameterLengthResolver implements MethodDelegationBinder.AmbiguityResolver {
   private static final ParameterLengthResolver[] $VALUES;
   INSTANCE;

   static {
      ParameterLengthResolver var0 = new ParameterLengthResolver("INSTANCE", 0);
      INSTANCE = var0;
      $VALUES = new ParameterLengthResolver[]{var0};
   }

   public MethodDelegationBinder.AmbiguityResolver.Resolution resolve(MethodDescription var1, MethodDelegationBinder.MethodBinding var2, MethodDelegationBinder.MethodBinding var3) {
      int var5 = var2.getTarget().getParameters().size();
      int var4 = var3.getTarget().getParameters().size();
      if (var5 == var4) {
         return MethodDelegationBinder.AmbiguityResolver.Resolution.AMBIGUOUS;
      } else {
         return var5 < var4 ? MethodDelegationBinder.AmbiguityResolver.Resolution.RIGHT : MethodDelegationBinder.AmbiguityResolver.Resolution.LEFT;
      }
   }
}
