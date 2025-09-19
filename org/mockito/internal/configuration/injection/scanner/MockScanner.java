package org.mockito.internal.configuration.injection.scanner;

import java.lang.reflect.Field;
import java.util.Set;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.internal.util.MockUtil;
import org.mockito.internal.util.collections.Sets;
import org.mockito.internal.util.reflection.FieldReader;

public class MockScanner {
   private final Class<?> clazz;
   private final Object instance;

   public MockScanner(Object var1, Class<?> var2) {
      this.instance = var1;
      this.clazz = var2;
   }

   private boolean isAnnotatedByMockOrSpy(Field var1) {
      boolean var2;
      if (!var1.isAnnotationPresent(Spy.class) && !var1.isAnnotationPresent(Mock.class)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   private boolean isMockOrSpy(Object var1) {
      boolean var2;
      if (!MockUtil.isMock(var1) && !MockUtil.isSpy(var1)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   private Object preparedMock(Object var1, Field var2) {
      if (this.isAnnotatedByMockOrSpy(var2)) {
         return var1;
      } else if (this.isMockOrSpy(var1)) {
         MockUtil.maybeRedefineMockName(var1, var2.getName());
         return var1;
      } else {
         return null;
      }
   }

   private Set<Object> scan() {
      int var1 = 0;
      Set var3 = Sets.newMockSafeHashSet();
      Field[] var4 = this.clazz.getDeclaredFields();

      for(int var2 = var4.length; var1 < var2; ++var1) {
         Field var5 = var4[var1];
         Object var6 = this.preparedMock((new FieldReader(this.instance, var5)).read(), var5);
         if (var6 != null) {
            var3.add(var6);
         }
      }

      return var3;
   }

   public void addPreparedMocks(Set<Object> var1) {
      var1.addAll(this.scan());
   }
}
