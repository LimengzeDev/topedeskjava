package org.mockito.internal.invocation;

import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.mockito.ArgumentMatcher;

public class TypeSafeMatching implements ArgumentMatcherAction {
   private static final ArgumentMatcherAction TYPE_SAFE_MATCHING_ACTION = new TypeSafeMatching();
   private static final ConcurrentMap<Class<?>, Class<?>> argumentTypeCache = new ConcurrentHashMap();

   private TypeSafeMatching() {
   }

   private static Class<?> getArgumentType(ArgumentMatcher<?> var0) {
      Class var2 = var0.getClass();
      ConcurrentMap var1 = argumentTypeCache;
      Class var3 = (Class)var1.get(var2);
      return var3 != null ? var3 : (Class)var1.computeIfAbsent(var2, new TypeSafeMatching$$ExternalSyntheticLambda0(var0));
   }

   private static Class<?> getArgumentTypeUncached(ArgumentMatcher<?> var0) {
      Method[] var4 = var0.getClass().getMethods();
      int var2 = var4.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         Method var3 = var4[var1];
         if (isMatchesMethod(var3)) {
            return var3.getParameterTypes()[0];
         }
      }

      StringBuilder var5 = new StringBuilder();
      var5.append("Method 'matches(T)' not found in ArgumentMatcher: ");
      var5.append(var0);
      var5.append(" !\r\n Please file a bug with this stack trace at: https://github.com/mockito/mockito/issues/new ");
      throw new NoSuchMethodError(var5.toString());
   }

   private static boolean isCompatible(ArgumentMatcher<?> var0, Object var1) {
      return var1 == null ? true : getArgumentType(var0).isInstance(var1);
   }

   private static boolean isMatchesMethod(Method var0) {
      if (var0.getParameterTypes().length != 1) {
         return false;
      } else {
         return var0.isBridge() ? false : "matches".equals(var0.getName());
      }
   }

   // $FF: synthetic method
   static Class lambda$getArgumentType$0(ArgumentMatcher var0, Class var1) {
      return getArgumentTypeUncached(var0);
   }

   public static ArgumentMatcherAction matchesTypeSafe() {
      return TYPE_SAFE_MATCHING_ACTION;
   }

   public boolean apply(ArgumentMatcher var1, Object var2) {
      boolean var3;
      if (isCompatible(var1, var2) && var1.matches(var2)) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }
}
