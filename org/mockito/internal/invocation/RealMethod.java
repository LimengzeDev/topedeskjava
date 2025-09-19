package org.mockito.internal.invocation;

import java.io.Serializable;
import java.util.concurrent.Callable;
import org.mockito.internal.exceptions.stacktrace.ConditionalStackTraceFilter;
import org.mockito.invocation.InvocationFactory;

public interface RealMethod extends Serializable {
   Object invoke() throws Throwable;

   boolean isInvokable();

   public static class FromBehavior implements RealMethod {
      private final InvocationFactory.RealMethodBehavior<?> behavior;

      FromBehavior(InvocationFactory.RealMethodBehavior<?> var1) {
         this.behavior = var1;
      }

      public Object invoke() throws Throwable {
         try {
            Object var1 = this.behavior.call();
            return var1;
         } catch (Throwable var3) {
            (new ConditionalStackTraceFilter()).filter(var3);
            throw var3;
         }
      }

      public boolean isInvokable() {
         return true;
      }
   }

   public static class FromCallable extends FromBehavior implements RealMethod {
      public FromCallable(Callable<?> var1) {
         super(new InvocationFactory.RealMethodBehavior(var1) {
            final Callable val$callable;

            {
               this.val$callable = var1;
            }

            public Object call() throws Throwable {
               return this.val$callable.call();
            }
         });
      }
   }

   public static enum IsIllegal implements RealMethod {
      private static final IsIllegal[] $VALUES;
      INSTANCE;

      static {
         IsIllegal var0 = new IsIllegal("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new IsIllegal[]{var0};
      }

      public Object invoke() {
         throw new IllegalStateException();
      }

      public boolean isInvokable() {
         return false;
      }
   }
}
