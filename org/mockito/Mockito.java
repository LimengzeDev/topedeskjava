package org.mockito;

import java.util.function.Function;
import org.mockito.internal.MockitoCore;
import org.mockito.internal.creation.MockSettingsImpl;
import org.mockito.internal.framework.DefaultMockitoFramework;
import org.mockito.internal.session.DefaultMockitoSessionBuilder;
import org.mockito.internal.verification.VerificationModeFactory;
import org.mockito.session.MockitoSessionBuilder;
import org.mockito.stubbing.Answer;
import org.mockito.stubbing.LenientStubber;
import org.mockito.stubbing.OngoingStubbing;
import org.mockito.stubbing.Stubber;
import org.mockito.verification.After;
import org.mockito.verification.Timeout;
import org.mockito.verification.VerificationAfterDelay;
import org.mockito.verification.VerificationMode;
import org.mockito.verification.VerificationWithTimeout;

public class Mockito extends ArgumentMatchers {
   public static final Answer<Object> CALLS_REAL_METHODS;
   static final MockitoCore MOCKITO_CORE = new MockitoCore();
   public static final Answer<Object> RETURNS_DEEP_STUBS;
   public static final Answer<Object> RETURNS_DEFAULTS;
   public static final Answer<Object> RETURNS_MOCKS;
   public static final Answer<Object> RETURNS_SELF;
   public static final Answer<Object> RETURNS_SMART_NULLS;

   static {
      RETURNS_DEFAULTS = Answers.RETURNS_DEFAULTS;
      RETURNS_SMART_NULLS = Answers.RETURNS_SMART_NULLS;
      RETURNS_MOCKS = Answers.RETURNS_MOCKS;
      RETURNS_DEEP_STUBS = Answers.RETURNS_DEEP_STUBS;
      CALLS_REAL_METHODS = Answers.CALLS_REAL_METHODS;
      RETURNS_SELF = Answers.RETURNS_SELF;
   }

   public static VerificationAfterDelay after(long var0) {
      return new After(var0, VerificationModeFactory.times(1));
   }

   public static VerificationMode atLeast(int var0) {
      return VerificationModeFactory.atLeast(var0);
   }

   public static VerificationMode atLeastOnce() {
      return VerificationModeFactory.atLeastOnce();
   }

   public static VerificationMode atMost(int var0) {
      return VerificationModeFactory.atMost(var0);
   }

   public static VerificationMode atMostOnce() {
      return VerificationModeFactory.atMostOnce();
   }

   public static VerificationMode calls(int var0) {
      return VerificationModeFactory.calls(var0);
   }

   public static void clearAllCaches() {
      MOCKITO_CORE.clearAllCaches();
   }

   public static <T> void clearInvocations(T... var0) {
      MOCKITO_CORE.clearInvocations(var0);
   }

   public static VerificationMode description(String var0) {
      return times(1).description(var0);
   }

   public static Stubber doAnswer(Answer var0) {
      return MOCKITO_CORE.stubber().doAnswer(var0);
   }

   public static Stubber doCallRealMethod() {
      return MOCKITO_CORE.stubber().doCallRealMethod();
   }

   public static Stubber doNothing() {
      return MOCKITO_CORE.stubber().doNothing();
   }

   public static Stubber doReturn(Object var0) {
      return MOCKITO_CORE.stubber().doReturn(var0);
   }

   public static Stubber doReturn(Object var0, Object... var1) {
      return MOCKITO_CORE.stubber().doReturn(var0, var1);
   }

   public static Stubber doThrow(Class<? extends Throwable> var0) {
      return MOCKITO_CORE.stubber().doThrow(var0);
   }

   public static Stubber doThrow(Class<? extends Throwable> var0, Class<? extends Throwable>... var1) {
      return MOCKITO_CORE.stubber().doThrow(var0, var1);
   }

   public static Stubber doThrow(Throwable... var0) {
      return MOCKITO_CORE.stubber().doThrow(var0);
   }

