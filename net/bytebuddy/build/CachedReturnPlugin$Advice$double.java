package net.bytebuddy.build;

import net.bytebuddy.asm.Advice;

class CachedReturnPlugin$Advice$double {
   private CachedReturnPlugin$Advice$double() {
      throw new UnsupportedOperationException("This class is merely an advice template and should not be instantiated");
   }

   @Advice.OnMethodEnter(
      skipOn = Advice.OnNonDefaultValue.class
   )
   protected static double enter(@CachedReturnPlugin.CacheField double var0) {
      return var0;
   }

   @Advice.OnMethodExit
   protected static void exit(@Advice.Return(readOnly = false) double var0, @CachedReturnPlugin.CacheField double var2) {
   }
}
