package net.bytebuddy.build;

import net.bytebuddy.asm.Advice;
import net.bytebuddy.implementation.bytecode.assign.Assigner;

class CachedReturnPlugin$Advice$Object {
   private CachedReturnPlugin$Advice$Object() {
      throw new UnsupportedOperationException("This class is merely an advice template and should not be instantiated");
   }

   @Advice.OnMethodEnter(
      skipOn = Advice.OnNonDefaultValue.class
   )
   protected static Object enter(@CachedReturnPlugin.CacheField Object var0) {
      return var0;
   }

   @Advice.OnMethodExit
   protected static void exit(@Advice.Return(readOnly = false,typing = Assigner.Typing.DYNAMIC) Object var0, @CachedReturnPlugin.CacheField Object var1) {
   }
}
