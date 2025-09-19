package org.mockito.internal.exceptions;

import io.sentry.Baggage..ExternalSyntheticBackport0;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;
import org.mockito.exceptions.base.MockitoAssertionError;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.exceptions.base.MockitoInitializationException;
import org.mockito.exceptions.misusing.CannotStubVoidMethodWithReturnValue;
import org.mockito.exceptions.misusing.CannotVerifyStubOnlyMock;
import org.mockito.exceptions.misusing.FriendlyReminderException;
import org.mockito.exceptions.misusing.InjectMocksException;
import org.mockito.exceptions.misusing.InvalidUseOfMatchersException;
import org.mockito.exceptions.misusing.MissingMethodInvocationException;
import org.mockito.exceptions.misusing.NotAMockException;
import org.mockito.exceptions.misusing.NullInsteadOfMockException;
import org.mockito.exceptions.misusing.PotentialStubbingProblem;
import org.mockito.exceptions.misusing.RedundantListenerException;
import org.mockito.exceptions.misusing.UnfinishedMockingSessionException;
import org.mockito.exceptions.misusing.UnfinishedStubbingException;
import org.mockito.exceptions.misusing.UnfinishedVerificationException;
import org.mockito.exceptions.misusing.UnnecessaryStubbingException;
import org.mockito.exceptions.misusing.WrongTypeOfReturnValue;
import org.mockito.exceptions.verification.MoreThanAllowedActualInvocations;
import org.mockito.exceptions.verification.NeverWantedButInvoked;
import org.mockito.exceptions.verification.NoInteractionsWanted;
import org.mockito.exceptions.verification.SmartNullPointerException;
import org.mockito.exceptions.verification.TooFewActualInvocations;
import org.mockito.exceptions.verification.TooManyActualInvocations;
import org.mockito.exceptions.verification.VerificationInOrderFailure;
import org.mockito.exceptions.verification.WantedButNotInvoked;
import org.mockito.internal.debugging.LocationFactory;
import org.mockito.internal.exceptions.util.ScenarioPrinter;
import org.mockito.internal.junit.ExceptionFactory;
import org.mockito.internal.matchers.LocalizedMatcher;
import org.mockito.internal.reporting.Discrepancy;
import org.mockito.internal.reporting.Pluralizer;
import org.mockito.internal.util.MockUtil;
import org.mockito.internal.util.StringUtil;
import org.mockito.internal.verification.argumentmatching.ArgumentMatchingTool;
import org.mockito.invocation.DescribedInvocation;
import org.mockito.invocation.Invocation;
import org.mockito.invocation.InvocationOnMock;
import org.mockito.invocation.Location;
import org.mockito.invocation.MatchableInvocation;
import org.mockito.listeners.InvocationListener;
import org.mockito.mock.MockName;
import org.mockito.mock.SerializableMode;

public class Reporter {
   private static final String NON_PUBLIC_PARENT = "Mocking methods declared on non-public parent classes is not supported.";

   private Reporter() {
   }

   private static void appendNotMatchingPositions(Invocation var0, MatchableInvocation var1, StringBuilder var2) {
      if (var0.getArguments().length > 1) {
         List var4 = ArgumentMatchingTool.getNotMatchingArgsIndexes(var1.getMatchers(), var0.getArguments());
         if (!var4.isEmpty()) {
            var2.append(" at ");
            String var3;
            if (var4.size() == 1) {
               var3 = "position ";
            } else {
               var3 = "positions ";
            }

            var2.append(var3);
            var2.append(var4);
         }

      }
   }

   public static AssertionError argumentsAreDifferent(Invocation var0, MatchableInvocation var1, String var2, List<String> var3, List<Location> var4) {
      if (var3 != null && var4 != null && var3.size() == var4.size()) {
         StringBuilder var6 = new StringBuilder();
         StringBuilder var7 = new StringBuilder();
         var7.append("\n");
         var7.append("Argument(s) are different! Wanted:\n");
         var7.append(var2);
         var7.append("\n");
         var7.append(LocationFactory.create());
         var7.append("\n");
         var7.append("Actual invocations have different arguments");
         appendNotMatchingPositions(var0, var1, var7);
         var7.append(":\n");

         for(int var5 = 0; var5 < var3.size(); ++var5) {
            var6.append((String)var3.get(var5));
            var6.append("\n");
            var7.append((String)var3.get(var5));
            var7.append("\n");
            var7.append(var4.get(var5));
            var7.append("\n");
         }

         return ExceptionFactory.createArgumentsAreDifferentException(var7.toString(), var2, var6.toString());
      } else {
         throw new IllegalArgumentException("actualCalls and actualLocations list must match");
      }
   }

   public static MockitoException atMostAndNeverShouldNotBeUsedWithTimeout() {
      return new FriendlyReminderException(StringUtil.join("", "Don't panic! I'm just a friendly reminder!", "timeout() should not be used with atMost() or never() because...", "...it does not make much sense - the test would have passed immediately in concurrency", "We kept this method only to avoid compilation errors when upgrading Mockito.", "In future release we will remove timeout(x).atMost(y) from the API.", "If you want to find out more please refer to issue 235", ""));
   }

   public static MockitoException cannotCallAbstractRealMethod() {
      return new MockitoException(StringUtil.join("Cannot call abstract real method on java object!", "Calling real methods is only possible when mocking non abstract method.", "  //correct example:", "  when(mockOfConcreteClass.nonAbstractMethod()).thenCallRealMethod();"));
   }

   public static MockitoException cannotCreateTimerWithNegativeDurationTime(long var0) {
      StringBuilder var2 = new StringBuilder();
      var2.append("You cannot put negative value of duration: (");
      var2.append(var0);
      var2.append(")");
      return new FriendlyReminderException(StringUtil.join("", "Don't panic! I'm just a friendly reminder!", "It is impossible for time to go backward, therefore...", var2.toString(), "as argument of timer methods (after(), timeout())", ""));
   }

   public static MockitoException cannotInitializeForInjectMocksAnnotation(String var0, String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("Cannot instantiate @InjectMocks field named '");
      var2.append(var0);
      var2.append("'! Cause: ");
      var2.append(var1);
      return new MockitoException(StringUtil.join(var2.toString(), "You haven't provided the instance at field declaration so I tried to construct the instance.", "Examples of correct usage of @InjectMocks:", "   @InjectMocks Service service = new Service();", "   @InjectMocks Service service;", "   //and... don't forget about some @Mocks for injection :)", ""));
   }

