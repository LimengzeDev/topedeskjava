package org.mockito.internal;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import org.mockito.InOrder;
import org.mockito.MockSettings;
import org.mockito.MockedConstruction;
import org.mockito.MockedStatic;
import org.mockito.MockingDetails;
import org.mockito.exceptions.misusing.DoNotMockException;
import org.mockito.exceptions.misusing.NotAMockException;
import org.mockito.internal.configuration.plugins.Plugins;
import org.mockito.internal.creation.MockSettingsImpl;
import org.mockito.internal.exceptions.Reporter;
import org.mockito.internal.invocation.InvocationMatcher;
import org.mockito.internal.invocation.finder.VerifiableInvocationsFinder;
import org.mockito.internal.listeners.VerificationStartedNotifier;
import org.mockito.internal.progress.MockingProgress;
import org.mockito.internal.progress.ThreadSafeMockingProgress;
import org.mockito.internal.stubbing.DefaultLenientStubber;
import org.mockito.internal.stubbing.InvocationContainerImpl;
import org.mockito.internal.stubbing.OngoingStubbingImpl;
import org.mockito.internal.stubbing.StubberImpl;
import org.mockito.internal.util.DefaultMockingDetails;
import org.mockito.internal.util.MockUtil;
import org.mockito.internal.verification.MockAwareVerificationMode;
import org.mockito.internal.verification.VerificationDataImpl;
import org.mockito.internal.verification.VerificationModeFactory;
import org.mockito.internal.verification.api.InOrderContext;
import org.mockito.internal.verification.api.VerificationDataInOrderImpl;
import org.mockito.invocation.Invocation;
import org.mockito.invocation.MatchableInvocation;
import org.mockito.mock.MockCreationSettings;
import org.mockito.plugins.DoNotMockEnforcer;
import org.mockito.plugins.MockMaker;
import org.mockito.quality.Strictness;
import org.mockito.stubbing.LenientStubber;
import org.mockito.stubbing.OngoingStubbing;
import org.mockito.stubbing.Stubber;
import org.mockito.verification.VerificationMode;

public class MockitoCore {
   private static final DoNotMockEnforcer DO_NOT_MOCK_ENFORCER = Plugins.getDoNotMockEnforcer();
   private static final Set<Class<?>> MOCKABLE_CLASSES = Collections.synchronizedSet(new HashSet());

   private void assertMocksNotEmpty(Object[] var1) {
      if (var1 == null || var1.length == 0) {
         throw Reporter.mocksHaveToBePassedToVerifyNoMoreInteractions();
      }
   }

   private void assertNotStubOnlyMock(Object var1) {
      if (MockUtil.getMockHandler(var1).getMockSettings().isStubOnly()) {
         throw Reporter.stubPassedToVerify(var1);
      }
   }

   private void checkDoNotMockAnnotation(Class<?> var1, MockCreationSettings<?> var2) {
      checkDoNotMockAnnotationForType(var1);
      Iterator var3 = var2.getExtraInterfaces().iterator();

      while(var3.hasNext()) {
         checkDoNotMockAnnotationForType((Class)var3.next());
      }

   }

   private static void checkDoNotMockAnnotationForType(Class<?> var0) {
      if (var0 != null) {
         if (!MOCKABLE_CLASSES.contains(var0)) {
            String var3 = DO_NOT_MOCK_ENFORCER.checkTypeForDoNotMockViolation(var0);
            if (var3 != null) {
               throw new DoNotMockException(var3);
            } else {
               checkDoNotMockAnnotationForType(var0.getSuperclass());
               Class[] var4 = var0.getInterfaces();
               int var2 = var4.length;

               for(int var1 = 0; var1 < var2; ++var1) {
                  checkDoNotMockAnnotationForType(var4[var1]);
               }

               MOCKABLE_CLASSES.add(var0);
            }
         }
      }
   }

   // $FF: synthetic method
   static MockCreationSettings lambda$mockConstruction$0(Function var0, Class var1, MockedConstruction.Context var2) {
      MockSettings var3 = (MockSettings)var0.apply(var2);
      if (MockSettingsImpl.class.isInstance(var3)) {
         MockSettingsImpl var8 = (MockSettingsImpl)MockSettingsImpl.class.cast(var3);
         String var5 = var8.getMockMaker();
         if (var5 == null) {
            return var8.build(var1);
         } else {
            StringBuilder var7 = new StringBuilder();
            var7.append("Unexpected MockMaker '");
            var7.append(var5);
            var7.append("'\nAt the moment, you cannot override the MockMaker for construction mocks.");
            throw new IllegalArgumentException(var7.toString());
         }
      } else {
         String var6 = var3.getClass().getCanonicalName();
         StringBuilder var4 = new StringBuilder();
         var4.append("Unexpected implementation of '");
         var4.append(var6);
         var4.append("'\nAt the moment, you cannot provide your own implementations of that class.");
         throw new IllegalArgumentException(var4.toString());
      }
   }

