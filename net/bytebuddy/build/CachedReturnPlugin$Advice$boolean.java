package net.bytebuddy.build;

import net.bytebuddy.asm.Advice;

class CachedReturnPlugin$Advice$boolean {
   private CachedReturnPlugin$Advice$boolean() {
      throw new UnsupportedOperationException("This class is merely an advice template and should not be instantiated");
   }

   @Advice.OnMethodEnter(
      skipOn = Advice.OnNonDefaultValue.class
   )
   protected static boolean enter(@CachedReturnPlugin.CacheField boolean var0) {
      return var0;
   }

   @Advice.OnMethodExit
   protected static void exit(@Advice.Return(readOnly = false) boolean var0, @CachedReturnPlugin.CacheField boolean var1) {
   }
}
