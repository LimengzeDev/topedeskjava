package org.mockito.junit;

import java.lang.reflect.InvocationTargetException;
import org.junit.runner.Description;
import org.junit.runner.Runner;
import org.junit.runner.manipulation.Filter;
import org.junit.runner.manipulation.Filterable;
import org.junit.runner.manipulation.NoTestsRemainException;
import org.junit.runner.notification.RunNotifier;
import org.mockito.internal.runners.InternalRunner;
import org.mockito.internal.runners.RunnerFactory;
import org.mockito.internal.runners.StrictRunner;

public class MockitoJUnitRunner extends Runner implements Filterable {
   private final InternalRunner runner;

   public MockitoJUnitRunner(Class<?> var1) throws InvocationTargetException {
      this((InternalRunner)(new StrictRunner((new RunnerFactory()).createStrict(var1), var1)));
   }

   MockitoJUnitRunner(InternalRunner var1) {
      this.runner = var1;
   }

   public void filter(Filter var1) throws NoTestsRemainException {
      this.runner.filter(var1);
   }

   public Description getDescription() {
      return this.runner.getDescription();
   }

   public void run(RunNotifier var1) {
      this.runner.run(var1);
   }

   public static class Silent extends MockitoJUnitRunner {
      public Silent(Class<?> var1) throws InvocationTargetException {
         super((new RunnerFactory()).create(var1));
      }
   }

   public static class Strict extends MockitoJUnitRunner {
      public Strict(Class<?> var1) throws InvocationTargetException {
         super((InternalRunner)(new StrictRunner((new RunnerFactory()).createStrict(var1), var1)));
      }
   }

   public static class StrictStubs extends MockitoJUnitRunner {
      public StrictStubs(Class<?> var1) throws InvocationTargetException {
         super((InternalRunner)(new StrictRunner((new RunnerFactory()).createStrictStubs(var1), var1)));
      }
   }
}
