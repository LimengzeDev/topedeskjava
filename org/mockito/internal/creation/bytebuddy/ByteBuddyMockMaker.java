package org.mockito.internal.creation.bytebuddy;

import java.util.Optional;
import java.util.function.Function;
import org.mockito.MockedConstruction;
import org.mockito.internal.exceptions.Reporter;
import org.mockito.invocation.MockHandler;
import org.mockito.mock.MockCreationSettings;
import org.mockito.plugins.MockMaker;

public class ByteBuddyMockMaker implements ClassCreatingMockMaker {
   private final SubclassByteBuddyMockMaker subclassByteBuddyMockMaker;

   public ByteBuddyMockMaker() {
      try {
         SubclassByteBuddyMockMaker var1 = new SubclassByteBuddyMockMaker();
         this.subclassByteBuddyMockMaker = var1;
      } catch (NoClassDefFoundError var2) {
         Reporter.missingByteBuddyDependency(var2);
         throw var2;
      }
   }

   ByteBuddyMockMaker(SubclassByteBuddyMockMaker var1) {
      this.subclassByteBuddyMockMaker = var1;
   }

   public void clearAllCaches() {
      this.subclassByteBuddyMockMaker.clearAllCaches();
   }

   public <T> MockMaker.ConstructionMockControl<T> createConstructionMock(Class<T> var1, Function<MockedConstruction.Context, MockCreationSettings<T>> var2, Function<MockedConstruction.Context, MockHandler<T>> var3, MockedConstruction.MockInitializer<T> var4) {
      return this.subclassByteBuddyMockMaker.createConstructionMock(var1, var2, var3, var4);
   }

   public <T> T createMock(MockCreationSettings<T> var1, MockHandler var2) {
      return this.subclassByteBuddyMockMaker.createMock(var1, var2);
   }

   public <T> Class<? extends T> createMockType(MockCreationSettings<T> var1) {
      return this.subclassByteBuddyMockMaker.createMockType(var1);
   }

   public <T> Optional<T> createSpy(MockCreationSettings<T> var1, MockHandler var2, T var3) {
      return this.subclassByteBuddyMockMaker.createSpy(var1, var2, var3);
   }

   public <T> MockMaker.StaticMockControl<T> createStaticMock(Class<T> var1, MockCreationSettings<T> var2, MockHandler var3) {
      return this.subclassByteBuddyMockMaker.createStaticMock(var1, var2, var3);
   }

   public MockHandler getHandler(Object var1) {
      return this.subclassByteBuddyMockMaker.getHandler(var1);
   }

   public MockMaker.TypeMockability isTypeMockable(Class<?> var1) {
      return this.subclassByteBuddyMockMaker.isTypeMockable(var1);
   }

   public void resetMock(Object var1, MockHandler var2, MockCreationSettings var3) {
      this.subclassByteBuddyMockMaker.resetMock(var1, var2, var3);
   }
}
