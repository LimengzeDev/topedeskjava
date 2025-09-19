package org.mockito.internal.configuration;

import java.lang.reflect.Field;
import java.util.Set;
import org.mockito.internal.configuration.injection.MockInjection;

public class DefaultInjectionEngine {
   public void injectMocksOnFields(Set<Field> var1, Set<Object> var2, Object var3) {
      MockInjection.onFields(var1, var3).withMocks(var2).tryConstructorInjection().tryPropertyOrFieldInjection().handleSpyAnnotation().apply();
   }
}
