package org.mockito.internal.runners;

import org.junit.runner.Description;
import org.junit.runner.manipulation.Filter;
import org.junit.runner.manipulation.NoTestsRemainException;
import org.junit.runner.notification.Failure;
import org.junit.runner.notification.RunListener;
import org.junit.runner.notification.RunNotifier;
import org.junit.runners.BlockJUnit4ClassRunner;
import org.junit.runners.model.FrameworkMethod;
import org.junit.runners.model.InitializationError;
import org.junit.runners.model.Statement;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.mockito.internal.junit.DefaultTestFinishedEvent;
import org.mockito.internal.junit.MockitoTestListener;
import org.mockito.internal.util.Supplier;

public class DefaultInternalRunner implements InternalRunner {
   private final BlockJUnit4ClassRunner runner;

   public DefaultInternalRunner(Class<?> var1, Supplier<MockitoTestListener> var2) throws InitializationError {
      this.runner = new BlockJUnit4ClassRunner(this, var1, var2) {
         private MockitoTestListener mockitoTestListener;
         public Object target;
         final DefaultInternalRunner this$0;
         final Supplier val$listenerSupplier;

         {
            this.this$0 = var1;
            this.val$listenerSupplier = var3;
         }

         public void run(RunNotifier var1) {
            var1.addListener(new RunListener(this, var1) {
               Throwable failure;
               final <undefinedtype> this$1;
               final RunNotifier val$notifier;

               {
                  this.this$1 = var1;
                  this.val$notifier = var2;
               }

               public void testFailure(Failure var1) throws Exception {
                  this.failure = var1.getException();
               }

               public void testFinished(Description var1) throws Exception {
                  try {
                     if (this.this$1.mockitoTestListener != null) {
                        Mockito.framework().removeListener(this.this$1.mockitoTestListener);
                        MockitoTestListener var3 = this.this$1.mockitoTestListener;
                        DefaultTestFinishedEvent var2 = new DefaultTestFinishedEvent(this.this$1.target, var1.getMethodName(), this.failure);
                        var3.testFinished(var2);
                        this.this$1.mockitoTestListener = null;
                     }

                     Mockito.validateMockitoUsage();
                  } catch (Throwable var5) {
                     this.val$notifier.fireTestFailure(new Failure(var1, var5));
                     return;
                  }

               }
            });
            super.run(var1);
         }

         protected Statement withBefores(FrameworkMethod var1, Object var2, Statement var3) {
            this.target = var2;
            return new Statement(this, var2, super.withBefores(var1, var2, var3)) {
               final <undefinedtype> this$1;
               final Statement val$base;
               final Object val$target;

               {
                  this.this$1 = var1;
                  this.val$target = var2;
                  this.val$base = var3;
               }

               public void evaluate() throws Throwable {
                  AutoCloseable var5;
                  if (this.this$1.mockitoTestListener == null) {
                     <undefinedtype> var1 = this.this$1;
                     var1.mockitoTestListener = (MockitoTestListener)var1.val$listenerSupplier.get();
                     Mockito.framework().addListener(this.this$1.mockitoTestListener);
                     var5 = MockitoAnnotations.openMocks(this.val$target);
                  } else {
                     var5 = null;
                  }

                  try {
                     this.val$base.evaluate();
                  } finally {
                     if (var5 != null) {
                        var5.close();
                     }

                  }

               }
            };
         }
      };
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
}
