package org.mockito.internal.invocation;

import java.io.Serializable;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.mockito.ArgumentMatcher;
import org.mockito.internal.matchers.CapturesArguments;
import org.mockito.internal.reporting.PrintSettings;
import org.mockito.invocation.DescribedInvocation;
import org.mockito.invocation.Invocation;
import org.mockito.invocation.Location;
import org.mockito.invocation.MatchableInvocation;

public class InvocationMatcher implements MatchableInvocation, DescribedInvocation, Serializable {
   private final Invocation invocation;
   private final List<ArgumentMatcher<?>> matchers;

   public InvocationMatcher(Invocation var1) {
      this(var1, Collections.emptyList());
   }

   public InvocationMatcher(Invocation var1, List<ArgumentMatcher> var2) {
      this.invocation = var1;
      if (var2.isEmpty()) {
         this.matchers = var1.getArgumentsAsMatchers();
      } else {
         this.matchers = var2;
      }

   }

   private boolean argumentsMatch(Invocation var1) {
      return MatcherApplicationStrategy.getMatcherApplicationStrategyFor(var1, this.getMatchers()).forEachMatcherAndArgument(TypeSafeMatching.matchesTypeSafe());
   }

   private ArgumentMatcherAction captureArgument() {
      return new ArgumentMatcherAction(this) {
         final InvocationMatcher this$0;

         {
            this.this$0 = var1;
         }

         public boolean apply(ArgumentMatcher<?> var1, Object var2) {
            if (var1 instanceof CapturesArguments) {
               ((CapturesArguments)var1).captureFrom(var2);
            }

            return true;
         }
      };
   }

   public static List<InvocationMatcher> createFrom(List<Invocation> var0) {
      LinkedList var1 = new LinkedList();
      Iterator var2 = var0.iterator();

      while(var2.hasNext()) {
         var1.add(new InvocationMatcher((Invocation)var2.next()));
      }

      return var1;
   }

   public void captureArgumentsFrom(Invocation var1) {
      MatcherApplicationStrategy.getMatcherApplicationStrategyFor(var1, this.matchers).forEachMatcherAndArgument(this.captureArgument());
   }

   public Invocation getInvocation() {
      return this.invocation;
   }

   public Location getLocation() {
      return this.invocation.getLocation();
   }

   public List<ArgumentMatcher> getMatchers() {
      return this.matchers;
   }

   public Method getMethod() {
      return this.invocation.getMethod();
   }

   public boolean hasSameMethod(Invocation var1) {
      Method var2 = this.invocation.getMethod();
      Method var3 = var1.getMethod();
      return var2.getName() != null && var2.getName().equals(var3.getName()) ? Arrays.equals(var2.getParameterTypes(), var3.getParameterTypes()) : false;
   }

   public boolean hasSimilarMethod(Invocation var1) {
      if (!this.getMethod().getName().equals(var1.getMethod().getName())) {
         return false;
      } else if (var1.isVerified()) {
         return false;
      } else if (this.getInvocation().getMock() != var1.getMock()) {
         return false;
      } else {
         return this.hasSameMethod(var1) ? true : this.argumentsMatch(var1) ^ true;
      }
   }

   public boolean matches(Invocation var1) {
      boolean var2;
      if (this.invocation.getMock() == var1.getMock() && this.hasSameMethod(var1) && this.argumentsMatch(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public String toString() {
      return (new PrintSettings()).print(this.matchers, this.invocation);
   }
}
