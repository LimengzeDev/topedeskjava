package org.mockito.internal.stubbing;

import org.mockito.internal.MockitoCore;
import org.mockito.quality.Strictness;
import org.mockito.stubbing.Answer;
import org.mockito.stubbing.LenientStubber;
import org.mockito.stubbing.OngoingStubbing;
import org.mockito.stubbing.Stubber;

public class DefaultLenientStubber implements LenientStubber {
   private static final MockitoCore MOCKITO_CORE = new MockitoCore();

   private static Stubber stubber() {
      return MOCKITO_CORE.stubber(Strictness.LENIENT);
   }

   public Stubber doAnswer(Answer var1) {
      return stubber().doAnswer(var1);
   }

   public Stubber doCallRealMethod() {
      return stubber().doCallRealMethod();
   }

   public Stubber doNothing() {
      return stubber().doNothing();
   }

   public Stubber doReturn(Object var1) {
      return stubber().doReturn(var1);
   }

   public Stubber doReturn(Object var1, Object... var2) {
      return stubber().doReturn(var1, var2);
   }

   public Stubber doThrow(Class<? extends Throwable> var1) {
      return stubber().doThrow(var1);
   }

   public Stubber doThrow(Class<? extends Throwable> var1, Class<? extends Throwable>... var2) {
      return stubber().doThrow(var1, var2);
   }

   public Stubber doThrow(Throwable... var1) {
      return stubber().doThrow(var1);
   }

   public <T> OngoingStubbing<T> when(T var1) {
      OngoingStubbingImpl var2 = (OngoingStubbingImpl)MOCKITO_CORE.when(var1);
      var2.setStrictness(Strictness.LENIENT);
      return var2;
   }
}
