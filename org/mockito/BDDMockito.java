package org.mockito;

import org.mockito.stubbing.Answer;
import org.mockito.stubbing.OngoingStubbing;
import org.mockito.stubbing.Stubber;
import org.mockito.verification.VerificationMode;

public class BDDMockito extends Mockito {
   public static <T> BDDMyOngoingStubbing<T> given(T var0) {
      return new BDDOngoingStubbingImpl(Mockito.when(var0));
   }

   public static <T> Then<T> then(T var0) {
      return new ThenImpl(var0);
   }

   public static BDDStubber will(Answer<?> var0) {
      return new BDDStubberImpl(Mockito.doAnswer(var0));
   }

   public static BDDStubber willAnswer(Answer<?> var0) {
      return new BDDStubberImpl(Mockito.doAnswer(var0));
   }

   public static BDDStubber willCallRealMethod() {
      return new BDDStubberImpl(Mockito.doCallRealMethod());
   }

   public static BDDStubber willDoNothing() {
      return new BDDStubberImpl(Mockito.doNothing());
   }

   public static BDDStubber willReturn(Object var0) {
      return new BDDStubberImpl(Mockito.doReturn(var0));
   }

   public static BDDStubber willReturn(Object var0, Object... var1) {
      return new BDDStubberImpl(Mockito.doReturn(var0, var1));
   }

   public static BDDStubber willThrow(Class<? extends Throwable> var0) {
      return new BDDStubberImpl(Mockito.doThrow(var0));
   }

   public static BDDStubber willThrow(Class<? extends Throwable> var0, Class<? extends Throwable>... var1) {
      return new BDDStubberImpl(Mockito.doThrow(var0, var1));
   }

   public static BDDStubber willThrow(Throwable... var0) {
      return new BDDStubberImpl(Mockito.doThrow(var0));
   }

   public interface BDDMyOngoingStubbing<T> {
      <M> M getMock();

      BDDMyOngoingStubbing<T> will(Answer<?> var1);

      BDDMyOngoingStubbing<T> willAnswer(Answer<?> var1);

      BDDMyOngoingStubbing<T> willCallRealMethod();

      BDDMyOngoingStubbing<T> willReturn(T var1);

      BDDMyOngoingStubbing<T> willReturn(T var1, T... var2);

      BDDMyOngoingStubbing<T> willThrow(Class<? extends Throwable> var1);

      BDDMyOngoingStubbing<T> willThrow(Class<? extends Throwable> var1, Class<? extends Throwable>... var2);

      BDDMyOngoingStubbing<T> willThrow(Throwable... var1);
   }

   private static class BDDOngoingStubbingImpl<T> implements BDDMyOngoingStubbing<T> {
      private final OngoingStubbing<T> mockitoOngoingStubbing;

      public BDDOngoingStubbingImpl(OngoingStubbing<T> var1) {
         this.mockitoOngoingStubbing = var1;
      }

      public <M> M getMock() {
         return this.mockitoOngoingStubbing.getMock();
      }

      public BDDMyOngoingStubbing<T> will(Answer<?> var1) {
         return new BDDOngoingStubbingImpl(this.mockitoOngoingStubbing.then(var1));
      }

      public BDDMyOngoingStubbing<T> willAnswer(Answer<?> var1) {
         return new BDDOngoingStubbingImpl(this.mockitoOngoingStubbing.thenAnswer(var1));
      }

      public BDDMyOngoingStubbing<T> willCallRealMethod() {
         return new BDDOngoingStubbingImpl(this.mockitoOngoingStubbing.thenCallRealMethod());
      }

      public BDDMyOngoingStubbing<T> willReturn(T var1) {
         return new BDDOngoingStubbingImpl(this.mockitoOngoingStubbing.thenReturn(var1));
      }

      public BDDMyOngoingStubbing<T> willReturn(T var1, T... var2) {
         return new BDDOngoingStubbingImpl(this.mockitoOngoingStubbing.thenReturn(var1, var2));
      }

