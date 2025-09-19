package org.mockito.internal.stubbing.answers;

import java.lang.reflect.Method;
import org.mockito.invocation.InvocationOnMock;
import org.mockito.stubbing.Answer;
import org.mockito.stubbing.Answer1;
import org.mockito.stubbing.Answer2;
import org.mockito.stubbing.Answer3;
import org.mockito.stubbing.Answer4;
import org.mockito.stubbing.Answer5;
import org.mockito.stubbing.Answer6;
import org.mockito.stubbing.VoidAnswer1;
import org.mockito.stubbing.VoidAnswer2;
import org.mockito.stubbing.VoidAnswer3;
import org.mockito.stubbing.VoidAnswer4;
import org.mockito.stubbing.VoidAnswer5;
import org.mockito.stubbing.VoidAnswer6;

public class AnswerFunctionalInterfaces {
   private AnswerFunctionalInterfaces() {
   }

   private static Method findAnswerMethod(Class<?> var0, int var1) {
      Method[] var4 = var0.getDeclaredMethods();
      int var3 = var4.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         Method var5 = var4[var2];
         if (!var5.isBridge() && var5.getName().equals("answer") && var5.getParameterTypes().length == var1) {
            return var5;
         }
      }

      String var7 = var0.getName();
      StringBuilder var6 = new StringBuilder();
      var6.append("Failed to find answer() method on the supplied class: ");
      var6.append(var7);
      var6.append(", with the supplied number of parameters: ");
      var6.append(var1);
      throw new IllegalStateException(var6.toString());
   }

   private static <A> A lastParameter(InvocationOnMock var0, Method var1, int var2) {
      Method var3 = var0.getMethod();
      if (var3.isVarArgs() && var3.getParameterTypes().length == var2 + 1) {
         Class var4 = var3.getParameterTypes()[var2];
         if (var1.getParameterTypes()[var2].isAssignableFrom(var4)) {
            return var0.getRawArguments()[var2];
         }
      }

      return var0.getArgument(var2);
   }

   public static <T, A> Answer<T> toAnswer(Answer1<T, A> var0) {
      return new Answer<T>(var0, findAnswerMethod(var0.getClass(), 1)) {
         final Answer1 val$answer;
         final Method val$answerMethod;

         {
            this.val$answer = var1;
            this.val$answerMethod = var2;
         }

         public T answer(InvocationOnMock var1) throws Throwable {
            return this.val$answer.answer(AnswerFunctionalInterfaces.lastParameter(var1, this.val$answerMethod, 0));
         }
      };
   }

   public static <T, A, B> Answer<T> toAnswer(Answer2<T, A, B> var0) {
      return new Answer<T>(var0, findAnswerMethod(var0.getClass(), 2)) {
         final Answer2 val$answer;
         final Method val$answerMethod;

         {
            this.val$answer = var1;
            this.val$answerMethod = var2;
         }

         public T answer(InvocationOnMock var1) throws Throwable {
            return this.val$answer.answer(var1.getArgument(0), AnswerFunctionalInterfaces.lastParameter(var1, this.val$answerMethod, 1));
         }
      };
   }

   public static <T, A, B, C> Answer<T> toAnswer(Answer3<T, A, B, C> var0) {
      return new Answer<T>(var0, findAnswerMethod(var0.getClass(), 3)) {
         final Answer3 val$answer;
         final Method val$answerMethod;

         {
            this.val$answer = var1;
            this.val$answerMethod = var2;
         }

         public T answer(InvocationOnMock var1) throws Throwable {
            return this.val$answer.answer(var1.getArgument(0), var1.getArgument(1), AnswerFunctionalInterfaces.lastParameter(var1, this.val$answerMethod, 2));
         }
      };
   }

   public static <T, A, B, C, D> Answer<T> toAnswer(Answer4<T, A, B, C, D> var0) {
      return new Answer<T>(var0, findAnswerMethod(var0.getClass(), 4)) {
         final Answer4 val$answer;
         final Method val$answerMethod;

         {
            this.val$answer = var1;
            this.val$answerMethod = var2;
         }

         public T answer(InvocationOnMock var1) throws Throwable {
            return this.val$answer.answer(var1.getArgument(0), var1.getArgument(1), var1.getArgument(2), AnswerFunctionalInterfaces.lastParameter(var1, this.val$answerMethod, 3));
         }
      };
   }

   public static <T, A, B, C, D, E> Answer<T> toAnswer(Answer5<T, A, B, C, D, E> var0) {
      return new Answer<T>(var0, findAnswerMethod(var0.getClass(), 5)) {
         final Answer5 val$answer;
         final Method val$answerMethod;

         {
            this.val$answer = var1;
            this.val$answerMethod = var2;
         }

         public T answer(InvocationOnMock var1) throws Throwable {
            return this.val$answer.answer(var1.getArgument(0), var1.getArgument(1), var1.getArgument(2), var1.getArgument(3), AnswerFunctionalInterfaces.lastParameter(var1, this.val$answerMethod, 4));
         }
      };
   }

   public static <T, A, B, C, D, E, F> Answer<T> toAnswer(Answer6<T, A, B, C, D, E, F> var0) {
      return new Answer<T>(var0, findAnswerMethod(var0.getClass(), 6)) {
         final Answer6 val$answer;
         final Method val$answerMethod;

         {
            this.val$answer = var1;
            this.val$answerMethod = var2;
         }

         public T answer(InvocationOnMock var1) throws Throwable {
            return this.val$answer.answer(var1.getArgument(0), var1.getArgument(1), var1.getArgument(2), var1.getArgument(3), var1.getArgument(4), AnswerFunctionalInterfaces.lastParameter(var1, this.val$answerMethod, 5));
         }
      };
   }

   public static <A> Answer<Void> toAnswer(VoidAnswer1<A> var0) {
      return new Answer<Void>(var0, findAnswerMethod(var0.getClass(), 1)) {
         final VoidAnswer1 val$answer;
         final Method val$answerMethod;

         {
            this.val$answer = var1;
            this.val$answerMethod = var2;
         }

         public Void answer(InvocationOnMock var1) throws Throwable {
            this.val$answer.answer(AnswerFunctionalInterfaces.lastParameter(var1, this.val$answerMethod, 0));
            return null;
         }
      };
   }

   public static <A, B> Answer<Void> toAnswer(VoidAnswer2<A, B> var0) {
      return new Answer<Void>(var0, findAnswerMethod(var0.getClass(), 2)) {
         final VoidAnswer2 val$answer;
         final Method val$answerMethod;

         {
            this.val$answer = var1;
            this.val$answerMethod = var2;
         }

         public Void answer(InvocationOnMock var1) throws Throwable {
            this.val$answer.answer(var1.getArgument(0), AnswerFunctionalInterfaces.lastParameter(var1, this.val$answerMethod, 1));
            return null;
         }
      };
   }

   public static <A, B, C> Answer<Void> toAnswer(VoidAnswer3<A, B, C> var0) {
      return new Answer<Void>(var0, findAnswerMethod(var0.getClass(), 3)) {
         final VoidAnswer3 val$answer;
         final Method val$answerMethod;

         {
            this.val$answer = var1;
            this.val$answerMethod = var2;
         }

         public Void answer(InvocationOnMock var1) throws Throwable {
            this.val$answer.answer(var1.getArgument(0), var1.getArgument(1), AnswerFunctionalInterfaces.lastParameter(var1, this.val$answerMethod, 2));
            return null;
         }
      };
   }

   public static <A, B, C, D> Answer<Void> toAnswer(VoidAnswer4<A, B, C, D> var0) {
      return new Answer<Void>(var0, findAnswerMethod(var0.getClass(), 4)) {
         final VoidAnswer4 val$answer;
         final Method val$answerMethod;

         {
            this.val$answer = var1;
            this.val$answerMethod = var2;
         }

         public Void answer(InvocationOnMock var1) throws Throwable {
            this.val$answer.answer(var1.getArgument(0), var1.getArgument(1), var1.getArgument(2), AnswerFunctionalInterfaces.lastParameter(var1, this.val$answerMethod, 3));
            return null;
         }
      };
   }

   public static <A, B, C, D, E> Answer<Void> toAnswer(VoidAnswer5<A, B, C, D, E> var0) {
      return new Answer<Void>(var0, findAnswerMethod(var0.getClass(), 5)) {
         final VoidAnswer5 val$answer;
         final Method val$answerMethod;

         {
            this.val$answer = var1;
            this.val$answerMethod = var2;
         }

         public Void answer(InvocationOnMock var1) throws Throwable {
            this.val$answer.answer(var1.getArgument(0), var1.getArgument(1), var1.getArgument(2), var1.getArgument(3), AnswerFunctionalInterfaces.lastParameter(var1, this.val$answerMethod, 4));
            return null;
         }
      };
   }

   public static <A, B, C, D, E, F> Answer<Void> toAnswer(VoidAnswer6<A, B, C, D, E, F> var0) {
      return new Answer<Void>(var0, findAnswerMethod(var0.getClass(), 6)) {
         final VoidAnswer6 val$answer;
         final Method val$answerMethod;

         {
            this.val$answer = var1;
            this.val$answerMethod = var2;
         }

         public Void answer(InvocationOnMock var1) throws Throwable {
            this.val$answer.answer(var1.getArgument(0), var1.getArgument(1), var1.getArgument(2), var1.getArgument(3), var1.getArgument(4), AnswerFunctionalInterfaces.lastParameter(var1, this.val$answerMethod, 5));
            return null;
         }
      };
   }
}
