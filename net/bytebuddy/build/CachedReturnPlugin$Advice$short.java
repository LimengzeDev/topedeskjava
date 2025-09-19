package net.bytebuddy.build;

import net.bytebuddy.asm.Advice;

class CachedReturnPlugin$Advice$short {
   private CachedReturnPlugin$Advice$short() {
      throw new UnsupportedOperationException("This class is merely an advice template and should not be instantiated");
   }

   @Advice.OnMethodEnter(
      skipOn = Advice.OnNonDefaultValue.class
   )
   protected static short enter(@CachedReturnPlugin.CacheField short var0) {
      return var0;
   }

   @Advice.OnMethodExit
   protected static void exit(@Advice.Return(readOnly = false) short var0, @CachedReturnPlugin.CacheField short var1) {
   }
}
