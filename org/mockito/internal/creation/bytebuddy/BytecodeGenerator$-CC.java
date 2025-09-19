package org.mockito.internal.creation.bytebuddy;

import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.matcher.ElementMatchers;

// $FF: synthetic class
public final class BytecodeGenerator$-CC {
   public static void $default$clearAllCaches(BytecodeGenerator var0) {
   }

   public static ElementMatcher<MethodDescription> isGroovyMethod(boolean var0) {
      ElementMatcher.Junction var1 = ElementMatchers.isDeclaredBy((ElementMatcher)ElementMatchers.named("groovy.lang.GroovyObjectSupport")).or(ElementMatchers.isAnnotatedWith((ElementMatcher)ElementMatchers.named("groovy.transform.Internal")));
      return var0 ? var1.or(ElementMatchers.named("$getStaticMetaClass").and(ElementMatchers.returns((ElementMatcher)ElementMatchers.named("groovy.lang.MetaClass")))) : var1;
   }
}