   public static MockitoFramework framework() {
      return new DefaultMockitoFramework();
   }

   private static <T> Class<T> getClassOf(T[] var0) {
      return var0.getClass().getComponentType();
   }

   public static Object[] ignoreStubs(Object... var0) {
      return MOCKITO_CORE.ignoreStubs(var0);
   }

   public static InOrder inOrder(Object... var0) {
      return MOCKITO_CORE.inOrder(var0);
   }

   // $FF: synthetic method
   static MockSettings lambda$mockConstruction$2(MockedConstruction.Context var0) {
      return withSettings();
   }

   // $FF: synthetic method
   static void lambda$mockConstruction$3(Object var0, MockedConstruction.Context var1) throws Throwable {
   }

   // $FF: synthetic method
   static MockSettings lambda$mockConstruction$4(MockSettings var0, MockedConstruction.Context var1) {
      return var0;
   }

   // $FF: synthetic method
   static void lambda$mockConstruction$5(Object var0, MockedConstruction.Context var1) throws Throwable {
   }

   // $FF: synthetic method
   static MockSettings lambda$mockConstruction$6(MockSettings var0, MockedConstruction.Context var1) {
      return var0;
   }

   // $FF: synthetic method
   static MockSettings lambda$mockConstructionWithAnswer$0(Answer[] var0, Answer var1, MockedConstruction.Context var2) {
      if (var2.getCount() != 1 && var0.length != 0) {
         return var2.getCount() > var0.length ? withSettings().defaultAnswer(var0[var0.length - 1]) : withSettings().defaultAnswer(var0[var2.getCount() - 2]);
      } else {
         return withSettings().defaultAnswer(var1);
      }
   }

   // $FF: synthetic method
   static void lambda$mockConstructionWithAnswer$1(Object var0, MockedConstruction.Context var1) throws Throwable {
   }

   public static LenientStubber lenient() {
      return MOCKITO_CORE.lenient();
   }

   public static <T> T mock(Class<T> var0) {
      return mock(var0, withSettings());
   }

   public static <T> T mock(Class<T> var0, String var1) {
      return mock(var0, withSettings().name(var1).defaultAnswer(RETURNS_DEFAULTS));
   }

   public static <T> T mock(Class<T> var0, MockSettings var1) {
      return MOCKITO_CORE.mock(var0, var1);
   }

   public static <T> T mock(Class<T> var0, Answer var1) {
      return mock(var0, withSettings().defaultAnswer(var1));
   }

   @SafeVarargs
   public static <T> T mock(String var0, T... var1) {
      return mock(withSettings().name(var0).defaultAnswer(RETURNS_DEFAULTS), var1);
   }

   @SafeVarargs
   public static <T> T mock(MockSettings var0, T... var1) {
      if (var1 != null && var1.length <= 0) {
         return mock(getClassOf(var1), var0);
      } else {
         throw new IllegalArgumentException("Please don't pass any values here. Java will detect class automagically.");
      }
   }

   @SafeVarargs
   public static <T> T mock(Answer var0, T... var1) {
      return mock(withSettings().defaultAnswer(var0), var1);
   }

   @SafeVarargs
   public static <T> T mock(T... var0) {
      return mock(withSettings(), var0);
   }

   public static <T> MockedConstruction<T> mockConstruction(Class<T> var0) {
      return mockConstruction(var0, (Function)Mockito$$ExternalSyntheticLambda3.INSTANCE, Mockito$$ExternalSyntheticLambda4.INSTANCE);
   }

   public static <T> MockedConstruction<T> mockConstruction(Class<T> var0, Function<MockedConstruction.Context, MockSettings> var1) {
      return mockConstruction(var0, (Function)var1, Mockito$$ExternalSyntheticLambda5.INSTANCE);
   }

   public static <T> MockedConstruction<T> mockConstruction(Class<T> var0, Function<MockedConstruction.Context, MockSettings> var1, MockedConstruction.MockInitializer<T> var2) {
      return MOCKITO_CORE.mockConstruction(var0, var1, var2);
   }

