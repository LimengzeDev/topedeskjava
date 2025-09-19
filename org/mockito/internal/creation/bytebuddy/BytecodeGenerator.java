package org.mockito.internal.creation.bytebuddy;

public interface BytecodeGenerator {
   void clearAllCaches();

   <T> Class<? extends T> mockClass(MockFeatures<T> var1);

   void mockClassConstruction(Class<?> var1);

   void mockClassStatic(Class<?> var1);
}
