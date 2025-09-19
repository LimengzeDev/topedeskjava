package org.mockito.plugins;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import org.mockito.MockedConstruction;
import org.mockito.invocation.MockHandler;
import org.mockito.mock.MockCreationSettings;

public interface MockMaker {
   void clearAllCaches();

   <T> ConstructionMockControl<T> createConstructionMock(Class<T> var1, Function<MockedConstruction.Context, MockCreationSettings<T>> var2, Function<MockedConstruction.Context, MockHandler<T>> var3, MockedConstruction.MockInitializer<T> var4);

   <T> T createMock(MockCreationSettings<T> var1, MockHandler var2);

   <T> Optional<T> createSpy(MockCreationSettings<T> var1, MockHandler var2, T var3);

   <T> StaticMockControl<T> createStaticMock(Class<T> var1, MockCreationSettings<T> var2, MockHandler var3);

   MockHandler getHandler(Object var1);

   TypeMockability isTypeMockable(Class<?> var1);

   void resetMock(Object var1, MockHandler var2, MockCreationSettings var3);

   public interface ConstructionMockControl<T> {
      void disable();

      void enable();

      List<T> getMocks();

      Class<T> getType();
   }

   public interface StaticMockControl<T> {
      void disable();

      void enable();

      Class<T> getType();
   }

   public interface TypeMockability {
      boolean mockable();

      String nonMockableReason();
   }
}