   public void clearAllCaches() {
      MockUtil.clearAllCaches();
   }

   public <T> void clearInvocations(T... var1) {
      MockingProgress var4 = ThreadSafeMockingProgress.mockingProgress();
      var4.validateState();
      var4.reset();
      var4.resetOngoingStubbing();
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         MockUtil.getInvocationContainer(var1[var2]).clearInvocations();
      }

   }

   public Invocation getLastInvocation() {
      List var1 = ((OngoingStubbingImpl)ThreadSafeMockingProgress.mockingProgress().pullOngoingStubbing()).getRegisteredInvocations();
      return (Invocation)var1.get(var1.size() - 1);
   }

   public Object[] ignoreStubs(Object... var1) {
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         Iterator var5 = MockUtil.getInvocationContainer(var1[var2]).getInvocations().iterator();

         while(var5.hasNext()) {
            Invocation var4 = (Invocation)var5.next();
            if (var4.stubInfo() != null) {
               var4.ignoreForVerification();
            }
         }
      }

      return var1;
   }

   public InOrder inOrder(Object... var1) {
      if (var1 != null && var1.length != 0) {
         int var3 = var1.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            Object var4 = var1[var2];
            if (var4 == null) {
               throw Reporter.nullPassedWhenCreatingInOrder();
            }

            if (!MockUtil.isMock(var4)) {
               throw Reporter.notAMockPassedWhenCreatingInOrder();
            }

            this.assertNotStubOnlyMock(var4);
         }

         return new InOrderImpl(Arrays.asList(var1));
      } else {
         throw Reporter.mocksHaveToBePassedWhenCreatingInOrder();
      }
   }

   public LenientStubber lenient() {
      return new DefaultLenientStubber();
   }

   public <T> T mock(Class<T> var1, MockSettings var2) {
      if (var2 instanceof MockSettingsImpl) {
         MockCreationSettings var6 = ((MockSettingsImpl)var2).build(var1);
         this.checkDoNotMockAnnotation(var6.getTypeToMock(), var6);
         Object var4 = MockUtil.createMock(var6);
         ThreadSafeMockingProgress.mockingProgress().mockingStarted(var4, var6);
         return var4;
      } else {
         String var3 = var2.getClass().getCanonicalName();
         StringBuilder var5 = new StringBuilder();
         var5.append("Unexpected implementation of '");
         var5.append(var3);
         var5.append("'\nAt the moment, you cannot provide your own implementations of that class.");
         throw new IllegalArgumentException(var5.toString());
      }
   }

   public <T> MockedConstruction<T> mockConstruction(Class<T> var1, Function<MockedConstruction.Context, ? extends MockSettings> var2, MockedConstruction.MockInitializer<T> var3) {
      MockMaker.ConstructionMockControl var4 = MockUtil.createConstructionMock(var1, new MockitoCore$$ExternalSyntheticLambda0(var2, var1), var3);
      var4.enable();
      return new MockedConstructionImpl(var4);
   }

   public <T> MockedStatic<T> mockStatic(Class<T> var1, MockSettings var2) {
      if (MockSettingsImpl.class.isInstance(var2)) {
         MockCreationSettings var3 = ((MockSettingsImpl)MockSettingsImpl.class.cast(var2)).buildStatic(var1);
         MockMaker.StaticMockControl var6 = MockUtil.createStaticMock(var1, var3);
         var6.enable();
         ThreadSafeMockingProgress.mockingProgress().mockingStarted(var1, var3);
         return new MockedStaticImpl(var6);
      } else {
         String var4 = var2.getClass().getCanonicalName();
         StringBuilder var5 = new StringBuilder();
         var5.append("Unexpected implementation of '");
         var5.append(var4);
         var5.append("'\nAt the moment, you cannot provide your own implementations of that class.");
         throw new IllegalArgumentException(var5.toString());
      }
   }

   public MockingDetails mockingDetails(Object var1) {
      return new DefaultMockingDetails(var1);
   }

   public <T> void reset(T... var1) {
      MockingProgress var4 = ThreadSafeMockingProgress.mockingProgress();
      var4.validateState();
      var4.reset();
      var4.resetOngoingStubbing();
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         MockUtil.resetMock(var1[var2]);
      }

   }

   public Stubber stubber() {
      return this.stubber((Strictness)null);
   }

   public Stubber stubber(Strictness var1) {
      MockingProgress var2 = ThreadSafeMockingProgress.mockingProgress();
      var2.stubbingStarted();
      var2.resetOngoingStubbing();
      return new StubberImpl(var1);
   }

   public void validateMockitoUsage() {
      ThreadSafeMockingProgress.mockingProgress().validateState();
   }

   public <T> T verify(T var1, VerificationMode var2) {
      if (var1 != null) {
         MockingDetails var3 = this.mockingDetails(var1);
         if (var3.isMock()) {
            this.assertNotStubOnlyMock(var1);
            Object var5 = VerificationStartedNotifier.notifyVerificationStarted(var3.getMockHandler().getMockSettings().getVerificationStartedListeners(), var3);
            MockingProgress var4 = ThreadSafeMockingProgress.mockingProgress();
            var4.verificationStarted(new MockAwareVerificationMode(var5, var4.maybeVerifyLazily(var2), var4.verificationListeners()));
            return var5;
         } else {
            throw Reporter.notAMockPassedToVerify(var1.getClass());
         }
      } else {
         throw Reporter.nullPassedToVerify();
      }
   }

   public void verifyNoInteractions(Object... var1) {
      this.assertMocksNotEmpty(var1);
      ThreadSafeMockingProgress.mockingProgress().validateState();
      int var3 = var1.length;
      int var2 = 0;

      while(var2 < var3) {
         Object var5 = var1[var2];
         boolean var10001;
         if (var5 != null) {
            try {
               InvocationContainerImpl var4 = MockUtil.getInvocationContainer(var5);
               this.assertNotStubOnlyMock(var5);
               VerificationDataImpl var8 = new VerificationDataImpl(var4, (InvocationMatcher)null);
               VerificationModeFactory.noInteractions().verify(var8);
            } catch (NotAMockException var6) {
               var10001 = false;
               throw Reporter.notAMockPassedToVerifyNoMoreInteractions();
            }

            ++var2;
         } else {
            try {
               throw Reporter.nullPassedToVerifyNoMoreInteractions();
            } catch (NotAMockException var7) {
               var10001 = false;
               throw Reporter.notAMockPassedToVerifyNoMoreInteractions();
            }
         }
      }

   }

   public void verifyNoMoreInteractions(Object... var1) {
      this.assertMocksNotEmpty(var1);
      ThreadSafeMockingProgress.mockingProgress().validateState();
      int var3 = var1.length;
      int var2 = 0;

      while(var2 < var3) {
         Object var5 = var1[var2];
         boolean var10001;
         if (var5 != null) {
            try {
               InvocationContainerImpl var4 = MockUtil.getInvocationContainer(var5);
               this.assertNotStubOnlyMock(var5);
               VerificationDataImpl var8 = new VerificationDataImpl(var4, (InvocationMatcher)null);
               VerificationModeFactory.noMoreInteractions().verify(var8);
            } catch (NotAMockException var6) {
               var10001 = false;
               throw Reporter.notAMockPassedToVerifyNoMoreInteractions();
            }

            ++var2;
         } else {
            try {
               throw Reporter.nullPassedToVerifyNoMoreInteractions();
            } catch (NotAMockException var7) {
               var10001 = false;
               throw Reporter.notAMockPassedToVerifyNoMoreInteractions();
            }
         }
      }

   }

   public void verifyNoMoreInteractionsInOrder(List<Object> var1, InOrderContext var2) {
      ThreadSafeMockingProgress.mockingProgress().validateState();
      VerificationDataInOrderImpl var3 = new VerificationDataInOrderImpl(var2, VerifiableInvocationsFinder.find(var1), (MatchableInvocation)null);
      VerificationModeFactory.noMoreInteractions().verifyInOrder(var3);
   }

   public <T> OngoingStubbing<T> when(T var1) {
      MockingProgress var2 = ThreadSafeMockingProgress.mockingProgress();
      var2.stubbingStarted();
      OngoingStubbing var3 = var2.pullOngoingStubbing();
      if (var3 != null) {
         return var3;
      } else {
         var2.reset();
         throw Reporter.missingMethodInvocation();
      }
   }
}
