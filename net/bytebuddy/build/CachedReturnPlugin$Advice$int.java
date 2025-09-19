package net.bytebuddy.build;

import net.bytebuddy.asm.Advice;

class CachedReturnPlugin$Advice$int {
   private CachedReturnPlugin$Advice$int() {
      throw new UnsupportedOperationException("This class is merely an advice template and should not be instantiated");
   }

   @Advice.OnMethodEnter(
      skipOn = Advice.OnNonDefaultValue.class
   )
   protected static int enter(@CachedReturnPlugin.CacheField int var0) {
      return var0;
   }

   @Advice.OnMethodExit
   protected static void exit(@Advice.Return(readOnly = false) int var0, @CachedReturnPlugin.CacheField int var1) {
   }
}
