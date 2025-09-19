package org.mockito.internal.handler;

import org.mockito.internal.creation.settings.CreationSettings;
import org.mockito.internal.invocation.InvocationMatcher;
import org.mockito.internal.invocation.MatchersBinder;
import org.mockito.internal.listeners.StubbingLookupNotifier;
import org.mockito.internal.progress.ThreadSafeMockingProgress;
import org.mockito.internal.stubbing.InvocationContainerImpl;
import org.mockito.internal.stubbing.OngoingStubbingImpl;
import org.mockito.internal.stubbing.StubbedInvocationMatcher;
import org.mockito.internal.stubbing.answers.DefaultAnswerValidator;
import org.mockito.internal.util.MockUtil;
import org.mockito.internal.verification.MockAwareVerificationMode;
import org.mockito.internal.verification.VerificationDataImpl;
import org.mockito.invocation.Invocation;
import org.mockito.invocation.InvocationContainer;
import org.mockito.invocation.MockHandler;
import org.mockito.mock.MockCreationSettings;
import org.mockito.verification.VerificationMode;

public class MockHandlerImpl<T> implements MockHandler<T> {
   private static final long serialVersionUID = -2917871070982574165L;
   InvocationContainerImpl invocationContainer;
   MatchersBinder matchersBinder = new MatchersBinder();
   private final MockCreationSettings<T> mockSettings;

   public MockHandlerImpl(MockCreationSettings<T> var1) {
      this.mockSettings = var1;
      this.matchersBinder = new MatchersBinder();
      this.invocationContainer = new InvocationContainerImpl(var1);
   }

   public InvocationContainer getInvocationContainer() {
      return this.invocationContainer;
   }

   public MockCreationSettings<T> getMockSettings() {
      return this.mockSettings;
   }

   public Object handle(Invocation var1) throws Throwable {
      if (this.invocationContainer.hasAnswersForStubbing()) {
         InvocationMatcher var12 = this.matchersBinder.bindMatchers(ThreadSafeMockingProgress.mockingProgress().getArgumentMatcherStorage(), var1);
         this.invocationContainer.setMethodForStubbing(var12);
         return null;
      } else {
         VerificationMode var2 = ThreadSafeMockingProgress.mockingProgress().pullVerificationMode();
         InvocationMatcher var3 = this.matchersBinder.bindMatchers(ThreadSafeMockingProgress.mockingProgress().getArgumentMatcherStorage(), var1);
         ThreadSafeMockingProgress.mockingProgress().validateState();
         if (var2 != null) {
            if (MockUtil.areSameMocks(((MockAwareVerificationMode)var2).getMock(), var1.getMock())) {
               var2.verify(new VerificationDataImpl(this.invocationContainer, var3));
               return null;
            }

            ThreadSafeMockingProgress.mockingProgress().verificationStarted(var2);
         }

         this.invocationContainer.setInvocationForPotentialStubbing(var3);
         OngoingStubbingImpl var13 = new OngoingStubbingImpl(this.invocationContainer);
         ThreadSafeMockingProgress.mockingProgress().reportOngoingStubbing(var13);
         StubbedInvocationMatcher var4 = this.invocationContainer.findAnswerFor(var1);
         StubbingLookupNotifier.notifyStubbedAnswerLookup(var1, var4, this.invocationContainer.getStubbingsAscending(), (CreationSettings)this.mockSettings);
         if (var4 != null) {
            var4.captureArgumentsFrom(var1);

            Object var11;
            try {
               var11 = var4.answer(var1);
            } finally {
               ThreadSafeMockingProgress.mockingProgress().reportOngoingStubbing(var13);
            }

            return var11;
         } else {
            Object var14;
            try {
               var14 = this.mockSettings.getDefaultAnswer().answer(var1);
               DefaultAnswerValidator.validateReturnValueFor(var1, var14);
            } finally {
               this.invocationContainer.resetInvocationForPotentialStubbing(var3);
               ThreadSafeMockingProgress.mockingProgress().reportOngoingStubbing(var13);
            }

            return var14;
         }
      }
   }
}
