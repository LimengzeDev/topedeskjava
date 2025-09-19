package org.mockito;

import org.mockito.exceptions.base.MockitoException;
import org.mockito.internal.configuration.GlobalConfiguration;
import org.mockito.internal.util.StringUtil;

public final class MockitoAnnotations {
   private MockitoAnnotations() {
   }

   @Deprecated
   public static void initMocks(Object var0) {
      try {
         openMocks(var0).close();
      } catch (Exception var1) {
         throw new MockitoException(StringUtil.join("Failed to release mocks", "", "This should not happen unless you are using a third-party mock maker"), var1);
      }
   }

   public static AutoCloseable openMocks(Object var0) {
      if (var0 != null) {
         return (new GlobalConfiguration()).tryGetPluginAnnotationEngine().process(var0.getClass(), var0);
      } else {
         throw new MockitoException("testClass cannot be null. For info how to use @Mock annotations see examples in javadoc for MockitoAnnotations class");
      }
   }
}