      public BDDMyOngoingStubbing<T> willThrow(Class<? extends Throwable> var1) {
         return new BDDOngoingStubbingImpl(this.mockitoOngoingStubbing.thenThrow(var1));
      }

      public BDDMyOngoingStubbing<T> willThrow(Class<? extends Throwable> var1, Class<? extends Throwable>... var2) {
         return new BDDOngoingStubbingImpl(this.mockitoOngoingStubbing.thenThrow(var1, var2));
      }

      public BDDMyOngoingStubbing<T> willThrow(Throwable... var1) {
         return new BDDOngoingStubbingImpl(this.mockitoOngoingStubbing.thenThrow(var1));
      }
   }

   public interface BDDStubber {
      <T> T given(T var1);

      BDDStubber will(Answer<?> var1);

      BDDStubber willAnswer(Answer<?> var1);

      BDDStubber willCallRealMethod();

      BDDStubber willDoNothing();

      BDDStubber willReturn(Object var1);

      BDDStubber willReturn(Object var1, Object... var2);

      BDDStubber willThrow(Class<? extends Throwable> var1);

      BDDStubber willThrow(Class<? extends Throwable> var1, Class<? extends Throwable>... var2);

      BDDStubber willThrow(Throwable... var1);
   }

   private static class BDDStubberImpl implements BDDStubber {
      private final Stubber mockitoStubber;

      public BDDStubberImpl(Stubber var1) {
         this.mockitoStubber = var1;
      }

      public <T> T given(T var1) {
         return this.mockitoStubber.when(var1);
      }

      public BDDStubber will(Answer<?> var1) {
         return new BDDStubberImpl(this.mockitoStubber.doAnswer(var1));
      }

      public BDDStubber willAnswer(Answer<?> var1) {
         return new BDDStubberImpl(this.mockitoStubber.doAnswer(var1));
      }

      public BDDStubber willCallRealMethod() {
         return new BDDStubberImpl(this.mockitoStubber.doCallRealMethod());
      }

      public BDDStubber willDoNothing() {
         return new BDDStubberImpl(this.mockitoStubber.doNothing());
      }

      public BDDStubber willReturn(Object var1) {
         return new BDDStubberImpl(this.mockitoStubber.doReturn(var1));
      }

      public BDDStubber willReturn(Object var1, Object... var2) {
         return new BDDStubberImpl(this.mockitoStubber.doReturn(var1).doReturn(var2));
      }

      public BDDStubber willThrow(Class<? extends Throwable> var1) {
         return new BDDStubberImpl(this.mockitoStubber.doThrow(var1));
      }

      public BDDStubber willThrow(Class<? extends Throwable> var1, Class<? extends Throwable>... var2) {
         return new BDDStubberImpl(this.mockitoStubber.doThrow(var1, var2));
      }

      public BDDStubber willThrow(Throwable... var1) {
         return new BDDStubberImpl(this.mockitoStubber.doThrow(var1));
      }
   }

   public interface Then<T> {
      T should();

      T should(InOrder var1);

      T should(InOrder var1, VerificationMode var2);

      T should(VerificationMode var1);

      void shouldHaveNoInteractions();

      void shouldHaveNoMoreInteractions();
   }

   private static class ThenImpl<T> implements Then<T> {
      private final T mock;

      ThenImpl(T var1) {
         this.mock = var1;
      }

      public T should() {
         return Mockito.verify(this.mock);
      }

      public T should(InOrder var1) {
         return var1.verify(this.mock);
      }

      public T should(InOrder var1, VerificationMode var2) {
         return var1.verify(this.mock, var2);
      }

      public T should(VerificationMode var1) {
         return Mockito.verify(this.mock, var1);
      }

      public void shouldHaveNoInteractions() {
         Mockito.verifyNoInteractions(this.mock);
      }

      public void shouldHaveNoMoreInteractions() {
         Mockito.verifyNoMoreInteractions(this.mock);
      }
   }
}