   public static <T> MockedConstruction<T> mockConstruction(Class<T> var0, MockSettings var1) {
      return mockConstruction(var0, (Function)(new Mockito$$ExternalSyntheticLambda0(var1)));
   }

   public static <T> MockedConstruction<T> mockConstruction(Class<T> var0, MockSettings var1, MockedConstruction.MockInitializer<T> var2) {
      return mockConstruction(var0, (Function)(new Mockito$$ExternalSyntheticLambda1(var1)), var2);
   }

   public static <T> MockedConstruction<T> mockConstruction(Class<T> var0, MockedConstruction.MockInitializer<T> var1) {
      return mockConstruction(var0, withSettings(), var1);
   }

   public static <T> MockedConstruction<T> mockConstructionWithAnswer(Class<T> var0, Answer var1, Answer... var2) {
      return mockConstruction(var0, (Function)(new Mockito$$ExternalSyntheticLambda2(var2, var1)), Mockito$$ExternalSyntheticLambda6.INSTANCE);
   }

   public static <T> MockedStatic<T> mockStatic(Class<T> var0) {
      return mockStatic(var0, withSettings());
   }

   public static <T> MockedStatic<T> mockStatic(Class<T> var0, String var1) {
      return mockStatic(var0, withSettings().name(var1));
   }

   public static <T> MockedStatic<T> mockStatic(Class<T> var0, MockSettings var1) {
      return MOCKITO_CORE.mockStatic(var0, var1);
   }

   public static <T> MockedStatic<T> mockStatic(Class<T> var0, Answer var1) {
      return mockStatic(var0, withSettings().defaultAnswer(var1));
   }

   public static MockingDetails mockingDetails(Object var0) {
      return MOCKITO_CORE.mockingDetails(var0);
   }

   public static MockitoSessionBuilder mockitoSession() {
      return new DefaultMockitoSessionBuilder();
   }

   public static VerificationMode never() {
      return times(0);
   }

   public static VerificationMode only() {
      return VerificationModeFactory.only();
   }

   public static <T> void reset(T... var0) {
      MOCKITO_CORE.reset(var0);
   }

   public static <T> T spy(Class<T> var0) {
      return MOCKITO_CORE.mock(var0, withSettings().useConstructor().defaultAnswer(CALLS_REAL_METHODS));
   }

   public static <T> T spy(T var0) {
      return MOCKITO_CORE.mock(var0.getClass(), withSettings().spiedInstance(var0).defaultAnswer(CALLS_REAL_METHODS));
   }

   @SafeVarargs
   public static <T> T spy(T... var0) {
      if (var0.length <= 0) {
         return spy(getClassOf(var0));
      } else {
         throw new IllegalArgumentException("Please don't pass any values here. Java will detect class automagically.");
      }
   }

   public static VerificationWithTimeout timeout(long var0) {
      return new Timeout(var0, VerificationModeFactory.times(1));
   }

   public static VerificationMode times(int var0) {
      return VerificationModeFactory.times(var0);
   }

   public static void validateMockitoUsage() {
      MOCKITO_CORE.validateMockitoUsage();
   }

   public static <T> T verify(T var0) {
      return MOCKITO_CORE.verify(var0, times(1));
   }

   public static <T> T verify(T var0, VerificationMode var1) {
      return MOCKITO_CORE.verify(var0, var1);
   }

   public static void verifyNoInteractions(Object... var0) {
      MOCKITO_CORE.verifyNoInteractions(var0);
   }

   public static void verifyNoMoreInteractions(Object... var0) {
      MOCKITO_CORE.verifyNoMoreInteractions(var0);
   }

   public static <T> OngoingStubbing<T> when(T var0) {
      return MOCKITO_CORE.when(var0);
   }

   public static MockSettings withSettings() {
      return (new MockSettingsImpl()).defaultAnswer(RETURNS_DEFAULTS);
   }
}
