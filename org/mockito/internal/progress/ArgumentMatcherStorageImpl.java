package org.mockito.internal.progress;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;
import org.mockito.ArgumentMatcher;
import org.mockito.internal.exceptions.Reporter;
import org.mockito.internal.matchers.And;
import org.mockito.internal.matchers.LocalizedMatcher;
import org.mockito.internal.matchers.Not;
import org.mockito.internal.matchers.Or;

public class ArgumentMatcherStorageImpl implements ArgumentMatcherStorage {
   private static final int ONE_SUB_MATCHER = 1;
   private static final int TWO_SUB_MATCHERS = 2;
   private final Stack<LocalizedMatcher> matcherStack = new Stack();

   private void assertStateFor(String var1, int var2) {
      if (!this.matcherStack.isEmpty()) {
         if (this.matcherStack.size() < var2) {
            throw Reporter.incorrectUseOfAdditionalMatchers(var1, var2, this.resetStack());
         }
      } else {
         throw Reporter.reportNoSubMatchersFound(var1);
      }
   }

   private ArgumentMatcher<?> popMatcher() {
      return ((LocalizedMatcher)this.matcherStack.pop()).getMatcher();
   }

   private List<LocalizedMatcher> resetStack() {
      ArrayList var1 = new ArrayList(this.matcherStack);
      this.reset();
      return var1;
   }

   public List<LocalizedMatcher> pullLocalizedMatchers() {
      return this.matcherStack.isEmpty() ? Collections.emptyList() : this.resetStack();
   }

   public void reportAnd() {
      this.assertStateFor("And(?)", 2);
      this.reportMatcher(new And(this.popMatcher(), this.popMatcher()));
   }

   public void reportMatcher(ArgumentMatcher<?> var1) {
      this.matcherStack.push(new LocalizedMatcher(var1));
   }

   public void reportNot() {
      this.assertStateFor("Not(?)", 1);
      this.reportMatcher(new Not(this.popMatcher()));
   }

   public void reportOr() {
      this.assertStateFor("Or(?)", 2);
      this.reportMatcher(new Or(this.popMatcher(), this.popMatcher()));
   }

   public void reset() {
      this.matcherStack.clear();
   }

   public void validateState() {
      if (!this.matcherStack.isEmpty()) {
         throw Reporter.misplacedArgumentMatcher(this.resetStack());
      }
   }
}
