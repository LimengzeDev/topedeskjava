package org.mockito.internal;

import org.mockito.MockedStatic;
import org.mockito.MockedStatic$-CC;
import org.mockito.MockingDetails;
import org.mockito.Mockito;
import org.mockito.exceptions.base.MockitoAssertionError;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.internal.debugging.LocationFactory;
import org.mockito.internal.exceptions.Reporter;
import org.mockito.internal.invocation.InvocationMatcher;
import org.mockito.internal.listeners.VerificationStartedNotifier;
import org.mockito.internal.progress.MockingProgress;
import org.mockito.internal.progress.ThreadSafeMockingProgress;
import org.mockito.internal.util.MockUtil;
import org.mockito.internal.util.StringUtil;
import org.mockito.internal.verification.MockAwareVerificationMode;
import org.mockito.internal.verification.VerificationDataImpl;
import org.mockito.internal.verification.VerificationModeFactory;
import org.mockito.invocation.Location;
import org.mockito.plugins.MockMaker;
import org.mockito.stubbing.OngoingStubbing;
import org.mockito.verification.VerificationMode;

public final class MockedStaticImpl<T> implements MockedStatic<T> {
   private boolean closed;
   private final MockMaker.StaticMockControl<T> control;
   private final Location location = LocationFactory.create();

   protected MockedStaticImpl(MockMaker.StaticMockControl<T> var1) {
      this.control = var1;
   }

   private void assertNotClosed() {
      if (this.closed) {
         throw new MockitoException(StringUtil.join("The static mock created at", this.location.toString(), "is already resolved and cannot longer be used"));
      }
   }

   public void clearInvocations() {
      this.assertNotClosed();
      MockingProgress var1 = ThreadSafeMockingProgress.mockingProgress();
      var1.validateState();
      var1.reset();
      var1.resetOngoingStubbing();
      MockUtil.getInvocationContainer(this.control.getType()).clearInvocations();
   }

   public void close() {
      this.assertNotClosed();
      this.closed = true;
      this.control.disable();
   }

   public void closeOnDemand() {
      if (!this.closed) {
         this.close();
      }

   }

   public boolean isClosed() {
      return this.closed;
   }

   public void reset() {
      this.assertNotClosed();
      MockingProgress var1 = ThreadSafeMockingProgress.mockingProgress();
      var1.validateState();
      var1.reset();
      var1.resetOngoingStubbing();
      MockUtil.resetMock(this.control.getType());
   }

   public String toString() {
      String var2 = this.control.getType().getName();
      StringBuilder var1 = new StringBuilder();
      var1.append("static mock for ");
      var1.append(var2);
      return var1.toString();
   }

   // $FF: synthetic method
   public void verify(MockedStatic.Verification var1) {
      MockedStatic$-CC.$default$verify(this, var1);
   }

   public void verify(MockedStatic.Verification var1, VerificationMode var2) {
      this.assertNotClosed();
      MockingDetails var3 = Mockito.mockingDetails(this.control.getType());
      VerificationStartedNotifier.notifyVerificationStarted(var3.getMockHandler().getMockSettings().getVerificationStartedListeners(), var3);
      MockingProgress var14 = ThreadSafeMockingProgress.mockingProgress();
      var2 = var14.maybeVerifyLazily(var2);
      var14.verificationStarted(new MockAwareVerificationMode(this.control.getType(), var2, var14.verificationListeners()));

      Object var12;
      try {
         try {
            var1.apply();
            return;
         } catch (MockitoException var9) {
            var12 = var9;
         } catch (MockitoAssertionError var10) {
            var12 = var10;
         }
      } catch (Throwable var11) {
         String var13 = this.control.getType().getName();
         StringBuilder var15 = new StringBuilder();
         var15.append("To correctly verify a stub, invoke a single static method of ");
         var15.append(var13);
         var15.append(" in the provided lambda.");
         var13 = var15.toString();
         String var4 = this.control.getType().getSimpleName();
         var15 = new StringBuilder();
         var15.append("() -> ");
         var15.append(var4);
         var15.append(".sample()");
         String var5 = var15.toString();
         var4 = this.control.getType().getSimpleName();
         var15 = new StringBuilder();
         var15.append(var4);
         var15.append("::sample");
         throw new MockitoException(StringUtil.join("An unexpected error occurred while verifying a static stub", "", var13, "For example, if a method 'sample' was defined, provide a lambda or anonymous class containing the code", "", var5, "or", var15.toString()), var11);
      }

      throw var12;
   }

   public void verifyNoInteractions() {
      this.assertNotClosed();
      ThreadSafeMockingProgress.mockingProgress().validateState();
      VerificationDataImpl var1 = new VerificationDataImpl(MockUtil.getInvocationContainer(this.control.getType()), (InvocationMatcher)null);
      VerificationModeFactory.noInteractions().verify(var1);
   }

   public void verifyNoMoreInteractions() {
      this.assertNotClosed();
      ThreadSafeMockingProgress.mockingProgress().validateState();
      VerificationDataImpl var1 = new VerificationDataImpl(MockUtil.getInvocationContainer(this.control.getType()), (InvocationMatcher)null);
      VerificationModeFactory.noMoreInteractions().verify(var1);
   }

   public <S> OngoingStubbing<S> when(MockedStatic.Verification var1) {
      label46: {
         this.assertNotClosed();

         label43: {
            try {
               var1.apply();
               break label43;
            } catch (MockitoException var5) {
            } finally {
               break label43;
            }

         }

         MockingProgress var7 = ThreadSafeMockingProgress.mockingProgress();
         var7.stubbingStarted();
         OngoingStubbing var2 = var7.pullOngoingStubbing();
         if (var2 != null) {
            return var2;
         } else {
            var7.reset();
            throw Reporter.missingMethodInvocation();
         }
      }
   }
}