   public static MockitoException cannotInitializeForSpyAnnotation(String var0, Exception var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("Cannot instantiate a @Spy for '");
      var2.append(var0);
      var2.append("' field.");
      var0 = var2.toString();
      String var4 = var1.getMessage();
      StringBuilder var3 = new StringBuilder();
      var3.append("However, I failed because: ");
      var3.append(var4);
      return new MockitoException(StringUtil.join(var0, "You haven't provided the instance for spying at field declaration so I tried to construct the instance.", var3.toString(), "Examples of correct usage of @Spy:", "   @Spy List mock = new LinkedList();", "   @Spy Foo foo; //only if Foo has parameterless constructor", "   //also, don't forget about MockitoAnnotations.openMocks();", ""), var1);
   }

   public static MockitoException cannotInjectDependency(Field var0, Object var1, Exception var2) {
      MockName var3 = MockUtil.getMockName(var1);
      StringBuilder var8 = new StringBuilder();
      var8.append("Mockito couldn't inject mock dependency '");
      var8.append(var3);
      var8.append("' on field ");
      String var9 = var8.toString();
      StringBuilder var10 = new StringBuilder();
      var10.append("'");
      var10.append(var0);
      var10.append("'");
      String var11 = var10.toString();
      String var6 = var0.getDeclaringClass().getCanonicalName();
      StringBuilder var4 = new StringBuilder();
      var4.append("whose type '");
      var4.append(var6);
      var4.append("' was annotated by @InjectMocks in your test.");
      String var5 = var4.toString();
      String var12 = exceptionCauseMessageIfAvailable(var2);
      StringBuilder var7 = new StringBuilder();
      var7.append("Also I failed because: ");
      var7.append(var12);
      return new MockitoException(StringUtil.join(var9, var11, var5, var7.toString(), ""), var2);
   }

   public static MockitoException cannotMockClass(Class<?> var0, String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("Cannot mock/spy ");
      var2.append(var0);
      String var3 = var2.toString();
      var2 = new StringBuilder();
      var2.append(" - ");
      var2.append(var1);
      return new MockitoException(StringUtil.join(var3, "Mockito cannot mock/spy because :", var2.toString()));
   }

   public static MockitoException cannotStubVoidMethodWithAReturnValue(String var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append("'");
      var1.append(var0);
      var1.append("' is a *void method* and it *cannot* be stubbed with a *return value*!");
      return new CannotStubVoidMethodWithReturnValue(StringUtil.join(var1.toString(), "Voids are usually stubbed with Throwables:", "    doThrow(exception).when(mock).someVoidMethod();", "If you need to set the void method to do nothing you can use:", "    doNothing().when(mock).someVoidMethod();", "For more information, check out the javadocs for Mockito.doNothing().", "***", "If you're unsure why you're getting above error read on.", "Due to the nature of the syntax above problem might occur because:", "1. The method you are trying to stub is *overloaded*. Make sure you are calling the right overloaded version.", "2. Somewhere in your test you are stubbing *final methods*. Sorry, Mockito does not verify/stub final methods.", "3. A spy is stubbed using when(spy.foo()).then() syntax. It is safer to stub spies - ", "   - with doReturn|Throw() family of methods. More in javadocs for Mockito.spy() method.", "4. Mocking methods declared on non-public parent classes is not supported.", ""));
   }

   public static MockitoException cannotStubWithNullThrowable() {
      return new MockitoException(StringUtil.join("Cannot stub with null throwable!"));
   }

   public static MockitoException cannotVerifyToString() {
      return new MockitoException(StringUtil.join("Mockito cannot verify toString()", "toString() is too often used behind of scenes  (i.e. during String concatenation, in IDE debugging views). Verifying it may give inconsistent or hard to understand results. Not to mention that verifying toString() most likely hints awkward design (hard to explain in a short exception message. Trust me...)", "However, it is possible to stub toString(). Stubbing toString() smells a bit funny but there are rare, legitimate use cases."));
   }

   public static MockitoException checkedExceptionInvalid(Throwable var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append("Invalid: ");
      var1.append(var0);
      return new MockitoException(StringUtil.join("Checked exception is invalid for this method!", var1.toString()));
   }

   private static String createAllLocationsArgsMessage(List<Invocation> var0) {
      StringBuilder var1 = new StringBuilder();
      Iterator var3 = var0.iterator();

      while(var3.hasNext()) {
         Invocation var4 = (Invocation)var3.next();
         Location var2 = var4.getLocation();
         if (var2 != null) {
            var1.append(var2);
            var1.append(" with arguments: ");
            var1.append(Arrays.toString(var4.getArguments()));
            var1.append("\n");
         }
      }

      return var1.toString();
   }

   private static String createAllLocationsMessage(List<Location> var0) {
      if (var0 == null) {
         return "\n";
      } else {
         StringBuilder var1 = new StringBuilder();
         Iterator var2 = var0.iterator();

         while(var2.hasNext()) {
            var1.append((Location)var2.next());
            var1.append("\n");
         }

         return var1.toString();
      }
   }

   private static String createTooFewInvocationsMessage(Discrepancy var0, DescribedInvocation var1, List<Location> var2) {
      String var5 = var1.toString();
      String var6 = var0.getPluralizedWantedCount();
      int var3 = var0.getWantedCount();
      String var4 = ".";
      String var9;
      if (var3 == 0) {
         var9 = ".";
      } else {
         var9 = ":";
      }

      StringBuilder var7 = new StringBuilder();
      var7.append("Wanted ");
      var7.append(var6);
      var7.append(var9);
      var6 = var7.toString();
      Location var11 = LocationFactory.create();
      var9 = var0.getPluralizedActualCount();
      String var8;
      if (var0.getActualCount() == 0) {
         var8 = var4;
      } else {
         var8 = ":";
      }

      StringBuilder var10 = new StringBuilder();
      var10.append("But was ");
      var10.append(var9);
      var10.append(var8);
      return StringUtil.join(var5, var6, var11, var10.toString(), createAllLocationsMessage(var2));
   }

