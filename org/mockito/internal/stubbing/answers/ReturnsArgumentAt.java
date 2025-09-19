package org.mockito.internal.stubbing.answers;

import java.io.Serializable;
import java.lang.reflect.Method;
import org.mockito.internal.exceptions.Reporter;
import org.mockito.invocation.Invocation;
import org.mockito.invocation.InvocationOnMock;
import org.mockito.stubbing.Answer;
import org.mockito.stubbing.ValidableAnswer;

public class ReturnsArgumentAt implements Answer<Object>, ValidableAnswer, Serializable {
   public static final int LAST_ARGUMENT = -1;
   private static final long serialVersionUID = -589315085166295101L;
   private final int wantedArgumentPosition;

   public ReturnsArgumentAt(int var1) {
      if (var1 != -1 && var1 < 0) {
         throw Reporter.invalidArgumentRangeAtIdentityAnswerCreationTime();
      } else {
         this.wantedArgumentPosition = var1;
      }
   }

   private Class<?> inferArgumentType(Invocation var1, int var2) {
      Class[] var4 = var1.getMethod().getParameterTypes();
      if (!var1.getMethod().isVarArgs()) {
         Class var6 = var4[var2];
         Object var5 = var1.getArgument(var2);
         return !var6.isPrimitive() && var5 != null ? var5.getClass() : var6;
      } else {
         int var3 = var4.length - 1;
         if (var2 < var3) {
            return var4[var2];
         } else {
            return this.wantedArgIndexIsVarargAndSameTypeAsReturnType(var1) ? var4[var2] : var4[var3].getComponentType();
         }
      }
   }

   private int inferWantedArgumentPosition(InvocationOnMock var1) {
      int var2 = this.wantedArgumentPosition;
      return var2 == -1 ? var1.getArguments().length - 1 : var2;
   }

   private int inferWantedRawArgumentPosition(InvocationOnMock var1) {
      int var2 = this.wantedArgumentPosition;
      return var2 == -1 ? var1.getRawArguments().length - 1 : var2;
   }

   private void validateArgumentTypeCompatibility(Invocation var1, int var2) {
      InvocationInfo var3 = new InvocationInfo(var1);
      Class var4 = this.inferArgumentType(var1, var2);
      if (!var3.isValidReturnType(var4)) {
         throw Reporter.wrongTypeOfArgumentToReturn(var1, var3.printMethodReturnType(), var4, this.wantedArgumentPosition);
      }
   }

   private void validateIndexWithinInvocationRange(InvocationOnMock var1, int var2) {
      if (var1.getArguments().length <= var2) {
         var2 = this.wantedArgumentPosition;
         boolean var3;
         if (var2 == -1) {
            var3 = true;
         } else {
            var3 = false;
         }

         throw Reporter.invalidArgumentPositionRangeAtInvocationTime(var1, var3, var2);
      }
   }

   private void validateIndexWithinTheoreticalInvocationRange(InvocationOnMock var1, int var2) {
      if (!this.wantedArgumentPositionIsValidForTheoreticalInvocation(var1, var2)) {
         var2 = this.wantedArgumentPosition;
         boolean var3;
         if (var2 == -1) {
            var3 = true;
         } else {
            var3 = false;
         }

         throw Reporter.invalidArgumentPositionRangeAtInvocationTime(var1, var3, var2);
      }
   }

   private boolean wantedArgIndexIsVarargAndSameTypeAsReturnType(InvocationOnMock var1) {
      int var2 = this.inferWantedRawArgumentPosition(var1);
      Method var6 = var1.getMethod();
      Class[] var5 = var6.getParameterTypes();
      boolean var4 = var6.isVarArgs();
      boolean var3 = true;
      if (!var4 || var2 != var5.length - 1 || !var6.getReturnType().isAssignableFrom(var5[var2])) {
         var3 = false;
      }

      return var3;
   }

   private boolean wantedArgumentPositionIsValidForTheoreticalInvocation(InvocationOnMock var1, int var2) {
      boolean var3 = false;
      if (var2 < 0) {
         return false;
      } else if (!var1.getMethod().isVarArgs()) {
         if (var1.getArguments().length > var2) {
            var3 = true;
         }

         return var3;
      } else {
         return true;
      }
   }

   public Object answer(InvocationOnMock var1) throws Throwable {
      if (this.wantedArgIndexIsVarargAndSameTypeAsReturnType(var1)) {
         return var1.getRawArguments()[var1.getRawArguments().length - 1];
      } else {
         int var2 = this.inferWantedArgumentPosition(var1);
         this.validateIndexWithinInvocationRange(var1, var2);
         return var1.getArgument(var2);
      }
   }

   public void validateFor(InvocationOnMock var1) {
      Invocation var3 = (Invocation)var1;
      int var2 = this.inferWantedArgumentPosition(var3);
      this.validateIndexWithinTheoreticalInvocationRange(var3, var2);
      this.validateArgumentTypeCompatibility(var3, var2);
   }
}
