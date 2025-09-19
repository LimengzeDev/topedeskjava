package net.bytebuddy.build;

import net.bytebuddy.asm.Advice;

class CachedReturnPlugin$Advice$long {
   private CachedReturnPlugin$Advice$long() {
      throw new UnsupportedOperationException("This class is merely an advice template and should not be instantiated");
   }

   @Advice.OnMethodEnter(
      skipOn = Advice.OnNonDefaultValue.class
   )
   protected static long enter(@CachedReturnPlugin.CacheField long var0) {
      return var0;
   }

   @Advice.OnMethodExit
   protected static void exit(@Advice.Return(readOnly = false) long var0, @CachedReturnPlugin.CacheField long var2) {
   }
}
