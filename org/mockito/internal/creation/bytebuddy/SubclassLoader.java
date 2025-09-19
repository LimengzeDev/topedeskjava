package org.mockito.internal.creation.bytebuddy;

import net.bytebuddy.dynamic.loading.ClassLoadingStrategy;

public interface SubclassLoader {
   boolean isDisrespectingOpenness();

   ClassLoadingStrategy<ClassLoader> resolveStrategy(Class<?> var1, ClassLoader var2, boolean var3);
}