   private static String createTooManyInvocationsMessage(int var0, int var1, DescribedInvocation var2, List<Location> var3) {
      String var8 = var2.toString();
      String var5 = Pluralizer.pluralize(var0);
      StringBuilder var4 = new StringBuilder();
      var4.append("Wanted ");
      var4.append(var5);
      var4.append(":");
      String var9 = var4.toString();
      Location var7 = LocationFactory.create();
      var5 = Pluralizer.pluralize(var1);
      StringBuilder var6 = new StringBuilder();
      var6.append("But was ");
      var6.append(var5);
      var6.append(":");
      return StringUtil.join(var8, var9, var7, var6.toString(), createAllLocationsMessage(var3), "");
   }

   private static String createWantedButNotInvokedMessage(DescribedInvocation var0) {
      return StringUtil.join("Wanted but not invoked:", var0.toString(), LocationFactory.create(), "");
   }

   public static MockitoException defaultAnswerDoesNotAcceptNullParameter() {
      return new MockitoException("defaultAnswer() does not accept null parameter");
   }

   public static MockitoException delegatedMethodDoesNotExistOnDelegate(Method var0, Object var1, Object var2) {
      MockName var3 = MockUtil.getMockName(var1);
      StringBuilder var5 = new StringBuilder();
      var5.append("When calling: ");
      var5.append(var0);
      var5.append(" on mock: ");
      var5.append(var3);
      String var4 = var5.toString();
      String var6 = var2.getClass().getSimpleName();
      StringBuilder var7 = new StringBuilder();
      var7.append("(delegate instance had type: ");
      var7.append(var6);
      var7.append(")");
      return new MockitoException(StringUtil.join("Methods called on mock must exist in delegated instance.", var4, "no such method was found.", "Check that the instance passed to delegatesTo() is of the correct type or contains compatible methods", var7.toString()));
   }

   public static MockitoException delegatedMethodHasWrongReturnType(Method var0, Method var1, Object var2, Object var3) {
      MockName var8 = MockUtil.getMockName(var2);
      StringBuilder var4 = new StringBuilder();
      var4.append("When calling: ");
      var4.append(var0);
      var4.append(" on mock: ");
      var4.append(var8);
      String var9 = var4.toString();
      String var5 = var0.getReturnType().getSimpleName();
      String var11 = var1.getReturnType().getSimpleName();
      StringBuilder var6 = new StringBuilder();
      var6.append("return type should be: ");
      var6.append(var5);
      var6.append(", but was: ");
      var6.append(var11);
      var5 = var6.toString();
      String var7 = var3.getClass().getSimpleName();
      StringBuilder var10 = new StringBuilder();
      var10.append("(delegate instance had type: ");
      var10.append(var7);
      var10.append(")");
      return new MockitoException(StringUtil.join("Methods called on delegated instance must have compatible return types with the mock.", var9, var5, "Check that the instance passed to delegatesTo() is of the correct type or contains compatible methods", var10.toString()));
   }

   private static String exceptionCauseMessageIfAvailable(Exception var0) {
      return var0.getCause() == null ? var0.getMessage() : var0.getCause().getMessage();
   }

   public static MockitoException extraInterfacesAcceptsOnlyInterfaces(Class<?> var0) {
      String var1 = var0.getSimpleName();
      StringBuilder var2 = new StringBuilder();
      var2.append("You passed following type: ");
      var2.append(var1);
      var2.append(" which is not an interface.");
      return new MockitoException(StringUtil.join("extraInterfaces() accepts only interfaces.", var2.toString()));
   }

   public static MockitoException extraInterfacesCannotContainMockedType(Class<?> var0) {
      String var2 = var0.getSimpleName();
      StringBuilder var1 = new StringBuilder();
      var1.append("You mocked following type: ");
      var1.append(var2);
      return new MockitoException(StringUtil.join("extraInterfaces() does not accept the same type as the mocked type.", var1.toString(), "and you passed the same very interface to the extraInterfaces()"));
   }

   public static MockitoException extraInterfacesDoesNotAcceptNullParameters() {
      return new MockitoException(StringUtil.join("extraInterfaces() does not accept null parameters."));
   }

   public static MockitoException extraInterfacesRequiresAtLeastOneInterface() {
      return new MockitoException(StringUtil.join("extraInterfaces() requires at least one interface."));
   }

   public static MockitoException fieldInitialisationThrewException(Field var0, Throwable var1) {
      String var2 = var0.getName();
      Class var4 = var0.getType();
      StringBuilder var3 = new StringBuilder();
      var3.append("Cannot instantiate @InjectMocks field named '");
      var3.append(var2);
      var3.append("' of type '");
      var3.append(var4);
      var3.append("'.");
      String var6 = var3.toString();
      var2 = var1.getMessage();
      StringBuilder var5 = new StringBuilder();
      var5.append("However the constructor or the initialization block threw an exception : ");
      var5.append(var2);
      return new InjectMocksException(StringUtil.join(var6, "You haven't provided the instance at field declaration so I tried to construct the instance.", var5.toString(), ""), var1);
   }

   public static UnnecessaryStubbingException formatUnncessaryStubbingException(Class<?> var0, Collection<Invocation> var1) {
      StringBuilder var3 = new StringBuilder();
      Iterator var4 = var1.iterator();

      for(int var2 = 1; var4.hasNext(); ++var2) {
         Invocation var6 = (Invocation)var4.next();
         var3.append("\n  ");
         var3.append(var2);
         var3.append(". ");
         var3.append(var6.getLocation());
      }

      String var5;
      StringBuilder var7;
      if (var0 != null) {
         var5 = var0.getSimpleName();
         var7 = new StringBuilder();
         var7.append("Unnecessary stubbings detected in test class: ");
         var7.append(var5);
         var5 = var7.toString();
      } else {
         var5 = "Unnecessary stubbings detected.";
      }

      var7 = new StringBuilder();
      var7.append("Following stubbings are unnecessary (click to navigate to relevant line of code):");
      var7.append(var3);
      return new UnnecessaryStubbingException(StringUtil.join(var5, "Clean & maintainable test code requires zero unnecessary code.", var7.toString(), "Please remove unnecessary stubbings or use 'lenient' strictness. More info: javadoc for UnnecessaryStubbingException class."));
   }

   public static MockitoException inOrderRequiresFamiliarMock() {
      return new MockitoException(StringUtil.join("InOrder can only verify mocks that were passed in during creation of InOrder.", "For example:", "    InOrder inOrder = inOrder(mockOne);", "    inOrder.verify(mockOne).doStuff();"));
   }

