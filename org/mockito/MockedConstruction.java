package org.mockito;

import java.lang.reflect.Constructor;
import java.util.List;

public interface MockedConstruction<T> extends ScopedMock {
   List<T> constructed();

   public interface Context {
      List<?> arguments();

      Constructor<?> constructor();

      int getCount();
   }

   @FunctionalInterface
   public interface MockInitializer<T> {
      void prepare(T var1, Context var2) throws Throwable;
   }
}
