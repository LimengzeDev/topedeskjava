package org.mockito.internal.configuration.injection;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.internal.exceptions.Reporter;
import org.mockito.internal.util.reflection.FieldInitializer;

public class ConstructorInjection extends MockInjectionStrategy {
   public boolean processInjection(Field var1, Object var2, Set<Object> var3) {
      try {
         SimpleArgumentResolver var5 = new SimpleArgumentResolver(var3);
         FieldInitializer var7 = new FieldInitializer(var2, var1, var5);
         boolean var4 = var7.initialize().fieldWasInitializedUsingContructorArgs();
         return var4;
      } catch (MockitoException var6) {
         if (!(var6.getCause() instanceof InvocationTargetException)) {
            return false;
         } else {
            throw Reporter.fieldInitialisationThrewException(var1, var6.getCause().getCause());
         }
      }
   }

   static class SimpleArgumentResolver implements FieldInitializer.ConstructorArgumentResolver {
      final Set<Object> objects;

      public SimpleArgumentResolver(Set<Object> var1) {
         this.objects = var1;
      }

      private Object objectThatIsAssignableFrom(Class<?> var1) {
         Iterator var2 = this.objects.iterator();

         Object var3;
         do {
            if (!var2.hasNext()) {
               return null;
            }

            var3 = var2.next();
         } while(!var1.isAssignableFrom(var3.getClass()));

         return var3;
      }

      public Object[] resolveTypeInstances(Class<?>... var1) {
         ArrayList var4 = new ArrayList(var1.length);
         int var3 = var1.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            var4.add(this.objectThatIsAssignableFrom(var1[var2]));
         }

         return var4.toArray();
      }
   }
}
