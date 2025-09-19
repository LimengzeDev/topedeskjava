package org.mockito.internal.configuration;

import java.lang.annotation.Annotation;
import org.mockito.DoNotMock;
import org.mockito.plugins.DoNotMockEnforcer;

public class DefaultDoNotMockEnforcer implements DoNotMockEnforcer {
   public String checkTypeForDoNotMockViolation(Class<?> var1) {
      Annotation[] var4 = var1.getAnnotations();
      int var3 = var4.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         Annotation var6 = var4[var2];
         if (var6.annotationType().getName().endsWith("org.mockito.DoNotMock")) {
            StringBuilder var8 = new StringBuilder();
            var8.append(var1);
            var8.append(" is annotated with @org.mockito.DoNotMock and can't be mocked.");
            String var5 = var8.toString();
            String var9 = var5;
            if (DoNotMock.class.equals(var6.annotationType())) {
               var9 = ((DoNotMock)var1.getAnnotation(DoNotMock.class)).reason();
               StringBuilder var7 = new StringBuilder();
               var7.append(var5);
               var7.append(" ");
               var7.append(var9);
               var9 = var7.toString();
            }

            return var9;
         }
      }

      return null;
   }
}