   public static MockitoException incorrectUseOfAdditionalMatchers(String var0, int var1, Collection<LocalizedMatcher> var2) {
      StringBuilder var4 = new StringBuilder();
      var4.append("Invalid use of argument matchers inside additional matcher ");
      var4.append(var0);
      var4.append(" !");
      var0 = var4.toString();
      Location var6 = LocationFactory.create();
      int var3 = var2.size();
      StringBuilder var5 = new StringBuilder();
      var5.append(var1);
      var5.append(" sub matchers expected, ");
      var5.append(var3);
      var5.append(" recorded:");
      return new InvalidUseOfMatchersException(StringUtil.join(var0, var6, "", var5.toString(), locationsOf(var2), "", "This exception may occur if matchers are combined with raw values:", "    //incorrect:", "    someMethod(AdditionalMatchers.and(isNotNull(), \"raw String\");", "When using matchers, all arguments have to be provided by matchers.", "For example:", "    //correct:", "    someMethod(AdditionalMatchers.and(isNotNull(), eq(\"raw String\"));", "", "For more info see javadoc for Matchers and AdditionalMatchers classes.", ""));
   }

   public static MockitoException incorrectUseOfApi() {
      return new MockitoException(StringUtil.join("Incorrect use of API detected here:", LocationFactory.create(), "", "You probably stored a reference to OngoingStubbing returned by when() and called stubbing methods like thenReturn() on this reference more than once.", "Examples of correct usage:", "    when(mock.isOk()).thenReturn(true).thenReturn(false).thenThrow(exception);", "    when(mock.isOk()).thenReturn(true, false).thenThrow(exception);", ""));
   }

   public static MockitoException inlineClassWithoutUnboxImpl(Class<?> var0, Exception var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("but ");
      var2.append(var0);
      var2.append(" does not.");
      return new MockitoException(StringUtil.join("Kotlin inline class should have unbox-impl() method,", var2.toString()), var1);
   }

   public static MockitoException invalidArgumentPositionRangeAtInvocationTime(InvocationOnMock var0, boolean var1, int var2) {
      MockName var5 = MockUtil.getMockName(var0.getMock());
      String var4 = var0.getMethod().getName();
      StringBuilder var3 = new StringBuilder();
      var3.append(" -> ");
      var3.append(var5);
      var3.append(".");
      var3.append(var4);
      var3.append("()");
      var4 = var3.toString();
      String var7;
      if (var1) {
         var7 = "Last parameter wanted";
      } else {
         var3 = new StringBuilder();
         var3.append("Wanted parameter at position ");
         var3.append(var2);
         var7 = var3.toString();
      }

      StringBuilder var6 = possibleArgumentTypesOf(var0);
      StringBuilder var8 = new StringBuilder();
      var8.append(var7);
      var8.append(" but ");
      var8.append(var6);
      return new MockitoException(StringUtil.join("Invalid argument index for the current invocation of method : ", var4, "", var8.toString(), "The index need to be a positive number that indicates a valid position of the argument in the invocation.", "However it is possible to use the -1 value to indicates that the last argument should be returned.", ""));
   }

   public static MockitoException invalidArgumentRangeAtIdentityAnswerCreationTime() {
      return new MockitoException(StringUtil.join("Invalid argument index.", "The index need to be a positive number that indicates the position of the argument to return.", "However it is possible to use the -1 value to indicates that the last argument should be", "returned."));
   }

   public static MockitoException invalidUseOfMatchers(int var0, List<LocalizedMatcher> var1) {
      int var2 = var1.size();
      Object var3 = locationsOf(var1);
      StringBuilder var4 = new StringBuilder();
      var4.append(var0);
      var4.append(" matchers expected, ");
      var4.append(var2);
      var4.append(" recorded:");
      var4.append(var3);
      return new InvalidUseOfMatchersException(StringUtil.join("Invalid use of argument matchers!", var4.toString(), "", "This exception may occur if matchers are combined with raw values:", "    //incorrect:", "    someMethod(any(), \"raw String\");", "When using matchers, all arguments have to be provided by matchers.", "For example:", "    //correct:", "    someMethod(any(), eq(\"String by matcher\"));", "", "For more info see javadoc for Matchers class.", ""));
   }

   public static MockitoException invocationListenerThrewException(InvocationListener var0, Throwable var1) {
      String var2 = var0.getClass().getName();
      StringBuilder var5 = new StringBuilder();
      var5.append("The invocation listener with type ");
      var5.append(var2);
      var2 = var5.toString();
      String var6 = var1.getClass().getName();
      String var3 = var1.getMessage();
      StringBuilder var4 = new StringBuilder();
      var4.append("threw an exception : ");
      var4.append(var6);
      var4.append(var3);
      return new MockitoException(StringUtil.join(var2, var4.toString()), var1);
   }

   private static Object locationsOf(Collection<LocalizedMatcher> var0) {
      ArrayList var1 = new ArrayList();
      Iterator var2 = var0.iterator();

      while(var2.hasNext()) {
         var1.add(((LocalizedMatcher)var2.next()).getLocation().toString());
      }

      return StringUtil.join(var1.toArray());
   }

   public static MockitoException methodDoesNotAcceptParameter(String var0, String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(var0);
      var2.append("() does not accept ");
      var2.append(var1);
      var2.append(" See the Javadoc.");
      return new MockitoException(var2.toString());
   }

   public static MockitoException misplacedArgumentMatcher(List<LocalizedMatcher> var0) {
      return new InvalidUseOfMatchersException(StringUtil.join("Misplaced or misused argument matcher detected here:", locationsOf(var0), "", "You cannot use argument matchers outside of verification or stubbing.", "Examples of correct usage of argument matchers:", "    when(mock.get(anyInt())).thenReturn(null);", "    doThrow(new RuntimeException()).when(mock).someVoidMethod(any());", "    verify(mock).someMethod(contains(\"foo\"))", "", "This message may appear after an NullPointerException if the last matcher is returning an object ", "like any() but the stubbed method signature expect a primitive argument, in this case,", "use primitive alternatives.", "    when(mock.get(any())); // bad use, will raise NPE", "    when(mock.get(anyInt())); // correct usage use", "", "Also, this error might show up because you use argument matchers with methods that cannot be mocked.", "Following methods *cannot* be stubbed/verified: final/private/equals()/hashCode().", "Mocking methods declared on non-public parent classes is not supported.", ""));
   }

