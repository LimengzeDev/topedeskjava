package org.mockito;

import org.mockito.internal.stubbing.answers.CallsRealMethods;
import org.mockito.internal.stubbing.defaultanswers.GloballyConfiguredAnswer;
import org.mockito.internal.stubbing.defaultanswers.ReturnsDeepStubs;
import org.mockito.internal.stubbing.defaultanswers.ReturnsMocks;
import org.mockito.internal.stubbing.defaultanswers.ReturnsSmartNulls;
import org.mockito.internal.stubbing.defaultanswers.TriesToReturnSelf;
import org.mockito.invocation.InvocationOnMock;
import org.mockito.stubbing.Answer;

public enum Answers implements Answer<Object> {
   private static final Answers[] $VALUES;
   CALLS_REAL_METHODS,
   RETURNS_DEEP_STUBS,
   RETURNS_DEFAULTS,
   RETURNS_MOCKS,
   RETURNS_SELF,
   RETURNS_SMART_NULLS;

   private final Answer<Object> implementation;

   static {
      Answers var0 = new Answers("RETURNS_DEFAULTS", 0, new GloballyConfiguredAnswer());
      RETURNS_DEFAULTS = var0;
      Answers var2 = new Answers("RETURNS_SMART_NULLS", 1, new ReturnsSmartNulls());
      RETURNS_SMART_NULLS = var2;
      Answers var4 = new Answers("RETURNS_MOCKS", 2, new ReturnsMocks());
      RETURNS_MOCKS = var4;
      Answers var5 = new Answers("RETURNS_DEEP_STUBS", 3, new ReturnsDeepStubs());
      RETURNS_DEEP_STUBS = var5;
      Answers var3 = new Answers("CALLS_REAL_METHODS", 4, new CallsRealMethods());
      CALLS_REAL_METHODS = var3;
      Answers var1 = new Answers("RETURNS_SELF", 5, new TriesToReturnSelf());
      RETURNS_SELF = var1;
      $VALUES = new Answers[]{var0, var2, var4, var5, var3, var1};
   }

   private Answers(Answer var3) {
      this.implementation = var3;
   }

   public Object answer(InvocationOnMock var1) throws Throwable {
      return this.implementation.answer(var1);
   }
}
