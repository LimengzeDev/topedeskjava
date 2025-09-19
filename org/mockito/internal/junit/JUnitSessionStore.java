package org.mockito.internal.junit;

import org.junit.runners.model.Statement;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.mockito.MockitoSession;
import org.mockito.internal.session.MockitoSessionLoggerAdapter;
import org.mockito.plugins.MockitoLogger;
import org.mockito.quality.Strictness;

class JUnitSessionStore {
   private final MockitoLogger logger;
   private MockitoSession session;
   protected Strictness strictness;

   JUnitSessionStore(MockitoLogger var1, Strictness var2) {
      this.logger = var1;
      this.strictness = var2;
   }

   Statement createStatement(Statement var1, String var2, Object var3) {
      return new Statement(this, var2, var3, var1) {
         final JUnitSessionStore this$0;
         final Statement val$base;
         final String val$methodName;
         final Object val$target;

         {
            this.this$0 = var1;
            this.val$methodName = var2;
            this.val$target = var3;
            this.val$base = var4;
         }

         private Throwable evaluateSafely(Statement var1) {
            try {
               var1.evaluate();
               return null;
            } catch (Throwable var3) {
               return var3;
            }
         }

         public void evaluate() throws Throwable {
            AutoCloseable var1;
            if (this.this$0.session == null) {
               this.this$0.session = Mockito.mockitoSession().name(this.val$methodName).strictness(this.this$0.strictness).logger(new MockitoSessionLoggerAdapter(this.this$0.logger)).initMocks(this.val$target).startMocking();
               var1 = null;
            } else {
               var1 = MockitoAnnotations.openMocks(this.val$target);
            }

            Throwable var2 = this.evaluateSafely(this.val$base);
            this.this$0.session.finishMocking(var2);
            if (var1 != null) {
               var1.close();
            }

            if (var2 != null) {
               throw var2;
            }
         }
      };
   }

   void setStrictness(Strictness var1) {
      this.strictness = var1;
      MockitoSession var2 = this.session;
      if (var2 != null) {
         var2.setStrictness(var1);
      }

   }
}