   public static void missingByteBuddyDependency(Throwable var0) {
      if (var0 instanceof NoClassDefFoundError && var0.getMessage() != null && var0.getMessage().startsWith("net/bytebuddy/")) {
         throw new MockitoInitializationException(StringUtil.join("It seems like you are running Mockito with an incomplete or inconsistent class path. Byte Buddy could not be loaded.", "", "Byte Buddy is available on Maven Central as 'net.bytebuddy:byte-buddy' with the module name 'net.bytebuddy'.", "For the inline mock maker, 'net.bytebuddy:byte-buddy-agent' with the module name 'net.bytebuddy.agent' is also required.", "Normally, your IDE or build tool (such as Maven or Gradle) should take care of your class path completion but "), var0);
      }
   }

   public static MockitoException missingMethodInvocation() {
      return new MissingMethodInvocationException(StringUtil.join("when() requires an argument which has to be 'a method call on a mock'.", "For example:", "    when(mock.getArticles()).thenReturn(articles);", "", "Also, this error might show up because:", "1. you stub either of: final/private/equals()/hashCode() methods.", "   Those methods *cannot* be stubbed/verified.", "   Mocking methods declared on non-public parent classes is not supported.", "2. inside when() you don't call method on mock but on some other object.", ""));
   }

   public static MockitoException mockedTypeIsInconsistentWithDelegatedInstanceType(Class<?> var0, Object var1) {
      String var4 = var1.getClass().getSimpleName();
      String var3 = var0.getSimpleName();
      StringBuilder var2 = new StringBuilder();
      var2.append("Mocked type must be: ");
      var2.append(var4);
      var2.append(", but is: ");
      var2.append(var3);
      return new MockitoException(StringUtil.join("Mocked type must be the same as the type of your delegated instance.", var2.toString(), "  //correct delegate:", "  spy = mock( ->List.class<- , withSettings().delegatedInstance( ->new ArrayList()<- );", "  //incorrect - types don't match:", "  spy = mock( ->List.class<- , withSettings().delegatedInstance( ->new HashSet()<- );"));
   }

   public static MockitoException mockedTypeIsInconsistentWithSpiedInstanceType(Class<?> var0, Object var1) {
      String var4 = var1.getClass().getSimpleName();
      String var3 = var0.getSimpleName();
      StringBuilder var2 = new StringBuilder();
      var2.append("Mocked type must be: ");
      var2.append(var4);
      var2.append(", but is: ");
      var2.append(var3);
      return new MockitoException(StringUtil.join("Mocked type must be the same as the type of your spied instance.", var2.toString(), "  //correct spying:", "  spy = mock( ->ArrayList.class<- , withSettings().spiedInstance( ->new ArrayList()<- );", "  //incorrect - types don't match:", "  spy = mock( ->List.class<- , withSettings().spiedInstance( ->new ArrayList()<- );"));
   }

   public static MockitoException mocksHaveToBePassedToVerifyNoMoreInteractions() {
      return new MockitoException(StringUtil.join("Method requires argument(s)!", "Pass mocks that should be verified, e.g:", "    verifyNoMoreInteractions(mockOne, mockTwo);", "    verifyNoInteractions(mockOne, mockTwo);", ""));
   }

   public static MockitoException mocksHaveToBePassedWhenCreatingInOrder() {
      return new MockitoException(StringUtil.join("Method requires argument(s)!", "Pass mocks that require verification in order.", "For example:", "    InOrder inOrder = inOrder(mockOne, mockTwo);"));
   }

   public static MockitoException moreThanOneAnnotationNotAllowed(String var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append("You cannot have more than one Mockito annotation on a field!\nThe field '");
      var1.append(var0);
      var1.append("' has multiple Mockito annotations.\nFor info how to use annotations see examples in javadoc for MockitoAnnotations class.");
      return new MockitoException(var1.toString());
   }

   public static MockitoException moreThanOneMockCandidate(Field var0, Collection<?> var1) {
      List var4 = (List)var1.stream().map(Reporter$$ExternalSyntheticLambda1.INSTANCE).map(Reporter$$ExternalSyntheticLambda0.INSTANCE).collect(Collectors.toList());
      StringBuilder var2 = new StringBuilder();
      var2.append("Mockito couldn't inject mock dependency on field '");
      var2.append(var0);
      var2.append("' that is annotated with @InjectMocks in your test, ");
      String var3 = var2.toString();
      String var6 = ExternalSyntheticBackport0.m(", ", var4);
      StringBuilder var5 = new StringBuilder();
      var5.append("because there were multiple matching mocks (i.e. fields annotated with @Mock and having matching type): ");
      var5.append(var6);
      var5.append(".");
      return new MockitoException(StringUtil.join(var3, var5.toString(), "If you have multiple fields of same type in your class under test then consider naming the @Mock fields identically to the respective class under test's fields, so Mockito can match them by name."));
   }

   public static MockitoAssertionError neverWantedButInvoked(DescribedInvocation var0, List<Invocation> var1) {
      return new NeverWantedButInvoked(StringUtil.join(var0.toString(), "Never wanted here:", LocationFactory.create(), "But invoked here:", createAllLocationsArgsMessage(var1)));
   }

   public static MockitoException noArgumentValueWasCaptured() {
      return new MockitoException(StringUtil.join("No argument value was captured!", "You might have forgotten to use argument.capture() in verify()...", "...or you used capture() in stubbing but stubbed method was not called.", "Be aware that it is recommended to use capture() only with verify()", "", "Examples of correct argument capturing:", "    ArgumentCaptor<Person> argument = ArgumentCaptor.forClass(Person.class);", "    verify(mock).doSomething(argument.capture());", "    assertEquals(\"John\", argument.getValue().getName());", ""));
   }

   public static MockitoAssertionError noInteractionsWanted(Object var0, List<VerificationAwareInvocation> var1) {
      String var3 = (new ScenarioPrinter()).print(var1);
      ArrayList var2 = new ArrayList();
      Iterator var6 = var1.iterator();

      while(var6.hasNext()) {
         var2.add(((VerificationAwareInvocation)var6.next()).getLocation());
      }

      Location var7 = LocationFactory.create();
      MockName var5 = MockUtil.getMockName(var0);
      StringBuilder var4 = new StringBuilder();
      var4.append("But found these interactions on mock '");
      var4.append(var5);
      var4.append("':");
      return new NoInteractionsWanted(StringUtil.join("No interactions wanted here:", var7, var4.toString(), StringUtil.join("", var2), var3));
   }

