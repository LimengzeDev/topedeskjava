package org.mockito.internal.invocation;

import java.util.List;
import org.mockito.ArgumentMatcher;
import org.mockito.invocation.Invocation;

public class MatcherApplicationStrategy {
   private final Invocation invocation;
   private final List<? extends ArgumentMatcher<?>> matchers;

   private MatcherApplicationStrategy(Invocation var1, List<? extends ArgumentMatcher<?>> var2) {
      this.invocation = var1;
      this.matchers = var2;
   }

   private boolean argsMatch(Object[] var1, List<? extends ArgumentMatcher<?>> var2, ArgumentMatcherAction var3) {
      for(int var4 = 0; var4 < var1.length; ++var4) {
         if (!var3.apply((ArgumentMatcher)var2.get(var4), var1[var4])) {
            return false;
         }
      }

      return true;
   }

   public static MatcherApplicationStrategy getMatcherApplicationStrategyFor(Invocation var0, List<? extends ArgumentMatcher<?>> var1) {
      return new MatcherApplicationStrategy(var0, var1);
   }

   private Class<?> lastMatcherType() {
      List var1 = this.matchers;
      return ((ArgumentMatcher)var1.get(var1.size() - 1)).type();
   }

   private Class<?> lastParameterType() {
      Class[] var1 = this.invocation.getMethod().getParameterTypes();
      return var1[var1.length - 1];
   }

   public boolean forEachMatcherAndArgument(ArgumentMatcherAction var1) {
      boolean var2;
      if (this.invocation.getMethod().isVarArgs() && this.invocation.getRawArguments().length == this.matchers.size()) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2) {
         Class var3 = this.lastMatcherType();
         if (this.lastParameterType().isAssignableFrom(var3)) {
            return this.argsMatch(this.invocation.getRawArguments(), this.matchers, var1);
         }
      }

      return this.invocation.getArguments().length == this.matchers.size() ? this.argsMatch(this.invocation.getArguments(), this.matchers, var1) : false;
   }
}
