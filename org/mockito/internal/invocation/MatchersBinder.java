package org.mockito.internal.invocation;

import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.mockito.internal.exceptions.Reporter;
import org.mockito.internal.matchers.LocalizedMatcher;
import org.mockito.internal.progress.ArgumentMatcherStorage;
import org.mockito.invocation.Invocation;

public class MatchersBinder implements Serializable {
   private void validateMatchers(Invocation var1, List<LocalizedMatcher> var2) {
      if (!var2.isEmpty()) {
         int var4 = var2.size();
         int var3 = var1.getArguments().length;
         if (var3 != var4) {
            throw Reporter.invalidUseOfMatchers(var3, var2);
         }
      }

   }

   public InvocationMatcher bindMatchers(ArgumentMatcherStorage var1, Invocation var2) {
      List var3 = var1.pullLocalizedMatchers();
      this.validateMatchers(var2, var3);
      LinkedList var4 = new LinkedList();
      Iterator var5 = var3.iterator();

      while(var5.hasNext()) {
         var4.add(((LocalizedMatcher)var5.next()).getMatcher());
      }

      return new InvocationMatcher(var2, var4);
   }
}