   public static MockitoAssertionError noMoreInteractionsWanted(Invocation var0, List<VerificationAwareInvocation> var1) {
      String var4 = (new ScenarioPrinter()).print(var1);
      Location var5 = LocationFactory.create();
      MockName var2 = MockUtil.getMockName(var0.getMock());
      StringBuilder var3 = new StringBuilder();
      var3.append("But found this interaction on mock '");
      var3.append(var2);
      var3.append("':");
      return new NoInteractionsWanted(StringUtil.join("No interactions wanted here:", var5, var3.toString(), var0.getLocation(), var4));
   }

   public static MockitoAssertionError noMoreInteractionsWantedInOrder(Invocation var0) {
      Location var2 = LocationFactory.create();
      MockName var1 = MockUtil.getMockName(var0.getMock());
      StringBuilder var3 = new StringBuilder();
      var3.append("But found this interaction on mock '");
      var3.append(var1);
      var3.append("':");
      return new VerificationInOrderFailure(StringUtil.join("No interactions wanted here:", var2, var3.toString(), var0.getLocation()));
   }

   public static MockitoException notAMockPassedToVerify(Class<?> var0) {
      String var1 = var0.getSimpleName();
      StringBuilder var2 = new StringBuilder();
      var2.append("Argument passed to verify() is of type ");
      var2.append(var1);
      var2.append(" and is not a mock!");
      return new NotAMockException(StringUtil.join(var2.toString(), "Make sure you place the parenthesis correctly!", "See the examples of correct verifications:", "    verify(mock).someMethod();", "    verify(mock, times(10)).someMethod();", "    verify(mock, atLeastOnce()).someMethod();"));
   }

   public static MockitoException notAMockPassedToVerifyNoMoreInteractions() {
      return new NotAMockException(StringUtil.join("Argument(s) passed is not a mock!", "Examples of correct verifications:", "    verifyNoMoreInteractions(mockOne, mockTwo);", "    verifyNoInteractions(mockOne, mockTwo);", ""));
   }

   public static MockitoException notAMockPassedToWhenMethod() {
      return new NotAMockException(StringUtil.join("Argument passed to when() is not a mock!", "Example of correct stubbing:", "    doThrow(new RuntimeException()).when(mock).someMethod();"));
   }

   public static MockitoException notAMockPassedWhenCreatingInOrder() {
      return new NotAMockException(StringUtil.join("Argument(s) passed is not a mock!", "Pass mocks that require verification in order.", "For example:", "    InOrder inOrder = inOrder(mockOne, mockTwo);"));
   }

   public static MockitoException notAnException() {
      return new MockitoException(StringUtil.join("Exception type cannot be null.", "This may happen with doThrow(Class)|thenThrow(Class) family of methods if passing null parameter."));
   }

   public static MockitoException nullPassedToVerify() {
      return new NullInsteadOfMockException(StringUtil.join("Argument passed to verify() should be a mock but is null!", "Examples of correct verifications:", "    verify(mock).someMethod();", "    verify(mock, times(10)).someMethod();", "    verify(mock, atLeastOnce()).someMethod();", "    not: verify(mock.someMethod());", "Also, if you use @Mock annotation don't miss openMocks()"));
   }

   public static MockitoException nullPassedToVerifyNoMoreInteractions() {
      return new NullInsteadOfMockException(StringUtil.join("Argument(s) passed is null!", "Examples of correct verifications:", "    verifyNoMoreInteractions(mockOne, mockTwo);", "    verifyNoInteractions(mockOne, mockTwo);"));
   }

   public static MockitoException nullPassedToWhenMethod() {
      return new NullInsteadOfMockException(StringUtil.join("Argument passed to when() is null!", "Example of correct stubbing:", "    doThrow(new RuntimeException()).when(mock).someMethod();", "Also, if you use @Mock annotation don't miss openMocks()"));
   }

   public static MockitoException nullPassedWhenCreatingInOrder() {
      return new NullInsteadOfMockException(StringUtil.join("Argument(s) passed is null!", "Pass mocks that require verification in order.", "For example:", "    InOrder inOrder = inOrder(mockOne, mockTwo);"));
   }

   public static MockitoException onlyVoidMethodsCanBeSetToDoNothing() {
      return new MockitoException(StringUtil.join("Only void methods can doNothing()!", "Example of correct use of doNothing():", "    doNothing().", "    doThrow(new RuntimeException())", "    .when(mock).someVoidMethod();", "Above means:", "someVoidMethod() does nothing the 1st time but throws an exception the 2nd time is called"));
   }

   private static StringBuilder possibleArgumentTypesOf(InvocationOnMock var0) {
      Class[] var3 = var0.getMethod().getParameterTypes();
      if (var3.length == 0) {
         return new StringBuilder("the method has no arguments.\n");
      } else {
         StringBuilder var4 = new StringBuilder("the possible argument indexes for this method are :\n");
         int var1 = 0;

         for(int var2 = var3.length; var1 < var2; ++var1) {
            var4.append("    [");
            var4.append(var1);
            if (var0.getMethod().isVarArgs() && var1 == var2 - 1) {
               var4.append("+] ");
               var4.append(var3[var1].getComponentType().getSimpleName());
               var4.append("  <- Vararg");
               var4.append("\n");
            } else {
               var4.append("] ");
               var4.append(var3[var1].getSimpleName());
               var4.append("\n");
            }
         }

         return var4;
      }
   }

