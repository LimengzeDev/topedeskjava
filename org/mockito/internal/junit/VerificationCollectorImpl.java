package org.mockito.internal.junit;

import org.junit.runner.Description;
import org.junit.runners.model.Statement;
import org.mockito.exceptions.base.MockitoAssertionError;
import org.mockito.internal.progress.MockingProgressImpl;
import org.mockito.internal.progress.ThreadSafeMockingProgress;
import org.mockito.internal.verification.api.VerificationData;
import org.mockito.junit.VerificationCollector;
import org.mockito.verification.VerificationMode;
import org.mockito.verification.VerificationStrategy;

public class VerificationCollectorImpl implements VerificationCollector {
   private StringBuilder builder;
   private int numberOfFailures;

   public VerificationCollectorImpl() {
      this.resetBuilder();
   }

   private void append(String var1) {
      ++this.numberOfFailures;
      StringBuilder var2 = this.builder;
      var2.append('\n');
      var2.append(this.numberOfFailures);
      var2.append(". ");
      var2.append(var1.trim());
      var2.append('\n');
   }

   private void resetBuilder() {
      StringBuilder var1 = new StringBuilder();
      var1.append("There were multiple verification failures:");
      this.builder = var1;
      this.numberOfFailures = 0;
   }

   public Statement apply(Statement var1, Description var2) {
      return new Statement(this, var1) {
         final VerificationCollectorImpl this$0;
         final Statement val$base;

         {
            this.this$0 = var1;
            this.val$base = var2;
         }

         public void evaluate() throws Throwable {
            try {
               this.this$0.assertLazily();
               this.val$base.evaluate();
               this.this$0.collectAndReport();
            } finally {
               ThreadSafeMockingProgress.mockingProgress().setVerificationStrategy(MockingProgressImpl.getDefaultVerificationStrategy());
            }

         }
      };
   }

   public VerificationCollector assertLazily() {
      ThreadSafeMockingProgress.mockingProgress().setVerificationStrategy(new VerificationStrategy(this) {
         final VerificationCollectorImpl this$0;

         {
            this.this$0 = var1;
         }

         public VerificationMode maybeVerifyLazily(VerificationMode var1) {
            return this.this$0.new VerificationWrapper(this.this$0, var1, (VerificationCollectorImpl$VerificationWrapper-IA)null);
         }
      });
      return this;
   }

   public void collectAndReport() throws MockitoAssertionError {
      ThreadSafeMockingProgress.mockingProgress().setVerificationStrategy(MockingProgressImpl.getDefaultVerificationStrategy());
      if (this.numberOfFailures > 0) {
         String var1 = this.builder.toString();
         this.resetBuilder();
         throw new MockitoAssertionError(var1);
      }
   }

   private class VerificationWrapper implements VerificationMode {
      private final VerificationMode delegate;
      final VerificationCollectorImpl this$0;

      private VerificationWrapper(VerificationCollectorImpl var1, VerificationMode var2) {
         this.this$0 = var1;
         this.delegate = var2;
      }

      // $FF: synthetic method
      VerificationWrapper(VerificationCollectorImpl var1, VerificationMode var2, VerificationCollectorImpl$VerificationWrapper-IA var3) {
         this(var1, var2);
      }

      public VerificationMode description(String var1) {
         throw new IllegalStateException("Should not fail in this mode");
      }

      public void verify(VerificationData var1) {
         try {
            this.delegate.verify(var1);
         } catch (AssertionError var2) {
            this.this$0.append(var2.getMessage());
         }

      }
   }
}
