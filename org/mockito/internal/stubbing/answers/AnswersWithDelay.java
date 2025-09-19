package org.mockito.internal.stubbing.answers;

import java.io.Serializable;
import java.util.concurrent.TimeUnit;
import org.mockito.invocation.InvocationOnMock;
import org.mockito.stubbing.Answer;
import org.mockito.stubbing.ValidableAnswer;

public class AnswersWithDelay implements Answer<Object>, ValidableAnswer, Serializable {
   private static final long serialVersionUID = 2177950597971260246L;
   private final Answer<Object> answer;
   private final long sleepyTime;

   public AnswersWithDelay(long var1, Answer<Object> var3) {
      this.sleepyTime = var1;
      this.answer = var3;
   }

   public Object answer(InvocationOnMock var1) throws Throwable {
      TimeUnit.MILLISECONDS.sleep(this.sleepyTime);
      return this.answer.answer(var1);
   }

   public void validateFor(InvocationOnMock var1) {
      Answer var2 = this.answer;
      if (var2 instanceof ValidableAnswer) {
         ((ValidableAnswer)var2).validateFor(var1);
      }

   }
}