   public static void potentialStubbingProblem(Invocation var0, Collection<Invocation> var1) {
      StringBuilder var3 = new StringBuilder();
      Iterator var7 = var1.iterator();

      for(int var2 = 1; var7.hasNext(); ++var2) {
         Invocation var4 = (Invocation)var7.next();
         var3.append("    ");
         var3.append(var2);
         var3.append(". ");
         var3.append(var4);
         var3.append("\n      ");
         var3.append(var4.getLocation());
         var3.append("\n");
      }

      var3.deleteCharAt(var3.length() - 1);
      String var8 = var0.getMethod().getName();
      StringBuilder var9 = new StringBuilder();
      var9.append(" - this invocation of '");
      var9.append(var8);
      var9.append("' method:");
      var8 = var9.toString();
      var9 = new StringBuilder();
      var9.append("    ");
      var9.append(var0);
      String var10 = var9.toString();
      Location var6 = var0.getLocation();
      StringBuilder var5 = new StringBuilder();
      var5.append("    ");
      var5.append(var6);
      throw new PotentialStubbingProblem(StringUtil.join("Strict stubbing argument mismatch. Please check:", var8, var10, var5.toString(), " - has following stubbing(s) with different arguments:", var3, "Typically, stubbing argument mismatch indicates user mistake when writing tests.", "Mockito fails early so that you can debug potential problem easily.", "However, there are legit scenarios when this exception generates false negative signal:", "  - stubbing the same method multiple times using 'given().will()' or 'when().then()' API", "    Please use 'will().given()' or 'doReturn().when()' API for stubbing.", "  - stubbed method is intentionally invoked with different arguments by code under test", "    Please use default or 'silent' JUnit Rule (equivalent of Strictness.LENIENT).", "For more information see javadoc for PotentialStubbingProblem class."));
   }

   public static void redundantMockitoListener(String var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append("Listener of type '");
      var1.append(var0);
      var1.append("' has already been added and not removed.");
      throw new RedundantListenerException(StringUtil.join("Problems adding Mockito listener.", var1.toString(), "It indicates that previous listener was not removed according to the API.", "When you add a listener, don't forget to remove the listener afterwards:", "  Mockito.framework().removeListener(myListener);", "For more information, see the javadoc for RedundantListenerException class."));
   }

   public static MockitoException reportNoSubMatchersFound(String var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append("No matchers found for additional matcher ");
      var1.append(var0);
      return new InvalidUseOfMatchersException(StringUtil.join(var1.toString(), LocationFactory.create(), ""));
   }

   public static MockitoException requiresAtLeastOneListener(String var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append(var0);
      var1.append("() requires at least one listener");
      return new MockitoException(var1.toString());
   }

   public static MockitoException serializableWontWorkForObjectsThatDontImplementSerializable(Class<?> var0) {
      String var1 = var0.getSimpleName();
      StringBuilder var2 = new StringBuilder();
      var2.append("You are using the setting 'withSettings().serializable()' however the type you are trying to mock '");
      var2.append(var1);
      var2.append("'");
      return new MockitoException(StringUtil.join(var2.toString(), "do not implement Serializable AND do not have a no-arg constructor.", "This combination is requested, otherwise you will get an 'java.io.InvalidClassException' when the mock will be serialized", "", "Also note that as requested by the Java serialization specification, the whole hierarchy need to implements Serializable,", "i.e. the top-most superclass has to implements Serializable.", ""));
   }

   public static MockitoException smartNullPointerException(String var0, Location var1) {
      return new SmartNullPointerException(StringUtil.join("You have a NullPointerException here:", LocationFactory.create(), "because this method call was *not* stubbed correctly:", var1, var0, ""));
   }

   public static MockitoException spyAndDelegateAreMutuallyExclusive() {
      return new MockitoException(StringUtil.join("Settings should not define a spy instance and a delegated instance at the same time."));
   }

   public static MockitoException strictnessDoesNotAcceptNullParameter() {
      return new MockitoException("strictness() does not accept null parameter");
   }

   public static MockitoException stubPassedToVerify(Object var0) {
      MockName var2 = MockUtil.getMockName(var0);
      StringBuilder var1 = new StringBuilder();
      var1.append("Argument \"");
      var1.append(var2);
      var1.append("\" passed to verify is a stubOnly() mock which cannot be verified.");
      return new CannotVerifyStubOnlyMock(StringUtil.join(var1.toString(), "If you intend to verify invocations on this mock, don't use stubOnly() in its MockSettings."));
   }

   public static MockitoAssertionError tooFewActualInvocations(Discrepancy var0, DescribedInvocation var1, List<Location> var2) {
      return new TooFewActualInvocations(createTooFewInvocationsMessage(var0, var1, var2));
   }

   public static MockitoAssertionError tooFewActualInvocationsInOrder(Discrepancy var0, DescribedInvocation var1, List<Location> var2) {
      String var4 = createTooFewInvocationsMessage(var0, var1, var2);
      StringBuilder var3 = new StringBuilder();
      var3.append("Verification in order failure:");
      var3.append(var4);
      return new VerificationInOrderFailure(StringUtil.join(var3.toString()));
   }

   public static MockitoAssertionError tooManyActualInvocations(int var0, int var1, DescribedInvocation var2, List<Location> var3) {
      return new TooManyActualInvocations(createTooManyInvocationsMessage(var0, var1, var2, var3));
   }

   public static MockitoAssertionError tooManyActualInvocationsInOrder(int var0, int var1, DescribedInvocation var2, List<Location> var3) {
      String var5 = createTooManyInvocationsMessage(var0, var1, var2, var3);
      StringBuilder var4 = new StringBuilder();
      var4.append("Verification in order failure:");
      var4.append(var5);
      return new VerificationInOrderFailure(StringUtil.join(var4.toString()));
   }

   public static void unfinishedMockingSession() {
      throw new UnfinishedMockingSessionException(StringUtil.join("Unfinished mocking session detected.", "Previous MockitoSession was not concluded with 'finishMocking()'.", "For examples of correct usage see javadoc for MockitoSession class."));
   }

   public static MockitoException unfinishedStubbing(Location var0) {
      return new UnfinishedStubbingException(StringUtil.join("Unfinished stubbing detected here:", var0, "", "E.g. thenReturn() may be missing.", "Examples of correct stubbing:", "    when(mock.isOk()).thenReturn(true);", "    when(mock.isOk()).thenThrow(exception);", "    doThrow(exception).when(mock).someVoidMethod();", "Hints:", " 1. missing thenReturn()", " 2. you are trying to stub a final method, which is not supported", " 3. you are stubbing the behaviour of another mock inside before 'thenReturn' instruction is completed", ""));
   }

