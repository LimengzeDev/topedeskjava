package org.mockito.internal.configuration.injection.scanner;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.HashSet;
import java.util.Set;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.internal.exceptions.Reporter;

public class InjectMocksScanner {
   private final Class<?> clazz;

   public InjectMocksScanner(Class<?> var1) {
      this.clazz = var1;
   }

   private static void assertNoAnnotations(Field var0, Class<? extends Annotation>... var1) {
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         Class var4 = var1[var2];
         if (var0.isAnnotationPresent(var4)) {
            throw Reporter.unsupportedCombinationOfAnnotations(var4.getSimpleName(), "InjectMocks");
         }
      }

   }

   private Set<Field> scan() {
      HashSet var5 = new HashSet();
      Field[] var3 = this.clazz.getDeclaredFields();
      int var2 = var3.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         Field var4 = var3[var1];
         if (var4.getAnnotation(InjectMocks.class) != null) {
            assertNoAnnotations(var4, Mock.class, Captor.class);
            var5.add(var4);
         }
      }

      return var5;
   }

   public void addTo(Set<Field> var1) {
      var1.addAll(this.scan());
   }
}
