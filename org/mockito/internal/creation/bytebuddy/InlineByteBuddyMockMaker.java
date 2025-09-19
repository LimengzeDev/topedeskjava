package org.mockito.internal.creation.bytebuddy;

import java.util.Optional;
import java.util.function.Function;
import org.mockito.MockedConstruction;
import org.mockito.creation.instance.Instantiator;
import org.mockito.internal.exceptions.Reporter;
import org.mockito.invocation.MockHandler;
import org.mockito.mock.MockCreationSettings;
import org.mockito.plugins.InlineMockMaker;
import org.mockito.plugins.MockMaker;

public class InlineByteBuddyMockMaker implements ClassCreatingMockMaker, InlineMockMaker, Instantiator {
   private final InlineDelegateByteBuddyMockMaker inlineDelegateByteBuddyMockMaker;

   public InlineByteBuddyMockMaker() {
      try {
         InlineDelegateByteBuddyMockMaker var1 = new InlineDelegateByteBuddyMockMaker();
         this.inlineDelegateByteBuddyMockMaker = var1;
      } catch (NoClassDefFoundError var2) {
         Reporter.missingByteBuddyDependency(var2);
         throw var2;
      }
   }

   InlineByteBuddyMockMaker(InlineDelegateByteBuddyMockMaker var1) {
      this.inlineDelegateByteBuddyMockMaker = var1;
   }

   public void clearAllCaches() {
      this.inlineDelegateByteBuddyMockMaker.clearAllCaches();
   }

   public void clearAllMocks() {
      this.inlineDelegateByteBuddyMockMaker.clearAllMocks();
   }

   public void clearMock(Object var1) {
      this.inlineDelegateByteBuddyMockMaker.clearMock(var1);
   }

   public <T> MockMaker.ConstructionMockControl<T> createConstructionMock(Class<T> var1, Function<MockedConstruction.Context, MockCreationSettings<T>> var2, Function<MockedConstruction.Context, MockHandler<T>> var3, MockedConstruction.MockInitializer<T> var4) {
      return this.inlineDelegateByteBuddyMockMaker.createConstructionMock(var1, var2, var3, var4);
   }

   public <T> T createMock(MockCreationSettings<T> var1, MockHandler var2) {
      return this.inlineDelegateByteBuddyMockMaker.createMock(var1, var2);
   }

   public <T> Class<? extends T> createMockType(MockCreationSettings<T> var1) {
      return this.inlineDelegateByteBuddyMockMaker.createMockType(var1);
   }

   public <T> Optional<T> createSpy(MockCreationSettings<T> var1, MockHandler var2, T var3) {
      return this.inlineDelegateByteBuddyMockMaker.createSpy(var1, var2, var3);
   }

   public <T> MockMaker.StaticMockControl<T> createStaticMock(Class<T> var1, MockCreationSettings<T> var2, MockHandler var3) {
      return this.inlineDelegateByteBuddyMockMaker.createStaticMock(var1, var2, var3);
   }

   public MockHandler getHandler(Object var1) {
      return this.inlineDelegateByteBuddyMockMaker.getHandler(var1);
   }

   public MockMaker.TypeMockability isTypeMockable(Class<?> var1) {
      return this.inlineDelegateByteBuddyMockMaker.isTypeMockable(var1);
   }

   public <T> T newInstance(Class<T> var1) {
      return this.inlineDelegateByteBuddyMockMaker.newInstance(var1);
   }

   public void resetMock(Object var1, MockHandler var2, MockCreationSettings var3) {
      this.inlineDelegateByteBuddyMockMaker.resetMock(var1, var2, var3);
   }
}