   public static MockitoException unfinishedVerificationException(Location var0) {
      return new UnfinishedVerificationException(StringUtil.join("Missing method call for verify(mock) here:", var0, "", "Example of correct verification:", "    verify(mock).doSomething()", "", "Also, this error might show up because you verify either of: final/private/equals()/hashCode() methods.", "Those methods *cannot* be stubbed/verified.", "Mocking methods declared on non-public parent classes is not supported.", ""));
   }

   public static void unncessaryStubbingException(List<Invocation> var0) {
      throw formatUnncessaryStubbingException((Class)null, var0);
   }

   public static MockitoException unsupportedCombinationOfAnnotations(String var0, String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("This combination of annotations is not permitted on a single field:\n@");
      var2.append(var0);
      var2.append(" and @");
      var2.append(var1);
      return new MockitoException(var2.toString());
   }

   public static MockitoException usingConstructorWithFancySerializable(SerializableMode var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append("Mocks instantiated with constructor cannot be combined with ");
      var1.append(var0);
      var1.append(" serialization mode.");
      return new MockitoException(var1.toString());
   }

   public static MoreThanAllowedActualInvocations wantedAtMostX(int var0, int var1) {
      String var3 = Pluralizer.pluralize(var0);
      StringBuilder var2 = new StringBuilder();
      var2.append("Wanted at most ");
      var2.append(var3);
      var2.append(" but was ");
      var2.append(var1);
      return new MoreThanAllowedActualInvocations(StringUtil.join(var2.toString()));
   }

   public static MockitoAssertionError wantedButNotInvoked(DescribedInvocation var0) {
      return new WantedButNotInvoked(createWantedButNotInvokedMessage(var0));
   }

   public static MockitoAssertionError wantedButNotInvoked(DescribedInvocation var0, List<? extends DescribedInvocation> var1) {
      String var5;
      if (var1.isEmpty()) {
         var5 = "Actually, there were zero interactions with this mock.\n";
      } else {
         StringBuilder var2 = new StringBuilder("\nHowever, there ");
         var2.append(Pluralizer.were_exactly_x_interactions(var1.size()));
         var2.append(" with this mock:\n");
         Iterator var6 = var1.iterator();

         while(var6.hasNext()) {
            DescribedInvocation var3 = (DescribedInvocation)var6.next();
            var2.append(var3);
            var2.append("\n");
            var2.append(var3.getLocation());
            var2.append("\n\n");
         }

         var5 = var2.toString();
      }

      String var7 = createWantedButNotInvokedMessage(var0);
      StringBuilder var4 = new StringBuilder();
      var4.append(var7);
      var4.append(var5);
      return new WantedButNotInvoked(var4.toString());
   }

   public static MockitoAssertionError wantedButNotInvokedInOrder(DescribedInvocation var0, DescribedInvocation var1) {
      return new VerificationInOrderFailure(StringUtil.join("Verification in order failure", "Wanted but not invoked:", var0.toString(), LocationFactory.create(), "Wanted anywhere AFTER following interaction:", var1.toString(), var1.getLocation(), ""));
   }

   public static MockitoException wrongTypeOfArgumentToReturn(InvocationOnMock var0, String var1, Class<?> var2, int var3) {
      String var4 = var2.getSimpleName();
      StringBuilder var8 = new StringBuilder();
      var8.append("The argument of type '");
      var8.append(var4);
      var8.append("' cannot be returned because the following ");
      String var9 = var8.toString();
      StringBuilder var10 = new StringBuilder();
      var10.append("method should return the type '");
      var10.append(var1);
      var10.append("'");
      var1 = var10.toString();
      MockName var6 = MockUtil.getMockName(var0.getMock());
      var4 = var0.getMethod().getName();
      StringBuilder var5 = new StringBuilder();
      var5.append(" -> ");
      var5.append(var6);
      var5.append(".");
      var5.append(var4);
      var5.append("()");
      var4 = var5.toString();
      StringBuilder var7 = possibleArgumentTypesOf(var0);
      var5 = new StringBuilder();
      var5.append("Position of the wanted argument is ");
      var5.append(var3);
      var5.append(" and ");
      var5.append(var7);
      return new WrongTypeOfReturnValue(StringUtil.join(var9, var1, var4, "", "The reason for this error can be :", "1. The wanted argument position is incorrect.", "2. The answer is used on the wrong interaction.", "", var5.toString(), "***", "However if you're still unsure why you're getting above error read on.", "Due to the nature of the syntax above problem might occur because:", "1. This exception *might* occur in wrongly written multi-threaded tests.", "   Please refer to Mockito FAQ on limitations of concurrency testing.", "2. A spy is stubbed using when(spy.foo()).then() syntax. It is safer to stub spies - ", "   - with doReturn|Throw() family of methods. More in javadocs for Mockito.spy() method.", ""));
   }

   public static MockitoException wrongTypeOfReturnValue(String var0, String var1, String var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append(var1);
      var3.append(" cannot be returned by ");
      var3.append(var2);
      var3.append("()");
      var1 = var3.toString();
      var3 = new StringBuilder();
      var3.append(var2);
      var3.append("() should return ");
      var3.append(var0);
      return new WrongTypeOfReturnValue(StringUtil.join(var1, var3.toString(), "***", "If you're unsure why you're getting above error read on.", "Due to the nature of the syntax above problem might occur because:", "1. This exception *might* occur in wrongly written multi-threaded tests.", "   Please refer to Mockito FAQ on limitations of concurrency testing.", "2. A spy is stubbed using when(spy.foo()).then() syntax. It is safer to stub spies - ", "   - with doReturn|Throw() family of methods. More in javadocs for Mockito.spy() method.", ""));
   }

   public static MockitoException wrongTypeReturnedByDefaultAnswer(Object var0, String var1, String var2, String var3) {
      StringBuilder var4 = new StringBuilder();
      var4.append(var2);
      var4.append(" cannot be returned by ");
      var4.append(var3);
      var4.append("()");
      var2 = var4.toString();
      var4 = new StringBuilder();
      var4.append(var3);
      var4.append("() should return ");
      var4.append(var1);
      var1 = var4.toString();
      MockName var6 = MockUtil.getMockName(var0);
      StringBuilder var5 = new StringBuilder();
      var5.append("The default answer of ");
      var5.append(var6);
      var5.append(" that was configured on the mock is probably incorrectly implemented.");
      return new WrongTypeOfReturnValue(StringUtil.join("Default answer returned a result with the wrong type:", var2, var1, "", var5.toString(), ""));
   }
}
