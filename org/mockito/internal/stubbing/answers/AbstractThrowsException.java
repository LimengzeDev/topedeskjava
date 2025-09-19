package org.mockito.internal.stubbing.answers;

import org.mockito.internal.exceptions.Reporter;
import org.mockito.internal.exceptions.stacktrace.ConditionalStackTraceFilter;
import org.mockito.internal.util.MockUtil;
import org.mockito.invocation.InvocationOnMock;
import org.mockito.stubbing.Answer;
import org.mockito.stubbing.ValidableAnswer;

public abstract class AbstractThrowsException implements Answer<Object>, ValidableAnswer {
   private final ConditionalStackTraceFilter filter = new ConditionalStackTraceFilter();

   public Object answer(InvocationOnMock var1) throws Throwable {
      Throwable var3 = this.getThrowable();
      if (var3 != null) {
         if (!MockUtil.isMock(var3)) {
            Throwable var2 = var3.fillInStackTrace();
            if (var2 == null) {
               throw var3;
            } else {
               this.filter.filter(var2);
               throw var2;
            }
         } else {
            throw var3;
         }
      } else {
         throw new IllegalStateException("throwable is null: you shall not call #answer if #validateFor fails!");
      }
   }

   protected abstract Throwable getThrowable();

   public void validateFor(InvocationOnMock var1) {
      Throwable var2 = this.getThrowable();
      if (var2 != null) {
         if (!(var2 instanceof RuntimeException) && !(var2 instanceof Error)) {
            if (!(new InvocationInfo(var1)).isValidException(var2)) {
               throw Reporter.checkedExceptionInvalid(var2);
            }
         }
      } else {
         throw Reporter.cannotStubWithNullThrowable();
      }
   }
}
