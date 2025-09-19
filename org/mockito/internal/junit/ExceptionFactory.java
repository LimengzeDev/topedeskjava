package org.mockito.internal.junit;

public class ExceptionFactory {
   private static final ExceptionFactoryImpl factory;

   static {
      Object var0;
      try {
         Class.forName("org.opentest4j.AssertionFailedError");
         var0 = ExceptionFactory$$ExternalSyntheticLambda2.INSTANCE;
      } catch (ClassNotFoundException var3) {
         try {
            Class.forName("junit.framework.ComparisonFailure");
            var0 = ExceptionFactory$$ExternalSyntheticLambda1.INSTANCE;
         } catch (ClassNotFoundException var2) {
            var0 = null;
         }
      }

      Object var1 = var0;
      if (var0 == null) {
         var1 = ExceptionFactory$$ExternalSyntheticLambda0.INSTANCE;
      }

      factory = (ExceptionFactoryImpl)var1;
   }

   private ExceptionFactory() {
   }

   public static AssertionError createArgumentsAreDifferentException(String var0, String var1, String var2) {
      return factory.create(var0, var1, var2);
   }

   private interface ExceptionFactoryImpl {
      AssertionError create(String var1, String var2, String var3);
   }
}
