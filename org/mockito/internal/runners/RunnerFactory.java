package org.mockito.internal.runners;

import java.lang.reflect.InvocationTargetException;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.internal.configuration.plugins.Plugins;
import org.mockito.internal.junit.MismatchReportingTestListener;
import org.mockito.internal.junit.MockitoTestListener;
import org.mockito.internal.junit.NoOpTestListener;
import org.mockito.internal.junit.StrictStubsRunnerTestListener;
import org.mockito.internal.runners.util.RunnerProvider;
import org.mockito.internal.runners.util.TestMethodsFinder;
import org.mockito.internal.util.Supplier;

public class RunnerFactory {
   public InternalRunner create(Class<?> var1) throws InvocationTargetException {
      return this.create(var1, new Supplier<MockitoTestListener>(this) {
         final RunnerFactory this$0;

         {
            this.this$0 = var1;
         }

         public MockitoTestListener get() {
            return new NoOpTestListener();
         }
      });
   }

   public InternalRunner create(Class<?> var1, Supplier<MockitoTestListener> var2) throws InvocationTargetException {
      InvocationTargetException var9;
      try {
         try {
            RunnerProvider var11 = new RunnerProvider();
            InternalRunner var10 = var11.newInstance("org.mockito.internal.runners.DefaultInternalRunner", var1, var2);
            return var10;
         } catch (InvocationTargetException var6) {
            var9 = var6;
         }
      } catch (Throwable var7) {
         throw new MockitoException("\n\nMockitoRunner can only be used with JUnit 4.5 or higher.\nYou can upgrade your JUnit version or write your own Runner (please consider contributing your runner to the Mockito community).\nBear in mind that you can still enjoy all features of the framework without using runners (they are completely optional).\nIf you get this error despite using JUnit 4.5 or higher, then please open an issue on GitHub.\n", var7);
      }

      if (!TestMethodsFinder.hasTestMethods(var1)) {
         String var3 = var1.getSimpleName();
         StringBuilder var8 = new StringBuilder();
         var8.append("\n\nNo tests found in ");
         var8.append(var3);
         var8.append("\nIs the method annotated with @Test?\nIs the method public?\n");
         throw new MockitoException(var8.toString(), var9);
      } else {
         throw var9;
      }
   }

   public InternalRunner createStrict(Class<?> var1) throws InvocationTargetException {
      return this.create(var1, new Supplier<MockitoTestListener>(this) {
         final RunnerFactory this$0;

         {
            this.this$0 = var1;
         }

         public MockitoTestListener get() {
            return new MismatchReportingTestListener(Plugins.getMockitoLogger());
         }
      });
   }

   public InternalRunner createStrictStubs(Class<?> var1) throws InvocationTargetException {
      return this.create(var1, new Supplier<MockitoTestListener>(this) {
         final RunnerFactory this$0;

         {
            this.this$0 = var1;
         }

         public MockitoTestListener get() {
            return new StrictStubsRunnerTestListener();
         }
      });
   }
}
