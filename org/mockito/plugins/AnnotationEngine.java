package org.mockito.plugins;

public interface AnnotationEngine {
   AutoCloseable process(Class<?> var1, Object var2);

   public static class NoAction implements AutoCloseable {
      public void close() {
      }
   }
}
