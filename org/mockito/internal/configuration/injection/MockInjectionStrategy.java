package org.mockito.internal.configuration.injection;

import java.lang.reflect.Field;
import java.util.Set;

public abstract class MockInjectionStrategy {
   private MockInjectionStrategy nextStrategy;

   public static MockInjectionStrategy nop() {
      return new MockInjectionStrategy() {
         protected boolean processInjection(Field var1, Object var2, Set<Object> var3) {
            return false;
         }
      };
   }

   private boolean relayProcessToNextStrategy(Field var1, Object var2, Set<Object> var3) {
      MockInjectionStrategy var5 = this.nextStrategy;
      boolean var4;
      if (var5 != null && var5.process(var1, var2, var3)) {
         var4 = true;
      } else {
         var4 = false;
      }

      return var4;
   }

   public boolean process(Field var1, Object var2, Set<Object> var3) {
      return this.processInjection(var1, var2, var3) ? true : this.relayProcessToNextStrategy(var1, var2, var3);
   }

   protected abstract boolean processInjection(Field var1, Object var2, Set<Object> var3);

   public MockInjectionStrategy thenTry(MockInjectionStrategy var1) {
      MockInjectionStrategy var2 = this.nextStrategy;
      if (var2 != null) {
         var2.thenTry(var1);
      } else {
         this.nextStrategy = var1;
      }

      return var1;
   }
}
